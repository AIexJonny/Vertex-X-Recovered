package dev.asahikawa.recovered;

import java.util.function.BooleanSupplier;

public abstract class Setting {
   private final BooleanSupplier visibility;
   private final String name;
   private String description = "";

   public Setting(String var1) {
      this.name = var1;
      this.visibility = null;
   }

   public Setting(String var1, BooleanSupplier var2) {
      this.name = var1;
      this.visibility = var2;
   }

   public boolean isVisible() {
      boolean flag;
      if (this.visibility != null && !this.visibility.getAsBoolean()) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public String getName() {
      return this.name;
   }

   public <T extends Setting> T method334(String var1) {
      Setting setting2;
      String s;
      if (var1 == null) {
         Setting setting = this;
         s = "";
         setting2 = setting;
      } else {
         Setting setting1 = this;
         s = var1;
         setting2 = setting1;
      }

      setting2.description = s;
      return (T)this;
   }

   public String getDescription() {
      return this.description;
   }
}
