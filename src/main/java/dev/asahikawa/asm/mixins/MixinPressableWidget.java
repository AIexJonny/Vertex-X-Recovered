package dev.asahikawa.asm.mixins;

import dev.asahikawa.recovered.module.LiquidGlassModule;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.PressableWidget;
import net.minecraft.client.gui.widget.TextIconButtonWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PressableWidget.class)
public abstract class MixinPressableWidget {
   @Inject(method = "renderWidget(Lnet/minecraft/client/gui/DrawContext;IIF)V", at = @At("HEAD"), cancellable = true, require = 0)
   private void frog$liquidGlass(DrawContext var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (!((Object)this instanceof TextIconButtonWidget)) {
         if ((Object)this instanceof ButtonWidget buttonwidget) {
            LiquidGlassModule liquidglassmodule = LiquidGlassModule.INSTANCE;
            if (liquidglassmodule != null && liquidglassmodule.isEnabled() && liquidglassmodule.buttons.getValue()) {
               if (liquidglassmodule.method803(var1, buttonwidget, var2, var3, var4)) {
                  var5.cancel();
               }
            }
         }
      }
   }
}
