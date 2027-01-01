package dev.asahikawa.recovered;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Util;
import org.joml.Matrix4f;
import org.slf4j.LoggerFactory;

public final class IntroFrames implements AutoCloseable {
   private static final int field_6Xgs9 = 132;
   private NativeImageBackedTexture M7Ge5QX;
   private CompletableFuture<NativeImage> TpANe;
   private int field_1kO3F4664 = -1;
   private long ZDDUh18e;
   private boolean Zgbjs6z;

   private static NativeImage method914(int var0) {
      int i = var0;
      String s = "/assets/frog/intro/" + i + ".png";

      try (InputStream inputstream = IntroFrames.class.getResourceAsStream(s)) {
         if (inputstream == null) {
            String s1 = s;
            throw new IOException("Missing " + s1);
         } else {
            return NativeImage.read(inputstream);
         }
      } catch (IOException ioexception) {
         throw new IllegalStateException(s, ioexception);
      }
   }

   private void method915() {
      if (this.TpANe != null) {
         if (!this.TpANe.isDone()) {
            return;
         }

         CompletableFuture completablefuture = this.TpANe;
         this.TpANe = null;
         NativeImage nativeimage = (NativeImage)completablefuture.join();
         if (this.M7Ge5QX == null) {
            this.M7Ge5QX = new NativeImageBackedTexture(nativeimage);
            this.ZDDUh18e = System.nanoTime();
         } else {
            this.M7Ge5QX.setImage(nativeimage);
            this.M7Ge5QX.upload();
         }

         this.M7Ge5QX.setFilter(true, false);
      }

      if (this.field_1kO3F4664 != 132) {
         int i = this.ZDDUh18e == 0L ? 0 : (int)Math.min(132L, (System.nanoTime() - this.ZDDUh18e) * 120L / 1000000000L + 1L);
         if (i > this.field_1kO3F4664) {
            this.field_1kO3F4664 = i;
            this.TpANe = CompletableFuture.supplyAsync(() -> method914(i), Util.getMainWorkerExecutor());
         }
      }
   }

   public void draw(DrawContext var1) {
      if (!this.Zgbjs6z) {
         try {
            this.method915();
         } catch (RuntimeException runtimeexception) {
            this.Zgbjs6z = true;
            this.close();
            LoggerFactory.getLogger(IntroFrames.class).warn("Cannot load Vertex intro", runtimeexception);
            return;
         }

         if (this.M7Ge5QX != null) {
            int i = var1.getScaledWindowWidth();
            int j = var1.getScaledWindowHeight();
            float f = Math.min(i / 3840.0F, j / 2160.0F);
            float f1 = i * 0.5F - 1024.0F * f;
            float f2 = i * 0.5F + 1024.0F * f;
            float f3 = j * 0.5F - 312.0F * f;
            float f4 = j * 0.5F + 552.0F * f;
            int k = RenderSystem.getShaderTexture(0);
            ShaderProgram shaderprogram = RenderSystem.getShader();

            try {
               RenderSystem.setShaderTexture(0, this.M7Ge5QX.getGlId());
               RenderSystem.setShader(GameRenderer::getPositionTexProgram);
               Matrix4f matrix4f = var1.getMatrices().peek().getPositionMatrix();
               BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE);
               bufferbuilder.vertex(matrix4f, f1, f3, 0.0F).texture(0.0F, 0.0F);
               bufferbuilder.vertex(matrix4f, f1, f4, 0.0F).texture(0.0F, 1.0F);
               bufferbuilder.vertex(matrix4f, f2, f4, 0.0F).texture(1.0F, 1.0F);
               bufferbuilder.vertex(matrix4f, f2, f3, 0.0F).texture(1.0F, 0.0F);
               BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
            } finally {
               RenderSystem.setShaderTexture(0, k);
               RenderSystem.setShader(() -> shaderprogram);
            }
         }
      }
   }

   @Override
   public void close() {
      if (this.TpANe != null) {
         this.TpANe.thenAccept(NativeImage::close);
         this.TpANe = null;
      }

      if (this.M7Ge5QX != null) {
         this.M7Ge5QX.close();
         this.M7Ge5QX = null;
      }
   }
}
