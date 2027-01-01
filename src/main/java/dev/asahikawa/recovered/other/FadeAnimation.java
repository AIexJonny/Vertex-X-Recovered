package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.Easing;

public class FadeAnimation {
   public long m2l80ek;
   private long k0T9jEB;

   public FadeAnimation(long var1) {
      this.m2l80ek = var1;
      this.method313();
   }

   public void method313() {
      this.k0T9jEB = System.currentTimeMillis();
   }

   public boolean method1472() {
      boolean flag;
      if (this.method179() >= this.m2l80ek) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   protected long method179() {
      return System.currentTimeMillis() - this.k0T9jEB;
   }

   public void method1331(long var1) {
      this.m2l80ek = var1;
   }

   public double method1473() {
      double d0;
      if (this.method1472()) {
         d0 = 1.0;
      } else {
         d0 = (double)this.method179() / this.m2l80ek;
      }

      return d0;
   }

   public double method1474() {
      return 1.0 - (1.0 - this.method1473()) * (1.0 - this.method1473());
   }

   public double method1475(Easing var1) {
      return var1.ease(this.method1473());
   }
}
