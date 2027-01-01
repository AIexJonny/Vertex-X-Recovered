package dev.asahikawa.asm.mixins;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.module.ClientSettingModule;
import dev.asahikawa.recovered.module.InteractTweaksModule;
import dev.asahikawa.recovered.module.SelfTrapModule;
import dev.asahikawa.recovered.other.Type036;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(World.class)
public abstract class MixinWorld {
   @Inject(method = "getBlockState", at = @At("HEAD"), cancellable = true)
   public void blockStateHook(BlockPos var1, CallbackInfoReturnable<BlockState> var2) {
      if (ClientAccess.mc.world != null && ClientAccess.mc.world.isInBuildLimit(var1)) {
         if (SelfTrapModule.n7euo.contains(var1)) {
            var2.setReturnValue(Blocks.AIR.getDefaultState());
            return;
         }

         if (!ClientSettingModule.INSTANCE.mioCompatible.getValue()) {
            boolean flag = Type036.field_8uOxMi13;
            BlockPos blockpos = Type036.haI3H;
            BlockState blockstate = Type036.ntS5;
            if (flag || blockpos != null) {
               WorldChunk worldchunk = ClientAccess.mc.world.getChunk(var1.getX() >> 4, var1.getZ() >> 4);
               BlockState blockstate1 = worldchunk.getBlockState(var1);
               if (blockpos != null && blockstate != null && var1.equals(blockpos)) {
                  var2.setReturnValue(blockstate);
                  return;
               }

               if (flag) {
                  if (Frog.HOLE.method1532(blockstate1.getBlock())) {
                     return;
                  }

                  var2.setReturnValue(Blocks.AIR.getDefaultState());
               }
            } else if (InteractTweaksModule.INSTANCE.L1QX1AZ
               && ClientAccess.mc.world.getChunk(var1.getX() >> 4, var1.getZ() >> 4).getBlockState(var1).getBlock() == Blocks.BEDROCK) {
               var2.setReturnValue(Blocks.AIR.getDefaultState());
            }
         }
      }
   }
}
