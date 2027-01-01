package dev.asahikawa.recovered;

import java.util.function.BooleanSupplier;

public class StringSetting extends Setting {
   private final String defaultValue;
   private String value;
   private Runnable onChange = null;
   private boolean field_97650c2 = false;

   public StringSetting(String var1, String var2) {
      super(var1);
      this.value = var2;
      this.defaultValue = var2;
   }

   public StringSetting(String var1, String var2, BooleanSupplier var3) {
      super(var1, var3);
      this.value = var2;
      this.defaultValue = var2;
   }

   public String getValue() {
      return this.value;
   }

   public void setValue(String var1) {
      this.value = var1;
      if (this.field_97650c2) {
         this.onChange.run();
      }
   }

   public StringSetting method667(Runnable var1) {
      this.onChange = var1;
      this.field_97650c2 = true;
      return this;
   }

   public String getDefaultValue() {
      return this.defaultValue;
   }
}
