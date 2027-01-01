package dev.asahikawa.recovered;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.joml.Matrix4f;
import org.ladysnake.satin.api.managed.ManagedCoreShader;
import org.ladysnake.satin.api.managed.ShaderEffectManager;
import org.lwjgl.opengl.GL11;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.LoggerFactory;

public final class AuroraFrames implements ClientAccess {
   private static ManagedCoreShader yuQpb1la4;
   private static final int dSQ3Xl = 120;
   private static final int J988 = 3072;
   private static final int R4wQ8 = 1024;
   private static final long XPTVwZC3W = 83333333L;
   private static final int[] u0WOX = new int[2];
   private static CompletableFuture<ByteBuffer> sC4fs6;
   private static int FH98W8Q;
   private static int A59iP4;
   private static long Syz27IOQ;
   private static long C0p9n0;
   private static float Sz6PXQhqP;
   private static float SDKh7m9en;
   private static float cP5XEn;
   private static boolean QWKpW92;

   private AuroraFrames() {
   }

   public static void HS084() {
      if (yuQpb1la4 == null) {
         yuQpb1la4 = ShaderEffectManager.getInstance().manageCoreShader(Identifier.of("aurora_video"), VertexFormats.POSITION_TEXTURE);
      }
   }

   private static ByteBuffer method523(int var0) {
      int i = var0;
      String s = "/assets/frog/aurora/" + i + ".jpg";

      try (InputStream inputstream = AuroraFrames.class.getResourceAsStream(s)) {
         if (inputstream == null) {
            String s1 = s;
            throw new IOException("Missing " + s1);
         }

         byte[] abyte = inputstream.readAllBytes();
         ByteBuffer bytebuffer = MemoryUtil.memAlloc(abyte.length);

         try {
            bytebuffer.put(abyte).flip();
            int[] aint = new int[1];
            int[] aint1 = new int[1];
            ByteBuffer bytebuffer1 = STBImage.stbi_load_from_memory(bytebuffer, aint, aint1, new int[1], 4);
            if (bytebuffer1 == null) {
               throw new IOException(STBImage.stbi_failure_reason());
            } else if (aint[0] != 3072 || aint1[0] != 1024) {
               STBImage.stbi_image_free(bytebuffer1);
               String s2 = s;
               throw new IOException("Unexpected dimensions for " + s2);
            } else {
               return bytebuffer1;
            }
         } finally {
            MemoryUtil.memFree(bytebuffer);
         }
      } catch (IOException ioexception) {
         throw new IllegalStateException(s, ioexception);
      }
   }

   private static void method524(int var0, ByteBuffer var1) {
      int i = GL11.glGetInteger(32873);
      int j = GL11.glGetInteger(3314);
      int k = GL11.glGetInteger(3316);
      int l = GL11.glGetInteger(3315);

      try {
         GL11.glPixelStorei(3314, 0);
         GL11.glPixelStorei(3316, 0);
         GL11.glPixelStorei(3315, 0);
         if (u0WOX[var0] == 0) {
            u0WOX[var0] = GlStateManager._genTexture();
            GlStateManager._bindTexture(u0WOX[var0]);
            GL11.glTexParameteri(3553, 10241, 9729);
            GL11.glTexParameteri(3553, 10240, 9729);
            GL11.glTexParameteri(3553, 10243, 33071);
            GL11.glTexImage2D(3553, 0, 32856, 3072, 1024, 0, 6408, 5121, var1);
         } else {
            GlStateManager._bindTexture(u0WOX[var0]);
            GL11.glTexSubImage2D(3553, 0, 0, 0, 3072, 1024, 6408, 5121, var1);
         }
      } finally {
         GL11.glPixelStorei(3314, j);
         GL11.glPixelStorei(3316, k);
         GL11.glPixelStorei(3315, l);
         GlStateManager._bindTexture(i);
         STBImage.stbi_image_free(var1);
      }
   }

   public static void method525() {
      if (sC4fs6 == null && u0WOX[0] == 0 && !QWKpW92) {
         sC4fs6 = CompletableFuture.supplyAsync(() -> method523(0), Util.getIoWorkerExecutor());
      }
   }

   private static void method526(long var0) {
      if (sC4fs6 != null && sC4fs6.isDone() && (Syz27IOQ == 0L || var0 - Syz27IOQ >= 83333333L)) {
         CompletableFuture completablefuture = sC4fs6;
         sC4fs6 = null;
         if (Syz27IOQ != 0L) {
            FH98W8Q = FH98W8Q ^ 1;
         }

         method524(A59iP4 % 2, (ByteBuffer)completablefuture.join());
         if (A59iP4 != 0 || u0WOX[1] != 0) {
            Syz27IOQ = Syz27IOQ == 0L ? var0 : Math.max(Syz27IOQ + 83333333L, var0 - 41666666L);
         }

         A59iP4 = (A59iP4 + 1) % 120;
      }

      if (sC4fs6 == null) {
         int i = A59iP4;
         sC4fs6 = CompletableFuture.supplyAsync(() -> method523(i), Util.getMainWorkerExecutor());
      }
   }

   public static void method527(DrawContext var0, int var1, int var2, int var3, int var4) {
      if (var3 > 0 && var4 > 0) {
         long i = System.nanoTime();
         if (!QWKpW92) {
            try {
               method526(i);
            } catch (RuntimeException runtimeexception) {
               LoggerFactory.getLogger(AuroraFrames.class).warn("Cannot play menu background", runtimeexception);
               method528();
               QWKpW92 = true;
            }
         }

         ShaderProgram shaderprogram = yuQpb1la4 == null ? null : yuQpb1la4.getProgram();
         if (u0WOX[0] != 0 && shaderprogram != null) {
            float f = C0p9n0 == 0L ? 0.0F : Math.min(0.1F, (float)(i - C0p9n0) * 1.0E-9F);
            float f1 = C0p9n0 == 0L ? 1.0F : 1.0F - (float)Math.exp(-24.0F * f);
            C0p9n0 = i;
            Sz6PXQhqP = Sz6PXQhqP + (Math.clamp((float)var1 / var3, 0.0F, 1.0F) - 0.5F - Sz6PXQhqP) * f1;
            SDKh7m9en = SDKh7m9en + (0.5F - Math.clamp((float)var2 / var4, 0.0F, 1.0F) - SDKh7m9en) * f1;
            cP5XEn = (cP5XEn + f * 0.05236F) % (float) (Math.PI * 2);
            float f2 = (float)var3 / var4;
            float f3 = Syz27IOQ == 0L ? 0.0F : Math.min(1.0F, (float)(i - Syz27IOQ) / 8.3333336E7F);
            var0.draw();
            int j = RenderSystem.getShaderTexture(0);
            int k = RenderSystem.getShaderTexture(1);
            ShaderProgram shaderprogram1 = RenderSystem.getShader();

            try {
               RenderSystem.setShaderTexture(0, u0WOX[FH98W8Q]);
               RenderSystem.setShaderTexture(1, Syz27IOQ == 0L ? u0WOX[FH98W8Q] : u0WOX[FH98W8Q ^ 1]);
               RenderSystem.setShader(() -> shaderprogram);
               shaderprogram.getUniformOrDefault("View").set(f2, Sz6PXQhqP * f2 + 0.2F * (float)Math.sin(cP5XEn), SDKh7m9en, f3);
               Matrix4f matrix4f = var0.getMatrices().peek().getPositionMatrix();
               BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE);
               bufferbuilder.vertex(matrix4f, 0.0F, 0.0F, 0.0F).texture(0.0F, 1.0F);
               bufferbuilder.vertex(matrix4f, 0.0F, var4, 0.0F).texture(0.0F, 0.0F);
               bufferbuilder.vertex(matrix4f, var3, var4, 0.0F).texture(1.0F, 0.0F);
               bufferbuilder.vertex(matrix4f, var3, 0.0F, 0.0F).texture(1.0F, 1.0F);
               BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
            } finally {
               RenderSystem.setShaderTexture(0, j);
               RenderSystem.setShaderTexture(1, k);
               RenderSystem.setShader(() -> shaderprogram1);
            }
         } else {
            var0.fillGradient(0, 0, var3, var4, -16447729, -16115176);
         }
      }
   }

   public static void method528() {
      if (sC4fs6 != null) {
         sC4fs6.thenAccept(STBImage::stbi_image_free);
         sC4fs6 = null;
      }

      for (int i = 0; i < 2; i++) {
         if (u0WOX[i] != 0) {
            GlStateManager._deleteTexture(u0WOX[i]);
         }

         u0WOX[i] = 0;
      }

      A59iP4 = 0;
      FH98W8Q = 0;
      Syz27IOQ = 0L;
      C0p9n0 = 0L;
      QWKpW92 = false;
   }
}
