package dev.asahikawa.asm.mixins.sodium;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.asahikawa.recovered.module.XrayModule;
import net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.BlockOcclusionCache;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = BlockOcclusionCache.class, remap = false)
public abstract class SodiumBlockOcclusionCacheMixin {
   @ModifyReturnValue(method = "shouldDrawSide", at = @At("RETURN"))
   private boolean shouldDrawSide(boolean var1, BlockState var2, BlockView var3, BlockPos var4, Direction var5) {
      return XrayModule.INSTANCE.isEnabled() ? XrayModule.INSTANCE.method1347(var2, var3, var4, var5, var1) : var1;
   }
}
