package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientAccess;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class Type056 implements ClientAccess {
   public static float method1349(BlockPos var0, LivingEntity var1, LivingEntity var2) {
      return Type009.method237(var1, var2, var0.toCenterPos());
   }

   public static float method1350(Vec3d var0, LivingEntity var1, LivingEntity var2, float var3) {
      return Type009.method240(var1, var2, var0, var3 * 2.0F);
   }
}
