package dev.asahikawa.asm.mixins;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.module.ChamsModule;
import dev.asahikawa.recovered.module.FreecamModule;
import dev.asahikawa.recovered.module.MotionBlurModule;
import dev.asahikawa.recovered.module.ShaderModule;
import dev.asahikawa.recovered.module.SkyboxModule;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public abstract class MixinWorldRenderer {
   @Unique
   boolean renderingChams = false;
   @Unique
   boolean renderingEntity = false;

   @Inject(method = "render", at = @At("TAIL"))
   private void frogClient$blurWorld(
      RenderTickCounter var1, boolean var2, Camera var3, GameRenderer var4, LightmapTextureManager var5, Matrix4f var6, Matrix4f var7, CallbackInfo var8
   ) {
      MotionBlurModule motionblurmodule = MotionBlurModule.INSTANCE;
      if (motionblurmodule != null && motionblurmodule.isEnabled()) {
         motionblurmodule.method1466(var3, var6, var7);
      }
   }

   @Inject(method = "renderEntity", at = @At("HEAD"))
   private void injectChamsForEntity(
      Entity var1, double var2, double var4, double var6, float var8, MatrixStack var9, VertexConsumerProvider var10, CallbackInfo var11
   ) {
      if (ChamsModule.INSTANCE.isEnabled() && ChamsModule.INSTANCE.throughWall.getValue()) {
         if (ChamsModule.INSTANCE.method949(var1)) {
            if (this.renderingEntity) {
               ClientAccess.mc.getBufferBuilders().getEntityVertexConsumers().draw();
               this.renderingEntity = false;
            }

            GL11.glEnable(32823);
            GL11.glPolygonOffset(1.0F, -1000000.0F);
            this.renderingChams = true;
         } else {
            this.renderingEntity = true;
         }
      }
   }

   @Inject(method = "renderEntity", at = @At("RETURN"))
   private void injectChamsForEntityPost(
      Entity var1, double var2, double var4, double var6, float var8, MatrixStack var9, VertexConsumerProvider var10, CallbackInfo var11
   ) {
      if (ChamsModule.INSTANCE.isEnabled() && ChamsModule.INSTANCE.throughWall.getValue() && this.renderingChams) {
         ClientAccess.mc.getBufferBuilders().getEntityVertexConsumers().draw();
         GL11.glPolygonOffset(1.0F, 1000000.0F);
         GL11.glDisable(32823);
         this.renderingChams = false;
      }
   }

   @Redirect(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gl/PostEffectProcessor;render(F)V", ordinal = 0), require = 0)
   void replaceShaderHook(PostEffectProcessor var1, float var2) {
      ShaderModule shadermodule = ShaderModule.INSTANCE;
      if (shadermodule == null
         || !shadermodule.isEnabled()
         || ClientAccess.mc.world == null
         || Frog.SHADER == null
         || !Frog.SHADER.method1072(shadermodule.method1389())) {
         var1.render(var2);
      }
   }

   @ModifyArg(
      method = "render",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/WorldRenderer;setupTerrain(Lnet/minecraft/client/render/Camera;Lnet/minecraft/client/render/Frustum;ZZ)V"
      ),
      index = 3
   )
   private boolean renderSetupTerrainModifyArg(boolean var1) {
      return FreecamModule.INSTANCE.isEnabled() || var1;
   }

   @Inject(method = "renderSky", at = @At("HEAD"), cancellable = true)
   private void onRenderSky(Matrix4f var1, Matrix4f var2, float var3, Camera var4, boolean var5, Runnable var6, CallbackInfo var7) {
      SkyboxModule skyboxmodule = SkyboxModule.INSTANCE;
      if (skyboxmodule != null && skyboxmodule.isEnabled()) {
         Vec3d vec3d = Vec3d.fromPolar(var4.getPitch(), var4.getYaw());
         double d0 = Math.toRadians(var4.getYaw());
         Vec3d vec3d1 = new Vec3d(-Math.cos(d0), 0.0, -Math.sin(d0));
         Vec3d vec3d2 = vec3d1.crossProduct(vec3d).normalize();
         Matrix4f matrix4f = RenderSystem.getProjectionMatrix();
         float f = matrix4f.m11() == 0.0F ? 1.0F : 1.0F / matrix4f.m11();
         float f1 = matrix4f.m00() == 0.0F ? 1.0F : 1.0F / matrix4f.m00();
         skyboxmodule.method201(vec3d, vec3d1, vec3d2, f1, f);
         var7.cancel();
      }
   }
}
