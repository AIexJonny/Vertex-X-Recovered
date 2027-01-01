package dev.asahikawa.recovered.other;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.Animation;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.Easing;
import dev.asahikawa.recovered.GuiComponent;
import dev.asahikawa.recovered.NamedFeature;
import dev.asahikawa.recovered.module.ClickGuiModule;
import dev.asahikawa.recovered.module.HUDModule;
import java.awt.Color;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class Type066 extends Screen {
   private static final int eZy9 = 5;
   private static final int HBfWUAF = 8;
   private final Type032 aYW1s0Yjq;
   private boolean qD4q0;
   private HUDModule.Element OeDYx6;
   private boolean field_9l87M1U;
   private double field_1ol5P;
   private double field_922Vk8;
   private float[] rsTTV49Q;
   private float L0S0A;
   private boolean field_1c6L1e;
   private boolean a7zl4Mn;
   private HUDModule.Element Lc9Zzwj;
   private long uOC80bPI;
   private float field_5GJYO;
   private float field_2TPjirDf5;
   private boolean vpn8c3;
   private final Animation field_2V7Yp = new Animation();
   private final Map<HUDModule.Element, Animation> field_5OgoBW2n = new EnumMap<>(HUDModule.Element.class);
   private final Map<HUDModule.Element, Animation> Ck0m3B = new EnumMap<>(HUDModule.Element.class);

   public Type066() {
      super(Text.literal("HUD Editor"));
      this.aYW1s0Yjq = new Type032("HUD", ClientModule.Category.HUD, 85, 10, true) {
         @Override
         public void method289() {
            if (Frog.MODULE != null) {
               for (ClientModule clientmodule : Frog.MODULE.getModules()) {
                  if (clientmodule.getCategory() == ClientModule.Category.HUD) {
                     this.method695(new Type043(clientmodule));
                  }
               }
            }
         }
      };
      this.aYW1s0Yjq.method709().sort(Comparator.comparing(NamedFeature::getName));
      this.qD4q0 = Frog.MODULE != null;
   }

   public boolean shouldPause() {
      return false;
   }

   private static Color method1498(double var0) {
      ClickGuiModule clickguimodule = ClickGuiModule.method613();
      return clickguimodule == null ? new Color(189, 153, 255) : clickguimodule.method76(var0);
   }

   private static Animation method1499(Map<HUDModule.Element, Animation> var0, HUDModule.Element var1) {
      return var0.computeIfAbsent(var1, var0x -> new Animation());
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      HUDModule hudmodule = HUDModule.INSTANCE;
      MinecraftClient minecraftclient = MinecraftClient.getInstance();
      if (hudmodule != null) {
         GuiComponent.WN66asquJ = var1;
         hudmodule.method1369();
         if (!this.qD4q0 && Frog.MODULE != null) {
            this.aYW1s0Yjq.method289();
            this.aYW1s0Yjq.method709().sort(Comparator.comparing(NamedFeature::getName));
            this.qD4q0 = true;
         }

         int i = var1.getScaledWindowWidth();
         int j = var1.getScaledWindowHeight();
         float f = i / 2.0F;
         float f1 = j / 2.0F;
         int k = new Color(255, 255, 255, 102).getRGB();
         var1.fill((int)f, 0, (int)f + 1, j, k);
         var1.fill(0, (int)f1, i, (int)f1 + 1, k);
         HUDModule.Element hudmodule$element = null;

         for (HUDModule.Element hudmodule$element1 : HUDModule.Element.values()) {
            float[] afloat = hudmodule.method1355(hudmodule$element1);
            if (!(afloat[2] <= 0.5F) && !(afloat[3] <= 0.5F)) {
               if (!this.aYW1s0Yjq.method708(var2, var3) && this.method1504(afloat, var2, var3)) {
                  hudmodule$element = hudmodule$element1;
               }

               float f2 = Math.max(afloat[2], 4.0F);
               float f3 = Math.max(afloat[3], 4.0F);
               boolean flag = this.OeDYx6 == hudmodule$element1;
               DrawUtil.method541(var1.getMatrices(), afloat[0], afloat[1], afloat[0] + f2, afloat[1] + f3, new Color(0, 0, 0, 120).getRGB());
               double d0 = method1499(this.field_5OgoBW2n, hudmodule$element1).method1843(flag ? 1.0 : 0.0, 200L, Easing.CubicInOut);
               if (d0 > 0.02) {
                  float f14 = afloat[0];
                  float f15 = afloat[1];
                  int l = ColorUtil.method519(method1498(afloat[1]), (int)(255.0 * d0)).getRGB();
                  float f7 = f3;
                  float f6 = f2;
                  float f5 = f15;
                  float f4 = f14;
                  DrawContext drawcontext = var1;
                  this.method1502(
                     drawcontext,
                     (long)Float.floatToRawIntBits(f4) << 32 | Float.floatToRawIntBits(f5) & 4294967295L,
                     (long)Float.floatToRawIntBits(f6) << 32 | Float.floatToRawIntBits(f7) & 4294967295L,
                     l
                  );
               }

               boolean flag1 = this.method1504(afloat, var2, var3) && this.method1505(afloat, var2, var3);
               double d1 = method1499(this.Ck0m3B, hudmodule$element1)
                  .method1843(flag && this.field_9l87M1U ? 0.9 : (flag1 ? 0.4 : 0.2), 200L, Easing.CubicInOut);
               float f12 = afloat[0];
               float f13 = afloat[1];
               int i1 = ColorUtil.method519(method1498(afloat[1]), (int)(255.0 * d1)).getRGB();
               float f11 = f3;
               float f10 = f2;
               float f9 = f13;
               float f8 = f12;
               DrawContext drawcontext1 = var1;
               this.method1503(
                  drawcontext1,
                  (long)Float.floatToRawIntBits(f8) << 32 | Float.floatToRawIntBits(f9) & 4294967295L,
                  (long)Float.floatToRawIntBits(f10) << 32 | Float.floatToRawIntBits(f11) & 4294967295L,
                  i1
               );
            }
         }

         this.method1500(hudmodule$element);
         if (this.Lc9Zzwj != null) {
            this.method1501(var1, hudmodule.method1355(this.Lc9Zzwj), f);
         }

         if (this.OeDYx6 != null) {
            int j1 = ColorUtil.method519(method1498(0.0), 220).getRGB();
            float[] afloat1 = hudmodule.method1355(this.OeDYx6);
            if (this.field_1c6L1e) {
               int k1 = (int)afloat1[0];
               int i2 = (int)(afloat1[0] + afloat1[2]);
               var1.fill(k1 - 1, 0, k1, j, j1);
               var1.fill(i2, 0, i2 + 1, j, j1);
            }

            if (this.a7zl4Mn) {
               int l1 = (int)afloat1[1];
               int j2 = (int)(afloat1[1] + afloat1[3]);
               var1.fill(0, l1 - 1, i, l1, j1);
               var1.fill(0, j2, i, j2 + 1, j1);
            }
         }

         var1.drawText(minecraftclient.textRenderer, "拖动移动  |  拖右下角缩放  |  右键复位  |  ESC 退出", 6, 6, -1, true);
         this.aYW1s0Yjq.method378(var1, var2, var3, var4);
      }
   }

   private void method1500(HUDModule.Element var1) {
      if (this.Lc9Zzwj != var1) {
         this.Lc9Zzwj = var1;
         this.uOC80bPI = System.currentTimeMillis();
         this.vpn8c3 = false;
      }

      boolean flag1;
      if (this.Lc9Zzwj != null && System.currentTimeMillis() - this.uOC80bPI >= 250L) {
         flag1 = true;
      } else {
         flag1 = false;
      }

      boolean flag = flag1;
      Type066 type0662;
      Animation animation2;
      double d0;
      if (flag) {
         Animation animation = this.field_2V7Yp;
         Type066 type066 = this;
         d0 = 1.0;
         animation2 = animation;
         type0662 = type066;
      } else {
         Animation animation1 = this.field_2V7Yp;
         Type066 type0661 = this;
         d0 = 0.0;
         animation2 = animation1;
         type0662 = type0661;
      }

      type0662.field_2TPjirDf5 = (float)animation2.method1843(d0, 150L, Easing.CubicOut);
   }

   private void method1501(DrawContext var1, float[] var2, float var3) {
      double d0 = this.field_2TPjirDf5;
      if (!(d0 <= 0.02)) {
         String s = this.Lc9Zzwj.name();
         float f2;
         if (FontManager.field_18LrfxnG != null) {
            f2 = FontManager.field_18LrfxnG.getWidth(s);
         } else {
            f2 = MinecraftClient.getInstance().textRenderer.getWidth(s);
         }

         float f = f2;
         float f3;
         if (var2[0] + var2[2] / 2.0F > var3) {
            f3 = var2[0] - f - 2.0F;
         } else {
            f3 = var2[0] + var2[2] + 2.0F;
         }

         float f1 = f3;
         if (!this.vpn8c3) {
            this.field_5GJYO = f1;
            this.vpn8c3 = true;
         }

         this.field_5GJYO = this.field_5GJYO + (f1 - this.field_5GJYO) * 0.35F;
         int i = ColorUtil.method519(Color.WHITE, (int)(255.0 * d0)).getRGB();
         double d7 = this.field_5GJYO;
         double d8 = var2[1];
         DrawContext drawcontext2;
         String s3;
         double d5;
         double d6;
         int l;
         boolean flag;
         if (FontManager.field_18LrfxnG != null) {
            int j = i;
            double d2 = d8;
            double d1 = d7;
            String s1 = s;
            DrawContext drawcontext = var1;
            flag = true;
            l = j;
            d6 = d2;
            d5 = d1;
            s3 = s1;
            drawcontext2 = drawcontext;
         } else {
            int k = i;
            double d4 = d8;
            double d3 = d7;
            String s2 = s;
            DrawContext drawcontext1 = var1;
            flag = false;
            l = k;
            d6 = d4;
            d5 = d3;
            s3 = s2;
            drawcontext2 = drawcontext1;
         }

         Type031.method687(drawcontext2, s3, d5, d6, l, flag, true);
      }
   }

   private void method1502(DrawContext var1, long var2, long var4, int var6) {
      float f2 = Float.intBitsToFloat((int)(var2 >> 32));
      float var3 = Float.intBitsToFloat((int)var2);
      float f = f2;
      f2 = Float.intBitsToFloat((int)(var4 >> 32));
      float var5 = Float.intBitsToFloat((int)var4);
      float f1 = f2;
      int i = (int)f;
      int j = (int)var3;
      int k = (int)(f + f1);
      int l = (int)(var3 + var5);
      var1.fill(i, j, k, j + 1, var6);
      var1.fill(i, l - 1, k, l, var6);
      var1.fill(i, j, i + 1, l, var6);
      var1.fill(k - 1, j, k, l, var6);
   }

   private void method1503(DrawContext var1, long var2, long var4, int var6) {
      float f2 = Float.intBitsToFloat((int)(var2 >> 32));
      float var3 = Float.intBitsToFloat((int)var2);
      float f = f2;
      f2 = Float.intBitsToFloat((int)(var4 >> 32));
      float var5 = Float.intBitsToFloat((int)var4);
      float f1 = f2;
      int i = (int)(f + f1);
      int j = (int)(var3 + var5);

      for (int k = 1; k <= 8; k++) {
         var1.fill(i - k, j - k, i, j - k + 1, var6);
      }
   }

   private boolean method1504(float[] var1, double var2, double var4) {
      return var1[2] > 0.5F && var1[3] > 0.5F && var2 >= var1[0] && var2 <= var1[0] + var1[2] && var4 >= var1[1] && var4 <= var1[1] + var1[3];
   }

   private boolean method1505(float[] var1, double var2, double var4) {
      return var2 >= var1[0] + var1[2] - 8.0F && var4 >= var1[1] + var1[3] - 8.0F;
   }

   public boolean mouseClicked(double var1, double var3, int var5) {
      HUDModule hudmodule = HUDModule.INSTANCE;
      if (hudmodule == null) {
         return false;
      }

      if (this.aYW1s0Yjq.method708((int)var1, (int)var3)) {
         this.aYW1s0Yjq.method379((int)var1, (int)var3, var5);
         return true;
      }

      if (var5 == 1) {
         for (HUDModule.Element hudmodule$element1 : HUDModule.Element.values()) {
            if (this.method1504(hudmodule.method1355(hudmodule$element1), var1, var3)) {
               hudmodule.method1362(hudmodule$element1);
               return true;
            }
         }

         return false;
      } else {
         if (var5 == 0) {
            for (HUDModule.Element hudmodule$element : HUDModule.Element.values()) {
               float[] afloat = hudmodule.method1355(hudmodule$element);
               if (this.method1504(afloat, var1, var3)) {
                  this.OeDYx6 = hudmodule$element;
                  this.field_9l87M1U = this.method1505(afloat, var1, var3);
                  this.rsTTV49Q = new float[]{afloat[0], afloat[1], afloat[2], afloat[3]};
                  this.field_1ol5P = var1;
                  this.field_922Vk8 = var3;
                  this.L0S0A = hudmodule.method1361(hudmodule$element);
                  return true;
               }
            }
         }

         return super.mouseClicked(var1, var3, var5);
      }
   }

   public boolean mouseDragged(double var1, double var3, int var5, double var6, double var8) {
      HUDModule hudmodule = HUDModule.INSTANCE;
      if (this.aYW1s0Yjq.hOoHe6c) {
         return true;
      }

      if (hudmodule != null && this.OeDYx6 != null && this.rsTTV49Q != null) {
         float f = (float)(var1 - this.field_1ol5P);
         float f1 = (float)(var3 - this.field_922Vk8);
         if (this.field_9l87M1U) {
            float f2 = Math.max(16.0F, this.rsTTV49Q[2] + f);
            float f3 = Math.max(9.0F, this.rsTTV49Q[3] + f1);
            hudmodule.method1360(this.OeDYx6, this.rsTTV49Q[0], this.rsTTV49Q[1], this.rsTTV49Q[2], this.rsTTV49Q[3], f2, f3, this.L0S0A);
         } else {
            float f6 = this.rsTTV49Q[0] + f;
            float f7 = this.rsTTV49Q[1] + f1;
            float f4 = MinecraftClient.getInstance().getWindow().getScaledWidth() / 2.0F;
            float f5 = MinecraftClient.getInstance().getWindow().getScaledHeight() / 2.0F;
            this.field_1c6L1e = Math.abs(f6 + this.rsTTV49Q[2] / 2.0F - f4) <= 5.0F;
            this.a7zl4Mn = Math.abs(f7 + this.rsTTV49Q[3] / 2.0F - f5) <= 5.0F;
            if (this.field_1c6L1e) {
               f6 = f4 - this.rsTTV49Q[2] / 2.0F;
            }

            if (this.a7zl4Mn) {
               f7 = f5 - this.rsTTV49Q[3] / 2.0F;
            }

            hudmodule.method1359(this.OeDYx6, f6, f7, this.rsTTV49Q[2], this.rsTTV49Q[3]);
         }

         return true;
      } else {
         return super.mouseDragged(var1, var3, var5, var6, var8);
      }
   }

   public boolean mouseReleased(double var1, double var3, int var5) {
      this.aYW1s0Yjq.method381((int)var1, (int)var3, var5);
      this.OeDYx6 = null;
      this.rsTTV49Q = null;
      this.field_9l87M1U = false;
      this.field_1c6L1e = false;
      this.a7zl4Mn = false;
      return super.mouseReleased(var1, var3, var5);
   }

   public boolean keyPressed(int var1, int var2, int var3) {
      this.aYW1s0Yjq.method694(var1);
      return super.keyPressed(var1, var2, var3);
   }

   public boolean charTyped(char var1, int var2) {
      this.aYW1s0Yjq.method693(var1, var2);
      return super.charTyped(var1, var2);
   }

   public void close() {
      super.close();
      HUDModule hudmodule = HUDModule.INSTANCE;
      if (hudmodule != null) {
         hudmodule.hudEditor.setSilently(false);
      }
   }
}
