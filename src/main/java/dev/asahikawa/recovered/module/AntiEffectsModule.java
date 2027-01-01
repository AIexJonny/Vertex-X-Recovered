package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;

public class AntiEffectsModule extends ClientModule {
   public static AntiEffectsModule INSTANCE;
   public final BooleanSetting levitation = this.register(new BooleanSetting("Levitation", true));
   public final BooleanSetting slowFalling = this.register(new BooleanSetting("SlowFalling", true));

   public AntiEffectsModule() {
      super("AntiEffects", ClientModule.Category.Player);
      this.setLocalizedName("反效果");
      INSTANCE = this;
   }
}
