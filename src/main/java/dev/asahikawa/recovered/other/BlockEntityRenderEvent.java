package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;
import net.minecraft.block.entity.BlockEntity;

public class BlockEntityRenderEvent extends ClientEvent {
   private static final BlockEntityRenderEvent INSTANCE = new BlockEntityRenderEvent();
   public BlockEntity WBtSU81;

   public static BlockEntityRenderEvent method600(BlockEntity var0) {
      INSTANCE.setCancelled(false);
      INSTANCE.WBtSU81 = var0;
      return INSTANCE;
   }
}
