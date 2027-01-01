package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.NumberSetting;

public class AspectRatioModule extends ClientModule {
   public static AspectRatioModule INSTANCE;
   public final NumberSetting ratio = this.register(new NumberSetting("Ratio", 1.78, 0.0, 5.0, 0.01));

   public AspectRatioModule() {
      super("AspectRatio", ClientModule.Category.Render);
      this.setLocalizedName("分辨率");
      INSTANCE = this;
   }
}
