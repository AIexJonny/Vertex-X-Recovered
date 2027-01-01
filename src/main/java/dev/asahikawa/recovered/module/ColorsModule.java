package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.NumberSetting;
import java.awt.Color;

public class ColorsModule extends ClientModule {
   public static ColorsModule INSTANCE;
   public final EnumSetting<ColorsModule.ColorMode> colorMode = this.register(new EnumSetting<>("ColorMode", ColorsModule.ColorMode.Custom));
   public final NumberSetting rainbowSpeed = this.register(new NumberSetting("RainbowSpeed", 4.0, 1.0, 10.0, 0.1, () -> {
      boolean flag;
      if (this.colorMode.getValue() == ColorsModule.ColorMode.Rainbow) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final NumberSetting saturation = this.register(new NumberSetting("Saturation", 130.0, 1.0, 255.0, () -> {
      boolean flag;
      if (this.colorMode.getValue() == ColorsModule.ColorMode.Rainbow) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final NumberSetting delay = this.register(new NumberSetting("Delay", 350, 0, 1000, () -> {
      boolean flag;
      if (this.colorMode.getValue() == ColorsModule.ColorMode.Rainbow) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));

   public ColorsModule() {
      super("Colors", ClientModule.Category.Client);
      this.setLocalizedName("颜色");
      INSTANCE = this;
   }

   @Override
   public void enable() {
      this.enabled = true;
   }

   @Override
   public void disable() {
      this.enabled = true;
   }

   @Override
   public boolean isEnabled() {
      return true;
   }

   public Color method75() {
      return this.method76(0.0);
   }

   public Color method76(double var1) {
      if (this.colorMode.getValue() == ColorsModule.ColorMode.Rainbow) {
         double d0 = Math.ceil((System.currentTimeMillis() * this.rainbowSpeed.getValue() + var1 * this.delay.getValue()) / 20.0);
         return Color.getHSBColor((float)(d0 % 360.0 / 360.0), this.saturation.getFloat() / 255.0F, 1.0F);
      } else {
         return new Color(255, 0, 0);
      }
   }

   public enum ColorMode {
      Custom,
      Rainbow;
   }
}
