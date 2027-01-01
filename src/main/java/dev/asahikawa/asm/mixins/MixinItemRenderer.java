package dev.asahikawa.asm.mixins;

import dev.asahikawa.recovered.module.NoRenderModule;
import dev.asahikawa.recovered.other.Type004;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemRenderer.class)
public class MixinItemRenderer {
   @Unique
   private final Type004 flattenedModel = new Type004();
   @Unique
   private ModelTransformationMode renderMode;

   @Inject(method = "renderItem*", at = @At("HEAD"))
   private void getRenderType(
      ItemStack var1,
      ModelTransformationMode var2,
      boolean var3,
      MatrixStack var4,
      VertexConsumerProvider var5,
      int var6,
      int var7,
      BakedModel var8,
      CallbackInfo var9
   ) {
      this.renderMode = var2;
   }

   @ModifyVariable(method = "renderBakedItemModel", at = @At("HEAD"), index = 1, argsOnly = true, require = 0)
   private BakedModel replaceItemModelClass(BakedModel var1, BakedModel var2, ItemStack var3, int var4, int var5, MatrixStack var6, VertexConsumer var7) {
      if (NoRenderModule.INSTANCE.isEnabled()
         && NoRenderModule.INSTANCE.n2DItem.getValue()
         && !NoRenderModule.INSTANCE.renderSidesOfItems.getValue()
         && !var3.isEmpty()
         && !var1.hasDepth()
         && this.renderMode == ModelTransformationMode.GROUND) {
         this.flattenedModel.method49(var1);
         return this.flattenedModel;
      } else {
         return var1;
      }
   }
}
