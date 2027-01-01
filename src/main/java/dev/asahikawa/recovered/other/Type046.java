package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.module.AntiCheatModule;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.screen.option.GameOptionsScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.MaceItem;
import net.minecraft.item.SwordItem;
import net.minecraft.item.TridentItem;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class Type046 implements ClientAccess {
   public static boolean IJOI2() {
      boolean flag;
      if (mc.currentScreen != null
         && !(mc.currentScreen instanceof GameOptionsScreen)
         && !(mc.currentScreen instanceof OptionsScreen)
         && !(mc.currentScreen instanceof Type033)
         && !(mc.currentScreen instanceof ChatScreen)
         && !(mc.currentScreen instanceof InventoryScreen)
         && !(mc.currentScreen instanceof Type050)
         && !(mc.currentScreen instanceof GameMenuScreen)) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public static boolean method936(PlayerEntity var0) {
      boolean flag;
      if (!(var0.getMainHandStack().getItem() instanceof SwordItem)
         && !(var0.getMainHandStack().getItem() instanceof AxeItem)
         && !(var0.getMainHandStack().getItem() instanceof MaceItem)
         && !(var0.getMainHandStack().getItem() instanceof TridentItem)) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public static boolean method937(PlayerEntity var0) {
      return Type083.method1782(var0, var0.getBoundingBox());
   }

   public static boolean method938() {
      return method937(mc.player);
   }

   public static int method939(ItemStack var0) {
      return var0.getDamage() == var0.getMaxDamage() ? 100 : (int)((var0.getMaxDamage() - var0.getDamage()) / Math.max(0.1, var0.getMaxDamage()) * 100.0);
   }

   public static boolean method940(PlayerEntity var0, int var1) {
      for (ItemStack itemstack : var0.getArmorItems()) {
         if (itemstack == null || itemstack.isEmpty()) {
            return true;
         }

         if (method939(itemstack) < var1) {
            return true;
         }
      }

      return false;
   }

   public static float method941(Entity var0) {
      if (var0.isLiving()) {
         LivingEntity livingentity = (LivingEntity)var0;
         return livingentity.getHealth() + livingentity.getAbsorptionAmount();
      } else {
         return 0.0F;
      }
   }

   public static BlockPos method942(Entity var0) {
      return new Type008(var0.getPos());
   }

   public static BlockPos method943(boolean var0) {
      return new Type008(mc.player.getPos(), var0);
   }

   public static BlockPos method944(Entity var0, boolean var1) {
      return new Type008(var0.getPos(), var1);
   }

   public static boolean method945(BlockPos var0, Direction var1) {
      Vec3d vec3d = var0.toCenterPos().add(var1.getVector().getX() * 0.5, var1.getVector().getY() * 0.5, var1.getVector().getZ() * 0.5);
      BlockHitResult blockhitresult = mc.world.raycast(new RaycastContext(mc.player.getEyePos(), vec3d, ShapeType.COLLIDER, FluidHandling.NONE, mc.player));
      boolean flag;
      if (blockhitresult != null && blockhitresult.getType() != Type.MISS) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public static void method946(Hand var0, Enum054 var1) {
      switch (var1) {
         case All:
            mc.player.swingHand(var0);
            break;
         case Client:
            mc.player.swingHand(var0, false);
            break;
         case Server:
            mc.getNetworkHandler().sendPacket(new HandSwingC2SPacket(var0));
      }
   }

   public static void method947() {
      if (AntiCheatModule.INSTANCE.closeScreen.getValue()) {
         mc.getNetworkHandler().sendPacket(new CloseHandledScreenC2SPacket(mc.player.currentScreenHandler.syncId));
      }
   }
}
