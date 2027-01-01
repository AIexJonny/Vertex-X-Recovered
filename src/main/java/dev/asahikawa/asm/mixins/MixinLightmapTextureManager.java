package dev.asahikawa.asm.mixins;

import dev.asahikawa.recovered.module.AmbienceModule;
import dev.asahikawa.recovered.module.NoRenderModule;
import java.awt.Color;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.dimension.DimensionType;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LightmapTextureManager.class)
public class MixinLightmapTextureManager {
   @Final
   @Shadow
   private NativeImageBackedTexture texture;
   @Final
   @Shadow
   private NativeImage image;
   @Shadow
   private boolean dirty;
   @Shadow
   private float flickerIntensity;
   @Final
   @Shadow
   private GameRenderer renderer;
   @Final
   @Shadow
   private MinecraftClient client;

   @Shadow
   private static void clamp(Vector3f var0) {
      var0.set(MathHelper.clamp(var0.x, 0.0F, 1.0F), MathHelper.clamp(var0.y, 0.0F, 1.0F), MathHelper.clamp(var0.z, 0.0F, 1.0F));
   }

   @Shadow
   public static float getBrightness(DimensionType var0, int var1) {
      float f = var1 / 15.0F;
      float f1 = f / (4.0F - 3.0F * f);
      return MathHelper.lerp(var0.ambientLight(), f1, 1.0F);
   }

   @Redirect(
      method = "update",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/network/ClientPlayerEntity;hasStatusEffect(Lnet/minecraft/registry/entry/RegistryEntry;)Z",
         ordinal = 0,
         remap = false
      ),
      require = 0
   )
   private boolean nightVisionHook(ClientPlayerEntity var1, RegistryEntry<StatusEffect> var2) {
      return AmbienceModule.INSTANCE.isEnabled() && AmbienceModule.INSTANCE.fullBright.getValue() ? true : var1.hasStatusEffect(var2);
   }

   @Inject(method = "update", at = @At("HEAD"), cancellable = true)
   public void updateHook(float var1, CallbackInfo var2) {
      if (AmbienceModule.INSTANCE.isEnabled() && AmbienceModule.INSTANCE.worldColor.g55D5fC) {
         var2.cancel();
         if (this.dirty) {
            this.dirty = false;
            this.client.getProfiler().push("lightTex");
            ClientWorld clientworld = this.client.world;
            if (clientworld != null) {
               float f = clientworld.getSkyBrightness(1.0F);
               float f1 = clientworld.getLightningTicksLeft() > 0 ? 1.0F : f * 0.95F + 0.05F;
               float f2 = ((Double)this.client.options.getDarknessEffectScale().getValue()).floatValue();
               float f3 = this.getDarknessFactor(var1) * f2;
               float f4 = this.getDarkness(this.client.player, f3, var1) * f2;
               Vector3f vector3f = new Vector3f(f, f, 1.0F).lerp(new Vector3f(1.0F, 1.0F, 1.0F), 0.35F);
               float f5 = this.flickerIntensity + 1.5F;
               Vector3f vector3f1 = new Vector3f();

               for (int i = 0; i < 16; i++) {
                  for (int j = 0; j < 16; j++) {
                     float f6 = getBrightness(clientworld.getDimension(), i) * f1;
                     float f7 = getBrightness(clientworld.getDimension(), j) * f5;
                     float f8 = f7 * ((f7 * 0.6F + 0.4F) * 0.6F + 0.4F);
                     float f9 = f7 * (f7 * f7 * 0.6F + 0.4F);
                     vector3f1.set(f7, f8, f9);
                     boolean flag = clientworld.getDimensionEffects().shouldBrightenLighting();
                     if (flag) {
                        vector3f1.lerp(new Vector3f(0.99F, 1.12F, 1.0F), 0.25F);
                        clamp(vector3f1);
                     } else {
                        Vector3f vector3f2 = new Vector3f(vector3f).mul(f6);
                        vector3f1.add(vector3f2);
                        vector3f1.lerp(new Vector3f(0.75F, 0.75F, 0.75F), 0.04F);
                        if (this.renderer.getSkyDarkness(var1) > 0.0F) {
                           float f10 = this.renderer.getSkyDarkness(var1);
                           Vector3f vector3f3 = new Vector3f(vector3f1).mul(0.7F, 0.6F, 0.6F);
                           vector3f1.lerp(vector3f3, f10);
                        }
                     }

                     float f11 = Math.max(vector3f1.x(), Math.max(vector3f1.y(), vector3f1.z()));
                     if (f11 < 1.0F) {
                        this.image
                           .setColor(
                              j,
                              i,
                              new Color(
                                    AmbienceModule.INSTANCE.worldColor.getValue().getBlue(),
                                    AmbienceModule.INSTANCE.worldColor.getValue().getGreen(),
                                    AmbienceModule.INSTANCE.worldColor.getValue().getRed(),
                                    AmbienceModule.INSTANCE.worldColor.getValue().getAlpha()
                                 )
                                 .getRGB()
                           );
                     } else {
                        if (!flag) {
                           if (f4 > 0.0F) {
                              vector3f1.add(-f4, -f4, -f4);
                           }

                           clamp(vector3f1);
                        }

                        f11 = ((Double)this.client.options.getGamma().getValue()).floatValue();
                        Vector3f vector3f4 = new Vector3f(this.easeOutQuart(vector3f1.x), this.easeOutQuart(vector3f1.y), this.easeOutQuart(vector3f1.z));
                        vector3f1.lerp(vector3f4, Math.max(0.0F, f11 - f3));
                        vector3f1.lerp(new Vector3f(0.75F, 0.75F, 0.75F), 0.04F);
                        clamp(vector3f1);
                        vector3f1.mul(255.0F);
                        int i1 = (int)vector3f1.x();
                        int k = (int)vector3f1.y();
                        int l = (int)vector3f1.z();
                        this.image.setColor(j, i, 0xFF000000 | l << 16 | k << 8 | i1);
                     }
                  }
               }

               this.texture.upload();
               this.client.getProfiler().pop();
            }
         }
      }
   }

   @Inject(method = "getDarknessFactor(F)F", at = @At("HEAD"), cancellable = true)
   private void getDarknessFactor(float var1, CallbackInfoReturnable<Float> var2) {
      if (NoRenderModule.INSTANCE.isEnabled() && NoRenderModule.INSTANCE.darkness.getValue()) {
         var2.setReturnValue(0.0F);
      }
   }

   @Shadow
   private float easeOutQuart(float var1) {
      float f = 1.0F - var1;
      return 1.0F - f * f * f * f;
   }

   @Shadow
   private float getDarknessFactor(float var1) {
      StatusEffectInstance statuseffectinstance = this.client.player.getStatusEffect(StatusEffects.DARKNESS);
      return statuseffectinstance != null ? statuseffectinstance.getFadeFactor(this.client.player, var1) : 0.0F;
   }

   @Shadow
   private float getDarkness(LivingEntity var1, float var2, float var3) {
      float f = 0.45F * var2;
      return Math.max(0.0F, MathHelper.cos((var1.age - var3) * (float) Math.PI * 0.025F) * f);
   }
}
