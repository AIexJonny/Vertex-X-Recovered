package dev.asahikawa.asm.mixins;

import dev.asahikawa.recovered.module.XrayModule;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.block.BlockModelRenderer;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockRenderView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockModelRenderer.class)
public abstract class MixinBlockModelRenderer {
   @Inject(method = {"renderSmooth", "renderFlat"}, at = @At("HEAD"), cancellable = true)
   private void onRenderSmooth(
      BlockRenderView var1,
      BakedModel var2,
      BlockState var3,
      BlockPos var4,
      MatrixStack var5,
      VertexConsumer var6,
      boolean var7,
      Random var8,
      long var9,
      int var11,
      CallbackInfo var12
   ) {
      if (XrayModule.method1346(var3)) {
         var12.cancel();
      }
   }
}
