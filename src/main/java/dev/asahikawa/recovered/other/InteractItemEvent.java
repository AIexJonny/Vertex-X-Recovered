package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;
import net.minecraft.util.Hand;

public class InteractItemEvent extends ClientEvent {
   private static final InteractItemEvent INSTANCE = new InteractItemEvent();
   public Hand d5mjOH284;

   private InteractItemEvent() {
   }

   public static InteractItemEvent method434(Hand var0) {
      INSTANCE.d5mjOH284 = var0;
      INSTANCE.stage = ClientEvent.Stage.Pre;
      INSTANCE.setCancelled(false);
      return INSTANCE;
   }

   public static InteractItemEvent method435(Hand var0) {
      INSTANCE.d5mjOH284 = var0;
      INSTANCE.stage = ClientEvent.Stage.Post;
      return INSTANCE;
   }
}
