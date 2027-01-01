package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type050;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;

public class XCarryModule extends ClientModule {
   Screen Ixltd7 = null;

   public XCarryModule() {
      super("XCarry", ClientModule.Category.Exploit);
      this.setLocalizedName("合成栏携带");
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (mc.currentScreen != null
         && !(mc.currentScreen instanceof GameMenuScreen)
         && !(mc.currentScreen instanceof ChatScreen)
         && !(mc.currentScreen instanceof Type050)) {
         this.Ixltd7 = mc.currentScreen;
      }
   }

   @EventHandler
   public void onPacketEventSend(PacketEvent.Send var1) {
      if (this.Ixltd7 instanceof InventoryScreen
         && var1.getPacket() instanceof CloseHandledScreenC2SPacket closehandledscreenc2spacket
         && closehandledscreenc2spacket.getSyncId() == 0) {
         var1.cancel();
      }
   }
}
