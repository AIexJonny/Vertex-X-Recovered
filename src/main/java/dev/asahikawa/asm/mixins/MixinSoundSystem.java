package dev.asahikawa.asm.mixins;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.other.PlaySoundEvent;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.sound.SoundSystem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SoundSystem.class)
public class MixinSoundSystem {
   @Inject(method = "play(Lnet/minecraft/client/sound/SoundInstance;)V", at = @At("HEAD"), cancellable = true)
   private void onPlay(SoundInstance var1, CallbackInfo var2) {
      PlaySoundEvent playsoundevent = PlaySoundEvent.method339(var1);
      Frog.EVENT_BUS.post(playsoundevent);
      if (playsoundevent.isCancelled()) {
         var2.cancel();
      }
   }
}
