package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.NumberSetting;

public class FovModule extends ClientModule {
   public static FovModule INSTANCE;
   public final NumberSetting fov = this.register(new NumberSetting("Fov", 90.0, 30.0, 170.0, 1.0));
   public final NumberSetting itemFov = this.register(new NumberSetting("ItemFov", 70.0, 30.0, 170.0, 1.0));

   public FovModule() {
      super("Fov", ClientModule.Category.Render);
      this.setLocalizedName("自定义视角");
      INSTANCE = this;
   }
}
