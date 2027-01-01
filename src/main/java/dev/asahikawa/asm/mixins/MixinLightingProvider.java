package dev.asahikawa.asm.mixins;

import dev.asahikawa.recovered.module.NoRenderModule;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.light.LightingProvider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LightingProvider.class)
public class MixinLightingProvider {
   @Inject(at = @At("HEAD"), method = "checkBlock", cancellable = true)
   public void checkBlock(BlockPos var1, CallbackInfo var2) {
      if (NoRenderModule.INSTANCE.isEnabled() && NoRenderModule.INSTANCE.lightsUpdate.getValue()) {
         var2.cancel();
      }
   }

   @Inject(at = @At("RETURN"), method = "doLightUpdates", cancellable = true)
   public void doLightUpdates(CallbackInfoReturnable<Integer> var1) {
      if (NoRenderModule.INSTANCE.isEnabled() && NoRenderModule.INSTANCE.lightsUpdate.getValue()) {
         var1.setReturnValue(0);
      }
   }
}
