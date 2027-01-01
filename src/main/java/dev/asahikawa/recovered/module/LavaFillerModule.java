package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import net.minecraft.block.Blocks;
import net.minecraft.fluid.LavaFluid.Still;
import net.minecraft.util.math.BlockPos;

public class LavaFillerModule extends ClientModule {
   public final NumberSetting placeDelay = this.register(new NumberSetting("PlaceDelay", 50, 0, 500).suffix("ms"));
   private final BooleanSetting inventorySwap = this.register(new BooleanSetting("InventorySwap", true));
   private final NumberSetting range = this.register(new NumberSetting("Range", 5.0, 0.0, 8.0, 0.1));
   private final NumberSetting blocksPer = this.register(new NumberSetting("BlocksPer", 1, 1, 8));
   private final BooleanSetting detectMining = this.register(new BooleanSetting("DetectMining", false));
   private final BooleanSetting usingPause = this.register(new BooleanSetting("UsingPause", true));
   private final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", true));
   private final BooleanSetting packetPlace = this.register(new BooleanSetting("PacketPlace", true));
   private final Stopwatch field_9GKq7xVk = new Stopwatch();
   int gvgm = 0;

   public LavaFillerModule() {
      super("LavaFiller", ClientModule.Category.Misc);
      this.setLocalizedName("自动填岩浆");
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (this.field_9GKq7xVk.passedMillis((long)this.placeDelay.getValue())) {
         if (!this.inventorySwap.getValue() || Type046.IJOI2()) {
            this.gvgm = 0;
            if (this.method52() != -1) {
               if (!this.usingPause.getValue() || !mc.player.isUsingItem()) {
                  for (BlockPos blockpos : Type083.method1776(this.range.getFloat())) {
                     if (mc.world.getBlockState(blockpos).getBlock() == Blocks.LAVA
                        && mc.world.getBlockState(blockpos).getFluidState().getFluid() instanceof Still) {
                        this.method906(blockpos);
                     }
                  }
               }
            }
         }
      }
   }

   private void method906(BlockPos var1) {
      if (var1 != null) {
         if (!this.detectMining.getValue() || !Frog.BREAK.method1352(var1)) {
            if (this.gvgm < this.blocksPer.getValue()) {
               int i = this.method52();
               if (i != -1) {
                  if (Type083.method1744(var1, this.range.getValue(), false)) {
                     int j = mc.player.getInventory().selectedSlot;
                     this.cry2dN3u(i);
                     Type083.method1754(var1, this.rotate.getValue(), this.packetPlace.getValue());
                     if (this.inventorySwap.getValue()) {
                        this.cry2dN3u(i);
                        Type046.method947();
                     } else {
                        this.cry2dN3u(j);
                     }

                     this.gvgm++;
                     this.field_9GKq7xVk.reset();
                  }
               }
            }
         }
      }
   }

   private void cry2dN3u(int var1) {
      if (this.inventorySwap.getValue()) {
         Type082.fre9(var1, mc.player.getInventory().selectedSlot);
      } else {
         Type082.fre9(var1);
      }
   }

   private int method52() {
      return this.inventorySwap.getValue() ? Type082.method1731(Blocks.OBSIDIAN) : Type082.method108(Blocks.OBSIDIAN);
   }
}
