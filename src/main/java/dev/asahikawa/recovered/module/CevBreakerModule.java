package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type036;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class CevBreakerModule extends ClientModule {
   public static CevBreakerModule INSTANCE;
   private final NumberSetting targetRange = this.register(new NumberSetting("TargetRange", 5.0, 0.0, 8.0, 0.1));
   private final NumberSetting breakRange = this.register(new NumberSetting("BreakRange", 5.0, 0.0, 8.0, 0.1));
   private final NumberSetting delay = this.register(new NumberSetting("Delay", 100, 0, 500).suffix("ms"));
   private final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", true));
   private final BooleanSetting ground = this.register(new BooleanSetting("Ground", true));
   private final BooleanSetting inventorySwap = this.register(new BooleanSetting("InventorySwap", true));
   private final BooleanSetting top = this.register(new BooleanSetting("Top", false));
   private final BooleanSetting bevel = this.register(new BooleanSetting("Bevel", true));
   private final Stopwatch nEK3S0j = new Stopwatch();
   private PlayerEntity uXeHMZoh = null;

   public CevBreakerModule() {
      super("CevBreaker", ClientModule.Category.Combat);
      this.setLocalizedName("自动炸头");
      INSTANCE = this;
   }

   public static boolean method51(BlockPos var0) {
      boolean flag;
      if (!mc.world.isAir(var0)
         || !Type083.method1751(var0, false)
         || !Type083.method1751(var0.up(), false)
         || ClientSettingModule.INSTANCE.n112.getValue() && !mc.world.isAir(var0.up())) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (!this.inventorySwap.getValue() || Type046.IJOI2()) {
         if (!this.ground.getValue() || mc.player.isOnGround()) {
            PacketMineModule.INSTANCE.crystal.setValue(true);
            this.uXeHMZoh = Type036.method769(this.targetRange.getValue());
            if (this.uXeHMZoh != null) {
               BlockPos blockpos1 = Type046.method942(this.uXeHMZoh);
               if (PacketMineModule.method94() != null) {
                  for (Direction direction : Direction.values()) {
                     if (direction != Direction.DOWN && (direction != Direction.UP ? this.bevel.getValue() : this.top.getValue())) {
                        BlockPos blockpos = blockpos1.up(1).offset(direction);
                        if (!(blockpos.up().toCenterPos().distanceTo(mc.player.getPos()) > this.breakRange.getValue())
                           && PacketMineModule.method94().equals(blockpos1.up(1).offset(direction))) {
                           if (method51(blockpos1.up(2).offset(direction))) {
                              if (mc.world.isAir(blockpos)) {
                                 if (Type083.method298(blockpos)) {
                                    if (!this.nEK3S0j.passedMillis(this.delay.getValue())) {
                                       return;
                                    }

                                    this.method53(blockpos);
                                    this.nEK3S0j.reset();
                                    return;
                                 }
                              } else if (this.method54(blockpos) == Blocks.OBSIDIAN) {
                                 PacketMineModule.INSTANCE.cry2dN3u(blockpos);
                                 this.nEK3S0j.reset();
                                 return;
                              }
                           } else if (Type083.method1750(blockpos1.up(2).offset(direction))) {
                              if (mc.world.isAir(blockpos)) {
                                 return;
                              }

                              if (this.method54(blockpos) == Blocks.OBSIDIAN) {
                                 PacketMineModule.INSTANCE.cry2dN3u(blockpos);
                                 this.nEK3S0j.reset();
                                 return;
                              }
                           }
                        }
                     }
                  }
               }

               for (Direction direction1 : Direction.values()) {
                  BlockPos blockpos2;
                  if (direction1 != Direction.DOWN
                     && (direction1 != Direction.UP ? this.bevel.getValue() : this.top.getValue())
                     && !((blockpos2 = blockpos1.up(1).offset(direction1)).up().toCenterPos().distanceTo(mc.player.getPos()) > this.breakRange.getValue())) {
                     if (method51(blockpos1.up(2).offset(direction1))) {
                        if (mc.world.isAir(blockpos2)) {
                           if (Type083.method298(blockpos2)) {
                              if (!this.nEK3S0j.passedMillis(this.delay.getValue())) {
                                 return;
                              }

                              this.method53(blockpos2);
                              this.nEK3S0j.reset();
                              break;
                           }
                        } else if (this.method54(blockpos2) == Blocks.OBSIDIAN) {
                           PacketMineModule.INSTANCE.cry2dN3u(blockpos2);
                           this.nEK3S0j.reset();
                           break;
                        }
                     } else if (Type083.method1750(blockpos1.up(2).offset(direction1))) {
                        if (mc.world.isAir(blockpos2)) {
                           break;
                        }

                        if (this.method54(blockpos2) == Blocks.OBSIDIAN) {
                           PacketMineModule.INSTANCE.cry2dN3u(blockpos2);
                           this.nEK3S0j.reset();
                           break;
                        }
                     }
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

   private void method53(BlockPos var1) {
      int i = this.method52();
      if (i != -1) {
         int j = mc.player.getInventory().selectedSlot;
         if (Type083.method298(var1)) {
            if (Type083.method1783()) {
               this.cry2dN3u(i);
               Type083.aR186Z.add(var1);
               Type083.method1759(var1, this.rotate.getValue());
               if (this.inventorySwap.getValue()) {
                  this.cry2dN3u(i);
                  Type046.method947();
               } else {
                  this.cry2dN3u(j);
               }

               return;
            }

            Direction direction = Type083.method1763(var1);
            if (direction == null) {
               return;
            }

            this.cry2dN3u(i);
            Type083.aR186Z.add(var1);
            Type083.method1755(var1.offset(direction), direction.getOpposite(), this.rotate.getValue());
            if (this.inventorySwap.getValue()) {
               this.cry2dN3u(i);
               Type046.method947();
            } else {
               this.cry2dN3u(j);
            }
         }
      }
   }

   @Override
   public String getInfo() {
      return this.uXeHMZoh != null ? this.uXeHMZoh.getName().getString() : null;
   }

   private Block method54(BlockPos var1) {
      return mc.world.getBlockState(var1).getBlock();
   }
}
