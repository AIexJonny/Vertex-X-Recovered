package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.JumpEvent;
import dev.asahikawa.recovered.other.MoveEvent;
import dev.asahikawa.recovered.other.Type071;
import dev.asahikawa.recovered.other.Type082;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;

public class LongJumpPlusModule extends ClientModule {
   public static LongJumpPlusModule INSTANCE;
   private final NumberSetting burstInitialSpeed = this.register(new NumberSetting("BurstInitialSpeed", 35, 0, 100));
   private final NumberSetting burstBoostFactor = this.register(new NumberSetting("BurstBoostFactor", 10.0, 0.0, 100.0, 0.001));
   private final NumberSetting timeout = this.register(new NumberSetting("Timeout", 0.3, 0.05, 0.5, 0.05).suffix("s"));
   private final NumberSetting cooldown = this.register(new NumberSetting("Cooldown", 0.5, 0.1, 2.0, 0.1).suffix("s"));
   private final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", true));
   private final BooleanSetting eatingPause = this.register(new BooleanSetting("EatingPause", true));
   private final Stopwatch J8V6H = new Stopwatch();
   private LongJumpPlusModule.State TK5SUJ = LongJumpPlusModule.State.Idle;
   private int field_13rYNQsW = 0;
   private double field_0Eygj8 = 0.0;
   private int field_198K0C = 0;
   private double b3Fa1 = 0.0;
   private double field_5xtm = 0.0;
   private double p1tpWVO = 0.0;
   private boolean at32sOQ = false;

   public LongJumpPlusModule() {
      super("LongJump+", "空格→风弹脚下→触发后Meteor Burst长跳18格", ClientModule.Category.Movement);
      this.setLocalizedName("长跳+");
      INSTANCE = this;
   }

   @Override
   public void onEnable() {
      this.TK5SUJ = LongJumpPlusModule.State.Idle;
      this.field_13rYNQsW = 0;
      this.field_0Eygj8 = 0.0;
      this.at32sOQ = false;
      this.J8V6H.reset();
   }

   @EventHandler
   public void onJump(JumpEvent var1) {
      if (!isClientUnavailable()) {
         if (!var1.method180()) {
            if (this.TK5SUJ != LongJumpPlusModule.State.Idle) {
               var1.cancel();
            } else if (this.J8V6H.passedSeconds(this.cooldown.getValue())) {
               if (mc.player.isOnGround()) {
                  if (!this.eatingPause.getValue() || !mc.player.isUsingItem()) {
                     int i = Type082.method1709(Items.WIND_CHARGE);
                     if (i != -1) {
                        var1.cancel();
                        int j = mc.player.getInventory().selectedSlot;
                        Type082.fre9(i);
                        Vec3d vec3d = mc.player.getPos();
                        if (this.rotate.getValue()) {
                           Frog.ROTATION.method1560(vec3d);
                           method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582()));
                        } else {
                           Vec3d vec3d1 = mc.player.getEyePos();
                           double d0 = vec3d.x - vec3d1.x;
                           double d1 = vec3d.y - vec3d1.y;
                           double d2 = vec3d.z - vec3d1.z;
                           float f = (float)(-Math.toDegrees(Math.atan2(d1, Math.sqrt(d0 * d0 + d2 * d2))));
                           method1298(var1x -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var1x, mc.player.getYaw(), f));
                        }

                        Type082.fre9(j);
                        Vec3d vec3d2 = mc.player.getVelocity();
                        this.b3Fa1 = vec3d2.y;
                        this.field_5xtm = vec3d2.x;
                        this.p1tpWVO = vec3d2.z;
                        this.TK5SUJ = LongJumpPlusModule.State.WaitWind;
                        this.field_198K0C = 0;
                     }
                  }
               }
            }
         }
      }
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!isClientUnavailable()) {
         if (!var1.method180()) {
            if (this.TK5SUJ == LongJumpPlusModule.State.WaitWind) {
               this.field_198K0C++;
               int i = Math.max(1, (int)(this.timeout.getValue() / 0.05));
               if (this.field_198K0C > i) {
                  this.TK5SUJ = LongJumpPlusModule.State.Idle;
                  this.J8V6H.reset();
               } else {
                  Vec3d vec3d = mc.player.getVelocity();
                  double d0 = Math.abs(vec3d.y - this.b3Fa1);
                  double d1 = Math.abs(vec3d.x - this.field_5xtm);
                  double d2 = Math.abs(vec3d.z - this.p1tpWVO);
                  if (d0 > 0.1 || d1 > 0.1 || d2 > 0.1) {
                     this.field_13rYNQsW = 0;
                     this.field_0Eygj8 = 0.0;
                     this.at32sOQ = false;
                     this.TK5SUJ = LongJumpPlusModule.State.BurstJump;
                     this.J8V6H.reset();
                  }
               }
            }
         }
      }
   }

   @EventHandler
   public void onMove(MoveEvent var1) {
      if (!isClientUnavailable()) {
         if (this.TK5SUJ == LongJumpPlusModule.State.BurstJump) {
            if (this.field_13rYNQsW != 0 && !mc.player.isOnGround()) {
               this.at32sOQ = true;
            }

            if (this.at32sOQ && mc.player.getY() - (int)mc.player.getY() < 0.01) {
               this.at32sOQ = false;
               this.TK5SUJ = LongJumpPlusModule.State.Idle;
               this.field_13rYNQsW = 0;
            } else {
               double d0 = mc.player.getX() - mc.player.prevX;
               double d1 = mc.player.getZ() - mc.player.prevZ;
               double d2 = Math.sqrt(d0 * d0 + d1 * d1);
               if (Type071.method1546() && !mc.player.isTouchingWater() && !mc.player.isInLava()) {
                  if (this.field_13rYNQsW == 0) {
                     if (mc.player.isOnGround()) {
                        var1.method413(0.42);
                        return;
                     }

                     this.field_0Eygj8 = this.method9() * this.burstInitialSpeed.getValue();
                  } else if (this.field_13rYNQsW == 1) {
                     var1.method413(0.42);
                     this.field_0Eygj8 = this.field_0Eygj8 * this.burstBoostFactor.getValue();
                  } else if (this.field_13rYNQsW == 2) {
                     double d3 = d2 - this.method9();
                     this.field_0Eygj8 = d2 - d3;
                  } else {
                     this.field_0Eygj8 = d2 - d2 / 159.0;
                  }

                  this.field_0Eygj8 = Math.max(this.method9(), this.field_0Eygj8);
                  this.method10(var1, this.field_0Eygj8);
                  if (!mc.player.horizontalCollision
                     && !mc.world.isSpaceEmpty(mc.player.getBoundingBox().offset(0.0, mc.player.getVelocity().y, 0.0))
                     && !mc.world.isSpaceEmpty(mc.player.getBoundingBox().offset(0.0, -0.4, 0.0))) {
                     var1.method413(-0.001);
                  }

                  this.field_13rYNQsW++;
               }
            }
         }
      }
   }

   private double method9() {
      double d0 = 0.2873;
      if (mc.player.hasStatusEffect(StatusEffects.SPEED)) {
         d0 *= 1.0 + 0.2 * (mc.player.getStatusEffect(StatusEffects.SPEED).getAmplifier() + 1);
      }

      return d0;
   }

   private void method10(MoveEvent var1, double var2) {
      double d0 = mc.player.input.movementForward;
      double d1 = mc.player.input.movementSideways;
      float f = mc.player.getYaw();
      if (!Type071.method1546()) {
         var1.method412(0.0);
         var1.method414(0.0);
      } else {
         if (d0 != 0.0) {
            if (d1 > 0.0) {
               f += d0 > 0.0 ? -45 : 45;
            } else if (d1 < 0.0) {
               f += d0 > 0.0 ? 45 : -45;
            }
         }

         d1 = 0.0;
         if (d0 > 0.0) {
            d0 = 1.0;
         } else if (d0 < 0.0) {
            d0 = -1.0;
         }
      }

      double d2 = Math.cos(Math.toRadians(f + 90.0F));
      double d3 = Math.sin(Math.toRadians(f + 90.0F));
      var1.method412(d0 * var2 * d2 + d1 * var2 * d3);
      var1.method414(d0 * var2 * d3 + d1 * var2 * d2);
   }

   @Override
   public void onDisable() {
      this.TK5SUJ = LongJumpPlusModule.State.Idle;
      this.field_13rYNQsW = 0;
      this.field_0Eygj8 = 0.0;
      this.at32sOQ = false;
   }

   @Override
   public String getInfo() {
      return !this.J8V6H.passedSeconds(this.cooldown.getValue()) ? "冷却中" : "就绪";
   }

   private enum State {
      Idle,
      WaitWind,
      BurstJump;
   }
}
