package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.other.AmbientOcclusionEvent;
import dev.asahikawa.recovered.other.BlockEntityRenderEvent;
import dev.asahikawa.recovered.other.ChunkOcclusionEvent;
import dev.asahikawa.recovered.other.Type030;
import dev.asahikawa.recovered.other.Type042;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;

public class XrayModule extends ClientModule {
   public static XrayModule INSTANCE;
   public final BooleanSetting edit = this.register(new BooleanSetting("Edit", false).method1833(this::mjpWvKTPb));
   private static final ThreadLocal<Mutable> G20BO0To = ThreadLocal.withInitial(Mutable::new);

   public XrayModule() {
      super("Xray", ClientModule.Category.Render);
      this.setLocalizedName("矿物透视");
      INSTANCE = this;
   }

   private void mjpWvKTPb() {
      this.edit.setSilently(false);
      if (!isClientUnavailable()) {
         mc.setScreen(new Type030(new Type042(Frog.XRAY)));
      }
   }

   @Override
   public void onEnable() {
      if (!isClientUnavailable()) {
         mc.worldRenderer.reload();
      }
   }

   @Override
   public void onDisable() {
      mc.worldRenderer.reload();
   }

   public boolean method1345(Block var1) {
      boolean flag;
      if (!Frog.XRAY.method848(var1.getTranslationKey())) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   @EventHandler
   private void onBlockEntityRender(BlockEntityRenderEvent var1) {
      if (this.method1345(var1.WBtSU81.getCachedState().getBlock())) {
         var1.cancel();
      }
   }

   @EventHandler
   private void onChunkOcclusion(ChunkOcclusionEvent var1) {
      var1.cancel();
   }

   @EventHandler
   private void onAmbientOcclusion(AmbientOcclusionEvent var1) {
      var1.S0WwuRj54 = 1.0F;
   }

   public static boolean method1346(BlockState var0) {
      boolean flag;
      if (INSTANCE.isEnabled() && INSTANCE.method1345(var0.getBlock())) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public boolean method1347(BlockState var1, BlockView var2, BlockPos var3, Direction var4, boolean var5) {
      if (!var5 && !this.method1345(var1.getBlock())) {
         BlockPos blockpos = var3.offset(var4);
         BlockState blockstate = var2.getBlockState(blockpos);
         boolean flag;
         if (blockstate.getCullingFace(var2, blockpos, var4.getOpposite()) == VoxelShapes.fullCube()
            && blockstate.getBlock() == var1.getBlock()
            && !method1348(blockpos)) {
            flag = false;
         } else {
            flag = true;
         }

         return flag;
      } else {
         return var5;
      }
   }

   public static boolean method1348(BlockPos var0) {
      for (Direction direction : Direction.values()) {
         if (!mc.world.getBlockState(G20BO0To.get().set(var0, direction)).isOpaque()) {
            return true;
         }
      }

      return false;
   }
}
