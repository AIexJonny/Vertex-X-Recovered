package dev.asahikawa.recovered.other;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.module.AntiCheatModule;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class Type036 implements ClientAccess {
   public static final Stopwatch h3Drp7 = new Stopwatch();
   public static boolean field_8uOxMi13 = false;
   public static BlockPos haI3H;
   public static BlockState ntS5 = Blocks.AIR.getDefaultState();

   public static List<PlayerEntity> method761(double var0) {
      ArrayList arraylist = new ArrayList();

      for (AbstractClientPlayerEntity abstractclientplayerentity : Frog.THREAD.method230()) {
         if (method767(abstractclientplayerentity, var0)) {
            arraylist.add(abstractclientplayerentity);
         }
      }

      return arraylist;
   }

   public static void method762(BlockPos var0, boolean var1, boolean var2) {
      method763(new Box(var0), var1, var2);
   }

   public static void method763(Box var0, boolean var1, boolean var2) {
      for (EndCrystalEntity endcrystalentity : Type083.method1747(var0)) {
         method764(endcrystalentity, var1, var2);
      }
   }

   public static void method764(Entity var0, boolean var1, boolean var2) {
      if (h3Drp7.passedMillis((long)(AntiCheatModule.INSTANCE.breakDelay.getValue() * 1000.0))) {
         if (!var2 || !mc.player.isUsingItem()) {
            method765(var0, var1);
         }
      }
   }

   public static void method765(Entity var0, boolean var1) {
      if (var0 != null) {
         Vec3d vec3d = Type020.method490(mc.player.getEyePos(), var0.getBoundingBox());
         if (mc.player.getEyePos().distanceTo(vec3d) > AntiCheatModule.INSTANCE.interactEntityRange.getValue()) {
            return;
         }

         h3Drp7.reset();
         if (var1 && AntiCheatModule.INSTANCE.attackRotation.getValue()) {
            Frog.ROTATION.method1560(vec3d);
         }

         mc.getNetworkHandler().sendPacket(PlayerInteractEntityC2SPacket.attack(var0, mc.player.isSneaking()));
         mc.player.resetLastAttackedTicks();
         Type046.method946(Hand.MAIN_HAND, AntiCheatModule.INSTANCE.attackSwing.getValue());
         if (var1 && AntiCheatModule.INSTANCE.attackRotation.getValue()) {
            Frog.ROTATION.method1559();
         }
      }
   }

   public static boolean method766(Entity var0, double var1) {
      return !method767(var0, var1);
   }

   public static boolean method767(Entity var0, double var1) {
      PlayerEntity playerentity;
      boolean flag = var0 == null
         || !var0.isAlive()
         || var0.equals(mc.player)
         || var0 instanceof PlayerEntity && Frog.FRIEND.method1585(playerentity = (PlayerEntity)var0)
         || mc.player.getPos().distanceTo(var0.getPos()) > var1;
      return !flag;
   }

   public static boolean method768(Entity var0) {
      PlayerEntity playerentity;
      boolean flag1;
      if (var0 != null
         && var0.isAlive()
         && !var0.equals(mc.player)
         && (!(var0 instanceof PlayerEntity) || !Frog.FRIEND.method1585(playerentity = (PlayerEntity)var0))) {
         flag1 = false;
      } else {
         flag1 = true;
      }

      boolean flag = flag1;
      boolean flag2;
      if (!flag) {
         flag2 = true;
      } else {
         flag2 = false;
      }

      return flag2;
   }

   public static PlayerEntity method769(double var0) {
      PlayerEntity playerentity = null;

      for (PlayerEntity playerentity1 : method761(var0)) {
         if (playerentity == null) {
            playerentity = playerentity1;
         } else if (mc.player.squaredDistanceTo(playerentity1.getPos()) < mc.player.squaredDistanceTo(playerentity)) {
            playerentity = playerentity1;
         }
      }

      return playerentity;
   }
}
