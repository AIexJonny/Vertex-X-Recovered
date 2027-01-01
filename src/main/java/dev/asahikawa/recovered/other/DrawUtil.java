package dev.asahikawa.recovered.other;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.recovered.ClientAccess;
import java.awt.Color;
import java.util.function.DoubleFunction;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;

public class DrawUtil implements ClientAccess {
   public static void method541(MatrixStack var0, float var1, float var2, float var3, float var4, int var5) {
      method543(var0, var1, var2, var3, var4, var5);
   }

   public static void method542(MatrixStack var0, float var1, float var2, Color var3) {
      method549(var0, var1 - 1.0F, var2 - 1.0F, 2.0F, 2.0F, var3, Color.BLACK);
   }

   public static void method543(MatrixStack var0, float var1, float var2, float var3, float var4, int var5) {
      float f1 = (var5 >> 24 & 0xFF) / 255.0F;
      float f2 = (var5 >> 16 & 0xFF) / 255.0F;
      float f3 = (var5 >> 8 & 0xFF) / 255.0F;
      float f4 = (var5 & 0xFF) / 255.0F;
      if (!(f1 <= 0.01)) {
         if (var1 < var3) {
            float f = var1;
            var1 = var3;
            var3 = f;
         }

         if (var2 < var4) {
            float f5 = var2;
            var2 = var4;
            var4 = f5;
         }

         RenderSystem.enableBlend();
         RenderSystem.setShader(GameRenderer::getPositionColorProgram);
         BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
         bufferbuilder.vertex(var0.peek().getPositionMatrix(), var1, var4, 0.0F).color(f2, f3, f4, f1);
         bufferbuilder.vertex(var0.peek().getPositionMatrix(), var3, var4, 0.0F).color(f2, f3, f4, f1);
         bufferbuilder.vertex(var0.peek().getPositionMatrix(), var3, var2, 0.0F).color(f2, f3, f4, f1);
         bufferbuilder.vertex(var0.peek().getPositionMatrix(), var1, var2, 0.0F).color(f2, f3, f4, f1);
         BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
         RenderSystem.disableBlend();
      }
   }

   public static void method544(MatrixStack var0, float var1, float var2, float var3, float var4, Color var5, Color var6) {
      Matrix4f matrix4f = var0.peek().getPositionMatrix();
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      bufferbuilder.vertex(matrix4f, var1, var2, 0.0F).color(var5.getRGB());
      bufferbuilder.vertex(matrix4f, var1, var4, 0.0F).color(var5.getRGB());
      bufferbuilder.vertex(matrix4f, var3, var4, 0.0F).color(var6.getRGB());
      bufferbuilder.vertex(matrix4f, var3, var2, 0.0F).color(var6.getRGB());
      BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
      RenderSystem.disableBlend();
   }

   public static void method545(MatrixStack var0, float var1, float var2, float var3, float var4, int var5, int var6) {
      Matrix4f matrix4f = var0.peek().getPositionMatrix();
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      bufferbuilder.vertex(matrix4f, var1, var2, 0.0F).color(var5);
      bufferbuilder.vertex(matrix4f, var1, var4, 0.0F).color(var5);
      bufferbuilder.vertex(matrix4f, var3, var4, 0.0F).color(var6);
      bufferbuilder.vertex(matrix4f, var3, var2, 0.0F).color(var6);
      BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
      RenderSystem.disableBlend();
   }

   public static void method546(MatrixStack var0, float var1, float var2, float var3, float var4, Color var5, Color var6) {
      Matrix4f matrix4f = var0.peek().getPositionMatrix();
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      bufferbuilder.vertex(matrix4f, var1, var2, 0.0F).color(var5.getRGB());
      bufferbuilder.vertex(matrix4f, var3, var2, 0.0F).color(var5.getRGB());
      bufferbuilder.vertex(matrix4f, var3, var4, 0.0F).color(var6.getRGB());
      bufferbuilder.vertex(matrix4f, var1, var4, 0.0F).color(var6.getRGB());
      BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
      RenderSystem.disableBlend();
   }

   public static void method547(MatrixStack var0, float var1, float var2, float var3, float var4, int var5, int var6) {
      Matrix4f matrix4f = var0.peek().getPositionMatrix();
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      bufferbuilder.vertex(matrix4f, var1, var2, 0.0F).color(var5);
      bufferbuilder.vertex(matrix4f, var3, var2, 0.0F).color(var5);
      bufferbuilder.vertex(matrix4f, var3, var4, 0.0F).color(var6);
      bufferbuilder.vertex(matrix4f, var1, var4, 0.0F).color(var6);
      BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
      RenderSystem.disableBlend();
   }

   public static void method548(MatrixStack var0, float var1, float var2, float var3, float var4, int var5) {
      Matrix4f matrix4f = var0.peek().getPositionMatrix();
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
      bufferbuilder.vertex(matrix4f, var1, var2, 0.0F).color(var5);
      bufferbuilder.vertex(matrix4f, var3, var4, 0.0F).color(var5);
      BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
      RenderSystem.disableBlend();
   }

   public static void method549(MatrixStack var0, float var1, float var2, float var3, float var4, Color var5, Color var6) {
      Matrix4f matrix4f = var0.peek().getPositionMatrix();
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      bufferbuilder.vertex(matrix4f, var1, var2 + var4, 0.0F).color(var5.getRGB());
      bufferbuilder.vertex(matrix4f, var1 + var3, var2 + var4, 0.0F).color(var5.getRGB());
      bufferbuilder.vertex(matrix4f, var1 + var3, var2, 0.0F).color(var5.getRGB());
      bufferbuilder.vertex(matrix4f, var1, var2, 0.0F).color(var5.getRGB());
      BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
      bufferbuilder = Tessellator.getInstance().begin(DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);
      bufferbuilder.vertex(matrix4f, var1, var2 + var4, 0.0F).color(var6.getRGB());
      bufferbuilder.vertex(matrix4f, var1 + var3, var2 + var4, 0.0F).color(var6.getRGB());
      bufferbuilder.vertex(matrix4f, var1 + var3, var2, 0.0F).color(var6.getRGB());
      bufferbuilder.vertex(matrix4f, var1, var2, 0.0F).color(var6.getRGB());
      bufferbuilder.vertex(matrix4f, var1, var2 + var4, 0.0F).color(var6.getRGB());
      BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
      RenderSystem.disableBlend();
   }

   public static void method550(MatrixStack var0, float var1, float var2, float var3, float var4, int var5) {
      Matrix4f matrix4f = var0.peek().getPositionMatrix();
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      bufferbuilder.vertex(matrix4f, var1, var2 + var4, 0.0F).color(var5);
      bufferbuilder.vertex(matrix4f, var1 + var3, var2 + var4, 0.0F).color(var5);
      bufferbuilder.vertex(matrix4f, var1 + var3, var2, 0.0F).color(var5);
      bufferbuilder.vertex(matrix4f, var1, var2, 0.0F).color(var5);
      BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
      RenderSystem.disableBlend();
   }

   public static void method551(MatrixStack var0, float var1, float var2, float var3, float var4, Color var5) {
      method550(var0, var1, var2, var3, var4, var5.getRGB());
   }

   public static void method552(DrawContext var0, float var1, float var2, float var3, float var4, Color var5) {
      method551(var0.getMatrices(), var1, var2, var3, var4, var5);
   }

   public static void method553(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, DoubleFunction<Integer> var6) {
      if (!(var3 <= 0.0F) && !(var4 <= 0.0F) && !(var5 <= 0.0F)) {
         float f = var2;
         float f1 = var2 + var4;
         float f2 = Math.min(f, f1);
         float f3 = Math.max(f, f1);
         Matrix4f matrix4f = var0.peek().getPositionMatrix();
         RenderSystem.enableBlend();
         RenderSystem.setShader(GameRenderer::getPositionColorProgram);
         BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);

         for (float f4 = f2; f4 < f3; f4 += var5) {
            float f5 = Math.min(f4 + var5, f3);
            int i = (Integer)var6.apply(f4);
            bufferbuilder.vertex(matrix4f, var1, f5, 0.0F).color(i);
            bufferbuilder.vertex(matrix4f, var1 + var3, f5, 0.0F).color(i);
            bufferbuilder.vertex(matrix4f, var1 + var3, f4, 0.0F).color(i);
            bufferbuilder.vertex(matrix4f, var1, f4, 0.0F).color(i);
         }

         BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
         RenderSystem.disableBlend();
      }
   }

   public static void method554(MatrixStack var0, float var1, float var2, float var3, float var4, Identifier var5, int var6, int var7) {
      if (var3 != 0.0F && var4 != 0.0F && var6 > 0) {
         float f = var1;
         float f1 = var1 + var3;
         float f2 = var2;
         float f3 = var2 + var4;
         float f4 = Math.min(f, f1);
         float f5 = Math.max(f, f1);
         float f6 = Math.min(f2, f3);
         float f7 = Math.max(f2, f3);
         float f8 = Math.max(1, var6 - 1);
         float f9 = Math.max(0.0F, Math.min(1.0F, f6 / f8));
         float f10 = Math.max(0.0F, Math.min(1.0F, f7 / f8));
         float f11 = Math.max(0, Math.min(255, var7)) / 255.0F;
         Matrix4f matrix4f = var0.peek().getPositionMatrix();
         RenderSystem.enableBlend();
         RenderSystem.setShader(GameRenderer::getPositionTexColorProgram);
         RenderSystem.setShaderTexture(0, var5);
         BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
         float f12 = 0.5F;
         bufferbuilder.vertex(matrix4f, f4, f7, 0.0F).texture(f12, f10).color(1.0F, 1.0F, 1.0F, f11);
         bufferbuilder.vertex(matrix4f, f5, f7, 0.0F).texture(f12, f10).color(1.0F, 1.0F, 1.0F, f11);
         bufferbuilder.vertex(matrix4f, f5, f6, 0.0F).texture(f12, f9).color(1.0F, 1.0F, 1.0F, f11);
         bufferbuilder.vertex(matrix4f, f4, f6, 0.0F).texture(f12, f9).color(1.0F, 1.0F, 1.0F, f11);
         BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
         RenderSystem.disableBlend();
      }
   }

   public static boolean method555(double var0, double var2, double var4, double var6, double var8, double var10) {
      return var0 >= var4 && var0 - var8 <= var4 && var2 >= var6 && var2 - var10 <= var6;
   }

   public static void method556(MatrixStack var0, float var1, float var2, float var3, float var4, int var5) {
      Matrix4f matrix4f = var0.peek().getPositionMatrix();
      int i = ColorUtil.method520(var5, 20);
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      RenderSystem.disableCull();
      RenderSystem.enableBlend();
      BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      float f = var3 / 2.0F;
      float f1 = var4 / 2.0F;
      float f2 = var1 + f;
      float f3 = var2 + f1;
      float f4 = var1 + var3;
      float f5 = var2 + var4;
      bufferbuilder.vertex(matrix4f, f2, f3, 0.0F).color(var5);
      bufferbuilder.vertex(matrix4f, var1, f3, 0.0F).color(i);
      bufferbuilder.vertex(matrix4f, var1, var2, 0.0F).color(i);
      bufferbuilder.vertex(matrix4f, f2, var2, 0.0F).color(i);
      bufferbuilder.vertex(matrix4f, f2, f3, 0.0F).color(var5);
      bufferbuilder.vertex(matrix4f, f2, var2, 0.0F).color(i);
      bufferbuilder.vertex(matrix4f, f4, var2, 0.0F).color(i);
      bufferbuilder.vertex(matrix4f, f4, f3, 0.0F).color(i);
      bufferbuilder.vertex(matrix4f, f2, f3, 0.0F).color(var5);
      bufferbuilder.vertex(matrix4f, var1, f3, 0.0F).color(i);
      bufferbuilder.vertex(matrix4f, var1, f5, 0.0F).color(i);
      bufferbuilder.vertex(matrix4f, f2, f5, 0.0F).color(i);
      bufferbuilder.vertex(matrix4f, f2, f3, 0.0F).color(var5);
      bufferbuilder.vertex(matrix4f, f4, f3, 0.0F).color(i);
      bufferbuilder.vertex(matrix4f, f4, f5, 0.0F).color(i);
      bufferbuilder.vertex(matrix4f, f2, f5, 0.0F).color(i);
      BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
      RenderSystem.disableBlend();
      RenderSystem.enableCull();
   }

   public static void method557(MatrixStack var0, float var1, float var2, float var3, Color var4, int var5) {
      Matrix4f matrix4f = var0.peek().getPositionMatrix();
      RenderSystem.enableBlend();
      RenderSystem.disableCull();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.TRIANGLE_FAN, VertexFormats.POSITION_COLOR);
      bufferbuilder.vertex(matrix4f, var1, var2, 0.0F).color(var4.getRGB());

      for (int i = 0; i <= var5; i++) {
         double d0 = i * (Math.PI * 2) / var5;
         float f = (float)(var1 + Math.cos(d0) * var3);
         float f1 = (float)(var2 + Math.sin(d0) * var3);
         bufferbuilder.vertex(matrix4f, f, f1, 0.0F).color(var4.getRGB());
      }

      BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
      RenderSystem.enableCull();
      RenderSystem.disableBlend();
   }

   public static void method558(MatrixStack var0, float var1, float var2, float var3, float var4, Color var5) {
      float f = var4 / 2.0F;
      method551(var0, var1 + f, var2, var3 - 2.0F * f, var4, var5);
      method557(var0, var1 + f, var2 + f, f, var5, 64);
      method557(var0, var1 + var3 - f, var2 + f, f, var5, 64);
   }

   public static void method559(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, Color var6, int var7) {
      Matrix4f matrix4f = var0.peek().getPositionMatrix();
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);
      float f = Math.min(var5, Math.min(var3, var4) / 2.0F);
      float f1 = var1 + f;
      float f2 = var2 + f;
      float f3 = var1 + var3 - f;
      float f4 = var2 + var4 - f;

      for (int i = 0; i <= var7; i++) {
         double d0 = (-Math.PI / 2) + i * (Math.PI / 2) / var7;
         bufferbuilder.vertex(matrix4f, (float)(f3 + Math.cos(d0) * f), (float)(f2 + Math.sin(d0) * f), 0.0F).color(var6.getRGB());
      }

      for (int j = 0; j <= var7; j++) {
         double d1 = 0.0 + j * (Math.PI / 2) / var7;
         bufferbuilder.vertex(matrix4f, (float)(f3 + Math.cos(d1) * f), (float)(f4 + Math.sin(d1) * f), 0.0F).color(var6.getRGB());
      }

      for (int k = 0; k <= var7; k++) {
         double d2 = (Math.PI / 2) + k * (Math.PI / 2) / var7;
         bufferbuilder.vertex(matrix4f, (float)(f1 + Math.cos(d2) * f), (float)(f4 + Math.sin(d2) * f), 0.0F).color(var6.getRGB());
      }

      for (int l = 0; l <= var7; l++) {
         double d3 = Math.PI + l * (Math.PI / 2) / var7;
         bufferbuilder.vertex(matrix4f, (float)(f1 + Math.cos(d3) * f), (float)(f2 + Math.sin(d3) * f), 0.0F).color(var6.getRGB());
      }

      BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
      RenderSystem.disableBlend();
   }

   public static void method560(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, int var6, float var7, int var8) {
      Matrix4f matrix4f = var0.peek().getPositionMatrix();
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);
      float f1 = Math.min(var5, Math.min(var3, var4) / 2.0F);
      float f2 = var1 + f1;
      float f3 = var2 + f1;
      float f4 = var1 + var3 - f1;
      float f5 = var2 + var4 - f1;
      double d1 = (double)(System.currentTimeMillis() % (long)(1000.0F / Math.max(0.001F, var7))) / (1000.0F / Math.max(0.001F, var7));

      for (int j1 = 0; j1 <= var6; j1++) {
         double d0 = (-Math.PI / 2) + j1 * (Math.PI / 2) / var6;
         float f = (float)((d0 + (Math.PI * 2)) / (Math.PI * 2) + d1) % 1.0F;
         int i1 = Color.HSBtoRGB(f, 1.0F, 1.0F);
         int l = var8 << 24 | i1 & 16777215;
         bufferbuilder.vertex(matrix4f, (float)(f4 + Math.cos(d0) * f1), (float)(f3 + Math.sin(d0) * f1), 0.0F).color(l);
      }

      for (int j5 = 0; j5 <= var6; j5++) {
         double d3 = 0.0 + j5 * (Math.PI / 2) / var6;
         float f8 = (float)((d3 + (Math.PI * 2)) / (Math.PI * 2) + d1) % 1.0F;
         int k4 = Color.HSBtoRGB(f8, 1.0F, 1.0F);
         int l3 = var8 << 24 | k4 & 16777215;
         bufferbuilder.vertex(matrix4f, (float)(f4 + Math.cos(d3) * f1), (float)(f5 + Math.sin(d3) * f1), 0.0F).color(l3);
      }

      for (int k5 = 0; k5 <= var6; k5++) {
         double d4 = (Math.PI / 2) + k5 * (Math.PI / 2) / var6;
         float f9 = (float)((d4 + (Math.PI * 2)) / (Math.PI * 2) + d1) % 1.0F;
         int l4 = Color.HSBtoRGB(f9, 1.0F, 1.0F);
         int i4 = var8 << 24 | l4 & 16777215;
         bufferbuilder.vertex(matrix4f, (float)(f2 + Math.cos(d4) * f1), (float)(f5 + Math.sin(d4) * f1), 0.0F).color(i4);
      }

      for (int l5 = 0; l5 <= var6; l5++) {
         double d5 = Math.PI + l5 * (Math.PI / 2) / var6;
         float f10 = (float)((d5 + (Math.PI * 2)) / (Math.PI * 2) + d1) % 1.0F;
         int i5 = Color.HSBtoRGB(f10, 1.0F, 1.0F);
         int j4 = var8 << 24 | i5 & 16777215;
         bufferbuilder.vertex(matrix4f, (float)(f2 + Math.cos(d5) * f1), (float)(f3 + Math.sin(d5) * f1), 0.0F).color(j4);
      }

      BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
      BufferBuilder bufferbuilder1 = Tessellator.getInstance().begin(DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);
      float f6 = Math.max(0.5F, f1 - 1.2F);

      for (int k = 0; k <= var6; k++) {
         double d2 = (-Math.PI / 2) + k * (Math.PI / 2) / var6;
         float f7 = (float)((d2 + (Math.PI * 2)) / (Math.PI * 2) + d1) % 1.0F;
         int j = Color.HSBtoRGB(f7, 1.0F, 1.0F);
         int i = var8 << 24 | j & 16777215;
         bufferbuilder1.vertex(matrix4f, (float)(f4 + Math.cos(d2) * f6), (float)(f3 + Math.sin(d2) * f6), 0.0F).color(i);
      }

      for (int i3 = 0; i3 <= var6; i3++) {
         double d6 = 0.0 + i3 * (Math.PI / 2) / var6;
         float f11 = (float)((d6 + (Math.PI * 2)) / (Math.PI * 2) + d1) % 1.0F;
         int j2 = Color.HSBtoRGB(f11, 1.0F, 1.0F);
         int k1 = var8 << 24 | j2 & 16777215;
         bufferbuilder1.vertex(matrix4f, (float)(f4 + Math.cos(d6) * f6), (float)(f5 + Math.sin(d6) * f6), 0.0F).color(k1);
      }

      for (int j3 = 0; j3 <= var6; j3++) {
         double d7 = (Math.PI / 2) + j3 * (Math.PI / 2) / var6;
         float f12 = (float)((d7 + (Math.PI * 2)) / (Math.PI * 2) + d1) % 1.0F;
         int k2 = Color.HSBtoRGB(f12, 1.0F, 1.0F);
         int l1 = var8 << 24 | k2 & 16777215;
         bufferbuilder1.vertex(matrix4f, (float)(f2 + Math.cos(d7) * f6), (float)(f5 + Math.sin(d7) * f6), 0.0F).color(l1);
      }

      for (int k3 = 0; k3 <= var6; k3++) {
         double d8 = Math.PI + k3 * (Math.PI / 2) / var6;
         float f13 = (float)((d8 + (Math.PI * 2)) / (Math.PI * 2) + d1) % 1.0F;
         int l2 = Color.HSBtoRGB(f13, 1.0F, 1.0F);
         int i2 = var8 << 24 | l2 & 16777215;
         bufferbuilder1.vertex(matrix4f, (float)(f2 + Math.cos(d8) * f6), (float)(f3 + Math.sin(d8) * f6), 0.0F).color(i2);
      }

      BufferRenderer.drawWithGlobalProgram(bufferbuilder1.end());
      RenderSystem.disableBlend();
   }

   public static void method561(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, Color var6) {
      if (var5 <= 0.0F) {
         method551(var0, var1, var2, var3, var4, var6);
      } else {
         float f = Math.min(var5, Math.min(var3, var4) / 2.0F);
         method551(var0, var1 + f, var2, var3 - 2.0F * f, var4, var6);
         method551(var0, var1, var2 + f, f, var4 - 2.0F * f, var6);
         method551(var0, var1 + var3 - f, var2 + f, f, var4 - 2.0F * f, var6);
         Matrix4f matrix4f = var0.peek().getPositionMatrix();
         RenderSystem.enableBlend();
         RenderSystem.disableCull();
         RenderSystem.setShader(GameRenderer::getPositionColorProgram);
         byte b0 = 48;
         float f1 = var1 + f;
         float f2 = var2 + f;
         BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.TRIANGLE_FAN, VertexFormats.POSITION_COLOR);
         bufferbuilder.vertex(matrix4f, f1, f2, 0.0F).color(var6.getRGB());

         for (int i = 0; i <= b0; i++) {
            double d0 = Math.PI + i * (Math.PI / 2) / b0;
            bufferbuilder.vertex(matrix4f, (float)(f1 + Math.cos(d0) * f), (float)(f2 + Math.sin(d0) * f), 0.0F).color(var6.getRGB());
         }

         BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
         f1 = var1 + var3 - f;
         f2 = var2 + f;
         bufferbuilder = Tessellator.getInstance().begin(DrawMode.TRIANGLE_FAN, VertexFormats.POSITION_COLOR);
         bufferbuilder.vertex(matrix4f, f1, f2, 0.0F).color(var6.getRGB());

         for (int j = 0; j <= b0; j++) {
            double d1 = (Math.PI * 3.0 / 2.0) + j * (Math.PI / 2) / b0;
            bufferbuilder.vertex(matrix4f, (float)(f1 + Math.cos(d1) * f), (float)(f2 + Math.sin(d1) * f), 0.0F).color(var6.getRGB());
         }

         BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
         f1 = var1 + var3 - f;
         f2 = var2 + var4 - f;
         bufferbuilder = Tessellator.getInstance().begin(DrawMode.TRIANGLE_FAN, VertexFormats.POSITION_COLOR);
         bufferbuilder.vertex(matrix4f, f1, f2, 0.0F).color(var6.getRGB());

         for (int k = 0; k <= b0; k++) {
            double d2 = 0.0 + k * (Math.PI / 2) / b0;
            bufferbuilder.vertex(matrix4f, (float)(f1 + Math.cos(d2) * f), (float)(f2 + Math.sin(d2) * f), 0.0F).color(var6.getRGB());
         }

         BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
         f1 = var1 + f;
         f2 = var2 + var4 - f;
         bufferbuilder = Tessellator.getInstance().begin(DrawMode.TRIANGLE_FAN, VertexFormats.POSITION_COLOR);
         bufferbuilder.vertex(matrix4f, f1, f2, 0.0F).color(var6.getRGB());

         for (int l = 0; l <= b0; l++) {
            double d3 = (Math.PI / 2) + l * (Math.PI / 2) / b0;
            bufferbuilder.vertex(matrix4f, (float)(f1 + Math.cos(d3) * f), (float)(f2 + Math.sin(d3) * f), 0.0F).color(var6.getRGB());
         }

         BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
         RenderSystem.enableCull();
         RenderSystem.disableBlend();
      }
   }

   public static void method562(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, Color var6) {
      if (!(var3 <= 0.0F) && !(var4 <= 0.0F)) {
         if (var5 <= 0.0F) {
            method551(var0, var1, var2, var3, var4, var6);
         } else {
            float f = Math.min(var5, Math.min(var3, var4) / 2.0F);
            int i = Math.max(0, Math.min(255, (int)Math.round(var6.getRed() * 0.85)));
            int j = Math.max(0, Math.min(255, (int)Math.round(var6.getGreen() * 0.85)));
            int k = Math.max(0, Math.min(255, (int)Math.round(var6.getBlue() * 0.85)));
            method557(var0, var1 + var3 - f, var2 + var4 / 2.0F, f, new Color(i, j, k, var6.getAlpha()), 64);
            method551(var0, var1, var2, var3 - f, var4, var6);
            if (var4 > 2.0F * f) {
               method551(var0, var1 + var3 - f, var2 + f, f, var4 - 2.0F * f, var6);
            }

            Matrix4f matrix4f = var0.peek().getPositionMatrix();
            RenderSystem.enableBlend();
            RenderSystem.disableCull();
            RenderSystem.setShader(GameRenderer::getPositionColorProgram);
            byte b0 = 48;
            float f1 = var1 + var3 - f;
            float f2 = var2 + f;
            BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.TRIANGLE_FAN, VertexFormats.POSITION_COLOR);
            bufferbuilder.vertex(matrix4f, f1, f2, 0.0F).color(var6.getRGB());

            for (int l = 0; l <= b0; l++) {
               double d0 = (Math.PI * 3.0 / 2.0) + l * (Math.PI / 2) / b0;
               bufferbuilder.vertex(matrix4f, (float)(f1 + Math.cos(d0) * f), (float)(f2 + Math.sin(d0) * f), 0.0F).color(var6.getRGB());
            }

            BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
            f1 = var1 + var3 - f;
            f2 = var2 + var4 - f;
            bufferbuilder = Tessellator.getInstance().begin(DrawMode.TRIANGLE_FAN, VertexFormats.POSITION_COLOR);
            bufferbuilder.vertex(matrix4f, f1, f2, 0.0F).color(var6.getRGB());

            for (int i1 = 0; i1 <= b0; i1++) {
               double d1 = 0.0 + i1 * (Math.PI / 2) / b0;
               bufferbuilder.vertex(matrix4f, (float)(f1 + Math.cos(d1) * f), (float)(f2 + Math.sin(d1) * f), 0.0F).color(var6.getRGB());
            }

            BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
         }
      }
   }

   public static void method563(MatrixStack var0, float var1, float var2, float var3, float var4, float var5) {
   }
}
