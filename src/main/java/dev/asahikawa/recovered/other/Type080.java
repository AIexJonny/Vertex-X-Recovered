package dev.asahikawa.recovered.other;

import net.minecraft.client.gui.DrawContext;

public class Type080 {
   private static final Type080 INSTANCE = new Type080();
   public DrawContext CgwUv;
   public float W169;

   public static Type080 method1716(DrawContext var0, float var1) {
      INSTANCE.CgwUv = var0;
      INSTANCE.W169 = var1;
      return INSTANCE;
   }
}
