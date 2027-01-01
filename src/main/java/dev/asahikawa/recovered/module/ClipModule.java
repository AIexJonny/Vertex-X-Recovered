package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.Type008;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type071;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class ClipModule extends ClientModule {
   public static ClipModule INSTANCE;
   private final EnumSetting<ClipModule.Mode> mode = this.register(new EnumSetting<>("Mode", ClipModule.Mode.Clip));
   private final NumberSetting delay = this.register(new NumberSetting("Delay", 5, 1, 10, () -> this.mode.is(ClipModule.Mode.Clip)));
   private final NumberSetting rotationDelay = this.register(new NumberSetting("RotationDelay", 100, 0, 500, () -> this.mode.is(ClipModule.Mode.NoPacket)));
   private final BooleanSetting obsidian = this.register(new BooleanSetting("Obsidian", false, () -> this.mode.is(ClipModule.Mode.NoPacket)));
   private final BooleanSetting move = this.register(new BooleanSetting("Move", true, () -> this.mode.is(ClipModule.Mode.NoPacket)));
   private final BooleanSetting moveIn = this.register(new BooleanSetting("MoveIn", true, () -> {
      boolean flag;
      if (this.mode.is(ClipModule.Mode.NoPacket) && this.move.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting invalidPacket = this.register(new BooleanSetting("InvalidPacket", true, () -> this.mode.is(ClipModule.Mode.NoPacket)));
   private final Stopwatch L0On3 = new Stopwatch();
   private boolean Lgwt2fq7s = true;
   private int field_585n3M;
   private static final double field_73A4t2 = 0.20000996883537;

   public ClipModule() {
      super("Clip", ClientModule.Category.Exploit);
      this.setLocalizedName("卡墙");
      INSTANCE = this;
   }

   @Override
   public void onDisable() {
      this.field_585n3M = 0;
   }

   @Override
   public String getInfo() {
      return this.mode.is(ClipModule.Mode.NoPacket) ? String.valueOf(this.L0On3.elapsedMillis()) : String.valueOf(this.field_585n3M);
   }

   @Override
   public void onEnable() {
      if (!isClientUnavailable()) {
         if (this.mode.is(ClipModule.Mode.NoPacket) && this.move.getValue()) {
            this.Lgwt2fq7s = false;
            if (this.moveIn.getValue()) {
               Direction direction = mc.player.getHorizontalFacing();
               mc.player.setPosition(mc.player.getX() + direction.getOffsetX() * 0.5, mc.player.getY(), mc.player.getZ() + direction.getOffsetZ() * 0.5);
               mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY(), mc.player.getZ(), true));
            } else {
               mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY(), mc.player.getZ(), true));
               mc.player
                  .setPosition(
                     this.method511(mc.player.getX(), Math.floor(mc.player.getX()) + 0.23, Math.floor(mc.player.getX()) + 0.77),
                     mc.player.getY(),
                     this.method511(mc.player.getZ(), Math.floor(mc.player.getZ()) + 0.23, Math.floor(mc.player.getZ()) + 0.77)
                  );
               mc.getNetworkHandler()
                  .sendPacket(
                     new PositionAndOnGround(
                        this.method511(mc.player.getX(), Math.floor(mc.player.getX()) + 0.23, Math.floor(mc.player.getX()) + 0.77),
                        mc.player.getY(),
                        this.method511(mc.player.getZ(), Math.floor(mc.player.getZ()) + 0.23, Math.floor(mc.player.getZ()) + 0.77),
                        true
                     )
                  );
            }

            this.Lgwt2fq7s = true;
         }
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (this.mode.is(ClipModule.Mode.NoPacket)) {
         if (!this.method510() && this.move.getValue()) {
            this.disable();
         }
      } else if (this.mode.is(ClipModule.Mode.Clip)) {
         if (Type071.method1546()) {
            this.field_585n3M = 0;
            return;
         }

         if (mc.player.age % this.delay.getValue() == 0.0) {
            mc.player
               .setPosition(
                  mc.player.getX()
                     + MathHelper.clamp(
                        this.method511(mc.player.getX(), Math.floor(mc.player.getX()) + 0.241, Math.floor(mc.player.getX()) + 0.759) - mc.player.getX(),
                        -0.03,
                        0.03
                     ),
                  mc.player.getY(),
                  mc.player.getZ()
                     + MathHelper.clamp(
                        this.method511(mc.player.getZ(), Math.floor(mc.player.getZ()) + 0.241, Math.floor(mc.player.getZ()) + 0.759) - mc.player.getZ(),
                        -0.03,
                        0.03
                     )
               );
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY(), mc.player.getZ(), true));
            mc.getNetworkHandler()
               .sendPacket(
                  new PositionAndOnGround(
                     this.method511(mc.player.getX(), Math.floor(mc.player.getX()) + 0.23, Math.floor(mc.player.getX()) + 0.77),
                     mc.player.getY(),
                     this.method511(mc.player.getZ(), Math.floor(mc.player.getZ()) + 0.23, Math.floor(mc.player.getZ()) + 0.77),
                     true
                  )
               );
            this.field_585n3M++;
         }
      } else if (this.mode.is(ClipModule.Mode.HitboxDesync)) {
         Direction direction = mc.player.getHorizontalFacing();
         Box box = mc.player.getBoundingBox();
         Vec3d vec3d = box.getCenter();
         Vec3d vec3d1 = new Vec3d(direction.getUnitVector());
         Vec3d vec3d2 = this.method509(new Type008(vec3d).toCenterPos().add(0.0, -0.5, 0.0).add(vec3d1.multiply(0.20000996883537)), direction);
         ClientPlayerEntity clientplayerentity2;
         double d0;
         if (vec3d2.x == 0.0) {
            ClientPlayerEntity clientplayerentity = mc.player;
            d0 = mc.player.getX();
            clientplayerentity2 = clientplayerentity;
         } else {
            ClientPlayerEntity clientplayerentity1 = mc.player;
            d0 = vec3d2.x;
            clientplayerentity2 = clientplayerentity1;
         }

         double d8 = mc.player.getY();
         ClientPlayerEntity clientplayerentity5;
         double d5;
         double d6;
         double d7;
         if (vec3d2.z == 0.0) {
            double d2 = d8;
            double d1 = d0;
            ClientPlayerEntity clientplayerentity3 = clientplayerentity2;
            d7 = mc.player.getZ();
            d6 = d2;
            d5 = d1;
            clientplayerentity5 = clientplayerentity3;
         } else {
            double d4 = d8;
            double d3 = d0;
            ClientPlayerEntity clientplayerentity4 = clientplayerentity2;
            d7 = vec3d2.z;
            d6 = d4;
            d5 = d3;
            clientplayerentity5 = clientplayerentity4;
         }

         clientplayerentity5.setPosition(d5, d6, d7);
         this.disable();
      }
   }

   private Vec3d method509(Vec3d var1, Direction var2) {
      return new Vec3d(var1.x * Math.abs(var2.getOffsetX()), var1.y * Math.abs(var2.getOffsetY()), var1.z * Math.abs(var2.getOffsetZ()));
   }

   @EventHandler
   public void onPacketEventSend(PacketEvent.Send var1) {
      if (!isClientUnavailable() && this.mode.is(ClipModule.Mode.NoPacket)) {
         Packet packet;
         if (this.Lgwt2fq7s && (packet = var1.getPacket()) instanceof PlayerMoveC2SPacket) {
            PlayerMoveC2SPacket playermovec2spacket = (PlayerMoveC2SPacket)packet;
            if (!this.method510()) {
               if (this.move.getValue()) {
                  this.disable();
               }

               return;
            }

            if (playermovec2spacket.changesLook() && this.L0On3.passedMillis(this.rotationDelay.getValue())) {
               float f = playermovec2spacket.getYaw(0.0F);
               float f1 = playermovec2spacket.getPitch(0.0F);
               this.Lgwt2fq7s = false;
               if (this.invalidPacket.getValue()) {
                  mc.getNetworkHandler().sendPacket(new Full(mc.player.getX(), mc.player.getY() + 1337.0, mc.player.getZ(), f, f1, false));
                  mc.getNetworkHandler().sendPacket(new Full(mc.player.getX(), mc.player.getY() - 1337.0, mc.player.getZ(), f, f1, false));
               } else {
                  mc.getNetworkHandler().sendPacket(new Full(mc.player.getX(), mc.player.getY() + 2.0, mc.player.getZ(), f, f1, false));
                  mc.getNetworkHandler().sendPacket(new Full(mc.player.getX(), mc.player.getY() - 2.0, mc.player.getZ(), f, f1, false));
               }

               this.Lgwt2fq7s = true;
               this.L0On3.reset();
            }

            var1.cancel();
         }
      }
   }

   public boolean method510() {
      BlockPos blockpos = Type046.method943(true);

      for (int i = -1; i <= 1; i++) {
         for (int j = -1; j <= 1; j++) {
            for (int k = -1; k <= 1; k++) {
               BlockPos blockpos1 = blockpos.add(i, j, k);
               if ((
                     mc.world.getBlockState(blockpos1).getBlock() == Blocks.BEDROCK
                        || mc.world.getBlockState(blockpos1).getBlock() == Blocks.OBSIDIAN && this.obsidian.getValue()
                  )
                  && mc.player.getBoundingBox().intersects(new Box(blockpos1))) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private double method511(double var1, double var3, double var5) {
      double d0 = var5 - var1;
      double d1 = var1 - var3;
      return d0 > d1 ? var3 : var5;
   }

   public enum Mode {
      HitboxDesync,
      Clip,
      NoPacket;
   }
}
