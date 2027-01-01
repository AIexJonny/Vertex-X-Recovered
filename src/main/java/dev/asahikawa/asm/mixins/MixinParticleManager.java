package dev.asahikawa.asm.mixins;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.other.AddParticleEvent;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ParticleManager.class)
public class MixinParticleManager {
   @Inject(at = @At("HEAD"), method = "addParticle(Lnet/minecraft/client/particle/Particle;)V", cancellable = true)
   public void onAddParticle(Particle var1, CallbackInfo var2) {
      AddParticleEvent addparticleevent = AddParticleEvent.method922(var1);
      Frog.EVENT_BUS.post(addparticleevent);
      if (addparticleevent.isCancelled()) {
         var2.cancel();
      }
   }
}
