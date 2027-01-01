package dev.asahikawa.recovered;

import net.minecraft.network.packet.Packet;

public class PacketEvent extends ClientEvent {
   private final Packet<?> packet;

   public PacketEvent(Packet<?> var1, ClientEvent.Stage var2) {
      super(var2);
      this.packet = var1;
   }

   public Packet<?> getPacket() {
      return this.packet;
   }

   public static class Receive extends PacketEvent {
      public Receive(Packet<?> var1) {
         super(var1, ClientEvent.Stage.Pre);
      }
   }

   public static class Send extends PacketEvent {
      public Send(Packet<?> var1) {
         super(var1, ClientEvent.Stage.Pre);
      }
   }

   public static class Sent extends PacketEvent {
      public Sent(Packet<?> var1) {
         super(var1, ClientEvent.Stage.Post);
      }
   }
}
