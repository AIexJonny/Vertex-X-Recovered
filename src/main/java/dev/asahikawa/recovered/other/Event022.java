package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;
import net.minecraft.entity.Entity;

public class Event022 extends ClientEvent {
   private static final Event022 INSTANCE = new Event022();
   private Entity V98IM66E8;

   private Event022() {
   }

   public static Event022 method507(Entity var0) {
      INSTANCE.V98IM66E8 = var0;
      INSTANCE.setCancelled(false);
      return INSTANCE;
   }

   public Entity method508() {
      return this.V98IM66E8;
   }
}
