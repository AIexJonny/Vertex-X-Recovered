package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.NumberSetting;

public class IQBoostModule extends ClientModule {
   private final NumberSetting iQ = this.register(new NumberSetting("IQ", 114514.0, 0.0, 114514.0, 1.0));

   public IQBoostModule() {
      super("IQBoost", ClientModule.Category.Combat);
      this.setLocalizedName("IQ提升");
   }

   @Override
   public String getInfo() {
      return String.valueOf(this.iQ.getValue());
   }
}
