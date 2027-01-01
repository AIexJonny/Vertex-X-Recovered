package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.asm.accessors.IVec3d;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.JumpEvent;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import java.util.Iterator;
import net.minecraft.block.Blocks;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class HighJumpPlusModule extends ClientModule {
   public static HighJumpPlusModule INSTANCE;
   private final EnumSetting<HighJumpPlusModule.Mode> mode = this.register(new EnumSetting<>("Mode", HighJumpPlusModule.Mode.HighJump));
   public final NumberSetting height = this.register(new NumberSetting("Height", 30.0, 1.0, 50.0, 1.0, () -> this.mode.is(HighJumpPlusModule.Mode.HighJump)));
   private final NumberSetting distance = this.register(
      new NumberSetting("Distance", 20.0, 5.0, 50.0, 1.0, () -> this.mode.is(HighJumpPlusModule.Mode.LongJump))
   );
   private final BooleanSetting airJump = this.register(new BooleanSetting("AirJump", false));
   private final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", true));
   private final NumberSetting timeout = this.register(new NumberSetting("Timeout", 0.2, 0.05, 0.5, 0.05).suffix("s"));
   private final BooleanSetting autoObsidian = this.register(new BooleanSetting("AutoObsidian", true));
   private final NumberSetting searchRange = this.register(new NumberSetting("SearchRange", 5.0, 1.0, 7.0, 1.0));
   private boolean field_8b288 = false;
   private int e2Expf5Rl = 0;
   private boolean PrA6i0 = false;
   private boolean K6vb = false;
   private int x8Px4 = 0;
   private double r4g71 = 0.0;
   private double field_1MG4mN2n = 0.0;
   private double field_1DOKE = 0.0;
   private BlockPos bR1On = null;

   public HighJumpPlusModule() {
      super("HighJump+", "鬼手水晶+重锤+风弹=稳定高跳30格", ClientModule.Category.Movement);
      this.setLocalizedName("高跳+");
      INSTANCE = this;
   }

   @EventHandler
   public void onJump(JumpEvent var1) {
      if (!isClientUnavailable()) {
         if (!var1.method180()) {
            if (this.airJump.getValue() || mc.player.isOnGround()) {
               int i = Type082.method1709(Items.END_CRYSTAL);
               int j = Type082.method1709(Items.MACE);
               int k = Type082.method1709(Items.WIND_CHARGE);
               if (i != -1 && j != -1 && k != -1) {
                  var1.cancel();
                  int l = mc.player.getInventory().selectedSlot;
                  BlockPos blockpos = this.method1719();
                  if (blockpos == null && this.autoObsidian.getValue()) {
                     int i1 = Type082.method108(Blocks.OBSIDIAN);
                     if (i1 != -1) {
                        Type082.fre9(i1);
                        BlockPos blockpos1 = mc.player.getBlockPos();
                        Type083.method1755(blockpos1.down(), Direction.UP, this.rotate.getValue());
                        blockpos = blockpos1;
                     }
                  }

                  if (blockpos != null) {
                     this.bR1On = blockpos.up();
                     Type082.fre9(i);
                     if (this.rotate.getValue()) {
                        Frog.ROTATION.method1560(blockpos.toCenterPos().add(0.0, 0.5, 0.0));
                     }

                     Type083.method1756(blockpos, Direction.UP, false, Hand.MAIN_HAND);
                     Type082.fre9(j);
                     this.field_8b288 = true;
                     this.e2Expf5Rl = 0;
                     Type082.fre9(l);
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
            if (this.field_8b288) {
               this.e2Expf5Rl++;
               if (this.e2Expf5Rl > 6) {
                  this.field_8b288 = false;
               } else if (this.bR1On != null) {
                  Iterator iterator = Type083.method1747(new Box(this.bR1On).expand(0.5)).iterator();
                  if (iterator.hasNext()) {
                     EndCrystalEntity endcrystalentity = (EndCrystalEntity)iterator.next();
                     int i = Type082.method1709(Items.MACE);
                     int j = mc.player.getInventory().selectedSlot;
                     if (i != -1) {
                        Type082.fre9(i);
                        if (this.rotate.getValue()) {
                           Frog.ROTATION.method1560(endcrystalentity.getPos());
                        }

                        mc.getNetworkHandler().sendPacket(PlayerInteractEntityC2SPacket.attack(endcrystalentity, mc.player.isSneaking()));
                        mc.player.resetLastAttackedTicks();
                        Type082.fre9(j);
                     }

                     this.field_8b288 = false;
                     this.PrA6i0 = true;
                  }
               }
            }

            if (this.PrA6i0) {
               this.PrA6i0 = false;
               int k = Type082.method1709(Items.WIND_CHARGE);
               if (k == -1) {
                  return;
               }

               int i1 = mc.player.getInventory().selectedSlot;
               Type082.fre9(k);
               if (this.rotate.getValue()) {
                  Frog.ROTATION.method1560(new Vec3d(mc.player.getX(), mc.player.getY() - 1.0, mc.player.getZ()));
               }

               method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, mc.player.getYaw(), 90.0F));
               Type082.fre9(i1);
               Vec3d vec3d1 = mc.player.getVelocity();
               this.r4g71 = vec3d1.y;
               this.field_1MG4mN2n = vec3d1.x;
               this.field_1DOKE = vec3d1.z;
               this.K6vb = true;
               this.x8Px4 = 0;
            }

            if (this.K6vb) {
               this.x8Px4++;
               int l = Math.max(1, (int)(this.timeout.getValue() / 0.05));
               if (this.x8Px4 > l) {
                  this.K6vb = false;
               } else {
                  Vec3d vec3d = mc.player.getVelocity();
                  double d4 = vec3d.y - this.r4g71;
                  double d0 = vec3d.x - this.field_1MG4mN2n;
                  double d1 = vec3d.z - this.field_1DOKE;
                  if (Math.abs(d4) > 0.01 || Math.abs(d0) > 0.01 || Math.abs(d1) > 0.01) {
                     if (this.mode.is(HighJumpPlusModule.Mode.LongJump)) {
                        double d2 = Math.sqrt(0.16 * this.distance.getValue());
                        float f = SprintModule.method918(mc.player.getYaw());
                        double d3 = Math.toRadians(f);
                        ((IVec3d)vec3d).setX(-Math.sin(d3) * d2);
                        ((IVec3d)vec3d).setZ(Math.cos(d3) * d2);
                        ((IVec3d)vec3d).setY(vec3d.y + 0.42);
                     } else {
                        double d5 = Math.sqrt(0.16 * this.height.getValue());
                        ((IVec3d)vec3d).setY(d5);
                     }

                     this.K6vb = false;
                  }
               }
            }
         }
      }
   }

   private BlockPos method1719() {
      BlockPos blockpos = mc.player.getBlockPos();
      int i = this.searchRange.getInt();
      BlockPos blockpos1 = null;
      double d0 = Double.MAX_VALUE;

      for (int j = -i; j <= i; j++) {
         for (int k = -i; k <= i; k++) {
            for (int l = -2; l <= 0; l++) {
               BlockPos blockpos2 = blockpos.add(j, l, k);
               if (this.method1720(blockpos2)) {
                  BlockPos blockpos3 = blockpos2.up();
                  if (mc.world.isAir(blockpos3) && (j == 0 && k == 0 && l == 0 || this.method1721(blockpos2))) {
                     double d1 = mc.player.getEyePos().squaredDistanceTo(blockpos2.toCenterPos());
                     if (d1 < d0) {
                        d0 = d1;
                        blockpos1 = blockpos2;
                     }
                  }
               }
            }
         }
      }

      return blockpos1;
   }

   private boolean method1720(BlockPos var1) {
      boolean flag;
      if (mc.world.getBlockState(var1).getBlock() != Blocks.OBSIDIAN && mc.world.getBlockState(var1).getBlock() != Blocks.BEDROCK) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   private boolean method1721(BlockPos var1) {
      Vec3d vec3d = mc.player.getEyePos();
      Vec3d vec3d1 = var1.toCenterPos().add(0.0, 0.5, 0.0);
      Vec3d vec3d2 = vec3d1.subtract(vec3d).normalize();
      double d0 = vec3d.distanceTo(vec3d1);
      boolean flag;
      if (!this.method1722(vec3d, vec3d2, var1, d0)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private boolean method1722(Vec3d var1, Vec3d var2, BlockPos var3, double var4) {
      double d0 = 0.1;

      for (double d1 = 0.0; d1 < var4; d1 += d0) {
         Vec3d vec3d = var1.add(var2.multiply(d1));
         BlockPos blockpos = BlockPos.ofFloored(vec3d);
         if (!blockpos.equals(var3) && !mc.world.isAir(blockpos)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void onDisable() {
      this.field_8b288 = false;
      this.PrA6i0 = false;
      this.K6vb = false;
      this.x8Px4 = 0;
      this.e2Expf5Rl = 0;
      this.bR1On = null;
   }

   @Override
   public String getInfo() {
      String s;
      if (this.mode.is(HighJumpPlusModule.Mode.LongJump)) {
         int i = (int)this.distance.getValue();
         s = i + "格";
      } else {
         int j = (int)this.height.getValue();
         s = j + "格";
      }

      return s;
   }

   public enum Mode {
      HighJump,
      LongJump;
   }
}
