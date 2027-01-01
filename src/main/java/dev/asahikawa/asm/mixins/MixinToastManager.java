package dev.asahikawa.asm.mixins;

import dev.asahikawa.recovered.module.NoRenderModule;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.toast.ToastManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ToastManager.class)
public class MixinToastManager {
   @Inject(method = "draw", at = @At("HEAD"), cancellable = true)
   private void hookDraw(DrawContext var1, CallbackInfo var2) {
      if (NoRenderModule.INSTANCE.guiToast.getValue()) {
         var2.cancel();
      }
   }
}
