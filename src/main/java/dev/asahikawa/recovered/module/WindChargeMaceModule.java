package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.asm.accessors.IPlayerMoveC2SPacket;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.Type082;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class WindChargeMaceModule extends ClientModule {
   private final BooleanSetting groundSpoof = this.register(new BooleanSetting("GroundSpoof", true));
   private final NumberSetting tickUntilFly = this.register(new NumberSetting("TickUntilFly", 50.0, 0.0, 1000.0, 1.0));
   private final NumberSetting c03Delay = this.register(new NumberSetting("C03Delay", 80.0, 0.0, 1000.0, 1.0));
   private final NumberSetting attackDelay = this.register(new NumberSetting("AttackDelay", 80.0, 0.0, 1000.0, 1.0));
   private final NumberSetting lagHeight = this.register(new NumberSetting("LagHeight", 4.0, 0.0, 10.0, 0.1));
   private final NumberSetting loopDelay = this.register(new NumberSetting("LoopDelay", 400.0, 0.0, 3000.0, 10.0));
   private final NumberSetting attackRange = this.register(new NumberSetting("AttackRange", 6.0, 1.0, 10.0, 0.1));
   private final EnumSetting<WindChargeMaceModule.RotateMode> rotateMode = this.register(
      new EnumSetting<>("RotateMode", WindChargeMaceModule.RotateMode.DEFAULT)
   );
   private int CDUR16 = 0;
   private final Stopwatch V26P3Syb = new Stopwatch();
   private boolean KIEXnN5t = false;
   private boolean field_68VWMz1vE = false;
   private PlayerEntity xzck = null;
   private int field_93qVlG52K = -1;

   public WindChargeMaceModule() {
      super("WindChargeMace", "Wind-charge launch + fake C03 height + Mace strike loop", ClientModule.Category.Exploit);
      this.setLocalizedName("风弹重锤");
   }

   @Override
   public void onEnable() {
      if (isClientUnavailable()) {
         this.setEnabled(false);
      } else {
         this.field_93qVlG52K = mc.player.getInventory().selectedSlot;
         this.CDUR16 = 0;
         this.V26P3Syb.reset();
         this.KIEXnN5t = false;
         this.field_68VWMz1vE = false;
         this.xzck = null;
      }
   }

   @Override
   public void onDisable() {
      if (this.field_93qVlG52K >= 0 && this.field_93qVlG52K <= 8 && !isClientUnavailable()) {
         mc.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(this.field_93qVlG52K));
         mc.player.getInventory().selectedSlot = this.field_93qVlG52K;
      }

      this.field_93qVlG52K = -1;
      this.xzck = null;
      this.CDUR16 = 0;
   }

   @EventHandler
   public void onPacketEventSend(PacketEvent.Send var1) {
      if (!isClientUnavailable()) {
         if (this.groundSpoof.getValue()) {
            Packet packet = var1.getPacket();
            if (packet instanceof PlayerMoveC2SPacket playermovec2spacket && playermovec2spacket.isOnGround()) {
               ((IPlayerMoveC2SPacket)packet).setOnGround(false);
            }
         }
      }
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!isClientUnavailable()) {
         if (!var1.method180()) {
            this.xzck = this.method342();
            if (this.xzck != null) {
               if (this.CDUR16 == 0) {
                  this.fre9(this.xzck);
                  this.method340();
                  this.CDUR16 = 1;
                  this.V26P3Syb.reset();
                  this.KIEXnN5t = false;
                  this.field_68VWMz1vE = false;
               } else if (this.CDUR16 == 1) {
                  if (!this.KIEXnN5t && this.V26P3Syb.passedMillis(this.tickUntilFly.getValue())) {
                     this.wiNR();
                     this.KIEXnN5t = true;
                  }

                  if (!this.field_68VWMz1vE && this.V26P3Syb.passedMillis(this.c03Delay.getValue())) {
                     this.fjozeD8l();
                     this.field_68VWMz1vE = true;
                  }

                  if (this.V26P3Syb.passedMillis(this.attackDelay.getValue())) {
                     if (this.xzck.isAlive() && mc.player.distanceTo(this.xzck) <= this.attackRange.getValue()) {
                        this.fre9(this.xzck);
                        mc.interactionManager.attackEntity(mc.player, this.xzck);
                        mc.player.swingHand(Hand.MAIN_HAND, true);
                     }

                     if (this.V26P3Syb.passedMillis(this.loopDelay.getValue())) {
                        this.CDUR16 = 0;
                        this.V26P3Syb.reset();
                     }
                  }
               }
            }
         }
      }
   }

   private void method340() {
      float f = mc.player.getYaw();
      float f1 = 90.0F;
      float f3 = f1;
      float f2 = f;
      this.method341((long)Float.floatToRawIntBits(f2) << 32 | Float.floatToRawIntBits(f3) & 4294967295L);
      int i = Type082.method1709(Items.WIND_CHARGE);
      if (i != -1) {
         int j = mc.player.getInventory().selectedSlot;
         if (j != i) {
            Type082.fre9(i);
         }

         mc.getNetworkHandler().sendPacket(new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, 0, f, f1));
         mc.player.swingHand(Hand.MAIN_HAND, false);
         if (j != i) {
            Type082.fre9(j);
         }
      }
   }

   private void wiNR() {
      int i = Type082.method1709(Items.MACE);
      if (i != -1) {
         if (mc.player.getInventory().selectedSlot != i) {
            mc.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(i));
            mc.player.getInventory().selectedSlot = i;
         }
      }
   }

   private void fjozeD8l() {
      mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + this.lagHeight.getValue(), mc.player.getZ(), false));
   }

   private void fre9(PlayerEntity var1) {
      WindChargeMaceModule.RotateMode windchargemacemodule$rotatemode = this.rotateMode.getValue();
      if (windchargemacemodule$rotatemode != WindChargeMaceModule.RotateMode.NONE) {
         Vec3d vec3d = var1.getEyePos();
         float[] afloat = method343(mc.player.getEyePos(), vec3d);
         switch (windchargemacemodule$rotatemode) {
            case DEFAULT:
               Frog.ROTATION.method1562(afloat[0], afloat[1]);
            case NONE:
            default:
               break;
            case SMOOTH:
               Frog.ROTATION.method1560(vec3d);
               break;
            case ONTICK:
               Frog.ROTATION.method1560(vec3d);
               break;
            case ROTATEMODE10:
               Frog.ROTATION.method1562(afloat[0], afloat[1]);
         }
      }
   }

   private void method341(long var1) {
      float f1 = Float.intBitsToFloat((int)(var1 >> 32));
      float var2 = Float.intBitsToFloat((int)var1);
      float f = f1;
      WindChargeMaceModule.RotateMode windchargemacemodule$rotatemode = this.rotateMode.getValue();
      if (windchargemacemodule$rotatemode != WindChargeMaceModule.RotateMode.NONE) {
         switch (windchargemacemodule$rotatemode) {
            case SMOOTH:
               Frog.ROTATION.method1562(f, var2);
               break;
            default:
               Frog.ROTATION.method1562(f, var2);
         }
      }
   }

   private PlayerEntity method342() {
      PlayerEntity playerentity = null;
      double d0 = this.attackRange.getValue();

      for (PlayerEntity playerentity1 : mc.world.getPlayers()) {
         if (playerentity1 != mc.player
            && playerentity1.isAlive()
            && !playerentity1.isSpectator()
            && (Frog.FRIEND == null || !Frog.FRIEND.method1585(playerentity1))) {
            double d1 = mc.player.distanceTo(playerentity1);
            if (d1 < d0) {
               d0 = d1;
               playerentity = playerentity1;
            }
         }
      }

      return playerentity;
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

   public enum RotateMode {
      DEFAULT,
      NONE,
      SMOOTH,
      ONTICK,
      ROTATEMODE10;
   }
}
