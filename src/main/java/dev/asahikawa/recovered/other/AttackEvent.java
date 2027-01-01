package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;

public class AttackEvent extends ClientEvent {
   public static final AttackEvent INSTANCE = new AttackEvent();

   public static AttackEvent method173() {
      INSTANCE.stage = ClientEvent.Stage.Pre;
      return INSTANCE;
   }

   public static AttackEvent method174() {
      INSTANCE.stage = ClientEvent.Stage.Post;
      return INSTANCE;
   }
}
