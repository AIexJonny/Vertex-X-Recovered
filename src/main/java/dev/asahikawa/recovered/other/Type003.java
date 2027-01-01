package dev.asahikawa.recovered.other;

import net.minecraft.util.math.BlockPos;

public class Type003 {
   private static final Type003 INSTANCE = new Type003();
   private BlockPos CC7voSG2;
   private int llg56;
   private int tY3zgP;

   private Type003() {
   }

   public static Type003 method13(BlockPos var0, int var1, int var2) {
      INSTANCE.CC7voSG2 = var0;
      INSTANCE.llg56 = var1;
      INSTANCE.tY3zgP = var2;
      return INSTANCE;
   }

   public BlockPos method14() {
      return this.CC7voSG2;
   }

   public int method15() {
      return this.llg56;
   }

   public int method16() {
      return this.tY3zgP;
   }
}
