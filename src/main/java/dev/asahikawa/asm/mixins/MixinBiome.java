package dev.asahikawa.asm.mixins;

import dev.asahikawa.recovered.module.AmbienceModule;
import java.awt.Color;
import net.minecraft.world.biome.Biome;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Biome.class)
public class MixinBiome {
   @Inject(method = "getFogColor", at = @At("HEAD"), cancellable = true)
   private void hookGetFogColor(CallbackInfoReturnable<Integer> var1) {
      if (AmbienceModule.INSTANCE.isEnabled() && AmbienceModule.INSTANCE.dimensionColor.g55D5fC) {
         Color color = AmbienceModule.INSTANCE.dimensionColor.getValue();
         var1.setReturnValue(color.getRGB());
      }
   }
}
