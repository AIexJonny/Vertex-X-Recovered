package dev.asahikawa.asm.mixins;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.asahikawa.recovered.module.NoSlowModule;
import dev.asahikawa.recovered.module.XrayModule;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.item.ItemConvertible;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Block.class)
public abstract class MixinBlock implements ItemConvertible {
   @Inject(at = @At("HEAD"), method = "getVelocityMultiplier()F", cancellable = true)
   private void onGetVelocityMultiplier(CallbackInfoReturnable<Float> var1) {
      if (NoSlowModule.INSTANCE.method1736() && var1.getReturnValueF() < 1.0F) {
         var1.setReturnValue(1.0F);
      }
   }

   @ModifyReturnValue(method = "shouldDrawSide", at = @At("RETURN"))
   private static boolean onShouldDrawSide(boolean var0, BlockState var1, BlockView var2, BlockPos var3, Direction var4, BlockPos var5) {
      XrayModule xraymodule = XrayModule.INSTANCE;
      return xraymodule.isEnabled() ? xraymodule.method1347(var1, var2, var3, var4, var0) : var0;
   }
}
