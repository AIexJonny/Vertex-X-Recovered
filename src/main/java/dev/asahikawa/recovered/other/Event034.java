package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;
import net.minecraft.entity.Entity;

public class Event034 extends ClientEvent {
   private static final Event034 INSTANCE = new Event034();
   private Entity B1E29J;

   private Event034() {
   }

   public static Event034 method730(Entity var0) {
      INSTANCE.B1E29J = var0;
      INSTANCE.setCancelled(false);
      return INSTANCE;
   }

   public Entity method508() {
      return this.B1E29J;
   }
}
