package dev.asahikawa.asm.mixins.sodium;

import dev.asahikawa.recovered.module.XrayModule;
import net.caffeinemc.mods.sodium.client.render.chunk.compile.ChunkBuildBuffers;
import net.caffeinemc.mods.sodium.client.render.chunk.translucent_sorting.TranslucentGeometryCollector;
import net.caffeinemc.mods.sodium.client.world.LevelSlice;
import net.caffeinemc.mods.sodium.fabric.render.FluidRendererImpl;
import net.minecraft.block.BlockState;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = FluidRendererImpl.class, remap = false)
public abstract class SodiumFluidRendererImplMixin {
   @Inject(method = "render", at = @At("HEAD"), cancellable = true)
   private void onRender(
      LevelSlice var1,
      BlockState var2,
      FluidState var3,
      BlockPos var4,
      BlockPos var5,
      TranslucentGeometryCollector var6,
      ChunkBuildBuffers var7,
      CallbackInfo var8
   ) {
      if (XrayModule.method1346(var3.getBlockState())) {
         var8.cancel();
      }
   }
}
