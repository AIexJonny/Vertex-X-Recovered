package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;

public class KeyboardInputEvent extends ClientEvent {
   private static final KeyboardInputEvent INSTANCE = new KeyboardInputEvent();

   private KeyboardInputEvent() {
   }

   public static KeyboardInputEvent method857() {
      INSTANCE.setCancelled(false);
      return INSTANCE;
   }
}
