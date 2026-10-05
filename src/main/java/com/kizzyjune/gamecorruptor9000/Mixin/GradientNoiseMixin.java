package com.kizzyjune.gamecorruptor9000.Mixin;

import net.minecraft.world.level.levelgen.synth.GradientNoise;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GradientNoise.class)
public class GradientNoiseMixin {
   @Inject(method = "wrap",at = @At("RETURN"),cancellable = true)
    private static void removePrecisionAndMultiplyByFour(double in, CallbackInfoReturnable<Double> cir) {
       double in2 = (long) in;
       cir.setReturnValue(in2 * 4);
   }
}
