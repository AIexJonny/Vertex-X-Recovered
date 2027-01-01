package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;
import net.minecraft.util.Hand;

public class InteractBlockEvent extends ClientEvent {
   private static final InteractBlockEvent INSTANCE = new InteractBlockEvent();
   public Hand n0I8;

   private InteractBlockEvent() {
   }

   public static InteractBlockEvent method352(Hand var0) {
      INSTANCE.n0I8 = var0;
      INSTANCE.stage = ClientEvent.Stage.Pre;
      INSTANCE.setCancelled(false);
      return INSTANCE;
   }

   public static InteractBlockEvent method353(Hand var0) {
      INSTANCE.n0I8 = var0;
      INSTANCE.stage = ClientEvent.Stage.Post;
      return INSTANCE;
   }
}
