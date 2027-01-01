package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.Animation;
import dev.asahikawa.recovered.Easing;
import dev.asahikawa.recovered.GuiButton;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.module.ClickGuiModule;
import java.awt.Color;
import java.util.Locale;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.SelectionManager;
import org.lwjgl.glfw.GLFW;

public class Type074 extends GuiButton {
   private final double field_7Uz7vF;
   private final double zF1K868;
   private final double q46z;
   public final NumberSetting ipVWIvl77;
   public boolean QflhS5;
   private String U592TJ = "";
   private boolean field_0Zg1IJ = false;
   private final Animation IRuuF = new Animation();

   public Type074(NumberSetting var1) {
      super(var1.getName());
      this.ipVWIvl77 = var1;
      this.field_7Uz7vF = var1.getMin();
      this.zF1K868 = var1.getMax();
      this.q46z = this.zF1K868 - this.field_7Uz7vF;
      double d0 = this.method1620();
      this.IRuuF.NaS2 = d0;
      this.IRuuF.field_8z31PK63 = d0;
   }

   @Override
   public void method378(DrawContext var1, int var2, int var3, float var4) {
      int k = var3;
      int j = var2;
      this.lTCAr((long)j << 32 | k & 4294967295L);
      boolean flag = this.method1290(var2, var3);
      this.method1287(flag, this.ipVWIvl77);
      double d0 = this.method1284(flag);
      double d1 = this.method692();
      double d2 = this.IRuuF.method1843(this.method1620(), 200L, Easing.CubicInOut);
      float f = (float)(this.FqxwxK7 + (this.trZf + 7.0F) * d2);
      float f1 = this.Hp1TqA - 0.5F;
      int i = this.method1286(d0);
      if (ClickGuiModule.method613().colorMode.getValue() == ClickGuiModule.ColorMode.Spectrum) {
         float f2 = Math.max(0.0F, f - this.FqxwxK7);
         DrawUtil.method554(
            var1.getMatrices(), this.FqxwxK7, this.h93pkM0Wz, f2, f1, ClickGuiModule.method613().method617(), ClickGuiModule.method613().method618(), i
         );
      } else {
         Color color = ClickGuiModule.method613().method76(d1);
         DrawUtil.method541(var1.getMatrices(), this.FqxwxK7, this.h93pkM0Wz, f, this.h93pkM0Wz + this.Hp1TqA - 0.5F, ColorUtil.method519(color, i).getRGB());
      }

      float f3 = this.method1038(this.h93pkM0Wz, this.Hp1TqA - 0.5F);
      if (this.QflhS5) {
         String s6 = this.U592TJ;
         String s1 = Type041.method841();
         String s = s6;
         this.method717(s + s1, this.FqxwxK7 + 3.0F, f3, Bdw137Bs6);
      } else if (flag && InputUtil.isKeyPressed(mc.getWindow().getHandle(), 340)) {
         this.method717("Reset Default", this.FqxwxK7 + 3.0F, f3, Bdw137Bs6);
      } else {
         String s5 = this.getName();
         String s4 = this.ipVWIvl77.getSuffix();
         String s3 = this.method1618();
         String s2 = s5;
         this.method717(s2 + ": " + s3 + s4, this.FqxwxK7 + 3.0F, f3, Bdw137Bs6);
      }
   }

   private String method1618() {
      if (this.ipVWIvl77.getStep() >= 1.0) {
         return String.valueOf((int)Math.round(this.ipVWIvl77.getValue()));
      }

      String s = String.format(Locale.ROOT, "%.4f", this.ipVWIvl77.getValue());

      while (s.length() > 2 && s.endsWith("0") && s.charAt(s.length() - 2) != '.') {
         s = s.substring(0, s.length() - 1);
      }

      return s;
   }

   @Override
   public void method379(int var1, int var2, int var3) {
      if (var3 == 0 && this.method1290(var1, var2) && InputUtil.isKeyPressed(mc.getWindow().getHandle(), 340)) {
         this.field_0Zg1IJ = false;
         this.QflhS5 = false;
         this.U592TJ = "";
         this.ipVWIvl77.setValue(this.ipVWIvl77.getDefaultValue());
      } else {
         if (this.method1290(var1, var2)) {
            if (var3 == 0) {
               if (this.QflhS5) {
                  this.method391();
               } else {
                  this.method1619(var1);
                  this.field_0Zg1IJ = true;
               }
            } else if (var3 == 1) {
               this.method391();
            }
         }
      }
   }

   @Override
   public boolean method1290(int var1, int var2) {
      for (Type032 type032 : Type050.method1179().method1189()) {
         if (type032.hOoHe6c) {
            return false;
         }
      }

      boolean flag;
      if (var1 >= this.D0383() && var1 <= this.D0383() + this.method703() + 8.0F && var2 >= this.gyPM() && var2 <= this.gyPM() + this.Hp1TqA - 1.0F) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   @Override
   public void method380() {
      Type074 type0742;
      boolean flag;
      if (!this.ipVWIvl77.isVisible()) {
         Type074 type074 = this;
         flag = true;
         type0742 = type074;
      } else {
         Type074 type0741 = this;
         flag = false;
         type0742 = type0741;
      }

      type0742.DyfdmL4(flag);
   }

   @Override
   public void method693(char var1, int var2) {
      if (this.QflhS5) {
         char c0 = var1;
         String s1 = this.U592TJ;
         String s = s1 + c0;
         if (s.matches("-?\\d*(\\.\\d*)?")) {
            this.jzlPi0(s);
         }
      }
   }

   @Override
   public void method694(int var1) {
      if (this.QflhS5) {
         switch (var1) {
            case 86:
               if (InputUtil.isKeyPressed(mc.getWindow().getHandle(), 341)) {
                  String s2 = this.U592TJ;
                  String s1 = SelectionManager.getClipboard(mc);
                  String s = s2;
                  this.jzlPi0(s + s1);
               }
               break;
            case 256:
               this.QflhS5 = false;
               break;
            case 257:
            case 335:
               this.O77EE3U();
               break;
            case 259:
               this.jzlPi0(Type041.method840(this.U592TJ));
         }
      }
   }

   private void O77EE3U() {
      if (!this.U592TJ.isEmpty() && this.method589(this.U592TJ)) {
         this.ipVWIvl77.setValue(Double.parseDouble(this.U592TJ));
      }

      this.method1289();
   }

   public void jzlPi0(String var1) {
      this.U592TJ = var1;
   }

   private void lTCAr(long var1) {
      int j = (int)(var1 >> 32);
      int var2 = (int)var1;
      int i = j;
      if (this.field_0Zg1IJ && GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), 0) == 1) {
         this.method1619(i);
      } else {
         this.field_0Zg1IJ = false;
      }
   }

   @Override
   public void method391() {
      float f = this.ipVWIvl77.getFloat();
      this.jzlPi0("" + f);
      Type074 type0742;
      boolean flag;
      if (!this.QflhS5) {
         Type074 type074 = this;
         flag = true;
         type0742 = type074;
      } else {
         Type074 type0741 = this;
         flag = false;
         type0742 = type0741;
      }

      type0742.QflhS5 = flag;
   }

   @Override
   public boolean WJ7R() {
      boolean flag;
      if (!this.QflhS5) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private void method1619(int var1) {
      double d0 = (var1 - this.FqxwxK7) / (this.trZf + 7.4);
      double d1 = this.ipVWIvl77.getMin() + this.q46z * d0;
      d1 = Math.max(this.field_7Uz7vF, Math.min(d1, this.zF1K868));
      this.ipVWIvl77.setValue(d1);
   }

   private double valueOffset() {
      return this.ipVWIvl77.getValue() - this.field_7Uz7vF;
   }

   private double method1620() {
      return Math.max(0.0, Math.min(this.valueOffset() / this.q46z, 1.0));
   }

   public void method1621() {
      this.IRuuF.NaS2 = 0.0;
      this.IRuuF.field_8z31PK63 = 0.0;
   }

   private boolean method589(String var1) {
      return var1.matches("-?\\d+(\\.\\d+)?");
   }
}
