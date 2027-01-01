package dev.asahikawa.asm.mixins;

import dev.asahikawa.recovered.module.XrayModule;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.block.FluidRenderer;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockRenderView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FluidRenderer.class)
public abstract class MixinFluidRenderer {
   @Inject(method = "render", at = @At("HEAD"), cancellable = true)
   private void onRender(BlockRenderView var1, BlockPos var2, VertexConsumer var3, BlockState var4, FluidState var5, CallbackInfo var6) {
      if (XrayModule.method1346(var5.getBlockState())) {
         var6.cancel();
      }
   }
}
