package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;

public class Event005 extends ClientEvent {
   private static final Event005 INSTANCE = new Event005();

   public static Event005 method92() {
      INSTANCE.setCancelled(false);
      return INSTANCE;
   }
}
