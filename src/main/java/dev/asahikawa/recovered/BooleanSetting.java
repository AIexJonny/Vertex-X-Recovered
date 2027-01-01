package dev.asahikawa.recovered;

import dev.asahikawa.recovered.module.ClientSettingModule;
import java.util.function.BooleanSupplier;

public class BooleanSetting extends Setting {
   private final boolean defaultValue;
   private boolean value;
   private boolean Ajey2v = false;
   private boolean L23Su4h0 = false;
   private boolean field_4N0s5 = false;
   private Runnable onChange = null;
   private boolean field_5jU4dkF = false;
   private String itOPkau9N;

   public BooleanSetting method1827(String var1) {
      this.itOPkau9N = var1;
      return this;
   }

   public String method1828() {
      return this.itOPkau9N != null && (ClientSettingModule.INSTANCE == null || !ClientSettingModule.INSTANCE.chinese.getValue())
         ? this.itOPkau9N
         : this.getName();
   }

   public BooleanSetting(String var1, boolean var2) {
      super(var1);
      this.defaultValue = var2;
      this.value = var2;
   }

   public BooleanSetting(String var1, boolean var2, BooleanSupplier var3) {
      super(var1, var3);
      this.defaultValue = var2;
      this.value = var2;
   }

   public boolean getValue() {
      return this.value;
   }

   public void setValue(boolean var1) {
      this.value = var1;
      if (this.field_5jU4dkF) {
         this.onChange.run();
      }
   }

   public void setSilently(boolean var1) {
      this.value = var1;
   }

   public boolean Fuhpk() {
      return this.Ajey2v ? this.field_4N0s5 : true;
   }

   public void method973(boolean var1) {
      this.field_4N0s5 = var1;
   }

   public boolean method1829() {
      return this.Ajey2v;
   }

   public BooleanSetting method1830() {
      this.Ajey2v = true;
      return this;
   }

   public BooleanSetting method1831() {
      this.L23Su4h0 = true;
      this.Ajey2v = true;
      return this;
   }

   public boolean method1832() {
      return this.L23Su4h0;
   }

   public BooleanSetting method1833(Runnable var1) {
      this.onChange = var1;
      this.field_5jU4dkF = true;
      return this;
   }

   public boolean getDefaultValue() {
      return this.defaultValue;
   }
}
