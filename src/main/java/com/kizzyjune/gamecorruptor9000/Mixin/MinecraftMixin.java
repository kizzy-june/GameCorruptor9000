package com.kizzyjune.gamecorruptor9000.Mixin;

import com.kizzyjune.gamecorruptor9000.Config;
import com.kizzyjune.gamecorruptor9000.EarlyConfig;
import net.minecraft.CrashReport;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public class MinecraftMixin {
    @Inject(method = "createTitle", at = @At("RETURN"), cancellable = true)
    private static void change_windowTitle(CallbackInfoReturnable<String> ci) {
        ci.setReturnValue("Please, never play this.");

        // Makes the funny window title.
        // Reference to the SMW ROM hack Super Toad Planet
    }

    @Inject(method = "emergencySaveAndCrash", at = @At("HEAD"))
        private static void disableCorruptTextOnSpecificCrash(CrashReport cr, CallbackInfo ci) {
            if (cr.getExceptionMessage().startsWith("Scissor at")) EarlyConfig.write("corruptText","false");
            // The crash with the "scissor at" message sometimes occurs when opening the NeoForge mod config while the text is corrupted
            // If it happens, the text corruption will not be applied next game load
            EarlyConfig.save();
        }

    @Inject(
            method = "onGameLoadFinished",
            at = @At("TAIL")
    )
    private void onGameLoadFinished(@Coerce Object cookie, CallbackInfo ci) {
        Config.hasGameLoaded = true;
    }
    @Inject(
            method = "stop",
            at = @At("HEAD")
    )
    private void onGameShutDown(CallbackInfo ci) {
        EarlyConfig.save();
    }
}