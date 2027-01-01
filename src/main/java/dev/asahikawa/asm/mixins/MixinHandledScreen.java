package dev.asahikawa.asm.mixins;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.module.ShulkerViewerModule;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.ScreenHandlerProvider;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Text;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(HandledScreen.class)
public abstract class MixinHandledScreen<T extends ScreenHandler> extends Screen implements ScreenHandlerProvider<T> {
   @Unique
   private static final ItemStack[] ITEMS = new ItemStack[27];
   @Shadow
   @Nullable
   protected Slot focusedSlot;
   @Shadow
   protected int x;
   @Shadow
   protected int y;

   protected MixinHandledScreen(Text var1) {
      super(var1);
   }

   @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
   private void mouseClicked(double var1, double var3, int var5, CallbackInfoReturnable<Boolean> var6) {
      ItemStack itemstack;
      if (var5 == 2
         && this.focusedSlot != null
         && !this.focusedSlot.getStack().isEmpty()
         && ClientAccess.mc.player.currentScreenHandler.getCursorStack().isEmpty()
         && ShulkerViewerModule.INSTANCE.isEnabled()
         && (ShulkerViewerModule.method1678(itemstack = this.focusedSlot.getStack()) || itemstack.getItem() == Items.ENDER_CHEST && Frog.PLAYER.zLI5l16j)) {
         var6.setReturnValue(ShulkerViewerModule.method1680(this.focusedSlot.getStack(), ITEMS, false));
      }
   }

   @Inject(method = "render", at = @At("RETURN"))
   private void onRender(DrawContext var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (ShulkerViewerModule.INSTANCE.isEnabled()
         && ShulkerViewerModule.INSTANCE.toolTips.getValue()
         && this.focusedSlot != null
         && !this.focusedSlot.getStack().isEmpty()
         && this.client.player.playerScreenHandler.getCursorStack().isEmpty()
         && (ShulkerViewerModule.method1678(this.focusedSlot.getStack()) || this.focusedSlot.getStack().getItem() == Items.ENDER_CHEST && Frog.PLAYER.zLI5l16j)
         )
       {
         ShulkerViewerModule.method1676(var1, var2, var3, this.focusedSlot.getStack());
      }
   }

   @Shadow
   public abstract void renderBackground(DrawContext var1, int var2, int var3, float var4);
}
