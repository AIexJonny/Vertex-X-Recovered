package dev.asahikawa.recovered.other;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.asm.accessors.ILivingEntity;
import dev.asahikawa.asm.accessors.IModelPart;
import dev.asahikawa.asm.accessors.IModelPartCuboid;
import dev.asahikawa.asm.accessors.IPlayerEntityModel;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.ColorSetting;
import java.awt.Color;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPart.Cuboid;
import net.minecraft.client.model.ModelPart.Quad;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.render.entity.EntityRendererFactory.Context;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class Type051 extends PlayerEntityModel<PlayerEntity> {
   public final PlayerEntity field_642g;
   private static final Vector4f e800Ek = new Vector4f();
   private static final Vector4f C27Ig = new Vector4f();
   private static final Vector4f PnM9F = new Vector4f();
   private static final Vector4f field_572W4Fi = new Vector4f();

   public Type051(PlayerEntity var1) {
      super(
         new Context(
               ClientAccess.mc.getEntityRenderDispatcher(),
               ClientAccess.mc.getItemRenderer(),
               ClientAccess.mc.getBlockRenderManager(),
               ClientAccess.mc.getEntityRenderDispatcher().getHeldItemRenderer(),
               ClientAccess.mc.getResourceManager(),
               ClientAccess.mc.getEntityModelLoader(),
               ClientAccess.mc.textRenderer
            )
            .getPart(EntityModelLayers.PLAYER),
         false
      );
      this.field_642g = var1;
      ((IPlayerEntityModel)this).getLeftPants().visible = false;
      ((IPlayerEntityModel)this).getRightPants().visible = false;
      ((IPlayerEntityModel)this).getLeftSleeve().visible = false;
      ((IPlayerEntityModel)this).getRightSleeve().visible = false;
      ((IPlayerEntityModel)this).getJacket().visible = false;
      this.hat.visible = false;
      this.getHead().scale(new Vector3f(-0.05F, -0.05F, -0.05F));
      this.sneaking = var1.isInSneakingPose();
   }

   public void method1240(MatrixStack var1, ColorSetting var2, ColorSetting var3) {
      this.method1243(var1, var2, var3, 1.0, 0.0, 1.0, 0.0, false, false, 1.0);
   }

   public void method1241(
      MatrixStack var1, ColorSetting var2, ColorSetting var3, double var4, double var6, double var8, double var10, boolean var12, boolean var13
   ) {
      this.method1243(var1, var2, var3, var4, var6, var8, var10, var12, var13, 1.0);
   }

   public void method1242(MatrixStack var1, ColorSetting var2, double var3, double var5, double var7, double var9, boolean var11, boolean var12, double var13) {
      this.method1243(var1, var2, null, var3, var5, var7, var9, var11, var12, var13);
   }

   public void method1243(
      MatrixStack var1, ColorSetting var2, ColorSetting var3, double var4, double var6, double var8, double var10, boolean var12, boolean var13, double var14
   ) {
      if (var13) {
         this.sneaking = true;
      }

      double d0 = this.field_642g.getX() - ClientAccess.mc.getEntityRenderDispatcher().camera.getPos().getX();
      double d1 = this.field_642g.getY() - ClientAccess.mc.getEntityRenderDispatcher().camera.getPos().getY() + var6;
      double d2 = this.field_642g.getZ() - ClientAccess.mc.getEntityRenderDispatcher().camera.getPos().getZ();
      var1.push();
      var1.translate((float)d0, (float)d1, (float)d2);
      var1.multiply(RotationAxis.POSITIVE_Y.rotation(Type020.method481(180.0F - this.field_642g.bodyYaw + (float)var10)));
      this.handSwingProgress = this.field_642g.getHandSwingProgress(1.0F);
      float f = ((ILivingEntity)this.field_642g).getLeaningPitch();
      if (this.field_642g.isFallFlying()) {
         float f1 = this.field_642g.getPitch();
         float f2 = this.field_642g.getFallFlyingTicks() + this.field_642g.bodyYaw + (float)var10;
         float f3 = MathHelper.clamp(f2 * f2 / 100.0F, 0.0F, 1.0F);
         if (!this.field_642g.isUsingRiptide()) {
            var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(f3 * (-90.0F - f1)));
         }

         Vec3d vec3d = this.field_642g.getRotationVec(1.0F);
         Vec3d vec3d1 = this.field_642g.getVelocity();
         double d3 = vec3d1.horizontalLengthSquared();
         double d4 = vec3d.horizontalLengthSquared();
         if (d3 > 0.0 && d4 > 0.0) {
            double d5 = (vec3d1.x * vec3d.x + vec3d1.z * vec3d.z) / Math.sqrt(d3 * d4);
            double d6 = vec3d1.x * vec3d.z - vec3d1.z * vec3d.x;
            var1.multiply(RotationAxis.POSITIVE_Y.rotation((float)(Math.signum(d6) * Math.acos(d5))));
         }
      } else if (f > 0.0F) {
         float f4 = this.field_642g.getPitch();
         float f6 = this.field_642g.isTouchingWater() ? -90.0F - f4 : -90.0F;
         float f7 = MathHelper.lerp(f, 0.0F, f6);
         var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(f7));
         if (this.field_642g.isInSwimmingPose()) {
            var1.translate(0.0F, -1.0F, 0.3F);
         }
      }

      var1.scale(-1.0F, -1.0F, 1.0F);
      var1.translate(0.0F, -1.401F, 0.0F);
      float f5 = (float)(var8 * var14) * 0.93F;
      var1.scale(f5, f5, f5);
      this.animateModel(
         this.field_642g,
         var12 ? 0.0F : this.field_642g.limbAnimator.getPos(),
         var12 ? 0.0F : this.field_642g.limbAnimator.getSpeed(),
         ClientAccess.mc.getRenderTickCounter().getTickDelta(true)
      );
      this.setAngles(
         this.field_642g,
         var12 ? 0.0F : this.field_642g.limbAnimator.getPos(),
         var12 ? 0.0F : this.field_642g.limbAnimator.getSpeed(),
         this.field_642g.age,
         this.field_642g.headYaw - this.field_642g.bodyYaw,
         this.field_642g.getPitch()
      );
      this.riding = this.field_642g.hasVehicle();
      RenderSystem.enableBlend();
      RenderSystem.disableDepthTest();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      if (var2.g55D5fC) {
         BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
         int i = 0;

         for (ModelPart modelpart : this.getHeadParts()) {
            i += method1244(var1, modelpart, var2, var4, bufferbuilder, false);
         }

         for (ModelPart modelpart1 : this.getBodyParts()) {
            i += method1244(var1, modelpart1, var2, var4, bufferbuilder, false);
         }

         if (i > 0) {
            Type059.method1423(bufferbuilder);
         }
      }

      if (var3 != null && var3.g55D5fC) {
         BufferBuilder bufferbuilder1 = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
         int j = 0;

         for (ModelPart modelpart2 : this.getHeadParts()) {
            j += method1244(var1, modelpart2, var3, var4, bufferbuilder1, true);
         }

         for (ModelPart modelpart3 : this.getBodyParts()) {
            j += method1244(var1, modelpart3, var3, var4, bufferbuilder1, true);
         }

         if (j > 0) {
            Type059.method1423(bufferbuilder1);
         }
      }

      var1.pop();
      RenderSystem.disableBlend();
      RenderSystem.enableDepthTest();
   }

   private static int method1244(MatrixStack var0, ModelPart var1, ColorSetting var2, double var3, BufferBuilder var5, boolean var6) {
      if (var1.visible && (!((IModelPart)(Object)var1).getCuboids().isEmpty() || !((IModelPart)(Object)var1).getChildren().isEmpty())) {
         int i = 0;
         var0.push();
         var1.rotate(var0);

         for (Cuboid cuboid : ((IModelPart)(Object)var1).getCuboids()) {
            i += method1245(var0, cuboid, var2, var3, var5, var6);
         }

         for (ModelPart modelpart : ((IModelPart)(Object)var1).getChildren().values()) {
            i += method1244(var0, modelpart, var2, var3, var5, var6);
         }

         var0.pop();
         return i;
      } else {
         return 0;
      }
   }

   private static int method1245(MatrixStack var0, Cuboid var1, ColorSetting var2, double var3, BufferBuilder var5, boolean var6) {
      Matrix4f matrix4f = var0.peek().getPositionMatrix();
      Color color = var2.getValue();
      float f = (float)(color.getAlpha() / 255.0F * var3);
      float f1 = color.getRed() / 255.0F;
      float f2 = color.getGreen() / 255.0F;
      float f3 = color.getBlue() / 255.0F;
      int i = 0;

      for (Quad quad : ((IModelPartCuboid)var1).getSides()) {
         e800Ek.set(quad.vertices[0].pos.x / 16.0F, quad.vertices[0].pos.y / 16.0F, quad.vertices[0].pos.z / 16.0F, 1.0F);
         e800Ek.mul(matrix4f);
         C27Ig.set(quad.vertices[1].pos.x / 16.0F, quad.vertices[1].pos.y / 16.0F, quad.vertices[1].pos.z / 16.0F, 1.0F);
         C27Ig.mul(matrix4f);
         PnM9F.set(quad.vertices[2].pos.x / 16.0F, quad.vertices[2].pos.y / 16.0F, quad.vertices[2].pos.z / 16.0F, 1.0F);
         PnM9F.mul(matrix4f);
         field_572W4Fi.set(quad.vertices[3].pos.x / 16.0F, quad.vertices[3].pos.y / 16.0F, quad.vertices[3].pos.z / 16.0F, 1.0F);
         field_572W4Fi.mul(matrix4f);
         if (var6) {
            var5.vertex(e800Ek.x, e800Ek.y, e800Ek.z).color(f1, f2, f3, f);
            var5.vertex(C27Ig.x, C27Ig.y, C27Ig.z).color(f1, f2, f3, f);
            var5.vertex(C27Ig.x, C27Ig.y, C27Ig.z).color(f1, f2, f3, f);
            var5.vertex(PnM9F.x, PnM9F.y, PnM9F.z).color(f1, f2, f3, f);
            var5.vertex(PnM9F.x, PnM9F.y, PnM9F.z).color(f1, f2, f3, f);
            var5.vertex(field_572W4Fi.x, field_572W4Fi.y, field_572W4Fi.z).color(f1, f2, f3, f);
            var5.vertex(field_572W4Fi.x, field_572W4Fi.y, field_572W4Fi.z).color(f1, f2, f3, f);
            var5.vertex(e800Ek.x, e800Ek.y, e800Ek.z).color(f1, f2, f3, f);
         } else {
            var5.vertex(e800Ek.x, e800Ek.y, e800Ek.z).color(f1, f2, f3, f);
            var5.vertex(C27Ig.x, C27Ig.y, C27Ig.z).color(f1, f2, f3, f);
            var5.vertex(C27Ig.x, C27Ig.y, C27Ig.z).color(f1, f2, f3, f);
            var5.vertex(PnM9F.x, PnM9F.y, PnM9F.z).color(f1, f2, f3, f);
            var5.vertex(PnM9F.x, PnM9F.y, PnM9F.z).color(f1, f2, f3, f);
            var5.vertex(field_572W4Fi.x, field_572W4Fi.y, field_572W4Fi.z).color(f1, f2, f3, f);
            var5.vertex(field_572W4Fi.x, field_572W4Fi.y, field_572W4Fi.z).color(f1, f2, f3, f);
            var5.vertex(e800Ek.x, e800Ek.y, e800Ek.z).color(f1, f2, f3, f);
         }

         i++;
      }

      return i;
   }

   public static void method1246(MatrixStack var0, ModelPart var1, ColorSetting var2, ColorSetting var3, double var4, boolean var6) {
      if (var1.visible && (!((IModelPart)(Object)var1).getCuboids().isEmpty() || !((IModelPart)(Object)var1).getChildren().isEmpty())) {
         var0.push();
         var1.rotate(var0);

         for (Cuboid cuboid : ((IModelPart)(Object)var1).getCuboids()) {
            method1247(var0, cuboid, var2, var3, var4, var6);
         }

         for (ModelPart modelpart : ((IModelPart)(Object)var1).getChildren().values()) {
            method1246(var0, modelpart, var2, var3, var4, var6);
         }

         var0.pop();
      }
   }

   public static void method1247(MatrixStack var0, Cuboid var1, ColorSetting var2, ColorSetting var3, double var4, boolean var6) {
      Matrix4f matrix4f = var0.peek().getPositionMatrix();

      for (Quad quad : ((IModelPartCuboid)var1).getSides()) {
         e800Ek.set(quad.vertices[0].pos.x / 16.0F, quad.vertices[0].pos.y / 16.0F, quad.vertices[0].pos.z / 16.0F, 1.0F);
         e800Ek.mul(matrix4f);
         C27Ig.set(quad.vertices[1].pos.x / 16.0F, quad.vertices[1].pos.y / 16.0F, quad.vertices[1].pos.z / 16.0F, 1.0F);
         C27Ig.mul(matrix4f);
         PnM9F.set(quad.vertices[2].pos.x / 16.0F, quad.vertices[2].pos.y / 16.0F, quad.vertices[2].pos.z / 16.0F, 1.0F);
         PnM9F.mul(matrix4f);
         field_572W4Fi.set(quad.vertices[3].pos.x / 16.0F, quad.vertices[3].pos.y / 16.0F, quad.vertices[3].pos.z / 16.0F, 1.0F);
         field_572W4Fi.mul(matrix4f);
         if (var2.g55D5fC) {
            Color color = var2.getValue();
            float f3 = (float)(color.getAlpha() / 255.0F * var4);
            float f2 = color.getRed() / 255.0F;
            float f1 = color.getGreen() / 255.0F;
            float f = color.getBlue() / 255.0F;
            BufferBuilder bufferbuilder = Tessellator.getInstance()
               .begin(DrawMode.QUADS, var6 ? VertexFormats.POSITION_TEXTURE_COLOR : VertexFormats.POSITION_COLOR);
            bufferbuilder.vertex(e800Ek.x, e800Ek.y, e800Ek.z).texture(quad.vertices[0].u, quad.vertices[0].v).color(f2, f1, f, f3);
            bufferbuilder.vertex(C27Ig.x, C27Ig.y, C27Ig.z).texture(quad.vertices[1].u, quad.vertices[1].v).color(f2, f1, f, f3);
            bufferbuilder.vertex(C27Ig.x, C27Ig.y, C27Ig.z).texture(quad.vertices[1].u, quad.vertices[1].v).color(f2, f1, f, f3);
            bufferbuilder.vertex(PnM9F.x, PnM9F.y, PnM9F.z).texture(quad.vertices[2].u, quad.vertices[2].v).color(f2, f1, f, f3);
            bufferbuilder.vertex(PnM9F.x, PnM9F.y, PnM9F.z).texture(quad.vertices[2].u, quad.vertices[2].v).color(f2, f1, f, f3);
            bufferbuilder.vertex(field_572W4Fi.x, field_572W4Fi.y, field_572W4Fi.z).texture(quad.vertices[3].u, quad.vertices[3].v).color(f2, f1, f, f3);
            bufferbuilder.vertex(e800Ek.x, e800Ek.y, e800Ek.z).texture(quad.vertices[0].u, quad.vertices[0].v).color(f2, f1, f, f3);
            bufferbuilder.vertex(e800Ek.x, e800Ek.y, e800Ek.z).texture(quad.vertices[0].u, quad.vertices[0].v).color(f2, f1, f, f3);
            Type059.method1423(bufferbuilder);
         }

         if (var3 != null && var3.g55D5fC) {
            Color color1 = var3.getValue();
            float f7 = (float)(color1.getAlpha() / 255.0F * var4);
            float f6 = color1.getRed() / 255.0F;
            float f5 = color1.getGreen() / 255.0F;
            float f4 = color1.getBlue() / 255.0F;
            BufferBuilder bufferbuilder1 = Tessellator.getInstance()
               .begin(DrawMode.DEBUG_LINES, var6 ? VertexFormats.POSITION_TEXTURE_COLOR : VertexFormats.POSITION_COLOR);
            bufferbuilder1.vertex(e800Ek.x, e800Ek.y, e800Ek.z).texture(quad.vertices[0].u, quad.vertices[0].v).color(f6, f5, f4, f7);
            bufferbuilder1.vertex(C27Ig.x, C27Ig.y, C27Ig.z).texture(quad.vertices[1].u, quad.vertices[1].v).color(f6, f5, f4, f7);
            bufferbuilder1.vertex(C27Ig.x, C27Ig.y, C27Ig.z).texture(quad.vertices[1].u, quad.vertices[1].v).color(f6, f5, f4, f7);
            bufferbuilder1.vertex(PnM9F.x, PnM9F.y, PnM9F.z).texture(quad.vertices[2].u, quad.vertices[2].v).color(f6, f5, f4, f7);
            bufferbuilder1.vertex(PnM9F.x, PnM9F.y, PnM9F.z).texture(quad.vertices[2].u, quad.vertices[2].v).color(f6, f5, f4, f7);
            bufferbuilder1.vertex(field_572W4Fi.x, field_572W4Fi.y, field_572W4Fi.z).texture(quad.vertices[3].u, quad.vertices[3].v).color(f6, f5, f4, f7);
            bufferbuilder1.vertex(field_572W4Fi.x, field_572W4Fi.y, field_572W4Fi.z).texture(quad.vertices[3].u, quad.vertices[3].v).color(f6, f5, f4, f7);
            bufferbuilder1.vertex(e800Ek.x, e800Ek.y, e800Ek.z).texture(quad.vertices[0].u, quad.vertices[0].v).color(f6, f5, f4, f7);
            Type059.method1423(bufferbuilder1);
         }
      }
   }
}
