package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientAccess;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class Type084 implements ClientAccess {
   public static HitResult method1792(float var0, float var1, double var2, double var4, double var6) {
      HitResult hitresult = method1793(5.0, var0, var1, var2, var4, var6);
      Vec3d vec3d = new Vec3d(var2, var4, var6);
      double d0 = 25.0;
      if (hitresult != null) {
         d0 = hitresult.getPos().squaredDistanceTo(vec3d);
      }

      float f1 = var0;
      float f = var1;
      Vec3d vec3d1 = method1794((long)Float.floatToRawIntBits(f) << 32 | Float.floatToRawIntBits(f1) & 4294967295L);
      Vec3d vec3d2 = vec3d.add(vec3d1.x * 5.0, vec3d1.y * 5.0, vec3d1.z * 5.0);
      EntityHitResult entityhitresult = ProjectileUtil.raycast(
         mc.player,
         vec3d,
         vec3d2,
         new Box(var2 - 0.3, var4, var6 - 0.3, var2 + 0.3, var4 + 1.8, var6 + 0.3).stretch(vec3d1.multiply(5.0)).expand(1.0, 1.0, 1.0),
         var0x -> {
            boolean flag;
            if (!var0x.isSpectator() && var0x.canHit()) {
               flag = true;
            } else {
               flag = false;
            }

            return flag;
         },
         d0
      );
      if (entityhitresult != null) {
         Entity entity = entityhitresult.getEntity();
         Vec3d vec3d3 = entityhitresult.getPos();
         double d1 = vec3d.squaredDistanceTo(vec3d3);
         if ((d1 < d0 || hitresult == null) && entity instanceof LivingEntity) {
            return entityhitresult;
         }
      }

      return hitresult;
   }

   public static HitResult method1793(double var0, float var2, float var3, double var4, double var6, double var8) {
      Vec3d vec3d = new Vec3d(var4, var6, var8);
      float f1 = var2;
      float f = var3;
      Vec3d vec3d1 = method1794((long)Float.floatToRawIntBits(f) << 32 | Float.floatToRawIntBits(f1) & 4294967295L);
      Vec3d vec3d2 = vec3d.add(vec3d1.x * var0, vec3d1.y * var0, vec3d1.z * var0);
      return mc.world.raycast(new RaycastContext(vec3d, vec3d2, ShapeType.OUTLINE, FluidHandling.NONE, mc.player));
   }

   private static Vec3d method1794(long var0) {
      float f1 = Float.intBitsToFloat((int)(var0 >> 32));
      float var1 = Float.intBitsToFloat((int)var0);
      float f = f1;
      return new Vec3d(
         MathHelper.sin(-var1 * (float) (Math.PI / 180.0)) * MathHelper.cos(f * (float) (Math.PI / 180.0)),
         -MathHelper.sin(f * (float) (Math.PI / 180.0)),
         MathHelper.cos(-var1 * (float) (Math.PI / 180.0)) * MathHelper.cos(f * (float) (Math.PI / 180.0))
      );
   }
}
