package dev.asahikawa.asm.mixins;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.CommandManager;
import dev.asahikawa.recovered.module.ClientSettingModule;
import net.minecraft.client.Keyboard;
import net.minecraft.client.util.NarratorManager;
import net.minecraft.util.Formatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
public class MixinKeyboard implements ClientAccess {
   @Inject(method = "onKey", at = @At("HEAD"))
   private void onKey(long var1, int var3, int var4, int var5, int var6, CallbackInfo var7) {
      try {
         if (var5 == 1) {
            Frog.MODULE.method694(var3);
         }

         if (var5 == 0) {
            Frog.MODULE.method1408(var3);
         }
      } catch (Exception exception) {
         exception.printStackTrace();
         if (ClientSettingModule.INSTANCE.debugException.getValue()) {
            CommandManager.method1538(Formatting.DARK_RED + "[ERROR] onKey " + exception.getMessage());
         }
      }
   }

   @Redirect(method = "onKey", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/util/NarratorManager;isActive()Z"), require = 0)
   public boolean hook(NarratorManager var1) {
      return false;
   }
}
