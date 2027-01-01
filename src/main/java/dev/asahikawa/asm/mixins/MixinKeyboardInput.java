package dev.asahikawa.asm.mixins;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.other.KeyboardInputEvent;
import net.minecraft.client.input.KeyboardInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public class MixinKeyboardInput {
   @Inject(
      method = "tick",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/input/KeyboardInput;sneaking:Z", shift = Shift.AFTER),
      cancellable = true
   )
   private void keyInput(boolean var1, float var2, CallbackInfo var3) {
      KeyboardInputEvent keyboardinputevent = KeyboardInputEvent.method857();
      Frog.EVENT_BUS.post(keyboardinputevent);
      if (keyboardinputevent.isCancelled()) {
         var3.cancel();
      }
   }
}
