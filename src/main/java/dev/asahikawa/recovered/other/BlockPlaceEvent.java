package dev.asahikawa.recovered.other;

import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;

public class BlockPlaceEvent {
   private static final BlockPlaceEvent INSTANCE = new BlockPlaceEvent();
   public BlockPos KmGQgZQl3;
   public Block jL48dS;

   private BlockPlaceEvent() {
   }

   public static BlockPlaceEvent method1742(BlockPos var0, Block var1) {
      INSTANCE.KmGQgZQl3 = var0;
      INSTANCE.jL48dS = var1;
      return INSTANCE;
   }
}
