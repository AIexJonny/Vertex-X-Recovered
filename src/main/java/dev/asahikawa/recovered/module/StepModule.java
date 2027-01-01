package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PathingHelper;
import dev.asahikawa.recovered.other.PlayerTickEvent;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type071;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;

public class StepModule extends ClientModule {
   private final EnumSetting<StepModule.Mode> mode = this.register(new EnumSetting<>("Mode", StepModule.Mode.Vanilla));
   private final NumberSetting height = this.register(new NumberSetting("Height", 1.0, 0.0, 5.0, 0.5));
   private final BooleanSetting timer = this.register(new BooleanSetting("Timer", true, () -> {
      boolean flag;
      if (this.mode.getValue() != StepModule.Mode.OldNCP && this.mode.getValue() != StepModule.Mode.NCP) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }));
   private final BooleanSetting fast = this.register(new BooleanSetting("Fast", true, () -> {
      boolean flag;
      if (this.mode.getValue() == StepModule.Mode.NCP && this.timer.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting onlyMoving = this.register(new BooleanSetting("OnlyMoving", true));
   private final BooleanSetting surroundPause = this.register(new BooleanSetting("SurroundPause", true));
   private final BooleanSetting inWebPause = this.register(new BooleanSetting("InWebPause", true));
   private final BooleanSetting inBlockPause = this.register(new BooleanSetting("InBlockPause", true));
   private final BooleanSetting sneakingPause = this.register(new BooleanSetting("SneakingPause", true));
   private final BooleanSetting pathingPause = this.register(new BooleanSetting("PathingPause", true));
   boolean XsFi2Wc;
   int field_2doYGqu8 = 0;

   public StepModule() {
      super("Step", "Steps up blocks.", ClientModule.Category.Movement);
      this.setLocalizedName("步行辅助");
   }

   public static void lTCAr(float var0) {
      mc.player.getAttributeInstance(EntityAttributes.GENERIC_STEP_HEIGHT).setBaseValue(var0);
   }

   @Override
   public void onDisable() {
      if (!isClientUnavailable()) {
         lTCAr(0.6F);
         Frog.TIMER.method313();
      }
   }

   @Override
   public String getInfo() {
      return this.mode.getValue().name();
   }

   @EventHandler
   public void method17(Type014 var1) {
      if ((!this.pathingPause.getValue() || !PathingHelper.method295())
         && (!this.sneakingPause.getValue() || !mc.player.isSneaking())
         && (!this.inBlockPause.getValue() || !Type046.method938())
         && !mc.player.isInLava()
         && !mc.player.isTouchingWater()
         && (!this.inWebPause.getValue() || !Frog.PLAYER.method62(mc.player))
         && mc.player.isOnGround()
         && (!this.onlyMoving.getValue() || Type071.method1546())
         && (!this.surroundPause.getValue() || !SurroundModule.INSTANCE.isEnabled() && !SelfTrapModule.INSTANCE.isEnabled())) {
         lTCAr(this.height.getFloat());
      } else {
         lTCAr(0.6F);
      }
   }

   @EventHandler
   public void onPlayerTick(PlayerTickEvent var1) {
      if (var1.method180()) {
         this.field_2doYGqu8--;
      } else {
         if (this.XsFi2Wc && this.field_2doYGqu8 <= 0) {
            Frog.TIMER.method313();
            this.XsFi2Wc = false;
         }

         boolean flag1;
         if (this.mode.getValue() == StepModule.Mode.NCP) {
            flag1 = true;
         } else {
            flag1 = false;
         }

         boolean flag = flag1;
         if (this.mode.getValue().equals(StepModule.Mode.OldNCP) || flag) {
            double d0 = mc.player.getY() - mc.player.prevY;
            if (d0 <= 0.75 || d0 > this.height.getValue()) {
               return;
            }

            double[] adouble = this.method176(d0);
            if (adouble != null && adouble.length > 1) {
               if (this.timer.getValue()) {
                  Frog.TIMER.fre9((float)this.method175(d0));
                  this.XsFi2Wc = true;
                  this.field_2doYGqu8 = 2;
               }

               for (double d1 : adouble) {
                  mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.prevX, mc.player.prevY + d1, mc.player.prevZ, false));
               }
            }
         }
      }
   }

   public double method175(double var1) {
      if (var1 > 0.6 && var1 <= 1.0) {
         return !this.fast.getValue() && this.mode.getValue() == StepModule.Mode.NCP ? 0.3333333333333333 : 0.5;
      }

      double[] adouble = this.method176(var1);
      return adouble == null ? 1.0 : 1.0 / adouble.length;
   }

   public double[] method176(double var1) {
      boolean flag = this.mode.getValue() == StepModule.Mode.NCP;
      if (var1 == 0.75) {
         return flag ? new double[]{0.42, 0.753, 0.75} : new double[]{0.42, 0.753};
      } else if (var1 == 0.8125) {
         return flag ? new double[]{0.39, 0.7, 0.8125} : new double[]{0.39, 0.7};
      } else if (var1 == 0.875) {
         return flag ? new double[]{0.39, 0.7, 0.875} : new double[]{0.39, 0.7};
      } else if (var1 == 1.0) {
         return flag ? new double[]{0.42, 0.753, 1.0} : new double[]{0.42, 0.753};
      } else if (var1 == 1.5) {
         return new double[]{0.42, 0.75, 1.0, 1.16, 1.23, 1.2};
      } else if (var1 == 2.0) {
         return new double[]{0.42, 0.78, 0.63, 0.51, 0.9, 1.21, 1.45, 1.43};
      } else {
         return var1 == 2.5 ? new double[]{0.425, 0.821, 0.699, 0.599, 1.022, 1.372, 1.652, 1.869, 2.019, 1.907} : null;
      }
   }

   public enum Mode {
      Vanilla,
      OldNCP,
      NCP;
   }
}
