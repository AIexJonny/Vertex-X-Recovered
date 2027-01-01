package dev.asahikawa.asm.mixins;

import dev.asahikawa.Frog;
import dev.asahikawa.asm.accessors.IScreen;
import dev.asahikawa.recovered.ShaderManager;
import dev.asahikawa.recovered.module.ClickGuiModule;
import dev.asahikawa.recovered.module.ClientSettingModule;
import dev.asahikawa.recovered.module.LiquidGlassModule;
import dev.asahikawa.recovered.other.DrawUtil;
import dev.asahikawa.recovered.other.Type050;
import java.awt.Color;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Drawable;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.screen.DownloadingTerrainScreen;
import net.minecraft.client.gui.screen.ProgressScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextIconButtonWidget;
import net.minecraft.client.util.math.MatrixStack;
import org.ladysnake.satin.api.managed.ManagedShaderEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
public class MixinScreen {
   @Shadow
   public int width;
   @Shadow
   public int height;
   @Shadow
   protected MinecraftClient client;

   @Inject(method = "renderBackground", at = @At("HEAD"), cancellable = true)
   public void renderInGameBackgroundHook(DrawContext var1, int var2, int var3, float var4, CallbackInfo var5) {
      var5.cancel();
      if (this.client.world == null) {
         boolean flag = (Object)this instanceof ProgressScreen || (Object)this instanceof DownloadingTerrainScreen;
         if ((Object)this instanceof Type050) {
            MatrixStack matrixstack1 = var1.getMatrices();
            DrawUtil.method546(matrixstack1, 0.0F, 0.0F, this.width, this.height, new Color(22, 24, 32, 255), new Color(8, 9, 13, 255));
            return;
         }

         if (flag) {
            float f2 = this.width;
            float f3 = this.height;
            MatrixStack matrixstack = var1.getMatrices();
            DrawUtil.method546(matrixstack, 0.0F, 0.0F, f2, f3, new Color(40, 10, 60, 255), new Color(200, 20, 150, 255));
            long i = System.currentTimeMillis();
            float f4 = (float)(i % 6000L) / 6000.0F;
            float f5 = 0.523599F;
            float f6 = (float)Math.tan(f5) * f3;
            float f7 = -f3;
            float f8 = 36.0F;
            float f9 = f4 * f8 * 4.0F;
            Color color = new Color(220, 60, 170, 52);
            Color color1 = new Color(160, 40, 130, 36);

            for (float f1 = f7; f1 < f2; f1 += f8) {
               float f = f1 + f9;
               DrawUtil.method548(matrixstack, f, 0.0F, f + f6, f3, color.getRGB());
            }

            for (float f14 = f7 + f8 / 2.0F; f14 < f2; f14 += f8) {
               float f13 = f14 + f9 * 0.8F;
               DrawUtil.method548(matrixstack, f13, 0.0F, f13 + f6, f3, color1.getRGB());
            }

            float f10 = 64.0F;
            Color color2 = new Color(255, 255, 255, 18);

            for (float f11 = 0.0F; f11 <= f3; f11 += f10) {
               DrawUtil.method548(matrixstack, 0.0F, f11, f2, f11, color2.getRGB());
            }

            if (!Frog.SHADER.method1102()) {
               ManagedShaderEffect managedshadereffect = Frog.SHADER.method1073(ShaderManager.Shader.Gradient);
               managedshadereffect.setUniformValue("alpha2", 0.2F);
               managedshadereffect.setUniformValue("rgb", 0.78F, 0.05F, 0.59F);
               managedshadereffect.setUniformValue("rgb1", 0.56F, 0.06F, 0.68F);
               managedshadereffect.setUniformValue("rgb2", 0.93F, 0.12F, 0.63F);
               managedshadereffect.setUniformValue("rgb3", 0.64F, 0.0F, 0.64F);
               managedshadereffect.setUniformValue("step", 180.0F);
               managedshadereffect.setUniformValue("radius", 2.0F);
               managedshadereffect.setUniformValue("quality", 1.0F);
               managedshadereffect.setUniformValue("divider", 150.0F);
               managedshadereffect.setUniformValue("maxSample", 10.0F);
               managedshadereffect.setUniformValue("resolution", f2, f3);
               float f12 = (float)(i % 100000L) / 1000.0F;
               managedshadereffect.setUniformValue("time", f12 * 300.0F);
               managedshadereffect.render(this.client.getRenderTickCounter().getTickDelta(true));
            }

            return;
         }

         this.renderPanoramaBackground(var1, var4);
      }

      if (ClientSettingModule.INSTANCE.darkening.getValue() && !((Object)this instanceof TitleScreen)) {
         this.renderDarkening(var1);
      }

      if (this.client.world != null && ClickGuiModule.method613().tint.g55D5fC) {
         var1.fillGradient(
            0, 0, this.width, this.height, ClickGuiModule.method613().tint.getValue().getRGB(), ClickGuiModule.method613().end.getValue().getRGB()
         );
      }
   }

   @Inject(
      method = "render(Lnet/minecraft/client/gui/DrawContext;IIF)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screen/Screen;renderBackground(Lnet/minecraft/client/gui/DrawContext;IIF)V",
         shift = Shift.AFTER
      ),
      require = 0
   )
   private void liquidGlassBlurHook(DrawContext var1, int var2, int var3, float var4, CallbackInfo var5) {
      LiquidGlassModule liquidglassmodule = LiquidGlassModule.INSTANCE;
      if (liquidglassmodule != null && liquidglassmodule.isEnabled() && liquidglassmodule.buttons.getValue() && liquidglassmodule.blur.getValue()) {
         List<Drawable> list = ((IScreen)this).getDrawables();
         if (list != null && !list.isEmpty()) {
            float f = (float)liquidglassmodule.blurRadius.getValue();
            float f1 = liquidglassmodule.blurType.getValue().ordinal();
            float f2 = 2.0F;

            for (Drawable drawable : list) {
               if (drawable instanceof ButtonWidget buttonwidget && buttonwidget.visible && !(buttonwidget instanceof TextIconButtonWidget)) {
                  Frog.BLUR
                     .method865(
                        f, buttonwidget.getX() - f2, buttonwidget.getY() - f2, buttonwidget.getWidth() + f2 * 2.0F, buttonwidget.getHeight() + f2 * 2.0F, f1
                     );
               }
            }
         }
      }
   }

   @Shadow
   protected void renderPanoramaBackground(DrawContext var1, float var2) {
   }

   @Shadow
   protected void renderDarkening(DrawContext var1) {
   }

   @Shadow
   public void close() {
   }

   @Shadow
   public ScreenRect getNavigationFocus() {
      return null;
   }

   @Shadow
   protected <T extends Element & Drawable> T addDrawableChild(T var1) {
      return null;
   }
}
