package dev.asahikawa.recovered.module;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.Type010;
import java.awt.Color;
import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.text.Text;
import org.joml.Matrix4f;

public class LiquidGlassModule extends ClientModule {
   public static LiquidGlassModule INSTANCE;
   public final BooleanSetting buttons = this.register(new BooleanSetting("Buttons", true));
   public final BooleanSetting blur = this.register(new BooleanSetting("Blur", true).method1830());
   public final NumberSetting blurRadius = this.register(new NumberSetting("BlurRadius", 9.0, 1.0, 30.0, 0.5, this.blur::Fuhpk));
   public final EnumSetting<LiquidGlassModule.BlurType> blurType = this.register(
      new EnumSetting<>("BlurType", LiquidGlassModule.BlurType.Kawase, this.blur::Fuhpk)
   );
   public final NumberSetting corner = this.register(new NumberSetting("Corner", 10.0, 0.0, 20.0, 0.5));
   public final NumberSetting borderWidth = this.register(new NumberSetting("BorderWidth", 0.8, 0.0, 2.5, 0.1));
   public final ColorSetting tint = this.register(new ColorSetting("Tint", new Color(255, 255, 255, 45)));
   public final ColorSetting hoverTint = this.register(new ColorSetting("HoverTint", new Color(255, 255, 255, 95)));
   public final ColorSetting border = this.register(new ColorSetting("Border", new Color(255, 255, 255, 105)));
   public final NumberSetting highlight = this.register(new NumberSetting("Highlight", 110.0, 0.0, 255.0, 1.0));
   public final NumberSetting shadow = this.register(new NumberSetting("Shadow", 45.0, 0.0, 160.0, 1.0));
   public final NumberSetting animSpeed = this.register(new NumberSetting("AnimSpeed", 16.0, 1.0, 40.0, 0.5));
   public final BooleanSetting textShadow = this.register(new BooleanSetting("TextShadow", true));
   private static final float yjLpi = 1.0F;
   private final Map<ButtonWidget, Float> BPCO076EB = new IdentityHashMap<>();
   private Screen TT15r;

   public LiquidGlassModule() {
      super("LiquidGlass", "Restyle vanilla buttons as iOS-style liquid glass.", ClientModule.Category.Render);
      this.setLocalizedName("液态玻璃");
      INSTANCE = this;
   }

   public static boolean method802() {
      boolean flag;
      if (INSTANCE != null && INSTANCE.isEnabled() && INSTANCE.buttons.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public boolean method803(DrawContext var1, ButtonWidget var2, int var3, int var4, float var5) {
      if (!var2.visible) {
         return false;
      }

      if (mc.currentScreen != this.TT15r) {
         this.BPCO076EB.clear();
         this.TT15r = mc.currentScreen;
      }

      float f = var2.getX();
      float f1 = var2.getY();
      float f2 = var2.getWidth();
      float f3 = var2.getHeight();
      boolean flag2;
      if (var3 >= f && var3 < f + f2 && var4 >= f1 && var4 < f1 + f3) {
         flag2 = true;
      } else {
         flag2 = false;
      }

      boolean flag = flag2;
      float f50;
      if (flag) {
         f50 = 1.0F;
      } else {
         f50 = 0.0F;
      }

      float f4 = f50;
      float f5 = this.BPCO076EB.getOrDefault(var2, f4);
      float f6 = Type010.method285();
      if (f6 <= 0.0F) {
         f6 = 0.016F;
      }

      f5 += (f4 - f5) * Math.min(1.0F, f6 * this.animSpeed.getFloat());
      this.BPCO076EB.put(var2, f5);
      boolean flag1 = var2.active;
      float f7 = this.corner.getFloat();
      Matrix4f matrix4f = var1.getMatrices().peek().getPositionMatrix();
      Color color = method809(this.tint.getValue(), this.hoverTint.getValue(), f5);
      if (!flag1) {
         color = method813(color, 0.5F);
      }

      int i = method811(color, 26).getRGB();
      int j = method812(color, 12).getRGB();
      Color color1 = this.border.getValue();
      float f63 = 0.65F + 0.35F * f5;
      float f53;
      float f54;
      if (flag1) {
         float f51 = f63;
         f54 = 1.0F;
         f53 = f51;
      } else {
         float f52 = f63;
         f54 = 0.5F;
         f53 = f52;
      }

      float f8 = f53 * f54;
      int k = method808(method811(color1, 25).getRGB(), f8);
      int l = method808(method812(color1, 15).getRGB(), f8 * 0.45F);
      float f9 = this.borderWidth.getFloat();
      f63 = this.shadow.getFloat();
      float f57;
      float f58;
      if (flag1) {
         float f55 = f63;
         f58 = 1.0F;
         f57 = f55;
      } else {
         float f56 = f63;
         f58 = 0.5F;
         f57 = f56;
      }

      int i1 = (int)(f57 * f58 * (1.0F - 0.2F * f5));
      float f64 = f - 0.5F;
      float f65 = f1 + 2.0F;
      float f66 = f2 + 1.0F;
      float f67 = f3 + 3.0F;
      float f68 = f7 + 1.0F;
      int k2 = i1;
      byte b0 = 0;
      int i7 = method807((long)b0 << 32 | k2 & 4294967295L);
      byte b2 = 0;
      byte b1 = 0;
      int j7 = method807((long)b1 << 32 | b2 & 4294967295L);
      float f19 = 3.5F;
      int i3 = j7;
      int l2 = i7;
      float f18 = f68;
      float f17 = f67;
      float f16 = f66;
      float f15 = f65;
      float f14 = f64;
      Matrix4f matrix4f1 = matrix4f;
      method804(
         matrix4f1,
         (long)Float.floatToRawIntBits(f14) << 32 | Float.floatToRawIntBits(f15) & 4294967295L,
         (long)Float.floatToRawIntBits(f16) << 32 | Float.floatToRawIntBits(f17) & 4294967295L,
         f18,
         (long)l2 << 32 | i3 & 4294967295L,
         f19
      );
      if (f9 > 0.01F) {
         float f25 = 1.0F;
         int k3 = l;
         int j3 = k;
         float f24 = f7;
         float f23 = f3;
         float f22 = f2;
         float f21 = f1;
         float f20 = f;
         Matrix4f matrix4f2 = matrix4f;
         method804(
            matrix4f2,
            (long)Float.floatToRawIntBits(f20) << 32 | Float.floatToRawIntBits(f21) & 4294967295L,
            (long)Float.floatToRawIntBits(f22) << 32 | Float.floatToRawIntBits(f23) & 4294967295L,
            f24,
            (long)j3 << 32 | k3 & 4294967295L,
            f25
         );
         f64 = f + f9;
         f65 = f1 + f9;
         f66 = f2 - f9 * 2.0F;
         f67 = f3 - f9 * 2.0F;
         f68 = Math.max(0.0F, f7 - f9);
         float f31 = 1.0F;
         int i4 = j;
         int l3 = i;
         float f30 = f68;
         float f29 = f67;
         float f28 = f66;
         float f27 = f65;
         float f26 = f64;
         Matrix4f matrix4f3 = matrix4f;
         method804(
            matrix4f3,
            (long)Float.floatToRawIntBits(f26) << 32 | Float.floatToRawIntBits(f27) & 4294967295L,
            (long)Float.floatToRawIntBits(f28) << 32 | Float.floatToRawIntBits(f29) & 4294967295L,
            f30,
            (long)l3 << 32 | i4 & 4294967295L,
            f31
         );
      } else {
         float f37 = 1.0F;
         int k4 = j;
         int j4 = i;
         float f36 = f7;
         float f35 = f3;
         float f34 = f2;
         float f33 = f1;
         float f32 = f;
         Matrix4f matrix4f4 = matrix4f;
         method804(
            matrix4f4,
            (long)Float.floatToRawIntBits(f32) << 32 | Float.floatToRawIntBits(f33) & 4294967295L,
            (long)Float.floatToRawIntBits(f34) << 32 | Float.floatToRawIntBits(f35) & 4294967295L,
            f36,
            (long)j4 << 32 | k4 & 4294967295L,
            f37
         );
      }

      float f10 = f9 + 1.0F;
      float f11 = Math.max(1.0F, f2 - f10 * 2.0F);
      float f12 = Math.max(1.0F, f3 - f10 * 2.0F);
      float f13 = Math.max(0.0F, f7 - f10);
      byte b9;
      float f61;
      float f62;
      if (flag1) {
         float f59 = 26.0F;
         byte b7 = 0;
         f62 = 1.0F;
         f61 = f59;
         b9 = b7;
      } else {
         float f60 = 26.0F;
         byte b8 = 0;
         f62 = 0.5F;
         f61 = f60;
         b9 = b8;
      }

      int l4 = (int)(f61 * f62);
      byte b3 = b9;
      int j1 = method807((long)b3 << 32 | l4 & 4294967295L);
      f64 = f + f10;
      f65 = f1 + f10;
      byte b5 = 0;
      byte b4 = 0;
      i7 = method807((long)b4 << 32 | b5 & 4294967295L);
      float f43 = 1.0F;
      int j5 = j1;
      int i5 = i7;
      float f42 = f13;
      float f41 = f12;
      float f40 = f11;
      float f39 = f65;
      float f38 = f64;
      Matrix4f matrix4f5 = matrix4f;
      method804(
         matrix4f5,
         (long)Float.floatToRawIntBits(f38) << 32 | Float.floatToRawIntBits(f39) & 4294967295L,
         (long)Float.floatToRawIntBits(f40) << 32 | Float.floatToRawIntBits(f41) & 4294967295L,
         f42,
         (long)i5 << 32 | j5 & 4294967295L,
         f43
      );
      int l5 = Math.min(255, (int)(this.highlight.getFloat() * (0.5F + 0.5F * f5)));
      int k5 = 16777215;
      int k1 = method807((long)k5 << 32 | l5 & 4294967295L);
      f64 = f + f10;
      f65 = f1 + f10;
      byte b6 = 0;
      int i6 = 16777215;
      j7 = method807((long)i6 << 32 | b6 & 4294967295L);
      float f49 = 1.0F;
      int k6 = j7;
      int j6 = k1;
      float f48 = f13;
      float f47 = f12;
      float f46 = f11;
      float f45 = f65;
      float f44 = f64;
      Matrix4f matrix4f6 = matrix4f;
      method804(
         matrix4f6,
         (long)Float.floatToRawIntBits(f44) << 32 | Float.floatToRawIntBits(f45) & 4294967295L,
         (long)Float.floatToRawIntBits(f46) << 32 | Float.floatToRawIntBits(f47) & 4294967295L,
         f48,
         (long)j6 << 32 | k6 & 4294967295L,
         f49
      );
      Text text = var2.getMessage();
      int l6;
      if (!flag1) {
         l6 = -6645094;
      } else if (flag) {
         l6 = -1;
      } else {
         l6 = -1250068;
      }

      int l1 = l6;
      int i2 = (int)(f + f2 / 2.0F) - mc.textRenderer.getWidth(text) / 2;
      int j2 = (int)(f1 + (f3 - 8.0F) / 2.0F) + 1;
      var1.drawText(mc.textRenderer, text, i2, j2, l1, this.textShadow.getValue());
      return true;
   }

   private static void method804(Matrix4f var0, long var1, long var3, float var5, long var6, float var8) {
      float f15 = Float.intBitsToFloat((int)(var1 >> 32));
      float var2 = Float.intBitsToFloat((int)var1);
      float f13 = f15;
      f15 = Float.intBitsToFloat((int)(var3 >> 32));
      float var4 = Float.intBitsToFloat((int)var3);
      float f14 = f15;
      int j4 = (int)(var6 >> 32);
      int var7 = (int)var6;
      int k3 = j4;
      if (!(f14 <= 0.0F) && !(var4 <= 0.0F)) {
         float f = Math.max(0.0F, Math.min(var5, Math.min(f14, var4) / 2.0F));
         float f1 = Math.max(0.35F, Math.min(var8, f));
         RenderSystem.enableBlend();
         RenderSystem.defaultBlendFunc();
         RenderSystem.disableCull();
         RenderSystem.setShader(GameRenderer::getPositionColorProgram);
         if (f < 0.75F) {
            BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            method805(bufferbuilder.vertex(var0, f13, var2 + var4, 0.0F), var7);
            method805(bufferbuilder.vertex(var0, f13 + f14, var2 + var4, 0.0F), var7);
            method805(bufferbuilder.vertex(var0, f13 + f14, var2, 0.0F), k3);
            method805(bufferbuilder.vertex(var0, f13, var2, 0.0F), k3);
            BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
         } else {
            int i = Math.max(8, (int)Math.ceil(f) * 5);
            int j = 4 * (i + 1);
            float[] afloat = new float[j + 1];
            float[] afloat1 = new float[j + 1];
            float[] afloat2 = new float[j + 1];
            float[] afloat3 = new float[j + 1];
            float f2 = f - f1;
            int k = 0;

            for (int l = 0; l < 4; l++) {
               float f3;
               float f4;
               float f5;
               switch (l) {
                  case 0:
                     f3 = f13 + f;
                     f4 = var2 + f;
                     f5 = (float) Math.PI;
                     break;
                  case 1:
                     f3 = f13 + f14 - f;
                     f4 = var2 + f;
                     f5 = (float) (Math.PI * 3.0 / 2.0);
                     break;
                  case 2:
                     f3 = f13 + f14 - f;
                     f4 = var2 + var4 - f;
                     f5 = 0.0F;
                     break;
                  default:
                     f3 = f13 + f;
                     f4 = var2 + var4 - f;
                     f5 = (float) (Math.PI / 2);
               }

               for (int i1 = 0; i1 <= i; i1++) {
                  float f6 = f5 + (float) (Math.PI / 2) * i1 / i;
                  float f7 = (float)Math.cos(f6);
                  float f8 = (float)Math.sin(f6);
                  afloat[k] = f3 + f7 * f;
                  afloat1[k] = f4 + f8 * f;
                  afloat2[k] = f3 + f7 * f2;
                  afloat3[k] = f4 + f8 * f2;
                  k++;
               }
            }

            afloat[j] = afloat[0];
            afloat1[j] = afloat1[0];
            afloat2[j] = afloat2[0];
            afloat3[j] = afloat3[0];
            BufferBuilder bufferbuilder1 = Tessellator.getInstance().begin(DrawMode.TRIANGLE_FAN, VertexFormats.POSITION_COLOR);
            VertexConsumer vertexconsumer = bufferbuilder1.vertex(var0, f13 + f14 / 2.0F, var2 + var4 / 2.0F, 0.0F);
            float f9 = 0.5F;
            int k1 = var7;
            int j1 = k3;
            method805(vertexconsumer, method806((long)j1 << 32 | k1 & 4294967295L, f9));

            for (int l3 = 0; l3 <= j; l3++) {
               VertexConsumer vertexconsumer1 = bufferbuilder1.vertex(var0, afloat2[l3], afloat3[l3], 0.0F);
               float f10 = (afloat3[l3] - var2) / var4;
               int i2 = var7;
               int l1 = k3;
               method805(vertexconsumer1, method806((long)l1 << 32 | i2 & 4294967295L, f10));
            }

            BufferRenderer.drawWithGlobalProgram(bufferbuilder1.end());
            BufferBuilder bufferbuilder2 = Tessellator.getInstance().begin(DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);

            for (int i4 = 0; i4 <= j; i4++) {
               VertexConsumer vertexconsumer2 = bufferbuilder2.vertex(var0, afloat2[i4], afloat3[i4], 0.0F);
               float f11 = (afloat3[i4] - var2) / var4;
               int k2 = var7;
               int j2 = k3;
               method805(vertexconsumer2, method806((long)j2 << 32 | k2 & 4294967295L, f11));
               VertexConsumer vertexconsumer3 = bufferbuilder2.vertex(var0, afloat[i4], afloat1[i4], 0.0F);
               float f12 = (afloat1[i4] - var2) / var4;
               int i3 = var7;
               int l2 = k3;
               int k4 = method806((long)l2 << 32 | i3 & 4294967295L, f12);
               byte b0 = 0;
               int j3 = k4;
               method805(vertexconsumer3, method807((long)j3 << 32 | b0 & 4294967295L));
            }

            BufferRenderer.drawWithGlobalProgram(bufferbuilder2.end());
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
         }
      }
   }

   private static void method805(VertexConsumer var0, int var1) {
      float f = (var1 >> 24 & 0xFF) / 255.0F;
      float f1 = (var1 >> 16 & 0xFF) / 255.0F;
      float f2 = (var1 >> 8 & 0xFF) / 255.0F;
      float f3 = (var1 & 0xFF) / 255.0F;
      var0.color(f1, f2, f3, f);
   }

   private static int method806(long var0, float var2) {
      int l = (int)(var0 >> 32);
      int var1 = (int)var0;
      int k = l;
      var2 = Math.max(0.0F, Math.min(1.0F, var2));
      float f = var2;
      int j = var1;
      int i = k;
      return method810((long)i << 32 | j & 4294967295L, f);
   }

   private static int method807(long var0) {
      int j = (int)(var0 >> 32);
      int var1 = (int)var0;
      int i = j;
      return (var1 & 0xFF) << 24 | i & 16777215;
   }

   private static int method808(int var0, float var1) {
      int i = var0 >> 24 & 0xFF;
      i = Math.max(0, Math.min(255, Math.round(i * var1)));
      return i << 24 | var0 & 16777215;
   }

   private static Color method809(Color var0, Color var1, float var2) {
      var2 = Math.max(0.0F, Math.min(1.0F, var2));
      return new Color(
         Math.round(var0.getRed() + (var1.getRed() - var0.getRed()) * var2),
         Math.round(var0.getGreen() + (var1.getGreen() - var0.getGreen()) * var2),
         Math.round(var0.getBlue() + (var1.getBlue() - var0.getBlue()) * var2),
         Math.round(var0.getAlpha() + (var1.getAlpha() - var0.getAlpha()) * var2)
      );
   }

   private static int method810(long var0, float var2) {
      int j3 = (int)(var0 >> 32);
      int var1 = (int)var0;
      int i3 = j3;
      int i = i3 >> 24 & 0xFF;
      int j = i3 >> 16 & 0xFF;
      int k = i3 >> 8 & 0xFF;
      int l = i3 & 0xFF;
      int i1 = var1 >> 24 & 0xFF;
      int j1 = var1 >> 16 & 0xFF;
      int k1 = var1 >> 8 & 0xFF;
      int l1 = var1 & 0xFF;
      int i2 = Math.round(i + (i1 - i) * var2);
      int j2 = Math.round(j + (j1 - j) * var2);
      int k2 = Math.round(k + (k1 - k) * var2);
      int l2 = Math.round(l + (l1 - l) * var2);
      return i2 << 24 | j2 << 16 | k2 << 8 | l2;
   }

   private static Color method811(Color var0, int var1) {
      return new Color(Math.min(255, var0.getRed() + var1), Math.min(255, var0.getGreen() + var1), Math.min(255, var0.getBlue() + var1), var0.getAlpha());
   }

   private static Color method812(Color var0, int var1) {
      return new Color(Math.max(0, var0.getRed() - var1), Math.max(0, var0.getGreen() - var1), Math.max(0, var0.getBlue() - var1), var0.getAlpha());
   }

   private static Color method813(Color var0, float var1) {
      return new Color(
         Math.round(var0.getRed() * var1), Math.round(var0.getGreen() * var1), Math.round(var0.getBlue() * var1), Math.round(var0.getAlpha() * 0.75F)
      );
   }

   public enum BlurType {
      Box,
      Tent,
      Gaussian,
      Kawase,
      Radial;
   }
}
