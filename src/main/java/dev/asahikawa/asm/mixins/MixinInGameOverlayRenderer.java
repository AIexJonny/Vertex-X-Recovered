package dev.asahikawa.asm.mixins;

import dev.asahikawa.recovered.module.NoRenderModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameOverlayRenderer.class)
public class MixinInGameOverlayRenderer {
   @Inject(method = "renderFireOverlay", at = @At("HEAD"), cancellable = true)
   private static void onRenderFireOverlay(MinecraftClient var0, MatrixStack var1, CallbackInfo var2) {
      if (NoRenderModule.INSTANCE.isEnabled() && NoRenderModule.INSTANCE.fireOverlay.getValue()) {
         var2.cancel();
      }
   }

   @Inject(method = "renderUnderwaterOverlay", at = @At("HEAD"), cancellable = true)
   private static void onRenderUnderwaterOverlay(MinecraftClient var0, MatrixStack var1, CallbackInfo var2) {
      if (NoRenderModule.INSTANCE.isEnabled() && NoRenderModule.INSTANCE.waterOverlay.getValue()) {
         var2.cancel();
      }
   }

   @Inject(method = "renderInWallOverlay", at = @At("HEAD"), cancellable = true)
   private static void onrenderInWallOverlay(Sprite var0, MatrixStack var1, CallbackInfo var2) {
      if (NoRenderModule.INSTANCE.isEnabled() && NoRenderModule.INSTANCE.blockOverlay.getValue()) {
         var2.cancel();
      }
   }
}
