package dev.asahikawa.asm.mixins;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.recovered.AuroraFrames;
import dev.asahikawa.recovered.IntroFrames;
import java.util.function.IntSupplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.SplashOverlay;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SplashOverlay.class)
public abstract class MixinSplashOverlay {
   @Shadow
   @Final
   private boolean reloading;
   @Shadow
   @Final
   private MinecraftClient client;
   @Shadow
   private long reloadCompleteTime;
   @Unique
   private IntroFrames vertex$intro;
   @Unique
   private long vertex$fadeStart;

   @Redirect(method = "render", at = @At(value = "INVOKE", target = "Ljava/util/function/IntSupplier;getAsInt()I", remap = false))
   private int vertex$background(IntSupplier var1) {
      return this.reloading ? var1.getAsInt() : -15198184;
   }

   @Redirect(
      method = "render",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawTexture(Lnet/minecraft/util/Identifier;IIIIFFIIII)V")
   )
   private void vertex$logo(
      DrawContext var1, Identifier var2, int var3, int var4, int var5, int var6, float var7, float var8, int var9, int var10, int var11, int var12
   ) {
      if (!this.reloading) {
         if (this.vertex$intro == null) {
            this.vertex$intro = new IntroFrames();
            AuroraFrames.method525();
         }

         if (var8 == 0.0F) {
            this.vertex$intro.draw(var1);
         }
      } else {
         var1.drawTexture(var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
      }
   }

   @Inject(method = "renderProgressBar", at = @At("HEAD"), cancellable = true)
   private void vertex$hideStartupBar(DrawContext var1, int var2, int var3, int var4, int var5, float var6, CallbackInfo var7) {
      if (!this.reloading) {
         var7.cancel();
      }
   }

   @Unique
   private static float vertex$ease(float var0) {
      var0 = Math.clamp(var0, 0.0F, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   @Inject(method = "render", at = @At("HEAD"), cancellable = true)
   private void vertex$transition(DrawContext var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (!this.reloading
         && this.reloadCompleteTime >= 0L
         && this.vertex$intro != null
         && this.client.getOverlay() == (Object)this
         && this.client.currentScreen instanceof TitleScreen titlescreen) {
         var5.cancel();
         titlescreen.render(var1, var2, var3, var4);
         var1.draw();
         long j = System.nanoTime();
         if (this.vertex$fadeStart == 0L) {
            this.vertex$fadeStart = j;
         }

         float f = (float)(j - this.vertex$fadeStart) * 1.0E-9F;
         if (!(f >= 1.0F) && this.client.getOverlay() == (Object)this) {
            float f1 = 1.0F - vertex$ease(f / 0.55F);
            float f2 = vertex$ease((f - 0.3F) / 0.7F);
            int i = Math.round(255.0F * (1.0F - f2));
            var1.fill(RenderLayer.getGuiOverlay(), 0, 0, var1.getScaledWindowWidth(), var1.getScaledWindowHeight(), i << 24 | 1579032);
            var1.draw();
            if (f1 > 0.0F) {
               RenderSystem.disableDepthTest();
               RenderSystem.depthMask(false);
               RenderSystem.enableBlend();
               RenderSystem.blendFunc(770, 1);

               try {
                  var1.setShaderColor(1.0F, 1.0F, 1.0F, f1);
                  this.vertex$intro.draw(var1);
               } finally {
                  var1.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                  RenderSystem.defaultBlendFunc();
                  RenderSystem.disableBlend();
                  RenderSystem.depthMask(true);
                  RenderSystem.enableDepthTest();
               }
            }
         } else {
            if (this.client.getOverlay() == (Object)this) {
               this.client.setOverlay(null);
            }

            this.vertex$intro.close();
            this.vertex$intro = null;
         }
      }
   }

   @Inject(method = "render", at = @At("RETURN"))
   private void vertex$release(DrawContext var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (this.vertex$intro != null && this.client.getOverlay() != (Object)this) {
         if (!(this.client.currentScreen instanceof TitleScreen)) {
            AuroraFrames.method528();
         }

         this.vertex$intro.close();
         this.vertex$intro = null;
      }
   }
}
