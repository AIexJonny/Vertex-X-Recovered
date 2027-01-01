package dev.asahikawa.asm.mixins;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.recovered.module.AmbienceModule;
import dev.asahikawa.recovered.module.NoRenderModule;
import dev.asahikawa.recovered.module.XrayModule;
import java.awt.Color;
import net.minecraft.client.render.BackgroundRenderer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.BackgroundRenderer.FogType;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.registry.entry.RegistryEntry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BackgroundRenderer.class)
public class MixinBackgroundRenderer {
   @Redirect(
      method = "render",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/entity/LivingEntity;hasStatusEffect(Lnet/minecraft/registry/entry/RegistryEntry;)Z",
         ordinal = 0,
         remap = false
      ),
      require = 0
   )
   private static boolean nightVisionHook(LivingEntity var0, RegistryEntry<StatusEffect> var1) {
      return AmbienceModule.INSTANCE.isEnabled() && AmbienceModule.INSTANCE.fullBright.getValue() ? true : var0.hasStatusEffect(var1);
   }

   @Inject(method = "applyFog", at = @At("TAIL"))
   private static void onApplyFog(Camera var0, FogType var1, float var2, boolean var3, float var4, CallbackInfo var5) {
      if (AmbienceModule.INSTANCE.isEnabled()) {
         if (AmbienceModule.INSTANCE.fogColor.g55D5fC) {
            RenderSystem.setShaderFogColor(
               AmbienceModule.INSTANCE.fogColor.getValue().getRed() / 255.0F,
               AmbienceModule.INSTANCE.fogColor.getValue().getGreen() / 255.0F,
               AmbienceModule.INSTANCE.fogColor.getValue().getBlue() / 255.0F,
               AmbienceModule.INSTANCE.fogColor.getValue().getAlpha() / 255.0F
            );
         }

         if (AmbienceModule.INSTANCE.fogDistance.getValue()) {
            RenderSystem.setShaderFogStart(AmbienceModule.INSTANCE.fogStart.getFloat());
            RenderSystem.setShaderFogEnd(AmbienceModule.INSTANCE.fogEnd.getFloat());
         }
      }

      if ((NoRenderModule.INSTANCE.isEnabled() && NoRenderModule.INSTANCE.fog.getValue() || XrayModule.INSTANCE.isEnabled()) && var1 == FogType.FOG_TERRAIN) {
         RenderSystem.setShaderFogStart(var2 * 4.0F);
         RenderSystem.setShaderFogEnd(var2 * 4.25F);
      }
   }

   @Inject(method = "render", at = @At("HEAD"), cancellable = true)
   private static void hookRender(Camera var0, float var1, ClientWorld var2, int var3, float var4, CallbackInfo var5) {
      if (AmbienceModule.INSTANCE.isEnabled() && AmbienceModule.INSTANCE.dimensionColor.g55D5fC) {
         Color color = AmbienceModule.INSTANCE.dimensionColor.getValue();
         var5.cancel();
         RenderSystem.clearColor(color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F, 0.0F);
      }
   }

   @Inject(
      method = "getFogModifier(Lnet/minecraft/entity/Entity;F)Lnet/minecraft/client/render/BackgroundRenderer$StatusEffectFogModifier;",
      at = @At("HEAD"),
      cancellable = true
   )
   private static void onGetFogModifier(Entity var0, float var1, CallbackInfoReturnable<Object> var2) {
      if (NoRenderModule.INSTANCE.isEnabled() && NoRenderModule.INSTANCE.blindness.getValue()) {
         var2.setReturnValue(null);
      }
   }
}
