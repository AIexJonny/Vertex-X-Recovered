package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type071;
import dev.asahikawa.recovered.other.Type082;
import java.util.HashMap;
import java.util.Map.Entry;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ElytraItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PickFromInventoryC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;

public class AutoArmorModule extends ClientModule {
   public static AutoArmorModule INSTANCE;
   private final EnumSetting<AutoArmorModule.EnchantPriority> head = this.register(new EnumSetting<>("Head", AutoArmorModule.EnchantPriority.Protection));
   private final EnumSetting<AutoArmorModule.EnchantPriority> body = this.register(new EnumSetting<>("Body", AutoArmorModule.EnchantPriority.Protection));
   private final EnumSetting<AutoArmorModule.EnchantPriority> tights = this.register(new EnumSetting<>("Tights", AutoArmorModule.EnchantPriority.Protection));
   private final EnumSetting<AutoArmorModule.EnchantPriority> feet = this.register(new EnumSetting<>("Feet", AutoArmorModule.EnchantPriority.Protection));
   private final BooleanSetting ignoreCurse = this.register(new BooleanSetting("IgnoreCurse", true));
   private final BooleanSetting noMove = this.register(new BooleanSetting("NoMove", false));
   private final NumberSetting delay = this.register(new NumberSetting("Delay", 3.0, 0.0, 10.0, 1.0));
   private final BooleanSetting autoElytra = this.register(new BooleanSetting("AutoElytra", true));
   private final EnumSetting<AutoArmorModule.HotbarSwapMode> hotbarSwap = this.register(new EnumSetting<>("HotbarSwap", AutoArmorModule.HotbarSwapMode.Swap));
   private final EnumSetting<AutoArmorModule.InventorySwapMode> inventorySwap = this.register(
      new EnumSetting<>("InventorySwap", AutoArmorModule.InventorySwapMode.ClickSlot)
   );
   private int ZKh1 = 0;

   public AutoArmorModule() {
      super("AutoArmor", ClientModule.Category.Player);
      this.setLocalizedName("自动穿甲");
      INSTANCE = this;
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (Type046.IJOI2()) {
         if (mc.player.playerScreenHandler == mc.player.currentScreenHandler) {
            if (!Type071.method1546() || !this.noMove.getValue()) {
               if (this.ZKh1 > 0) {
                  this.ZKh1--;
               } else {
                  this.ZKh1 = this.delay.getInt();
                  HashMap<EquipmentSlot, int[]> hashmap = new HashMap(4);
                  hashmap.put(EquipmentSlot.FEET, new int[]{36, this.method851(mc.player.getInventory().getStack(36)), -1, -1});
                  hashmap.put(EquipmentSlot.LEGS, new int[]{37, this.method851(mc.player.getInventory().getStack(37)), -1, -1});
                  hashmap.put(EquipmentSlot.CHEST, new int[]{38, this.method851(mc.player.getInventory().getStack(38)), -1, -1});
                  hashmap.put(EquipmentSlot.HEAD, new int[]{39, this.method851(mc.player.getInventory().getStack(39)), -1, -1});

                  for (int i = 0; i < 36; i++) {
                     if ((mc.player.getInventory().getStack(i).getItem() instanceof ArmorItem || mc.player.getInventory().getStack(i).getItem() == Items.ELYTRA)
                        && (
                           mc.player.getInventory().getStack(i).getItem() != Items.ELYTRA
                              || (!ElytraFlyModule.INSTANCE.isDisabled() || !this.autoElytra.getValue())
                                 && (!ElytraFlyModule.INSTANCE.isEnabled() || !ElytraFlyModule.INSTANCE.packet.getValue())
                        )) {
                        int j = this.method851(mc.player.getInventory().getStack(i));
                        EquipmentSlot equipmentslot = mc.player.getInventory().getStack(i).getItem() instanceof ElytraItem
                           ? EquipmentSlot.CHEST
                           : ((ArmorItem)mc.player.getInventory().getStack(i).getItem()).getSlotType();

                        for (Entry entry : hashmap.entrySet()) {
                           if (this.autoElytra.getValue() && ElytraFlyModule.INSTANCE.isEnabled() && entry.getKey() == EquipmentSlot.CHEST) {
                              if ((
                                    mc.player.getInventory().getStack(38).isEmpty()
                                       || !(mc.player.getInventory().getStack(38).getItem() instanceof ElytraItem)
                                       || !ElytraItem.isUsable(mc.player.getInventory().getStack(38))
                                 )
                                 && (
                                    ((int[])entry.getValue())[2] == -1
                                       || mc.player.getInventory().getStack(((int[])entry.getValue())[2]).isEmpty()
                                       || !(mc.player.getInventory().getStack(((int[])entry.getValue())[2]).getItem() instanceof ElytraItem)
                                       || !ElytraItem.isUsable(mc.player.getInventory().getStack(((int[])entry.getValue())[2]))
                                 )
                                 && !mc.player.getInventory().getStack(i).isEmpty()
                                 && mc.player.getInventory().getStack(i).getItem() instanceof ElytraItem
                                 && ElytraItem.isUsable(mc.player.getInventory().getStack(i))) {
                                 ((int[])entry.getValue())[2] = i;
                              }
                           } else if (j > 0 && entry.getKey() == equipmentslot && j > ((int[])entry.getValue())[1] && j > ((int[])entry.getValue())[3]) {
                              ((int[])entry.getValue())[2] = i;
                              ((int[])entry.getValue())[3] = j;
                           }
                        }
                     }
                  }

                  for (Entry entry1 : hashmap.entrySet()) {
                     if (((int[])entry1.getValue())[2] != -1) {
                        if (((int[])entry1.getValue())[2] < 9) {
                           switch ((AutoArmorModule.HotbarSwapMode)this.hotbarSwap.getValue()) {
                              case Swap:
                                 int l = 44 - ((int[])entry1.getValue())[0];
                                 mc.interactionManager
                                    .clickSlot(mc.player.currentScreenHandler.syncId, l, ((int[])entry1.getValue())[2], SlotActionType.SWAP, mc.player);
                                 Type046.method947();
                                 break;
                              case Switch:
                                 int k = mc.player.getInventory().selectedSlot;
                                 Type082.fre9(((int[])entry1.getValue())[2]);
                                 method1298(
                                    var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582())
                                 );
                                 Type082.fre9(k);
                           }
                        } else if (mc.player.playerScreenHandler == mc.player.currentScreenHandler) {
                           int i1 = 44 - ((int[])entry1.getValue())[0];
                           int j1 = ((int[])entry1.getValue())[2];
                           switch ((AutoArmorModule.InventorySwapMode)this.inventorySwap.getValue()) {
                              case ClickSlot:
                                 mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, j1, 0, SlotActionType.PICKUP, mc.player);
                                 mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, i1, 0, SlotActionType.PICKUP, mc.player);
                                 if (((int[])entry1.getValue())[1] != -1) {
                                    mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, j1, 0, SlotActionType.PICKUP, mc.player);
                                 }
                                 break;
                              case Pick:
                                 mc.getNetworkHandler().sendPacket(new PickFromInventoryC2SPacket(j1));
                                 method1298(
                                    var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582())
                                 );
                                 mc.getNetworkHandler().sendPacket(new PickFromInventoryC2SPacket(j1));
                           }

                           Type046.method947();
                        }

                        return;
                     }
                  }
               }
            }
         }
      }
   }

   private int method851(ItemStack var1) {
      if (var1.getItem() instanceof ArmorItem || var1.getItem() == Items.ELYTRA) {
         int i = 0;
         EquipmentSlot equipmentslot;
         if (var1.getItem() instanceof ArmorItem armoritem) {
            equipmentslot = armoritem.getSlotType();
         } else {
            equipmentslot = EquipmentSlot.BODY;
         }

         if (var1.getItem() instanceof ElytraItem) {
            if (!ElytraItem.isUsable(var1)) {
               return 0;
            }

            i = 1;
         }

         byte b1 = 1;
         byte b0 = 1;
         switch (equipmentslot) {
            case HEAD:
               if (this.head.is(AutoArmorModule.EnchantPriority.Protection)) {
                  b0 *= 2;
               } else {
                  b1 *= 2;
               }
               break;
            case BODY:
               if (this.body.is(AutoArmorModule.EnchantPriority.Protection)) {
                  b0 *= 2;
               } else {
                  b1 *= 2;
               }
               break;
            case LEGS:
               if (this.tights.is(AutoArmorModule.EnchantPriority.Protection)) {
                  b0 *= 2;
               } else {
                  b1 *= 2;
               }
               break;
            case FEET:
               if (this.feet.is(AutoArmorModule.EnchantPriority.Protection)) {
                  b0 *= 2;
               } else {
                  b1 *= 2;
               }
         }

         if (var1.hasEnchantments()) {
            ItemEnchantmentsComponent itemenchantmentscomponent = EnchantmentHelper.getEnchantments(var1);
            if (itemenchantmentscomponent.getEnchantments()
               .contains(mc.world.getRegistryManager().get(Enchantments.PROTECTION.getRegistryRef()).getEntry(Enchantments.PROTECTION).get())) {
               i += itemenchantmentscomponent.getLevel(
                     (RegistryEntry)mc.world.getRegistryManager().get(Enchantments.PROTECTION.getRegistryRef()).getEntry(Enchantments.PROTECTION).get()
                  )
                  * b0;
            }

            if (itemenchantmentscomponent.getEnchantments()
               .contains(mc.world.getRegistryManager().get(Enchantments.BLAST_PROTECTION.getRegistryRef()).getEntry(Enchantments.BLAST_PROTECTION).get())) {
               i += itemenchantmentscomponent.getLevel(
                     (RegistryEntry)mc.world
                        .getRegistryManager()
                        .get(Enchantments.BLAST_PROTECTION.getRegistryRef())
                        .getEntry(Enchantments.BLAST_PROTECTION)
                        .get()
                  )
                  * b1;
            }

            if (itemenchantmentscomponent.getEnchantments()
                  .contains(mc.world.getRegistryManager().get(Enchantments.BLAST_PROTECTION.getRegistryRef()).getEntry(Enchantments.BINDING_CURSE).get())
               && this.ignoreCurse.getValue()) {
               i = -999;
            }
         }

         return (var1.getItem() instanceof ArmorItem ? ((ArmorItem)var1.getItem()).getProtection() : 0) + i;
      } else {
         return !var1.isEmpty() ? 0 : -1;
      }
   }

   private enum EnchantPriority {
      Blast,
      Protection;
   }

   public enum HotbarSwapMode {
      Swap,
      Switch;
   }

   public enum InventorySwapMode {
      ClickSlot,
      Pick;
   }
}
