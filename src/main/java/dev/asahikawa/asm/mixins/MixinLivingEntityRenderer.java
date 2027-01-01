package dev.asahikawa.asm.mixins;

import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.RotationManager;
import dev.asahikawa.recovered.module.ClientSettingModule;
import dev.asahikawa.recovered.module.NoRenderModule;
import dev.asahikawa.recovered.other.Type020;
import java.awt.Color;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(LivingEntityRenderer.class)
public abstract class MixinLivingEntityRenderer<T extends LivingEntity, M extends EntityModel<T>> {
   @Unique
   private LivingEntity lastEntity;
   @Unique
   private float originalYaw;
   @Unique
   private float originalHeadYaw;
   @Unique
   private float originalBodyYaw;
   @Unique
   private float originalPitch;
   @Unique
   private float originalPrevYaw;
   @Unique
   private float originalPrevHeadYaw;
   @Unique
   private float originalPrevBodyYaw;

   @Inject(method = "render*", at = @At("HEAD"))
   public void onRenderPre(T var1, float var2, float var3, MatrixStack var4, VertexConsumerProvider var5, int var6, CallbackInfo var7) {
      if (MinecraftClient.getInstance().player != null && var1 == MinecraftClient.getInstance().player && ClientSettingModule.INSTANCE.showRotations.getValue()
         )
       {
         this.originalYaw = var1.getYaw();
         this.originalHeadYaw = var1.headYaw;
         this.originalBodyYaw = var1.bodyYaw;
         this.originalPitch = var1.getPitch();
         this.originalPrevYaw = var1.prevYaw;
         this.originalPrevHeadYaw = var1.prevHeadYaw;
         this.originalPrevBodyYaw = var1.prevBodyYaw;
         var1.setYaw(RotationManager.method1576());
         var1.headYaw = RotationManager.method1575();
         var1.bodyYaw = RotationManager.method1576();
         var1.setPitch(RotationManager.method1574());
         var1.prevYaw = RotationManager.method1579();
         var1.prevHeadYaw = RotationManager.method1578();
         var1.prevBodyYaw = RotationManager.method1579();
         var1.prevPitch = RotationManager.method1577();
      }

      this.lastEntity = var1;
   }

   @Inject(method = "render*", at = @At("TAIL"))
   public void onRenderPost(T var1, float var2, float var3, MatrixStack var4, VertexConsumerProvider var5, int var6, CallbackInfo var7) {
      if (MinecraftClient.getInstance().player != null && var1 == MinecraftClient.getInstance().player && ClientSettingModule.INSTANCE.showRotations.getValue()
         )
       {
         var1.setYaw(this.originalYaw);
         var1.headYaw = this.originalHeadYaw;
         var1.bodyYaw = this.originalBodyYaw;
         var1.setPitch(this.originalPitch);
         var1.prevYaw = this.originalPrevYaw;
         var1.prevHeadYaw = this.originalPrevHeadYaw;
         var1.prevBodyYaw = this.originalPrevBodyYaw;
         var1.prevPitch = this.originalPitch;
      }
   }

   @ModifyArgs(
      method = "render*",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/entity/model/EntityModel;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;III)V"
      )
   )
   private void renderHook(Args var1) {
      float f = -1.0F;
      if (NoRenderModule.INSTANCE.isEnabled() && NoRenderModule.INSTANCE.playerCollision.getValue() && this.lastEntity != ClientAccess.mc.player) {
         LivingEntity livingentity = this.lastEntity;
         PlayerEntity playerentity;
         if (this.lastEntity instanceof PlayerEntity && !(playerentity = (PlayerEntity)livingentity).isInvisible()) {
            f = Type020.method475((float)(ClientAccess.mc.player.squaredDistanceTo(this.lastEntity.getPos()) / 3.0) + 0.2F, 0.0F, 1.0F);
         }
      }

      if (f != -1.0F) {
         var1.set(4, this.applyOpacity(654311423, f));
      }
   }

   @Unique
   int applyOpacity(int var1, float var2) {
      var2 = Math.min(1.0F, Math.max(0.0F, var2));
      Color color = new Color(var1);
      return new Color(color.getRed(), color.getGreen(), color.getBlue(), (int)(color.getAlpha() * var2)).getRGB();
   }
}
