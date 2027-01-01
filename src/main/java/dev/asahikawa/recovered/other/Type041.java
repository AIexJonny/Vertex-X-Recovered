package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.Animation;
import dev.asahikawa.recovered.Easing;
import dev.asahikawa.recovered.GuiButton;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.StringSetting;
import dev.asahikawa.recovered.module.ClickGuiModule;
import java.awt.Color;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.SelectionManager;

public class Type041 extends GuiButton {
   private static final Stopwatch no6y = new Stopwatch();
   private static boolean eoNj;
   private final StringSetting field_4hp9Wjtk;
   private final Animation k161H3 = new Animation();
   public boolean H2iEs;
   private String IN0PwJVv9 = "";

   public Type041(StringSetting var1) {
      super(var1.getName());
      this.field_4hp9Wjtk = var1;
      double d0 = this.WJ7R() ? 1.0 : 0.0;
      this.k161H3.NaS2 = d0;
      this.k161H3.field_8z31PK63 = d0;
   }

   public static String method840(String var0) {
      String s = "";
      if (var0 != null && !var0.isEmpty()) {
         s = var0.substring(0, var0.length() - 1);
      }

      return s;
   }

   public static String method841() {
      if (no6y.passedMillis(500L)) {
         boolean flag;
         if (!eoNj) {
            flag = true;
         } else {
            flag = false;
         }

         eoNj = flag;
         no6y.reset();
      }

      return eoNj ? "_" : "";
   }

   @Override
   public void method378(DrawContext var1, int var2, int var3, float var4) {
      boolean flag = this.method1290(var2, var3);
      this.method1287(flag, this.field_4hp9Wjtk);
      double d0 = this.method1284(flag);
      double d1 = this.method692();
      Animation animation3 = this.k161H3;
      Animation animation2;
      double d3;
      if (this.WJ7R()) {
         Animation animation = animation3;
         d3 = 1.0;
         animation2 = animation;
      } else {
         Animation animation1 = animation3;
         d3 = 0.0;
         animation2 = animation1;
      }

      double d2 = animation2.method1843(d3, 160L, Easing.CubicInOut);
      float f = this.trZf + 7.0F;
      float f1 = this.Hp1TqA - 0.5F;
      int i = this.method1286(d0);
      Color color = this.method1285(d0);
      Color color1 = ColorUtil.method519(ClickGuiModule.method613().method76(d1), i);
      if (ClickGuiModule.method613().colorMode.getValue() == ClickGuiModule.ColorMode.Spectrum) {
         float f2 = f * (float)Math.max(0.0, Math.min(1.0, d2));
         DrawUtil.method541(var1.getMatrices(), this.FqxwxK7, this.h93pkM0Wz, this.FqxwxK7 + f, this.h93pkM0Wz + f1, color.getRGB());
         if (f2 > 0.01F) {
            DrawUtil.method554(
               var1.getMatrices(), this.FqxwxK7, this.h93pkM0Wz, f2, f1, ClickGuiModule.method613().method617(), ClickGuiModule.method613().method618(), i
            );
         }
      } else {
         method1288(var1, this.FqxwxK7, this.h93pkM0Wz, f, f1, (float)d2, color, color1);
      }

      float f3 = this.method1038(this.h93pkM0Wz, this.Hp1TqA - 0.5F);
      if (this.H2iEs) {
         String s4 = this.IN0PwJVv9;
         String s1 = method841();
         String s = s4;
         this.method717(s + s1, this.FqxwxK7 + 3.0F, f3, Bdw137Bs6);
      } else if (this.method1290(var2, var3) && InputUtil.isKeyPressed(mc.getWindow().getHandle(), 340)) {
         this.method717("Reset Default", this.FqxwxK7 + 3.0F, f3, O47L0QMcm);
      } else {
         String s3 = this.field_4hp9Wjtk.getValue();
         String s2 = this.field_4hp9Wjtk.getName();
         this.method717(s2 + ": " + s3, this.FqxwxK7 + 3.0F, f3, Bdw137Bs6);
      }
   }

   @Override
   public void method379(int var1, int var2, int var3) {
      if (var3 == 0 && this.method1290(var1, var2) && InputUtil.isKeyPressed(mc.getWindow().getHandle(), 340)) {
         this.H2iEs = false;
         this.IN0PwJVv9 = "";
         this.field_4hp9Wjtk.setValue(this.field_4hp9Wjtk.getDefaultValue());
         method1036();
      } else {
         super.method379(var1, var2, var3);
      }
   }

   @Override
   public void method693(char var1, int var2) {
      if (this.H2iEs) {
         char c0 = var1;
         String s = this.IN0PwJVv9;
         this.jzlPi0(s + c0);
      }
   }

   @Override
   public void method694(int var1) {
      if (this.H2iEs) {
         switch (var1) {
            case 86:
               if (InputUtil.isKeyPressed(mc.getWindow().getHandle(), 341)) {
                  String s2 = this.IN0PwJVv9;
                  String s1 = SelectionManager.getClipboard(mc);
                  String s = s2;
                  this.jzlPi0(s + s1);
               }
               break;
            case 256:
               this.H2iEs = false;
               break;
            case 257:
            case 335:
               this.O77EE3U();
               break;
            case 259:
               this.jzlPi0(method840(this.IN0PwJVv9));
         }
      }
   }

   @Override
   public void method380() {
      Type041 type0412;
      boolean flag;
      if (!this.field_4hp9Wjtk.isVisible()) {
         Type041 type041 = this;
         flag = true;
         type0412 = type041;
      } else {
         Type041 type0411 = this;
         flag = false;
         type0412 = type0411;
      }

      type0412.DyfdmL4(flag);
   }

   private void O77EE3U() {
      if (this.IN0PwJVv9.isEmpty()) {
         this.field_4hp9Wjtk.setValue(this.field_4hp9Wjtk.getDefaultValue());
      } else {
         this.field_4hp9Wjtk.setValue(this.IN0PwJVv9);
      }

      this.method1289();
   }

   @Override
   public void method391() {
      this.jzlPi0(this.field_4hp9Wjtk.getValue());
      Type041 type0412;
      boolean flag;
      if (!this.H2iEs) {
         Type041 type041 = this;
         flag = true;
         type0412 = type041;
      } else {
         Type041 type0411 = this;
         flag = false;
         type0412 = type0411;
      }

      type0412.H2iEs = flag;
   }

   @Override
   public boolean WJ7R() {
      boolean flag;
      if (!this.H2iEs) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public void jzlPi0(String var1) {
      this.IN0PwJVv9 = var1;
   }
}
