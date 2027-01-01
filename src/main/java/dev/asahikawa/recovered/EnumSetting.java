package dev.asahikawa.recovered;

import java.util.function.BooleanSupplier;

public class EnumSetting<T extends Enum<T>> extends Setting {
   private final T defaultValue;
   private T value;
   private Runnable onChange = null;
   private boolean bVL8 = false;

   public EnumSetting(String var1, T var2) {
      super(var1);
      this.value = (T)var2;
      this.defaultValue = (T)var2;
   }

   public EnumSetting(String var1, T var2, BooleanSupplier var3) {
      super(var1, var3);
      this.value = (T)var2;
      this.defaultValue = (T)var2;
   }

   public void DyfdmL4(String var1) {
      EnumUtil enumutil = new EnumUtil();
      if (var1 == null) {
         this.value = this.defaultValue;
      } else {
         Enum oenum = enumutil.method1019(this.defaultValue, var1);
         EnumSetting enumsetting2;
         Enum oenum1;
         if (oenum != null) {
            EnumSetting enumsetting = this;
            oenum1 = oenum;
            enumsetting2 = enumsetting;
         } else {
            EnumSetting enumsetting1 = this;
            oenum1 = this.defaultValue;
            enumsetting2 = enumsetting1;
         }

         enumsetting2.value = (T)oenum1;
      }
   }

   public void method60() {
      this.value = (T)EnumUtil.method1018(this.value);
      if (this.bVL8) {
         this.onChange.run();
      }
   }

   public void uawfcv57v() {
      this.value = this.defaultValue;
   }

   public T getValue() {
      return this.value;
   }

   public void setValue(T var1) {
      this.value = (T)var1;
   }

   public void cry2dN3u(String var1) {
      for (Enum oenum : (Enum[])this.value.getDeclaringClass().getEnumConstants()) {
         if (oenum.name().equalsIgnoreCase(var1)) {
            this.value = (T)oenum;
            if (this.bVL8) {
               this.onChange.run();
            }
         }
      }
   }

   public EnumSetting<T> method61(Runnable var1) {
      this.onChange = var1;
      this.bVL8 = true;
      return this;
   }

   public boolean is(T var1) {
      boolean flag;
      if (this.getValue() == var1) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public T getDefaultValue() {
      return this.defaultValue;
   }
}
