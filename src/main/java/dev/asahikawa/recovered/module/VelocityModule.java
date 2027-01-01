package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.Event047;
import dev.asahikawa.recovered.other.PlayerTickEvent;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type053;
import dev.asahikawa.recovered.other.Type071;
import net.minecraft.block.Blocks;
import net.minecraft.entity.projectile.FishingBobberEntity;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Direction.AxisDirection;

public class VelocityModule extends ClientModule {
   public static VelocityModule INSTANCE;
   private final EnumSetting<VelocityModule.Mode> mode = this.register(new EnumSetting<>("Mode", VelocityModule.Mode.Plain));
   private final NumberSetting lagPause = this.register(new NumberSetting("LagPause", 50, 0, 500, () -> {
      boolean flag;
      if (!this.mode.is(VelocityModule.Mode.Grim) && !this.mode.is(VelocityModule.Mode.Wall)) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }));
   public final BooleanSetting ignorePearlLag = this.register(new BooleanSetting("IgnorePearlLag", true, () -> {
      boolean flag;
      if (!this.mode.is(VelocityModule.Mode.Grim) && !this.mode.is(VelocityModule.Mode.Wall)) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }).method1830());
   private final NumberSetting phaseTime = this.register(new NumberSetting("PhaseTime", 250, 0, 1000, () -> {
      boolean flag;
      if ((this.mode.is(VelocityModule.Mode.Grim) || this.mode.is(VelocityModule.Mode.Wall)) && this.ignorePearlLag.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting noRotation = this.register(new BooleanSetting("NoRotation", false, () -> {
      boolean flag;
      if (!this.mode.is(VelocityModule.Mode.Grim) && !this.mode.is(VelocityModule.Mode.Wall)) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }));
   public final BooleanSetting flagInWall = this.register(new BooleanSetting("FlagInWall", false, () -> {
      boolean flag;
      if (!this.mode.is(VelocityModule.Mode.Grim) && !this.mode.is(VelocityModule.Mode.Wall)) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }).method1830());
   public final BooleanSetting whilePushOut = this.register(new BooleanSetting("WhilePushOut", false, () -> {
      boolean flag;
      if ((this.mode.is(VelocityModule.Mode.Grim) || this.mode.is(VelocityModule.Mode.Wall)) && this.flagInWall.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting staticSetting = this.register(new BooleanSetting("Static", false, () -> this.mode.is(VelocityModule.Mode.Grim)));
   public final BooleanSetting cancelAll = this.register(new BooleanSetting("CancelAll", false, () -> {
      boolean flag;
      if (!this.mode.is(VelocityModule.Mode.None)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting horizontal = this.register(new NumberSetting("Horizontal", 0.0, 0.0, 100.0, 1.0, () -> {
      boolean flag;
      if (!this.mode.is(VelocityModule.Mode.None) && !this.cancelAll.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting vertical = this.register(new NumberSetting("Vertical", 0.0, 0.0, 100.0, 1.0, () -> {
      boolean flag;
      if (!this.mode.is(VelocityModule.Mode.None) && !this.cancelAll.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting whileLiquid = this.register(new BooleanSetting("WhileLiquid", false));
   public final BooleanSetting fallFlying = this.register(new BooleanSetting("FallFlying", false));
   public final BooleanSetting noClimb = this.register(new BooleanSetting("NoClimb", false));
   public final BooleanSetting noWaterPush = this.register(new BooleanSetting("NoWaterPush", false));
   public final BooleanSetting noEntityPush = this.register(new BooleanSetting("NoEntityPush", true));
   public final BooleanSetting noBlockPush = this.register(new BooleanSetting("NoBlockPush", true));
   public final BooleanSetting noFishBob = this.register(new BooleanSetting("NoFishBob", true));
   public final Stopwatch field_9q8C4IAb = new Stopwatch();
   private final Stopwatch field_6c3zs = new Stopwatch();
   private boolean Q999Ys4t0;
   static boolean b4xcMz4l = false;

   public VelocityModule() {
      super("Velocity", ClientModule.Category.Movement);
      this.setLocalizedName("反击退");
      INSTANCE = this;
   }

   @Override
   public String getInfo() {
      if (this.mode.is(VelocityModule.Mode.None)) {
         return null;
      }

      String s6 = this.mode.getValue().name();
      String s4;
      String s5;
      if (this.cancelAll.getValue()) {
         String s2 = s6;
         s5 = "Cancel";
         s4 = s2;
      } else {
         String s3 = s6;
         int k = this.horizontal.getInt();
         int j = this.vertical.getInt();
         int i = k;
         s5 = i + "%, " + j + "%";
         s4 = s3;
      }

      String s1 = s5;
      String s = s4;
      return s + ", " + s1;
   }

   @EventHandler
   public void method359(Type053 var1) {
      if (this.c1gbd7Qj()) {
         var1.method1269(Frog.ROTATION.field_81uc, 89.0F);
      }
   }

   public boolean c1gbd7Qj() {
      boolean flag;
      if (this.isEnabled()
         && (this.mode.is(VelocityModule.Mode.Grim) || this.mode.is(VelocityModule.Mode.Wall))
         && Type046.method938()
         && this.noRotation.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   @EventHandler
   public void method360(Event047 var1) {
      if (!isClientUnavailable()) {
         if (var1.method508() == mc.player) {
            if (!this.mode.is(VelocityModule.Mode.None)) {
               if (!mc.player.isInFluid() || this.whileLiquid.getValue()) {
                  if (!mc.player.isFallFlying() || this.fallFlying.getValue()) {
                     switch ((VelocityModule.Mode)this.mode.getValue()) {
                        case Grim:
                           if (!this.field_6c3zs.passedMillis(this.lagPause.getValue())) {
                              return;
                           }

                           if (!Type046.method938() && this.method163() == null && (!this.staticSetting.getValue() || !Type071.method358())) {
                              return;
                           }

                           if (var1.DyfdmL4() != 0.0 || var1.D0383() != 0.0) {
                              this.Q999Ys4t0 = true;
                           }
                           break;
                        case Wall:
                           if (!this.field_6c3zs.passedMillis(this.lagPause.getValue())) {
                              return;
                           }

                           if (!Type046.method938()) {
                              return;
                           }

                           if (var1.DyfdmL4() != 0.0 || var1.D0383() != 0.0) {
                              this.Q999Ys4t0 = true;
                           }
                     }

                     if (this.cancelAll.getValue()) {
                        var1.cancel();
                     } else {
                        double d0 = this.horizontal.getInt() / 100.0;
                        double d1 = this.vertical.getInt() / 100.0;
                        var1.method412(var1.DyfdmL4() * d0);
                        var1.method414(var1.D0383() * d0);
                        var1.method413(var1.cry2dN3u() * d1);
                     }
                  }
               }
            }
         }
      }
   }

   @EventHandler
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      if (var1.getPacket() instanceof PlayerPositionLookS2CPacket
         && (!this.ignorePearlLag.getValue() || this.field_9q8C4IAb.passedMillis(this.phaseTime.getInt()))) {
         this.field_6c3zs.reset();
      }

      if (!isClientUnavailable()) {
         if (!mc.player.isInFluid() || this.whileLiquid.getValue()) {
            if (this.noFishBob.getValue() && var1.getPacket() instanceof EntityStatusS2CPacket) {
               EntityStatusS2CPacket entitystatuss2cpacket = (EntityStatusS2CPacket)var1.getPacket();
               if (entitystatuss2cpacket.getStatus() == 31
                  && entitystatuss2cpacket.getEntity(mc.world) instanceof FishingBobberEntity fishingbobberentity
                  && fishingbobberentity.getHookedEntity() == mc.player) {
                  var1.setCancelled(true);
               }
            }
         }
      }
   }

   @EventHandler
   public void onPlayerTick(PlayerTickEvent var1) {
      if (!isClientUnavailable()) {
         if (!var1.method180() && (!mc.player.isInFluid() || this.whileLiquid.getValue())) {
            if (this.flagInWall.getValue()) {
               b4xcMz4l = false;
               method361(mc.player.getX() - mc.player.getWidth() * 0.35, mc.player.getZ() + mc.player.getWidth() * 0.35);
               method361(mc.player.getX() - mc.player.getWidth() * 0.35, mc.player.getZ() - mc.player.getWidth() * 0.35);
               method361(mc.player.getX() + mc.player.getWidth() * 0.35, mc.player.getZ() - mc.player.getWidth() * 0.35);
               method361(mc.player.getX() + mc.player.getWidth() * 0.35, mc.player.getZ() + mc.player.getWidth() * 0.35);
            }

            if (!BlinkModule.INSTANCE.isEnabled() || !BlinkModule.INSTANCE.pauseModule.getValue()) {
               if (this.Q999Ys4t0) {
                  if (this.field_6c3zs.passedMillis(this.lagPause.getValue())
                     && (this.flagInWall.getValue() && (!b4xcMz4l || this.whilePushOut.getValue()) || !Type046.method938())) {
                     mc.getNetworkHandler()
                        .sendPacket(
                           new Full(mc.player.getX(), mc.player.getY(), mc.player.getZ(), Frog.ROTATION.field_81uc, Frog.ROTATION.NpZV2, mc.player.isOnGround())
                        );
                     BlockPos blockpos = this.method163();
                     if (blockpos != null) {
                        mc.getNetworkHandler()
                           .sendPacket(new PlayerActionC2SPacket(Action.STOP_DESTROY_BLOCK, blockpos, mc.player.getHorizontalFacing().getOpposite()));
                     }
                  }

                  this.Q999Ys4t0 = false;
               }
            }
         }
      }
   }

   public BlockPos method163() {
      return mc.world.getBlockState(mc.player.getBlockPos().down()).getBlock() == Blocks.OBSIDIAN ? mc.player.getBlockPos().down() : null;
   }

   private static void method361(double var0, double var2) {
      BlockPos blockpos = BlockPos.ofFloored(var0, mc.player.getY(), var2);
      if (method362(blockpos)) {
         double d0 = var0 - blockpos.getX();
         double d1 = var2 - blockpos.getZ();
         Direction direction = null;
         double d2 = Double.MAX_VALUE;

         for (Direction direction1 : new Direction[]{Direction.WEST, Direction.EAST, Direction.NORTH, Direction.SOUTH}) {
            double d4 = direction1.getAxis().choose(d0, 0.0, d1);
            double d3 = direction1.getDirection() == AxisDirection.POSITIVE ? 1.0 - d4 : d4;
            if (d3 < d2 && !method362(blockpos.offset(direction1))) {
               d2 = d3;
               direction = direction1;
            }
         }

         if (direction != null) {
            b4xcMz4l = true;
         }
      }
   }

   private static boolean method362(BlockPos var0) {
      Box box = mc.player.getBoundingBox();
      Box box1 = new Box(var0.getX(), box.minY, var0.getZ(), var0.getX() + 1.0, box.maxY, var0.getZ() + 1.0).contract(1.0E-7);
      return mc.player.getWorld().canCollide(mc.player, box1);
   }

   public enum Mode {
      Plain,
      Grim,
      Wall,
      None;
   }
}
