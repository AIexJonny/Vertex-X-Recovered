package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;

public class PlayerTickEvent extends ClientEvent {
   private static final PlayerTickEvent field_9SqREG = new PlayerTickEvent();

   private PlayerTickEvent() {
   }

   public static PlayerTickEvent method1386(ClientEvent.Stage var0) {
      field_9SqREG.stage = var0;
      return field_9SqREG;
   }
}
