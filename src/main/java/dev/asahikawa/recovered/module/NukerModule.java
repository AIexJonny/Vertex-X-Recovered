package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type083;
import net.minecraft.block.Blocks;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class NukerModule extends ClientModule {
   private final NumberSetting range = this.register(new NumberSetting("Range", 4.0, 0.0, 8.0, 0.1));
   private final BooleanSetting down = this.register(new BooleanSetting("Down", false));
   private final BooleanSetting sand = this.register(new BooleanSetting("Sand", false));
   private final NumberSetting breaks = this.register(new NumberSetting("Breaks", 10, 0, 20, this.sand::getValue));

   public NukerModule() {
      super("Nuker", ClientModule.Category.Misc);
      this.setLocalizedName("范围挖掘");
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (PacketMineModule.method94() == null || mc.world.isAir(PacketMineModule.method94())) {
         if (this.sand.getValue()) {
            if (!mc.player.isOnGround()) {
               return;
            }

            int i = 0;

            for (BlockPos blockpos : Type083.method1779(this.range.getFloat(), mc.player.getEyePos())) {
               Direction direction;
               if ((Blocks.SAND == mc.world.getBlockState(blockpos).getBlock() || Blocks.RED_SAND == mc.world.getBlockState(blockpos).getBlock())
                  && (direction = Type083.method1767(blockpos)) != null) {
                  PlaceRenderModule.INSTANCE.jzlPi0(blockpos);
                  Frog.ROTATION.method1563(blockpos.toCenterPos());
                  method1298(var2x -> new PlayerActionC2SPacket(Action.STOP_DESTROY_BLOCK, blockpos, direction, var2x));
                  method1298(var2x -> new PlayerActionC2SPacket(Action.START_DESTROY_BLOCK, blockpos, direction, var2x));
                  method1298(var2x -> new PlayerActionC2SPacket(Action.STOP_DESTROY_BLOCK, blockpos, direction, var2x));
                  Frog.ROTATION.method1559();
                  if (++i >= this.breaks.getValue()) {
                     return;
                  }
               }
            }
         } else {
            BlockPos blockpos1 = this.method1521();
            if (blockpos1 != null) {
               PacketMineModule.INSTANCE.cry2dN3u(blockpos1);
            }
         }
      }
   }

   private BlockPos method1521() {
      BlockPos blockpos = null;

      for (BlockPos blockpos1 : Type083.method1779(this.range.getFloat(), mc.player.getEyePos())) {
         if (!mc.world.isAir(blockpos1) && !PacketMineModule.isMiningRestricted(blockpos1) && Type083.method1767(blockpos1) != null) {
            if (!(blockpos1.getY() < mc.player.getY())) {
               return blockpos1;
            }

            if (blockpos == null && this.down.getValue()) {
               blockpos = blockpos1;
            }
         }
      }

      return blockpos;
   }
}
