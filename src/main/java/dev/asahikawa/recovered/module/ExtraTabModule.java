package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.NumberSetting;

public class ExtraTabModule extends ClientModule {
   public static ExtraTabModule INSTANCE;
   public final NumberSetting size = this.register(new NumberSetting("Size", 200.0, 80.0, 1000.0, 1.0));
   public final NumberSetting columns = this.register(new NumberSetting("Columns", 20.0, 1.0, 100.0, 1.0));

   public ExtraTabModule() {
      super("ExtraTab", ClientModule.Category.Misc);
      this.setLocalizedName("列表无上限");
      INSTANCE = this;
   }
}
