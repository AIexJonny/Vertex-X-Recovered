package dev.asahikawa.recovered;

import dev.asahikawa.recovered.module.ClickGuiModule;
import dev.asahikawa.recovered.other.DrawUtil;
import dev.asahikawa.recovered.other.Type032;
import dev.asahikawa.recovered.other.Type050;
import java.awt.Color;
import net.minecraft.client.gui.DrawContext;

public class GuiButton extends GuiComponent {
   private boolean field_5V4va3;
   public static int XiLYIAJ = -2007673515;
   public static int field_8B9g7KFl = 290805077;
   public static int Bdw137Bs6 = -5592406;
   public static int O47L0QMcm = -1;
   private final Animation field_2mpzgKP8F = new Animation();

   public GuiButton(String var1) {
      super(var1);
      this.method705(15);
   }

   protected double method1284(boolean var1) {
      Animation animation2;
      double d0;
      if (var1) {
         Animation animation = this.field_2mpzgKP8F;
         d0 = 1.0;
         animation2 = animation;
      } else {
         Animation animation1 = this.field_2mpzgKP8F;
         d0 = 0.0;
         animation2 = animation1;
      }

      return animation2.method1843(d0, 130L, Easing.CubicInOut);
   }

   protected Color method1285(double var1) {
      return new Color(0, 0, 0, 0);
   }

   protected int method1286(double var1) {
      int i = ClickGuiModule.method613().alpha.getInt();
      int j = ClickGuiModule.method613().hoverAlpha.getInt();
      return (int)Math.round(i + (j - i) * var1);
   }

   protected void method1287(boolean var1, Setting var2) {
      if (var1 && var2 != null && !var2.getDescription().isEmpty()) {
         Type050.V8sxcw(var2.getDescription());
      }
   }

   protected static void method1288(DrawContext var0, float var1, float var2, float var3, float var4, float var5, Color var6, Color var7) {
      float f = Math.max(0.0F, Math.min(1.0F, var5));
      float f1 = var3 * f;
      if (f1 <= 0.01F) {
         DrawUtil.method541(var0.getMatrices(), var1, var2, var1 + var3, var2 + var4, var6.getRGB());
      } else if (f1 >= var3 - 0.01F) {
         DrawUtil.method541(var0.getMatrices(), var1, var2, var1 + var3, var2 + var4, var7.getRGB());
      } else {
         DrawUtil.method541(var0.getMatrices(), var1, var2, var1 + f1, var2 + var4, var7.getRGB());
         DrawUtil.method541(var0.getMatrices(), var1 + f1, var2, var1 + var3, var2 + var4, var6.getRGB());
      }
   }

   @Override
   public void method378(DrawContext var1, int var2, int var3, float var4) {
      boolean flag = this.method1290(var2, var3);
      float f = this.method1038(this.h93pkM0Wz, this.Hp1TqA - 0.5F);
      this.method717(this.getName(), this.FqxwxK7 + 2.3F, f, Bdw137Bs6);
   }

   @Override
   public void method379(int var1, int var2, int var3) {
      if (var3 == 0 && this.method1290(var1, var2)) {
         this.method1289();
      }
   }

   public void method1289() {
      GuiButton guibutton2;
      boolean flag;
      if (!this.field_5V4va3) {
         GuiButton guibutton = this;
         flag = true;
         guibutton2 = guibutton;
      } else {
         GuiButton guibutton1 = this;
         flag = false;
         guibutton2 = guibutton1;
      }

      guibutton2.field_5V4va3 = flag;
      this.method391();
      this.method891();
   }

   protected void method891() {
      method1036();
   }

   public void method391() {
   }

   public boolean WJ7R() {
      return this.field_5V4va3;
   }

   @Override
   public int method385() {
      return this.Hp1TqA - 1;
   }

   public boolean method1290(int var1, int var2) {
      for (Type032 type032 : Type050.method1179().method1189()) {
         if (type032.hOoHe6c) {
            return false;
         }
      }

      boolean flag;
      if (var1 >= this.D0383() && var1 <= this.D0383() + this.method703() && var2 >= this.gyPM() && var2 <= this.gyPM() + this.Hp1TqA - 1.0F) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }
}
