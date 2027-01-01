package dev.asahikawa.asm.mixins;

import dev.asahikawa.recovered.module.AmbienceModule;
import java.awt.Color;
import net.minecraft.world.biome.BiomeEffects;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BiomeEffects.class)
public class MixinBiomeEffects {
   @Inject(method = "getSkyColor", at = @At("HEAD"), cancellable = true)
   private void hookGetSkyColor(CallbackInfoReturnable<Integer> var1) {
      if (AmbienceModule.INSTANCE.isEnabled() && AmbienceModule.INSTANCE.skyColor.g55D5fC) {
         Color color = AmbienceModule.INSTANCE.skyColor.getValue();
         var1.setReturnValue(color.getRGB());
      }
   }
}
