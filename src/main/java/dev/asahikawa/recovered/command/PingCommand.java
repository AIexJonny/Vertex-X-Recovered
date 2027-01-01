package dev.asahikawa.recovered.command;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientCommand;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.PacketEvent;
import java.util.List;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;

public class PingCommand extends ClientCommand {
   private long HxI5u;

   public PingCommand() {
      super("ping", "");
   }

   @Override
   public void execute(String[] var1) {
      this.HxI5u = System.currentTimeMillis();
      mc.getNetworkHandler().sendChatCommand("chat ");
      Frog.EVENT_BUS.subscribe(this);
   }

   @Override
   public String[] suggest(int var1, List<String> var2) {
      return null;
   }

   @EventHandler
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      Packet packet = var1.getPacket();
      GameMessageS2CPacket gamemessages2cpacket;
      if (packet instanceof GameMessageS2CPacket
         && (
            (gamemessages2cpacket = (GameMessageS2CPacket)packet).content().getString().contains("chat.use")
               || gamemessages2cpacket.content().getString().contains("命令")
               || gamemessages2cpacket.content().getString().contains("Bad command")
               || gamemessages2cpacket.content().getString().contains("No such command")
               || gamemessages2cpacket.content().getString().contains("<--[HERE]")
               || gamemessages2cpacket.content().getString().contains("Unknown")
               || gamemessages2cpacket.content().getString().contains("帮助")
               || gamemessages2cpacket.content().getString().contains("执行错误")
         )) {
         long i = System.currentTimeMillis() - this.HxI5u;
         this.method962("ping: " + i + "ms");
         Frog.EVENT_BUS.unsubscribe(this);
      }
   }
}
