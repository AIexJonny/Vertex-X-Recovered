package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;

public class SkyRepairModule extends ClientModule {
   public static SkyRepairModule INSTANCE;

   public SkyRepairModule() {
      super("SkyRepair", "Fixes sky splitting below Y=64", ClientModule.Category.Render);
      this.setLocalizedName("天空修复");
      INSTANCE = this;
   }
}
