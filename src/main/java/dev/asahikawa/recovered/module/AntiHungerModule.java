package dev.asahikawa.recovered.module;

import dev.asahikawa.asm.accessors.IPlayerMoveC2SPacket;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.PacketEvent;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;

public class AntiHungerModule extends ClientModule {
   public static AntiHungerModule INSTANCE;
   private final BooleanSetting sprint = this.register(new BooleanSetting("Sprint", false));
   private final BooleanSetting ground = this.register(new BooleanSetting("Ground", true));

   public AntiHungerModule() {
      super("AntiHunger", ClientModule.Category.Exploit);
      this.setLocalizedName("防掉饱食度");
      INSTANCE = this;
   }

   @EventHandler(priority = -100)
   public void onPacketEventSend(PacketEvent.Send var1) {
      {
         if (!AutoPearlModule.G74tP5O5E && !PhaseModule.INSTANCE.isEnabled()) {
            if (var1.getPacket() instanceof ClientCommandC2SPacket clientcommandc2spacket
               && this.sprint.getValue()
               && clientcommandc2spacket.getMode() == Mode.START_SPRINTING) {
               var1.cancel();
            }

            if (var1.getPacket() instanceof PlayerMoveC2SPacket
               && this.ground.getValue()
               && mc.player.fallDistance <= 0.0F
               && !mc.interactionManager.isBreakingBlock()) {
               ((IPlayerMoveC2SPacket)var1.getPacket()).setOnGround(false);
            }
         }
      }
   }
}
