package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientAccess;
import java.math.BigDecimal;
import java.math.RoundingMode;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class Type020 implements ClientAccess {
   public static float method475(float var0, float var1, float var2) {
      float f;
      if (var0 < var1) {
         f = var1;
      } else {
         f = Math.min(var0, var2);
      }

      return f;
   }

   public static double method476(double var0, double var2, double var4) {
      return var0 < var2 ? var2 : Math.min(var0, var4);
   }

   public static double method477(double var0, int var2) {
      BigDecimal bigdecimal = new BigDecimal(var0);
      bigdecimal = bigdecimal.setScale(var2, RoundingMode.HALF_UP);
      return bigdecimal.doubleValue();
   }

   public static double method478(double var0) {
      return var0 * var0;
   }

   public static float method479(float var0, float var1) {
      return (float)(Math.random() * (var1 - var0) + var0);
   }

   public static double method480(double var0, double var2) {
      return (float)(Math.random() * (var2 - var0) + var0);
   }

   public static float method481(float var0) {
      return (float)(var0 * Math.PI / 180.0);
   }

   public static double method482(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   public static float method483(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   public static Direction method484(float var0, float var1) {
      float f = var1 * (float) (Math.PI / 180.0);
      float f1 = -var0 * (float) (Math.PI / 180.0);
      float f2 = MathHelper.sin(f);
      float f3 = MathHelper.cos(f);
      float f4 = MathHelper.sin(f1);
      float f5 = MathHelper.cos(f1);
      boolean flag3;
      if (f4 > 0.0F) {
         flag3 = true;
      } else {
         flag3 = false;
      }

      boolean flag = flag3;
      boolean flag4;
      if (f2 < 0.0F) {
         flag4 = true;
      } else {
         flag4 = false;
      }

      boolean flag1 = flag4;
      boolean flag5;
      if (f5 > 0.0F) {
         flag5 = true;
      } else {
         flag5 = false;
      }

      boolean flag2 = flag5;
      float f11;
      if (flag) {
         f11 = f4;
      } else {
         f11 = -f4;
      }

      float f6 = f11;
      float f12;
      if (flag1) {
         f12 = -f2;
      } else {
         f12 = f2;
      }

      float f7 = f12;
      float f13;
      if (flag2) {
         f13 = f5;
      } else {
         f13 = -f5;
      }

      float f8 = f13;
      float f9 = f6 * f3;
      float f10 = f8 * f3;
      Direction direction3;
      if (flag) {
         direction3 = Direction.EAST;
      } else {
         direction3 = Direction.WEST;
      }

      Direction direction1 = direction3;
      Direction direction4;
      if (flag1) {
         direction4 = Direction.UP;
      } else {
         direction4 = Direction.DOWN;
      }

      Direction direction2 = direction4;
      Direction direction5;
      if (flag2) {
         direction5 = Direction.SOUTH;
      } else {
         direction5 = Direction.NORTH;
      }

      Direction direction = direction5;
      if (f6 > f8) {
         return f7 > f9 ? direction2 : direction1;
      } else {
         return f7 > f10 ? direction2 : direction;
      }
   }

   public static Direction method485(BlockPos var0, LivingEntity var1) {
      if (Math.abs(var1.getX() - (var0.getX() + 0.5)) < 2.0 && Math.abs(var1.getZ() - (var0.getZ() + 0.5)) < 2.0) {
         double d0 = var1.getY() + var1.getEyeHeight(var1.getPose());
         if (d0 - var0.getY() > 2.0) {
            return Direction.UP;
         }

         if (var0.getY() - d0 > 0.0) {
            return Direction.DOWN;
         }
      }

      return var1.getHorizontalFacing().getOpposite();
   }

   public static Vec3d method486(Entity var0) {
      return method487(var0, mc.getRenderTickCounter().getTickDelta(true));
   }

   public static Vec3d method487(Entity var0, float var1) {
      return new Vec3d(
         var0.prevX + (var0.getX() - var0.prevX) * var1, var0.prevY + (var0.getY() - var0.prevY) * var1, var0.prevZ + (var0.getZ() - var0.prevZ) * var1
      );
   }

   public static double method260(double var0, double var2, double var4, double var6, double var8, double var10) {
      double d0 = var6 - var0;
      double d1 = var8 - var2;
      double d2 = var10 - var4;
      return Math.sqrt(d0 * d0 + d1 * d1 + d2 * d2);
   }

   public static Vec3d method488(Vec3d var0, Vec3d var1, double var2, double var4, double var6) {
      Vec3d vec3d = null;
      double d0 = var4 / 2.0;
      double d1 = Double.MAX_VALUE;
      boolean flag = var1.x < var0.x;
      boolean flag1 = var1.z < var0.z;
      double d2 = var2 * var2;
      double d3 = 0.0;

      while (d3 <= var4) {
         for (double d4 = 0.0; d4 <= d0; d4 += var6) {
            for (double d5 = 0.0; d5 <= d0; d5 += var6) {
               double d6 = var1.y + d3;
               if (d3 != 0.0 && d6 > var0.y) {
                  return vec3d;
               }

               double d7 = var1.x + (flag ? d4 : -d4);
               double d8 = var1.z + (flag1 ? d5 : -d5);
               double d9 = d7 - var0.x;
               double d10 = d6 - var0.y;
               double d11 = d8 - var0.z;
               double d12 = d9 * d9 + d10 * d10 + d11 * d11;
               double d13 = d4 + d3 + d5;
               if (d12 <= d2 && d13 < d1) {
                  d1 = d13;
                  vec3d = new Vec3d(d7, d6, d8);
               }
            }
         }

         d3 += var6;
      }

      return vec3d;
   }

   public static Vec3d method489(Vec3d var0, double var1, double var3, double var5, double var7, double var9, double var11) {
      double d0 = Math.max(var1, Math.min(var0.x, var7));
      double d1 = Math.max(var3, Math.min(var0.y, var9));
      double d2 = Math.max(var5, Math.min(var0.z, var11));
      return new Vec3d(d0, d1, d2);
   }

   public static Vec3d method490(Vec3d var0, Box var1) {
      return method489(var0, var1.minX, var1.minY, var1.minZ, var1.maxX, var1.maxY, var1.maxZ);
   }

   public static Vec3d method491(Entity var0) {
      return method490(mc.player.getEyePos(), var0.getBoundingBox());
   }
}
