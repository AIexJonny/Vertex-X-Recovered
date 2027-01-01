package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.other.Type014;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket.Status;
import net.minecraft.network.packet.s2c.common.ResourcePackSendS2CPacket;

public class NoResourcePackModule extends ClientModule {
   public static NoResourcePackModule INSTANCE;
   private boolean field_6s3LpqX;
   private boolean field_0adQauUBk;
   private int cy0Wc6R5R;

   public NoResourcePackModule() {
      super("NoResourcePack", ClientModule.Category.Exploit);
      this.setLocalizedName("反资源包");
      INSTANCE = this;
   }

   @EventHandler
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      if (var1.getPacket() instanceof ResourcePackSendS2CPacket) {
         this.field_6s3LpqX = true;
         this.field_0adQauUBk = false;
         this.cy0Wc6R5R = 0;
         var1.cancel();
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (this.field_6s3LpqX) {
         this.cy0Wc6R5R++;
         if (this.cy0Wc6R5R > 15 && !this.field_0adQauUBk) {
            mc.getNetworkHandler().sendPacket(new ResourcePackStatusC2SPacket(mc.player.getUuid(), Status.ACCEPTED));
            this.field_0adQauUBk = true;
         }

         if (this.cy0Wc6R5R > 40) {
            mc.getNetworkHandler().sendPacket(new ResourcePackStatusC2SPacket(mc.player.getUuid(), Status.SUCCESSFULLY_LOADED));
            this.field_6s3LpqX = false;
         }
      }
   }
}
