package dev.asahikawa.recovered.other;

import java.util.Random;

public final class Type021 {
   private final Type021.Ray[] field_72Fe1wlnY = new Type021.Ray[70];
   private final Type021.Seed[] O27JSc = new Type021.Seed[180];
   static final int cCuMU = 48;
   static final int oRjb = 32;
   public final float[] JZfU7P96 = method492(48);
   public final float[] ee3FrMs = method492(32);
   public final int[] Cam5v04 = new int[1617];

   public Type021() {
      Random random = new Random(87L);

      for (int i = 0; i < this.field_72Fe1wlnY.length; i++) {
         this.field_72Fe1wlnY[i] = new Type021.Ray(
            (float)(0.44 + 0.49 * random.nextDouble()),
            (float)(random.nextDouble() * 2.24 - 1.12),
            (float)(0.05 + 0.26 * random.nextDouble()),
            (80 + random.nextInt(170)) / 255.0F,
            0.6F + random.nextFloat() * 2.0F
         );
      }

      random.setSeed(87L);

      for (int j = 0; j < this.O27JSc.length; j++) {
         this.O27JSc[j] = new Type021.Seed((float)random.nextDouble(), (float)random.nextDouble(), (float)random.nextDouble());
      }
   }

   private static float[] method492(int var0) {
      float[] afloat = new float[var0 + 1];

      for (int i = 0; i <= var0; i++) {
         afloat[i] = (float)(0.5 - 0.5 * Math.cos(Math.PI * i / var0));
      }

      return afloat;
   }

   private static float method493(float var0) {
      return Math.max(0.0F, Math.min(1.0F, var0));
   }

   private static float method494(float var0) {
      float f = method493(1.0F - var0);
      return f * f * (3.0F - 2.0F * f);
   }

   private static int method495(int var0, float var1) {
      return Math.round(var0 + (255 - var0) * var1);
   }

   public void method496(Type021.Style var1, float var2, float var3, int var4, int var5, int var6) {
      float f = method494((var2 - 0.12F) / 0.88F);
      float f1 = Math.max(1.0F, Math.min(var5, var6) * var3 * (1.15F - 0.32F * var2));
      float f2 = var1 == Type021.Style.Pulse ? method494(Math.abs(var2 - 0.43F) / 0.22F) : 0.0F;
      float f3 = var1 == Type021.Style.Pulse ? Math.max(method494(var2 / 0.42F), f2 * 0.85F) : f;
      float f4 = (var4 >>> 24) * f3;
      int i = var4 >> 16 & 0xFF;
      int j = var4 >> 8 & 0xFF;
      int k = var4 & 0xFF;
      int l = 0;

      for (float f5 : this.ee3FrMs) {
         float f6 = Math.min(f5, 1.0F - f5) * var6 / f1;
         float f7 = Math.abs(f5 - 0.5F) * 2.0F;

         for (float f8 : this.JZfU7P96) {
            float f9 = Math.min(f8, 1.0F - f8) * var5 / f1;
            float f10 = Math.min(f9, f6);
            float f11;
            float f12;
            if (var1 == Type021.Style.Rush || var1 == Type021.Style.Stardust) {
               float f20 = method493(1.0F - f9 * 0.32F) * method494(1.0F - Math.abs(f8 - 0.5F) * 4.0F);
               float f21 = method493(1.0F - f6 * 0.36F) * method494(1.0F - f7 * 2.0F);
               float f22 = f20 * f20;
               float f23 = f21 * f21;
               if (var1 == Type021.Style.Rush) {
                  f11 = 0.9F * f22 * f20 + 0.28F * f23 * f23;
                  f12 = 0.5F * f22 * f22 * f22;
               } else {
                  f11 = 0.85F * f23 + 0.35F * f22 * f20;
                  f12 = 0.35F * f23 * f23 * f23;
               }
            } else if (var1 == Type021.Style.PixelBloom) {
               float f13 = Math.min(Math.min(f8, 1.0F - f8), Math.min(f5, 1.0F - f5));
               float f14 = method493(1.0F - f13 / Math.min(0.5F, var3 / 0.36F));
               float f15 = f14 * f14 * f14;
               float f16 = f15 * f15;
               f11 = 0.84F * f16 * f14;
               f12 = 0.48F * f16 * f16 * f16 * f14;
            } else if (var1 == Type021.Style.Sides) {
               float f17 = f9 / (0.55F + 0.9F * method494(f7));
               f11 = method494(f17) * (1.0F - 0.75F * f7 * f7);
               f12 = 0.72F * method494(f17 * 5.0F) * method494(f7);
            } else if (var1 == Type021.Style.Pulse) {
               float f18 = method494(Math.abs(f10 - 0.22F - 0.56F * var2) / 0.19F);
               f11 = 0.76F * method494(f10) + 0.52F * f18;
               f12 = 0.6F * f18;
            } else {
               float f19 = method494(f9 * 0.64F) * method494(f6 * 0.64F);
               f11 = method494(f10) + 0.38F * f19;
               f12 = 0.48F * method494(f10 * 6.0F) + 0.28F * f19;
            }

            int i1 = Math.round(f4 * method493(f11));
            this.Cam5v04[l++] = i1 << 24 | method495(i, f12) << 16 | method495(j, f12) << 8 | method495(k, f12);
         }
      }
   }

   public void method497(Type021.Style var1, float var2, float var3, int var4, int var5, int var6, Type021.Vertex var7) {
      float f = 1.0F - var2;
      float f1 = 1.0F - f * f * f;
      float f2 = (var4 >>> 24) * Math.min(1.0F, f * 1.25F) * (1.0F - var2 * var2);
      if (!(f2 < 1.0F)) {
         float f3 = Math.min(var5 / 640.0F, var6 / 320.0F);
         float f4 = var3 / 0.18F;
         int i = method495(var4 >> 16 & 0xFF, 0.8F) << 16 | method495(var4 >> 8 & 0xFF, 0.8F) << 8 | method495(var4 & 0xFF, 0.8F);
         if (var1 == Type021.Style.Rush) {
            for (int j = 0; j < this.field_72Fe1wlnY.length; j++) {
               Type021.Ray type021$ray = this.field_72Fe1wlnY[j];
               float f5 = Math.max(0.36F, 1.0F - (1.0F - type021$ray.distance) * f4) + 0.42F * f1;
               if (!(f5 >= 1.0F)) {
                  float f6 = (j % 2 == 0 ? 0.5F : -0.5F) * var5;
                  float f7 = type021$ray.slope * var6 * 0.5F;
                  float f8 = var5 * 0.5F + f6 * f5;
                  float f9 = var6 * 0.5F + f7 * f5;
                  float f10 = type021$ray.length * (1.0F - 0.65F * var2);
                  float f11 = f8 + f6 * f10;
                  float f12 = f9 + f7 * f10;
                  float f13 = type021$ray.thickness * f3 * 0.5F / (float)Math.sqrt(f6 * f6 + f7 * f7);
                  float f14 = -f7 * f13;
                  float f15 = f6 * f13;
                  int k = i | Math.round(f2 * type021$ray.opacity) << 24;
                  var7.put(f8 - f14, f9 - f15, i);
                  var7.put(f8 + f14, f9 + f15, i);
                  var7.put(f11 + f14, f12 + f15, k);
                  var7.put(f11 - f14, f12 - f15, k);
               }
            }
         } else if (var1 == Type021.Style.Stardust) {
            for (int j2 = 0; j2 < 92; j2++) {
               Type021.Seed type021$seed = this.O27JSc[j2];
               float f39 = type021$seed.x * var5 + 14.0F * f3 * f1 * (float)Math.sin(j2 * 3);
               float f40 = type021$seed.edge * type021$seed.edge * 62.0F * f4 + f1 * (12.0F + type021$seed.size * 56.0F);
               float f42 = f40 * Math.min(f3, var6 * 0.39F / (62.0F * f4 + 68.0F));
               if (j2 % 2 != 0) {
                  f42 = var6 - f42;
               }

               int l2 = Math.round(f2 * (0.6F + 0.4F * (float)Math.cos(j2 + 9.0F * var2)));
               float f45 = f3 * (2.0F + type021$seed.size * type021$seed.size * 6.0F);
               int l = var4 & 16777215 | l2 / 5 << 24;
               float f19 = f45;
               float f18 = f45;
               float f17 = f42;
               float f16 = f39;
               Type021.Vertex type021$vertex = var7;
               method499(
                  type021$vertex,
                  (long)Float.floatToRawIntBits(f16) << 32 | Float.floatToRawIntBits(f17) & 4294967295L,
                  (long)Float.floatToRawIntBits(f18) << 32 | Float.floatToRawIntBits(f19) & 4294967295L,
                  l
               );
               int i3 = i | l2 << 24;
               if (type021$seed.size < 0.6F) {
                  float f53 = f3 * 1.6F;
                  float f54 = f3 * 1.6F;
                  int i1 = i3;
                  float f23 = f54;
                  float f22 = f53;
                  float f21 = f42;
                  float f20 = f39;
                  Type021.Vertex type021$vertex1 = var7;
                  method499(
                     type021$vertex1,
                     (long)Float.floatToRawIntBits(f20) << 32 | Float.floatToRawIntBits(f21) & 4294967295L,
                     (long)Float.floatToRawIntBits(f22) << 32 | Float.floatToRawIntBits(f23) & 4294967295L,
                     i1
                  );
               } else {
                  int j1 = i3;
                  float f27 = f3;
                  float f26 = f45;
                  float f25 = f42;
                  float f24 = f39;
                  Type021.Vertex type021$vertex2 = var7;
                  method499(
                     type021$vertex2,
                     (long)Float.floatToRawIntBits(f24) << 32 | Float.floatToRawIntBits(f25) & 4294967295L,
                     (long)Float.floatToRawIntBits(f26) << 32 | Float.floatToRawIntBits(f27) & 4294967295L,
                     j1
                  );
                  float f50 = f45 + 2.0F * f3;
                  int k1 = i3;
                  float f31 = f50;
                  float f30 = f3;
                  float f29 = f42;
                  float f28 = f39;
                  Type021.Vertex type021$vertex3 = var7;
                  method499(
                     type021$vertex3,
                     (long)Float.floatToRawIntBits(f28) << 32 | Float.floatToRawIntBits(f29) & 4294967295L,
                     (long)Float.floatToRawIntBits(f30) << 32 | Float.floatToRawIntBits(f31) & 4294967295L,
                     k1
                  );
               }
            }
         } else if (var1 == Type021.Style.PixelBloom) {
            float f38 = Math.min(0.44F, 0.4375F * f4);

            for (int k2 = 0; k2 < this.O27JSc.length; k2++) {
               Type021.Seed type021$seed1 = this.O27JSc[k2];
               float f41 = (int)(type021$seed1.edge * type021$seed1.edge * 5.0F + f1 * (1.0F + 8.0F * type021$seed1.size));
               float f43 = f41 * f38 / 14.0F;
               float f44 = (k2 & 2) == 0 ? ((int)(type021$seed1.x * 64.0F) + 0.5F) / 64.0F : f43 + 0.0078125F;
               float f46 = (k2 & 2) == 0 ? f43 + 0.015625F : ((int)(type021$seed1.x * 32.0F) + 0.5F) / 32.0F;
               if (k2 % 4 == 1) {
                  f46 = 1.0F - f46;
               }

               if (k2 % 4 == 3) {
                  f44 = 1.0F - f44;
               }

               float f47 = f3 * (type021$seed1.size > 0.8F ? 9.0F : (type021$seed1.size > 0.43F ? 6.0F : 3.0F));
               float f48 = 0.75F * type021$seed1.size;
               int j3 = Math.round(f2 * (0.3F + 0.7F * type021$seed1.size));
               int k3 = j3 << 24 | method495(var4 >> 16 & 0xFF, f48) << 16 | method495(var4 >> 8 & 0xFF, f48) << 8 | method495(var4 & 0xFF, f48);
               float f51 = f44 * var5;
               float f52 = f46 * var6;
               float f49 = f47 + 6.0F * f3;
               int l1 = var4 & 16777215 | j3 / 5 << 24;
               float f34 = f49;
               float f33 = f52;
               float f32 = f51;
               Type021.Vertex type021$vertex4 = var7;
               method498(type021$vertex4, (long)Float.floatToRawIntBits(f32) << 32 | Float.floatToRawIntBits(f33) & 4294967295L, f34, l1);
               f51 = f44 * var5;
               f52 = f46 * var6;
               int i2 = k3;
               float f37 = f47;
               float f36 = f52;
               float f35 = f51;
               Type021.Vertex type021$vertex5 = var7;
               method498(type021$vertex5, (long)Float.floatToRawIntBits(f35) << 32 | Float.floatToRawIntBits(f36) & 4294967295L, f37, i2);
            }
         }
      }
   }

   private static void method498(Type021.Vertex var0, long var1, float var3, int var4) {
      float f2 = Float.intBitsToFloat((int)(var1 >> 32));
      float var2 = Float.intBitsToFloat((int)var1);
      float f1 = f2;
      float f = var3 * 0.5F;
      var0.put(f1 - f, var2 - f, var4);
      var0.put(f1 - f, var2 + f, var4);
      var0.put(f1 + f, var2 + f, var4);
      var0.put(f1 + f, var2 - f, var4);
   }

   private static void method499(Type021.Vertex var0, long var1, long var3, int var5) {
      float f2 = Float.intBitsToFloat((int)(var1 >> 32));
      float var2 = Float.intBitsToFloat((int)var1);
      float f = f2;
      f2 = Float.intBitsToFloat((int)(var3 >> 32));
      float var4 = Float.intBitsToFloat((int)var3);
      float f1 = f2;
      var0.put(f, var2 - var4, var5);
      var0.put(f - f1, var2, var5);
      var0.put(f, var2 + var4, var5);
      var0.put(f + f1, var2, var5);
   }

   private record Ray(float distance, float slope, float length, float opacity, float thickness) {
   }

   private record Seed(float x, float edge, float size) {
   }

   public enum Style {
      Impact,
      Pulse,
      Sides,
      Rush,
      Stardust,
      PixelBloom;
   }

   public interface Vertex {
      void put(float var1, float var2, int var3);
   }
}
