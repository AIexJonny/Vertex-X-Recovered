package dev.asahikawa.recovered.other;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientAccess;

public class Type010 implements ClientAccess {
   public static float method285() {
      int i = Frog.FPS.method73();
      float f;
      if (i > 5) {
         f = 1.0F / i;
      } else {
         f = 0.016F;
      }

      return f;
   }

   public static float method286(float var0, float var1, float var2) {
      float f = Type020.method475(method285() * var2, 0.0F, 1.0F);
      return (1.0F - f) * var0 + f * var1;
   }

   public static double method287(double var0, double var2, double var4) {
      if (var4 >= 1.0) {
         return var2;
      }

      if (var4 == 0.0) {
         return var0;
      }

      boolean flag = var2 > var0;
      double d0 = Math.max(var2, var0) - Math.min(var2, var0);
      if (Math.abs(d0) <= 0.001) {
         return var2;
      }

      double d1 = d0 * var4;
      return var0 + (flag ? d1 : -d1);
   }
}
