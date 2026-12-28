package ru.pokestancik04.rpmixer;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.resource.InputSupplier;
import net.minecraft.util.Identifier;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class PackResourceResolver {

    public static Path getResourcePacksDir() {
        return FabricLoader.getInstance().getGameDir().resolve("resourcepacks");
    }

    public static List<String> getAvailablePacks() {
        List<String> packs = new ArrayList<>();
        packs.add(MixerConfig.DEFAULT_PACK);
        Path dir = getResourcePacksDir();
        if (Files.isDirectory(dir)) {
            try (Stream<Path> stream = Files.list(dir)) {
                stream.forEach(p -> {
                    String name = p.getFileName().toString();
                    if (Files.isDirectory(p) || name.endsWith(".zip")) {
                        packs.add(name);
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return packs;
    }

    public static InputSupplier<InputStream> resolveOverride(Identifier id) {
        if (!"minecraft".equals(id.getNamespace())) {
            return null;
        }
        String path = id.getPath();
        for (RpCategory category : RpCategory.values()) {
            if (category.getResourcePaths().contains(path)) {
                String chosenPack = MixerConfig.getSelectedPack(category);
                if (chosenPack != null && !chosenPack.equals(MixerConfig.DEFAULT_PACK)) {
                    InputSupplier<InputStream> supplier = openFromPack(chosenPack, "assets/minecraft/" + path);
                    if (supplier != null) {
                        return supplier;
                    }
                }
            }
        }
        return null;
    }

    private static InputSupplier<InputStream> openFromPack(String packFileName, String internalPath) {
        Path packPath = getResourcePacksDir().resolve(packFileName);
        if (!Files.exists(packPath)) {
            return null;
        }
        try {
            if (Files.isDirectory(packPath)) {
                Path target = packPath.resolve(internalPath);
                if (Files.exists(target)) {
                    return () -> Files.newInputStream(target);
                }
            } else if (packFileName.endsWith(".zip")) {
                ZipFile zip = new ZipFile(packPath.toFile());
                ZipEntry entry = zip.getEntry(internalPath);
                if (entry != null) {
                    return () -> zip.getInputStream(entry);
                } else {
                    zip.close();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
