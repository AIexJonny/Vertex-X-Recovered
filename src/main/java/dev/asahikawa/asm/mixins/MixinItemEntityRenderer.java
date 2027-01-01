package dev.asahikawa.asm.mixins;

import dev.asahikawa.recovered.module.NoRenderModule;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.ItemEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory.Context;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemEntityRenderer.class)
public abstract class MixinItemEntityRenderer extends EntityRenderer<ItemEntity> {
   @Final
   @Shadow
   private ItemRenderer itemRenderer;
   @Final
   @Shadow
   private Random random;

   protected MixinItemEntityRenderer(Context var1) {
      super(var1);
   }

   @Unique
   private static int getRenderedAmount(ItemStack var0) {
      int i = var0.getCount();
      if (i <= 1) {
         return 1;
      } else if (i <= 16) {
         return 2;
      } else if (i <= 32) {
         return 3;
      } else {
         return i <= 48 ? 4 : 5;
      }
   }

   @Inject(method = "render*", at = @At("HEAD"), cancellable = true)
   public void render(ItemEntity var1, float var2, float var3, MatrixStack var4, VertexConsumerProvider var5, int var6, CallbackInfo var7) {
      if (NoRenderModule.INSTANCE.isEnabled() && NoRenderModule.INSTANCE.n2DItem.getValue()) {
         var4.push();
         ItemStack itemstack = var1.getStack();
         long i = itemstack.isEmpty() ? 187L : Item.getRawId(itemstack.getItem()) + itemstack.getDamage();
         this.random.setSeed(i);
         BakedModel bakedmodel = this.itemRenderer.getModel(itemstack, var1.getWorld(), null, var1.getId());
         boolean flag = bakedmodel.hasDepth();
         this.shadowRadius = NoRenderModule.INSTANCE.castShadow.getValue() ? 0.15F : 0.0F;
         float f2 = MathHelper.sin((var1.getItemAge() + var3) / 10.0F + var1.uniqueOffset) * 0.1F + 0.1F;
         float f3 = bakedmodel.getTransformation().getTransformation(ModelTransformationMode.GROUND).scale.y();
         var4.translate(0.0F, f2 + 0.25F * f3, 0.0F);
         var4.multiply(this.dispatcher.getRotation());
         float f4 = bakedmodel.getTransformation().ground.scale.x();
         float f5 = bakedmodel.getTransformation().ground.scale.y();
         float f6 = bakedmodel.getTransformation().ground.scale.z();
         int j = getRenderedAmount(itemstack);
         if (!flag) {
            float f7 = -0.0F * (j - 1) * 0.5F * f4;
            float f1 = -0.0F * (j - 1) * 0.5F * f5;
            float f = -0.09375F * (j - 1) * 0.5F * f6;
            var4.translate(f7, f1, f);
         }

         for (int k = 0; k < j; k++) {
            var4.push();
            if (k > 0) {
               if (flag) {
                  float f11 = (this.random.nextFloat() * 2.0F - 1.0F) * 0.15F;
                  float f9 = (this.random.nextFloat() * 2.0F - 1.0F) * 0.15F;
                  float f8 = (this.random.nextFloat() * 2.0F - 1.0F) * 0.15F;
                  var4.translate(f11, f9, f8);
               } else {
                  float f12 = (this.random.nextFloat() * 2.0F - 1.0F) * 0.15F * 0.5F;
                  float f10 = (this.random.nextFloat() * 2.0F - 1.0F) * 0.15F * 0.5F;
                  var4.translate(f12, f10, 0.0F);
               }
            }

            this.itemRenderer.renderItem(itemstack, ModelTransformationMode.GROUND, false, var4, var5, var6, OverlayTexture.DEFAULT_UV, bakedmodel);
            var4.pop();
            if (!flag) {
               var4.translate(0.0F * f4, 0.0F * f5, 0.0425F * f6);
            }
         }

         var4.pop();
         super.render(var1, var2, var3, var4, var5, var6);
         var7.cancel();
      }
   }
}
