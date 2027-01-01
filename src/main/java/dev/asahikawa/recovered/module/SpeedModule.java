package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.PathingHelper;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.MoveEvent;
import dev.asahikawa.recovered.other.PlayerMoveEvent;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type071;
import dev.asahikawa.recovered.other.Type083;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.vehicle.BoatEntity;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

public class SpeedModule extends ClientModule {
   public static SpeedModule INSTANCE;
   private final EnumSetting<SpeedModule.Mode> mode = this.register(new EnumSetting<>("Mode", SpeedModule.Mode.Strafe));
   public final NumberSetting collideSpeed = this.register(new NumberSetting("CollideSpeed", 0.08, 0.0, 0.08, 0.01, () -> this.mode.is(SpeedModule.Mode.Grim)));
   private final BooleanSetting strict = this.register(new BooleanSetting("Strict", true, () -> this.mode.is(SpeedModule.Mode.Grim)));
   private final BooleanSetting boatLongJump = this.register(new BooleanSetting("BoatLongJump", true, () -> this.mode.is(SpeedModule.Mode.Grim)));
   public final NumberSetting boatExpand = this.register(new NumberSetting("BoatExpand", 0.2, 0.0, 1.0, 0.01, () -> this.mode.is(SpeedModule.Mode.Grim)));
   public final NumberSetting boatSpeed = this.register(new NumberSetting("BoatSpeed", 0.2, -2.0, 2.0, 0.01, () -> this.mode.is(SpeedModule.Mode.Grim)));
   public final NumberSetting boatJump = this.register(new NumberSetting("BoatJump", 0.2, 0.0, 2.0, 0.01, () -> this.mode.is(SpeedModule.Mode.Grim)));
   private final BooleanSetting inWater = this.register(new BooleanSetting("InWater", false, () -> {
      boolean flag;
      if (!this.mode.is(SpeedModule.Mode.Grim)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting inBlock = this.register(new BooleanSetting("InBlock", false, () -> {
      boolean flag;
      if (!this.mode.is(SpeedModule.Mode.Grim)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting airStop = this.register(new BooleanSetting("AirStop", false, () -> {
      boolean flag;
      if (!this.mode.is(SpeedModule.Mode.Grim)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting lagTime = this.register(new NumberSetting("LagTime", 500.0, 0.0, 1000.0, 1.0, () -> {
      boolean flag;
      if (!this.mode.is(SpeedModule.Mode.Grim)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting jump = this.register(new BooleanSetting("Jump", true, () -> this.mode.is(SpeedModule.Mode.Strafe)));
   private final NumberSetting speed = this.register(new NumberSetting("Speed", 0.2873, 0.0, 1.0, 1.0E-4, () -> this.mode.is(SpeedModule.Mode.Strafe)));
   private final BooleanSetting explosionsBoost = this.register(new BooleanSetting("ExplosionsBoost", false, () -> this.mode.is(SpeedModule.Mode.Strafe)));
   private final BooleanSetting velocityBoost = this.register(new BooleanSetting("VelocityBoost", true, () -> this.mode.is(SpeedModule.Mode.Strafe)));
   private final NumberSetting hFactor = this.register(new NumberSetting("H-Factor", 1.0, 0.0, 5.0, 0.01, () -> this.mode.is(SpeedModule.Mode.Strafe)));
   private final NumberSetting vFactor = this.register(new NumberSetting("V-Factor", 1.0, 0.0, 5.0, 0.01, () -> this.mode.is(SpeedModule.Mode.Strafe)));
   private final NumberSetting coolDown = this.register(new NumberSetting("CoolDown", 1000.0, 0.0, 5000.0, 1.0, () -> this.mode.is(SpeedModule.Mode.Strafe)));
   private final BooleanSetting slowness = this.register(new BooleanSetting("Slowness", false, () -> this.mode.is(SpeedModule.Mode.Strafe)));
   private final Stopwatch field_5a16uW1 = new Stopwatch();
   private final Stopwatch field_4HJG96L = new Stopwatch();
   private boolean field_4y9z3S5;
   private double X7Jul6;
   private double field_0jnUXP38;
   private int field_0Tt3;
   private int r57Fv5 = 4;
   private int Evvxtq;
   private double ymu34Jy;
   private boolean N7qgdgd;

   public SpeedModule() {
      super("Speed", ClientModule.Category.Movement);
      this.setLocalizedName("加速");
      INSTANCE = this;
   }

   @Override
   public String getInfo() {
      return this.mode.getValue().name();
   }

   @Override
   public void onEnable() {
      if (mc.player != null) {
         this.X7Jul6 = Type071.method1557(false);
         this.field_0jnUXP38 = Type071.method1548();
      }

      this.Evvxtq = 4;
   }

   @EventHandler(priority = 100)
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      if (!PathingHelper.method295()) {
         if (this.mode.is(SpeedModule.Mode.Strafe)) {
            if (var1.getPacket() instanceof EntityVelocityUpdateS2CPacket entityvelocityupdates2cpacket) {
               if (mc.player != null && entityvelocityupdates2cpacket.getEntityId() == mc.player.getId() && this.velocityBoost.getValue()) {
                  double d0 = Math.sqrt(
                     entityvelocityupdates2cpacket.getVelocityX() * entityvelocityupdates2cpacket.getVelocityX()
                        + entityvelocityupdates2cpacket.getVelocityZ() * entityvelocityupdates2cpacket.getVelocityZ()
                  );
                  double d1 = this.ymu34Jy = this.field_5a16uW1.passedMillis(this.coolDown.getInt()) ? d0 : d0 - this.ymu34Jy;
                  if (this.ymu34Jy > 0.0) {
                     this.field_5a16uW1.reset();
                     this.X7Jul6 = this.X7Jul6 + this.ymu34Jy * this.hFactor.getValue();
                     this.field_0jnUXP38 = this.field_0jnUXP38 + this.ymu34Jy * this.hFactor.getValue();
                     if (Type071.method1554() > 0.0 && this.vFactor.getValue() != 0.0) {
                        Type071.method1555(Type071.method1554() * this.vFactor.getValue());
                     }
                  }
               }
            } else if (var1.getPacket() instanceof ExplosionS2CPacket explosions2cpacket && this.explosionsBoost.getValue()) {
               Vec3d vec3d = new Vec3d(explosions2cpacket.getX(), explosions2cpacket.getY(), explosions2cpacket.getZ());
               if (mc.player.getPos().distanceTo(vec3d) < 15.0) {
                  double d3 = Math.sqrt(
                     explosions2cpacket.getPlayerVelocityX() * explosions2cpacket.getPlayerVelocityX()
                        + explosions2cpacket.getPlayerVelocityZ() * explosions2cpacket.getPlayerVelocityZ()
                  );
                  double d2 = this.ymu34Jy = this.field_5a16uW1.passedMillis(this.coolDown.getInt()) ? d3 : d3 - this.ymu34Jy;
                  if (this.ymu34Jy > 0.0) {
                     this.field_5a16uW1.reset();
                     this.X7Jul6 = this.X7Jul6 + this.ymu34Jy * this.hFactor.getValue();
                     this.field_0jnUXP38 = this.field_0jnUXP38 + this.ymu34Jy * this.hFactor.getValue();
                     if (Type071.method1554() > 0.0) {
                        Type071.method1555(Type071.method1554() * this.vFactor.getValue());
                     }
                  }
               }
            }
         }

         if (var1.getPacket() instanceof PlayerPositionLookS2CPacket) {
            this.field_4HJG96L.reset();
            this.method965();
         }
      }
   }

   @EventHandler
   public void onPlayerMove(PlayerMoveEvent var1) {
      if (!isClientUnavailable()) {
         double d0 = mc.player.getX() - mc.player.prevX;
         double d1 = mc.player.getZ() - mc.player.prevZ;
         this.field_0jnUXP38 = Math.sqrt(d0 * d0 + d1 * d1);
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (this.mode.is(SpeedModule.Mode.Grim)) {
         if (!Type071.method1546()) {
            return;
         }

         int i = 0;
         Box box = this.strict.getValue() ? mc.player.getBoundingBox() : mc.player.getBoundingBox().expand(1.0);

         for (Entity entity : Frog.THREAD.method229()) {
            Box box1 = entity.getBoundingBox();
            if (this.boatLongJump.getValue()
               && mc.player.isOnGround()
               && entity instanceof BoatEntity
               && box.intersects(box1.expand(this.boatExpand.getValue()))) {
               double d0 = Math.toRadians(SprintModule.method918(mc.player.getYaw()));
               double d1 = this.boatSpeed.getValue();
               mc.player.setVelocity(-Math.sin(d0) * d1, this.boatJump.getValue(), Math.cos(d0) * d1);
               return;
            }

            if (box.intersects(box1) && this.method963(entity)) {
               i++;
            }
         }

         double d2 = Math.toRadians(SprintModule.method918(mc.player.getYaw()));
         double d3 = this.collideSpeed.getValue() * i;
         mc.player.addVelocity(-Math.sin(d2) * d3, 0.0, Math.cos(d2) * d3);
      }
   }

   private boolean method963(Entity var1) {
      boolean flag;
      if (var1 != mc.player && var1 instanceof LivingEntity && !(var1 instanceof ArmorStandEntity)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   @EventHandler
   public void onMove(MoveEvent var1) {
      if (!Type071.method1546() && this.airStop.getValue() && !this.mode.is(SpeedModule.Mode.Grim)) {
         Type071.method1553(0.0);
         Type071.method1556(0.0);
      }

      if ((this.inWater.getValue() || !mc.player.isSubmergedInWater() && !mc.player.isTouchingWater() && !mc.player.isInLava())
         && !mc.player.isRiding()
         && !mc.player.isHoldingOntoLadder()
         && (this.inBlock.getValue() || !Type046.method938())
         && !mc.player.getAbilities().flying
         && !mc.player.isFallFlying()
         && Type071.method1546()) {
         if (!this.mode.is(SpeedModule.Mode.Strafe)) {
            double d7 = 1.0;
            double d8 = 1.0;
            if (mc.player.hasStatusEffect(StatusEffects.SPEED)) {
               double d0 = mc.player.getStatusEffect(StatusEffects.SPEED).getAmplifier();
               d7 = 1.0 + 0.2 * (d0 + 1.0);
            }

            if (mc.player.hasStatusEffect(StatusEffects.SLOWNESS)) {
               double d5 = mc.player.getStatusEffect(StatusEffects.SLOWNESS).getAmplifier();
               d8 = 1.0 + 0.2 * (d5 + 1.0);
            }

            double d9 = 0.2873F * d7 / d8;
            float f = 0.0F;
            if (mc.player.hasStatusEffect(StatusEffects.JUMP_BOOST)) {
               f += (mc.player.getStatusEffect(StatusEffects.JUMP_BOOST).getAmplifier() + 1) * 0.1F;
            }

            if (this.mode.getValue() == SpeedModule.Mode.StrafeStrict) {
               if (!this.field_4HJG96L.passedMillis(this.lagTime.getInt())) {
                  return;
               }

               if (this.r57Fv5 == 1) {
                  this.X7Jul6 = 1.35F * d9 - 0.01F;
               } else if (this.r57Fv5 == 2) {
                  if (mc.player.input.jumping || !mc.player.isOnGround()) {
                     return;
                  }

                  float f1 = 0.39999995F + f;
                  var1.method413(f1);
                  Type071.method1555(f1);
                  this.X7Jul6 *= 2.149;
               } else if (this.r57Fv5 == 3) {
                  double d10 = 0.66 * (this.field_0jnUXP38 - d9);
                  this.X7Jul6 = this.field_0jnUXP38 - d10;
               } else {
                  if ((
                        !mc.world.isSpaceEmpty(mc.player, mc.player.getBoundingBox().offset(0.0, mc.player.getVelocity().getY(), 0.0))
                           || mc.player.verticalCollision
                     )
                     && this.r57Fv5 > 0) {
                     this.r57Fv5 = 1;
                  }

                  this.X7Jul6 = this.field_0jnUXP38 - this.field_0jnUXP38 / 159.0;
               }

               this.field_0Tt3++;
               this.X7Jul6 = Math.max(this.X7Jul6, d9);
               double d11 = 0.465 * d7 / d8;
               double d4 = 0.44 * d7 / d8;
               this.X7Jul6 = Math.min(this.X7Jul6, this.field_0Tt3 > 25 ? d11 : d4);
               if (this.field_0Tt3 > 50) {
                  this.field_0Tt3 = 0;
               }

               Vec2f vec2f = this.method964((float)this.X7Jul6);
               var1.method412(vec2f.x);
               var1.method414(vec2f.y);
               this.r57Fv5++;
            }
         } else if (this.field_4y9z3S5) {
            this.field_4y9z3S5 = false;
         } else if (this.field_4HJG96L.passedMillis(this.lagTime.getInt())) {
            if (this.Evvxtq == 1) {
               this.X7Jul6 = 1.35 * Type071.method1558(this.slowness.getValue(), this.speed.getValue()) - 0.01;
            } else if (this.Evvxtq != 2 || !mc.player.isOnGround() || !mc.options.jumpKey.isPressed() && !this.jump.getValue()) {
               if (this.Evvxtq == 3) {
                  this.X7Jul6 = this.field_0jnUXP38 - 0.66 * (this.field_0jnUXP38 - Type071.method1558(this.slowness.getValue(), this.speed.getValue()));
                  this.N7qgdgd = !this.N7qgdgd;
               } else {
                  if ((Type083.method1782(null, mc.player.getBoundingBox().offset(0.0, Type071.method1554(), 0.0)) || mc.player.collidedSoftly)
                     && this.Evvxtq > 0) {
                     this.Evvxtq = 1;
                  }

                  this.X7Jul6 = this.field_0jnUXP38 - this.field_0jnUXP38 / 159.0;
               }
            } else {
               double d1 = 0.3999 + Type071.method1549();
               Type071.method1555(d1);
               var1.method413(d1);
               this.X7Jul6 = this.X7Jul6 * (this.N7qgdgd ? 1.6835 : 1.395);
            }

            this.X7Jul6 = Math.min(this.X7Jul6, 10.0);
            this.X7Jul6 = Math.max(this.X7Jul6, Type071.method1558(this.slowness.getValue(), this.speed.getValue()));
            double d6 = mc.player.input.movementForward;
            double d2 = mc.player.input.movementSideways;
            double d3 = mc.player.getYaw();
            if (d6 == 0.0 && d2 == 0.0) {
               var1.method412(0.0);
               var1.method414(0.0);
            } else if (d6 != 0.0 && d2 != 0.0) {
               d6 *= Math.sin(Math.PI / 4);
               d2 *= Math.cos(Math.PI / 4);
            }

            var1.method412((d6 * this.X7Jul6 * -Math.sin(Math.toRadians(d3)) + d2 * this.X7Jul6 * Math.cos(Math.toRadians(d3))) * 0.99);
            var1.method414((d6 * this.X7Jul6 * Math.cos(Math.toRadians(d3)) - d2 * this.X7Jul6 * -Math.sin(Math.toRadians(d3))) * 0.99);
            this.Evvxtq++;
         }
      } else {
         this.method965();
         this.field_4y9z3S5 = true;
      }
   }

   public Vec2f method964(float var1) {
      float f = mc.player.input.movementForward;
      float f1 = mc.player.input.movementSideways;
      float f2 = mc.player.prevYaw + (mc.player.getYaw() - mc.player.prevYaw) * mc.getRenderTickCounter().getTickDelta(true);
      if (f == 0.0F && f1 == 0.0F) {
         return Vec2f.ZERO;
      }

      if (f != 0.0F) {
         if (f1 >= 1.0F) {
            float f7;
            float f8;
            if (f > 0.0F) {
               float f5 = f2;
               f8 = -45.0F;
               f7 = f5;
            } else {
               float f6 = f2;
               f8 = 45.0F;
               f7 = f6;
            }

            f2 = f7 + f8;
            f1 = 0.0F;
         } else if (f1 <= -1.0F) {
            float f11;
            float f12;
            if (f > 0.0F) {
               float f9 = f2;
               f12 = 45.0F;
               f11 = f9;
            } else {
               float f10 = f2;
               f12 = -45.0F;
               f11 = f10;
            }

            f2 = f11 + f12;
            f1 = 0.0F;
         }

         if (f > 0.0F) {
            f = 1.0F;
         } else if (f < 0.0F) {
            f = -1.0F;
         }
      }

      float f3 = (float)Math.cos(Math.toRadians(f2));
      float f4 = (float)(-Math.sin(Math.toRadians(f2)));
      return new Vec2f(f * var1 * f4 + f1 * var1 * f3, f * var1 * f3 - f1 * var1 * f4);
   }

   public void method965() {
      this.r57Fv5 = 4;
      this.field_0Tt3 = 0;
      this.X7Jul6 = 0.0;
      this.field_0jnUXP38 = 0.0;
   }

   public enum Mode {
      Strafe,
      StrafeStrict,
      Grim;
   }
}
