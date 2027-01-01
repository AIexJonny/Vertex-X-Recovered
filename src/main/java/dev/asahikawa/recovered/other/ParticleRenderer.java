package dev.asahikawa.recovered.other;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayDeque;
import java.util.Random;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public final class ParticleRenderer {
   private static final ParticleRenderer.Particle[] khDxxlcB = new ParticleRenderer.Particle[84];
   private static final float zlYKe = 128.0F;
   private static final float[] field_30LbWx6 = new float[]{48.0F, 33.0F, 22.0F, 14.0F, 8.0F, 4.5F};
   private static final float[] kC6UVi = new float[]{0.0F, 0.0F, 0.28F, 0.53F, 0.88F, 1.0F};
   private static final float[] a9lFQJqU = new float[]{0.12F, 0.25F, 0.48F, 0.75F, 0.92F, 1.0F};
   private static final float[] XL4q3l = new float[21];
   private final ArrayDeque<ParticleRenderer.Burst> field_92Uc = new ArrayDeque<>();

   public void method923(Vec3d var1, boolean var2, boolean var3) {
      if (this.field_92Uc.size() >= 16) {
         this.field_92Uc.removeFirst();
      }

      this.field_92Uc.addLast(new ParticleRenderer.Burst(var1, System.nanoTime(), var2, var3));
   }

   public boolean method924() {
      return this.field_92Uc.isEmpty();
   }

   public void method847() {
      this.field_92Uc.clear();
   }

   public void method925(MatrixStack var1, Camera var2, int var3, int var4) {
      long i = System.nanoTime();

      while (!this.field_92Uc.isEmpty() && i - this.field_92Uc.peekFirst().start >= 1000000000L) {
         this.field_92Uc.removeFirst();
      }

      if (!this.field_92Uc.isEmpty()) {
         Vec3d vec3d = var2.getPos();
         BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);

         for (ParticleRenderer.Burst particlerenderer$burst : this.field_92Uc) {
            float f = (float)(i - particlerenderer$burst.start) * 1.0E-9F;
            Vec3d vec3d1 = particlerenderer$burst.pos.subtract(vec3d);
            Matrix4f matrix4f = new Matrix4f(var1.peek().getPositionMatrix()).translate((float)vec3d1.x, (float)vec3d1.y, (float)vec3d1.z);
            Matrix4f matrix4f1 = new Matrix4f(matrix4f).translate(0.0F, 0.018F, 0.0F).rotateX((float) (Math.PI / 2));
            if (particlerenderer$burst.ray && var3 >>> 24 != 0) {
               Matrix4f matrix4f2 = new Matrix4f(matrix4f).rotateY((float)Math.atan2(-vec3d1.x, -vec3d1.z));
               method926(bufferbuilder, matrix4f2, matrix4f1, var3, f);
            }

            if (particlerenderer$burst.drift && var4 >>> 24 != 0) {
               method927(bufferbuilder, matrix4f, matrix4f1, var2, var4, f);
            }
         }

         BuiltBuffer builtbuffer = bufferbuilder.endNullable();
         if (builtbuffer != null) {
            ShaderProgram shaderprogram = RenderSystem.getShader();
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(false);
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableCull();

            try {
               RenderSystem.setShader(GameRenderer::getPositionColorProgram);
               BufferRenderer.drawWithGlobalProgram(builtbuffer);
            } finally {
               RenderSystem.setShader(() -> shaderprogram);
               RenderSystem.enableCull();
               RenderSystem.disableBlend();
               RenderSystem.depthMask(true);
            }
         }
      }
   }

   private static void method926(BufferBuilder var0, Matrix4f var1, Matrix4f var2, int var3, float var4) {
      float f = method493(var4 * 14.0F) * method493((1.0F - var4) * 1.85F);
      float f1 = 128.0F * (1.0F - 0.8913044F * (float)Math.pow(var4, 3.2));
      float f2 = (0.82F + 0.28F * (float)Math.exp(-6.0F * var4)) * (1.0F - 0.4F * var4 * var4) / 65.0F;
      float f7 = 0.9F * f;
      int i1 = var3;
      float f6 = 1.78F;
      float f5 = 1.78F;
      float f4 = 0.0F;
      Matrix4f matrix4f = var2;
      BufferBuilder bufferbuilder = var0;
      method928(bufferbuilder, matrix4f, (long)Float.floatToRawIntBits(f4) << 32 | Float.floatToRawIntBits(f5) & 4294967295L, f6, i1, f7);
      int k3 = method931(var3, 0.76F);
      float f11 = f;
      int j1 = k3;
      float f10 = 0.94F;
      float f9 = 0.94F;
      float f8 = 0.0F;
      Matrix4f matrix4f1 = var2;
      BufferBuilder bufferbuilder1 = var0;
      method928(bufferbuilder1, matrix4f1, (long)Float.floatToRawIntBits(f8) << 32 | Float.floatToRawIntBits(f9) & 4294967295L, f10, j1, f11);
      float f29 = f1 / 2.0F;
      float f31 = f1 / 2.0F;
      float f15 = 0.68F * f;
      int k1 = var3;
      float f14 = f31;
      float f13 = 1.08F;
      float f12 = f29;
      Matrix4f matrix4f2 = var1;
      BufferBuilder bufferbuilder2 = var0;
      method928(bufferbuilder2, matrix4f2, (long)Float.floatToRawIntBits(f12) << 32 | Float.floatToRawIntBits(f13) & 4294967295L, f14, k1, f15);

      for (int i = 0; i < field_30LbWx6.length; i++) {
         float f3 = field_30LbWx6[i] * f2;
         int j = method931(var3, kC6UVi[i]);
         int k = method930(j, f * a9lFQJqU[i]);
         int l = method930(j, f * a9lFQJqU[i] * 0.61F);
         f31 = f1 * 0.18F;
         int i2 = k;
         int l1 = k;
         float f18 = f31;
         float f17 = 0.0F;
         float f16 = f3;
         Matrix4f matrix4f3 = var1;
         BufferBuilder bufferbuilder3 = var0;
         method929(
            bufferbuilder3,
            matrix4f3,
            (long)Float.floatToRawIntBits(f16) << 32 | Float.floatToRawIntBits(f17) & 4294967295L,
            f18,
            (long)l1 << 32 | i2 & 4294967295L
         );
         float f30 = f1 * 0.18F;
         f31 = f1 * 0.67F;
         int k2 = l;
         int j2 = k;
         float f21 = f31;
         float f20 = f30;
         float f19 = f3;
         Matrix4f matrix4f4 = var1;
         BufferBuilder bufferbuilder4 = var0;
         method929(
            bufferbuilder4,
            matrix4f4,
            (long)Float.floatToRawIntBits(f19) << 32 | Float.floatToRawIntBits(f20) & 4294967295L,
            f21,
            (long)j2 << 32 | k2 & 4294967295L
         );
         f30 = f1 * 0.67F;
         int i3 = j & 16777215;
         int l2 = l;
         float f24 = f1;
         float f23 = f30;
         float f22 = f3;
         Matrix4f matrix4f5 = var1;
         BufferBuilder bufferbuilder5 = var0;
         method929(
            bufferbuilder5,
            matrix4f5,
            (long)Float.floatToRawIntBits(f22) << 32 | Float.floatToRawIntBits(f23) & 4294967295L,
            f24,
            (long)l2 << 32 | i3 & 4294967295L
         );
      }

      k3 = method931(var3, 0.95F);
      float f28 = 0.91F * f;
      int j3 = k3;
      float f27 = 0.37F;
      float f26 = 0.46F;
      float f25 = 0.03F;
      Matrix4f matrix4f6 = var1;
      BufferBuilder bufferbuilder6 = var0;
      method928(bufferbuilder6, matrix4f6, (long)Float.floatToRawIntBits(f25) << 32 | Float.floatToRawIntBits(f26) & 4294967295L, f27, j3, f28);
   }

   private static void method927(BufferBuilder var0, Matrix4f var1, Matrix4f var2, Camera var3, int var4, float var5) {
      float f = method493(var5 * 16.0F) * method493((1.0F - var5) * 2.65F);
      float f9 = 0.98F * f;
      int i1 = var4;
      float f8 = 0.98F;
      float f7 = 0.98F;
      float f6 = 0.0F;
      Matrix4f matrix4f1 = var2;
      BufferBuilder bufferbuilder = var0;
      method928(bufferbuilder, matrix4f1, (long)Float.floatToRawIntBits(f6) << 32 | Float.floatToRawIntBits(f7) & 4294967295L, f8, i1, f9);
      Matrix4f matrix4f = new Matrix4f(var1).translate(0.0F, 0.32F + 0.65F * var5 * (2.0F - var5), 0.0F).rotate(var3.getRotation());
      float f13 = 0.66F * f;
      int j1 = var4;
      float f12 = 0.98F;
      float f11 = 0.94F;
      float f10 = 0.0F;
      Matrix4f matrix4f2 = matrix4f;
      BufferBuilder bufferbuilder1 = var0;
      method928(bufferbuilder1, matrix4f2, (long)Float.floatToRawIntBits(f10) << 32 | Float.floatToRawIntBits(f11) & 4294967295L, f12, j1, f13);
      int i = method931(var4, 0.48F);
      int j = method931(var4, 0.94F);

      for (int k = 0; k < khDxxlcB.length; k++) {
         ParticleRenderer.Particle particlerenderer$particle = khDxxlcB[k];
         if (!(var5 <= particlerenderer$particle.delay)) {
            float f1 = method493((var5 - particlerenderer$particle.delay) / (1.0F - particlerenderer$particle.delay));
            float f2 = 1.0F - (float)Math.pow(1.0F - f1, 1.65);
            matrix4f.set(var1)
               .translate(particlerenderer$particle.x * f2, particlerenderer$particle.y * f2, particlerenderer$particle.z * f2)
               .rotate(var3.getRotation());
            float f3 = f * method493(f1 * 17.0F);
            float f4 = particlerenderer$particle.size * 1.85F;
            float f17 = 0.94F * f3;
            int k1 = var4;
            float f16 = f4;
            float f15 = f4;
            float f14 = 0.0F;
            Matrix4f matrix4f3 = matrix4f;
            BufferBuilder bufferbuilder2 = var0;
            method928(bufferbuilder2, matrix4f3, (long)Float.floatToRawIntBits(f14) << 32 | Float.floatToRawIntBits(f15) & 4294967295L, f16, k1, f17);
            float f21 = f3;
            int l1 = i;
            float f20 = particlerenderer$particle.size;
            float f19 = particlerenderer$particle.size;
            float f18 = 0.0F;
            Matrix4f matrix4f4 = matrix4f;
            BufferBuilder bufferbuilder3 = var0;
            method928(bufferbuilder3, matrix4f4, (long)Float.floatToRawIntBits(f18) << 32 | Float.floatToRawIntBits(f19) & 4294967295L, f20, l1, f21);
            int k2;
            if (k % 3 == 0) {
               k2 = i;
            } else {
               k2 = j;
            }

            int l = method930(k2, f3);
            float f5 = particlerenderer$particle.size / 2.0F;
            float f25 = -f5;
            int j2 = l;
            int i2 = l;
            float f24 = f5;
            float f23 = f25;
            float f22 = f5;
            Matrix4f matrix4f5 = matrix4f;
            BufferBuilder bufferbuilder4 = var0;
            method929(
               bufferbuilder4,
               matrix4f5,
               (long)Float.floatToRawIntBits(f22) << 32 | Float.floatToRawIntBits(f23) & 4294967295L,
               f24,
               (long)i2 << 32 | j2 & 4294967295L
            );
         }
      }
   }

   private static void method928(BufferBuilder var0, Matrix4f var1, long var2, float var4, int var5, float var6) {
      float f1 = Float.intBitsToFloat((int)(var2 >> 32));
      float var3 = Float.intBitsToFloat((int)var2);
      float f = f1;
      int i = method930(var5, var6);
      int j = var5 & 16777215;

      for (byte b0 = 0; b0 < 16; b0 += 2) {
         var0.vertex(var1, 0.0F, f, 0.0F).color(i);

         for (int k = b0; k <= b0 + 2; k++) {
            var0.vertex(var1, var3 * XL4q3l[k + 4], f + var4 * XL4q3l[k], 0.0F).color(j);
         }
      }
   }

   private static void method929(BufferBuilder var0, Matrix4f var1, long var2, float var4, long var5) {
      float f1 = Float.intBitsToFloat((int)(var2 >> 32));
      float var3 = Float.intBitsToFloat((int)var2);
      float f = f1;
      int j = (int)(var5 >> 32);
      int var6 = (int)var5;
      int i = j;
      var0.vertex(var1, -f, var3, 0.0F).color(i);
      var0.vertex(var1, f, var3, 0.0F).color(i);
      var0.vertex(var1, f, var4, 0.0F).color(var6);
      var0.vertex(var1, -f, var4, 0.0F).color(var6);
   }

   private static float method493(float var0) {
      return Math.max(0.0F, Math.min(1.0F, var0));
   }

   private static int method930(int var0, float var1) {
      return var0 & 16777215 | Math.round((var0 >>> 24) * method493(var1)) << 24;
   }

   private static int method931(int var0, float var1) {
      int i = var0 & 0xFF000000;

      for (byte b0 = 0; b0 <= 16; b0 += 8) {
         int j = var0 >>> b0 & 0xFF;
         i |= Math.round(j + (255 - j) * var1) << b0;
      }

      return i;
   }

   static {
      for (int i = 0; i < XL4q3l.length; i++) {
         XL4q3l[i] = (float)Math.sin(i * Math.PI / 8.0);
      }

      Random random = new Random(44L);

      for (int j = 0; j < khDxxlcB.length; j++) {
         double d0 = random.nextDouble() * Math.PI * 2.0;
         float f = (float)Math.sqrt(random.nextDouble());
         float f1 = (float)(2.6 + random.nextDouble() * 3.2) / 65.0F;
         float f2 = f1 * 1.85F;
         f = Math.min(f, 1.0F - f2);
         float f3 = Math.min((float)(12.0 + 118.0 * random.nextDouble()) / 65.0F, 2.0F - f2);
         khDxxlcB[j] = new ParticleRenderer.Particle((float)Math.cos(d0) * f, f3, (float)Math.sin(d0) * f, f1, 0.14F * (float)random.nextDouble());
      }
   }

   private record Burst(Vec3d pos, long start, boolean ray, boolean drift) {
   }

   private record Particle(float x, float y, float z, float size, float delay) {
   }
}
