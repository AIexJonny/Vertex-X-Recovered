package dev.asahikawa.recovered.module;

import dev.asahikawa.asm.accessors.IPlayerMoveC2SPacket;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.other.Type014;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;

public class NoFallModule extends ClientModule {
   private final EnumSetting<NoFallModule.NoFallMode> mode = this.register(new EnumSetting<>("Mode", NoFallModule.NoFallMode.Packet));
   private final NumberSetting distance = this.register(new NumberSetting("Distance", 3.0, 0.0, 8.0, 0.1));

   public NoFallModule() {
      super("NoFall", "Prevents fall damage.", ClientModule.Category.Player);
      this.setLocalizedName("没有摔落伤害");
   }

   @Override
   public String getInfo() {
      return this.mode.getValue().name();
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (!isClientUnavailable()) {
         if (this.mode.is(NoFallModule.NoFallMode.Grim) && this.method564()) {
            mc.getNetworkHandler()
               .sendPacket(new Full(mc.player.getX(), mc.player.getY() + 1.0E-9, mc.player.getZ(), mc.player.getYaw(), mc.player.getPitch(), false));
            mc.player.onLanding();
         }
      }
   }

   private boolean method564() {
      boolean flag;
      if (mc.player.fallDistance > mc.player.getSafeFallDistance() && !mc.player.isOnGround() && !mc.player.isFallFlying()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   @EventHandler
   public void onPacketEventSend(PacketEvent.Send var1) {
      if (!isClientUnavailable()) {
         for (ItemStack itemstack : mc.player.getArmorItems()) {
            if (itemstack.getItem() == Items.ELYTRA) {
               return;
            }
         }

         if (this.mode.is(NoFallModule.NoFallMode.Packet)) {
            if (var1.getPacket() instanceof PlayerMoveC2SPacket playermovec2spacket
               && mc.player.fallDistance >= (float)this.distance.getValue()
               ) {
               ((IPlayerMoveC2SPacket)playermovec2spacket).setOnGround(true);
            }
         }
      }
   }

   public enum NoFallMode {
      Packet,
      Grim;
   }
}
