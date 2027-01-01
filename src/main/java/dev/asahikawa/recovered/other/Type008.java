package dev.asahikawa.recovered.other;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class Type008 extends BlockPos {
   public Type008(double var1, double var3, double var5) {
      super(MathHelper.floor(var1), MathHelper.floor(var3), MathHelper.floor(var5));
   }

   public Type008(double var1, double var3, double var5, boolean var7) {
      this(var1, var3 + (var7 ? 0.3 : 0.0), var5);
   }

   public Type008(Vec3d var1) {
      this(var1.x, var1.y, var1.z);
   }

   public Type008(Vec3d var1, boolean var2) {
      this(var1.x, var1.y, var1.z, var2);
   }
}
