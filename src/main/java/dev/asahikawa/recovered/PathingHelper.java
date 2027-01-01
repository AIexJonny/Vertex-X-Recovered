package dev.asahikawa.recovered;

import dev.asahikawa.recovered.module.BaritoneModule;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;

public class PathingHelper implements ClientAccess {
   public static boolean field_2UzO;

   public static void D0383(BlockPos var0) {
      if (field_2UzO) {
         BaritoneModule.D0383(var0);
      }
   }

   public static void method290(int var0, int var1) {
      if (field_2UzO) {
         BaritoneModule.method290(var0, var1);
      }
   }

   public static void method291() {
      if (field_2UzO) {
         BaritoneModule.method291();
      }
   }

   public static void method292(Block var0) {
      if (field_2UzO) {
         BaritoneModule.method292(var0);
      }
   }

   public static boolean method293() {
      return field_2UzO ? BaritoneModule.method293() : false;
   }

   public static void method294() {
      if (field_2UzO) {
         BaritoneModule.method294();
      }
   }

   public static boolean method295() {
      return field_2UzO ? BaritoneModule.method295() : false;
   }

   static {
      for (Package opackage : Package.getPackages()) {
         if (opackage.getName().contains("baritone.api")) {
            field_2UzO = true;
            break;
         }
      }
   }
}
