package dev.asahikawa.asm.mixins.sodium;

import dev.asahikawa.recovered.module.XrayModule;
import net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderer;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockRenderer.class)
public abstract class SodiumBlockRendererMixin {
   @Inject(
      method = "renderModel",
      at = @At(
         value = "INVOKE",
         target = "Lnet/caffeinemc/mods/sodium/client/model/color/ColorProviderRegistry;getColorProvider(Lnet/minecraft/block/Block;)Lnet/caffeinemc/mods/sodium/client/model/color/ColorProvider;",
         shift = Shift.AFTER
      ),
      cancellable = true
   )
   private void onRenderModel(BakedModel var1, BlockState var2, BlockPos var3, BlockPos var4, CallbackInfo var5) {
      if (XrayModule.method1346(var2)) {
         var5.cancel();
      }
   }
}
