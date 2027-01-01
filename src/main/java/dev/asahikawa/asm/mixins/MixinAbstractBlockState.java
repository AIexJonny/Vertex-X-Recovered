package dev.asahikawa.asm.mixins;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.module.AmbienceModule;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractBlockState.class)
public class MixinAbstractBlockState {
   @Inject(method = "getLuminance", at = @At("HEAD"), cancellable = true)
   public void getLuminanceHook(CallbackInfoReturnable<Integer> var1) {
      if (!ClientModule.isClientUnavailable()) {
         if (AmbienceModule.INSTANCE.customLuminance.getValue()) {
            var1.setReturnValue(AmbienceModule.INSTANCE.luminance.getInt());
         }
      }
   }
}
