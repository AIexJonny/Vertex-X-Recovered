package dev.asahikawa.asm.mixins;

import dev.asahikawa.recovered.AuroraFrames;
import dev.asahikawa.recovered.other.Type031;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public abstract class MixinTitleScreen {
   @Shadow
   private boolean doBackgroundFade;

   @Inject(method = "render", at = @At("HEAD"))
   private void vertex$showMenuImmediately(DrawContext var1, int var2, int var3, float var4, CallbackInfo var5) {
      this.doBackgroundFade = false;
   }

   @Inject(method = "renderPanoramaBackground", at = @At("HEAD"), cancellable = true)
   private void vertex$skipPanorama(DrawContext var1, float var2, CallbackInfo var3) {
      var3.cancel();
   }

   @Inject(method = "removed", at = @At("HEAD"))
   private void vertex$releaseAurora(CallbackInfo var1) {
      AuroraFrames.method528();
   }

   @Inject(method = "renderBackground", at = @At("HEAD"), cancellable = true)
   private void vertex$auroraBackground(DrawContext var1, int var2, int var3, float var4, CallbackInfo var5) {
      var5.cancel();
      int i = MinecraftClient.getInstance().getWindow().getScaledWidth();
      int j = MinecraftClient.getInstance().getWindow().getScaledHeight();
      AuroraFrames.method527(var1, var2, var3, i, j);
      Type031.method687(var1, "Vertex-X 0.0.1", 2.0, j - 18 - 2, -1, false, true);
   }
}
