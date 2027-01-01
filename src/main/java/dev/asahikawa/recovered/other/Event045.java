package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;

public class Event045 extends ClientEvent {
   private static final Event045 INSTANCE = new Event045();
   public String P4lZ1Sk;
   public String fuZKsZ;

   private Event045() {
   }

   public static Event045 method935(String var0) {
      INSTANCE.P4lZ1Sk = var0;
      INSTANCE.fuZKsZ = var0;
      INSTANCE.setCancelled(false);
      return INSTANCE;
   }
}
