package dev.asahikawa.asm.mixins;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.module.ClientSettingModule;
import dev.asahikawa.recovered.module.CrosshairModule;
import dev.asahikawa.recovered.module.HUDModule;
import dev.asahikawa.recovered.module.KillEffectModule;
import dev.asahikawa.recovered.module.NoRenderModule;
import dev.asahikawa.recovered.other.HudRenderEvent;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public abstract class MixinInGameHud {
   @Inject(method = "renderPortalOverlay", at = @At("HEAD"), cancellable = true)
   private void onRenderPortalOverlay(DrawContext var1, float var2, CallbackInfo var3) {
      if (NoRenderModule.INSTANCE.isEnabled() && NoRenderModule.INSTANCE.portal.getValue()) {
         var3.cancel();
      }
   }

   @Inject(method = "renderStatusEffectOverlay", at = @At("HEAD"), cancellable = true)
   private void onRenderStatusEffectOverlay(CallbackInfo var1) {
      if (NoRenderModule.INSTANCE.isEnabled() && NoRenderModule.INSTANCE.potionsIcon.getValue()) {
         var1.cancel();
      }
   }

   @Inject(at = @At("HEAD"), method = "render")
   public void renderStart(DrawContext var1, RenderTickCounter var2, CallbackInfo var3) {
      if (HUDModule.INSTANCE != null) {
         HUDModule.INSTANCE.method1367(var1);
      }

      Frog.EVENT_BUS.post(HudRenderEvent.method355(var1));
   }

   @Inject(at = @At("TAIL"), method = "render")
   public void renderHook(DrawContext var1, RenderTickCounter var2, CallbackInfo var3) {
      Frog.MODULE.render2D(var1);
      if (KillEffectModule.INSTANCE != null && KillEffectModule.INSTANCE.isEnabled()) {
         KillEffectModule.INSTANCE.fre9(var1);
      }
   }

   @Inject(method = "clear", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/ChatHud;clear(Z)V"), cancellable = true)
   private void onClear(CallbackInfo var1) {
      if (ClientSettingModule.INSTANCE.isEnabled() && ClientSettingModule.INSTANCE.keepHistory.getValue()) {
         var1.cancel();
      }
   }

   @ModifyArg(
      method = "renderHotbar",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lnet/minecraft/util/Identifier;IIII)V", ordinal = 1),
      index = 1
   )
   private int selectedSlotX(int var1) {
      if (ClientSettingModule.INSTANCE.method1491()) {
         double d0 = ClientSettingModule.PEd4T
            .method1843(var1, ClientSettingModule.INSTANCE.hotbarTime.getInt(), ClientSettingModule.INSTANCE.animEase.getValue());
         return (int)d0;
      } else {
         return var1;
      }
   }

   @Inject(method = "renderCrosshair", at = @At("HEAD"), cancellable = true)
   private void onRenderCrosshairBegin(DrawContext var1, RenderTickCounter var2, CallbackInfo var3) {
      if (CrosshairModule.INSTANCE.isEnabled()) {
         CrosshairModule.INSTANCE.lTCAr(var1);
         var3.cancel();
      }
   }
}
