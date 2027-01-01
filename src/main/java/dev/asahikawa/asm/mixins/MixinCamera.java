package dev.asahikawa.asm.mixins;

import dev.asahikawa.recovered.module.CameraClipModule;
import dev.asahikawa.recovered.module.FreeLookModule;
import dev.asahikawa.recovered.module.FreecamModule;
import dev.asahikawa.recovered.module.MotionCameraModule;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(Camera.class)
public abstract class MixinCamera {
   @Shadow
   private boolean thirdPerson;

   @Shadow
   protected abstract float clipToSpace(float var1);

   @ModifyArgs(method = "update", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;moveBy(FFF)V", ordinal = 0))
   private void modifyCameraDistance(Args var1) {
      if (CameraClipModule.INSTANCE.isEnabled()) {
         var1.set(0, -this.clipToSpace((float)CameraClipModule.INSTANCE.A3b5mhqG()));
      }
   }

   @Inject(method = "clipToSpace", at = @At("HEAD"), cancellable = true)
   private void onClipToSpace(float var1, CallbackInfoReturnable<Float> var2) {
      if (CameraClipModule.INSTANCE.isEnabled()) {
         var2.setReturnValue((float)CameraClipModule.INSTANCE.A3b5mhqG());
      }
   }

   @Inject(method = "update", at = @At("TAIL"))
   private void updateHook(BlockView var1, Entity var2, boolean var3, boolean var4, float var5, CallbackInfo var6) {
      if (FreecamModule.INSTANCE.isEnabled()) {
         this.thirdPerson = true;
      }
   }

   @ModifyArgs(method = "update", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;setRotation(FF)V"))
   private void setRotationHook(Args var1) {
      if (FreecamModule.INSTANCE.isEnabled()) {
         var1.setAll(new Object[]{FreecamModule.INSTANCE.ZeiID(), FreecamModule.INSTANCE.LAxlce6()});
      } else if (FreeLookModule.INSTANCE.isEnabled()) {
         var1.setAll(new Object[]{FreeLookModule.INSTANCE.ZeiID(), FreeLookModule.INSTANCE.LAxlce6()});
      }
   }

   @ModifyArgs(method = "update", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;setPos(DDD)V"))
   private void setPosHook(Args var1) {
      if (FreecamModule.INSTANCE.isEnabled()) {
         var1.setAll(new Object[]{FreecamModule.INSTANCE.method312(), FreecamModule.INSTANCE.cameraY(), FreecamModule.INSTANCE.cameraZ()});
      } else if (MotionCameraModule.INSTANCE.method311()) {
         var1.setAll(new Object[]{MotionCameraModule.INSTANCE.method312(), MotionCameraModule.INSTANCE.LAxlce6(), MotionCameraModule.INSTANCE.ZeiID()});
      }
   }
}
