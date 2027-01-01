package dev.asahikawa.asm.mixins;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.other.BlockEntityRenderEvent;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderDispatcher;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockEntityRenderDispatcher.class)
public abstract class MixinBlockEntityRenderDispatcher {
   @Inject(
      method = "render(Lnet/minecraft/block/entity/BlockEntity;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private <E extends BlockEntity> void onRenderEntity(E var1, float var2, MatrixStack var3, VertexConsumerProvider var4, CallbackInfo var5) {
      BlockEntityRenderEvent blockentityrenderevent = Frog.EVENT_BUS.post(BlockEntityRenderEvent.method600(var1));
      if (blockentityrenderevent.isCancelled()) {
         var5.cancel();
      }
   }
}
