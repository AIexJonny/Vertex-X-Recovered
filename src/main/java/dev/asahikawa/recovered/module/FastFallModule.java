package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.MoveEvent;
import dev.asahikawa.recovered.other.RenderTickEvent;
import dev.asahikawa.recovered.other.Type008;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type071;
import java.util.HashMap;
import net.minecraft.block.BlockState;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class FastFallModule extends ClientModule {
   private final EnumSetting<FastFallModule.Mode> mode = this.register(new EnumSetting<>("Mode", FastFallModule.Mode.Fast));
   private final BooleanSetting noLag = this.register(new BooleanSetting("NoLag", true, () -> {
      boolean flag;
      if (this.mode.getValue() == FastFallModule.Mode.Fast) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting useTimer = this.register(new BooleanSetting("UseTimer", false));
   private final NumberSetting timer = this.register(new NumberSetting("Timer", 2.5, 1.0, 8.0, 0.1, this.useTimer::getValue));
   private final BooleanSetting anchor = this.register(new BooleanSetting("Anchor", true));
   private final NumberSetting height = this.register(new NumberSetting("Height", 10.0, 1.0, 20.0, 0.5));
   private final Stopwatch OZ0aw = new Stopwatch();
   boolean field_7wNAbYs8B = false;
   private boolean Qrtk5oU;

   public FastFallModule() {
      super("FastFall", "Miyagi son simulator", ClientModule.Category.Movement);
      this.setLocalizedName("快速坠落");
   }

   @Override
   public void onDisable() {
      this.Qrtk5oU = false;
   }

   @Override
   public String getInfo() {
      return this.mode.getValue().name();
   }

   @EventHandler(priority = -100)
   public void onMove(MoveEvent var1) {
      if (!isClientUnavailable()) {
         if (mc.player.isOnGround() && this.anchor.getValue() && this.method1453() != 0 && this.method1453() <= this.height.getValue() && this.method1454()) {
            var1.method412(var1.DyfdmL4() * 0.05);
            var1.method414(var1.D0383() * 0.05);
         }
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      if ((!(this.height.getValue() > 0.0) || !(this.method1453() > this.height.getValue()))
         && !mc.player.isInsideWall()
         && !mc.player.isSubmergedInWater()
         && !mc.player.isInLava()
         && !mc.player.isHoldingOntoLadder()
         && this.OZ0aw.passedMillis(1000L)
         && !mc.player.isFallFlying()
         && !FlyModule.INSTANCE.isEnabled()
         && !isClientUnavailable()) {
         if (!Frog.PLAYER.method62(mc.player)) {
            if (mc.player.isOnGround() && this.mode.getValue() == FastFallModule.Mode.Fast) {
               double d3 = Type071.method1554();
               double d2;
               float f;
               if (this.noLag.getValue()) {
                  double d0 = d3;
                  f = 0.62F;
                  d2 = d0;
               } else {
                  double d1 = d3;
                  f = 1.0F;
                  d2 = d1;
               }

               Type071.method1555(d2 - f);
            }

            if (this.useTimer.getValue()) {
               if (!mc.player.isOnGround()) {
                  if (this.field_7wNAbYs8B) {
                     this.Qrtk5oU = true;
                  }

                  if (Type071.method1554() >= 0.0) {
                     this.Qrtk5oU = false;
                  }

                  this.field_7wNAbYs8B = false;
               } else {
                  this.Qrtk5oU = false;
                  Type071.method1555(-0.08);
                  this.field_7wNAbYs8B = true;
               }
            } else {
               this.Qrtk5oU = false;
            }
         }
      }
   }

   @EventHandler
   public void onRenderTick(RenderTickEvent var1) {
      if (!isClientUnavailable()) {
         if (!mc.player.isOnGround() && this.Qrtk5oU) {
            var1.fre9(this.timer.getFloat());
         }
      }
   }

   @EventHandler
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      if (!isClientUnavailable() && var1.getPacket() instanceof PlayerPositionLookS2CPacket) {
         this.OZ0aw.reset();
      }
   }

   private int method1453() {
      int i = 0;

      for (int j = (int)Math.round(mc.player.getY()) - 1; j >= 0; j--) {
         BlockHitResult blockhitresult = mc.world
            .raycast(
               new RaycastContext(mc.player.getPos(), new Vec3d(mc.player.getX(), j, mc.player.getZ()), ShapeType.COLLIDER, FluidHandling.NONE, mc.player)
            );
         if (blockhitresult != null && blockhitresult.getType() == Type.BLOCK) {
            return i;
         }

         i++;
      }

      return i;
   }

   private boolean method1454() {
      Box box = mc.player.getBoundingBox();
      Vec3d vec3d = box.getCenter();
      double d0 = box.minX;
      double d1 = box.minZ;
      double d2 = box.maxX;
      double d3 = box.maxZ;
      HashMap<Vec3d, Vec3d> hashmap = new HashMap();
      hashmap.put(vec3d, new Vec3d(vec3d.x, vec3d.y - 1.0, vec3d.z));
      hashmap.put(new Vec3d(d0, vec3d.y, d1), new Vec3d(d0, vec3d.y - 1.0, d1));
      hashmap.put(new Vec3d(d2, vec3d.y, d1), new Vec3d(d2, vec3d.y - 1.0, d1));
      hashmap.put(new Vec3d(d0, vec3d.y, d3), new Vec3d(d0, vec3d.y - 1.0, d3));
      hashmap.put(new Vec3d(d2, vec3d.y, d3), new Vec3d(d2, vec3d.y - 1.0, d3));

      for (Vec3d vec3d1 : hashmap.keySet()) {
         RaycastContext raycastcontext = new RaycastContext(vec3d1, (Vec3d)hashmap.get(vec3d1), ShapeType.COLLIDER, FluidHandling.NONE, mc.player);
         BlockHitResult blockhitresult = mc.world.raycast(raycastcontext);
         if (blockhitresult != null && blockhitresult.getType() == Type.BLOCK) {
            return false;
         }
      }

      BlockState blockstate = mc.world.getBlockState(new Type008(mc.player.getX(), mc.player.getY() - 1.0, mc.player.getZ()));
      return blockstate.isAir();
   }

   private enum Mode {
      Fast,
      None;
   }
}
