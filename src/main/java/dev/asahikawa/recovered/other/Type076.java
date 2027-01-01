package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientAccess;
import java.util.ArrayList;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.PlantBlock;
import net.minecraft.block.WallSignBlock;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class Type076 implements ClientAccess {
   public static final double field_0c2990s = 9.0;

   private static boolean method1629(BlockPos var0) {
      Block block = mc.world.getBlockState(new BlockPos(var0.getX(), var0.getY(), var0.getZ())).getBlock();
      boolean flag;
      if (block != Blocks.AIR
         && !(block instanceof PlantBlock)
         && block != Blocks.VINE
         && block != Blocks.LADDER
         && block != Blocks.WATER
         && block != Blocks.WATER_CAULDRON
         && !(block instanceof WallSignBlock)) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public static ArrayList<Vector3> method1630(LivingEntity var0, LivingEntity var1) {
      return method1632(new Vector3(var0.getX(), var0.getY(), var0.getZ()), new Vector3(var1.getX(), var1.getY(), var1.getZ()));
   }

   public static ArrayList<Vector3> method1631(Vec3d var0) {
      return method1632(new Vector3(mc.player.getX(), mc.player.getY(), mc.player.getZ()), new Vector3(var0.x, var0.y, var0.z));
   }

   public static ArrayList<Vector3> method1632(Vector3 var0, Vector3 var1) {
      if (!method1629(new Type008(var0.mc()))) {
         var0 = var0.addVector(0.0, 1.0, 0.0);
      }

      Type048 type048 = new Type048(var0, var1);
      type048.method980();
      int i = 0;
      Vector3 vector3 = null;
      Vector3 vector31 = null;
      ArrayList arraylist = new ArrayList();
      ArrayList<Vector3> arraylist1 = type048.method820();

      for (Vector3 vector32 : arraylist1) {
         if (i != 0 && i != arraylist1.size() - 1) {
            boolean flag = true;
            if (vector32.squareDistanceTo(vector31) > 9.0) {
               flag = false;
            } else {
               double d0 = Math.min(vector31.x(), vector32.x());
               double d1 = Math.min(vector31.y(), vector32.y());
               double d2 = Math.min(vector31.z(), vector32.z());
               double d3 = Math.max(vector31.x(), vector32.x());
               double d4 = Math.max(vector31.y(), vector32.y());
               double d5 = Math.max(vector31.z(), vector32.z());

               label93:
               for (int j = (int)d0; j <= d3; j++) {
                  for (int k = (int)d1; k <= d4; k++) {
                     for (int l = (int)d2; l <= d5; l++) {
                        if (!Type048.method978(j, k, l, false)) {
                           flag = false;
                           break label93;
                        }
                     }
                  }
               }
            }

            if (!flag) {
               if (!arraylist.contains(vector3.addVector(0.5, 0.0, 0.5))) {
                  arraylist.add(vector3.addVector(0.5, 0.0, 0.5));
               }

               vector31 = vector3;
            }
         } else {
            if (vector3 != null && !arraylist.contains(vector3.addVector(0.5, 0.0, 0.5))) {
               arraylist.add(vector3.addVector(0.5, 0.0, 0.5));
            }

            if (!arraylist.contains(vector32.addVector(0.5, 0.0, 0.5))) {
               arraylist.add(vector32.addVector(0.5, 0.0, 0.5));
            }

            vector31 = vector32;
         }

         vector3 = vector32;
         i++;
      }

      return arraylist;
   }
}
