package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;

public class EntityControlModule extends ClientModule {
   public static EntityControlModule INSTANCE;

   public EntityControlModule() {
      super("EntityControl", ClientModule.Category.Movement);
      this.setLocalizedName("骑行控制");
      INSTANCE = this;
   }
}
