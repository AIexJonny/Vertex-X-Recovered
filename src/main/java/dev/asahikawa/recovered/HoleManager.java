package dev.asahikawa.recovered;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.module.BreakerModule;
import dev.asahikawa.recovered.other.Type083;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;

public class HoleManager implements ClientAccess {
   public boolean method1527(BlockPos var1) {
      return this.method1528(var1, true, false, false);
   }

   public boolean method1528(BlockPos var1, boolean var2, boolean var3, boolean var4) {
      int i = 0;

      for (Direction direction : Direction.values()) {
         if (direction != Direction.UP
            && direction != Direction.DOWN
            && (var4 && !mc.world.isAir(var1.offset(direction)) || Frog.HOLE.jfQSmAs(var1.offset(direction)))) {
            i++;
         }
      }

      boolean flag;
      if (var3
            && (
               !mc.world.isAir(var1)
                  || !mc.world.isAir(var1.up())
                  || !mc.world.isAir(var1.up(1))
                  || !mc.world.isAir(var1.up(2))
                  || mc.player.getBlockY() - 1 > var1.getY() && !mc.world.isAir(var1.up(3))
                  || mc.player.getBlockY() - 2 > var1.getY() && !mc.world.isAir(var1.up(4))
            )
         || i <= 3
         || var2 && !Type083.method1781(new Box(var1.add(0, -1, 0)))) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public BlockPos method1529(float var1, boolean var2, boolean var3, boolean var4) {
      BlockPos blockpos = null;
      double d0 = var1 + 1.0F;

      for (BlockPos blockpos1 : Type083.method1779(var1, mc.player.getPos())) {
         if ((blockpos1.getX() == mc.player.getBlockX() && blockpos1.getZ() == mc.player.getBlockZ() || var4 || !(blockpos1.getY() + 1 > mc.player.getY()))
            && (Frog.HOLE.method1528(blockpos1, true, true, var3) || var2 && this.method1530(blockpos1))
            && blockpos1.getY() - mc.player.getBlockY() <= 1) {
            double d1 = MathHelper.sqrt((float)mc.player.squaredDistanceTo(blockpos1.getX() + 0.5, blockpos1.getY() + 0.5, blockpos1.getZ() + 0.5));
            if (blockpos == null || d1 < d0) {
               blockpos = blockpos1;
               d0 = d1;
            }
         }
      }

      return blockpos;
   }

   public boolean method1530(BlockPos var1) {
      Direction direction = this.method1531(var1);
      if (direction != null) {
         boolean flag;
         if (this.method1531(var1.offset(direction)) != null) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      } else {
         return false;
      }
   }

   public Direction method1531(BlockPos var1) {
      if (!this.jfQSmAs(var1.down())) {
         return null;
      }

      if (mc.world.isAir(var1) && mc.world.isAir(var1.up()) && mc.world.isAir(var1.up(2))) {
         int i = 0;
         Direction direction = null;

         for (Direction direction1 : Direction.values()) {
            if (direction1 != Direction.UP && direction1 != Direction.DOWN) {
               if (this.jfQSmAs(var1.offset(direction1))) {
                  i++;
               } else {
                  int j = 0;

                  for (Direction direction2 : Direction.values()) {
                     if (direction2 != Direction.DOWN && direction2 != direction1.getOpposite() && this.jfQSmAs(var1.offset(direction1).offset(direction2))) {
                        j++;
                     }
                  }

                  if (j == 4) {
                     i++;
                  } else {
                     direction = direction1;
                  }
               }
            }
         }

         return i == 3 ? direction : null;
      } else {
         return null;
      }
   }

   public boolean jfQSmAs(BlockPos var1) {
      Block block = mc.world.getBlockState(var1).getBlock();
      return this.method1532(block);
   }

   public boolean method1532(Block var1) {
      boolean flag;
      if (var1 != Blocks.BEDROCK && !BreakerModule.V1884af.contains(var1)) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }
}
