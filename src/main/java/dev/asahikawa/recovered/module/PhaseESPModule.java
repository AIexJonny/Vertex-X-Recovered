package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type059;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

public class PhaseESPModule extends ClientModule {
   public static PhaseESPModule INSTANCE;
   private final NumberSetting distance = this.register(new NumberSetting("Distance", 0.1, 0.0, 1.0, 0.1));
   private final NumberSetting bevelDistance = this.register(new NumberSetting("BevelDistance", 0.2, 0.0, 1.0, 0.1));
   private final ColorSetting safeFill = this.register(new ColorSetting("SafeFill", new Color(0, 255, 0, 50)).method207(true));
   private final ColorSetting safeBox = this.register(new ColorSetting("SafeBox", new Color(0, 255, 0, 100)).method207(true));
   private final ColorSetting semiSafeFill = this.register(new ColorSetting("SemiSafeFill", new Color(244, 255, 0, 50)).method207(true));
   private final ColorSetting semiSafeBox = this.register(new ColorSetting("SemiSafeBox", new Color(244, 255, 0, 100)).method207(true));
   private final ColorSetting unsafeFill = this.register(new ColorSetting("UnsafeFill", new Color(148, 0, 0, 50)).method207(true));
   private final ColorSetting unsafeBox = this.register(new ColorSetting("UnsafeBox", new Color(148, 0, 0, 100)).method207(true));
   List<BlockPos> fSBBbUVH = new ArrayList<>();
   List<BlockPos> Xx8OMl0 = new ArrayList<>();
   List<BlockPos> field_9Qgq1C = new ArrayList<>();
   int[] Hr80mhK1 = new int[]{1, 0, -1};

   public PhaseESPModule() {
      super("PhaseESP", ClientModule.Category.Render);
      this.setLocalizedName("穿墙显示");
      INSTANCE = this;
   }

   @EventHandler
   public void method17(Type014 var1) {
      this.fSBBbUVH.clear();
      this.Xx8OMl0.clear();
      this.field_9Qgq1C.clear();

      for (int i : this.Hr80mhK1) {
         for (int j : this.Hr80mhK1) {
            BlockPos blockpos = mc.player.getBlockPos().add(i, 0, j);
            double d0 = mc.player.getPos().distanceTo(blockpos.toBottomCenterPos());
            double d2;
            if (i != 0 && j != 0) {
               d2 = this.bevelDistance.getValue() + 1.0;
            } else {
               d2 = this.distance.getValue() + 0.8;
            }

            double d1 = d2;
            if (d0 <= d1) {
               BlockState blockstate = mc.world.getBlockState(blockpos);
               BlockPos blockpos1 = blockpos.down();
               if (blockstate.getBlock() == Blocks.BEDROCK) {
                  Block block = mc.world.getBlockState(blockpos1).getBlock();
                  if (block == Blocks.BEDROCK) {
                     this.fSBBbUVH.add(blockpos);
                  } else {
                     this.field_9Qgq1C.add(blockpos);
                  }
               } else if (blockstate.isFullCube(mc.world, blockpos)) {
                  Block block1 = mc.world.getBlockState(blockpos1).getBlock();
                  if (block1 == Blocks.BEDROCK) {
                     this.Xx8OMl0.add(blockpos);
                  } else {
                     this.field_9Qgq1C.add(blockpos);
                  }
               }
            }
         }
      }
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      this.method828(var1, this.fSBBbUVH, this.safeFill, this.safeBox);
      this.method828(var1, this.field_9Qgq1C, this.unsafeFill, this.unsafeBox);
      this.method828(var1, this.Xx8OMl0, this.semiSafeFill, this.semiSafeBox);
   }

   private void method828(MatrixStack var1, List<BlockPos> var2, ColorSetting var3, ColorSetting var4) {
      for (BlockPos blockpos : var2) {
         Box box = new Box(blockpos.getX(), blockpos.getY(), blockpos.getZ(), blockpos.getX() + 1, blockpos.getY(), blockpos.getZ() + 1);
         if (var3.g55D5fC) {
            Type059.method1429(var1, box, var3.getValue());
         }

         if (var4.g55D5fC) {
            Type059.method1430(var1, box, var4.getValue());
         }
      }
   }

   public enum Type {
      None,
      Air,
      Normal,
      Bedrock;
   }
}
