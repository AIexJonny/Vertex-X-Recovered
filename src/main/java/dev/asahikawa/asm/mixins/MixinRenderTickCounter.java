package dev.asahikawa.asm.mixins;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.other.RenderTickEvent;
import net.minecraft.client.render.RenderTickCounter.Dynamic;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Dynamic.class)
public class MixinRenderTickCounter {
   @Shadow
   private float lastFrameDuration;
   @Shadow
   private float tickDelta;
   @Shadow
   private long prevTimeMillis;
   @Final
   @Shadow
   private float tickTime;

   @Inject(method = "beginRenderTick(J)I", at = @At("HEAD"), cancellable = true)
   private void beginRenderTickHook(long var1, CallbackInfoReturnable<Integer> var3) {
      RenderTickEvent rendertickevent = RenderTickEvent.method1318();
      Frog.EVENT_BUS.post(rendertickevent);
      if (!rendertickevent.isCancelled()) {
         float f = rendertickevent.method1268() ? rendertickevent.method760() : Frog.TIMER.method760();
         if (f == 1.0F) {
            return;
         }

         this.lastFrameDuration = (float)(var1 - this.prevTimeMillis) / this.tickTime * f;
         this.prevTimeMillis = var1;
         this.tickDelta = this.tickDelta + this.lastFrameDuration;
         int i = (int)this.tickDelta;
         this.tickDelta -= i;
         var3.setReturnValue(i);
      }
   }
}
