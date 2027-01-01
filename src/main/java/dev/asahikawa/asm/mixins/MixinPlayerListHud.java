package dev.asahikawa.asm.mixins;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.module.ExtraTabModule;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.network.PlayerListEntry;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerListHud.class)
public abstract class MixinPlayerListHud {
   @Final
   @Shadow
   private static Comparator<PlayerListEntry> ENTRY_ORDERING;

   @Shadow
   protected abstract List<PlayerListEntry> collectPlayerEntries();

   @Inject(method = "collectPlayerEntries", at = @At("HEAD"), cancellable = true)
   private void collectPlayerEntriesHook(CallbackInfoReturnable<List<PlayerListEntry>> var1) {
      if (ExtraTabModule.INSTANCE.isEnabled()) {
         var1.setReturnValue(
            ClientAccess.mc
               .player
               .networkHandler
               .getListedPlayerListEntries()
               .stream()
               .sorted(ENTRY_ORDERING)
               .limit(ExtraTabModule.INSTANCE.size.getInt())
               .toList()
         );
      }
   }

   @Inject(method = "render", at = @At(value = "INVOKE", target = "Ljava/lang/Math;min(II)I", shift = Shift.BEFORE))
   private void hookRender(CallbackInfo var1, @Local(ordinal = 5) LocalIntRef var2, @Local(ordinal = 6) LocalIntRef var3) {
      int i = this.collectPlayerEntries().size();
      int j = 1;

      int k;
      for (k = (i + j - 1) / j; k > ExtraTabModule.INSTANCE.columns.getInt(); k = (i + j - 1) / j) {
         j++;
      }

      var2.set(k);
      var3.set(j);
   }
}
