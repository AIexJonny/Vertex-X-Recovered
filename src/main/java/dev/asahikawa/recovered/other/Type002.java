package dev.asahikawa.recovered.other;

import net.minecraft.util.math.Vec3d;

public class Type002 {
   private static final Type002 Rnelr7Wv = new Type002();
   public float QB1q;
   private Vec3d TADoO2B8e;
   private float qpCO;
   private float jDBYg5Wv;
   private boolean oZ243rr23;
   private float e5e9f27V;

   private Type002() {
   }

   public static Type002 method3() {
      Rnelr7Wv.QB1q = 0.0F;
      Rnelr7Wv.TADoO2B8e = null;
      Rnelr7Wv.qpCO = 0.0F;
      Rnelr7Wv.jDBYg5Wv = 0.0F;
      Rnelr7Wv.oZ243rr23 = false;
      Rnelr7Wv.e5e9f27V = 0.0F;
      return Rnelr7Wv;
   }

   public Vec3d method4() {
      return this.TADoO2B8e;
   }

   public float method5() {
      return this.e5e9f27V;
   }

   public boolean CjbTkfa5() {
      return this.oZ243rr23;
   }

   public float wiNR() {
      return this.qpCO;
   }

   public float method6() {
      return this.jDBYg5Wv;
   }

   public void method7(Vec3d var1, float var2, float var3) {
      if (var3 >= this.QB1q) {
         this.oZ243rr23 = false;
         this.QB1q = var3;
         this.TADoO2B8e = var1;
         this.e5e9f27V = var2;
      }
   }

   public void method8(float var1, float var2, float var3, float var4) {
      if (var4 >= this.QB1q) {
         this.oZ243rr23 = true;
         this.QB1q = var4;
         this.qpCO = var1;
         this.jDBYg5Wv = var2;
         this.e5e9f27V = var3;
      }
   }
}
