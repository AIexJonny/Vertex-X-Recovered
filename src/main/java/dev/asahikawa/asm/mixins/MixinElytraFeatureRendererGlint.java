package dev.asahikawa.asm.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.asahikawa.recovered.module.NoGlintModule;
import net.minecraft.client.render.entity.feature.ElytraFeatureRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ElytraFeatureRenderer.class)
public abstract class MixinElytraFeatureRendererGlint {
   @ModifyExpressionValue(
      method = "render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/entity/LivingEntity;FFFFFF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;hasGlint()Z")
   )
   private boolean frog$filterGlint(boolean var1) {
      return var1 && !NoGlintModule.method1463();
   }
}
