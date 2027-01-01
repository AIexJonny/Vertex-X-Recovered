package dev.asahikawa.asm.mixins;

import com.mojang.authlib.GameProfile;
import dev.asahikawa.Frog;
import dev.asahikawa.asm.accessors.IClientPlayerEntity;
import dev.asahikawa.recovered.ClientEvent;
import dev.asahikawa.recovered.CommandManager;
import dev.asahikawa.recovered.RotationManager;
import dev.asahikawa.recovered.module.AntiCheatModule;
import dev.asahikawa.recovered.module.ClientSettingModule;
import dev.asahikawa.recovered.module.NoSlowModule;
import dev.asahikawa.recovered.module.VelocityModule;
import dev.asahikawa.recovered.other.MoveEvent;
import dev.asahikawa.recovered.other.MovementTickEvent;
import dev.asahikawa.recovered.other.PlayerMoveEvent;
import dev.asahikawa.recovered.other.PlayerTickEvent;
import dev.asahikawa.recovered.other.RotationEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.MovementType;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public abstract class MixinClientPlayerEntity extends AbstractClientPlayerEntity {
   @Shadow
   public Input input;
   @Final
   @Shadow
   protected MinecraftClient client;
   @Unique
   private float preYaw;
   @Unique
   private float prePitch;
   @Unique
   private boolean rotation = false;
   @Shadow
   private double lastX;
   @Shadow
   private double lastBaseY;
   @Shadow
   private double lastZ;
   @Shadow
   private int ticksSinceLastPositionPacketSent;
   @Shadow
   private float lastYaw;
   @Shadow
   private float lastPitch;

   public MixinClientPlayerEntity(ClientWorld var1, GameProfile var2) {
      super(var1, var2);
   }

   @Inject(method = "pushOutOfBlocks", at = @At("HEAD"), cancellable = true)
   private void onPushOutOfBlocksHook(double var1, double var3, CallbackInfo var5) {
      if (VelocityModule.INSTANCE.isEnabled() && VelocityModule.INSTANCE.noBlockPush.getValue()) {
         var5.cancel();
      }
   }

   @Redirect(method = "tickMovement", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;isUsingItem()Z"), require = 0)
   private boolean tickMovementHook(ClientPlayerEntity var1) {
      return NoSlowModule.INSTANCE.method1735() ? false : var1.isUsingItem();
   }

   @Inject(at = @At("HEAD"), method = "tickNausea", cancellable = true)
   private void updateNausea(CallbackInfo var1) {
      if (ClientSettingModule.INSTANCE.method1490()) {
         var1.cancel();
      }
   }

   @Inject(
      method = "move",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/network/AbstractClientPlayerEntity;move(Lnet/minecraft/entity/MovementType;Lnet/minecraft/util/math/Vec3d;)V"
      ),
      cancellable = true
   )
   public void onMoveHook(MovementType var1, Vec3d var2, CallbackInfo var3) {
      MoveEvent moveevent = MoveEvent.method411(var2.x, var2.y, var2.z);
      Frog.EVENT_BUS.post(moveevent);
      if (moveevent.isCancelled()) {
         var3.cancel();
      } else if (moveevent.c7jxAG) {
         var3.cancel();
         super.move(var1, new Vec3d(moveevent.DyfdmL4(), moveevent.cry2dN3u(), moveevent.D0383()));
         Frog.EVENT_BUS.post(PlayerMoveEvent.INSTANCE);
      }
   }

   @Inject(method = "move", at = @At("TAIL"))
   public void onMoveReturnHook(MovementType var1, Vec3d var2, CallbackInfo var3) {
      Frog.EVENT_BUS.post(PlayerMoveEvent.INSTANCE);
   }

   @Shadow
   public abstract float getPitch(float var1);

   @Shadow
   public abstract float getYaw(float var1);

   @Inject(method = "tick", at = @At("HEAD"))
   private void tickHead(CallbackInfo var1) {
      try {
         Frog.EVENT_BUS.post(PlayerTickEvent.method1386(ClientEvent.Stage.Pre));
      } catch (Exception exception) {
         exception.printStackTrace();
         if (ClientSettingModule.INSTANCE.debugException.getValue()) {
            CommandManager.method1538("§4An error has occurred (ClientPlayerEntity.tick() [HEAD]) Message: [" + exception.getMessage() + "]");
         }
      }
   }

   @Inject(method = "tick", at = @At("RETURN"))
   private void tickReturn(CallbackInfo var1) {
      try {
         Frog.EVENT_BUS.post(PlayerTickEvent.method1386(ClientEvent.Stage.Post));
      } catch (Exception exception) {
         exception.printStackTrace();
         if (ClientSettingModule.INSTANCE.debugException.getValue()) {
            CommandManager.method1538("§4An error has occurred (ClientPlayerEntity.tick() [RETURN]) Message: [" + exception.getMessage() + "]");
         }
      }
   }

   @Inject(method = "sendMovementPackets", at = @At("HEAD"))
   private void onSendMovementPacketsHead(CallbackInfo var1) {
      this.rotation();

      if (RotationManager.field_7yi98G) {
         ((IClientPlayerEntity)this).setTicksSinceLastPositionPacketSent(50);
         ((IClientPlayerEntity)this).setLastYaw(999.0F);
         RotationManager.field_7yi98G = false;
      } else {
         if (AntiCheatModule.INSTANCE.fullPackets.getValue()) {
            double d0 = this.getX() - this.lastX;
            double d1 = this.getY() - this.lastBaseY;
            double d2 = this.getZ() - this.lastZ;
            double d3 = this.getYaw() - this.lastYaw;
            double d4 = this.getPitch() - this.lastPitch;
            boolean flag = d3 != 0.0 || d4 != 0.0;
            if (AntiCheatModule.INSTANCE.alwaysSend.getValue()
               || !(MathHelper.squaredMagnitude(d0, d1, d2) > MathHelper.square(2.0E-4)) && this.ticksSinceLastPositionPacketSent >= 19
               || flag) {
               ((IClientPlayerEntity)this).setTicksSinceLastPositionPacketSent(50);
               ((IClientPlayerEntity)this).setLastYaw(999.0F);
            }
         }
      }
   }

   @Inject(
      method = "tick",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/network/ClientPlayNetworkHandler;sendPacket(Lnet/minecraft/network/packet/Packet;)V",
         ordinal = 0
      )
   )
   private void onTickHasVehicleBeforeSendPackets(CallbackInfo var1) {
      this.rotation();
   }

   @Unique
   private void rotation() {
      this.rotation = true;
      this.preYaw = this.getYaw();
      this.prePitch = this.getPitch();
      RotationEvent rotationevent = RotationEvent.method397(this.getYaw(), this.getPitch());
      Frog.EVENT_BUS.post(rotationevent);
      Frog.ROTATION.field_81uc = rotationevent.wiNR();
      Frog.ROTATION.NpZV2 = rotationevent.method6();
      this.setYaw(rotationevent.wiNR());
      this.setPitch(rotationevent.method6());
   }

   @Inject(method = "sendMovementPackets", at = @At("TAIL"))
   private void onSendMovementPacketsTail(CallbackInfo var1) {
      if (this.rotation) {
         this.setYaw(this.preYaw);
         this.setPitch(this.prePitch);
         this.rotation = false;
      }
   }

   @Inject(
      method = "tick",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/network/ClientPlayNetworkHandler;sendPacket(Lnet/minecraft/network/packet/Packet;)V",
         ordinal = 1,
         shift = Shift.AFTER
      )
   )
   private void onTickHasVehicleAfterSendPackets(CallbackInfo var1) {
      if (this.rotation) {
         this.setYaw(this.preYaw);
         this.setPitch(this.prePitch);
         this.rotation = false;
      }
   }

   @Inject(method = "tickMovement", at = @At("HEAD"))
   private void tickMovement(CallbackInfo var1) {
      Frog.EVENT_BUS.post(MovementTickEvent.INSTANCE);
   }
}
