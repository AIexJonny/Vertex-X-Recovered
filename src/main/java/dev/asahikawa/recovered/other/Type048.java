package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientAccess;
import java.util.ArrayList;
import java.util.Comparator;
import net.minecraft.block.CactusBlock;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.EnderChestBlock;
import net.minecraft.block.FenceBlock;
import net.minecraft.block.PaneBlock;
import net.minecraft.block.PistonBlock;
import net.minecraft.block.PistonExtensionBlock;
import net.minecraft.block.PistonHeadBlock;
import net.minecraft.block.SkullBlock;
import net.minecraft.block.SlabBlock;
import net.minecraft.block.StainedGlassBlock;
import net.minecraft.block.StairsBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.block.WallBlock;
import net.minecraft.util.math.BlockPos;

public class Type048 implements ClientAccess {
   private static final Vector3[] field_7dMV = new Vector3[]{
      new Vector3(1.0, 0.0, 0.0), new Vector3(-1.0, 0.0, 0.0), new Vector3(0.0, 0.0, 1.0), new Vector3(0.0, 0.0, -1.0)
   };
   private final Vector3 bbD04d;
   private final Vector3 yw99K;
   private final ArrayList<Type048.Hub> qV0w = new ArrayList<>();
   private final ArrayList<Type048.Hub> BFZ0 = new ArrayList<>();
   private ArrayList<Vector3> field_4x65xMv48 = new ArrayList<>();

   public Type048(Vector3 var1, Vector3 var2) {
      this.bbD04d = var1.addVector(0.0, 0.0, 0.0).floor();
      this.yw99K = var2.addVector(0.0, 0.0, 0.0).floor();
   }

   public static boolean method977(Vector3 var0, boolean var1) {
      return method978((int)var0.x(), (int)var0.y(), (int)var0.z(), var1);
   }

   public static boolean method978(int var0, int var1, int var2, boolean var3) {
      BlockPos blockpos = new BlockPos(var0, var1, var2);
      BlockPos blockpos1 = new BlockPos(var0, var1 + 1, var2);
      BlockPos blockpos2 = new BlockPos(var0, var1 - 1, var2);
      boolean flag;
      if (!yLKh(blockpos) && !yLKh(blockpos1) && (yLKh(blockpos2) || !var3) && method979(blockpos2)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private static boolean yLKh(BlockPos var0) {
      boolean flag;
      if ((mc.world.getBlockState(var0).shapeCache == null || !mc.world.getBlockState(var0).shapeCache.isFullCube)
         && !(mc.world.getBlockState(var0).getBlock() instanceof SlabBlock)
         && !(mc.world.getBlockState(var0).getBlock() instanceof StairsBlock)
         && !(mc.world.getBlockState(var0).getBlock() instanceof CactusBlock)
         && !(mc.world.getBlockState(var0).getBlock() instanceof ChestBlock)
         && !(mc.world.getBlockState(var0).getBlock() instanceof EnderChestBlock)
         && !(mc.world.getBlockState(var0).getBlock() instanceof SkullBlock)
         && !(mc.world.getBlockState(var0).getBlock() instanceof PaneBlock)
         && !(mc.world.getBlockState(var0).getBlock() instanceof FenceBlock)
         && !(mc.world.getBlockState(var0).getBlock() instanceof WallBlock)
         && !(mc.world.getBlockState(var0).getBlock() instanceof StainedGlassBlock)
         && !(mc.world.getBlockState(var0).getBlock() instanceof PistonBlock)
         && !(mc.world.getBlockState(var0).getBlock() instanceof PistonExtensionBlock)
         && !(mc.world.getBlockState(var0).getBlock() instanceof PistonHeadBlock)
         && !(mc.world.getBlockState(var0).getBlock() instanceof StainedGlassBlock)
         && !(mc.world.getBlockState(var0).getBlock() instanceof TrapdoorBlock)) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   private static boolean method979(BlockPos var0) {
      boolean flag;
      if (!(mc.world.getBlockState(var0).getBlock() instanceof FenceBlock) && !(mc.world.getBlockState(var0).getBlock() instanceof WallBlock)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public ArrayList<Vector3> method820() {
      return this.field_4x65xMv48;
   }

   public void method980() {
      this.method981(1000, 4);
   }

   public void method981(int var1, int var2) {
      this.field_4x65xMv48.clear();
      this.BFZ0.clear();
      ArrayList arraylist = new ArrayList();
      arraylist.add(this.bbD04d);
      this.BFZ0.add(new Type048.Hub(this.bbD04d, null, arraylist, this.bbD04d.squareDistanceTo(this.yw99K), 0.0, 0.0));

      label52:
      for (int i = 0; i < var1; i++) {
         this.BFZ0.sort(new Type048.CompareHub());
         int j = 0;
         if (this.BFZ0.isEmpty()) {
            break;
         }

         for (Type048.Hub type048$hub : new ArrayList<>(this.BFZ0)) {
            if (++j <= var2) {
               this.BFZ0.remove(type048$hub);
               this.qV0w.add(type048$hub);

               for (Vector3 vector31 : field_7dMV) {
                  Vector3 vector32 = type048$hub.method816().add(vector31).floor();
                  if (method977(vector32, false) && this.method983(type048$hub, vector32, 0.0)) {
                     break label52;
                  }
               }

               Vector3 vector33 = type048$hub.method816().addVector(0.0, 1.0, 0.0).floor();
               Vector3 vector3;
               if (method977(vector33, false) && this.method983(type048$hub, vector33, 0.0)
                  || method977(vector3 = type048$hub.method816().addVector(0.0, -1.0, 0.0).floor(), false) && this.method983(type048$hub, vector3, 0.0)) {
                  break label52;
               }
            }
         }
      }

      this.qV0w.sort(new Type048.CompareHub());
      this.field_4x65xMv48 = this.qV0w.getFirst().method820();
   }

   public Type048.Hub method982(Vector3 var1) {
      for (Type048.Hub type048$hub : this.qV0w) {
         if (type048$hub.method816().x() == var1.x() && type048$hub.method816().y() == var1.y() && type048$hub.method816().z() == var1.z()) {
            return type048$hub;
         }
      }

      for (Type048.Hub type048$hub1 : this.BFZ0) {
         if (type048$hub1.method816().x() == var1.x() && type048$hub1.method816().y() == var1.y() && type048$hub1.method816().z() == var1.z()) {
            return type048$hub1;
         }
      }

      return null;
   }

   public boolean method983(Type048.Hub var1, Vector3 var2, double var3) {
      Type048.Hub type048$hub = this.method982(var2);
      double d0 = var3;
      if (var1 != null) {
         d0 = var3 + var1.method825();
      }

      if (type048$hub == null) {
         double d1 = 9.0;
         if (var2.x() == this.yw99K.x() && var2.y() == this.yw99K.y() && var2.z() == this.yw99K.z() || var2.squareDistanceTo(this.yw99K) <= d1) {
            this.field_4x65xMv48.clear();
            this.field_4x65xMv48 = var1.method820();
            this.field_4x65xMv48.add(var2);
            return true;
         }

         ArrayList arraylist = new ArrayList<>(var1.method820());
         arraylist.add(var2);
         this.BFZ0.add(new Type048.Hub(var2, var1, arraylist, var2.squareDistanceTo(this.yw99K), var3, d0));
      } else if (type048$hub.method823() > var3) {
         ArrayList arraylist1 = new ArrayList<>(var1.method820());
         arraylist1.add(var2);
         type048$hub.method817(var2);
         type048$hub.method819(var1);
         type048$hub.method821(arraylist1);
         type048$hub.method822(var2.squareDistanceTo(this.yw99K));
         type048$hub.method824(var3);
         type048$hub.method826(d0);
      }

      return false;
   }

   public static class CompareHub implements Comparator<Type048.Hub> {
      public int compare(Type048.Hub var1, Type048.Hub var2) {
         return (int)(var1.wiNR() + var1.method825() - (var2.wiNR() + var2.method825()));
      }
   }

   public static class Hub {
      private Vector3 hm20Hjme;
      private Type048.Hub R201C;
      private ArrayList<Vector3> TPxZ3;
      private double field_5D8fN6BA7;
      private double KB5WS;
      private double field_336ejdS29;

      public Hub(Vector3 var1, Type048.Hub var2, ArrayList<Vector3> var3, double var4, double var6, double var8) {
         this.hm20Hjme = var1;
         this.R201C = var2;
         this.TPxZ3 = var3;
         this.field_5D8fN6BA7 = var4;
         this.KB5WS = var6;
         this.field_336ejdS29 = var8;
      }

      public Vector3 method816() {
         return this.hm20Hjme;
      }

      public void method817(Vector3 var1) {
         this.hm20Hjme = var1;
      }

      public Type048.Hub method818() {
         return this.R201C;
      }

      public void method819(Type048.Hub var1) {
         this.R201C = var1;
      }

      public ArrayList<Vector3> method820() {
         return this.TPxZ3;
      }

      public void method821(ArrayList<Vector3> var1) {
         this.TPxZ3 = var1;
      }

      public double wiNR() {
         return this.field_5D8fN6BA7;
      }

      public void method822(double var1) {
         this.field_5D8fN6BA7 = var1;
      }

      public double method823() {
         return this.KB5WS;
      }

      public void method824(double var1) {
         this.KB5WS = var1;
      }

      public double method825() {
         return this.field_336ejdS29;
      }

      public void method826(double var1) {
         this.field_336ejdS29 = var1;
      }
   }
}
