package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.Animation;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.Easing;
import dev.asahikawa.recovered.GuiButton;
import dev.asahikawa.recovered.GuiComponent;
import dev.asahikawa.recovered.NamedFeature;
import dev.asahikawa.recovered.module.ClickGuiModule;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.DrawContext;

public class Type032 extends NamedFeature {
   private final List<Type043> Z0Wq6aTd = new ArrayList<>();
   private final ClientModule.Category yD7822fP0;
   public boolean hOoHe6c;
   protected DrawContext field_3HPS8;
   private int tmo2k6;
   private int field_2k6033r;
   private float o1cOn;
   private float Z33Y8y6I9;
   private float A2nfVvwI;
   private float field_6JHSj2qQ;
   private final Animation field_6LMsC0 = new Animation();
   private final Animation field_9U3FEl2kJ = new Animation();
   private final Animation jfZgP = new Animation();
   private final Animation KHajOzMo = new Animation();
   private int gE79e5mT;
   private int dvr0bi49S;
   private int field_783wu;
   private int field_4xFTC;
   private boolean A6lJnZRMo;
   private boolean field_6q811bg = false;
   protected double field_2A61tYjZQ;

   public Type032(String var1, ClientModule.Category var2, int var3, int var4, boolean var5) {
      super(var1);
      this.yD7822fP0 = var2;
      this.method698(var3);
      this.method701(var4);
      this.o1cOn = this.tmo2k6;
      this.Z33Y8y6I9 = this.field_2k6033r;
      if (ClickGuiModule.method613() != null) {
         this.method704(ClickGuiModule.method613().moduleButtonWidth.getInt());
         this.method705(ClickGuiModule.method613().categoryBarHeight.getInt() + 5);
      } else {
         this.method704(93);
         this.method705(18);
      }

      this.A6lJnZRMo = var5;
      this.method289();
   }

   public void method289() {
   }

   private void method341(long var1) {
      int j = (int)(var1 >> 32);
      int var2 = (int)var1;
      int i = j;
      if (this.hOoHe6c) {
         this.tmo2k6 = this.gE79e5mT + i;
         this.field_2k6033r = this.dvr0bi49S + var2;
         this.o1cOn = this.tmo2k6;
         this.Z33Y8y6I9 = this.field_2k6033r;
      }
   }

   private void method691() {
      if (ClickGuiModule.method613().scrollAnim.getValue() && !this.hOoHe6c) {
         int i = Math.max(1, ClickGuiModule.method613().scrollAnimLength.getInt());
         Easing easing = ClickGuiModule.method613().scrollAnimEasing.getValue();
         this.o1cOn = (float)this.field_6LMsC0.method1843(this.tmo2k6, i, easing);
         this.Z33Y8y6I9 = (float)this.field_9U3FEl2kJ.method1843(this.field_2k6033r, i, easing);
      } else {
         this.o1cOn = this.tmo2k6;
         this.Z33Y8y6I9 = this.field_2k6033r;
         this.field_6LMsC0.NaS2 = this.tmo2k6;
         this.field_6LMsC0.field_8z31PK63 = this.tmo2k6;
         this.field_9U3FEl2kJ.NaS2 = this.field_2k6033r;
         this.field_9U3FEl2kJ.field_8z31PK63 = this.field_2k6033r;
      }
   }

   protected double method692() {
      return this.method699() / 10.0;
   }

   public void method378(DrawContext var1, int var2, int var3, float var4) {
      boolean flag;
      int i;
      int j;
      float f;
      double d0;
      boolean flag2;
      label96: {
         this.field_3HPS8 = var1;
         flag = ClickGuiModule.method613().uI.getValue() == ClickGuiModule.Ui.Purple;
         int k2 = var3;
         int j2 = var2;
         this.method341((long)j2 << 32 | k2 & 4294967295L);
         this.method691();
         i = this.method696();
         j = this.method699();
         f = this.fre9() - 2.0F;
         d0 = this.jfZgP.method1843(this.A6lJnZRMo ? 1.0 : 0.0, 200L, Easing.CubicInOut);
         this.field_2A61tYjZQ = d0;
         if (!this.hOoHe6c) {
            int i3 = var3;
            int l2 = var2;
            if (this.method713((long)l2 << 32 | i3 & 4294967295L)) {
               flag2 = true;
               break label96;
            }
         }

         flag2 = false;
      }

      boolean flag1 = flag2;
      double d1 = this.KHajOzMo.method1843(flag1 ? 1.0 : 0.0, 130L, Easing.CubicInOut);
      float f1 = (float)(f * d0);
      int k = ClickGuiModule.method613().categoryWidth.getInt();
      float f2 = i + ((float)this.field_783wu - k) / 2.0F;
      float f3 = j;
      float f4 = k;
      float f5 = this.field_4xFTC - 5.0F;
      double d2 = this.method692();
      int l = ClickGuiModule.method613().topAlpha.getInt();
      if (ClickGuiModule.method613().colorMode.getValue() == ClickGuiModule.ColorMode.Spectrum) {
         DrawUtil.method554(var1.getMatrices(), f2, f3, f4, f5, ClickGuiModule.method613().method617(), ClickGuiModule.method613().method618(), l);
      } else {
         Color color = ColorUtil.method519(ClickGuiModule.method613().method76(d2), l);
         DrawUtil.method551(var1.getMatrices(), f2, f3, f4, f5, color);
      }

      if (!flag) {
         DrawUtil.method549(var1.getMatrices(), f2, f3, f4, f5, new Color(0, 0, 0, 0), new Color(ClickGuiModule.method613().hoverColor.getValue().getRGB()));
      }

      if (d0 > 0.01) {
         if (ClickGuiModule.method613().backGround.g55D5fC) {
            DrawUtil.method551(
               var1.getMatrices(),
               i,
               (float)j + this.field_4xFTC - 5.0F,
               this.field_783wu,
               j + this.field_4xFTC + f1 - ((float)j + this.field_4xFTC - 5.0F),
               ColorUtil.method519(ClickGuiModule.method613().backGround.getValue(), ClickGuiModule.method613().backgroundAlpha.getInt())
            );
            if (!flag) {
               DrawUtil.method549(
                  var1.getMatrices(),
                  i,
                  (float)j + this.field_4xFTC - 5.0F,
                  this.field_783wu,
                  j + this.field_4xFTC + f1 - ((float)j + this.field_4xFTC - 5.0F),
                  new Color(0, 0, 0, 0),
                  new Color(ClickGuiModule.method613().hoverColor.getValue().getRGB())
               );
            }
         }

         if (ClickGuiModule.method613().line.getValue()) {
            float f19 = (float)j + this.field_4xFTC - 5.0F;
            float f6 = j + this.field_4xFTC + f1;
            double d3 = 0.25;
            float f8 = 1.0F;
            float f9 = i;
            float f10 = i + this.field_783wu;
            int i1 = ClickGuiModule.method613().topAlpha.getInt();
            if (ClickGuiModule.method613().colorMode.getValue() == ClickGuiModule.ColorMode.Spectrum) {
               DrawUtil.method554(var1.getMatrices(), f9, f19, f8, f6 - f19, ClickGuiModule.method613().method617(), ClickGuiModule.method613().method618(), i1);
               DrawUtil.method554(
                  var1.getMatrices(), f10 - f8, f19, f8, f6 - f19, ClickGuiModule.method613().method617(), ClickGuiModule.method613().method618(), i1
               );
            } else {
               float f11 = 2.0F;
               DrawUtil.method553(
                  var1.getMatrices(), f9, f19, f8, f6 - f19, f11, var3x -> ColorUtil.method520(ClickGuiModule.method613().method76(var3x * d3).getRGB(), i1)
               );
               DrawUtil.method553(
                  var1.getMatrices(),
                  f10 - f8,
                  f19,
                  f8,
                  f6 - f19,
                  f11,
                  var3x -> ColorUtil.method520(ClickGuiModule.method613().method76(var3x * d3).getRGB(), i1)
               );
            }

            int l4 = ColorUtil.method520(ClickGuiModule.method613().method76(f6 * d3).getRGB(), i1);
            DrawUtil.method541(var1.getMatrices(), f9, f6, f10, f6 + f8, l4);
         }
      }

      float f20 = f5;
      float f21 = FontManager.method182() && FontManager.field_18LrfxnG != null ? FontManager.field_18LrfxnG.getFontHeight() : 9.0F;
      float f22 = f3 + (f20 - f21) / 2.0F + ClickGuiModule.method613().titleOffset.getInt();
      if (flag) {
         this.method717(this.getName(), f2 + 2.0F, f22, -1);
         float f24 = f2 + f4 - 8.0F;
         int i5 = ClickGuiModule.method613().gear.getValue().getRGB();
         float f14 = (float)d0;
         int j3 = i5;
         float f13 = f22;
         float f12 = f24;
         this.method712((long)Float.floatToRawIntBits(f12) << 32 | Float.floatToRawIntBits(f13) & 4294967295L, j3, f14);
      } else {
         if (FontManager.m12h1pRj != null) {
            float f7 = f3 + (f20 - FontManager.m12h1pRj.getFontHeight()) / 2.0F;
            FontManager.m12h1pRj.drawString(var1.getMatrices(), this.yD7822fP0.getIcon(), f2 + 6.0F, f7, GuiButton.O47L0QMcm);
         }

         String s1 = this.getName();
         float f25 = f2 + 20.0F;
         float f26 = (float)d1;
         float f18 = f21;
         float f17 = f26;
         int k3 = GuiButton.O47L0QMcm;
         float f16 = f22;
         float f15 = f25;
         String s = s1;
         this.method711(
            s,
            (long)Float.floatToRawIntBits(f15) << 32 | Float.floatToRawIntBits(f16) & 4294967295L,
            k3,
            (long)Float.floatToRawIntBits(f17) << 32 | Float.floatToRawIntBits(f18) & 4294967295L
         );
      }

      if (d0 > 0.01) {
         int l3 = i - 1;
         int i4 = (int)((float)j + this.field_4xFTC - 6.0F);
         int j4 = i + this.field_783wu + 1;
         int k4 = (int)Math.round((double)(j + this.field_4xFTC) + f1) + 1;
         var1.enableScissor(l3, i4, j4, k4);
         float f23 = this.method699() + this.method385() - 3.0F + this.method715();

         for (Type043 type043 : this.method709()) {
            if (!type043.method706()) {
               type043.method1035(i + 1.0F, f23);
               type043.method704(this.method703() - 2);
               if (!(type043.j5kI0xkH > 0.0) && !type043.field_1X6co2Vs) {
                  type043.method378(var1, var2, var3, var4);
               } else {
                  int j1 = (int)type043.FqxwxK7 - 1;
                  int k1 = (int)type043.h93pkM0Wz - 1;
                  int l1 = (int)(type043.FqxwxK7 + type043.method703() + 1.0F);
                  int i2 = (int)(f23 + type043.rowHeight() + method714() + type043.j5kI0xkH) + 1;
                  var1.enableScissor(j1, k1, l1, i2);
                  type043.method378(var1, var2, var3, var4);
                  var1.disableScissor();
               }

               f23 += type043.rowHeight() + method714() + (float)type043.j5kI0xkH;
            }
         }

         var1.disableScissor();
      }
   }

   public void method379(int var1, int var2, int var3) {
      if (var3 == 0) {
         int j = var2;
         int i = var1;
         if (this.method713((long)i << 32 | j & 4294967295L)) {
            if (ClickGuiModule.method613().mouseMove.getValue()) {
               this.method698(this.method696());
               this.method701(this.method699());
               this.o1cOn = this.tmo2k6;
               this.Z33Y8y6I9 = this.field_2k6033r;
               this.field_6LMsC0.NaS2 = this.tmo2k6;
               this.field_6LMsC0.field_8z31PK63 = this.tmo2k6;
               this.field_9U3FEl2kJ.NaS2 = this.field_2k6033r;
               this.field_9U3FEl2kJ.field_8z31PK63 = this.field_2k6033r;
            }

            this.gE79e5mT = this.method696() - var1;
            this.dvr0bi49S = this.method699() - var2;
            Type050.method1179().method1189().forEach(var0 -> {
               if (var0.hOoHe6c) {
                  var0.hOoHe6c = false;
               }
            });
            this.hOoHe6c = true;
            return;
         }
      }

      if (var3 == 1) {
         int l = var2;
         int k = var1;
         if (this.method713((long)k << 32 | l & 4294967295L)) {
            Type032 type0322;
            boolean flag;
            if (!this.A6lJnZRMo) {
               Type032 type032 = this;
               flag = true;
               type0322 = type032;
            } else {
               Type032 type0321 = this;
               flag = false;
               type0322 = type0321;
            }

            type0322.A6lJnZRMo = flag;
            GuiComponent.method1036();
            return;
         }
      }

      if (this.A6lJnZRMo) {
         this.method709().forEach(var3x -> var3x.method379(var1, var2, var3));
      }
   }

   public void method381(int var1, int var2, int var3) {
      if (var3 == 0) {
         this.hOoHe6c = false;
      }

      if (this.A6lJnZRMo) {
         this.method709().forEach(var3x -> var3x.method381(var1, var2, var3));
      }
   }

   public void method693(char var1, int var2) {
      if (this.A6lJnZRMo) {
         this.method709().forEach(var2x -> var2x.method693(var1, var2));
      }
   }

   public void method694(int var1) {
      if (this.A6lJnZRMo) {
         this.method709().forEach(var1x -> var1x.method694(var1));
      }
   }

   public void method695(Type043 var1) {
      this.Z0Wq6aTd.add(var1);
   }

   public int method696() {
      return (int)(this.o1cOn + this.A2nfVvwI);
   }

   public int method697() {
      return this.tmo2k6;
   }

   public void method698(int var1) {
      this.tmo2k6 = var1;
   }

   public int method699() {
      return (int)(this.Z33Y8y6I9 + this.field_6JHSj2qQ);
   }

   public int method700() {
      return this.field_2k6033r;
   }

   public void method701(int var1) {
      this.field_2k6033r = var1;
   }

   public void method702(int var1, int var2) {
      this.o1cOn = var1;
      this.Z33Y8y6I9 = var2;
      this.field_6LMsC0.NaS2 = var1;
      this.field_6LMsC0.field_8z31PK63 = var1;
      this.field_9U3FEl2kJ.NaS2 = var2;
      this.field_9U3FEl2kJ.field_8z31PK63 = var2;
   }

   public int method703() {
      return this.field_783wu;
   }

   public void method704(int var1) {
      this.field_783wu = var1;
   }

   public int method385() {
      return this.field_4xFTC;
   }

   public void method705(int var1) {
      this.field_4xFTC = var1;
   }

   public boolean method706() {
      return this.field_6q811bg;
   }

   public void DyfdmL4(boolean var1) {
      this.field_6q811bg = var1;
   }

   public float method707() {
      float f4 = this.field_4xFTC;
      float f2;
      float f3;
      if (this.A6lJnZRMo) {
         float f = f4;
         f3 = this.fre9();
         f2 = f;
      } else {
         float f1 = f4;
         f3 = 0.0F;
         f2 = f1;
      }

      return f2 + f3;
   }

   public boolean method708(int var1, int var2) {
      boolean flag;
      if (var1 >= this.method696() && var1 <= this.method696() + this.field_783wu && var2 >= this.method699() && var2 <= this.method699() + this.method707()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public boolean Fuhpk() {
      return this.A6lJnZRMo;
   }

   public final List<Type043> method709() {
      return this.Z0Wq6aTd;
   }

   public void method710(float var1, float var2) {
      this.A2nfVvwI = var1;
      this.field_6JHSj2qQ = var2;
   }

   private void method711(String var1, long var2, int var4, long var5) {
      float f4 = Float.intBitsToFloat((int)(var2 >> 32));
      float var3 = Float.intBitsToFloat((int)var2);
      float f2 = f4;
      f4 = Float.intBitsToFloat((int)(var5 >> 32));
      float var6 = Float.intBitsToFloat((int)var5);
      float f3 = f4;
      if (f3 <= 0.01F) {
         this.method717(var1, f2, var3, var4);
      } else {
         float f = 1.0F + 0.03F * f3;
         float f1 = var3 + var6 / 2.0F;
         this.field_3HPS8.getMatrices().push();
         this.field_3HPS8.getMatrices().translate(f2, f1, 0.0);
         this.field_3HPS8.getMatrices().scale(f, f, 1.0F);
         this.field_3HPS8.getMatrices().translate(-f2, -f1, 0.0);
         this.method717(var1, f2, var3, var4);
         this.field_3HPS8.getMatrices().pop();
      }
   }

   private void method712(long var1, int var3, float var4) {
      float f3 = Float.intBitsToFloat((int)(var1 >> 32));
      float var2 = Float.intBitsToFloat((int)var1);
      float f2 = f3;
      int i = var3 >>> 24 & 0xFF;
      float f = var4 < 0.5F ? 1.0F - var4 * 2.0F : 0.0F;
      float f1 = var4 < 0.5F ? 0.0F : (var4 - 0.5F) * 2.0F;
      if (f > 0.01F) {
         this.method717("+", f2, var2, ColorUtil.method520(var3, Math.round(i * f)));
      }

      if (f1 > 0.01F) {
         this.method717("-", f2, var2, ColorUtil.method520(var3, Math.round(i * f1)));
      }
   }

   private boolean method713(long var1) {
      int k1 = (int)(var1 >> 32);
      int var2 = (int)var1;
      int j1 = k1;
      int i = ClickGuiModule.method613().categoryWidth.getInt();
      int j = Math.round(this.method696() + ((float)this.method703() - i) / 2.0F);
      int k = this.method699();
      int l = i;
      int i1 = this.method385() - 5;
      return j1 >= j && j1 <= j + l && var2 >= k && var2 <= k + i1;
   }

   private static float method714() {
      ClickGuiModule clickguimodule = ClickGuiModule.method613();
      float f;
      if (clickguimodule != null && clickguimodule.uI.getValue() == ClickGuiModule.Ui.Purple) {
         f = 1.0F;
      } else {
         f = 1.5F;
      }

      return f;
   }

   protected float method715() {
      return 0.0F;
   }

   protected double xgUYAXiuD() {
      return this.field_2A61tYjZQ;
   }

   protected float fre9() {
      float f = this.method715();

      for (Type043 type043 : this.method709()) {
         type043.method380();
         Animation animation2;
         double d1;
         if (type043.field_1X6co2Vs) {
            Animation animation = type043.field_22n56b;
            d1 = 1.0;
            animation2 = animation;
         } else {
            Animation animation1 = type043.field_22n56b;
            d1 = 0.0;
            animation2 = animation1;
         }

         double d0 = animation2.method1843(d1, 200L, Easing.CubicInOut);
         type043.j5kI0xkH = type043.Asxg1116() * d0;
         f += type043.rowHeight() + method714() + (float)type043.j5kI0xkH;
      }

      return f;
   }

   protected void method716(String var1, double var2, double var4, Color var6) {
      this.method717(var1, var2, var4, var6.hashCode());
   }

   protected void method717(String var1, double var2, double var4, int var6) {
      boolean flag = FontManager.method183();
      if (FontManager.method182() && FontManager.field_18LrfxnG != null) {
         FontManager.field_18LrfxnG.drawString(this.field_3HPS8.getMatrices(), var1, (int)var2, (int)var4, var6, flag);
      } else {
         this.field_3HPS8.drawText(mc.textRenderer, var1, (int)var2, (int)var4, var6, flag);
      }
   }
}
