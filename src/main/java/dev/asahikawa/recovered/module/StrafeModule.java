package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.PathingHelper;
import dev.asahikawa.recovered.other.MoveEvent;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type071;
import java.util.Objects;
import net.minecraft.entity.effect.StatusEffects;

public class StrafeModule extends ClientModule {
   public static StrafeModule INSTANCE;
   private final BooleanSetting airStop = this.register(new BooleanSetting("AirStop", true));
   private final BooleanSetting slowCheck = this.register(new BooleanSetting("SlowCheck", true));

   public StrafeModule() {
      super("Strafe", "Modifies sprinting", ClientModule.Category.Movement);
      this.setLocalizedName("灵活移动");
      INSTANCE = this;
   }

   @EventHandler
   public void onMove(MoveEvent var1) {
      if (!PathingHelper.method295()) {
         if (!mc.player.isSneaking()
            && !FlyModule.INSTANCE.isEnabled()
            && !HoleSnapModule.INSTANCE.isEnabled()
            && !SpeedModule.INSTANCE.isEnabled()
            && !mc.player.isFallFlying()
            && !Type046.method938()
            && !mc.player.isInLava()
            && !mc.player.isTouchingWater()
            && !mc.player.getAbilities().flying) {
            if (!Type071.method1546()) {
               if (this.airStop.getValue()) {
                  Type071.method1553(0.0);
                  Type071.method1556(0.0);
               }
            } else {
               double[] adouble = Type071.method1550(this.method1265());
               var1.method412(adouble[0]);
               var1.method414(adouble[1]);
            }
         }
      }
   }

   public double method1265() {
      double d0 = 0.2873;
      if (mc.player.hasStatusEffect(StatusEffects.SPEED) && (!this.slowCheck.getValue() || !mc.player.hasStatusEffect(StatusEffects.SLOWNESS))) {
         d0 *= 1.0 + 0.2 * (Objects.requireNonNull(mc.player.getStatusEffect(StatusEffects.SPEED)).getAmplifier() + 1);
      }

      return d0;
   }
}
