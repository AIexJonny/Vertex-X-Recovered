package dev.asahikawa.asm.mixins;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.module.KillEffectModule;
import dev.asahikawa.recovered.other.DisconnectEvent;
import dev.asahikawa.recovered.other.Event005;
import dev.asahikawa.recovered.other.Event045;
import dev.asahikawa.recovered.other.Event047;
import dev.asahikawa.recovered.other.Event068;
import dev.asahikawa.recovered.other.Type013;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientCommonNetworkHandler;
import net.minecraft.client.network.ClientConnectionState;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.NetworkThreadUtils;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.c2s.play.TeleportConfirmC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.s2c.play.CloseScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.EnterReconfigurationS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityDamageS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.PositionFlag;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class MixinClientPlayNetworkHandler extends ClientCommonNetworkHandler {
   @Shadow
   private ClientWorld world;
   @Unique
   private boolean frog$worldNotNull;
   @Unique
   private boolean ignore;

   protected MixinClientPlayNetworkHandler(MinecraftClient var1, ClientConnection var2, ClientConnectionState var3) {
      super(var1, var2, var3);
   }

   @Inject(
      method = "onEnterReconfiguration",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/NetworkThreadUtils;forceMainThread(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;Lnet/minecraft/util/thread/ThreadExecutor;)V",
         shift = Shift.AFTER
      )
   )
   private void onEnterReconfiguration(EnterReconfigurationS2CPacket var1, CallbackInfo var2) {
      Frog.EVENT_BUS.post(DisconnectEvent.INSTANCE);
   }

   @Inject(method = "onEntityDamage", at = @At("TAIL"))
   private void frog$trackKillDamage(EntityDamageS2CPacket var1, CallbackInfo var2) {
      KillEffectModule killeffectmodule = KillEffectModule.INSTANCE;
      if (killeffectmodule != null && killeffectmodule.isEnabled()) {
         killeffectmodule.method602(this.world, var1);
      }
   }

   @Inject(method = "onEntityStatus", at = @At("TAIL"))
   private void frog$trackKillStatus(EntityStatusS2CPacket var1, CallbackInfo var2) {
      KillEffectModule killeffectmodule = KillEffectModule.INSTANCE;
      if (killeffectmodule != null && killeffectmodule.isEnabled() && this.world != null) {
         byte b0 = var1.getStatus();
         if ((b0 == 35 || b0 == 3) && var1.getEntity(this.world) instanceof PlayerEntity playerentity) {
            killeffectmodule.method604(playerentity, b0 == 35);
         }
      }
   }

   @Inject(method = "onGameJoin", at = @At("HEAD"))
   private void onGameJoinHead(GameJoinS2CPacket var1, CallbackInfo var2) {
      this.frog$worldNotNull = this.world != null;
   }

   @Inject(method = "onGameJoin", at = @At("TAIL"))
   private void onGameJoinTail(GameJoinS2CPacket var1, CallbackInfo var2) {
      if (this.frog$worldNotNull) {
         Frog.EVENT_BUS.post(DisconnectEvent.INSTANCE);
      }
   }

   @Shadow
   public abstract void sendChatMessage(String var1);

   @Inject(
      method = "onInventory",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/NetworkThreadUtils;forceMainThread(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;Lnet/minecraft/util/thread/ThreadExecutor;)V",
         shift = Shift.AFTER
      ),
      cancellable = true
   )
   public void onInventoryS2CPacket(InventoryS2CPacket var1, CallbackInfo var2) {
      Event068 event068 = Event068.method1533(var1);
      Frog.EVENT_BUS.post(event068);
      if (event068.isCancelled()) {
         var2.cancel();
      }
   }

   @Inject(method = "sendChatMessage", at = @At("HEAD"), cancellable = true)
   private void onSendChatMessage(String var1, CallbackInfo var2) {
      if (!this.ignore) {
         if (var1.startsWith(Frog.getPrefix())) {
            Frog.COMMAND.method1542(var1.split(" "));
            var2.cancel();
         } else {
            Event045 event045 = Event045.method935(var1);
            Frog.EVENT_BUS.post(event045);
            if (event045.isCancelled()) {
               var2.cancel();
            } else if (!event045.fuZKsZ.equals(event045.P4lZ1Sk)) {
               this.ignore = true;
               this.sendChatMessage(event045.fuZKsZ);
               this.ignore = false;
               var2.cancel();
            }
         }
      }
   }

   @Inject(
      method = "onCloseScreen",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/NetworkThreadUtils;forceMainThread(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;Lnet/minecraft/util/thread/ThreadExecutor;)V",
         shift = Shift.AFTER
      ),
      cancellable = true
   )
   public void onCloseScreen(CloseScreenS2CPacket var1, CallbackInfo var2) {
      Event005 event005 = Event005.method92();
      Frog.EVENT_BUS.post(event005);
      if (event005.isCancelled()) {
         var2.cancel();
      }
   }

   @Redirect(method = "onEntityVelocityUpdate", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;setVelocityClient(DDD)V"), require = 0)
   private void velocityHook(Entity var1, double var2, double var4, double var6) {
      Event047 event047 = Event047.method967(var1, var2, var4, var6, false);
      Frog.EVENT_BUS.post(event047);
      if (!event047.isCancelled()) {
         var1.setVelocityClient(event047.DyfdmL4(), event047.cry2dN3u(), event047.D0383());
      }
   }

   @Redirect(
      method = "onExplosion",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/Vec3d;add(DDD)Lnet/minecraft/util/math/Vec3d;"),
      require = 0
   )
   private Vec3d velocityHook2(Vec3d var1, double var2, double var4, double var6) {
      Event047 event047 = Event047.method967(this.client.player, var2, var4, var6, true);
      Frog.EVENT_BUS.post(event047);
      return !event047.isCancelled() ? var1.add(event047.DyfdmL4(), event047.cry2dN3u(), event047.D0383()) : var1;
   }

}
