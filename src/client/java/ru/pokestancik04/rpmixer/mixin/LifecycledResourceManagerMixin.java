package ru.pokestancik04.rpmixer.mixin;

import net.minecraft.resource.InputSupplier;
import net.minecraft.resource.LifecycledResourceManagerImpl;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourcePack;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.pokestancik04.rpmixer.PackResourceResolver;

import java.io.InputStream;
import java.util.Optional;

@Mixin(LifecycledResourceManagerImpl.class)
public class LifecycledResourceManagerMixin {

    @Inject(method = "getResource", at = @At("RETURN"), cancellable = true)
    private void onGetResource(Identifier id, CallbackInfoReturnable<Optional<Resource>> cir) {
        InputSupplier<InputStream> override = PackResourceResolver.resolveOverride(id);
        if (override != null && cir.getReturnValue().isPresent()) {
            Resource original = cir.getReturnValue().get();
            Resource replaced = new Resource(original.getPack(), override);
            cir.setReturnValue(Optional.of(replaced));
        }
    }
}
