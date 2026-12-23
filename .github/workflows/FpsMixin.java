package pl.mirage.mixin;

import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pl.mirage.Fake;

@Mixin(MinecraftClient.class)
public class FpsMixin {
    @Inject(method = "getCurrentFps", at = @At("HEAD"), cancellable = true)
    private void mirage$fps(CallbackInfoReturnable<Integer> cir) {
        int fake = Fake.fps();
        if (fake >= 0) cir.setReturnValue(fake);
    }
}
