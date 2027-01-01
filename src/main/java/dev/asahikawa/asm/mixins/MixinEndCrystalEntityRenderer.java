package dev.asahikawa.asm.mixins;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.recovered.module.ChamsModule;
import dev.asahikawa.recovered.other.Type051;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EndCrystalEntityRenderer;
import net.minecraft.client.render.entity.EnderDragonEntityRenderer;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory.Context;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EndCrystalEntityRenderer.class)
public abstract class MixinEndCrystalEntityRenderer extends EntityRenderer<EndCrystalEntity> {
   @Mutable
   @Final
   @Shadow
   private static RenderLayer END_CRYSTAL;
   @Shadow
   @Final
   private static Identifier TEXTURE;
   @Unique
   private static final Identifier BLANK = Identifier.of("textures/blank.png");
   @Unique
   private static final RenderLayer END_CRYSTAL_BLANK = RenderLayer.getEntityTranslucent(BLANK);
   @Unique
   private static final RenderLayer END_CRYSTAL_CUSTOM = RenderLayer.getEntityTranslucent(TEXTURE);
   @Final
   @Shadow
   private static float SINE_45_DEGREES;
   @Final
   @Shadow
   private ModelPart core;
   @Final
   @Shadow
   private ModelPart frame;
   @Final
   @Shadow
   private ModelPart bottom;

   protected MixinEndCrystalEntityRenderer(Context var1) {
      super(var1);
   }

   @Unique
   private float yOffset(int var1, float var2, ChamsModule var3) {
      float f = (var1 + var2) * var3.bounceSpeed.getFloat();
      float f1 = MathHelper.sin(f * 0.2F) / 2.0F + 0.5F;
      f1 = (f1 * f1 + f1) * 0.4F * var3.bounceHeight.getFloat();
      return f1 - 1.4F + var3.yOffset.getFloat();
   }

   @Inject(
      method = "render(Lnet/minecraft/entity/decoration/EndCrystalEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
      at = @At("HEAD"),
      cancellable = true
   )
   public void render(EndCrystalEntity var1, float var2, float var3, MatrixStack var4, VertexConsumerProvider var5, int var6, CallbackInfo var7) {
      ChamsModule chamsmodule = ChamsModule.INSTANCE;
      if (chamsmodule.method948()) {
         var7.cancel();
         int i = chamsmodule.spinSync.getValue() ? chamsmodule.IXHTl2yW : var1.endCrystalAge;
         float f = this.yOffset(i, var3, chamsmodule);
         float f1 = (i + var3) * 3.0F * chamsmodule.spinSpeed.getFloat();
         var4.push();
         if (chamsmodule.custom.getValue()) {
            ShaderProgram shaderprogram = RenderSystem.getShader();
            if (chamsmodule.depth.getValue()) {
               RenderSystem.enableDepthTest();
            }

            RenderSystem.enableBlend();
            if (chamsmodule.chamsTexture.getValue()) {
               RenderSystem.setShaderTexture(0, TEXTURE);
               RenderSystem.setShader(GameRenderer::getPositionTexColorProgram);
            } else {
               RenderSystem.setShader(GameRenderer::getPositionColorProgram);
            }

            var4.push();
            var4.scale(2.0F * chamsmodule.scale.getFloat(), 2.0F * chamsmodule.scale.getFloat(), 2.0F * chamsmodule.scale.getFloat());
            var4.translate(0.0F, -0.5F, 0.0F);
            var4.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(f1));
            var4.translate(0.0F, 1.5F + f / 2.0F, 0.0F);
            var4.multiply(new Quaternionf().setAngleAxis((float) (Math.PI / 3), SINE_45_DEGREES, 0.0F, SINE_45_DEGREES));
            if (chamsmodule.outerFrame.g55D5fC) {
               Type051.method1246(var4, this.frame, chamsmodule.fill, chamsmodule.line, 1.0, chamsmodule.chamsTexture.getValue());
            }

            var4.scale(0.875F, 0.875F, 0.875F);
            var4.multiply(new Quaternionf().setAngleAxis((float) (Math.PI / 3), SINE_45_DEGREES, 0.0F, SINE_45_DEGREES));
            var4.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(f1));
            if (chamsmodule.innerFrame.g55D5fC) {
               Type051.method1246(var4, this.frame, chamsmodule.fill, chamsmodule.line, 1.0, chamsmodule.chamsTexture.getValue());
            }

            var4.scale(0.875F, 0.875F, 0.875F);
            var4.multiply(new Quaternionf().setAngleAxis((float) (Math.PI / 3), SINE_45_DEGREES, 0.0F, SINE_45_DEGREES));
            var4.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(f1));
            if (chamsmodule.core.g55D5fC) {
               Type051.method1246(var4, this.core, chamsmodule.fill, chamsmodule.line, 1.0, chamsmodule.chamsTexture.getValue());
            }

            var4.pop();
            RenderSystem.setShader(() -> shaderprogram);
            RenderSystem.disableBlend();
            RenderSystem.disableDepthTest();
         }

         VertexConsumer vertexconsumer = ItemRenderer.getItemGlintConsumer(
            var5, chamsmodule.texture.getValue() ? END_CRYSTAL_CUSTOM : END_CRYSTAL_BLANK, false, chamsmodule.glint.getValue()
         );
         var4.push();
         var4.scale(2.0F * chamsmodule.scale.getFloat(), 2.0F * chamsmodule.scale.getFloat(), 2.0F * chamsmodule.scale.getFloat());
         var4.translate(0.0F, -0.5F, 0.0F);
         int j = OverlayTexture.DEFAULT_UV;
         if (var1.shouldShowBottom()) {
            this.bottom.render(var4, vertexconsumer, var6, j);
         }

         var4.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(f1));
         var4.translate(0.0F, 1.5F + f / 2.0F, 0.0F);
         var4.multiply(new Quaternionf().setAngleAxis((float) (Math.PI / 3), SINE_45_DEGREES, 0.0F, SINE_45_DEGREES));
         if (chamsmodule.outerFrame.g55D5fC) {
            this.frame.render(var4, vertexconsumer, var6, j, chamsmodule.outerFrame.getValue().getRGB());
         }

         var4.scale(0.875F, 0.875F, 0.875F);
         var4.multiply(new Quaternionf().setAngleAxis((float) (Math.PI / 3), SINE_45_DEGREES, 0.0F, SINE_45_DEGREES));
         var4.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(f1));
         if (chamsmodule.innerFrame.g55D5fC) {
            this.frame.render(var4, vertexconsumer, var6, j, chamsmodule.innerFrame.getValue().getRGB());
         }

         var4.scale(0.875F, 0.875F, 0.875F);
         var4.multiply(new Quaternionf().setAngleAxis((float) (Math.PI / 3), SINE_45_DEGREES, 0.0F, SINE_45_DEGREES));
         var4.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(f1));
         if (chamsmodule.core.g55D5fC) {
            this.core.render(var4, vertexconsumer, var6, j, chamsmodule.core.getValue().getRGB());
         }

         var4.pop();
         var4.pop();
         BlockPos blockpos = var1.getBeamTarget();
         if (blockpos != null) {
            float f2 = blockpos.getX() + 0.5F;
            float f3 = blockpos.getY() + 0.5F;
            float f4 = blockpos.getZ() + 0.5F;
            float f5 = (float)(f2 - var1.getX());
            float f6 = (float)(f3 - var1.getY());
            float f7 = (float)(f4 - var1.getZ());
            var4.translate(f5, f6, f7);
            EnderDragonEntityRenderer.renderCrystalBeam(-f5, -f6 + f, -f7, var3, var1.endCrystalAge, var4, var5, var6);
         }

         super.render(var1, var2, var3, var4, var5, var6);
      }
   }
}
