package dev.asahikawa.asm.mixins;

import dev.asahikawa.recovered.module.NoGlintModule;
import dev.asahikawa.recovered.module.NoRenderModule;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.trim.ArmorTrim;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ArmorFeatureRenderer.class)
public class MixinArmorFeatureRenderer<T extends LivingEntity, A extends BipedEntityModel<T>> {
   @Inject(method = "renderArmorParts", at = @At("HEAD"), cancellable = true)
   private void onRenderArmorParts(MatrixStack var1, VertexConsumerProvider var2, int var3, A var4, int var5, Identifier var6, CallbackInfo var7) {
      if (NoRenderModule.INSTANCE.isEnabled() && NoRenderModule.INSTANCE.armorParts.getValue()) {
         var7.cancel();
      }
   }

   @Inject(method = "renderTrim", at = @At("HEAD"), cancellable = true)
   private void onRenderArmorTrim(
      RegistryEntry<ArmorMaterial> var1, MatrixStack var2, VertexConsumerProvider var3, int var4, ArmorTrim var5, A var6, boolean var7, CallbackInfo var8
   ) {
      if (NoRenderModule.INSTANCE.isEnabled() && NoRenderModule.INSTANCE.armorTrim.getValue()) {
         var8.cancel();
      }
   }

   @Inject(method = "renderGlint", at = @At("HEAD"), cancellable = true)
   private void onRenderArmorGlint(MatrixStack var1, VertexConsumerProvider var2, int var3, A var4, CallbackInfo var5) {
      if (NoGlintModule.method1463() || NoRenderModule.INSTANCE.isEnabled() && NoRenderModule.INSTANCE.armorGlint.getValue()) {
         var5.cancel();
      }
   }
}
