package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.other.Type014;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;

public class PacketEatModule extends ClientModule {
   public static PacketEatModule INSTANCE;
   private final BooleanSetting deSync = this.register(new BooleanSetting("DeSync", false));
   private final BooleanSetting noRelease = this.register(new BooleanSetting("NoRelease", true));

   public PacketEatModule() {
      super("PacketEat", ClientModule.Category.Player);
      this.setLocalizedName("发包进食");
      INSTANCE = this;
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (this.deSync.getValue() && mc.player.isUsingItem() && mc.player.getActiveItem().getItem().getComponents().contains(DataComponentTypes.FOOD)) {
         ClientModule.method1298(
            var0 -> new PlayerInteractItemC2SPacket(mc.player.getActiveHand(), var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582())
         );
      }
   }

   @EventHandler
   public void onPacketEventSend(PacketEvent.Send var1) {
      PlayerActionC2SPacket playeractionc2spacket;
      Packet packet;
      if (this.noRelease.getValue()
         && (packet = var1.getPacket()) instanceof PlayerActionC2SPacket
         && (playeractionc2spacket = (PlayerActionC2SPacket)packet).getAction() == Action.RELEASE_USE_ITEM
         && mc.player.getActiveItem().getItem().getComponents().contains(DataComponentTypes.FOOD)) {
         var1.cancel();
      }
   }
}
