package dev.asahikawa.recovered;

import dev.asahikawa.recovered.other.FadeAnimation;

public class Animation {
   private final FadeAnimation KQ9o8x = new FadeAnimation(0L);
   public double NaS2 = 0.0;
   public double field_8z31PK63 = 0.0;

   public double method1843(double var1, long var3, Easing var5) {
      if (var1 != this.field_8z31PK63) {
         this.NaS2 = this.NaS2 + (this.field_8z31PK63 - this.NaS2) * this.KQ9o8x.method1475(var5);
         this.field_8z31PK63 = var1;
         this.KQ9o8x.method313();
      }

      this.KQ9o8x.method1331(var3);
      return this.NaS2 + (this.field_8z31PK63 - this.NaS2) * this.KQ9o8x.method1475(var5);
   }
}
