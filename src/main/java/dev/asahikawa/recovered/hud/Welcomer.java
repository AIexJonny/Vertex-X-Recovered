package dev.asahikawa.recovered.hud;

import dev.asahikawa.recovered.HudModule;
import dev.asahikawa.recovered.StringSetting;
import dev.asahikawa.recovered.module.HUDModule;
import java.util.List;
import net.minecraft.client.gui.DrawContext;

public class Welcomer extends HudModule {
   public static Welcomer INSTANCE;
   public final StringSetting welcomeText = this.register(new StringSetting("WelcomeText", "Hello %player% :')"));

   public Welcomer() {
      super("Welcomer", "Greets you on screen.", HUDModule.Element.Welcomer, false);
      INSTANCE = this;
   }

   @Override
   public void renderHud(DrawContext var1) {
      String s2;
      if (mc.player == null) {
         s2 = "";
      } else {
         s2 = mc.player.getName().getString();
      }

      String s = s2;
      String s1 = this.welcomeText.getValue().replace("%player%", s);
      float f = this.method79();
      float f1 = this.method1840(2.0F);
      float f2 = this.method1841(12.0F);
      this.method1838(this.method1842(var1, List.of(s1), f1, f2, f));
   }
}
