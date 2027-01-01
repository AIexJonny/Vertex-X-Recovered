package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type082;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.PickaxeItem;
import net.minecraft.screen.slot.SlotActionType;

public class MainOffhandModule extends ClientModule {
   private final BooleanSetting mainHand = this.register(new BooleanSetting("MainHand", true));
   private final BooleanSetting offHand = this.register(new BooleanSetting("OffHand", false));
   private final BooleanSetting crystal = this.register(new BooleanSetting("Crystal", true));
   private final BooleanSetting pickaxe = this.register(new BooleanSetting("Pickaxe", true));
   private final BooleanSetting totem = this.register(new BooleanSetting("Totem", true));
   private final BooleanSetting inventory = this.register(new BooleanSetting("Inventory", true));
   private boolean tSN7;
   private int eTnIC5;
   private int cWaBL1a = -1;
   private int fwfJM = -1;
   private int field_44ZSi = -1;

   public MainOffhandModule() {
      super("MainOffhand", "Swaps a gapple into your hand while you hold a crystal, pickaxe or totem.", ClientModule.Category.Player);
      this.setLocalizedName("主副手交互");
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (!isClientUnavailable()) {
         boolean flag1;
         if (mc.currentScreen == null && mc.options.useKey.isPressed()) {
            flag1 = true;
         } else {
            flag1 = false;
         }

         boolean flag = flag1;
         if (flag) {
            if (!this.tSN7) {
               this.method956();
            }
         } else if (this.tSN7 && Type046.IJOI2()) {
            this.cod4MYvz2();
         }
      }
   }

   private void method956() {
      if (this.method957()) {
         boolean flag = false;
         if (this.mainHand.getValue()) {
            flag |= this.VJql();
         }

         if (this.offHand.getValue()) {
            flag |= this.method958();
         }

         this.tSN7 = flag;
      }
   }

   private boolean method957() {
      Item item = mc.player.getMainHandStack().getItem();
      if (this.crystal.getValue() && item == Items.END_CRYSTAL) {
         return true;
      }

      if (this.pickaxe.getValue() && item instanceof PickaxeItem) {
         return true;
      }

      boolean flag;
      if (this.totem.getValue() && item == Items.TOTEM_OF_UNDYING) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private boolean VJql() {
      int i = this.method959(-1);
      if (i == -1) {
         return false;
      } else {
         this.eTnIC5 = mc.player.getInventory().selectedSlot;
         if (i < 9) {
            Type082.fre9(i);
            this.cWaBL1a = i;
            return true;
         } else {
            this.fwfJM = i;
            mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, i, this.eTnIC5, SlotActionType.SWAP, mc.player);
            Type046.method947();
            return true;
         }
      }
   }

   private boolean method958() {
      Item item = mc.player.getOffHandStack().getItem();
      if (item != Items.GOLDEN_APPLE && item != Items.ENCHANTED_GOLDEN_APPLE) {
         int k;
         if (this.fwfJM != -1) {
            k = this.fwfJM;
         } else {
            k = this.cWaBL1a;
         }

         int i = k;
         int j = this.method959(i);
         if (j == -1) {
            return false;
         }

         MainOffhandModule mainoffhandmodule2;
         int l;
         if (j < 9) {
            MainOffhandModule mainoffhandmodule = this;
            l = j + 36;
            mainoffhandmodule2 = mainoffhandmodule;
         } else {
            MainOffhandModule mainoffhandmodule1 = this;
            l = j;
            mainoffhandmodule2 = mainoffhandmodule1;
         }

         mainoffhandmodule2.field_44ZSi = l;
         mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, this.field_44ZSi, 40, SlotActionType.SWAP, mc.player);
         Type046.method947();
         return true;
      } else {
         return false;
      }
   }

   private void cod4MYvz2() {
      if (this.field_44ZSi != -1) {
         Item item = mc.player.getOffHandStack().getItem();
         if (item == Items.GOLDEN_APPLE || item == Items.ENCHANTED_GOLDEN_APPLE || item == Items.AIR) {
            mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, this.field_44ZSi, 40, SlotActionType.SWAP, mc.player);
            Type046.method947();
         }

         this.field_44ZSi = -1;
      }

      if (this.fwfJM != -1) {
         ItemStack itemstack = mc.player.getInventory().getStack(this.eTnIC5);
         Item item1 = itemstack.getItem();
         if (item1 == Items.GOLDEN_APPLE || item1 == Items.ENCHANTED_GOLDEN_APPLE || itemstack.isEmpty()) {
            mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, this.fwfJM, this.eTnIC5, SlotActionType.SWAP, mc.player);
            Type046.method947();
         }

         this.fwfJM = -1;
      }

      if (this.cWaBL1a != -1) {
         if (mc.player.getInventory().selectedSlot == this.cWaBL1a) {
            Type082.fre9(this.eTnIC5);
         }

         this.cWaBL1a = -1;
      }

      this.tSN7 = false;
   }

   private int method959(int var1) {
      byte b0 = 1;
      int j = var1;
      Item item = Items.ENCHANTED_GOLDEN_APPLE;
      int i = this.method960(item, (long)j << 32 | b0 & 4294967295L);
      if (i == -1) {
         byte b1 = 1;
         int k = var1;
         Item item1 = Items.GOLDEN_APPLE;
         i = this.method960(item1, (long)k << 32 | b1 & 4294967295L);
      }

      if (i == -1 && this.inventory.getValue()) {
         byte b2 = 0;
         int l = var1;
         Item item2 = Items.ENCHANTED_GOLDEN_APPLE;
         i = this.method960(item2, (long)l << 32 | b2 & 4294967295L);
         if (i == -1) {
            byte b3 = 0;
            int i1 = var1;
            Item item3 = Items.GOLDEN_APPLE;
            i = this.method960(item3, (long)i1 << 32 | b3 & 4294967295L);
         }
      }

      return i;
   }

   private int method960(Item var1, long var2) {
      int i1 = (int)(var2 >> 32);
      int var3 = (int)var2;
      int l = i1;
      int i = var3 != 0 ? 0 : 9;
      int j = var3 != 0 ? 9 : 36;

      for (int k = i; k < j; k++) {
         if (k != l && mc.player.getInventory().getStack(k).getItem() == var1) {
            return k;
         }
      }

      return -1;
   }

   private void method961() {
      this.tSN7 = false;
      this.cWaBL1a = -1;
      this.fwfJM = -1;
      this.field_44ZSi = -1;
   }

   @Override
   public void onDisable() {
      if (!isClientUnavailable() && Type046.IJOI2()) {
         this.cod4MYvz2();
      }

      this.method961();
   }

   @Override
   public void onTick() {
      this.method961();
   }

   @Override
   public String getInfo() {
      if (this.mainHand.getValue() && this.offHand.getValue()) {
         return "Main+Off";
      }

      if (this.offHand.getValue()) {
         return "Off";
      }

      String s;
      if (this.mainHand.getValue()) {
         s = "Main";
      } else {
         s = null;
      }

      return s;
   }
}
