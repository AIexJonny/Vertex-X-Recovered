package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;
import net.minecraft.entity.player.PlayerEntity;

public class TravelEvent extends ClientEvent {
   private static final TravelEvent INSTANCE = new TravelEvent();
   private PlayerEntity field_6qd1Y54;

   private TravelEvent() {
   }

   public static TravelEvent method590(ClientEvent.Stage var0, PlayerEntity var1) {
      INSTANCE.field_6qd1Y54 = var1;
      INSTANCE.stage = var0;
      INSTANCE.setCancelled(false);
      return INSTANCE;
   }

   public PlayerEntity method591() {
      return this.field_6qd1Y54;
   }
}
