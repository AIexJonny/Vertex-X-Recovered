package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.PathingHelper;
import dev.asahikawa.recovered.other.MovementTickEvent;
import dev.asahikawa.recovered.other.PlayerTickEvent;
import dev.asahikawa.recovered.other.SprintEvent;
import dev.asahikawa.recovered.other.Type053;
import dev.asahikawa.recovered.other.Type071;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.MathHelper;

public class SprintModule extends ClientModule {
   public static SprintModule INSTANCE;
   public final EnumSetting<SprintModule.Mode> mode = this.register(new EnumSetting<>("Mode", SprintModule.Mode.Legit));
   public final BooleanSetting inWaterPause = this.register(new BooleanSetting("InWaterPause", true));
   public final BooleanSetting inWebPause = this.register(new BooleanSetting("InWebPause", true));
   public final BooleanSetting sneakingPause = this.register(new BooleanSetting("SneakingPause", false));
   public final BooleanSetting blindnessPause = this.register(new BooleanSetting("BlindnessPause", false));
   public final BooleanSetting usingPause = this.register(new BooleanSetting("UsingPause", false));
   public final BooleanSetting lagPause = this.register(new BooleanSetting("LagPause", true));
   boolean field_5YhnJMQ73 = false;

   public SprintModule() {
      super("Sprint", "Permanently keeps player in sprinting mode.", ClientModule.Category.Movement);
      this.setLocalizedName("强制疾跑");
      INSTANCE = this;
   }

   public static float method918(float var0) {
      if (mc.options.forwardKey.isPressed() && !mc.options.backKey.isPressed()) {
         if (mc.options.leftKey.isPressed() && !mc.options.rightKey.isPressed()) {
            var0 -= 45.0F;
         } else if (mc.options.rightKey.isPressed() && !mc.options.leftKey.isPressed()) {
            var0 += 45.0F;
         }
      } else if (mc.options.backKey.isPressed() && !mc.options.forwardKey.isPressed()) {
         var0 += 180.0F;
         if (mc.options.leftKey.isPressed() && !mc.options.rightKey.isPressed()) {
            var0 += 45.0F;
         } else if (mc.options.rightKey.isPressed() && !mc.options.leftKey.isPressed()) {
            var0 -= 45.0F;
         }
      } else if (mc.options.leftKey.isPressed() && !mc.options.rightKey.isPressed()) {
         var0 -= 90.0F;
      } else if (mc.options.rightKey.isPressed() && !mc.options.leftKey.isPressed()) {
         var0 += 90.0F;
      }

      return MathHelper.wrapDegrees(var0);
   }

   @Override
   public String getInfo() {
      return this.mode.getValue().name();
   }

   @EventHandler
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      if (this.lagPause.getValue() && var1.getPacket() instanceof PlayerPositionLookS2CPacket) {
         this.field_5YhnJMQ73 = true;
      }
   }

   public boolean method919() {
      boolean flag;
      if (this.inWaterPause.getValue() && mc.player.isInFluid()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   @EventHandler
   public void onMovementTick(MovementTickEvent var1) {
      if (!PathingHelper.method293()) {
         if (!this.method919()) {
            if (this.mode.getValue() == SprintModule.Mode.PressKey) {
               mc.options.sprintKey.setPressed(true);
            } else {
               mc.player.setSprinting(this.method920());
            }
         }
      }
   }

   @EventHandler
   public void onPlayerTick(PlayerTickEvent var1) {
      if (var1.method180()) {
         this.field_5YhnJMQ73 = false;
      }
   }

   @EventHandler
   public void onSprint(SprintEvent var1) {
      if (!PathingHelper.method293() && !this.mode.is(SprintModule.Mode.PressKey)) {
         if (!this.method919()) {
            var1.cancel();
            var1.method636(this.method920());
         }
      }
   }

   private boolean method920() {
      if ((mc.player.getHungerManager().getFoodLevel() > 6 || mc.player.isCreative())
         && Type071.method1546()
         && !this.field_5YhnJMQ73
         && (!mc.player.isSneaking() || !this.sneakingPause.getValue())
         && (!Frog.PLAYER.method62(mc.player) || !this.inWebPause.getValue())
         && (!mc.player.isUsingItem() || !this.usingPause.getValue())
         && !mc.player.isRiding()
         && (!mc.player.hasStatusEffect(StatusEffects.BLINDNESS) || !this.blindnessPause.getValue())) {
         switch ((SprintModule.Mode)this.mode.getValue()) {
            case Legit:
               if (AntiCheatModule.INSTANCE.method1496()) {
                  boolean flag;
                  if (mc.player.input.movementForward > 0.0F) {
                     flag = true;
                  } else {
                     flag = false;
                  }

                  return flag;
               }

               boolean flag1;
               if (!HoleSnapModule.INSTANCE.isEnabled()
                  && (!mc.options.forwardKey.isPressed() || !(MathHelper.angleBetween(mc.player.getYaw(), Frog.ROTATION.field_81uc) < 40.0F))) {
                  flag1 = false;
               } else {
                  flag1 = true;
               }

               return flag1;
            case Rage:
               return true;
            case Rotation:
               if (AntiCheatModule.INSTANCE.method1496()) {
                  boolean flag2;
                  if (mc.player.input.movementForward > 0.0F) {
                     flag2 = true;
                  } else {
                     flag2 = false;
                  }

                  return flag2;
               }

               boolean flag3;
               if (!HoleSnapModule.INSTANCE.isEnabled() && !(MathHelper.angleBetween(method918(mc.player.getYaw()), Frog.ROTATION.field_81uc) < 40.0F)) {
                  flag3 = false;
               } else {
                  flag3 = true;
               }

               return flag3;
         }
      }

      return false;
   }

   @EventHandler(priority = -100)
   public void method921(Type053 var1) {
      if (!PathingHelper.method293()) {
         if ((
               (mc.player.getHungerManager().getFoodLevel() > 6 || mc.player.isCreative())
                     && Type071.method1546()
                     && !FreecamModule.INSTANCE.isEnabled()
                     && !mc.player.isFallFlying()
                     && (!Frog.PLAYER.method62(mc.player) || !this.inWebPause.getValue())
                     && (!mc.player.isSneaking() || !this.sneakingPause.getValue())
                     && !mc.player.isRiding()
                     && (!mc.player.isUsingItem() || !this.usingPause.getValue())
                     && !mc.player.isInFluid()
                     && FreecamModule.INSTANCE.isDisabled()
                     && !mc.player.hasStatusEffect(StatusEffects.BLINDNESS)
                  || !this.blindnessPause.getValue()
            )
            && this.mode.is(SprintModule.Mode.Rotation)
            && !var1.method1268()) {
            var1.method398(method918(mc.player.getYaw()));
         }
      }
   }

   public enum Mode {
      PressKey,
      Legit,
      Rage,
      Rotation;
   }
}
