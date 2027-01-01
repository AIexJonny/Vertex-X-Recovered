package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;

public class Event068 extends ClientEvent {
   private static final Event068 INSTANCE = new Event068();
   public InventoryS2CPacket field_8Y0fA34;

   private Event068() {
   }

   public static Event068 method1533(InventoryS2CPacket var0) {
      INSTANCE.field_8Y0fA34 = var0;
      INSTANCE.setCancelled(false);
      return INSTANCE;
   }
}
