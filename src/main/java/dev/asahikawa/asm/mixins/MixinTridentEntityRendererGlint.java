package dev.asahikawa.asm.mixins;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.asahikawa.recovered.module.NoGlintModule;
import net.minecraft.client.render.entity.TridentEntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(TridentEntityRenderer.class)
public abstract class MixinTridentEntityRendererGlint {
   @ModifyExpressionValue(
      method = "render(Lnet/minecraft/entity/projectile/TridentEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/projectile/TridentEntity;isEnchanted()Z")
   )
   private boolean frog$filterGlint(boolean var1) {
      return var1 && !NoGlintModule.sqiVJHQ7n();
   }
}
