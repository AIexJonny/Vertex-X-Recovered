package dev.asahikawa.recovered;

import java.util.function.BooleanSupplier;

public class NumberSetting extends Setting {
   private final double defaultValue;
   private final double min;
   private final double max;
   private final double step;
   private double value;
   private String suffix = "";
   private Runnable onChange = null;
   private boolean field_5UhV = false;

   public NumberSetting(String var1, double var2, double var4, double var6, double var8) {
      super(var1);
      this.value = var2;
      this.defaultValue = var2;
      this.min = var4;
      this.max = var6;
      this.step = var8;
   }

   public NumberSetting(String var1, double var2, double var4, double var6) {
      this(var1, var2, var4, var6, 0.1);
   }

   public NumberSetting(String var1, int var2, int var3, int var4) {
      this(var1, var2, var3, var4, 1.0);
   }

   public NumberSetting(String var1, double var2, double var4, double var6, double var8, BooleanSupplier var10) {
      super(var1, var10);
      this.value = var2;
      this.defaultValue = var2;
      this.min = var4;
      this.max = var6;
      this.step = var8;
   }

   public NumberSetting(String var1, double var2, double var4, double var6, BooleanSupplier var8) {
      this(var1, var2, var4, var6, 0.1, var8);
   }

   public NumberSetting(String var1, int var2, int var3, int var4, BooleanSupplier var5) {
      this(var1, var2, var3, var4, 1.0, var5);
   }

   public double getDefaultValue() {
      return this.defaultValue;
   }

   public double getValue() {
      return this.value;
   }

   public float getFloat() {
      return (float)this.value;
   }

   public int getInt() {
      return (int)this.value;
   }

   public void setValue(double var1) {
      this.value = Math.round(var1 / this.getStep()) * this.getStep();
      if (this.field_5UhV) {
         this.onChange.run();
      }
   }

   public double getMin() {
      return this.min;
   }

   public double getMax() {
      return this.max;
   }

   public double getStep() {
      return this.step;
   }

   public double method1373() {
      return this.getMax() - this.getMin();
   }

   public String getSuffix() {
      return this.suffix;
   }

   public NumberSetting suffix(String var1) {
      this.suffix = var1;
      return this;
   }

   public NumberSetting method1374(Runnable var1) {
      this.onChange = var1;
      this.field_5UhV = true;
      return this;
   }
}
