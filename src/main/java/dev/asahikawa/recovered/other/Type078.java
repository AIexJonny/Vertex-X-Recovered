package dev.asahikawa.recovered.other;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.recovered.ClientAccess;
import java.awt.Color;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;

public class Type078 implements ClientAccess {
   private static float field_865k52Z = 1.0F;
   private static float BEBEDe;
   private static float wFpwPqmP = 1.0F;
   private static boolean field_3d0EN2w;
   private static final Identifier anLHI = Identifier.of("frog", "textures/hud/elements/capture.png");
   private static float Erx1YO84 = 0.0F;
   private static final float[][] field_982x = new float[][]{
      {0.902F, 0.722F, 0.902F, 1.0F, 0.714F, 0.757F},
      {0.678F, 0.847F, 0.902F, 0.957F, 0.439F, 0.694F},
      {0.678F, 0.847F, 0.902F, 0.565F, 0.933F, 0.565F},
      {0.565F, 0.871F, 0.643F, 0.906F, 0.89F, 0.624F},
      {0.678F, 0.847F, 0.902F, 1.0F, 0.98F, 0.98F}
   };
   private static final float[][] spMgJ8r = new float[][]{
      {0.706F, 0.235F, 0.706F, 1.0F, 0.412F, 0.706F},
      {0.275F, 0.51F, 0.906F, 0.957F, 0.439F, 0.694F},
      {0.196F, 0.588F, 1.0F, 0.196F, 1.0F, 0.196F},
      {0.0F, 0.882F, 0.353F, 0.941F, 0.902F, 0.0F},
      {0.196F, 0.588F, 1.0F, 1.0F, 1.0F, 1.0F}
   };

   public static void method1654(Entity var0) {
      method1655(var0, new Color(255, 255, 255, 255));
   }

   public static void method1655(Entity var0, Color var1) {
      method1656(var0, var1, false);
   }

   public static void method1656(Entity var0, Color var1, boolean var2) {
      method1659(var0, var1, var2, Erx1YO84);
   }

   public static void method1657(Entity var0, Color var1, float var2) {
      method1659(var0, var1, true, var2);
   }

   public static void method1658(Entity var0, Color var1, float var2, boolean var3) {
      method1661(var0, var1, var2, var3);
   }

   private static void method1659(Entity var0, Color var1, boolean var2, float var3) {
      if (mc.world != null && mc.player != null && mc.gameRenderer != null && var0 != null) {
         try {
            double d0 = Type059.method1441();
            double d1 = method482(var0.lastRenderX, var0.getX(), d0) - mc.gameRenderer.getCamera().getPos().x;
            double d2 = method482(var0.lastRenderY, var0.getY(), d0) - mc.gameRenderer.getCamera().getPos().y;
            double d3 = method482(var0.lastRenderZ, var0.getZ(), d0) - mc.gameRenderer.getCamera().getPos().z;
            MatrixStack matrixstack = new MatrixStack();
            RenderSystem.disableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.depthMask(false);
            matrixstack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(mc.gameRenderer.getCamera().getPitch()));
            matrixstack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(mc.gameRenderer.getCamera().getYaw() + 180.0F));
            matrixstack.translate(d1, d2 + var0.getEyeHeight(var0.getPose()) / 2.0F, d3);
            matrixstack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-mc.gameRenderer.getCamera().getYaw()));
            matrixstack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(mc.gameRenderer.getCamera().getPitch()));
            double d4 = d0;
            float f3 = field_865k52Z;
            float f2 = BEBEDe;
            matrixstack.multiply(
               RotationAxis.POSITIVE_Z.rotationDegrees(method1660((long)Float.floatToRawIntBits(f2) << 32 | Float.floatToRawIntBits(f3) & 4294967295L, d4))
            );
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
            RenderSystem.setShaderTexture(0, anLHI);
            matrixstack.translate(-0.75, -0.75, -0.01);
            float f = var1.getAlpha() / 255.0F;
            if (var2) {
               float f1 = var3 % 1.0F;
               float[] afloat = method1665(f1);
               float[] afloat1 = method1665((f1 + 0.25F) % 1.0F);
               float[] afloat2 = method1665((f1 + 0.5F) % 1.0F);
               float[] afloat3 = method1665((f1 + 0.75F) % 1.0F);
               Matrix4f matrix4f = matrixstack.peek().getPositionMatrix();
               RenderSystem.setShader(GameRenderer::getPositionTexColorProgram);
               BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
               bufferbuilder.vertex(matrix4f, 0.0F, 1.5F, 0.0F).texture(0.0F, 1.0F).color(afloat[0], afloat[1], afloat[2], f);
               bufferbuilder.vertex(matrix4f, 1.5F, 1.5F, 0.0F).texture(1.0F, 1.0F).color(afloat1[0], afloat1[1], afloat1[2], f);
               bufferbuilder.vertex(matrix4f, 1.5F, 0.0F, 0.0F).texture(1.0F, 0.0F).color(afloat2[0], afloat2[1], afloat2[2], f);
               bufferbuilder.vertex(matrix4f, 0.0F, 0.0F, 0.0F).texture(0.0F, 0.0F).color(afloat3[0], afloat3[1], afloat3[2], f);
               BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
            } else {
               float f4 = var1.getRed() / 255.0F;
               float f5 = var1.getGreen() / 255.0F;
               float f6 = var1.getBlue() / 255.0F;
               RenderSystem.setShaderColor(f4, f5, f6, f);
               Matrix4f matrix4f1 = matrixstack.peek().getPositionMatrix();
               RenderSystem.setShader(GameRenderer::getPositionTexProgram);
               BufferBuilder bufferbuilder1 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE);
               bufferbuilder1.vertex(matrix4f1, 0.0F, 1.5F, 0.0F).texture(0.0F, 1.0F);
               bufferbuilder1.vertex(matrix4f1, 1.5F, 1.5F, 0.0F).texture(1.0F, 1.0F);
               bufferbuilder1.vertex(matrix4f1, 1.5F, 0.0F, 0.0F).texture(1.0F, 0.0F);
               bufferbuilder1.vertex(matrix4f1, 0.0F, 0.0F, 0.0F).texture(0.0F, 0.0F);
               BufferRenderer.drawWithGlobalProgram(bufferbuilder1.end());
            }

            RenderSystem.depthMask(true);
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableBlend();
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }

   public static void method216() {
      BEBEDe = field_865k52Z;
      field_865k52Z = field_865k52Z + wFpwPqmP;
      if (wFpwPqmP > 25.0F) {
         field_3d0EN2w = true;
      }

      if (wFpwPqmP < -25.0F) {
         field_3d0EN2w = false;
      }

      float f;
      if (field_3d0EN2w) {
         f = wFpwPqmP - 0.5F;
      } else {
         f = wFpwPqmP + 0.5F;
      }

      wFpwPqmP = f;
      Erx1YO84 = (Erx1YO84 + 0.01F) % 1.0F;
   }

   private static double method482(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   private static float method1660(long var0, double var2) {
      float f1 = Float.intBitsToFloat((int)(var0 >> 32));
      float var1 = Float.intBitsToFloat((int)var0);
      float f = f1;
      return f + (var1 - f) * (float)var2;
   }

   private static void method1661(Entity var0, Color var1, float var2, boolean var3) {
      if (mc.world != null && mc.player != null && mc.gameRenderer != null && var0 != null) {
         try {
            double d0 = Type059.method1441();
            double d1 = method482(var0.lastRenderX, var0.getX(), d0) - mc.gameRenderer.getCamera().getPos().x;
            double d2 = method482(var0.lastRenderY, var0.getY(), d0) - mc.gameRenderer.getCamera().getPos().y;
            double d3 = method482(var0.lastRenderZ, var0.getZ(), d0) - mc.gameRenderer.getCamera().getPos().z;
            MatrixStack matrixstack = new MatrixStack();
            RenderSystem.disableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.depthMask(false);
            matrixstack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(mc.gameRenderer.getCamera().getPitch()));
            matrixstack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(mc.gameRenderer.getCamera().getYaw() + 180.0F));
            matrixstack.translate(d1, d2 + var0.getEyeHeight(var0.getPose()) / 2.0F, d3);
            matrixstack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-mc.gameRenderer.getCamera().getYaw()));
            matrixstack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(mc.gameRenderer.getCamera().getPitch()));
            double d4 = d0;
            float f11 = field_865k52Z;
            float f10 = BEBEDe;
            matrixstack.multiply(
               RotationAxis.POSITIVE_Z.rotationDegrees(method1660((long)Float.floatToRawIntBits(f10) << 32 | Float.floatToRawIntBits(f11) & 4294967295L, d4))
            );
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
            RenderSystem.setShaderTexture(0, anLHI);
            matrixstack.translate(-0.75, -0.75, -0.01);
            float f = var1.getAlpha() / 255.0F;
            float[][] afloat = var3 ? field_982x : spMgJ8r;
            float f1 = var2 * afloat.length;
            int i = (int)f1 % afloat.length;
            int j = (i + 1) % afloat.length;
            float f2 = f1 - (int)f1;
            float f3 = method1663(f2);
            float f30 = afloat[i][0];
            float f31 = afloat[j][0];
            float f14 = f3;
            float f13 = f31;
            float f12 = f30;
            float f4 = method1662((long)Float.floatToRawIntBits(f12) << 32 | Float.floatToRawIntBits(f13) & 4294967295L, f14);
            f30 = afloat[i][1];
            f31 = afloat[j][1];
            float f17 = f3;
            float f16 = f31;
            float f15 = f30;
            float f5 = method1662((long)Float.floatToRawIntBits(f15) << 32 | Float.floatToRawIntBits(f16) & 4294967295L, f17);
            f30 = afloat[i][2];
            f31 = afloat[j][2];
            float f20 = f3;
            float f19 = f31;
            float f18 = f30;
            float f6 = method1662((long)Float.floatToRawIntBits(f18) << 32 | Float.floatToRawIntBits(f19) & 4294967295L, f20);
            f30 = afloat[i][3];
            f31 = afloat[j][3];
            float f23 = f3;
            float f22 = f31;
            float f21 = f30;
            float f7 = method1662((long)Float.floatToRawIntBits(f21) << 32 | Float.floatToRawIntBits(f22) & 4294967295L, f23);
            f30 = afloat[i][4];
            f31 = afloat[j][4];
            float f26 = f3;
            float f25 = f31;
            float f24 = f30;
            float f8 = method1662((long)Float.floatToRawIntBits(f24) << 32 | Float.floatToRawIntBits(f25) & 4294967295L, f26);
            f30 = afloat[i][5];
            f31 = afloat[j][5];
            float f29 = f3;
            float f28 = f31;
            float f27 = f30;
            float f9 = method1662((long)Float.floatToRawIntBits(f27) << 32 | Float.floatToRawIntBits(f28) & 4294967295L, f29);
            Matrix4f matrix4f = matrixstack.peek().getPositionMatrix();
            RenderSystem.setShader(GameRenderer::getPositionTexColorProgram);
            BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            bufferbuilder.vertex(matrix4f, 0.0F, 1.5F, 0.0F).texture(0.0F, 1.0F).color(f4, f5, f6, f);
            bufferbuilder.vertex(matrix4f, 1.5F, 1.5F, 0.0F).texture(1.0F, 1.0F).color(f4, f5, f6, f);
            bufferbuilder.vertex(matrix4f, 1.5F, 0.0F, 0.0F).texture(1.0F, 0.0F).color(f7, f8, f9, f);
            bufferbuilder.vertex(matrix4f, 0.0F, 0.0F, 0.0F).texture(0.0F, 0.0F).color(f7, f8, f9, f);
            BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
            RenderSystem.depthMask(true);
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableBlend();
            RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }

   private static float method1662(long var0, float var2) {
      float f1 = Float.intBitsToFloat((int)(var0 >> 32));
      float var1 = Float.intBitsToFloat((int)var0);
      float f = f1;
      return f + (var1 - f) * var2;
   }

   private static float method1663(float var0) {
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static float[] method1664(long var0) {
      float f1 = Float.intBitsToFloat((int)(var0 >> 32));
      float var1 = Float.intBitsToFloat((int)var0);
      float f = f1;
      Color color = Color.getHSBColor(f % 1.0F, var1, 1.0F);
      return new float[]{color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F};
   }

   private static float[] method1665(float var0) {
      float f3 = var0 * 6.0F;
      int i = (int)f3;
      float f4 = f3 - i;
      float f5 = 1.0F - f4;
      float f;
      float f1;
      float f2;
      switch (i % 6) {
         case 0:
            f = 1.0F;
            f1 = f4;
            f2 = 0.0F;
            break;
         case 1:
            f = f5;
            f1 = 1.0F;
            f2 = 0.0F;
            break;
         case 2:
            f = 0.0F;
            f1 = 1.0F;
            f2 = f4;
            break;
         case 3:
            f = 0.0F;
            f1 = f5;
            f2 = 1.0F;
            break;
         case 4:
            f = f4;
            f1 = 0.0F;
            f2 = 1.0F;
            break;
         case 5:
            f = 1.0F;
            f1 = 0.0F;
            f2 = f5;
            break;
         default:
            f = 1.0F;
            f1 = 0.0F;
            f2 = 0.0F;
      }

      return new float[]{f, f1, f2};
   }
}
