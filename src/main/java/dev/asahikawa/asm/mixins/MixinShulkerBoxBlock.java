package dev.asahikawa.asm.mixins;

import dev.asahikawa.recovered.module.ShulkerViewerModule;
import java.util.List;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item.TooltipContext;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ShulkerBoxBlock.class)
public class MixinShulkerBoxBlock {
   @Inject(method = "appendTooltip", at = @At("HEAD"), cancellable = true)
   private void onAppendTooltip(ItemStack var1, TooltipContext var2, List<Text> var3, TooltipType var4, CallbackInfo var5) {
      if (ShulkerViewerModule.INSTANCE.isEnabled() && ShulkerViewerModule.INSTANCE.toolTips.getValue()) {
         var5.cancel();
      }
   }
}
