package dev.asahikawa.asm.mixins;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.other.Interface070;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public class MixinMouse implements Interface070 {
   @Shadow
   private boolean cursorLocked;
   @Final
   @Shadow
   private MinecraftClient client;
   @Shadow
   private double x;
   @Shadow
   private double y;

   @Inject(method = "onMouseButton", at = @At("HEAD"))
   private void onMouse(long var1, int var3, int var4, int var5, CallbackInfo var6) {
      int i = -(var3 + 2);
      if (var4 == 1) {
         Frog.MODULE.method694(i);
      }

      if (var4 == 0) {
         Frog.MODULE.method1408(i);
      }
   }

   @Override
   public void frogClient$lock() {
      if (this.client.isWindowFocused() && !this.cursorLocked) {
         if (!MinecraftClient.IS_SYSTEM_MAC) {
            KeyBinding.updatePressedStates();
         }

         this.cursorLocked = true;
         this.x = this.client.getWindow().getWidth() / 2.0;
         this.y = this.client.getWindow().getHeight() / 2.0;
         InputUtil.setCursorParameters(this.client.getWindow().getHandle(), 212995, this.x, this.y);
      }
   }
}
