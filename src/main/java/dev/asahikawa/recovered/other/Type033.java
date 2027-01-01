package dev.asahikawa.recovered.other;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.module.ShulkerViewerModule;
import java.awt.Color;
import net.minecraft.block.Block;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.BookScreen;
import net.minecraft.client.gui.screen.ingame.ShulkerBoxScreen;
import net.minecraft.client.gui.screen.ingame.BookScreen.Contents;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ShulkerBoxScreenHandler;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;

public class Type033 extends ShulkerBoxScreen {
   private final Identifier field_8edyVgA = Identifier.of("textures/gui/container/shulker_box.png");
   private final ItemStack[] iM6RCe;
   private final ItemStack Pb299K;

   public Type033(ItemStack var1, ItemStack[] var2) {
      super(
         new ShulkerBoxScreenHandler(0, ClientAccess.mc.player.getInventory(), new SimpleInventory(var2)),
         ClientAccess.mc.player.getInventory(),
         var1.getName()
      );
      this.iM6RCe = var2;
      this.Pb299K = var1;
   }

   public static Color method728(ItemStack var0) {
      Item item = var0.getItem();
      BlockItem blockitem;
      Block block;
      if (item instanceof BlockItem && (block = (blockitem = (BlockItem)item).getBlock()) instanceof ShulkerBoxBlock) {
         ShulkerBoxBlock shulkerboxblock = (ShulkerBoxBlock)block;
         DyeColor dyecolor = shulkerboxblock.getColor();
         if (dyecolor == null) {
            return Color.WHITE;
         }

         int i = dyecolor.getEntityColor();
         return new Color(i);
      } else {
         return Color.WHITE;
      }
   }

   public boolean mouseClicked(double var1, double var3, int var5) {
      if (var5 == 2
         && this.focusedSlot != null
         && !this.focusedSlot.getStack().isEmpty()
         && ClientAccess.mc.player.currentScreenHandler.getCursorStack().isEmpty()) {
         ItemStack itemstack = this.focusedSlot.getStack();
         if (ShulkerViewerModule.method1678(itemstack) || itemstack.getItem() == Items.ENDER_CHEST) {
            return ShulkerViewerModule.method1680(this.focusedSlot.getStack(), this.iM6RCe, false);
         }

         if (itemstack.get(DataComponentTypes.WRITTEN_BOOK_CONTENT) != null || itemstack.get(DataComponentTypes.WRITABLE_BOOK_CONTENT) != null) {
            this.close();
            ClientAccess.mc.setScreen(new BookScreen(Contents.create(itemstack)));
            return true;
         }
      }

      return false;
   }

   public boolean mouseReleased(double var1, double var3, int var5) {
      return false;
   }

   public boolean keyPressed(int var1, int var2, int var3) {
      if (var1 != 256 && !ClientAccess.mc.options.inventoryKey.matchesKey(var1, var2)) {
         return false;
      }

      this.close();
      return true;
   }

   public boolean keyReleased(int var1, int var2, int var3) {
      if (var1 == 256) {
         this.close();
         return true;
      } else {
         return false;
      }
   }

   protected void drawBackground(DrawContext var1, float var2, int var3, int var4) {
      Color color = method728(this.Pb299K);
      RenderSystem.setShader(GameRenderer::getPositionTexProgram);
      RenderSystem.setShaderColor(color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F, color.getAlpha() / 255.0F);
      int i = (this.width - this.backgroundWidth) / 2;
      int j = (this.height - this.backgroundHeight) / 2;
      var1.drawTexture(this.field_8edyVgA, i, j, 0, 0, this.backgroundWidth, this.backgroundHeight);
      RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
   }
}
