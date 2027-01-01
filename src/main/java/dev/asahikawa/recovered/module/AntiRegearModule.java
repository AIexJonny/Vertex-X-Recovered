package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.BlockPlaceEvent;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type083;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;

public class AntiRegearModule extends ClientModule {
   public static AntiRegearModule INSTANCE;
   public final List<BlockPos> f6zWi5 = new ArrayList<>();
   private final NumberSetting safeRange = this.register(new NumberSetting("SafeRange", 2.0, 0.0, 8.0, 0.1));
   private final NumberSetting range = this.register(new NumberSetting("Range", 5.0, 0.0, 8.0, 0.1));
   private final BooleanSetting checkSelf = this.register(new BooleanSetting("CheckSelf", true));

   public AntiRegearModule() {
      super("AntiRegear", ClientModule.Category.Combat);
      this.setLocalizedName("反补给");
      INSTANCE = this;
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (PacketMineModule.method94() == null || !(mc.world.getBlockState(PacketMineModule.method94()).getBlock() instanceof ShulkerBoxBlock)) {
         this.f6zWi5.removeIf(var0 -> {
            boolean flag;
            if (!(mc.world.getBlockState(var0).getBlock() instanceof ShulkerBoxBlock)) {
               flag = true;
            } else {
               flag = false;
            }

            return flag;
         });
         if (this.method665() != null) {
            PacketMineModule.INSTANCE.cry2dN3u(this.method665().getPos());
         }
      }
   }

   @EventHandler
   public void onBlockPlace(BlockPlaceEvent var1) {
      if (var1.jL48dS instanceof ShulkerBoxBlock) {
         this.f6zWi5.add(var1.KmGQgZQl3);
      }
   }

   private ShulkerBoxBlockEntity method665() {
      for (BlockEntity blockentity : Type083.method1774()) {
         ShulkerBoxBlockEntity shulkerboxblockentity;
         if (blockentity instanceof ShulkerBoxBlockEntity
            && !(
               MathHelper.sqrt((float)mc.player.squaredDistanceTo((shulkerboxblockentity = (ShulkerBoxBlockEntity)blockentity).getPos().toCenterPos()))
                  <= this.safeRange.getValue()
            )
            && (!this.checkSelf.getValue() || !this.f6zWi5.contains(shulkerboxblockentity.getPos()))
            && MathHelper.sqrt((float)mc.player.squaredDistanceTo(shulkerboxblockentity.getPos().toCenterPos())) <= this.range.getValue()) {
            return shulkerboxblockentity;
         }
      }

      return null;
   }
}
