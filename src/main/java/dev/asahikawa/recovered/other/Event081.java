package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;
import net.minecraft.entity.Entity;

public class Event081 extends ClientEvent {
   private static final Event081 INSTANCE = new Event081();
   private Entity e5Kb;

   private Event081() {
   }

   public static Event081 method1725(Entity var0) {
      INSTANCE.e5Kb = var0;
      INSTANCE.setCancelled(false);
      return INSTANCE;
   }

   public Entity method508() {
      return this.e5Kb;
   }
}
