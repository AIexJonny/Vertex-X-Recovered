package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;
import net.minecraft.client.particle.Particle;

public class AddParticleEvent extends ClientEvent {
   private static final AddParticleEvent field_3nRfP = new AddParticleEvent();
   public Particle field_36JW;

   public static AddParticleEvent method922(Particle var0) {
      field_3nRfP.field_36JW = var0;
      field_3nRfP.setCancelled(false);
      return field_3nRfP;
   }
}
