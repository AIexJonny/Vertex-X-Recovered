package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.MoveEvent;
import dev.asahikawa.recovered.other.Type046;

public class BlockStrafeModule extends ClientModule {
   public static BlockStrafeModule INSTANCE;
   private final NumberSetting speed = this.register(new NumberSetting("Speed", 10.0, 0.0, 20.0, 1.0).suffix("%"));
   private final NumberSetting anchorSpeed = this.register(new NumberSetting("AnchorSpeed", 3.0, 0.0, 20.0, 1.0).suffix("%"));

   public BlockStrafeModule() {
      super("BlockStrafe", ClientModule.Category.Movement);
      this.setLocalizedName("方块灵活移动");
      INSTANCE = this;
   }

   @EventHandler
   public void onMove(MoveEvent var1) {
      if (Type046.method938()) {
         double d5;
         if (AutoAnchorModule.INSTANCE.Z3a1l == null) {
            d5 = this.speed.getValue();
         } else {
            d5 = this.anchorSpeed.getValue();
         }

         double d0 = d5;
         double d1 = 0.002873 * d0;
         double d2 = mc.player.input.movementForward;
         double d3 = mc.player.input.movementSideways;
         double d4 = mc.player.getYaw();
         if (d2 == 0.0 && d3 == 0.0) {
            var1.method412(0.0);
            var1.method414(0.0);
         } else {
            if (d2 != 0.0 && d3 != 0.0) {
               d2 *= Math.sin(Math.PI / 4);
               d3 *= Math.cos(Math.PI / 4);
            }

            var1.method412(d2 * d1 * -Math.sin(Math.toRadians(d4)) + d3 * d1 * Math.cos(Math.toRadians(d4)));
            var1.method414(d2 * d1 * Math.cos(Math.toRadians(d4)) - d3 * d1 * -Math.sin(Math.toRadians(d4)));
         }
      }
   }
}
