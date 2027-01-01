package dev.asahikawa.asm.mixins;

import dev.asahikawa.recovered.module.ShulkerViewerModule;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DrawContext.class)
public class MixinDrawContext {
   @Unique
   private static final ItemStack[] ITEMS = new ItemStack[27];
   @Final
   @Shadow
   private MatrixStack matrices;

   @Inject(method = "drawItemInSlot(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/item/ItemStack;IILjava/lang/String;)V", at = @At("TAIL"))
   public void onDrawItem(TextRenderer var1, ItemStack var2, int var3, int var4, String var5, CallbackInfo var6) {
      if (ShulkerViewerModule.INSTANCE.isEnabled()
         && ShulkerViewerModule.INSTANCE.icon.getValue()
         && var2.getItem() instanceof BlockItem
         && ((BlockItem)var2.getItem()).getBlock() instanceof ShulkerBoxBlock) {
         ShulkerViewerModule.method1679(var2, ITEMS);

         for (ItemStack itemstack : ITEMS) {
            if (!itemstack.isEmpty()) {
               this.matrices.push();
               this.matrices.scale(0.5F, 0.5F, 1.0F);
               this.drawItem(itemstack, var3 * 2 + 20, var4 * 2 + 20);
               this.matrices.pop();
               return;
            }
         }
      }
   }

   @Shadow
   public void drawItem(ItemStack var1, int var2, int var3) {
   }
}
