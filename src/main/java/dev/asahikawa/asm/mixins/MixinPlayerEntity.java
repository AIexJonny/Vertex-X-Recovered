package dev.asahikawa.asm.mixins;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.ClientEvent;
import dev.asahikawa.recovered.module.ClientSettingModule;
import dev.asahikawa.recovered.module.InteractTweaksModule;
import dev.asahikawa.recovered.other.JumpEvent;
import dev.asahikawa.recovered.other.TravelEvent;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public class MixinPlayerEntity implements ClientAccess {
   @Inject(method = "canChangeIntoPose", at = @At("RETURN"), cancellable = true)
   private void poseNotCollide(EntityPose var1, CallbackInfoReturnable<Boolean> var2) {
      if (PlayerEntity.class.cast(this) == mc.player && !ClientSettingModule.INSTANCE.crawl.getValue() && var1 == EntityPose.SWIMMING) {
         var2.setReturnValue(false);
      }
   }

   @Inject(method = "getBlockInteractionRange", at = @At("HEAD"), cancellable = true)
   public void getBlockInteractionRangeHook(CallbackInfoReturnable<Double> var1) {
      if (InteractTweaksModule.INSTANCE.method345()) {
         var1.setReturnValue(InteractTweaksModule.INSTANCE.blockRange.getValue());
      }
   }

   @Inject(method = "getEntityInteractionRange", at = @At("HEAD"), cancellable = true)
   public void getEntityInteractionRangeHook(CallbackInfoReturnable<Double> var1) {
      if (InteractTweaksModule.INSTANCE.method345()) {
         var1.setReturnValue(InteractTweaksModule.INSTANCE.entityRange.getValue());
      }
   }

   @Inject(method = "jump", at = @At("HEAD"))
   private void onJumpPre(CallbackInfo var1) {
      Frog.EVENT_BUS.post(JumpEvent.method1481(ClientEvent.Stage.Pre));
   }

   @Inject(method = "jump", at = @At("RETURN"))
   private void onJumpPost(CallbackInfo var1) {
      Frog.EVENT_BUS.post(JumpEvent.method1481(ClientEvent.Stage.Post));
   }

   @Inject(method = "travel", at = @At("HEAD"), cancellable = true)
   private void onTravelPre(Vec3d var1, CallbackInfo var2) {
      PlayerEntity playerentity = PlayerEntity.class.cast(this);
      if (playerentity == mc.player) {
         TravelEvent travelevent = TravelEvent.method590(ClientEvent.Stage.Pre, playerentity);
         Frog.EVENT_BUS.post(travelevent);
         if (travelevent.isCancelled()) {
            var2.cancel();
            travelevent = TravelEvent.method590(ClientEvent.Stage.Post, playerentity);
            Frog.EVENT_BUS.post(travelevent);
         }
      }
   }

   @Inject(method = "travel", at = @At("RETURN"))
   private void onTravelPost(Vec3d var1, CallbackInfo var2) {
      PlayerEntity playerentity = PlayerEntity.class.cast(this);
      if (playerentity == mc.player) {
         TravelEvent travelevent = TravelEvent.method590(ClientEvent.Stage.Post, playerentity);
         Frog.EVENT_BUS.post(travelevent);
      }
   }
}
