package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class AttackBlockEvent extends ClientEvent {
   private BlockPos SsK2c9;
   private Direction A4xw7fZ;
   private static final AttackBlockEvent INSTANCE = new AttackBlockEvent();

   private AttackBlockEvent() {
   }

   public Direction method162() {
      return this.A4xw7fZ;
   }

   public BlockPos method163() {
      return this.SsK2c9;
   }

   public static AttackBlockEvent method164(BlockPos var0, Direction var1) {
      INSTANCE.SsK2c9 = var0;
      INSTANCE.A4xw7fZ = var1;
      INSTANCE.setCancelled(false);
      return INSTANCE;
   }
}
