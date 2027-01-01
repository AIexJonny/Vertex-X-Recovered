package dev.asahikawa.asm.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import dev.asahikawa.recovered.module.NoGlintModule;
import net.minecraft.client.render.item.BuiltinModelItemRenderer;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BuiltinModelItemRenderer.class)
public abstract class MixinBuiltinModelItemRendererGlint {
   @ModifyExpressionValue(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;hasGlint()Z"))
   private boolean frog$filterGlint(boolean var1, @Local(argsOnly = true) ModelTransformationMode var2) {
      return var1 && !NoGlintModule.method1462(var2);
   }
}
