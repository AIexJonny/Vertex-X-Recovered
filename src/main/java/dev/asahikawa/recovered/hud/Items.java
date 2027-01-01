package dev.asahikawa.recovered.hud;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.HudModule;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.module.HUDModule;
import dev.asahikawa.recovered.other.Type082;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.PistonBlock;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;

public class Items extends HudModule {
   public static Items INSTANCE;
   public final BooleanSetting hideEmpty = this.register(new BooleanSetting("HideEmpty", true));
   public final BooleanSetting crystal = this.register(new BooleanSetting("Crystal", true));
   public final BooleanSetting xP = this.register(new BooleanSetting("XP", true));
   public final BooleanSetting pearl = this.register(new BooleanSetting("Pearl", true));
   public final BooleanSetting obsidian = this.register(new BooleanSetting("Obsidian", true));
   public final BooleanSetting eGApple = this.register(new BooleanSetting("EGApple", true));
   public final BooleanSetting gApple = this.register(new BooleanSetting("GApple", true));
   public final BooleanSetting totem = this.register(new BooleanSetting("Totem", true));
   public final BooleanSetting web = this.register(new BooleanSetting("Web", true));
   public final BooleanSetting anchor = this.register(new BooleanSetting("Anchor", true));
   public final BooleanSetting glowstone = this.register(new BooleanSetting("Glowstone", true));
   public final BooleanSetting piston = this.register(new BooleanSetting("Piston", true));
   public final BooleanSetting redStone = this.register(new BooleanSetting("RedStone", true));
   public final BooleanSetting enderChest = this.register(new BooleanSetting("EnderChest", true));
   public final BooleanSetting firework = this.register(new BooleanSetting("Firework", true));
   public final NumberSetting itemOffset = this.register(new NumberSetting("ItemOffset", 18.0, 0.0, 30.0));
   private final ItemStack field_6hKV = new ItemStack(net.minecraft.item.Items.END_CRYSTAL);
   private final ItemStack Kw1Mo = new ItemStack(net.minecraft.item.Items.EXPERIENCE_BOTTLE);
   private final ItemStack U7jK5Ql9 = new ItemStack(net.minecraft.item.Items.ENDER_PEARL);
   private final ItemStack field_6J5j = new ItemStack(net.minecraft.item.Items.OBSIDIAN);
   private final ItemStack rB6J0s = new ItemStack(net.minecraft.item.Items.ENCHANTED_GOLDEN_APPLE);
   private final ItemStack iHj61Ay = new ItemStack(net.minecraft.item.Items.GOLDEN_APPLE);
   private final ItemStack field_4794JcsR5 = new ItemStack(net.minecraft.item.Items.TOTEM_OF_UNDYING);
   private final ItemStack oV4826nlM = new ItemStack(net.minecraft.item.Items.COBWEB);
   private final ItemStack field_1NT47xz = new ItemStack(net.minecraft.item.Items.RESPAWN_ANCHOR);
   private final ItemStack neFn2 = new ItemStack(net.minecraft.item.Items.GLOWSTONE);
   private final ItemStack Z0B7 = new ItemStack(net.minecraft.item.Items.PISTON);
   private final ItemStack K2zUNxBP = new ItemStack(net.minecraft.item.Items.REDSTONE_BLOCK);
   private final ItemStack Z2DhOd = new ItemStack(net.minecraft.item.Items.ENDER_CHEST);
   private final ItemStack SHuAh = new ItemStack(net.minecraft.item.Items.FIREWORK_ROCKET);

   public Items() {
      super("Items", "Shows item counts.", HUDModule.Element.Items, false);
      INSTANCE = this;
   }

   private void method797(List<ItemStack> var1, ItemStack var2, int var3) {
      if (!this.hideEmpty.getValue() || var3 > 0) {
         var2.setCount(Math.max(var3, 1));
         var1.add(var2);
      }
   }

   @Override
   public void renderHud(DrawContext var1) {
      ArrayList arraylist = new ArrayList();
      if (this.crystal.getValue()) {
         this.method797(arraylist, this.field_6hKV, Type082.method868(net.minecraft.item.Items.END_CRYSTAL));
      }

      if (this.xP.getValue()) {
         this.method797(arraylist, this.Kw1Mo, Type082.method868(net.minecraft.item.Items.EXPERIENCE_BOTTLE));
      }

      if (this.pearl.getValue()) {
         this.method797(arraylist, this.U7jK5Ql9, Type082.method868(net.minecraft.item.Items.ENDER_PEARL));
      }

      if (this.obsidian.getValue()) {
         this.method797(arraylist, this.field_6J5j, Type082.method868(net.minecraft.item.Items.OBSIDIAN));
      }

      if (this.eGApple.getValue()) {
         this.method797(arraylist, this.rB6J0s, Type082.method868(net.minecraft.item.Items.ENCHANTED_GOLDEN_APPLE));
      }

      if (this.gApple.getValue()) {
         this.method797(arraylist, this.iHj61Ay, Type082.method868(net.minecraft.item.Items.GOLDEN_APPLE));
      }

      if (this.totem.getValue()) {
         this.method797(arraylist, this.field_4794JcsR5, Type082.method868(net.minecraft.item.Items.TOTEM_OF_UNDYING));
      }

      if (this.web.getValue()) {
         this.method797(arraylist, this.oV4826nlM, Type082.method868(net.minecraft.item.Items.COBWEB));
      }

      if (this.anchor.getValue()) {
         this.method797(arraylist, this.field_1NT47xz, Type082.method868(net.minecraft.item.Items.RESPAWN_ANCHOR));
      }

      if (this.glowstone.getValue()) {
         this.method797(arraylist, this.neFn2, Type082.method868(net.minecraft.item.Items.GLOWSTONE));
      }

      if (this.piston.getValue()) {
         this.method797(arraylist, this.Z0B7, Type082.method869(PistonBlock.class));
      }

      if (this.redStone.getValue()) {
         this.method797(arraylist, this.K2zUNxBP, Type082.method868(net.minecraft.item.Items.REDSTONE_BLOCK));
      }

      if (this.enderChest.getValue()) {
         this.method797(arraylist, this.Z2DhOd, Type082.method868(net.minecraft.item.Items.ENDER_CHEST));
      }

      if (this.firework.getValue()) {
         this.method797(arraylist, this.SHuAh, Type082.method868(net.minecraft.item.Items.FIREWORK_ROCKET));
      }

      if (arraylist.isEmpty()) {
         this.method1836();
      } else {
         float f = this.method79();
         int i = Math.max(16, this.itemOffset.getInt());
         float f1 = this.method1840(100.0F);
         float f2 = this.method1841(100.0F);
         MatrixStack matrixstack = var1.getMatrices();
         matrixstack.push();
         matrixstack.translate(f1, f2, 0.0F);
         matrixstack.scale(f, f, 1.0F);

         for (int j = 0; j < arraylist.size(); j++) {
            ItemStack itemstack = (ItemStack)arraylist.get(j);
            int k = j * i;
            var1.drawItem(itemstack, k, 0);
            var1.drawItemInSlot(mc.textRenderer, itemstack, k, 0);
         }

         matrixstack.pop();
         this.method1837(f1, f2, (float)arraylist.size() * i * f, 16.0F * f);
      }
   }
}
