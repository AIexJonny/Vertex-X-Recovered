package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;

public class ClientTickEvent extends ClientEvent {
   private static final ClientTickEvent JIoR6 = new ClientTickEvent();

   private ClientTickEvent() {
   }

   public static ClientTickEvent method1016(ClientEvent.Stage var0) {
      JIoR6.stage = var0;
      return JIoR6;
   }
}
