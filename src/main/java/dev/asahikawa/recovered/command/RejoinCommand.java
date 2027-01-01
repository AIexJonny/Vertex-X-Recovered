package dev.asahikawa.recovered.command;

import dev.asahikawa.recovered.ClientCommand;
import java.util.List;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.text.Text;

public class RejoinCommand extends ClientCommand {
   public RejoinCommand() {
      super("rejoin", "");
   }

   @Override
   public void execute(String[] var1) {
      mc.executeTask(() -> {
         if (mc.world != null && mc.getCurrentServerEntry() != null) {
            ServerInfo serverinfo = mc.getCurrentServerEntry();
            new DisconnectS2CPacket(Text.of("Self kick")).apply(mc.getNetworkHandler());
            ConnectScreen.connect(new TitleScreen(), mc, ServerAddress.parse(serverinfo.address), serverinfo, false, null);
         }
      });
   }

   @Override
   public String[] suggest(int var1, List<String> var2) {
      return null;
   }
}
