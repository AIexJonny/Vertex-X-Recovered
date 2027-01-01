package dev.asahikawa.asm.mixins;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.module.AspectRatioModule;
import dev.asahikawa.recovered.module.ChamsModule;
import dev.asahikawa.recovered.module.FovModule;
import dev.asahikawa.recovered.module.FreecamModule;
import dev.asahikawa.recovered.module.HighLightModule;
import dev.asahikawa.recovered.module.InteractTweaksModule;
import dev.asahikawa.recovered.module.MotionBlurModule;
import dev.asahikawa.recovered.module.NoRenderModule;
import dev.asahikawa.recovered.module.ViewModelModule;
import dev.asahikawa.recovered.module.ZoomModule;
import dev.asahikawa.recovered.other.Type031;
import dev.asahikawa.recovered.other.Type084;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public class MixinGameRenderer {
   @Shadow
   @Final
   MinecraftClient client;
   @Shadow
   private float fovMultiplier;
   @Shadow
   private float lastFovMultiplier;
   @Shadow
   private boolean renderingPanorama;
   @Shadow
   private float zoom;
   @Shadow
   private float zoomX;
   @Shadow
   private float zoomY;
   @Shadow
   private float viewDistance;
   @Unique
   private Entity cameraEntity;
   @Unique
   private float originalYaw;
   @Unique
   private float originalPitch;

   @Shadow
   private static HitResult ensureTargetInRange(HitResult var0, Vec3d var1, double var2) {
      Vec3d vec3d = var0.getPos();
      if (!vec3d.isInRange(var1, var2)) {
         Vec3d vec3d1 = var0.getPos();
         Direction direction = Direction.getFacing(vec3d1.x - var1.x, vec3d1.y - var1.y, vec3d1.z - var1.z);
         return BlockHitResult.createMissed(vec3d1, direction, BlockPos.ofFloored(vec3d1));
      } else {
         return var0;
      }
   }

   @Inject(method = "showFloatingItem", at = @At("HEAD"), cancellable = true)
   private void onShowFloatingItem(ItemStack var1, CallbackInfo var2) {
      if (var1.getItem() == Items.TOTEM_OF_UNDYING && NoRenderModule.INSTANCE.isEnabled() && NoRenderModule.INSTANCE.totem.getValue()) {
         var2.cancel();
      }
   }

   @Redirect(method = "renderWorld", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/MathHelper;lerp(FFF)F"), require = 0)
   private float applyCameraTransformationsMathHelperLerpProxy(float var1, float var2, float var3) {
      return NoRenderModule.INSTANCE.isEnabled() && NoRenderModule.INSTANCE.nausea.getValue() ? 0.0F : MathHelper.lerp(var1, var2, var3);
   }

   @Inject(method = "tiltViewWhenHurt", at = @At("HEAD"), cancellable = true)
   private void tiltViewWhenHurtHook(MatrixStack var1, float var2, CallbackInfo var3) {
      if (NoRenderModule.INSTANCE.isEnabled() && NoRenderModule.INSTANCE.hurtCam.getValue()) {
         var3.cancel();
      }
   }

   @Inject(method = "shouldRenderBlockOutline", at = @At("HEAD"), cancellable = true)
   public void hookOutline(CallbackInfoReturnable<Boolean> var1) {
      if (HighLightModule.INSTANCE.isEnabled()) {
         var1.setReturnValue(false);
      }
   }

   @Inject(at = @At(value = "FIELD", target = "Lnet/minecraft/client/render/GameRenderer;renderHand:Z", opcode = 180, ordinal = 0), method = "renderWorld")
   void render3dHook(RenderTickCounter var1, CallbackInfo var2) {
      if (!ClientModule.isClientUnavailable()) {
         Camera camera = MinecraftClient.getInstance().gameRenderer.getCamera();
         MatrixStack matrixstack = new MatrixStack();
         matrixstack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(camera.getPitch()));
         matrixstack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(camera.getYaw() + 180.0F));
         Type031.field_6Zc3OK3.set(RenderSystem.getProjectionMatrix());
         Type031.DL33GB2.set(RenderSystem.getModelViewMatrix());
         Type031.L6MsMlRU.set(matrixstack.peek().getPositionMatrix());
         Frog.FPS.method72();
         Frog.MODULE.render3D(matrixstack);
      }
   }

   @Inject(at = @At("TAIL"), method = "renderWorld")
   void render3dTail(RenderTickCounter var1, CallbackInfo var2) {
      if (Frog.SHADER != null) {
         Frog.SHADER.method1069();
      }

      if (ChamsModule.INSTANCE.isEnabled() && ChamsModule.INSTANCE.hand.g55D5fC) {
         RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   @Inject(method = "getFov(Lnet/minecraft/client/render/Camera;FZ)D", at = @At("HEAD"), cancellable = true)
   public void getFov(Camera var1, float var2, boolean var3, CallbackInfoReturnable<Double> var4) {
      if (!this.renderingPanorama && (FovModule.INSTANCE.isEnabled() || ZoomModule.mbG8)) {
         double d0 = 70.0;
         if (var3) {
            if (FovModule.INSTANCE.isEnabled()) {
               double d1 = FovModule.INSTANCE.fov.getValue();
               if (ZoomModule.mbG8) {
                  var4.setReturnValue(Math.min(Math.max(d1 - ZoomModule.INSTANCE.field_36Nb, 1.0), 177.0));
               } else {
                  var4.setReturnValue(d1);
               }

               return;
            }

            d0 = ((Integer)this.client.options.getFov().getValue()).intValue();
            d0 *= MathHelper.lerp(var2, this.lastFovMultiplier, this.fovMultiplier);
            if (ZoomModule.mbG8) {
               d0 = Math.min(Math.max(d0 - ZoomModule.INSTANCE.field_36Nb, 1.0), 177.0);
            }
         } else if (FovModule.INSTANCE.isEnabled()) {
            var4.setReturnValue(FovModule.INSTANCE.itemFov.getValue());
            return;
         }

         if (var1.getFocusedEntity() instanceof LivingEntity && ((LivingEntity)var1.getFocusedEntity()).isDead()) {
            float f = Math.min(((LivingEntity)var1.getFocusedEntity()).deathTime + var2, 20.0F);
            d0 /= (1.0F - 500.0F / (f + 500.0F)) * 2.0F + 1.0F;
         }

         CameraSubmersionType camerasubmersiontype;
         if ((camerasubmersiontype = var1.getSubmersionType()) == CameraSubmersionType.LAVA || camerasubmersiontype == CameraSubmersionType.WATER) {
            d0 *= MathHelper.lerp((Double)this.client.options.getFovEffectScale().getValue(), 1.0, 0.85714287F);
         }

         var4.setReturnValue(d0);
      }
   }

   @Inject(method = "getNightVisionStrength", at = @At("HEAD"), cancellable = true)
   private static void getNightVisionStrengthHook(LivingEntity var0, float var1, CallbackInfoReturnable<Float> var2) {
      StatusEffectInstance statuseffectinstance = var0.getStatusEffect(StatusEffects.NIGHT_VISION);
      if (statuseffectinstance == null) {
         var2.setReturnValue(1.0F);
      }
   }

   @Inject(
      method = "renderWorld",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/GameRenderer;renderHand(Lnet/minecraft/client/render/Camera;FLorg/joml/Matrix4f;)V")
   )
   private void beforeHands(RenderTickCounter var1, CallbackInfo var2) {
      if (MotionBlurModule.INSTANCE != null) {
         MotionBlurModule.INSTANCE.method1467();
      }
   }

   @Inject(
      method = "renderWorld",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/GameRenderer;renderHand(Lnet/minecraft/client/render/Camera;FLorg/joml/Matrix4f;)V",
         shift = Shift.AFTER
      )
   )
   public void postRender3dHook(RenderTickCounter var1, CallbackInfo var2) {
      Frog.SHADER.method1068();
      if (MotionBlurModule.INSTANCE != null) {
         MotionBlurModule.INSTANCE.method1469();
      }
   }

   @Inject(method = "getBasicProjectionMatrix", at = @At("TAIL"), cancellable = true)
   public void getBasicProjectionMatrixHook(double var1, CallbackInfoReturnable<Matrix4f> var3) {
      if (AspectRatioModule.INSTANCE.isEnabled()) {
         MatrixStack matrixstack = new MatrixStack();
         matrixstack.peek().getPositionMatrix().identity();
         if (this.zoom != 1.0F) {
            matrixstack.translate(this.zoomX, -this.zoomY, 0.0F);
            matrixstack.scale(this.zoom, this.zoom, 1.0F);
         }

         matrixstack.peek()
            .getPositionMatrix()
            .mul(
               new Matrix4f()
                  .setPerspective((float)(var1 * (float) (Math.PI / 180.0)), AspectRatioModule.INSTANCE.ratio.getFloat(), 0.05F, this.viewDistance * 4.0F)
            );
         var3.setReturnValue(matrixstack.peek().getPositionMatrix());
      }
   }

   @Inject(method = "loadProjectionMatrix", at = @At("HEAD"))
   private void onLoadProjectionMatrix(Matrix4f var1, CallbackInfo var2) {
      ViewModelModule viewmodelmodule = ViewModelModule.INSTANCE;
      if (viewmodelmodule != null && viewmodelmodule.isEnabled()) {
         if (var1.m33() == 0.0F
            && var1.m23() != 0.0F
            && var1.m02() == 0.0F
            && var1.m12() == 0.0F
            && var1.m03() == 0.0F
            && var1.m13() == 0.0F
            && !(Math.abs(var1.m22()) >= 0.5F)) {
            float f = 0.036F;
            float f1 = -0.9945F;
            float f2 = var1.m22();
            float f3 = var1.m32();
            float f4 = var1.m23();
            var1.m22(f * f2 + f1 * f4);
            var1.m32(f * f3);
         }
      }
   }

   @Inject(method = "findCrosshairTarget", at = @At("HEAD"), cancellable = true)
   private void findCrosshairTarget(Entity var1, double var2, double var4, float var6, CallbackInfoReturnable<HitResult> var7) {
      if (FreecamModule.INSTANCE.isEnabled()) {
         var7.setReturnValue(
            Type084.method1792(
               FreecamModule.INSTANCE.ZeiID(),
               FreecamModule.INSTANCE.LAxlce6(),
               FreecamModule.INSTANCE.method312(),
               FreecamModule.INSTANCE.cameraY(),
               FreecamModule.INSTANCE.cameraZ()
            )
         );
      } else {
         double d0 = Math.max(var2, var4);
         double d1 = MathHelper.square(d0);
         Vec3d vec3d = var1.getCameraPosVec(var6);
         InteractTweaksModule.INSTANCE.L1QX1AZ = InteractTweaksModule.INSTANCE.method350();
         HitResult hitresult = var1.raycast(d0, var6, false);
         InteractTweaksModule.INSTANCE.L1QX1AZ = false;
         double d2 = hitresult.getPos().squaredDistanceTo(vec3d);
         if (hitresult.getType() != Type.MISS) {
            d1 = d2;
            d0 = Math.sqrt(d2);
         }

         Vec3d vec3d1 = var1.getRotationVec(var6);
         Vec3d vec3d2 = vec3d.add(vec3d1.x * d0, vec3d1.y * d0, vec3d1.z * d0);
         Box box = var1.getBoundingBox().stretch(vec3d1.multiply(d0)).expand(1.0, 1.0, 1.0);
         if (!InteractTweaksModule.INSTANCE.method349()) {
            EntityHitResult entityhitresult = ProjectileUtil.raycast(var1, vec3d, vec3d2, box, var0 -> !var0.isSpectator() && var0.canHit(), d1);
            var7.setReturnValue(
               entityhitresult != null && entityhitresult.getPos().squaredDistanceTo(vec3d) < d2
                  ? ensureTargetInRange(entityhitresult, vec3d, var4)
                  : ensureTargetInRange(hitresult, vec3d, var2)
            );
         } else {
            var7.setReturnValue(ensureTargetInRange(hitresult, vec3d, var2));
         }
      }
   }
}
