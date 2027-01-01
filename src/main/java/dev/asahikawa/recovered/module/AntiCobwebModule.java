package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.Enum054;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type067;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import net.minecraft.block.Blocks;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;

public class AntiCobwebModule extends ClientModule {
   public static AntiCobwebModule INSTANCE;
   private BlockPos P9R5z07r;
   private final Stopwatch field_1q7kQ = new Stopwatch();
   private final Stopwatch idv9z = new Stopwatch();
   private final NumberSetting safeHealth = this.register(new NumberSetting("SafeHealth", 5.0, 0.0, 20.0, 0.5).suffix("hp"));

   public AntiCobwebModule() {
      super("AntiCobweb", "Uses crystal to break cobwebs around you", ClientModule.Category.Combat);
      this.setLocalizedName("自动破网");
      INSTANCE = this;
   }

   @Override
   public void onDisable() {
      this.P9R5z07r = null;
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!isClientUnavailable()) {
         if (!var1.method180()) {
            BlockPos blockpos = mc.player.getBlockPos();
            BlockPos blockpos1 = null;
            if (mc.world.getBlockState(blockpos).getBlock() == Blocks.COBWEB) {
               blockpos1 = blockpos;
            } else if (mc.world.getBlockState(blockpos.up()).getBlock() == Blocks.COBWEB) {
               blockpos1 = blockpos.up();
            }

            if (blockpos1 == null) {
               this.P9R5z07r = null;
            } else if (!(mc.player.getHealth() + mc.player.getAbsorptionAmount() <= this.safeHealth.getValue())) {
               if (this.P9R5z07r != null && this.field_1q7kQ.passedMillis(100.0)) {
                  this.method366(this.P9R5z07r);
                  this.P9R5z07r = null;
               } else {
                  if (this.P9R5z07r == null && this.idv9z.passedMillis(300.0)) {
                     BlockPos blockpos2 = this.method363(blockpos1);
                     if (blockpos2 != null) {
                        this.method365(blockpos2);
                     }
                  }
               }
            }
         }
      }
   }

   @EventHandler
   public void method55(Type067 var1) {
      if (this.P9R5z07r != null && var1.method508() instanceof EndCrystalEntity endcrystalentity && endcrystalentity.getBlockPos().equals(this.P9R5z07r)) {
         this.method367(endcrystalentity);
         this.P9R5z07r = null;
      }
   }

   private BlockPos method363(BlockPos var1) {
      BlockPos blockpos = null;
      double d0 = Double.MAX_VALUE;

      for (int i = -3; i <= 3; i++) {
         for (int j = -3; j <= 3; j++) {
            if (i != 0 || j != 0) {
               BlockPos blockpos1 = new BlockPos(var1.getX() + i, var1.getY(), var1.getZ() + j);
               if (this.method364(blockpos1)) {
                  double d1 = blockpos1.getSquaredDistance(var1);
                  if (d1 < d0) {
                     d0 = d1;
                     blockpos = blockpos1;
                  }
               }
            }
         }
      }

      return blockpos;
   }

   private boolean method364(BlockPos var1) {
      BlockPos blockpos = var1.down();
      boolean flag;
      if ((Type083.method54(blockpos) == Blocks.BEDROCK || Type083.method54(blockpos) == Blocks.OBSIDIAN)
         && Type083.method1767(blockpos) != null
         && mc.world.isAir(var1)
         && mc.world.isAir(var1.up())) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private void method365(BlockPos var1) {
      int i = Type082.method1709(Items.END_CRYSTAL);
      if (i != -1) {
         boolean flag1;
         if (mc.player.getOffHandStack().getItem() == Items.END_CRYSTAL) {
            flag1 = true;
         } else {
            flag1 = false;
         }

         boolean flag = flag1;
         int j = mc.player.getInventory().selectedSlot;
         if (!flag) {
            Type082.fre9(i);
         }

         BlockPos blockpos = var1.down();
         Direction direction = Type083.method1766(blockpos);
         BlockPos blockpos3;
         Direction direction3;
         boolean flag4;
         Hand hand;
         if (flag) {
            boolean flag2 = false;
            Direction direction1 = direction;
            BlockPos blockpos1 = blockpos;
            hand = Hand.OFF_HAND;
            flag4 = flag2;
            direction3 = direction1;
            blockpos3 = blockpos1;
         } else {
            boolean flag3 = false;
            Direction direction2 = direction;
            BlockPos blockpos2 = blockpos;
            hand = Hand.MAIN_HAND;
            flag4 = flag3;
            direction3 = direction2;
            blockpos3 = blockpos2;
         }

         Type083.method1758(blockpos3, direction3, flag4, hand, Enum054.All);
         if (!flag) {
            Type082.fre9(j);
         }

         this.P9R5z07r = var1;
         this.idv9z.reset();
         this.field_1q7kQ.reset();
      }
   }

   private void method366(BlockPos var1) {
      for (EndCrystalEntity endcrystalentity : Type083.method1747(
         new Box(var1.getX(), var1.getY(), var1.getZ(), var1.getX() + 1, var1.getY() + 2, var1.getZ() + 1)
      )) {
         if (endcrystalentity.isAlive()) {
            this.method367(endcrystalentity);
            return;
         }
      }
   }

   private void method367(EndCrystalEntity var1) {
      mc.getNetworkHandler().sendPacket(PlayerInteractEntityC2SPacket.attack(var1, mc.player.isSneaking()));
      mc.player.resetLastAttackedTicks();
      Type046.method946(Hand.MAIN_HAND, Enum054.All);
   }
}
