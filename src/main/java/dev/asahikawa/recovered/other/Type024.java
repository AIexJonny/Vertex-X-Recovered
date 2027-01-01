package dev.asahikawa.recovered.other;

import net.minecraft.block.BlockState;

public class Type024 {
   private static final Type024 INSTANCE = new Type024();
   public BlockState G36NT;

   private Type024() {
   }

   public static Type024 method540(BlockState var0) {
      INSTANCE.G36NT = var0;
      return INSTANCE;
   }
}
