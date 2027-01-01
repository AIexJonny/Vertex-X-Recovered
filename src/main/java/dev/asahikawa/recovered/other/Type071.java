package dev.asahikawa.recovered.other;

import dev.asahikawa.asm.accessors.IVec3d;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.module.HoleSnapModule;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

public class Type071 implements ClientAccess {
   public static boolean method1546() {
      boolean flag;
      if (mc.player.input.movementForward == 0.0 && mc.player.input.movementSideways == 0.0 && !HoleSnapModule.INSTANCE.isEnabled()) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public static boolean method358() {
      boolean flag;
      if (mc.player.getVelocity().getX() == 0.0 && mc.player.isOnGround() && mc.player.getVelocity().getZ() == 0.0) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public static boolean method1547() {
      return mc.player.input.jumping;
   }

   public static double method1548() {
      double d0 = mc.player.getX() - mc.player.prevX;
      double d1 = mc.player.getZ() - mc.player.prevZ;
      return Math.sqrt(d0 * d0 + d1 * d1);
   }

   public static double method1549() {
      double d0 = 0.0;
      if (mc.player.hasStatusEffect(StatusEffects.JUMP_BOOST)) {
         int i = ((StatusEffectInstance)mc.player.getActiveStatusEffects().get(StatusEffects.JUMP_BOOST)).getAmplifier();
         d0 += (i + 1) * 0.1;
      }

      return d0;
   }

   public static double[] method1550(double var0) {
      float f = mc.player.input.movementForward;
      float f1 = mc.player.input.movementSideways;
      float f3 = f1;
      float f2 = f;
      double d0 = var0;
      return method1551(d0, (long)Float.floatToRawIntBits(f2) << 32 | Float.floatToRawIntBits(f3) & 4294967295L);
   }

   private static double[] method1551(double var0, long var2) {
      float f2 = Float.intBitsToFloat((int)(var2 >> 32));
      float var3 = Float.intBitsToFloat((int)var2);
      float f1 = f2;
      float f = mc.player.prevYaw + (mc.player.getYaw() - mc.player.prevYaw) * mc.getRenderTickCounter().getTickDelta(true);
      if (f1 != 0.0F) {
         if (var3 > 0.0F) {
            f += f1 > 0.0F ? -45 : 45;
         } else if (var3 < 0.0F) {
            f += f1 > 0.0F ? 45 : -45;
         }

         var3 = 0.0F;
         if (f1 > 0.0F) {
            f1 = 1.0F;
         } else if (f1 < 0.0F) {
            f1 = -1.0F;
         }
      }

      double d0 = Math.sin(Math.toRadians(f + 90.0F));
      double d1 = Math.cos(Math.toRadians(f + 90.0F));
      double d2 = f1 * var0 * d1 + var3 * var0 * d0;
      double d3 = f1 * var0 * d0 - var3 * var0 * d1;
      return new double[]{d2, d3};
   }

   public static double method1552() {
      return mc.player.getVelocity().x;
   }

   public static void method1553(double var0) {
      ((IVec3d)mc.player.getVelocity()).setX(var0);
   }

   public static double method1554() {
      return mc.player.getVelocity().y;
   }

   public static void method1555(double var0) {
      ((IVec3d)mc.player.getVelocity()).setY(var0);
   }

   public static double fre9() {
      return mc.player.getVelocity().z;
   }

   public static void method1556(double var0) {
      ((IVec3d)mc.player.getVelocity()).setZ(var0);
   }

   public static double method1557(boolean var0) {
      double d0 = 0.2873;
      return method1558(var0, d0);
   }

   public static double method1558(boolean var0, double var1) {
      if (mc.player.hasStatusEffect(StatusEffects.SPEED)) {
         int i = ((StatusEffectInstance)mc.player.getActiveStatusEffects().get(StatusEffects.SPEED)).getAmplifier();
         var1 *= 1.0 + 0.2 * (i + 1);
      }

      if (var0 && mc.player.hasStatusEffect(StatusEffects.SLOWNESS)) {
         int j = ((StatusEffectInstance)mc.player.getActiveStatusEffects().get(StatusEffects.SLOWNESS)).getAmplifier();
         var1 /= 1.0 + 0.2 * (j + 1);
      }

      if (mc.player.isSneaking()) {
         var1 /= 5.0;
      }

      return var1;
   }
}
