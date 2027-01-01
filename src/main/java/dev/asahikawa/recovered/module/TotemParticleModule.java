package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.ColorUtil;
import dev.asahikawa.recovered.other.TotemParticleEvent;
import java.awt.Color;
import java.util.Random;

public class TotemParticleModule extends ClientModule {
   public static TotemParticleModule INSTANCE;
   public final NumberSetting velocityXZ = this.register(new NumberSetting("VelocityXZ", 100.0, 0.0, 500.0, 1.0).suffix("%"));
   public final NumberSetting velocityY = this.register(new NumberSetting("VelocityY", 100.0, 0.0, 500.0, 1.0).suffix("%"));
   final Random QzVmDS5 = new Random();
   private final ColorSetting color = this.register(new ColorSetting("Color", new Color(255, 255, 255, 255)));
   private final ColorSetting color2 = this.register(new ColorSetting("Color2", new Color(0, 0, 0, 255)));

   public TotemParticleModule() {
      super("TotemParticle", ClientModule.Category.Render);
      this.setLocalizedName("自定义图腾粒子");
      INSTANCE = this;
   }

   @EventHandler
   public void onTotemParticle(TotemParticleEvent var1) {
      var1.cancel();
      var1.gC1n0DVa = var1.gC1n0DVa * (this.velocityXZ.getValue() / 100.0);
      var1.b6I9vEC5 = var1.b6I9vEC5 * (this.velocityXZ.getValue() / 100.0);
      var1.wcgqoe = var1.wcgqoe * (this.velocityY.getValue() / 100.0);
      var1.Ywr43RBC = ColorUtil.method514(this.color.getValue(), this.color2.getValue(), this.QzVmDS5.nextDouble());
   }
}
