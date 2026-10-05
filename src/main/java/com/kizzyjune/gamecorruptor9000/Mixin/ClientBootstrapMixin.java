package com.kizzyjune.gamecorruptor9000.Mixin;

import com.kizzyjune.gamecorruptor9000.EarlyConfig;
import net.minecraft.client.ClientBootstrap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(ClientBootstrap.class)
public class ClientBootstrapMixin {
    @Shadow
    private static volatile boolean isBootstrapped;

    @Inject(method = "bootstrap", at = @At("HEAD"), cancellable = true)
    private static void cancelClientBootstrap(CallbackInfo ci) {
        if (Boolean.parseBoolean(EarlyConfig.read("skipClientBootstrap"))) {
            isBootstrapped = true;
            ci.cancel();
        }
    }
}