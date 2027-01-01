package dev.asahikawa.asm.mixins;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.module.PacketMineModule;
import dev.asahikawa.recovered.other.AmbientOcclusionEvent;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractBlock.class)
public abstract class MixinAbstractBlock {
   @Inject(method = "getAmbientOcclusionLightLevel", at = @At("HEAD"), cancellable = true)
   private void onGetAmbientOcclusionLightLevel(BlockState var1, BlockView var2, BlockPos var3, CallbackInfoReturnable<Float> var4) {
      AmbientOcclusionEvent ambientocclusionevent = Frog.EVENT_BUS.post(AmbientOcclusionEvent.method1495());
      if (ambientocclusionevent.S0WwuRj54 != -1.0F) {
         var4.setReturnValue(ambientocclusionevent.S0WwuRj54);
      }
   }

   @Inject(method = "getCollisionShape", at = @At("HEAD"), cancellable = true)
   private void onComputeNextCollisionBox(BlockState var1, BlockView var2, BlockPos var3, ShapeContext var4, CallbackInfoReturnable<VoxelShape> var5) {
      if (PacketMineModule.INSTANCE != null
         && var3.equals(PacketMineModule.method94())
         && PacketMineModule.INSTANCE.noCollide.getValue()
         && PacketMineModule.juZU7667z) {
         var5.setReturnValue(VoxelShapes.empty());
      }
   }
}
