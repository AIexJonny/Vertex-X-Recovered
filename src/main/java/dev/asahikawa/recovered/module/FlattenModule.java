package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.Type008;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type036;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;

public class FlattenModule extends ClientModule {
   public static FlattenModule INSTANCE;
   private final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", true));
   private final BooleanSetting detectMining = this.register(new BooleanSetting("DetectMining", true));
   private final BooleanSetting inventorySwap = this.register(new BooleanSetting("InventorySwap", true));
   private final BooleanSetting usingPause = this.register(new BooleanSetting("UsingPause", true));
   private final BooleanSetting cover = this.register(new BooleanSetting("Cover", false));
   private final NumberSetting blocksPer = this.register(new NumberSetting("BlocksPer", 2, 1, 8));
   private final NumberSetting delay = this.register(new NumberSetting("Delay", 100, 0, 1000));
   private final Stopwatch X4IJHI1 = new Stopwatch();
   int D054eOK = 0;

   public FlattenModule() {
      super("Flatten", ClientModule.Category.Movement);
      this.setLocalizedName("填平脚下");
      INSTANCE = this;
   }

   @EventHandler
   public void method17(Type014 var1) {
      this.D054eOK = 0;
      if (!this.inventorySwap.getValue() || Type046.IJOI2()) {
         if (!BlinkModule.INSTANCE.isEnabled() || !BlinkModule.INSTANCE.pauseModule.getValue()) {
            if (!this.usingPause.getValue() || !mc.player.isUsingItem()) {
               if (mc.player.isOnGround()) {
                  if (this.X4IJHI1.passedMillis(this.delay.getInt())) {
                     int i = mc.player.getInventory().selectedSlot;
                     int j = this.method52();
                     if (j != -1) {
                        if (Type046.method938()) {
                           BlockPos blockpos = new Type008(mc.player.getX() + 0.5, mc.player.getY() + 0.5, mc.player.getZ() + 0.5).down();
                           BlockPos blockpos1 = new Type008(mc.player.getX() - 0.5, mc.player.getY() + 0.5, mc.player.getZ() + 0.5).down();
                           BlockPos blockpos2 = new Type008(mc.player.getX() + 0.5, mc.player.getY() + 0.5, mc.player.getZ() - 0.5).down();
                           BlockPos blockpos3 = new Type008(mc.player.getX() - 0.5, mc.player.getY() + 0.5, mc.player.getZ() - 0.5).down();
                           if (this.method298(blockpos) || this.method298(blockpos1) || this.method298(blockpos2) || this.method298(blockpos3)) {
                              Type036.method762(blockpos, this.rotate.getValue(), this.usingPause.getValue());
                              Type036.method762(blockpos1, this.rotate.getValue(), this.usingPause.getValue());
                              Type036.method762(blockpos2, this.rotate.getValue(), this.usingPause.getValue());
                              Type036.method762(blockpos3, this.rotate.getValue(), this.usingPause.getValue());
                              this.cry2dN3u(j);
                              this.method297(blockpos, this.rotate.getValue());
                              this.method297(blockpos1, this.rotate.getValue());
                              this.method297(blockpos2, this.rotate.getValue());
                              this.method297(blockpos3, this.rotate.getValue());
                              if (this.inventorySwap.getValue()) {
                                 this.cry2dN3u(j);
                                 Type046.method947();
                              } else {
                                 this.cry2dN3u(i);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void method297(BlockPos var1, boolean var2) {
      if (this.method298(var1)) {
         if (!(this.D054eOK < this.blocksPer.getValue())) {
            return;
         }

         if (Type083.method1783()) {
            Type083.aR186Z.add(var1);
            Type083.method1759(var1, var2);
            this.X4IJHI1.reset();
            this.D054eOK++;
            return;
         }

         Direction direction = Type083.method1763(var1);
         if (direction == null) {
            return;
         }

         this.D054eOK++;
         Type083.aR186Z.add(var1);
         Type083.method1755(var1.offset(direction), direction.getOpposite(), var2);
         this.X4IJHI1.reset();
      }
   }

   private void cry2dN3u(int var1) {
      if (this.inventorySwap.getValue()) {
         Type082.fre9(var1, mc.player.getInventory().selectedSlot);
      } else {
         Type082.fre9(var1);
      }
   }

   private boolean method298(BlockPos var1) {
      if (this.detectMining.getValue() && Frog.BREAK.method1352(var1)) {
         return false;
      }

      if (this.cover.getValue() && mc.world.isAir(var1.up())) {
         return false;
      }

      if (Type083.method1763(var1) == null) {
         return false;
      }

      if (!Type083.gyPM(var1)) {
         return false;
      }

      boolean flag;
      if (!this.jzlPi0(var1)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private boolean jzlPi0(BlockPos var1) {
      for (Entity entity : Type083.method1746(new Box(var1))) {
         if (entity != mc.player
            && entity.isAlive()
            && !(entity instanceof ItemEntity)
            && !(entity instanceof ExperienceOrbEntity)
            && !(entity instanceof ExperienceBottleEntity)
            && !(entity instanceof ArrowEntity)
            && !(entity instanceof EndCrystalEntity)) {
            return true;
         }
      }

      return false;
   }

   private int method52() {
      return this.inventorySwap.getValue() ? Type082.method1731(Blocks.OBSIDIAN) : Type082.method108(Blocks.OBSIDIAN);
   }
}
