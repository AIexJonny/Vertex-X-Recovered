package dev.asahikawa.recovered;

import dev.asahikawa.recovered.module.ColorsModule;
import java.awt.Color;
import java.util.function.BooleanSupplier;

public class ColorSetting extends Setting {
   public static final Stopwatch field_42YvF2 = new Stopwatch();
   public static final float field_8Ez7 = 4.0F;
   private final Color nLwZ3G5T;
   public boolean JD4fEM07 = false;
   public boolean tTz6 = false;
   public boolean g55D5fC = false;
   private Color C1nyFcO98;
   private boolean field_2G1R8iK = false;
   private boolean field_32ar = false;
   private boolean QL8i = true;

   public ColorSetting(String var1) {
      this(var1, new Color(255, 255, 255));
      this.field_2G1R8iK = true;
   }

   public ColorSetting(String var1, BooleanSupplier var2) {
      super(var1, var2);
      this.nLwZ3G5T = this.C1nyFcO98 = new Color(255, 255, 255);
      this.field_2G1R8iK = true;
   }

   public ColorSetting(String var1, Color var2) {
      super(var1);
      this.C1nyFcO98 = var2;
      this.nLwZ3G5T = var2;
   }

   public ColorSetting(String var1, Color var2, BooleanSupplier var3) {
      super(var1, var3);
      this.C1nyFcO98 = var2;
      this.nLwZ3G5T = var2;
   }

   public ColorSetting(String var1, int var2) {
      this(var1, new Color(var2, true));
   }

   public ColorSetting(String var1, int var2, BooleanSupplier var3) {
      this(var1, new Color(var2, true), var3);
   }

   public Color getValue() {
      if (this.JD4fEM07) {
         ColorsModule colorsmodule = ColorsModule.INSTANCE;
         if (this.QL8i && colorsmodule != null && colorsmodule.colorMode.getValue() == ColorsModule.ColorMode.Rainbow) {
            double d0 = Math.ceil((System.currentTimeMillis() * colorsmodule.rainbowSpeed.getValue() + colorsmodule.delay.getValue()) / 20.0);
            Color color1 = Color.getHSBColor((float)(d0 % 360.0 / 360.0), colorsmodule.saturation.getFloat() / 255.0F, 1.0F);
            this.setValue(new Color(color1.getRed(), color1.getGreen(), color1.getBlue(), this.C1nyFcO98.getAlpha()));
         } else {
            float[] afloat = Color.RGBtoHSB(this.C1nyFcO98.getRed(), this.C1nyFcO98.getGreen(), this.C1nyFcO98.getBlue(), null);
            float f = (float)(field_42YvF2.elapsedMillis() * 0.36 * 4.0 / 20.0 % 361.0 / 360.0);
            Color color = Color.getHSBColor(f, afloat[1], afloat[2]);
            this.setValue(new Color(color.getRed(), color.getGreen(), color.getBlue(), this.C1nyFcO98.getAlpha()));
         }
      }

      return this.C1nyFcO98;
   }

   public void setValue(Color var1) {
      this.C1nyFcO98 = var1;
   }

   public void method205(int var1) {
      this.C1nyFcO98 = new Color(var1, true);
   }

   public void D0383(boolean var1) {
      this.JD4fEM07 = var1;
   }

   public ColorSetting method206(boolean var1) {
      this.field_2G1R8iK = var1;
      this.JD4fEM07 = var1;
      return this;
   }

   public ColorSetting method207(boolean var1) {
      this.tTz6 = true;
      this.field_32ar = var1;
      this.g55D5fC = var1;
      return this;
   }

   public ColorSetting method208(boolean var1) {
      this.QL8i = var1;
      return this;
   }

   public Color method209() {
      return this.nLwZ3G5T;
   }

   public boolean method210() {
      return this.field_32ar;
   }

   public boolean method211() {
      return this.field_2G1R8iK;
   }
}
