package dev.asahikawa.recovered.other;

import java.awt.Color;

public class ColorUtil {
   private static final String[] d77EDSug = new String[]{
      "Color parameter outside of expected range - Saturation",
      "Color parameter outside of expected range - Lightness",
      "Color parameter outside of expected range - Alpha"
   };

   public static Color method514(Color var0, Color var1, double var2) {
      var2 = Math.min(Math.max(var2, 0.0), 1.0);
      int i = var0.getRed();
      int j = var0.getGreen();
      int k = var0.getBlue();
      int l = var0.getAlpha();
      int i1 = var1.getRed();
      int j1 = var1.getGreen();
      int k1 = var1.getBlue();
      int l1 = var1.getAlpha();
      return new Color(
         Math.min((int)(i + (i1 - i) * var2), 255),
         Math.min((int)(j + (j1 - j) * var2), 255),
         Math.min((int)(k + (k1 - k) * var2), 255),
         Math.min((int)(l + (l1 - l) * var2), 255)
      );
   }

   public static Color method515(float var0, float var1, float var2, float var3) {
      float f2 = var3;
      float f1 = var2;
      float f = var1;
      method516((long)Float.floatToRawIntBits(f) << 32 | Float.floatToRawIntBits(f1) & 4294967295L, f2);
      float f6 = var3;
      float f5 = var2;
      float f4 = var1;
      float f3 = var0;
      return method517(
         (long)Float.floatToRawIntBits(f3) << 32 | Float.floatToRawIntBits(f4) & 4294967295L,
         (long)Float.floatToRawIntBits(f5) << 32 | Float.floatToRawIntBits(f6) & 4294967295L
      );
   }

   private static void method516(long var0, float var2) {
      float f1 = Float.intBitsToFloat((int)(var0 >> 32));
      float var1 = Float.intBitsToFloat((int)var0);
      float f = f1;
      if (f < 0.0F || f > 100.0F) {
         throw new IllegalArgumentException(d77EDSug[0]);
      } else if (var1 < 0.0F || var1 > 100.0F) {
         throw new IllegalArgumentException(d77EDSug[1]);
      } else if (var2 < 0.0F || var2 > 1.0F) {
         throw new IllegalArgumentException(d77EDSug[2]);
      }
   }

   private static Color method517(long var0, long var2) {
      float f18 = Float.intBitsToFloat((int)(var0 >> 32));
      float var1 = Float.intBitsToFloat((int)var0);
      float f13 = f18;
      f18 = Float.intBitsToFloat((int)(var2 >> 32));
      float var3 = Float.intBitsToFloat((int)var2);
      float f17 = f18;
      float f14 = f13 % 360.0F;
      float f16;
      float f = f17 < 0.5 ? f17 * (1.0F + var1) : (f17 /= 100.0F) + (f16 = var1 / 100.0F) - f16 * f17;
      var1 = 2.0F * f17 - f;
      float f15 = f14 / 360.0F;
      float f6 = f15 + 0.33333334F;
      float f5 = f;
      float f4 = var1;
      float f1 = Math.max(0.0F, method518((long)Float.floatToRawIntBits(f4) << 32 | Float.floatToRawIntBits(f5) & 4294967295L, f6));
      float f9 = f15;
      float f8 = f;
      float f7 = var1;
      float f2 = Math.max(0.0F, method518((long)Float.floatToRawIntBits(f7) << 32 | Float.floatToRawIntBits(f8) & 4294967295L, f9));
      float f12 = f15 - 0.33333334F;
      float f11 = f;
      float f10 = var1;
      float f3 = Math.max(0.0F, method518((long)Float.floatToRawIntBits(f10) << 32 | Float.floatToRawIntBits(f11) & 4294967295L, f12));
      return new Color(Math.min(f1, 1.0F), Math.min(f2, 1.0F), Math.min(f3, 1.0F), var3);
   }

   private static float method518(long var0, float var2) {
      float f1 = Float.intBitsToFloat((int)(var0 >> 32));
      float var1 = Float.intBitsToFloat((int)var0);
      float f = f1;
      if (var2 < 0.0F) {
         var2++;
      }

      if (var2 > 1.0F) {
         var2--;
      }

      if (6.0F * var2 < 1.0F) {
         return f + (var1 - f) * 6.0F * var2;
      } else if (2.0F * var2 < 1.0F) {
         return var1;
      } else {
         return 3.0F * var2 < 2.0F ? f + (var1 - f) * 6.0F * (0.6666667F - var2) : f;
      }
   }

   public static Color method519(Color var0, int var1) {
      var1 = Math.max(Math.min(255, var1), 0);
      return new Color(var0.getRed(), var0.getGreen(), var0.getBlue(), var1);
   }

   public static int method520(int var0, int var1) {
      return var0 & 16777215 | var1 << 24;
   }

   public static Color method521(Color var0, Color var1, double var2, int var4, double var5) {
      double d0 = Math.abs(
         (
                  System.currentTimeMillis() * var5 % 2000.0 / Float.intBitsToFloat(Float.floatToIntBits(0.0013786979F) ^ 2127476077)
                     + var2 / var4 * Float.intBitsToFloat(Float.floatToIntBits(0.09192204F) ^ 2109489567)
               )
               % Float.intBitsToFloat(Float.floatToIntBits(0.7858098F) ^ 2135501525)
            - Float.intBitsToFloat(Float.floatToIntBits(6.46708F) ^ 2135880274)
      );
      double d1 = d0 % Float.intBitsToFloat(Float.floatToIntBits(0.8992331F) ^ 2137404452);
      return method514(var0, var1, d1);
   }

   public static Color method522(Color var0, double var1, int var3, double var4) {
      float[] afloat = new float[3];
      Color.RGBtoHSB(var0.getRed(), var0.getGreen(), var0.getBlue(), afloat);
      double d0 = Math.abs(
         (
                  System.currentTimeMillis() * var4 % 2000.0 / Float.intBitsToFloat(Float.floatToIntBits(0.0013786979F) ^ 2127476077)
                     + var1 / var3 * Float.intBitsToFloat(Float.floatToIntBits(0.09192204F) ^ 2109489567)
               )
               % Float.intBitsToFloat(Float.floatToIntBits(0.7858098F) ^ 2135501525)
            - Float.intBitsToFloat(Float.floatToIntBits(6.46708F) ^ 2135880274)
      );
      d0 = Float.intBitsToFloat(Float.floatToIntBits(18.996923F) ^ 2123889075) + Float.intBitsToFloat(Float.floatToIntBits(2.7958195F) ^ 2134044341) * d0;
      afloat[2] = (float)(d0 % Float.intBitsToFloat(Float.floatToIntBits(0.8992331F) ^ 2137404452));
      return new Color(Color.HSBtoRGB(afloat[0], afloat[1], afloat[2]));
   }
}
