package dev.asahikawa.recovered;

import dev.asahikawa.Frog;
import dev.asahikawa.asm.accessors.IClientPlayerEntity;
import dev.asahikawa.recovered.module.AntiCheatModule;
import dev.asahikawa.recovered.module.ClientSettingModule;
import dev.asahikawa.recovered.module.FreecamModule;
import dev.asahikawa.recovered.module.HoleSnapModule;
import dev.asahikawa.recovered.other.AttackEvent;
import dev.asahikawa.recovered.other.Enum064;
import dev.asahikawa.recovered.other.Event086;
import dev.asahikawa.recovered.other.InteractBlockEvent;
import dev.asahikawa.recovered.other.InteractItemEvent;
import dev.asahikawa.recovered.other.JumpEvent;
import dev.asahikawa.recovered.other.KeyboardInputEvent;
import dev.asahikawa.recovered.other.MovementTickEvent;
import dev.asahikawa.recovered.other.PlayerTickEvent;
import dev.asahikawa.recovered.other.RotationEvent;
import dev.asahikawa.recovered.other.TravelEvent;
import dev.asahikawa.recovered.other.Type002;
import dev.asahikawa.recovered.other.Type020;
import dev.asahikawa.recovered.other.Type053;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class RotationManager implements ClientAccess {
   public static final Stopwatch v4sq = new Stopwatch();
   public static Vec3d field_4gF23R3K3 = null;
   public static boolean field_7yi98G = false;
   private static float RaDpdBo1;
   private static float G3b97a;
   private static float field_8NdWy40;
   private static float dZ3cHyL;
   private static float l7Q2;
   private static float Eiw9;
   public float GG22;
   public float j12cMs4f;
   public float field_81uc;
   public float NpZV2;
   public float rSlMhm0n;
   public float I2glwNT9;
   public Vec3d XC3I;
   private int J400g;
   public static float LSpbbwfCC;
   public static float yMp8m;
   private float i7i3u;
   private float f1ixY3qbV;

   public RotationManager() {
      Frog.EVENT_BUS.subscribe(this);
   }

   @EventHandler
   public void onInteractItem(InteractItemEvent var1) {
      if (AntiCheatModule.INSTANCE.interactRotation.getValue() && mc.player != null) {
         if (var1.method181()) {
            this.method1562(mc.player.getYaw(), mc.player.getPitch());
         } else {
            this.method1559();
         }
      }
   }

   @EventHandler
   public void onInteractBlock(InteractBlockEvent var1) {
      if (AntiCheatModule.INSTANCE.interactRotation.getValue() && mc.player != null) {
         if (var1.method181()) {
            this.method1562(mc.player.getYaw(), mc.player.getPitch());
         } else {
            this.method1559();
         }
      }
   }

   @EventHandler
   public void onAttack(AttackEvent var1) {
      if (AntiCheatModule.INSTANCE.interactRotation.getValue() && mc.player != null) {
         if (var1.method181()) {
            this.method1562(mc.player.getYaw(), mc.player.getPitch());
         } else {
            this.method1559();
         }
      }
   }

   public void method1559() {
      if (AntiCheatModule.INSTANCE.snapBack.is(Enum064.Force)) {
         mc.getNetworkHandler().sendPacket(new Full(mc.player.getX(), mc.player.getY(), mc.player.getZ(), this.field_81uc, this.NpZV2, mc.player.isOnGround()));
      } else if (AntiCheatModule.INSTANCE.snapBack.is(Enum064.Tick)) {
         field_7yi98G = true;
      }
   }

   public void method1560(Vec3d var1) {
      this.method1564(var1);
      this.method1563(var1);
   }

   public void method1561(BlockPos var1, Direction var2) {
      Vec3d vec3d = var1.toCenterPos().add(new Vec3d(var2.getVector().getX() * 0.5, var2.getVector().getY() * 0.5, var2.getVector().getZ() * 0.5));
      this.method1560(vec3d);
   }

   public void method1562(float var1, float var2) {
      this.method1571(var1, var2, true);
      if (AntiCheatModule.INSTANCE.grimRotation.getValue()) {
         mc.getNetworkHandler().sendPacket(new Full(mc.player.getX(), mc.player.getY(), mc.player.getZ(), var1, var2, mc.player.isOnGround()));
      } else {
         mc.getNetworkHandler().sendPacket(new LookAndOnGround(var1, var2, mc.player.isOnGround()));
      }
   }

   public void method1563(Vec3d var1) {
      float[] afloat = method1573(var1);
      this.method1562(afloat[0], afloat[1]);
   }

   public void method1564(Vec3d var1) {
      v4sq.reset();
      field_4gF23R3K3 = var1;
   }

   public boolean method1565(Vec3d var1, float var2) {
      Vec3d vec3d;
      if (this.XC3I != null) {
         vec3d = this.XC3I;
      } else {
         vec3d = new Vec3d(mc.player.getX(), mc.player.getY() + mc.player.getEyeHeight(mc.player.getPose()), mc.player.getZ());
      }

      float[] afloat = method343(vec3d, var1);
      return this.method1566(afloat[0], afloat[1], var2);
   }

   public boolean method1566(float var1, float var2, float var3) {
      float f1 = MathHelper.angleBetween(var1, this.field_81uc);
      float f;
      boolean flag;
      if (f1 * f1 + (f = Math.abs(var2 - this.NpZV2)) * f <= var3 * var3) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   @EventHandler
   public void onMovementTick(MovementTickEvent var1) {
      if (mc.player != null) {
         this.XC3I = new Vec3d(mc.player.getX(), mc.player.getY() + mc.player.getEyeHeight(mc.player.getPose()), mc.player.getZ());
      }
   }

   @EventHandler
   public void onRotation(RotationEvent var1) {
      if (AntiCheatModule.INSTANCE.method1496() && !PathingHelper.method295()) {
         var1.method398(this.GG22);
         var1.method399(this.j12cMs4f);
      } else {
         Type053 type053 = Type053.method1267(var1.wiNR(), var1.method6());
         Frog.EVENT_BUS.post(type053);
         var1.method398(type053.wiNR());
         var1.method399(type053.method6());
      }
   }

   @EventHandler(priority = 999)
   public void onMovementTick2(MovementTickEvent var1) {
      if (mc.player != null) {
         if (AntiCheatModule.INSTANCE.method1496() && !PathingHelper.method295()) {
            Type053 type053 = Type053.method1267(mc.player.getYaw(), mc.player.getPitch());
            Frog.EVENT_BUS.post(type053);
            this.GG22 = type053.wiNR();
            this.j12cMs4f = type053.method6();
            LSpbbwfCC = this.GG22;
            yMp8m = this.j12cMs4f;
         }
      }
   }

   @EventHandler(priority = -200)
   public void method1567(Type053 var1) {
      Type002 type002 = Type002.method3();
      Frog.EVENT_BUS.post(type002);
      if (type002.CjbTkfa5()) {
         float[] afloat = this.method1570(new float[]{type002.wiNR(), type002.method6()}, type002.method5());
         var1.method398(afloat[0]);
         var1.method399(afloat[1]);
      } else if (type002.method4() != null) {
         float[] afloat1 = this.method1569(type002.method4(), type002.method5());
         var1.method398(afloat1[0]);
         var1.method399(afloat1[1]);
      } else if (!var1.method1268()
         && AntiCheatModule.INSTANCE.look.getValue()
         && field_4gF23R3K3 != null
         && !v4sq.passedMillis((long)(AntiCheatModule.INSTANCE.lookTime.getValue() * 1000.0))) {
         float[] afloat2 = this.method1569(field_4gF23R3K3, AntiCheatModule.INSTANCE.steps.getFloat());
         var1.method398(afloat2[0]);
         var1.method399(afloat2[1]);
      }
   }

   @EventHandler
   public void onTravel(TravelEvent var1) {
      if (AntiCheatModule.INSTANCE.method1496()) {
         if (!PathingHelper.method295()) {
            if (!mc.player.isRiding()) {
               if (var1.method181()) {
                  this.i7i3u = mc.player.getYaw();
                  this.f1ixY3qbV = mc.player.getPitch();
                  mc.player.setYaw(LSpbbwfCC);
                  mc.player.setPitch(yMp8m);
               } else {
                  mc.player.setYaw(this.i7i3u);
                  mc.player.setPitch(this.f1ixY3qbV);
               }
            }
         }
      }
   }

   @EventHandler
   public void onJump(JumpEvent var1) {
      if (AntiCheatModule.INSTANCE.method1496()) {
         if (!PathingHelper.method295()) {
            if (!mc.player.isRiding()) {
               if (var1.method181()) {
                  this.i7i3u = mc.player.getYaw();
                  this.f1ixY3qbV = mc.player.getPitch();
                  mc.player.setYaw(LSpbbwfCC);
                  mc.player.setPitch(yMp8m);
               } else {
                  mc.player.setYaw(this.i7i3u);
                  mc.player.setPitch(this.f1ixY3qbV);
               }
            }
         }
      }
   }

   @EventHandler
   public void method1568(Event086 var1) {
      if (AntiCheatModule.INSTANCE.method1496()) {
         if (!PathingHelper.method295()) {
            if (var1.SvQpJRu == mc.player) {
               var1.OyiQ1FYR1 = LSpbbwfCC;
               var1.bC401o = yMp8m;
               var1.cancel();
            }
         }
      }
   }

   @EventHandler(priority = -999)
   public void onKeyboardInput(KeyboardInputEvent var1) {
      if (AntiCheatModule.INSTANCE.method1496()) {
         if (!PathingHelper.method295()) {
            if (!HoleSnapModule.INSTANCE.isEnabled()) {
               if (!mc.player.isRiding() && !FreecamModule.INSTANCE.isEnabled()) {
                  float f = mc.player.input.movementForward;
                  float f1 = mc.player.input.movementSideways;
                  float f2 = (mc.player.getYaw() - LSpbbwfCC) * (float) (Math.PI / 180.0);
                  float f3 = MathHelper.cos(f2);
                  float f4 = MathHelper.sin(f2);
                  mc.player.input.movementSideways = Math.round(f1 * f3 - f * f4);
                  mc.player.input.movementForward = Math.round(f * f3 + f1 * f4);
               }
            }
         }
      }
   }

   public float[] method1569(Vec3d var1, float var2) {
      float f9;
      if (AntiCheatModule.INSTANCE.serverSide.getValue()) {
         f9 = this.method1580();
      } else {
         f9 = this.field_81uc;
      }

      float f = f9;
      float f10;
      if (AntiCheatModule.INSTANCE.serverSide.getValue()) {
         f10 = this.method1582();
      } else {
         f10 = this.NpZV2;
      }

      float f1 = f10;
      float f2 = MathHelper.wrapDegrees(
         (float)MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(var1.z - mc.player.getZ(), var1.x - mc.player.getX())) - 90.0) - f
      );
      float f3 = (float)(
            -Math.toDegrees(
               Math.atan2(
                  var1.y - (mc.player.getPos().y + mc.player.getEyeHeight(mc.player.getPose())),
                  Math.sqrt(Math.pow(var1.x - mc.player.getX(), 2.0) + Math.pow(var1.z - mc.player.getZ(), 2.0))
               )
            )
         )
         - f1;
      if (AntiCheatModule.INSTANCE.random.getValue()) {
         float f4 = (float)Math.toRadians(27 * (mc.player.age % 30));
         f2 = (float)(f2 + Math.sin(f4) * 3.0) + Type020.method479(-1.0F, 1.0F);
         f3 += Type020.method479(-0.6F, 0.6F);
      }

      if (f2 > 180.0F) {
         f2 -= 180.0F;
      }

      float f15 = 180.0F * var2;
      float f5 = MathHelper.clamp(MathHelper.abs(f2), -f15, f15);
      float f6 = MathHelper.clamp(f3, -45.0F, 45.0F);
      float f13;
      float f14;
      if (f2 > 0.0F) {
         float f11 = f;
         f14 = f5;
         f13 = f11;
      } else {
         float f12 = f;
         f14 = -f5;
         f13 = f12;
      }

      float f7 = f13 + f14;
      float f8 = MathHelper.clamp(f1 + f6, -90.0F, 90.0F);
      return new float[]{f7, f8};
   }

   public float[] method1570(float[] var1, float var2) {
      float f10;
      if (AntiCheatModule.INSTANCE.serverSide.getValue()) {
         f10 = this.method1580();
      } else {
         f10 = this.field_81uc;
      }

      float f = f10;
      float f11;
      if (AntiCheatModule.INSTANCE.serverSide.getValue()) {
         f11 = this.method1582();
      } else {
         f11 = this.NpZV2;
      }

      float f1 = f11;
      float f2 = MathHelper.wrapDegrees(var1[0] - f);
      float f3 = var1[1] - f1;
      if (AntiCheatModule.INSTANCE.random.getValue()) {
         float f4 = (float)Math.toRadians(27 * (mc.player.age % 30));
         f2 = (float)(f2 + Math.sin(f4) * 3.0) + Type020.method479(-1.0F, 1.0F);
         f3 += Type020.method479(-0.6F, 0.6F);
      }

      if (f2 > 180.0F) {
         f2 -= 180.0F;
      }

      float f16 = 180.0F * var2;
      float f5 = 90.0F * var2;
      float f6 = MathHelper.clamp(MathHelper.abs(f2), -f16, f16);
      float f7 = MathHelper.clamp(f3, -f5, f5);
      float f14;
      float f15;
      if (f2 > 0.0F) {
         float f12 = f;
         f15 = f6;
         f14 = f12;
      } else {
         float f13 = f;
         f15 = -f6;
         f14 = f13;
      }

      float f8 = f14 + f15;
      float f9 = MathHelper.clamp(f1 + f7, -90.0F, 90.0F);
      return new float[]{f8, f9};
   }

   @EventHandler(priority = -999)
   public void onPacketEventSent(PacketEvent.Sent var1) {
      if (mc.player != null) {
         Packet packet = var1.getPacket();
         PlayerMoveC2SPacket playermovec2spacket;
         if (packet instanceof PlayerMoveC2SPacket && (playermovec2spacket = (PlayerMoveC2SPacket)packet).changesLook()) {
            this.method1581(playermovec2spacket.getYaw(this.method1580()));
            this.method1583(playermovec2spacket.getPitch(this.method1582()));
            this.method1571(this.method1580(), this.method1582(), ClientSettingModule.INSTANCE.sync.getValue());
         }
      }
   }

   @EventHandler
   public void onPlayerTick(PlayerTickEvent var1) {
      if (var1.method180()) {
         this.method1571(this.method1580(), this.method1582(), false);
      }
   }

   public void method1571(float var1, float var2, boolean var3) {
      if (mc.player != null) {
         if (mc.player.age != this.J400g || var3) {
            this.J400g = mc.player.age;
            field_8NdWy40 = RaDpdBo1;
            dZ3cHyL = G3b97a;
            float f1 = dZ3cHyL;
            float f = var1;
            G3b97a = this.method1572((long)Float.floatToRawIntBits(f) << 32 | Float.floatToRawIntBits(f1) & 4294967295L);
            l7Q2 = Eiw9;
            Eiw9 = var1;
            RaDpdBo1 = var2;
         }
      }
   }

   private float method1572(long var1) {
      float f5 = Float.intBitsToFloat((int)(var1 >> 32));
      float var2 = Float.intBitsToFloat((int)var1);
      float f3 = f5;
      float f1 = var2;
      double d1 = mc.player.getX() - mc.player.prevX;
      double d0;
      if (d1 * d1 + (d0 = mc.player.getZ() - mc.player.prevZ) * d0 > 0.0025000002F) {
         float f = (float)MathHelper.atan2(d0, d1) * (180.0F / (float)Math.PI) - 90.0F;
         float f2 = MathHelper.abs(MathHelper.wrapDegrees(f3) - f);
         f1 = 95.0F < f2 && f2 < 265.0F ? f - 180.0F : f;
      }

      if (mc.player.handSwingProgress > 0.0F) {
         f1 = f3;
      }

      float f4;
      if ((f4 = MathHelper.wrapDegrees(f3 - (f1 = var2 + MathHelper.wrapDegrees(f1 - var2) * 0.3F))) < -75.0F) {
         f4 = -75.0F;
      } else if (f4 >= 75.0F) {
         f4 = 75.0F;
      }

      f1 = f3 - f4;
      if (f4 * f4 > 2500.0F) {
         f1 += f4 * 0.2F;
      }

      return f1;
   }

   public static float[] method343(Vec3d var0, Vec3d var1) {
      double d0 = var1.x - var0.x;
      double d1 = var1.y - var0.y;
      double d2 = var1.z - var0.z;
      double d3 = Math.sqrt(d0 * d0 + d2 * d2);
      float f = (float)Math.toDegrees(Math.atan2(d2, d0)) - 90.0F;
      float f1 = (float)(-Math.toDegrees(Math.atan2(d1, d3)));
      return new float[]{MathHelper.wrapDegrees(f), MathHelper.wrapDegrees(f1)};
   }

   public static float[] method1573(Vec3d var0) {
      Vec3d vec3d = mc.player.getEyePos();
      return method343(vec3d, var0);
   }

   public static float method1574() {
      return RaDpdBo1;
   }

   public static float method1575() {
      return Eiw9;
   }

   public static float method1576() {
      return G3b97a;
   }

   public static float method1577() {
      return field_8NdWy40;
   }

   public static float method1578() {
      return l7Q2;
   }

   public static float method1579() {
      return dZ3cHyL;
   }

   public float method1580() {
      return this.rSlMhm0n;
   }

   public void method1581(float var1) {
      this.rSlMhm0n = var1;
      if (AntiCheatModule.INSTANCE.forceSync.getValue() && Frog.SERVER.Wz2n.passedSeconds(0.15)) {
         ((IClientPlayerEntity)mc.player).setLastYaw(var1);
      }
   }

   public float method1582() {
      return this.I2glwNT9;
   }

   public void method1583(float var1) {
      this.I2glwNT9 = var1;
      if (AntiCheatModule.INSTANCE.forceSync.getValue() && Frog.SERVER.Wz2n.passedSeconds(0.15)) {
         ((IClientPlayerEntity)mc.player).setLastPitch(var1);
      }
   }
}
