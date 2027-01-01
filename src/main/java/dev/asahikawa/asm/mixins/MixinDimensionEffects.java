package dev.asahikawa.asm.mixins;

import dev.asahikawa.recovered.module.AmbienceModule;
import java.awt.Color;
import net.minecraft.client.render.DimensionEffects;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DimensionEffects.class)
public class MixinDimensionEffects {
   @Inject(method = "getFogColorOverride", at = @At("HEAD"), cancellable = true)
   private void hookGetFogColorOverride(float var1, float var2, CallbackInfoReturnable<float[]> var3) {
      if (AmbienceModule.INSTANCE.isEnabled() && AmbienceModule.INSTANCE.dimensionColor.g55D5fC) {
         Color color = AmbienceModule.INSTANCE.dimensionColor.getValue();
         var3.setReturnValue(new float[]{color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F, 1.0F});
      }
   }
}
