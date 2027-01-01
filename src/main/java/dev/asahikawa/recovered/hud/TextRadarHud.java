package dev.asahikawa.recovered.hud;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.HudModule;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.module.HUDModule;
import java.util.ArrayList;
import java.util.Comparator;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.player.PlayerEntity;

public class TextRadarHud extends HudModule {
   public static TextRadarHud INSTANCE;
   public final BooleanSetting health = this.register(new BooleanSetting("Health", true));
   public final BooleanSetting distance = this.register(new BooleanSetting("Distance", false));
   public final BooleanSetting limit = this.register(new BooleanSetting("Limit", false).method1830());
   public final NumberSetting max = this.register(new NumberSetting("Max", 8, 1, 32, this.limit::Fuhpk));

   public TextRadarHud() {
      super("TextRadarHud", "Lists nearby players.", HUDModule.Element.TextRadar, false);
      INSTANCE = this;
   }

   @Override
   public String getDisplayName() {
      return "TextRadar";
   }

   @Override
   public void renderHud(DrawContext var1) {
      if (mc.world != null && mc.player != null) {
         ArrayList<PlayerEntity> arraylist = new ArrayList(mc.world.getPlayers());
         arraylist.remove(mc.player);
         arraylist.sort(Comparator.comparingDouble(mc.player::distanceTo));
         int j;
         if (this.limit.getValue()) {
            j = this.max.getInt();
         } else {
            j = Integer.MAX_VALUE;
         }

         int i = j;
         ArrayList arraylist1 = new ArrayList();

         for (PlayerEntity playerentity : arraylist) {
            if (arraylist1.size() >= i) {
               break;
            }

            StringBuilder stringbuilder = new StringBuilder();
            if (this.health.getValue()) {
               float f = playerentity.getHealth() + playerentity.getAbsorptionAmount();
               stringbuilder.append("§f").append(Math.round(f)).append(' ');
            }

            stringbuilder.append("§r").append(playerentity.getName().getString());
            if (this.distance.getValue()) {
               stringbuilder.append(" §f").append(Math.round(mc.player.distanceTo(playerentity))).append('m');
            }

            arraylist1.add(stringbuilder.toString());
         }

         float f1 = this.method79();
         float f2 = this.method1840(mc.getWindow().getScaledWidth() - 160.0F);
         float f3 = this.method1841(80.0F);
         this.method1838(this.method1842(var1, arraylist1, f2, f3, f1));
      } else {
         this.method1836();
      }
   }
}
