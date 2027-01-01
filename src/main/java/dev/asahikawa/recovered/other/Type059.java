package dev.asahikawa.recovered.other;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientAccess;
import java.awt.Color;
import java.util.ArrayList;
import net.minecraft.client.font.TextRenderer.TextLayerType;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.entity.Entity;
import net.minecraft.text.Text;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class Type059 implements ClientAccess {
   public static void method1423(BufferBuilder var0) {
      BuiltBuffer builtbuffer = var0.end();
      if (builtbuffer != null) {
         BufferRenderer.drawWithGlobalProgram(builtbuffer);
      }
   }

   public static MatrixStack method1424(double var0, double var2, double var4) {
      MatrixStack matrixstack = new MatrixStack();
      Camera camera = mc.gameRenderer.getCamera();
      matrixstack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(camera.getPitch()));
      matrixstack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(camera.getYaw() + 180.0F));
      matrixstack.translate(var0 - camera.getPos().x, var2 - camera.getPos().y, var4 - camera.getPos().z);
      return matrixstack;
   }

   public static void method1425(String var0, Vec3d var1, Color var2) {
      method1428(Text.of(var0), var1.x, var1.y, var1.z, 0.0, 0.0, 1.0, var2.getRGB());
   }

   public static void method1426(String var0, Vec3d var1, int var2) {
      method1428(Text.of(var0), var1.x, var1.y, var1.z, 0.0, 0.0, 1.0, var2);
   }

   public static void method1427(Text var0, Vec3d var1, double var2, double var4, double var6, Color var8) {
      method1428(var0, var1.x, var1.y, var1.z, var2, var4, var6, var8.getRGB());
   }

   public static void method1428(Text var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13) {
      RenderSystem.disableDepthTest();
      MatrixStack matrixstack = method1424(var1, var3, var5);
      Camera camera = mc.gameRenderer.getCamera();
      matrixstack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-camera.getYaw()));
      matrixstack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(camera.getPitch()));
      RenderSystem.enableBlend();
      matrixstack.translate(var7, var9, 0.0);
      matrixstack.scale(-0.025F * (float)var11, -0.025F * (float)var11, 1.0F);
      int i = mc.textRenderer.getWidth(var0) / 2;
      Immediate immediate = VertexConsumerProvider.immediate(new BufferAllocator(1536));
      mc.textRenderer.draw(var0.getString(), -i, 0.0F, -1, true, matrixstack.peek().getPositionMatrix(), immediate, TextLayerType.SEE_THROUGH, 0, 15728880);
      immediate.draw();
      mc.textRenderer.draw(var0.copy(), -i, 0.0F, var13, false, matrixstack.peek().getPositionMatrix(), immediate, TextLayerType.SEE_THROUGH, 0, 15728880);
      immediate.draw();
      RenderSystem.disableBlend();
      RenderSystem.enableDepthTest();
   }

   public static void method1429(MatrixStack var0, Box var1, Color var2) {
      method1433(var0, var1, var2, new Color(0, 0, 0, 0), false, true);
   }

   public static void method1430(MatrixStack var0, Box var1, Color var2) {
      method1433(var0, var1, new Color(0, 0, 0, 0), var2, true, false);
   }

   public static void method1431(MatrixStack var0, Box var1, Color var2, float var3) {
      method1434(var0, var1, new Color(0, 0, 0, 0), var2, true, false, var3);
   }

   public static void method1432(MatrixStack var0, Box var1, Color var2, Color var3) {
      method1433(var0, var1, var2, var3, true, true);
   }

   public static void method1433(MatrixStack var0, Box var1, Color var2, Color var3, boolean var4, boolean var5) {
      method1434(var0, var1, var2, var3, var4, var5, 1.5F);
   }

   public static void method1434(MatrixStack var0, Box var1, Color var2, Color var3, boolean var4, boolean var5, float var6) {
      var1 = var1.offset(mc.gameRenderer.getCamera().getPos().negate());
      RenderSystem.enableBlend();
      RenderSystem.disableDepthTest();
      Matrix4f matrix4f = var0.peek().getPositionMatrix();
      if (var4) {
         float f3 = var3.getAlpha() / 255.0F;
         float f2 = var3.getRed() / 255.0F;
         float f1 = var3.getGreen() / 255.0F;
         float f = var3.getBlue() / 255.0F;
         RenderSystem.setShader(GameRenderer::getPositionColorProgram);
         RenderSystem.lineWidth(var6);
         BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
         bufferbuilder.vertex(matrix4f, (float)var1.minX, (float)var1.minY, (float)var1.minZ).color(f2, f1, f, f3);
         bufferbuilder.vertex(matrix4f, (float)var1.maxX, (float)var1.minY, (float)var1.minZ).color(f2, f1, f, f3);
         bufferbuilder.vertex(matrix4f, (float)var1.maxX, (float)var1.minY, (float)var1.minZ).color(f2, f1, f, f3);
         bufferbuilder.vertex(matrix4f, (float)var1.maxX, (float)var1.minY, (float)var1.maxZ).color(f2, f1, f, f3);
         bufferbuilder.vertex(matrix4f, (float)var1.maxX, (float)var1.minY, (float)var1.maxZ).color(f2, f1, f, f3);
         bufferbuilder.vertex(matrix4f, (float)var1.minX, (float)var1.minY, (float)var1.maxZ).color(f2, f1, f, f3);
         bufferbuilder.vertex(matrix4f, (float)var1.minX, (float)var1.minY, (float)var1.maxZ).color(f2, f1, f, f3);
         bufferbuilder.vertex(matrix4f, (float)var1.minX, (float)var1.minY, (float)var1.minZ).color(f2, f1, f, f3);
         bufferbuilder.vertex(matrix4f, (float)var1.minX, (float)var1.minY, (float)var1.minZ).color(f2, f1, f, f3);
         bufferbuilder.vertex(matrix4f, (float)var1.minX, (float)var1.maxY, (float)var1.minZ).color(f2, f1, f, f3);
         bufferbuilder.vertex(matrix4f, (float)var1.maxX, (float)var1.minY, (float)var1.minZ).color(f2, f1, f, f3);
         bufferbuilder.vertex(matrix4f, (float)var1.maxX, (float)var1.maxY, (float)var1.minZ).color(f2, f1, f, f3);
         bufferbuilder.vertex(matrix4f, (float)var1.maxX, (float)var1.minY, (float)var1.maxZ).color(f2, f1, f, f3);
         bufferbuilder.vertex(matrix4f, (float)var1.maxX, (float)var1.maxY, (float)var1.maxZ).color(f2, f1, f, f3);
         bufferbuilder.vertex(matrix4f, (float)var1.minX, (float)var1.minY, (float)var1.maxZ).color(f2, f1, f, f3);
         bufferbuilder.vertex(matrix4f, (float)var1.minX, (float)var1.maxY, (float)var1.maxZ).color(f2, f1, f, f3);
         bufferbuilder.vertex(matrix4f, (float)var1.minX, (float)var1.maxY, (float)var1.minZ).color(f2, f1, f, f3);
         bufferbuilder.vertex(matrix4f, (float)var1.maxX, (float)var1.maxY, (float)var1.minZ).color(f2, f1, f, f3);
         bufferbuilder.vertex(matrix4f, (float)var1.maxX, (float)var1.maxY, (float)var1.minZ).color(f2, f1, f, f3);
         bufferbuilder.vertex(matrix4f, (float)var1.maxX, (float)var1.maxY, (float)var1.maxZ).color(f2, f1, f, f3);
         bufferbuilder.vertex(matrix4f, (float)var1.maxX, (float)var1.maxY, (float)var1.maxZ).color(f2, f1, f, f3);
         bufferbuilder.vertex(matrix4f, (float)var1.minX, (float)var1.maxY, (float)var1.maxZ).color(f2, f1, f, f3);
         bufferbuilder.vertex(matrix4f, (float)var1.minX, (float)var1.maxY, (float)var1.maxZ).color(f2, f1, f, f3);
         bufferbuilder.vertex(matrix4f, (float)var1.minX, (float)var1.maxY, (float)var1.minZ).color(f2, f1, f, f3);
         BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
      }

      if (var5) {
         float f7 = var2.getAlpha() / 255.0F;
         float f6 = var2.getRed() / 255.0F;
         float f5 = var2.getGreen() / 255.0F;
         float f4 = var2.getBlue() / 255.0F;
         RenderSystem.setShader(GameRenderer::getPositionColorProgram);
         BufferBuilder bufferbuilder1 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
         bufferbuilder1.vertex(matrix4f, (float)var1.minX, (float)var1.minY, (float)var1.minZ).color(f6, f5, f4, f7);
         bufferbuilder1.vertex(matrix4f, (float)var1.maxX, (float)var1.minY, (float)var1.minZ).color(f6, f5, f4, f7);
         bufferbuilder1.vertex(matrix4f, (float)var1.maxX, (float)var1.minY, (float)var1.maxZ).color(f6, f5, f4, f7);
         bufferbuilder1.vertex(matrix4f, (float)var1.minX, (float)var1.minY, (float)var1.maxZ).color(f6, f5, f4, f7);
         bufferbuilder1.vertex(matrix4f, (float)var1.minX, (float)var1.maxY, (float)var1.minZ).color(f6, f5, f4, f7);
         bufferbuilder1.vertex(matrix4f, (float)var1.minX, (float)var1.maxY, (float)var1.maxZ).color(f6, f5, f4, f7);
         bufferbuilder1.vertex(matrix4f, (float)var1.maxX, (float)var1.maxY, (float)var1.maxZ).color(f6, f5, f4, f7);
         bufferbuilder1.vertex(matrix4f, (float)var1.maxX, (float)var1.maxY, (float)var1.minZ).color(f6, f5, f4, f7);
         bufferbuilder1.vertex(matrix4f, (float)var1.minX, (float)var1.minY, (float)var1.minZ).color(f6, f5, f4, f7);
         bufferbuilder1.vertex(matrix4f, (float)var1.minX, (float)var1.maxY, (float)var1.minZ).color(f6, f5, f4, f7);
         bufferbuilder1.vertex(matrix4f, (float)var1.maxX, (float)var1.maxY, (float)var1.minZ).color(f6, f5, f4, f7);
         bufferbuilder1.vertex(matrix4f, (float)var1.maxX, (float)var1.minY, (float)var1.minZ).color(f6, f5, f4, f7);
         bufferbuilder1.vertex(matrix4f, (float)var1.maxX, (float)var1.minY, (float)var1.minZ).color(f6, f5, f4, f7);
         bufferbuilder1.vertex(matrix4f, (float)var1.maxX, (float)var1.maxY, (float)var1.minZ).color(f6, f5, f4, f7);
         bufferbuilder1.vertex(matrix4f, (float)var1.maxX, (float)var1.maxY, (float)var1.maxZ).color(f6, f5, f4, f7);
         bufferbuilder1.vertex(matrix4f, (float)var1.maxX, (float)var1.minY, (float)var1.maxZ).color(f6, f5, f4, f7);
         bufferbuilder1.vertex(matrix4f, (float)var1.minX, (float)var1.minY, (float)var1.maxZ).color(f6, f5, f4, f7);
         bufferbuilder1.vertex(matrix4f, (float)var1.maxX, (float)var1.minY, (float)var1.maxZ).color(f6, f5, f4, f7);
         bufferbuilder1.vertex(matrix4f, (float)var1.maxX, (float)var1.maxY, (float)var1.maxZ).color(f6, f5, f4, f7);
         bufferbuilder1.vertex(matrix4f, (float)var1.minX, (float)var1.maxY, (float)var1.maxZ).color(f6, f5, f4, f7);
         bufferbuilder1.vertex(matrix4f, (float)var1.minX, (float)var1.minY, (float)var1.minZ).color(f6, f5, f4, f7);
         bufferbuilder1.vertex(matrix4f, (float)var1.minX, (float)var1.minY, (float)var1.maxZ).color(f6, f5, f4, f7);
         bufferbuilder1.vertex(matrix4f, (float)var1.minX, (float)var1.maxY, (float)var1.maxZ).color(f6, f5, f4, f7);
         bufferbuilder1.vertex(matrix4f, (float)var1.minX, (float)var1.maxY, (float)var1.minZ).color(f6, f5, f4, f7);
         BufferRenderer.drawWithGlobalProgram(bufferbuilder1.end());
      }

      RenderSystem.enableDepthTest();
      RenderSystem.disableBlend();
   }

   public static void method1435(MatrixStack var0, Box var1, Color var2, Color var3) {
      RenderSystem.enableBlend();
      RenderSystem.disableDepthTest();
      RenderSystem.disableCull();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      Matrix4f matrix4f = var0.peek().getPositionMatrix();
      float f = (float)(var1.minX - mc.getEntityRenderDispatcher().camera.getPos().getX());
      float f1 = (float)(var1.minY - mc.getEntityRenderDispatcher().camera.getPos().getY());
      float f2 = (float)(var1.minZ - mc.getEntityRenderDispatcher().camera.getPos().getZ());
      float f3 = (float)(var1.maxX - mc.getEntityRenderDispatcher().camera.getPos().getX());
      float f4 = (float)(var1.maxY - mc.getEntityRenderDispatcher().camera.getPos().getY());
      float f5 = (float)(var1.maxZ - mc.getEntityRenderDispatcher().camera.getPos().getZ());
      bufferbuilder.vertex(matrix4f, f, f1, f2).color(var2.getRGB());
      bufferbuilder.vertex(matrix4f, f3, f1, f2).color(var2.getRGB());
      bufferbuilder.vertex(matrix4f, f3, f1, f5).color(var2.getRGB());
      bufferbuilder.vertex(matrix4f, f, f1, f5).color(var2.getRGB());
      bufferbuilder.vertex(matrix4f, f, f1, f2).color(var2.getRGB());
      bufferbuilder.vertex(matrix4f, f, f4, f2).color(var3.getRGB());
      bufferbuilder.vertex(matrix4f, f3, f4, f2).color(var3.getRGB());
      bufferbuilder.vertex(matrix4f, f3, f1, f2).color(var2.getRGB());
      bufferbuilder.vertex(matrix4f, f3, f1, f2).color(var2.getRGB());
      bufferbuilder.vertex(matrix4f, f3, f4, f2).color(var3.getRGB());
      bufferbuilder.vertex(matrix4f, f3, f4, f5).color(var3.getRGB());
      bufferbuilder.vertex(matrix4f, f3, f1, f5).color(var2.getRGB());
      bufferbuilder.vertex(matrix4f, f, f1, f5).color(var2.getRGB());
      bufferbuilder.vertex(matrix4f, f3, f1, f5).color(var2.getRGB());
      bufferbuilder.vertex(matrix4f, f3, f4, f5).color(var3.getRGB());
      bufferbuilder.vertex(matrix4f, f, f4, f5).color(var3.getRGB());
      bufferbuilder.vertex(matrix4f, f, f1, f2).color(var2.getRGB());
      bufferbuilder.vertex(matrix4f, f, f1, f5).color(var2.getRGB());
      bufferbuilder.vertex(matrix4f, f, f4, f5).color(var3.getRGB());
      bufferbuilder.vertex(matrix4f, f, f4, f2).color(var3.getRGB());
      bufferbuilder.vertex(matrix4f, f, f4, f2).color(var3.getRGB());
      bufferbuilder.vertex(matrix4f, f, f4, f5).color(var3.getRGB());
      bufferbuilder.vertex(matrix4f, f3, f4, f5).color(var3.getRGB());
      bufferbuilder.vertex(matrix4f, f3, f4, f2).color(var3.getRGB());
      BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
      RenderSystem.enableDepthTest();
      RenderSystem.enableCull();
      RenderSystem.disableBlend();
   }

   public static void method1436(Vec3d var0, Vec3d var1, Color var2) {
      method1437(var0.x, var0.getY(), var0.z, var1.getX(), var1.getY(), var1.getZ(), var2, 1.0F);
   }

   public static void method1437(double var0, double var2, double var4, double var6, double var8, double var10, Color var12, float var13) {
      RenderSystem.enableBlend();
      MatrixStack matrixstack = method1424(var0, var2, var4);
      RenderSystem.disableCull();
      RenderSystem.setShader(GameRenderer::getRenderTypeLinesProgram);
      RenderSystem.lineWidth(var13);
      BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.LINES, VertexFormats.LINES);
      method1438(matrixstack, bufferbuilder, 0.0, 0.0, 0.0, (float)(var6 - var0), (float)(var8 - var2), (float)(var10 - var4), var12);
      BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
      RenderSystem.enableCull();
      RenderSystem.lineWidth(1.0F);
      RenderSystem.disableBlend();
   }

   public static void method1438(
      MatrixStack var0, VertexConsumer var1, double var2, double var4, double var6, double var8, double var10, double var12, Color var14
   ) {
      Matrix4f matrix4f = var0.peek().getPositionMatrix();
      Entry entry = var0.peek();
      Vector3f vector3f = method1439((float)var2, (float)var4, (float)var6, (float)var8, (float)var10, (float)var12);
      var1.vertex(matrix4f, (float)var2, (float)var4, (float)var6)
         .color(var14.getRed(), var14.getGreen(), var14.getBlue(), var14.getAlpha())
         .normal(entry, vector3f.x(), vector3f.y(), vector3f.z());
      var1.vertex(matrix4f, (float)var8, (float)var10, (float)var12)
         .color(var14.getRed(), var14.getGreen(), var14.getBlue(), var14.getAlpha())
         .normal(entry, vector3f.x(), vector3f.y(), vector3f.z());
   }

   public static Vector3f method1439(float var0, float var1, float var2, float var3, float var4, float var5) {
      float f = var3 - var0;
      float f1 = var4 - var1;
      float f2 = var5 - var2;
      float f3 = MathHelper.sqrt(f * f + f1 * f1 + f2 * f2);
      return new Vector3f(f / f3, f1 / f3, f2 / f3);
   }

   public static void method1440(MatrixStack var0, @NotNull Entity var1, Color var2) {
      ArrayList arraylist = new ArrayList();
      ArrayList arraylist1 = new ArrayList();
      ArrayList arraylist2 = new ArrayList();
      double d0 = var1.prevX + (var1.getX() - var1.prevX) * method1441() - mc.getEntityRenderDispatcher().camera.getPos().getX();
      double d1 = var1.prevY + (var1.getY() - var1.prevY) * method1441() - mc.getEntityRenderDispatcher().camera.getPos().getY();
      double d2 = var1.prevZ + (var1.getZ() - var1.prevZ) * method1441() - mc.getEntityRenderDispatcher().camera.getPos().getZ();
      double d3 = var1.getHeight();

      for (int j = 0; j <= 361; j++) {
         double d4 = Math.sin(Math.toRadians(j));
         double d5 = Math.cos(Math.toRadians(j));
         Vec3d vec3d = new Vec3d((float)(d5 * 0.5), d3, (float)(d4 * 0.5));
         arraylist.add(vec3d);
         double d6 = Math.sin(Math.toRadians((j + 120) % 360));
         double d7 = Math.cos(Math.toRadians(j + 120) % 360.0);
         Vec3d vec3d1 = new Vec3d((float)(d7 * 0.5), d3, (float)(d6 * 0.5));
         arraylist1.add(vec3d1);
         double d8 = Math.sin(Math.toRadians((j + 240) % 360));
         double d9 = Math.cos(Math.toRadians((j + 240) % 360));
         Vec3d vec3d2 = new Vec3d((float)(d9 * 0.5), d3, (float)(d8 * 0.5));
         arraylist2.add(vec3d2);
         d3 -= 0.004F;
      }

      var0.push();
      var0.translate(d0, d1, d2);
      RenderSystem.enableBlend();
      RenderSystem.disableCull();
      RenderSystem.disableDepthTest();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);
      Matrix4f matrix4f = var0.peek().getPositionMatrix();

      for (int i = 0; i < arraylist.size() - 1; i++) {
         float f = 1.0F - (i + (float)(System.currentTimeMillis() - Frog.initTime) / 5.0F) % 360.0F / 60.0F;
         bufferbuilder.vertex(matrix4f, (float)((Vec3d)arraylist.get(i)).x, (float)((Vec3d)arraylist.get(i)).y, (float)((Vec3d)arraylist.get(i)).z)
            .color(ColorUtil.method519(ColorUtil.method522(var2, (int)(i / 20.0F), 10, 1.0), (int)(f * 255.0F)).getRGB());
         bufferbuilder.vertex(
               matrix4f, (float)((Vec3d)arraylist.get(i + 1)).x, (float)((Vec3d)arraylist.get(i + 1)).y + 0.1F, (float)((Vec3d)arraylist.get(i + 1)).z
            )
            .color(ColorUtil.method519(ColorUtil.method522(var2, (int)(i / 20.0F), 10, 1.0), (int)(f * 255.0F)).getRGB());
      }

      method1423(bufferbuilder);
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      bufferbuilder = Tessellator.getInstance().begin(DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);

      for (int k = 0; k < arraylist1.size() - 1; k++) {
         float f1 = 1.0F - (k + (float)(System.currentTimeMillis() - Frog.initTime) / 5.0F) % 360.0F / 60.0F;
         bufferbuilder.vertex(matrix4f, (float)((Vec3d)arraylist1.get(k)).x, (float)((Vec3d)arraylist1.get(k)).y, (float)((Vec3d)arraylist1.get(k)).z)
            .color(ColorUtil.method519(ColorUtil.method522(var2, (int)(k / 20.0F), 10, 1.0), (int)(f1 * 255.0F)).getRGB());
         bufferbuilder.vertex(
               matrix4f, (float)((Vec3d)arraylist1.get(k + 1)).x, (float)((Vec3d)arraylist1.get(k + 1)).y + 0.1F, (float)((Vec3d)arraylist1.get(k + 1)).z
            )
            .color(ColorUtil.method519(ColorUtil.method522(var2, (int)(k / 20.0F), 10, 1.0), (int)(f1 * 255.0F)).getRGB());
      }

      method1423(bufferbuilder);
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      bufferbuilder = Tessellator.getInstance().begin(DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);

      for (int l = 0; l < arraylist2.size() - 1; l++) {
         float f2 = 1.0F - (l + (float)(System.currentTimeMillis() - Frog.initTime) / 5.0F) % 360.0F / 60.0F;
         bufferbuilder.vertex(matrix4f, (float)((Vec3d)arraylist2.get(l)).x, (float)((Vec3d)arraylist2.get(l)).y, (float)((Vec3d)arraylist2.get(l)).z)
            .color(ColorUtil.method519(ColorUtil.method522(var2, (int)(l / 20.0F), 10, 1.0), (int)(f2 * 255.0F)).getRGB());
         bufferbuilder.vertex(
               matrix4f, (float)((Vec3d)arraylist2.get(l + 1)).x, (float)((Vec3d)arraylist2.get(l + 1)).y + 0.1F, (float)((Vec3d)arraylist2.get(l + 1)).z
            )
            .color(ColorUtil.method519(ColorUtil.method522(var2, (int)(l / 20.0F), 10, 1.0), (int)(f2 * 255.0F)).getRGB());
      }

      method1423(bufferbuilder);
      RenderSystem.enableCull();
      var0.translate(-d0, -d1, -d2);
      RenderSystem.disableBlend();
      RenderSystem.enableDepthTest();
      var0.pop();
   }

   public static float method1441() {
      return mc.getRenderTickCounter().getTickDelta(true);
   }
}
