package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.module.AntiCheatModule;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PickFromInventoryC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.screen.slot.SlotActionType;

public class Type082 implements ClientAccess {
   static int field_1g6PAoU53 = -1;
   static int zEu669 = -1;

   public static void fre9(int var0, int var1) {
      if (var0 == field_1g6PAoU53) {
         fre9(zEu669);
         field_1g6PAoU53 = -1;
         zEu669 = -1;
      } else if (var0 - 36 != var1) {
         if (Type046.IJOI2()) {
            if (AntiCheatModule.INSTANCE.pickSwap.getValue()) {
               if (var0 - 36 >= 0) {
                  field_1g6PAoU53 = var0;
                  zEu669 = var1;
                  fre9(var0 - 36);
                  return;
               }

               mc.getNetworkHandler().sendPacket(new PickFromInventoryC2SPacket(var0));
            } else {
               mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, var0, var1, SlotActionType.SWAP, mc.player);
               mc.player.getInventory().updateItems();
            }
         }
      }
   }

   public static void fre9(int var0) {
      mc.player.getInventory().selectedSlot = var0;
      mc.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(var0));
   }

   public static int method1709(Item var0) {
      for (int i = 0; i < 9; i++) {
         Item item = mc.player.getInventory().getStack(i).getItem();
         if (Item.getRawId(item) == Item.getRawId(var0)) {
            return i;
         }
      }

      return -1;
   }

   public static int method1727() {
      for (int i = 0; i < 9; i++) {
         if (mc.player.getInventory().getStack(i).getComponents().contains(DataComponentTypes.FOOD)) {
            return i;
         }
      }

      return -1;
   }

   public static int method1728(StatusEffect var0) {
      int i = 0;

      for (int j = 35; j >= 0; j--) {
         ItemStack itemstack = mc.player.getInventory().getStack(j);
         if (Item.getRawId(itemstack.getItem()) == Item.getRawId(Items.SPLASH_POTION)) {
            PotionContentsComponent potioncontentscomponent = (PotionContentsComponent)itemstack.getOrDefault(
               DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT
            );

            for (StatusEffectInstance statuseffectinstance : potioncontentscomponent.getEffects()) {
               if (statuseffectinstance.getEffectType().value() == var0) {
                  i += itemstack.getCount();
               }
            }
         }
      }

      return i;
   }

   public static int method869(Class<?> var0) {
      int i = 0;

      for (Entry entry : method1733().entrySet()) {
         if (((ItemStack)entry.getValue()).getItem() instanceof BlockItem && var0.isInstance(((BlockItem)((ItemStack)entry.getValue()).getItem()).getBlock())) {
            i += ((ItemStack)entry.getValue()).getCount();
         }
      }

      return i;
   }

   public static int method868(Item var0) {
      int i = 0;

      for (Entry entry : method1733().entrySet()) {
         if (((ItemStack)entry.getValue()).getItem() == var0) {
            i += ((ItemStack)entry.getValue()).getCount();
         }
      }

      if (mc.player.getOffHandStack().getItem() == var0) {
         i += mc.player.getOffHandStack().getCount();
      }

      return i;
   }

   public static int method1234(Class<?> var0) {
      for (int i = 0; i < 9; i++) {
         ItemStack itemstack = mc.player.getInventory().getStack(i);
         if (itemstack != ItemStack.EMPTY) {
            if (var0.isInstance(itemstack.getItem())) {
               return i;
            }

            if (itemstack.getItem() instanceof BlockItem && var0.isInstance(((BlockItem)itemstack.getItem()).getBlock())) {
               return i;
            }
         }
      }

      return -1;
   }

   public static int method1729(Class<?> var0) {
      if (AntiCheatModule.INSTANCE.priorHotbar.getValue()) {
         for (int i = 0; i < 36; i++) {
            ItemStack itemstack = mc.player.getInventory().getStack(i);
            if (itemstack != ItemStack.EMPTY) {
               if (var0.isInstance(itemstack.getItem())) {
                  int j;
                  if (i < 9) {
                     j = i + 36;
                  } else {
                     j = i;
                  }

                  return j;
               }

               if (itemstack.getItem() instanceof BlockItem && var0.isInstance(((BlockItem)itemstack.getItem()).getBlock())) {
                  int k;
                  if (i < 9) {
                     k = i + 36;
                  } else {
                     k = i;
                  }

                  return k;
               }
            }
         }
      } else {
         for (int j1 = 35; j1 >= 0; j1--) {
            ItemStack itemstack1 = mc.player.getInventory().getStack(j1);
            if (itemstack1 != ItemStack.EMPTY) {
               if (var0.isInstance(itemstack1.getItem())) {
                  int l;
                  if (j1 < 9) {
                     l = j1 + 36;
                  } else {
                     l = j1;
                  }

                  return l;
               }

               if (itemstack1.getItem() instanceof BlockItem && var0.isInstance(((BlockItem)itemstack1.getItem()).getBlock())) {
                  int i1;
                  if (j1 < 9) {
                     i1 = j1 + 36;
                  } else {
                     i1 = j1;
                  }

                  return i1;
               }
            }
         }
      }

      return -1;
   }

   public static int method108(Block var0) {
      for (int i = 0; i < 9; i++) {
         ItemStack itemstack = mc.player.getInventory().getStack(i);
         if (itemstack != ItemStack.EMPTY && itemstack.getItem() instanceof BlockItem && ((BlockItem)itemstack.getItem()).getBlock() == var0) {
            return i;
         }
      }

      return -1;
   }

   public static int xgUYAXiuD() {
      for (int i = 0; i < 9; i++) {
         ItemStack itemstack = mc.player.getInventory().getStack(i);
         if (!(itemstack.getItem() instanceof BlockItem)) {
            return i;
         }
      }

      return -1;
   }

   public static int method1730() {
      for (int i = 0; i < 9; i++) {
         ItemStack itemstack = mc.player.getInventory().getStack(i);
         if (itemstack.getItem() instanceof BlockItem
            && !Type083.method1780(Block.getBlockFromItem(itemstack.getItem()))
            && ((BlockItem)itemstack.getItem()).getBlock() != Blocks.COBWEB) {
            return i;
         }
      }

      return -1;
   }

   public static int method1731(Block var0) {
      return method433(var0.asItem());
   }

   public static int method433(Item var0) {
      if (AntiCheatModule.INSTANCE.priorHotbar.getValue()) {
         return method1732(var0.asItem());
      }

      for (int i = 35; i >= 0; i--) {
         ItemStack itemstack = mc.player.getInventory().getStack(i);
         if (itemstack.getItem() == var0) {
            int j;
            if (i < 9) {
               j = i + 36;
            } else {
               j = i;
            }

            return j;
         }
      }

      return -1;
   }

   public static int method1732(Item var0) {
      for (int i = 0; i < 36; i++) {
         ItemStack itemstack = mc.player.getInventory().getStack(i);
         if (itemstack.getItem() == var0) {
            int j;
            if (i < 9) {
               j = i + 36;
            } else {
               j = i;
            }

            return j;
         }
      }

      return -1;
   }

   public static Map<Integer, ItemStack> method1733() {
      HashMap hashmap = new HashMap();

      for (int i = 0; i <= 35; i++) {
         hashmap.put(i, mc.player.getInventory().getStack(i));
      }

      return hashmap;
   }
}
