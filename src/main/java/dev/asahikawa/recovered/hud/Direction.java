package dev.asahikawa.recovered.hud;

import dev.asahikawa.recovered.HudModule;
import dev.asahikawa.recovered.module.HUDModule;
import java.util.List;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.util.math.MathHelper;

public class Direction extends HudModule {
   public static Direction INSTANCE;
   private static final String[] BXZTdS = new String[]{"South", "SouthWest", "West", "NorthWest", "North", "NorthEast", "East", "SouthEast"};
   private static final String[] GgoFe3BL = new String[]{"+Z", "-X +Z", "-X", "-X -Z", "-Z", "+X -Z", "+X", "+X +Z"};

   public Direction() {
      super("Direction", "Shows your facing direction.", HUDModule.Element.Direction, false);
      INSTANCE = this;
   }

   private static String method844() {
      float f = MathHelper.wrapDegrees(mc.gameRenderer.getCamera().getYaw());
      int i = MathHelper.floor((f + 180.0F) / 45.0F + 0.5) & 7;
      return method845(f, i);
   }

   private static String method845(float var0, int var1) {
      int j = Math.round(var0);
      String s2 = BXZTdS[var1];
      String s1 = GgoFe3BL[var1];
      String s = s2;
      int i = j;
      return i + " §f(" + s + " " + s1 + ")";
   }

   @Override
   public void renderHud(DrawContext var1) {
      float f = this.method79();
      float f1 = this.method1840(2.0F);
      float f7 = mc.getWindow().getScaledHeight() - 24.0F;
      Direction direction2;
      float f5;
      float f6;
      if (mc.currentScreen instanceof ChatScreen) {
         float f3 = f7;
         Direction direction = this;
         f6 = 15.0F;
         f5 = f3;
         direction2 = direction;
      } else {
         float f4 = f7;
         Direction direction1 = this;
         f6 = 0.0F;
         f5 = f4;
         direction2 = direction1;
      }

      float f2 = direction2.method1841(f5 - f6);
      this.method1838(this.method1842(var1, List.of(method844()), f1, f2, f));
   }
}
