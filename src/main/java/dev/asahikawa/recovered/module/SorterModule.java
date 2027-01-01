package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ConfigFiles;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.StringSetting;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type030;
import dev.asahikawa.recovered.other.Type042;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type082;
import java.io.File;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.block.BedBlock;
import net.minecraft.block.Blocks;
import net.minecraft.block.LadderBlock;
import net.minecraft.block.PistonBlock;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;
import org.apache.commons.io.IOUtils;

public class SorterModule extends ClientModule {
   public static SorterModule INSTANCE;
   final int[] EwYXK = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
   private final NumberSetting tasksPerTick = this.register(new NumberSetting("TasksPerTick", 2, 1, 20));
   private final NumberSetting delay = this.register(new NumberSetting("Delay", 0.1, 0.0, 5.0, 0.01).suffix("s"));
   private final BooleanSetting stack = this.register(new BooleanSetting("Stack", true));
   private final EnumSetting<SorterModule.Mode> trashMode = this.register(new EnumSetting<>("TrashMode", SorterModule.Mode.Whitelist));
   private final BooleanSetting editTrash = this.register(new BooleanSetting("EditTrash", false).method1833(this::mjpWvKTPb));
   private final BooleanSetting sort = this.register(new BooleanSetting("Sort", true));
   private final BooleanSetting kit = this.register(new BooleanSetting("Kit", false).method1833(this::onEnable));
   private final StringSetting kitName = this.register(new StringSetting("KitName", "kit1"));
   private final BooleanSetting drop = this.register(new BooleanSetting("Drop", true).method1830());
   private final BooleanSetting trash = this.register(new BooleanSetting("Trash", true, this.drop::Fuhpk));
   private final BooleanSetting rename = this.register(new BooleanSetting("Rename", true, this.drop::Fuhpk));
   private final BooleanSetting kitExceed = this.register(new BooleanSetting("KitExceed", true, this.drop::Fuhpk));
   private final BooleanSetting exceed = this.register(new BooleanSetting("Exceed", true, this.drop::Fuhpk));
   private final NumberSetting crystal = this.register(new NumberSetting("Crystal", 4, 0, 12, () -> {
      boolean flag;
      if (this.drop.Fuhpk() && this.exceed.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting exp = this.register(new NumberSetting("Exp", 4, 0, 12, () -> {
      boolean flag;
      if (this.drop.Fuhpk() && this.exceed.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting totem = this.register(new NumberSetting("Totem", 6, 0, 36, () -> {
      boolean flag;
      if (this.drop.Fuhpk() && this.exceed.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting eGapple = this.register(new NumberSetting("EGapple", 2, 0, 12, () -> {
      boolean flag;
      if (this.drop.Fuhpk() && this.exceed.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting gapple = this.register(new NumberSetting("Gapple", 2, 0, 12, () -> {
      boolean flag;
      if (this.drop.Fuhpk() && this.exceed.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting obsidian = this.register(new NumberSetting("Obsidian", 1, 0, 12, () -> {
      boolean flag;
      if (this.drop.Fuhpk() && this.exceed.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting web = this.register(new NumberSetting("Web", 1, 0, 12, () -> {
      boolean flag;
      if (this.drop.Fuhpk() && this.exceed.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting glowstone = this.register(new NumberSetting("Glowstone", 1, 0, 12, () -> {
      boolean flag;
      if (this.drop.Fuhpk() && this.exceed.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting anchor = this.register(new NumberSetting("Anchor", 1, 0, 12, () -> {
      boolean flag;
      if (this.drop.Fuhpk() && this.exceed.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting pearl = this.register(new NumberSetting("Pearl", 1, 0, 8, () -> {
      boolean flag;
      if (this.drop.Fuhpk() && this.exceed.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting piston = this.register(new NumberSetting("Piston", 1, 0, 12, () -> {
      boolean flag;
      if (this.drop.Fuhpk() && this.exceed.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting redStone = this.register(new NumberSetting("RedStone", 1, 0, 12, () -> {
      boolean flag;
      if (this.drop.Fuhpk() && this.exceed.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting ladder = this.register(new NumberSetting("Ladder", 2, 0, 12, () -> {
      boolean flag;
      if (this.drop.Fuhpk() && this.exceed.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting bed = this.register(new NumberSetting("Bed", 4, 0, 12, () -> {
      boolean flag;
      if (this.drop.Fuhpk() && this.exceed.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting speed = this.register(new NumberSetting("Speed", 1, 0, 8, () -> {
      boolean flag;
      if (this.drop.Fuhpk() && this.exceed.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting resistance = this.register(new NumberSetting("Resistance", 1, 0, 8, () -> {
      boolean flag;
      if (this.drop.Fuhpk() && this.exceed.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting strength = this.register(new NumberSetting("Strength", 1, 0, 8, () -> {
      boolean flag;
      if (this.drop.Fuhpk() && this.exceed.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final Stopwatch m4F1 = new Stopwatch();
   private final Map<Integer, String> bI9Z3 = new ConcurrentHashMap<>();

   public SorterModule() {
      super("Sorter", ClientModule.Category.Player);
      this.setLocalizedName("背包整理");
      INSTANCE = this;
   }

   @Override
   public void onEnable() {
      if (!isClientUnavailable()) {
         Frog.THREAD.method231(() -> {
            this.bI9Z3.clear();

            try {
               String s1 = this.kitName.getValue();
               File file1 = ConfigFiles.method783(s1 + ".kit");
               if (!file1.exists()) {
                  return;
               }

               for (String s : IOUtils.readLines(new FileInputStream(file1), StandardCharsets.UTF_8)) {
                  String[] astring = s.split(":");
                  if (astring.length == 2) {
                     int i = Integer.parseInt(astring[0]);
                     if (i >= 0 && i < 36) {
                        this.bI9Z3.put(i, astring[1]);
                     }
                  }
               }
            } catch (Exception exception) {
               exception.printStackTrace();
            }
         });
      }
   }

   public static int method868(Item var0) {
      int i = 0;

      for (Entry entry : Type082.method1733().entrySet()) {
         if (((ItemStack)entry.getValue()).getItem() == var0) {
            i++;
         }
      }

      if (mc.player.getOffHandStack().getItem() == var0) {
         i++;
      }

      return i;
   }

   public static int method869(Class<?> var0) {
      int i = 0;

      for (Entry entry : Type082.method1733().entrySet()) {
         if (((ItemStack)entry.getValue()).getItem() instanceof BlockItem && var0.isInstance(((BlockItem)((ItemStack)entry.getValue()).getItem()).getBlock())) {
            i++;
         }
      }

      return i;
   }

   private void mjpWvKTPb() {
      this.editTrash.setSilently(false);
      if (!isClientUnavailable()) {
         mc.setScreen(new Type030(new Type042(Frog.CLEANER)));
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (this.m4F1.passedSeconds(this.delay.getValue())) {
         if (Type046.IJOI2()) {
            if (this.exceed.getValue()) {
               this.method873();
            }

            for (int i = 0; i < this.tasksPerTick.getValue(); i++) {
               this.method870();
            }
         }
      }
   }

   private void method870() {
      if (this.drop.getValue()) {
         for (int i = 35; i >= 0; i--) {
            ItemStack itemstack = mc.player.getInventory().getStack(i);
            if (!itemstack.isEmpty() && this.method871(itemstack)) {
               this.m4F1.reset();
               mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, i < 9 ? i + 36 : i, 1, SlotActionType.THROW, mc.player);
               return;
            }
         }
      }

      if (this.stack.getValue()) {
         for (int j1 = 35; j1 >= 9; j1--) {
            ItemStack itemstack3 = mc.player.getInventory().getStack(j1);
            if (!itemstack3.isEmpty() && itemstack3.isStackable() && itemstack3.getCount() != itemstack3.getMaxCount()) {
               for (int j = 0; j < 36; j++) {
                  ItemStack itemstack1;
                  if (j1 != j
                     && (itemstack1 = mc.player.getInventory().getStack(j)).getCount() != itemstack1.getMaxCount()
                     && method875(itemstack3, itemstack1)) {
                     mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, j1, 0, SlotActionType.PICKUP, mc.player);
                     mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, j < 9 ? j + 36 : j, 0, SlotActionType.PICKUP, mc.player);
                     mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, j1, 0, SlotActionType.PICKUP, mc.player);
                     this.m4F1.reset();
                     return;
                  }
               }
            }
         }
      }

      if (this.drop.getValue()) {
         for (int k1 = 35; k1 >= 0; k1--) {
            ItemStack itemstack4 = mc.player.getInventory().getStack(k1);
            if (!itemstack4.isEmpty() && this.exceed.getValue() && this.method872(itemstack4, false)) {
               this.m4F1.reset();
               mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, k1 < 9 ? k1 + 36 : k1, 1, SlotActionType.THROW, mc.player);
               return;
            }
         }
      }

      if (this.sort.getValue()) {
         if (this.kit.getValue()) {
            for (int l1 = 0; l1 < 36; l1++) {
               if (this.bI9Z3.containsKey(l1)) {
                  String s2 = this.bI9Z3.get(l1);
                  String s3 = mc.player.getInventory().getStack(l1).getItem().getTranslationKey();
                  if (!s3.equals(s2)) {
                     for (int k = 0; k < 36; k++) {
                        String s1 = this.bI9Z3.get(k);
                        ItemStack itemstack2 = mc.player.getInventory().getStack(k);
                        String s;
                        if (!itemstack2.isEmpty() && !(s = itemstack2.getItem().getTranslationKey()).equals(s1) && s.equals(s2)) {
                           mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, l1 < 9 ? l1 + 36 : l1, 0, SlotActionType.PICKUP, mc.player);
                           mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, k < 9 ? k + 36 : k, 0, SlotActionType.PICKUP, mc.player);
                           mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, l1 < 9 ? l1 + 36 : l1, 0, SlotActionType.PICKUP, mc.player);
                           this.m4F1.reset();
                           return;
                        }
                     }
                  }
               }
            }
         } else {
            for (int i2 = 9; i2 < 36; i2++) {
               int l2 = Item.getRawId(mc.player.getInventory().getStack(i2).getItem());
               if (mc.player.getInventory().getStack(i2).isEmpty()) {
                  l2 = 114514;
               }

               int i1 = l2;
               int l = i2;
               int k2;
               if ((k2 = this.method874((long)l << 32 | i1 & 4294967295L)) < l2) {
                  for (int i3 = 35; i3 > i2; i3--) {
                     ItemStack itemstack6 = mc.player.getInventory().getStack(i3);
                     if (!itemstack6.isEmpty() && Item.getRawId(itemstack6.getItem()) == k2) {
                        mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, i2, 0, SlotActionType.PICKUP, mc.player);
                        mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, i3, 0, SlotActionType.PICKUP, mc.player);
                        mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, i2, 0, SlotActionType.PICKUP, mc.player);
                        this.m4F1.reset();
                        return;
                     }
                  }
               }
            }
         }
      }

      if (this.drop.getValue() && this.kitExceed.getValue()) {
         for (int j2 = 35; j2 >= 0; j2--) {
            if (this.bI9Z3.containsKey(j2)) {
               ItemStack itemstack5 = mc.player.getInventory().getStack(j2);
               BlockItem blockitem;
               Item item;
               if ((!this.exceed.getValue() || this.method872(itemstack5, true))
                  && !itemstack5.isEmpty()
                  && !(itemstack5.getItem() instanceof ArmorItem)
                  && (!((item = itemstack5.getItem()) instanceof BlockItem) || !((blockitem = (BlockItem)item).getBlock() instanceof ShulkerBoxBlock))
                  && !itemstack5.getItem().getTranslationKey().equals(this.bI9Z3.get(j2))) {
                  this.m4F1.reset();
                  mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, j2 < 9 ? j2 + 36 : j2, 1, SlotActionType.THROW, mc.player);
                  return;
               }
            }
         }
      }
   }

   private boolean method871(ItemStack var1) {
      Item item = var1.getItem();
      boolean flag;
      BlockItem blockitem;
      if (!this.trash.getValue()
         || item instanceof BlockItem && (blockitem = (BlockItem)item).getBlock() instanceof ShulkerBoxBlock
         || ((flag = Frog.CLEANER.method1710(item.getTranslationKey())) || !this.trashMode.is(SorterModule.Mode.Whitelist))
            && (!flag || !this.trashMode.is(SorterModule.Mode.Blacklist))) {
         if (!this.rename.getValue()) {
            return false;
         }

         boolean flag1;
         if (var1.isStackable() && !var1.getName().getString().equals(item.getName().getString())) {
            flag1 = true;
         } else {
            flag1 = false;
         }

         return flag1;
      } else {
         return true;
      }
   }

   private boolean method872(ItemStack var1, boolean var2) {
      if (var1.getItem().equals(Items.END_CRYSTAL)) {
         if (this.EwYXK[0] > this.crystal.getValue()) {
            this.EwYXK[0]--;
            return true;
         } else {
            return false;
         }
      } else if (var1.getItem().equals(Items.EXPERIENCE_BOTTLE)) {
         if (this.EwYXK[1] > this.exp.getValue()) {
            this.EwYXK[1]--;
            return true;
         } else {
            return false;
         }
      } else if (var1.getItem().equals(Items.TOTEM_OF_UNDYING)) {
         if (this.EwYXK[2] > this.totem.getValue()) {
            this.EwYXK[2]--;
            return true;
         } else {
            return false;
         }
      } else if (var1.getItem().equals(Items.ENCHANTED_GOLDEN_APPLE)) {
         if (this.EwYXK[3] > this.eGapple.getValue()) {
            this.EwYXK[3]--;
            return true;
         } else {
            return false;
         }
      } else if (var1.getItem().equals(Blocks.OBSIDIAN.asItem())) {
         if (this.EwYXK[4] > this.obsidian.getValue()) {
            this.EwYXK[4]--;
            return true;
         } else {
            return false;
         }
      } else if (var1.getItem().equals(Blocks.COBWEB.asItem())) {
         if (this.EwYXK[5] > this.web.getValue()) {
            this.EwYXK[5]--;
            return true;
         } else {
            return false;
         }
      } else if (var1.getItem().equals(Blocks.GLOWSTONE.asItem())) {
         if (this.EwYXK[6] > this.glowstone.getValue()) {
            this.EwYXK[6]--;
            return true;
         } else {
            return false;
         }
      } else if (var1.getItem().equals(Blocks.RESPAWN_ANCHOR.asItem())) {
         if (this.EwYXK[7] > this.anchor.getValue()) {
            this.EwYXK[7]--;
            return true;
         } else {
            return false;
         }
      } else if (var1.getItem().equals(Items.ENDER_PEARL)) {
         if (this.EwYXK[8] > this.pearl.getValue()) {
            this.EwYXK[8]--;
            return true;
         } else {
            return false;
         }
      } else if (var1.getItem() instanceof BlockItem && ((BlockItem)var1.getItem()).getBlock() instanceof PistonBlock) {
         if (this.EwYXK[9] > this.piston.getValue()) {
            this.EwYXK[9]--;
            return true;
         } else {
            return false;
         }
      } else if (var1.getItem().equals(Blocks.REDSTONE_BLOCK.asItem())) {
         if (this.EwYXK[10] > this.redStone.getValue()) {
            this.EwYXK[10]--;
            return true;
         } else {
            return false;
         }
      } else if (var1.getItem() instanceof BlockItem && ((BlockItem)var1.getItem()).getBlock() instanceof BedBlock) {
         if (this.EwYXK[11] > this.bed.getValue()) {
            this.EwYXK[11]--;
            return true;
         } else {
            return false;
         }
      } else {
         if (Item.getRawId(var1.getItem()) == Item.getRawId(Items.SPLASH_POTION)) {
            PotionContentsComponent potioncontentscomponent = (PotionContentsComponent)var1.getOrDefault(
               DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT
            );

            for (StatusEffectInstance statuseffectinstance : potioncontentscomponent.getEffects()) {
               if (statuseffectinstance.getEffectType().value() == StatusEffects.SPEED.value()) {
                  if (this.EwYXK[12] > this.speed.getValue()) {
                     this.EwYXK[12]--;
                     return true;
                  }

                  return false;
               }

               if (statuseffectinstance.getEffectType().value() == StatusEffects.RESISTANCE.value()) {
                  if (this.EwYXK[13] > this.resistance.getValue()) {
                     this.EwYXK[13]--;
                     return true;
                  }

                  return false;
               }

               if (statuseffectinstance.getEffectType().value() == StatusEffects.STRENGTH.value()) {
                  if (this.EwYXK[16] > this.strength.getValue()) {
                     this.EwYXK[16]--;
                     return true;
                  }

                  return false;
               }
            }
         }

         if (var1.getItem().equals(Items.GOLDEN_APPLE) && this.EwYXK[14] > this.gapple.getValue()) {
            this.EwYXK[14]--;
            return true;
         } else if (var1.getItem() instanceof BlockItem
            && ((BlockItem)var1.getItem()).getBlock() instanceof LadderBlock
            && this.EwYXK[15] > this.ladder.getValue()) {
            this.EwYXK[15]--;
            return true;
         } else {
            return var2;
         }
      }
   }

   private void method873() {
      this.EwYXK[0] = method868(Items.END_CRYSTAL);
      this.EwYXK[1] = method868(Items.EXPERIENCE_BOTTLE);
      this.EwYXK[2] = method868(Items.TOTEM_OF_UNDYING);
      this.EwYXK[3] = method868(Items.ENCHANTED_GOLDEN_APPLE);
      this.EwYXK[4] = method868(Items.OBSIDIAN);
      this.EwYXK[5] = method868(Items.COBWEB);
      this.EwYXK[6] = method868(Items.GLOWSTONE);
      this.EwYXK[7] = method868(Items.RESPAWN_ANCHOR);
      this.EwYXK[8] = method868(Items.ENDER_PEARL);
      this.EwYXK[9] = method868(Items.PISTON) - method868(Items.STICKY_PISTON);
      this.EwYXK[10] = method868(Items.REDSTONE_BLOCK);
      this.EwYXK[11] = method869(BedBlock.class);
      this.EwYXK[12] = Type082.method1728((StatusEffect)StatusEffects.SPEED.value());
      this.EwYXK[13] = Type082.method1728((StatusEffect)StatusEffects.RESISTANCE.value());
      this.EwYXK[14] = method868(Items.GOLDEN_APPLE);
      this.EwYXK[15] = method869(LadderBlock.class);
      this.EwYXK[16] = Type082.method1728((StatusEffect)StatusEffects.STRENGTH.value());
   }

   private int method874(long var1) {
      int i1 = (int)(var1 >> 32);
      int var2 = (int)var1;
      int l = i1;
      int i = var2;

      for (int j = l + 1; j < 36; j++) {
         ItemStack itemstack = mc.player.getInventory().getStack(j);
         int k;
         if (!itemstack.isEmpty() && (k = Item.getRawId(itemstack.getItem())) < i) {
            i = k;
         }
      }

      return i;
   }

   public static boolean method875(ItemStack var0, ItemStack var1) {
      return ItemStack.areItemsAndComponentsEqual(var0, var1);
   }

   private enum Mode {
      Whitelist,
      Blacklist;
   }
}
