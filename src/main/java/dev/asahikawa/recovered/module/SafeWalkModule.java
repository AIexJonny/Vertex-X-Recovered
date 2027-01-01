package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.other.KeyboardInputEvent;
import dev.asahikawa.recovered.other.MoveEvent;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type083;
import net.minecraft.util.math.Box;

public class SafeWalkModule extends ClientModule {
   public static SafeWalkModule INSTANCE;
   private final BooleanSetting legit = this.register(new BooleanSetting("Legit", true));
   private final BooleanSetting onlyInsideBlock = this.register(new BooleanSetting("OnlyInsideBlock", false));

   public SafeWalkModule() {
      super("SafeWalk", ClientModule.Category.Movement);
      this.setLocalizedName("边缘行走");
      INSTANCE = this;
   }

   @EventHandler(priority = -200)
   public void onKeyboardInput(KeyboardInputEvent var1) {
      if (mc.player.isOnGround() && this.legit.getValue() && this.method1717()) {
         if (this.method1718(0.3, -1.0, 0.0)) {
            mc.player.input.sneaking = true;
         } else if (this.method1718(0.0, -1.0, 0.3)) {
            mc.player.input.sneaking = true;
         } else if (this.method1718(0.3, -1.0, 0.3)) {
            mc.player.input.sneaking = true;
         } else if (this.method1718(-0.3, -1.0, 0.0)) {
            mc.player.input.sneaking = true;
         } else if (this.method1718(0.0, -1.0, -0.3)) {
            mc.player.input.sneaking = true;
         } else if (this.method1718(-0.3, -1.0, -0.3)) {
            mc.player.input.sneaking = true;
         }
      }
   }

   @EventHandler(priority = -100)
   public void onMove(MoveEvent var1) {
      if (mc.player.isOnGround() && !this.legit.getValue() && this.method1717()) {
         double d0 = var1.DyfdmL4();
         double d1 = var1.cry2dN3u();
         double d2 = var1.D0383();
         double d3 = 0.05;

         while (d0 != 0.0 && this.method1718(d0, -1.0, 0.0)) {
            if (d0 < d3 && d0 >= -d3) {
               d0 = 0.0;
            } else if (d0 > 0.0) {
               d0 -= d3;
            } else {
               d0 += d3;
            }
         }

         while (d2 != 0.0 && this.method1718(0.0, -1.0, d2)) {
            if (d2 < d3 && d2 >= -d3) {
               d2 = 0.0;
            } else if (d2 > 0.0) {
               d2 -= d3;
            } else {
               d2 += d3;
            }
         }

         while (d0 != 0.0 && d2 != 0.0 && this.method1718(d0, -1.0, d2)) {
            if (d0 < d3 && d0 >= -d3) {
               double d5 = 0.0;
            } else {
               double d4;
               if (d0 > 0.0) {
                  d4 = d0 - d3;
               } else {
                  d4 = d0 + d3;
               }

               d0 = d4;
            }

            if (d2 < d3 && d2 >= -d3) {
               d2 = 0.0;
            } else if (d2 > 0.0) {
               d2 -= d3;
            } else {
               d2 += d3;
            }
         }

         var1.method412(d0);
         var1.method413(d1);
         var1.method414(d2);
      }
   }

   public boolean method1717() {
      boolean flag;
      if (this.onlyInsideBlock.getValue() && !Type046.method938()) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public boolean method1718(double var1, double var3, double var5) {
      Box box = mc.player.getBoundingBox();
      Box box1 = new Box(box.minX, box.minY, box.maxZ, box.maxX, box.minY + 0.5, box.maxZ);
      return !Type083.method1782(mc.player, box1.offset(var1, var3, var5));
   }
}
