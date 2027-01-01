package dev.asahikawa.recovered.other;

import java.awt.Color;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Box;

public class Type072 {
   private static final Type072 INSTANCE = new Type072();
   public MatrixStack field_85aP;
   public float field_2bqP;

   public static Type072 method1610(MatrixStack var0, float var1) {
      INSTANCE.field_85aP = var0;
      INSTANCE.field_2bqP = var1;
      return INSTANCE;
   }

   public void method1611(Box var1, Color var2) {
      Type059.method1430(this.field_85aP, var1, var2);
   }

   public void method1612(Box var1, Color var2) {
      Type059.method1429(this.field_85aP, var1, var2);
   }
}
