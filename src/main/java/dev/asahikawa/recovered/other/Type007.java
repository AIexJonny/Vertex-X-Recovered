package dev.asahikawa.recovered.other;

import dev.asahikawa.asm.accessors.IEntity;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.module.AntiCheatModule;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class Type007 implements ClientAccess {
   public static Vec3d method166(PlayerEntity var0, int var1) {
      return var1 <= 0
         ? var0.getPos()
         : method167(
            var0,
            AntiCheatModule.INSTANCE.maxMotionY.getValue(),
            AntiCheatModule.INSTANCE.predict.getInt(),
            AntiCheatModule.INSTANCE.simulation.getInt(),
            AntiCheatModule.INSTANCE.step.getValue(),
            AntiCheatModule.INSTANCE.doubleStep.getValue(),
            AntiCheatModule.INSTANCE.jump.getValue(),
            AntiCheatModule.INSTANCE.inBlockPause.getValue()
         );
   }

   public static Vec3d method167(PlayerEntity var0, double var1, int var3, int var4, boolean var5, boolean var6, boolean var7, boolean var8) {
      if (var8 && Type083.method1782(var0, var0.getBoundingBox())) {
         return var0.getPos();
      }

      double d0;
      double d1;
      double d2;
      if (AntiCheatModule.INSTANCE.motion.is(AntiCheatModule.Motion.Position)) {
         d2 = var0.getX() - var0.prevX;
         d1 = var0.getY() - var0.prevY;
         d0 = var0.getZ() - var0.prevZ;
         if (d1 > var1) {
            d1 = var1;
         }
      } else {
         d2 = var0.getVelocity().x;
         d1 = var0.getVelocity().y;
         d0 = var0.getVelocity().z;
      }

      double d3 = d2;
      double d4 = d1;
      double d5 = d0;
      double d6 = var0.getX();
      double d7 = var0.getY();
      double d8 = var0.getZ();
      Vec3d vec3d = new Vec3d(d6, d7, d8);
      if (d3 == 0.0 && d4 == 0.0 && d5 == 0.0) {
         return vec3d;
      }

      for (int i = 0; i < var3; i++) {
         vec3d = new Vec3d(d6, d7, d8);
         boolean flag = false;
         boolean flag1 = false;
         int j = var4;

         label146:
         while (true) {
            if (j >= 0) {
               int k = var4;

               label141:
               while (true) {
                  if (k < 0) {
                     j--;
                     continue label146;
                  }

                  double d9 = (double)k / var4;
                  double d10 = (double)j / var4;
                  if (method168(vec3d.add(d3 * d9, d4 * d10, d5 * d9), var0)) {
                     if (Math.abs(d3 * d9) + Math.abs(d5 * d9) + Math.abs(d4 * d10) <= 0.05) {
                        if (var5 && !method168(vec3d.add(d2, 0.0, d0), var0) && method168(vec3d.add(d2, 1.1, d0), var0)) {
                           d7 += 1.05;
                           d4 = 0.03;

                           for (int j1 = var4; j1 >= 0; j1--) {
                              for (int k1 = var4; k1 >= 0; k1--) {
                                 double d13 = (double)k1 / var4;
                                 double d14 = (double)j1 / var4;
                                 if (method168(vec3d.add(d3 * d13, d4 * d14, d5 * d13), var0)) {
                                    flag = true;
                                    d6 += d3 * d13;
                                    d8 += d5 * d13;
                                    if (j1 > 0) {
                                       d7 += d4 * d14;
                                       flag1 = true;
                                    }
                                    break label141;
                                 }
                              }
                           }

                           return vec3d;
                        } else {
                           if (!var6 || method168(vec3d.add(d2, 0.0, d0), var0) || !method168(vec3d.add(d2, 2.1, d0), var0)) {
                              return vec3d;
                           }

                           d7 += 2.05;
                           d4 = 0.03;

                           for (int l = var4; l >= 0; l--) {
                              for (int i1 = var4; i1 >= 0; i1--) {
                                 double d11 = (double)i1 / var4;
                                 double d12 = (double)l / var4;
                                 if (method168(vec3d.add(d3 * d11, d4 * d12, d5 * d11), var0)) {
                                    flag = true;
                                    d6 += d3 * d11;
                                    d8 += d5 * d11;
                                    if (l > 0) {
                                       d7 += d4 * d12;
                                       flag1 = true;
                                    }
                                    break label141;
                                 }
                              }
                           }

                           return vec3d;
                        }
                     } else {
                        flag = true;
                        d6 += d3 * d9;
                        d8 += d5 * d9;
                        if (j > 0) {
                           d7 += d4 * d10;
                           flag1 = true;
                        }
                        break;
                     }
                  }

                  k--;
               }
            }

            if (!flag) {
               return vec3d;
            }

            if (!var0.isFallFlying()) {
               d3 *= 0.99;
               d5 *= 0.99;
               d4 *= 0.99;
               d4 -= 0.05F;
            }

            if (!flag1) {
               if (var0.isOnGround()) {
                  d3 = d2;
                  d5 = d0;
                  d4 = 0.0;
               } else if (var7) {
                  d3 = d2;
                  d5 = d0;
                  d4 = 0.333;
               } else {
                  d4 = 0.0;
               }
            }
            break;
         }
      }

      return vec3d;
   }

   public static boolean method168(Vec3d var0, PlayerEntity var1) {
      boolean flag;
      if (Type083.method1782(var1, ((IEntity)var1).getDimensions().getBoxAt(var0)) && !new Box(new Type008(var0)).intersects(var1.getBoundingBox())) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }
}
