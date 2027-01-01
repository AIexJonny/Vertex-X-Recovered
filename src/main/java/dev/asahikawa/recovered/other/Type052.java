package dev.asahikawa.recovered.other;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.IOException;
import java.io.InputStream;
import java.lang.System.Logger.Level;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.lwjgl.opengl.GL32C;
import org.lwjgl.system.MemoryStack;

public final class Type052 {
   private static final long field_8i03A4b = 250000000L;
   private final Matrix4f dE20K3 = new Matrix4f();
   private final Matrix4f field_5G6t = new Matrix4f();
   private final Matrix4f field_11r6g = new Matrix4f();
   private final Matrix4f oxF9Of = new Matrix4f();
   private Vec3d gTXMV27L;
   private long field_0R36c;
   private int Gf91KV0;
   private int field_9Q559;
   private int S58ByQ1y5;
   private int field_6jbFvb5;
   private int g4ZC1Vj;
   private int veEJw;
   private int ey2Kl7;
   private int field_7z42;
   private int oj106xD;
   private int xbaYp1sNT;
   private int N7j95Pdb;
   private int pZOT2;
   private int K1Q9;
   private boolean field_6435;
   private boolean field_5Z2Su5f;
   private final Type052.HandPose Btf1988zK = new Type052.HandPose();
   private final Type052.HandPose field_6vRx = new Type052.HandPose();
   private int DZRpuGNj;
   private int field_0c0Xe;
   private int field_34O6;
   private int r1e38O;
   private int bOgKOddR;
   private int jz4pRhtt9;
   private int uFOnvCtx;
   private int field_4314;
   private int field_63ca;
   private int Xby1q7a2;
   private int HP42HWp;
   private int N575;
   private long field_0adj06t;
   private boolean field_02Ms4tDWj;
   private boolean field_8Bdz;

   public void lTCAr(boolean var1) {
      this.field_6435 = var1;
   }

   public void method1248() {
      this.gTXMV27L = null;
      this.method1249();
   }

   public void method1249() {
      this.field_02Ms4tDWj = this.field_8Bdz = false;
      this.Btf1988zK.s966a = this.field_6vRx.s966a = null;
   }

   public boolean method1250() {
      return this.field_02Ms4tDWj;
   }

   public void method1251(Framebuffer var1) {
      this.field_02Ms4tDWj = false;
      if (!this.field_5Z2Su5f
         && var1 != null
         && var1.textureWidth > 0
         && var1.textureHeight > 0
         && var1.getColorAttachment() > 0
         && var1.getDepthAttachment() > 0) {
         int i = GL32C.glGetInteger(36010);
         int j = GL32C.glGetInteger(32873);

         try {
            GL32C.glBindFramebuffer(36008, var1.fbo);
            if (this.DZRpuGNj == 0) {
               this.DZRpuGNj = GL32C.glGenTextures();
            }

            GL32C.glBindTexture(3553, this.DZRpuGNj);
            if (this.field_0c0Xe != var1.textureWidth || this.field_34O6 != var1.textureHeight) {
               this.method1249();
               this.field_0c0Xe = var1.textureWidth;
               this.field_34O6 = var1.textureHeight;
               int l = this.field_34O6;
               int k = this.field_0c0Xe;
               method74((long)k << 32 | l & 4294967295L);
            }

            GL32C.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, this.field_0c0Xe, this.field_34O6);
            this.Btf1988zK.field_0M53QiOE = this.field_6vRx.field_0M53QiOE = null;
            this.field_02Ms4tDWj = true;
         } finally {
            GL32C.glBindTexture(3553, j);
            GL32C.glBindFramebuffer(36008, i);
         }
      }
   }

   public void method1252(boolean var1, Matrix4fc var2, Matrix4fc var3, Matrix4fc var4, Object var5) {
      Type052.HandPose type052$handpose1;
      if (var1) {
         type052$handpose1 = this.Btf1988zK;
      } else {
         type052$handpose1 = this.field_6vRx;
      }

      Type052.HandPose type052$handpose = type052$handpose1;
      if (this.field_02Ms4tDWj && type052$handpose.field_0M53QiOE == null) {
         type052$handpose.x0cH.set(var2).mul(var3).mul(var4);
         if (type052$handpose.x0cH.isFinite()) {
            type052$handpose.field_0M53QiOE = var5;
         }
      }
   }

   public void method1253(Framebuffer var1, float var2, long var3) {
      if (this.field_02Ms4tDWj) {
         this.field_02Ms4tDWj = false;
         if (!(var2 <= 0.0F) && var1 != null && this.field_0c0Xe == var1.textureWidth && this.field_34O6 == var1.textureHeight) {
            long i = var3 - this.field_0adj06t;
            boolean flag = i > 0L && i <= 250000000L;
            this.field_0adj06t = var3;
            this.field_8Bdz = true;
            boolean flag1 = this.Btf1988zK.method773(flag);
            boolean flag2 = this.field_6vRx.method773(flag);
            if (flag1 || flag2) {
               float f;
               f = method1255(var2, i);
               label39:
               if (this.field_6435) {
                  if (flag1) {
                     float f1 = f;
                     int k = this.field_34O6;
                     int j = this.field_0c0Xe;
                     Matrix4f matrix4f = this.Btf1988zK.cOci8pbTF;
                     if (!method1254(matrix4f, (long)j << 32 | k & 4294967295L, f1)) {
                        break label39;
                     }
                  }

                  if (!flag2) {
                     return;
                  }

                  float f2 = f;
                  int i1 = this.field_34O6;
                  int l = this.field_0c0Xe;
                  Matrix4f matrix4f1 = this.field_6vRx.cOci8pbTF;
                  if (method1254(matrix4f1, (long)l << 32 | i1 & 4294967295L, f2)) {
                     return;
                  }
               }

               boolean flag3 = true;
               float f6 = f;
               float f5 = 0.0F;
               float f4 = 0.0F;
               float f3 = 0.0F;
               Framebuffer framebuffer = var1;
               this.method1257(
                  framebuffer,
                  (long)Float.floatToRawIntBits(f3) << 32 | Float.floatToRawIntBits(f4) & 4294967295L,
                  (long)Float.floatToRawIntBits(f5) << 32 | Float.floatToRawIntBits(f6) & 4294967295L,
                  flag3
               );
            }
         } else {
            this.method1249();
         }
      }
   }

   private static boolean method1254(Matrix4fc var0, long var1, float var3) {
      int j = (int)(var1 >> 32);
      int var2 = (int)var1;
      int i = j;
      float f = Math.abs(var0.m03()) + Math.abs(var0.m13()) + Math.abs(var0.m23());
      float f1 = var0.m33() - f;
      if (f1 <= 0.0F) {
         return false;
      }

      float f2 = Math.abs(var0.m00() - var0.m33()) + Math.abs(var0.m10()) + Math.abs(var0.m20()) + Math.abs(var0.m30()) + f;
      float f3 = Math.abs(var0.m11() - var0.m33()) + Math.abs(var0.m01()) + Math.abs(var0.m21()) + Math.abs(var0.m31()) + f;
      float f4 = i * f2 * var3;
      float f5 = var2 * f3 * var3;
      return f4 * f4 + f5 * f5 < 3.84F * f1 * f1;
   }

   private static float method1255(float var0, long var1) {
      return Math.min(8.0F, var0 * 1.6666667E7F / (float)var1);
   }

   public void method1256(Framebuffer var1, Vec3d var2, Matrix4fc var3, Matrix4fc var4, float var5, long var6) {
      if (!this.field_8Bdz) {
         this.method1249();
      }

      this.field_8Bdz = false;
      if (!this.field_5Z2Su5f
         && !(var5 <= 0.0F)
         && var1 != null
         && var1.textureWidth > 0
         && var1.textureHeight > 0
         && var1.getColorAttachment() > 0
         && var1.getDepthAttachment() > 0) {
         int i = var1.textureWidth;
         int j = var1.textureHeight;
         long k = var6 - this.field_0R36c;
         this.field_5G6t.set(var4).mul(var3);
         if (!this.field_5G6t.isFinite()) {
            this.method1248();
         } else {
            if (this.gTXMV27L != null
               && i == this.Gf91KV0
               && j == this.field_9Q559
               && k > 0L
               && k <= 250000000L
               && var2.squaredDistanceTo(this.gTXMV27L) < 64.0
               && (!var2.equals(this.gTXMV27L) || !this.field_5G6t.equals(this.dE20K3))) {
               float f = (float)(var2.x - this.gTXMV27L.x);
               float f1 = (float)(var2.y - this.gTXMV27L.y);
               float f2 = (float)(var2.z - this.gTXMV27L.z);
               this.field_5G6t.invert(this.field_11r6g);
               label41:
               if (this.field_11r6g.isFinite()) {
                  float f3 = method1255(var5, k);
                  if (this.field_6435 && f == 0.0F && f1 == 0.0F && f2 == 0.0F) {
                     Matrix4f matrix4f1 = this.dE20K3.mul(this.field_11r6g, this.oxF9Of);
                     float f4 = f3;
                     int i1 = j;
                     int l = i;
                     Matrix4f matrix4f = matrix4f1;
                     if (method1254(matrix4f, (long)l << 32 | i1 & 4294967295L, f4)) {
                        break label41;
                     }
                  }

                  boolean flag = false;
                  float f8 = f3;
                  float f7 = f2;
                  float f6 = f1;
                  float f5 = f;
                  Framebuffer framebuffer = var1;
                  this.method1257(
                     framebuffer,
                     (long)Float.floatToRawIntBits(f5) << 32 | Float.floatToRawIntBits(f6) & 4294967295L,
                     (long)Float.floatToRawIntBits(f7) << 32 | Float.floatToRawIntBits(f8) & 4294967295L,
                     flag
                  );
               }
            }

            this.dE20K3.set(this.field_5G6t);
            this.gTXMV27L = var2;
            this.field_0R36c = var6;
            this.Gf91KV0 = i;
            this.field_9Q559 = j;
         }
      } else {
         this.gTXMV27L = null;
      }
   }

   private void method1257(Framebuffer var1, long var2, long var4, boolean var6) {
      float f6 = Float.intBitsToFloat((int)(var2 >> 32));
      float var3 = Float.intBitsToFloat((int)var2);
      float f4 = f6;
      f6 = Float.intBitsToFloat((int)(var4 >> 32));
      float var5 = Float.intBitsToFloat((int)var4);
      float f5 = f6;

      try {
         boolean flag = var6;
         float f3 = var5;
         float f2 = f5;
         float f1 = var3;
         float f = f4;
         Framebuffer framebuffer = var1;
         this.method1258(
            framebuffer,
            (long)Float.floatToRawIntBits(f) << 32 | Float.floatToRawIntBits(f1) & 4294967295L,
            (long)Float.floatToRawIntBits(f2) << 32 | Float.floatToRawIntBits(f3) & 4294967295L,
            flag
         );
      } catch (IOException | RuntimeException ioexception) {
         this.method528();
         this.field_5Z2Su5f = true;
         System.getLogger(Type052.class.getName()).log(Level.ERROR, "MotionBlur render failed. Toggle the module to retry.", ioexception);
      }
   }

   private void method1258(Framebuffer var1, long var2, long var4, boolean var6) throws IOException {
      float f2 = Float.intBitsToFloat((int)(var2 >> 32));
      float var3 = Float.intBitsToFloat((int)var2);
      float f = f2;
      f2 = Float.intBitsToFloat((int)(var4 >> 32));
      float var5 = Float.intBitsToFloat((int)var4);
      float f1 = f2;
      int i = GL32C.glGetInteger(35725);
      int j = GL32C.glGetInteger(34229);
      int k = GL32C.glGetInteger(36010);
      int l = GL32C.glGetInteger(36006);
      int i1 = GL32C.glGetInteger(34016);
      boolean flag = GL32C.glIsEnabled(2929);
      boolean flag1 = GL32C.glIsEnabled(3042);
      boolean flag2 = GL32C.glIsEnabled(3089);
      boolean flag3 = GL32C.glIsEnabled(2884);
      int j1 = 0;
      int k1 = 0;
      if (var6) {
         GL32C.glActiveTexture(33987);
         k1 = GL32C.glGetInteger(32873);
         GL32C.glActiveTexture(33986);
         j1 = GL32C.glGetInteger(32873);
      }

      GL32C.glActiveTexture(33985);
      int l1 = GL32C.glGetInteger(32873);
      GL32C.glActiveTexture(33984);
      int i2 = GL32C.glGetInteger(32873);

      try {
         MemoryStack memorystack = MemoryStack.stackPush();

         try {
            IntBuffer intbuffer = memorystack.mallocInt(4);
            GL32C.glGetIntegerv(2978, intbuffer);

            try {
               if (this.S58ByQ1y5 == 0) {
                  this.method1261();
               }

               int j2 = var1.textureWidth;
               int k2 = var1.textureHeight;
               int i3 = k2;
               int l2 = j2;
               this.method580((long)l2 << 32 | i3 & 4294967295L);
               GL32C.glViewport(0, 0, j2, k2);
               GL32C.glDisable(2929);
               GL32C.glDisable(3042);
               GL32C.glDisable(3089);
               GL32C.glDisable(2884);
               GL32C.glBindVertexArray(this.field_6jbFvb5);
               boolean flag4 = var6 && (this.Btf1988zK.method772(j2, k2, var5) || this.field_6vRx.method772(j2, k2, var5));
               if (flag4) {
                  this.method1259(var1);
               }

               GL32C.glUseProgram(this.S58ByQ1y5);
               GL32C.glBindTexture(3553, var1.getColorAttachment());
               GL32C.glActiveTexture(33985);
               GL32C.glBindTexture(3553, var1.getDepthAttachment());
               FloatBuffer floatbuffer = memorystack.mallocFloat(16);
               GL32C.glUniform1i(this.r1e38O, !var6 ? 0 : (flag4 ? 2 : 1));
               if (var6) {
                  GL32C.glActiveTexture(33986);
                  GL32C.glBindTexture(3553, this.DZRpuGNj);
                  GL32C.glUniformMatrix4fv(
                     this.bOgKOddR, false, (this.Btf1988zK.field_0M53QiOE != null ? this.Btf1988zK : this.field_6vRx).cOci8pbTF.get(floatbuffer)
                  );
                  GL32C.glUniformMatrix4fv(
                     this.jz4pRhtt9, false, (this.field_6vRx.field_0M53QiOE != null ? this.field_6vRx : this.Btf1988zK).cOci8pbTF.get(floatbuffer)
                  );
               } else {
                  GL32C.glUniformMatrix4fv(this.oj106xD, false, this.field_11r6g.get(floatbuffer));
                  GL32C.glUniformMatrix4fv(this.xbaYp1sNT, false, this.dE20K3.get(floatbuffer));
                  GL32C.glUniform3f(this.N7j95Pdb, f, var3, f1);
               }

               GL32C.glUniform1i(this.K1Q9, this.field_6435 ? 1 : 0);
               GL32C.glUniform1f(this.pZOT2, var5);
               GL32C.glDrawArrays(4, 0, 3);
               GL32C.glBindFramebuffer(36009, var1.fbo);
               GL32C.glBlitFramebuffer(0, 0, j2, k2, 0, 0, j2, k2, 16384, 9728);
            } finally {
               GL32C.glViewport(intbuffer.get(0), intbuffer.get(1), intbuffer.get(2), intbuffer.get(3));
            }
         } catch (Throwable throwable1) {
            if (memorystack != null) {
               try {
                  memorystack.close();
               } catch (Throwable throwable) {
                  throwable1.addSuppressed(throwable);
               }
            }

            throw throwable1;
         }

         if (memorystack != null) {
            memorystack.close();
         }
      } finally {
         GL32C.glBindFramebuffer(36008, k);
         GL32C.glBindFramebuffer(36009, l);
         GL32C.glBindVertexArray(j);
         GL32C.glUseProgram(i);
         if (var6) {
            GL32C.glActiveTexture(33987);
            GL32C.glBindTexture(3553, k1);
            GL32C.glActiveTexture(33986);
            GL32C.glBindTexture(3553, j1);
         }

         GL32C.glActiveTexture(33985);
         GL32C.glBindTexture(3553, l1);
         GL32C.glActiveTexture(33984);
         GL32C.glBindTexture(3553, i2);
         GL32C.glActiveTexture(i1);
         if (flag) {
            GL32C.glEnable(2929);
         }

         if (flag1) {
            GL32C.glEnable(3042);
         }

         if (flag2) {
            GL32C.glEnable(3089);
         }

         if (flag3) {
            GL32C.glEnable(2884);
         }
      }
   }

   private void method1259(Framebuffer var1) throws IOException {
      if (this.uFOnvCtx == 0) {
         this.uFOnvCtx = method1260("hand_mask.frag");
         this.N575 = method1263(this.uFOnvCtx, "uTileSize");
         GL32C.glUniform1i(method1263(this.uFOnvCtx, "uSource"), 0);
         this.field_4314 = GL32C.glGenFramebuffers();
         this.field_63ca = GL32C.glGenTextures();
      } else {
         GL32C.glUseProgram(this.uFOnvCtx);
      }

      int i = (var1.textureWidth + 7) / 8;
      int j = (var1.textureHeight + 7) / 8;
      GL32C.glViewport(0, 0, i, j);
      GL32C.glUniform2i(this.N575, 0, 0);
      GL32C.glBindTexture(3553, var1.getDepthAttachment());
      GL32C.glDrawArrays(4, 0, 3);
      GL32C.glBindFramebuffer(36160, this.field_4314);
      GL32C.glActiveTexture(33987);
      GL32C.glBindTexture(3553, this.field_63ca);
      if (i != this.Xby1q7a2 || j != this.HP42HWp) {
         int l = j;
         int k = i;
         method74((long)k << 32 | l & 4294967295L);
         GL32C.glFramebufferTexture2D(36160, 36064, 3553, this.field_63ca, 0);
         if (GL32C.glCheckFramebufferStatus(36160) != 36053) {
            throw new IllegalStateException("Incomplete MotionBlur tile framebuffer");
         }

         this.Xby1q7a2 = i;
         this.HP42HWp = j;
      }

      GL32C.glActiveTexture(33984);
      GL32C.glBindTexture(3553, this.veEJw);
      GL32C.glUniform2i(this.N575, i, j);
      GL32C.glDrawArrays(4, 0, 3);
      GL32C.glBindFramebuffer(36160, this.g4ZC1Vj);
      GL32C.glViewport(0, 0, var1.textureWidth, var1.textureHeight);
   }

   private void method580(long var1) {
      int l = (int)(var1 >> 32);
      int var2 = (int)var1;
      int k = l;
      if (this.g4ZC1Vj == 0) {
         this.g4ZC1Vj = GL32C.glGenFramebuffers();
         this.veEJw = GL32C.glGenTextures();
      }

      GL32C.glBindFramebuffer(36160, this.g4ZC1Vj);
      if (this.ey2Kl7 != k || this.field_7z42 != var2) {
         GL32C.glBindTexture(3553, this.veEJw);
         int j = var2;
         int i = k;
         method74((long)i << 32 | j & 4294967295L);
         GL32C.glFramebufferTexture2D(36160, 36064, 3553, this.veEJw, 0);
         if (GL32C.glCheckFramebufferStatus(36160) != 36053) {
            throw new IllegalStateException("Incomplete MotionBlur framebuffer");
         }

         this.ey2Kl7 = k;
         this.field_7z42 = var2;
      }
   }

   private static void method74(long var0) {
      int j = (int)(var0 >> 32);
      int var1 = (int)var0;
      int i = j;
      GL32C.glTexParameteri(3553, 10241, 9728);
      GL32C.glTexParameteri(3553, 10240, 9728);
      GL32C.glTexImage2D(3553, 0, 32856, i, var1, 0, 6408, 5121, 0L);
   }

   private static int method1260(String var0) throws IOException {
      int i = GL32C.glCreateProgram();

      try {
         String s = "passthrough.vert";
         char c0 = '謱';
         int j = i;
         method1264((long)j << 32 | c0 & 4294967295L, s);
         String s1 = var0;
         char c1 = '謰';
         int k = i;
         method1264((long)k << 32 | c1 & 4294967295L, s1);
         GL32C.glLinkProgram(i);
         if (GL32C.glGetProgrami(i, 35714) == 0) {
            String s2 = GL32C.glGetProgramInfoLog(i);
            throw new IllegalStateException("MotionBlur link failed: " + s2);
         } else {
            GL32C.glUseProgram(i);
            return i;
         }
      } catch (IOException | RuntimeException ioexception) {
         GL32C.glDeleteProgram(i);
         throw ioexception;
      }
   }

   private void method1261() throws IOException {
      this.S58ByQ1y5 = method1260("motion_blur.frag");
      GL32C.glUniform1i(this.method1262("uHandMask"), 3);
      GL32C.glUniform1i(this.method1262("uCurrent"), 0);
      GL32C.glUniform1i(this.method1262("uDepth"), 1);
      GL32C.glUniform1i(this.method1262("uBackground"), 2);
      this.r1e38O = this.method1262("uHands");
      this.bOgKOddR = this.method1262("uLeft");
      this.jz4pRhtt9 = this.method1262("uRight");
      this.oj106xD = this.method1262("uInverse");
      this.xbaYp1sNT = this.method1262("uPrevious");
      this.N7j95Pdb = this.method1262("uCameraDelta");
      this.pZOT2 = this.method1262("uExposure");
      this.K1Q9 = this.method1262("uPerformance");
      this.field_6jbFvb5 = GL32C.glGenVertexArrays();
   }

   private int method1262(String var1) {
      return method1263(this.S58ByQ1y5, var1);
   }

   private static int method1263(int var0, String var1) {
      int i = GL32C.glGetUniformLocation(var0, var1);
      if (i < 0) {
         String s = var1;
         throw new IllegalStateException("Missing MotionBlur uniform " + s);
      } else {
         return i;
      }
   }

   private static void method1264(long var0, String var2) throws IOException {
      int k = (int)(var0 >> 32);
      int var1 = (int)var0;
      int j = k;
      String s1 = var2;
      Identifier identifier = Identifier.of("frog", "shaders/motionblur/" + s1);
      int i = GL32C.glCreateShader(var1);

      try (InputStream inputstream = MinecraftClient.getInstance().getResourceManager().open(identifier)) {
         String s = new String(inputstream.readAllBytes(), StandardCharsets.UTF_8);
         GL32C.glShaderSource(i, s.startsWith("\ufeff") ? s.substring(1) : s);
         GL32C.glCompileShader(i);
         if (GL32C.glGetShaderi(i, 35713) == 0) {
            String s3 = GL32C.glGetShaderInfoLog(i);
            String s2 = var2;
            throw new IllegalStateException(s2 + ": " + s3);
         }

         GL32C.glAttachShader(j, i);
      } finally {
         GL32C.glDeleteShader(i);
      }
   }

   public void method528() {
      if (!RenderSystem.isOnRenderThread()) {
         RenderSystem.recordRenderCall(this::method528);
      } else {
         this.method1248();
         this.field_5Z2Su5f = false;
         if (this.S58ByQ1y5 != 0) {
            GL32C.glDeleteProgram(this.S58ByQ1y5);
         }

         if (this.field_6jbFvb5 != 0) {
            GL32C.glDeleteVertexArrays(this.field_6jbFvb5);
         }

         if (this.g4ZC1Vj != 0) {
            GL32C.glDeleteFramebuffers(this.g4ZC1Vj);
         }

         if (this.veEJw != 0) {
            GL32C.glDeleteTextures(this.veEJw);
         }

         if (this.uFOnvCtx != 0) {
            GL32C.glDeleteProgram(this.uFOnvCtx);
         }

         if (this.field_4314 != 0) {
            GL32C.glDeleteFramebuffers(this.field_4314);
         }

         if (this.field_63ca != 0) {
            GL32C.glDeleteTextures(this.field_63ca);
         }

         this.uFOnvCtx = this.field_4314 = this.field_63ca = this.Xby1q7a2 = this.HP42HWp = 0;
         if (this.DZRpuGNj != 0) {
            GL32C.glDeleteTextures(this.DZRpuGNj);
         }

         this.DZRpuGNj = this.field_0c0Xe = this.field_34O6 = 0;
         this.S58ByQ1y5 = this.field_6jbFvb5 = this.g4ZC1Vj = this.veEJw = this.ey2Kl7 = this.field_7z42 = 0;
      }
   }

   private static final class HandPose {
      final Matrix4f x0cH = new Matrix4f();
      final Matrix4f xe6O = new Matrix4f();
      final Matrix4f cOci8pbTF = new Matrix4f();
      Object field_0M53QiOE;
      Object s966a;

      boolean method772(int var1, int var2, float var3) {
         if (this.field_0M53QiOE == null) {
            return false;
         }

         Matrix4f matrix4f = this.cOci8pbTF;
         float f = matrix4f.m23() * 0.84F + matrix4f.m33();
         float f1 = (matrix4f.m20() * 0.84F + matrix4f.m30()) * var1;
         float f2 = (matrix4f.m21() * 0.84F + matrix4f.m31()) * var2;
         boolean flag;
         if ((f1 * f1 + f2 * f2) * var3 * var3 > 25.0F * f * f) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      }

      boolean method773(boolean var1) {
         boolean flag1;
         if (var1 && this.field_0M53QiOE != null && this.field_0M53QiOE == this.s966a && !this.xe6O.equals(this.x0cH)) {
            flag1 = true;
         } else {
            flag1 = false;
         }

         boolean flag = flag1;
         if (flag) {
            this.x0cH.invert(this.cOci8pbTF);
            this.xe6O.mul(this.cOci8pbTF, this.cOci8pbTF);
            flag = this.cOci8pbTF.isFinite();
         }

         if (!flag) {
            this.cOci8pbTF.identity();
         }

         this.xe6O.set(this.x0cH);
         this.s966a = this.field_0M53QiOE;
         return flag;
      }
   }
}
