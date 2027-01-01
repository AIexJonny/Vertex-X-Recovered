package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.Type008;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type036;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Blocks;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;

public class BlockerModule extends ClientModule {
   public static BlockerModule INSTANCE;
   private final EnumSetting<BlockerModule.Page> page = this.register(new EnumSetting<>("Page", BlockerModule.Page.General));
   final List<BlockPos> R3Xzf = new ArrayList<>();
   final List<BlockPos> w93mZ6V = new ArrayList<>();
   final List<BlockPos> OxR108SY = new ArrayList<>();
   private final Stopwatch eIz3Aake = new Stopwatch();
   private final NumberSetting placeDelay = this.register(new NumberSetting("PlaceDelay", 50, 0, 500, () -> {
      boolean flag;
      if (this.page.getValue() == BlockerModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting blocksPer = this.register(new NumberSetting("BlocksPer", 1, 1, 8, () -> {
      boolean flag;
      if (this.page.getValue() == BlockerModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", true, () -> {
      boolean flag;
      if (this.page.getValue() == BlockerModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting breakSetting = this.register(new BooleanSetting("Break", true, () -> {
      boolean flag;
      if (this.page.getValue() == BlockerModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting inventorySwap = this.register(new BooleanSetting("InventorySwap", true, () -> {
      boolean flag;
      if (this.page.getValue() == BlockerModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting bevelCev = this.register(new BooleanSetting("BevelCev", true, () -> {
      boolean flag;
      if (this.page.getValue() == BlockerModule.Page.Target) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting burrow = this.register(new BooleanSetting("Burrow", true, () -> {
      boolean flag;
      if (this.page.getValue() == BlockerModule.Page.Target) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting face = this.register(new BooleanSetting("Face", true, () -> {
      boolean flag;
      if (this.page.getValue() == BlockerModule.Page.Target) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method1830());
   private final BooleanSetting faceUp = this.register(new BooleanSetting("FaceUp", false, () -> {
      boolean flag;
      if (this.page.getValue() == BlockerModule.Page.Target && this.face.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting feet = this.register(new BooleanSetting("Feet", true, () -> {
      boolean flag;
      if (this.page.getValue() == BlockerModule.Page.Target) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method1830());
   private final BooleanSetting extend = this.register(new BooleanSetting("Extend", false, () -> {
      boolean flag;
      if (this.page.getValue() == BlockerModule.Page.Target && this.feet.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting onlySurround = this.register(new BooleanSetting("OnlySurround", true, () -> {
      boolean flag;
      if (this.page.getValue() == BlockerModule.Page.Target && this.feet.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting inAirPause = this.register(new BooleanSetting("InAirPause", false, () -> {
      boolean flag;
      if (this.page.getValue() == BlockerModule.Page.Check) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting detectMining = this.register(new BooleanSetting("DetectMining", true, () -> {
      boolean flag;
      if (this.page.getValue() == BlockerModule.Page.Check) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting eatingPause = this.register(new BooleanSetting("EatingPause", true, () -> {
      boolean flag;
      if (this.page.getValue() == BlockerModule.Page.Check) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private int field_86Y450 = 0;
   private BlockPos i8jOVlQ;

   public BlockerModule() {
      super("Blocker", ClientModule.Category.Combat);
      this.setLocalizedName("水晶阻挡");
      INSTANCE = this;
   }

   @EventHandler
   public void method17(Type014 var1) {
      this.OxR108SY.clear();
      if (!this.inventorySwap.getValue() || Type046.IJOI2()) {
         if (!BlinkModule.INSTANCE.isEnabled() || !BlinkModule.INSTANCE.pauseModule.getValue()) {
            if (this.eIz3Aake.passedMillis(this.placeDelay.getValue())) {
               if (!this.eatingPause.getValue() || !mc.player.isUsingItem()) {
                  this.field_86Y450 = 0;
                  if (this.i8jOVlQ != null && !this.i8jOVlQ.equals(Type046.method943(true))) {
                     this.R3Xzf.clear();
                     this.w93mZ6V.clear();
                  }

                  this.i8jOVlQ = Type046.method943(true);
                  double[] adouble = new double[]{AntiCheatModule.method1497(), -AntiCheatModule.method1497(), 0.0};
                  if (this.bevelCev.getValue()) {
                     for (Direction direction : Direction.values()) {
                        BlockPos blockpos;
                        if (direction != Direction.DOWN
                           && !this.wiNR(this.i8jOVlQ.offset(direction).up())
                           && this.method676(blockpos = this.i8jOVlQ.offset(direction).up(2))
                           && !this.R3Xzf.contains(blockpos)) {
                           this.R3Xzf.add(blockpos);
                        }
                     }
                  }

                  if (this.face.getValue() && (!this.onlySurround.getValue() || SurroundModule.INSTANCE.isEnabled() || SelfTrapModule.INSTANCE.isEnabled())) {
                     for (double d1 : adouble) {
                        for (double d0 : adouble) {
                           for (Direction direction1 : Direction.values()) {
                              for (int i = 0; i < 3; i++) {
                                 BlockPos blockpos1 = new Type008(mc.player.getX() + d1, mc.player.getY() + 0.5, mc.player.getZ() + d0)
                                    .offset(direction1, 1)
                                    .up();
                                 BlockPos blockpos2 = new Type008(mc.player.getX() + d1, mc.player.getY() + 0.5, mc.player.getZ() + d0)
                                    .offset(direction1, i)
                                    .up();
                                 if (this.method676(blockpos2) && !this.R3Xzf.contains(blockpos2) && !Frog.HOLE.jfQSmAs(blockpos1)) {
                                    this.R3Xzf.add(blockpos2);
                                 }
                              }
                           }
                        }
                     }

                     if (this.faceUp.getValue()) {
                        for (Direction direction3 : Direction.values()) {
                           BlockPos blockpos4;
                           if (direction3 != Direction.DOWN
                              && !this.wiNR(this.i8jOVlQ.offset(direction3).up())
                              && this.method676(blockpos4 = this.i8jOVlQ.offset(direction3).up(2))
                              && !this.R3Xzf.contains(blockpos4)) {
                              this.R3Xzf.add(blockpos4);
                           }
                        }
                     }
                  }

                  if (this.method224() != -1) {
                     this.R3Xzf.removeIf(var0 -> {
                        boolean flag;
                        if (!Type083.method1745(var0, true)) {
                           flag = true;
                        } else {
                           flag = false;
                        }

                        return flag;
                     });
                     if (this.burrow.getValue()) {
                        for (double d2 : adouble) {
                           for (double d5 : adouble) {
                              Type008 type008 = new Type008(mc.player.getX() + d2, mc.player.getY(), mc.player.getZ() + d5);
                              if (!this.wiNR(type008) && Frog.BREAK.method1352(type008)) {
                                 for (Direction direction6 : Direction.values()) {
                                    if (direction6 != Direction.DOWN && direction6 != Direction.UP) {
                                       BlockPos blockpos8 = type008.offset(direction6);
                                       if (!this.detectMining.getValue() || !Frog.BREAK.method1352(blockpos8)) {
                                          if (this.breakSetting.getValue()) {
                                             Type036.method762(blockpos8, this.rotate.getValue(), false);
                                          }

                                          if (Type083.method1744(blockpos8, 6.0, this.breakSetting.getValue())) {
                                             this.w93mZ6V.add(blockpos8);
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }

                     if (this.feet.getValue() && (!this.onlySurround.getValue() || SurroundModule.INSTANCE.isEnabled() || SelfTrapModule.INSTANCE.isEnabled())) {
                        for (double d3 : adouble) {
                           for (double d6 : adouble) {
                              for (Direction direction4 : Direction.values()) {
                                 BlockPos blockpos6 = new Type008(mc.player.getX() + d3, mc.player.getY() + 0.5, mc.player.getZ() + d6).offset(direction4);
                                 if (!this.wiNR(blockpos6) && Frog.BREAK.method1352(blockpos6)) {
                                    for (Direction direction2 : Direction.values()) {
                                       BlockPos blockpos3 = blockpos6.offset(direction2);
                                       if (!this.detectMining.getValue() || !Frog.BREAK.method1352(blockpos3)) {
                                          if (this.breakSetting.getValue()) {
                                             Type036.method762(blockpos3, this.rotate.getValue(), false);
                                          }

                                          if (Type083.method1744(blockpos3, 6.0, this.breakSetting.getValue())) {
                                             this.w93mZ6V.add(blockpos3);
                                          } else if (Type083.gyPM(blockpos3) && !Type083.method1748(blockpos3, true) && this.method675(blockpos3) != null) {
                                             this.w93mZ6V.add(this.method675(blockpos3));
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }

                     if (this.feet.getValue()
                        && this.extend.getValue()
                        && (!this.onlySurround.getValue() || SurroundModule.INSTANCE.isEnabled() || SelfTrapModule.INSTANCE.isEnabled())) {
                        for (double d4 : adouble) {
                           for (double d7 : adouble) {
                              for (Direction direction5 : Direction.values()) {
                                 BlockPos blockpos7;
                                 if (direction5 != Direction.UP
                                    && direction5 != Direction.DOWN
                                    && !this.wiNR(
                                       blockpos7 = new Type008(mc.player.getX() + d4, mc.player.getY() + 0.5, mc.player.getZ() + d7).offset(direction5)
                                    )) {
                                    for (Direction direction7 : Direction.values()) {
                                       BlockPos blockpos9;
                                       if (direction7 != Direction.UP
                                          && direction7 != Direction.DOWN
                                          && AutoCrystalModule.INSTANCE.method1170(blockpos9 = blockpos7.offset(direction7), true, true)
                                          && (!this.detectMining.getValue() || !Frog.BREAK.method1352(blockpos9))) {
                                          if (this.breakSetting.getValue()) {
                                             Type036.method762(blockpos9, this.rotate.getValue(), false);
                                          }

                                          if (Type083.method1744(blockpos9, 6.0, this.breakSetting.getValue())) {
                                             this.w93mZ6V.add(blockpos9);
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }

                     this.w93mZ6V.removeIf(var0 -> {
                        boolean flag;
                        if (!Type083.method1745(var0, true)) {
                           flag = true;
                        } else {
                           flag = false;
                        }

                        return flag;
                     });
                     if (!this.inAirPause.getValue() || mc.player.isOnGround()) {
                        if (!this.w93mZ6V.isEmpty()) {
                           int j = mc.player.getInventory().selectedSlot;
                           int k = this.method224();
                           if (k != -1) {
                              this.cry2dN3u(k);

                              for (BlockPos blockpos5 : this.w93mZ6V) {
                                 if (Type083.method1744(blockpos5, 6.0, this.breakSetting.getValue())) {
                                    this.DyfdmL4(blockpos5);
                                 }
                              }

                              if (this.inventorySwap.getValue()) {
                                 this.cry2dN3u(k);
                                 Type046.method947();
                              } else {
                                 this.cry2dN3u(j);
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

   public BlockPos method675(BlockPos var1) {
      for (Direction direction : Direction.values()) {
         if (direction != Direction.UP
            && (!this.detectMining.getValue() || !Frog.BREAK.method1352(var1.offset(direction)))
            && Type083.method1769(var1.offset(direction), direction.getOpposite())
            && Type083.method1743(var1.offset(direction), 6.0)) {
            return var1.offset(direction);
         }
      }

      return null;
   }

   private boolean method676(BlockPos var1) {
      return Type083.method1747(new Box(var1)).stream().anyMatch(var1x -> var1x.getBlockPos().equals(var1));
   }

   private boolean wiNR(BlockPos var1) {
      boolean flag;
      if (mc.world.getBlockState(var1).getBlock() == Blocks.BEDROCK) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private void DyfdmL4(BlockPos var1) {
      if (!this.OxR108SY.contains(var1)) {
         this.OxR108SY.add(var1);
         if (this.field_86Y450 < this.blocksPer.getValue()) {
            Type083.method859(var1, this.rotate.getValue());
            this.eIz3Aake.reset();
            this.field_86Y450++;
         }
      }
   }

   private void method677(BlockPos var1) {
      if (!this.OxR108SY.contains(var1)) {
         this.OxR108SY.add(var1);
         if (this.field_86Y450 < this.blocksPer.getValue()) {
            if (!this.detectMining.getValue() || !Frog.BREAK.method1352(var1)) {
               int i = mc.player.getInventory().selectedSlot;
               int j = this.method224();
               if (j != -1) {
                  this.cry2dN3u(j);
                  Type083.method859(var1, this.rotate.getValue());
                  this.eIz3Aake.reset();
                  if (this.inventorySwap.getValue()) {
                     this.cry2dN3u(j);
                     Type046.method947();
                  } else {
                     this.cry2dN3u(i);
                  }

                  this.field_86Y450++;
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

   private int method224() {
      return this.inventorySwap.getValue() ? Type082.method1731(Blocks.OBSIDIAN) : Type082.method108(Blocks.OBSIDIAN);
   }

   public enum Page {
      General,
      Target,
      Check;
   }
}
