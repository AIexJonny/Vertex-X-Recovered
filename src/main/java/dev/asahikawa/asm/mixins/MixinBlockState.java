package dev.asahikawa.asm.mixins;

import com.mojang.serialization.MapCodec;
import dev.asahikawa.Frog;
import dev.asahikawa.recovered.other.Type024;
import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.state.property.Property;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(BlockState.class)
public abstract class MixinBlockState extends AbstractBlockState {
   public MixinBlockState(Block var1, Reference2ObjectArrayMap<Property<?>, Comparable<?>> var2, MapCodec<BlockState> var3) {
      super(var1, var2, var3);
   }

   public ActionResult onUse(World var1, PlayerEntity var2, BlockHitResult var3) {
      Frog.EVENT_BUS.post(Type024.method540(BlockState.class.cast(this)));
      return super.onUse(var1, var2, var3);
   }
}
