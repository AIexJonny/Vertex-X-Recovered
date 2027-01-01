package dev.asahikawa.asm.mixins;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.other.ChunkOcclusionEvent;
import net.minecraft.client.render.chunk.ChunkOcclusionDataBuilder;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChunkOcclusionDataBuilder.class)
public abstract class MixinChunkOcclusionDataBuilder {
   @Inject(method = "markClosed", at = @At("HEAD"), cancellable = true)
   private void onMarkClosed(BlockPos var1, CallbackInfo var2) {
      ChunkOcclusionEvent chunkocclusionevent = Frog.EVENT_BUS.post(ChunkOcclusionEvent.method305());
      if (chunkocclusionevent.isCancelled()) {
         var2.cancel();
      }
   }
}
