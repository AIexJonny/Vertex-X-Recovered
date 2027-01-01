package dev.asahikawa.asm.mixins;

import dev.asahikawa.Frog;
import dev.asahikawa.asm.accessors.IHeldItemRenderer;
import dev.asahikawa.recovered.module.MotionBlurModule;
import dev.asahikawa.recovered.module.ViewModelModule;
import dev.asahikawa.recovered.other.HeldItemRenderEvent;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public abstract class MixinHeldItemRenderer {
   @Inject(
      method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
      at = @At("HEAD")
   )
   private void onRenderHand(float var1, MatrixStack var2, Immediate var3, ClientPlayerEntity var4, int var5, CallbackInfo var6) {
      ViewModelModule viewmodelmodule = ViewModelModule.INSTANCE;
      if (viewmodelmodule != null && viewmodelmodule.isEnabled()) {
         IHeldItemRenderer ihelditemrenderer = (IHeldItemRenderer)this;
         if (!viewmodelmodule.mainhandSwap.getValue()) {
            ihelditemrenderer.setPrevEquippedProgressMainHand(1.0F);
            ihelditemrenderer.setEquippedProgressMainHand(1.0F);
            ihelditemrenderer.setItemStackMainHand(var4.getMainHandStack());
         }

         if (!viewmodelmodule.offhandSwap.getValue()) {
            ihelditemrenderer.setPrevEquippedProgressOffHand(1.0F);
            ihelditemrenderer.setEquippedProgressOffHand(1.0F);
            ihelditemrenderer.setItemStackOffHand(var4.getOffHandStack());
         }
      }
   }

   @Inject(
      method = "renderFirstPersonItem",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/render/model/json/ModelTransformationMode;ZLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V"
      )
   )
   private void onRenderItem(
      AbstractClientPlayerEntity var1,
      float var2,
      float var3,
      Hand var4,
      float var5,
      ItemStack var6,
      float var7,
      MatrixStack var8,
      VertexConsumerProvider var9,
      int var10,
      CallbackInfo var11
   ) {
      HeldItemRenderEvent helditemrenderevent = HeldItemRenderEvent.method1711(var4, var6, var7, var8);
      Frog.EVENT_BUS.post(helditemrenderevent);
      if (MotionBlurModule.INSTANCE != null) {
         Arm arm = var4 == Hand.MAIN_HAND ? var1.getMainArm() : var1.getMainArm().getOpposite();
         MotionBlurModule.INSTANCE.method1468(arm, var8.peek().getPositionMatrix(), var6.getItem());
      }
   }

   @Inject(
      method = "renderArmHoldingItem",
      at = {
            @At(
               value = "INVOKE",
               target = "Lnet/minecraft/client/render/entity/PlayerEntityRenderer;renderRightArm(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/client/network/AbstractClientPlayerEntity;)V"
            ),
            @At(
               value = "INVOKE",
               target = "Lnet/minecraft/client/render/entity/PlayerEntityRenderer;renderLeftArm(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/client/network/AbstractClientPlayerEntity;)V"
            )
      }
   )
   private void captureArm(MatrixStack var1, VertexConsumerProvider var2, int var3, float var4, float var5, Arm var6, CallbackInfo var7) {
      if (MotionBlurModule.INSTANCE != null) {
         MotionBlurModule.INSTANCE.method1468(var6, var1.peek().getPositionMatrix(), var6);
      }
   }

   @Inject(
      method = "renderMapInOneHand",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderFirstPersonMap(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/item/ItemStack;)V"
      )
   )
   private void captureSingleMap(MatrixStack var1, VertexConsumerProvider var2, int var3, float var4, Arm var5, float var6, ItemStack var7, CallbackInfo var8) {
      if (MotionBlurModule.INSTANCE != null) {
         MotionBlurModule.INSTANCE.method1468(var5, var1.peek().getPositionMatrix(), var7.getItem());
      }
   }

   @Inject(
      method = "renderMapInBothHands",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderFirstPersonMap(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/item/ItemStack;)V"
      )
   )
   private void captureTwoHandedMap(MatrixStack var1, VertexConsumerProvider var2, int var3, float var4, float var5, float var6, CallbackInfo var7) {
      if (MotionBlurModule.INSTANCE != null) {
         MotionBlurModule.INSTANCE.method1468(Arm.LEFT, var1.peek().getPositionMatrix(), Items.FILLED_MAP);
         MotionBlurModule.INSTANCE.method1468(Arm.RIGHT, var1.peek().getPositionMatrix(), Items.FILLED_MAP);
      }
   }
}
