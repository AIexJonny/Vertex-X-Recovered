package dev.asahikawa.asm.mixins;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.CommandManager;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.module.ClientSettingModule;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.timeout.TimeoutException;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.handler.PacketEncoderException;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.Packet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientConnection.class)
public class MixinClientConnection {
   @Inject(at = @At("HEAD"), method = "handlePacket", cancellable = true)
   private static <T extends PacketListener> void onHandlePacket(Packet<T> var0, PacketListener var1, CallbackInfo var2) {
      PacketEvent.Receive packetevent$receive = new PacketEvent.Receive(var0);
      Frog.EVENT_BUS.post(packetevent$receive);
      if (packetevent$receive.isCancelled()) {
         var2.cancel();
      }
   }

   @Inject(method = "send(Lnet/minecraft/network/packet/Packet;)V", at = @At("HEAD"), cancellable = true)
   private void onSendPacketPre(Packet<?> var1, CallbackInfo var2) {
      PacketEvent.Send packetevent$send = new PacketEvent.Send(var1);
      Frog.EVENT_BUS.post(packetevent$send);
      if (packetevent$send.isCancelled()) {
         var2.cancel();
      }
   }

   @Inject(method = "send(Lnet/minecraft/network/packet/Packet;)V", at = @At("RETURN"))
   private void onSendPacketPost(Packet<?> var1, CallbackInfo var2) {
      PacketEvent.Sent packetevent$sent = new PacketEvent.Sent(var1);
      Frog.EVENT_BUS.post(packetevent$sent);
   }

   @Inject(method = "exceptionCaught", at = @At("HEAD"), cancellable = true)
   private void exceptionCaught(ChannelHandlerContext var1, Throwable var2, CallbackInfo var3) {
      if (!(var2 instanceof TimeoutException) && !(var2 instanceof PacketEncoderException) && ClientSettingModule.INSTANCE.caughtException.getValue()) {
         if (ClientSettingModule.INSTANCE.log.getValue()) {
            CommandManager.method1538("§4Caught exception §7" + var2.getMessage());
         }

         var3.cancel();
      }
   }
}
