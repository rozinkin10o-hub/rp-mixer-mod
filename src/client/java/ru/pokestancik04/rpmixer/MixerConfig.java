package ru.pokestancik04.rpmixer;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import net.fabricmc.loader.api.FabricLoader;

import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public class MixerConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("pokestancik_rp_mixer.json");

    public static final String DEFAULT_PACK = "По умолчанию";
    private static final Map<RpCategory, String> SELECTIONS = new EnumMap<>(RpCategory.class);

    static {
        for (RpCategory cat : RpCategory.values()) {
            SELECTIONS.put(cat, DEFAULT_PACK);
        }
    }

    public static String getSelectedPack(RpCategory category) {
        return SELECTIONS.getOrDefault(category, DEFAULT_PACK);
    }

    public static void setSelectedPack(RpCategory category, String packName) {
        SELECTIONS.put(category, packName);
        save();
    }

    public static void load() {
        if (!Files.exists(CONFIG_PATH)) {
            save();
            return;
        }
        try (Reader reader = Files.newBufferedReader(CONFIG_PATH)) {
            Type type = new TypeToken<Map<String, String>>() {}.getType();
            Map<String, String> loaded = GSON.fromJson(reader, type);
            if (loaded != null) {
                for (RpCategory cat : RpCategory.values()) {
                    if (loaded.containsKey(cat.name())) {
                        SELECTIONS.put(cat, loaded.get(cat.name()));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void save() {
        try {
            Map<String, String> toSave = new HashMap<>();
            for (Map.Entry<RpCategory, String> entry : SELECTIONS.entrySet()) {
                toSave.put(entry.getKey().name(), entry.getValue());
            }
            try (Writer writer = Files.newBufferedWriter(CONFIG_PATH)) {
                GSON.toJson(toSave, writer);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
