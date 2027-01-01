package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import net.minecraft.block.Blocks;
import net.minecraft.client.gui.screen.recipebook.RecipeResultCollection;
import net.minecraft.item.BedItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.screen.CraftingScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;

public class BedCrafterModule extends ClientModule {
   public static BedCrafterModule INSTANCE;
   private final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", false));
   private final NumberSetting range = this.register(new NumberSetting("Range", 5, 0, 8));
   private final BooleanSetting disable = this.register(new BooleanSetting("Disable", true));

   public BedCrafterModule() {
      super("BedCrafter", ClientModule.Category.Misc);
      this.setLocalizedName("自动制作床");
      INSTANCE = this;
   }

   public static int method877() {
      int i = 0;

      for (int j = 0; j < 36; j++) {
         ItemStack itemstack = mc.player.getInventory().getStack(j);
         if (itemstack.isEmpty()) {
            i++;
         }
      }

      return i;
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (method877() == 0) {
         if (mc.player.currentScreenHandler instanceof CraftingScreenHandler) {
            mc.player.closeHandledScreen();
         }

         if (this.disable.getValue()) {
            this.disable();
         }
      } else {
         if (mc.player.currentScreenHandler instanceof CraftingScreenHandler) {
            boolean flag = false;

            for (RecipeResultCollection reciperesultcollection : mc.player.getRecipeBook().getOrderedResults()) {
               for (RecipeEntry recipeentry : reciperesultcollection.getRecipes(true)) {
                  if (recipeentry.value().getResult(mc.world.getRegistryManager()).getItem() instanceof BedItem) {
                     for (int i = 0; i < method877(); i++) {
                        flag = true;
                        mc.interactionManager.clickRecipe(mc.player.currentScreenHandler.syncId, recipeentry, false);
                        mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, 0, 1, SlotActionType.QUICK_MOVE, mc.player);
                     }
                     break;
                  }
               }
            }

            if (!flag) {
               if (mc.player.currentScreenHandler instanceof CraftingScreenHandler) {
                  mc.player.closeHandledScreen();
               }

               if (this.disable.getValue()) {
                  this.disable();
               }
            }
         } else {
            this.LAxlce6();
         }
      }
   }

   private void LAxlce6() {
      BlockPos blockpos = null;
      double d0 = 100.0;
      boolean flag = true;

      for (BlockPos blockpos1 : Type083.method1776(this.range.getFloat())) {
         if (mc.world.getBlockState(blockpos1).getBlock() == Blocks.CRAFTING_TABLE && Type083.method1767(blockpos1) != null) {
            flag = false;
            blockpos = blockpos1;
            break;
         }

         if (Type083.method298(blockpos1) && (blockpos == null || MathHelper.sqrt((float)mc.player.squaredDistanceTo(blockpos1.toCenterPos())) < d0)) {
            blockpos = blockpos1;
            d0 = MathHelper.sqrt((float)mc.player.squaredDistanceTo(blockpos1.toCenterPos()));
         }
      }

      if (blockpos != null) {
         if (!flag) {
            Type083.method1755(blockpos, Type083.method1766(blockpos), this.rotate.getValue());
         } else {
            if (Type082.method1709(Items.CRAFTING_TABLE) == -1) {
               return;
            }

            int i = mc.player.getInventory().selectedSlot;
            Type082.fre9(Type082.method1709(Items.CRAFTING_TABLE));
            Type083.method859(blockpos, this.rotate.getValue());
            Type082.fre9(i);
         }
      }
   }
}
