package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;

public class MovementSyncModule extends ClientModule {
   public static MovementSyncModule INSTANCE;

   public MovementSyncModule() {
      super("MovementSync", ClientModule.Category.Movement);
      this.setLocalizedName("移动同步");
      INSTANCE = this;
   }
}
