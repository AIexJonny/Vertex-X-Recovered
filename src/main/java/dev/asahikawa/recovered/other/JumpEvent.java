package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;

public class JumpEvent extends ClientEvent {
   private static final JumpEvent melJ68C1g = new JumpEvent();

   private JumpEvent() {
   }

   public static JumpEvent method1481(ClientEvent.Stage var0) {
      melJ68C1g.stage = var0;
      return melJ68C1g;
   }
}
