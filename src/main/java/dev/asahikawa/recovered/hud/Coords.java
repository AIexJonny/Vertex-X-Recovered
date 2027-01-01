package dev.asahikawa.recovered.hud;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.HudModule;
import dev.asahikawa.recovered.module.HUDModule;
import dev.asahikawa.recovered.other.Type031;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.world.World;

public class Coords extends HudModule {
   public static Coords INSTANCE;
   public final BooleanSetting colorSync = this.register(new BooleanSetting("ColorSync", true));

   public Coords() {
      super("Coords", "Shows your coordinates.", HUDModule.Element.Coords, true);
      INSTANCE = this;
   }

   private static String method178() {
      boolean flag = mc.world.getRegistryKey().equals(World.NETHER);
      int i = mc.player.getBlockX();
      int j = mc.player.getBlockY();
      int k = mc.player.getBlockZ();
      float f1;
      if (!flag) {
         f1 = 0.125F;
      } else {
         f1 = 8.0F;
      }

      float f = f1;
      int l = (int)(mc.player.getX() * f);
      int i1 = (int)(mc.player.getZ() * f);
      String s1;
      if (flag) {
         int j2 = i1;
         int i2 = l;
         int l1 = k;
         int k1 = j;
         int j1 = i;
         s1 = j1 + ", " + k1 + ", " + l1 + " §7[§f" + i2 + ", " + j2 + "§7]§f";
      } else {
         int k3 = i1;
         int j3 = l;
         int i3 = k;
         int l2 = j;
         int k2 = i;
         s1 = k2 + ", " + l2 + ", " + i3 + "§7 [§f" + j3 + ", " + k3 + "§7]";
      }

      String s = s1;
      return "XYZ §f" + s;
   }

   @Override
   public void renderHud(DrawContext var1) {
      HUDModule hudmodule = HUDModule.INSTANCE;
      float f = this.method79();
      String s = method178();
      float f1 = hudmodule.method1039(s) * f;
      float f2 = hudmodule.method385() * f;
      float f3 = this.method1840(2.0F);
      float f9 = mc.getWindow().getScaledHeight() - f2;
      Coords coords2;
      float f7;
      float f8;
      if (mc.currentScreen instanceof ChatScreen) {
         float f5 = f9;
         Coords coords = this;
         f8 = 15.0F;
         f7 = f5;
         coords2 = coords;
      } else {
         float f6 = f9;
         Coords coords1 = this;
         f8 = 0.0F;
         f7 = f6;
         coords2 = coords1;
      }

      float f4 = coords2.method1841(f7 - f8);
      f3 = Math.max(0.0F, Math.min(f3, Math.max(0.0F, mc.getWindow().getScaledWidth() - f1)));
      f4 = Math.max(0.0F, Math.min(f4, Math.max(0.0F, mc.getWindow().getScaledHeight() - f2)));
      String s2;
      if (hudmodule.lowerCase.getValue()) {
         s2 = s.toLowerCase();
      } else {
         s2 = s;
      }

      String s1 = s2;
      int j;
      if (this.colorSync.getValue()) {
         j = hudmodule.method1363(20.0);
      } else {
         j = hudmodule.color.getValue().getRGB();
      }

      int i = j;
      MatrixStack matrixstack = var1.getMatrices();
      matrixstack.push();
      matrixstack.scale(f, f, 1.0F);
      Type031.method687(var1, s1, f3 / f, f4 / f, i, hudmodule.font.getValue(), hudmodule.shadow.getValue());
      matrixstack.pop();
      this.method1837(f3, f4, f1, f2);
   }
}
