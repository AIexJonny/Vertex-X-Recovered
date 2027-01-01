package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.other.Type014;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;

public class VClipModule extends ClientModule {
   private final EnumSetting<VClipModule.Mode> mode = this.register(new EnumSetting<>("Mode", VClipModule.Mode.Jump));

   public VClipModule() {
      super("VClip", ClientModule.Category.Movement);
      this.setLocalizedName("纵向穿墙");
   }

   @EventHandler
   public void method17(Type014 var1) {
      this.disable();
      switch ((VClipModule.Mode)this.mode.getValue()) {
         case Glitch:
            double d0 = mc.player.getX();
            double d1 = Math.round(mc.player.getY());
            double d2 = mc.player.getZ();
            boolean flag = mc.player.isOnGround();
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(d0, d1, d2, flag));
            double d3 = 0.005;
            double d4;
            mc.player.setPosition(d0, d4 = d1 - d3, d2);
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(d0, d4, d2, flag));
            mc.player.setPosition(d0, d1 = d4 - d3 * 300.0, d2);
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(d0, d1, d2, flag));
            break;
         case Teleport:
            mc.player.setPosition(mc.player.getX(), mc.player.getY() + 3.0, mc.player.getZ());
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY(), mc.player.getZ(), true));
            break;
         case Jump:
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 0.4199999868869781, mc.player.getZ(), false));
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 0.7531999805212017, mc.player.getZ(), false));
            mc.player.setPosition(mc.player.getX(), mc.player.getY() + 1.0, mc.player.getZ());
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY(), mc.player.getZ(), true));
      }
   }

   public enum Mode {
      Glitch,
      Teleport,
      Jump;
   }
}
