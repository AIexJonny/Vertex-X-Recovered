package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.Type007;
import dev.asahikawa.recovered.other.Type008;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type036;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import java.util.ArrayList;
import net.minecraft.block.Blocks;
import net.minecraft.block.ConcretePowderBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ElytraItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class AutoTrapModule extends ClientModule {
   public static AutoTrapModule INSTANCE;
   public final NumberSetting delay = this.register(new NumberSetting("Delay", 100, 0, 500).suffix("ms"));
   private final EnumSetting<AutoTrapModule.TargetMode> targetMode = this.register(new EnumSetting<>("TargetMode", AutoTrapModule.TargetMode.Single));
   private final EnumSetting<AutoTrapModule.Mode> blockForHead = this.register(new EnumSetting<>("BlockForHead", AutoTrapModule.Mode.Anchor));
   final ArrayList<BlockPos> field_6TXpb2IHx = new ArrayList<>();
   final ArrayList<BlockPos> field_6w0seaIk = new ArrayList<>();
   private final Stopwatch Ps95K8D = new Stopwatch();
   private final NumberSetting placeRange = this.register(new NumberSetting("PlaceRange", 4.0, 1.0, 6.0).suffix("m"));
   private final NumberSetting blocksPer = this.register(new NumberSetting("BlocksPer", 1, 1, 8));
   public final NumberSetting predictTicks = this.register(new NumberSetting("PredictTicks", 2.0, 0.0, 50.0, 1.0));
   private final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", true));
   private final BooleanSetting autoDisable = this.register(new BooleanSetting("AutoDisable", true));
   private final NumberSetting range = this.register(new NumberSetting("Range", 5.0, 1.0, 8.0).suffix("m"));
   private final BooleanSetting detectMining = this.register(new BooleanSetting("DetectMining", false));
   private final BooleanSetting helper = this.register(new BooleanSetting("Helper", true));
   private final BooleanSetting inventorySwap = this.register(new BooleanSetting("InventorySwap", true));
   private final BooleanSetting onlyCrawling = this.register(new BooleanSetting("OnlyCrawling", false));
   private final BooleanSetting checkElytra = this.register(new BooleanSetting("CheckElytra", false));
   private final BooleanSetting extend = this.register(new BooleanSetting("Extend", true));
   private final BooleanSetting antiStep = this.register(new BooleanSetting("AntiStep", false));
   private final BooleanSetting onlyBreak = this.register(new BooleanSetting("OnlyBreak", false, this.antiStep::getValue));
   private final BooleanSetting head = this.register(new BooleanSetting("Head", true));
   private final BooleanSetting headExtend = this.register(new BooleanSetting("HeadExtend", true));
   private final BooleanSetting chestUp = this.register(new BooleanSetting("ChestUp", true));
   private final BooleanSetting onlyBreaking = this.register(new BooleanSetting("OnlyBreaking", false, this.chestUp::getValue));
   private final BooleanSetting chest = this.register(new BooleanSetting("Chest", true));
   private final BooleanSetting onlyGround = this.register(new BooleanSetting("OnlyGround", false, this.chest::getValue));
   private final BooleanSetting ignoreCrawling = this.register(new BooleanSetting("IgnoreCrawling", false, this.chest::getValue));
   private final BooleanSetting legs = this.register(new BooleanSetting("Legs", false));
   private final BooleanSetting legAnchor = this.register(new BooleanSetting("LegAnchor", true));
   private final BooleanSetting down = this.register(new BooleanSetting("Down", false));
   private final BooleanSetting onlyHole = this.register(new BooleanSetting("OnlyHole", false));
   private final BooleanSetting breakSetting = this.register(new BooleanSetting("Break", true));
   private final BooleanSetting usingPause = this.register(new BooleanSetting("UsingPause", true));
   private final BooleanSetting selfGround = this.register(new BooleanSetting("SelfGround", true));
   public PlayerEntity field_5RC1;
   int N9Zo = 0;

   public AutoTrapModule() {
      super("AutoTrap", ClientModule.Category.Combat);
      this.setLocalizedName("自动困住");
      INSTANCE = this;
   }

   @EventHandler
   public void method17(Type014 var1) {
      this.field_6TXpb2IHx.clear();
      this.field_6w0seaIk.clear();
      this.N9Zo = 0;
      this.field_5RC1 = null;
      if (!this.selfGround.getValue() || mc.player.isOnGround()) {
         if (!this.inventorySwap.getValue() || Type046.IJOI2()) {
            if (!BlinkModule.INSTANCE.isEnabled() || !BlinkModule.INSTANCE.pauseModule.getValue()) {
               if (!this.usingPause.getValue() || !mc.player.isUsingItem()) {
                  if (this.Ps95K8D.passedMillis((long)this.delay.getValue())) {
                     if (this.targetMode.getValue() == AutoTrapModule.TargetMode.Single) {
                        this.field_5RC1 = Type036.method769(this.range.getValue());
                        if (this.field_5RC1 == null) {
                           if (this.autoDisable.getValue()) {
                              this.disable();
                           }

                           return;
                        }

                        this.method787(this.field_5RC1);
                     } else if (this.targetMode.getValue() == AutoTrapModule.TargetMode.Multi) {
                        boolean flag = false;

                        for (PlayerEntity playerentity : Type036.method761(this.range.getValue())) {
                           flag = true;
                           this.field_5RC1 = playerentity;
                           this.method787(this.field_5RC1);
                        }

                        if (!flag) {
                           if (this.autoDisable.getValue()) {
                              this.disable();
                           }

                           this.field_5RC1 = null;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void method787(PlayerEntity var1) {
      if (!this.onlyHole.getValue() || Frog.HOLE.method1527(Type046.method942(var1))) {
         if (!this.onlyCrawling.getValue()
            || var1.isCrawling()
            || this.checkElytra.getValue()
               && ((ItemStack)var1.getInventory().armor.get(2)).getItem() instanceof ElytraItem
               && (!(mc.player.getY() < var1.getY() + 1.0) || var1.isFallFlying())) {
            Vec3d vec3d1;
            if (this.predictTicks.getValue() > 0.0) {
               vec3d1 = Type007.method166(var1, this.predictTicks.getInt());
            } else {
               vec3d1 = var1.getPos();
            }

            Vec3d vec3d = vec3d1;
            this.method788(var1, new Type008(vec3d.getX(), vec3d.getY(), vec3d.getZ()));
         }
      }
   }

   private void method788(PlayerEntity var1, BlockPos var2) {
      if (var2 != null) {
         if (!this.field_6TXpb2IHx.contains(var2)) {
            this.field_6TXpb2IHx.add(var2);
            int j = var1.isCrawling() ? 1 : 2;
            int i = var1.isCrawling() ? 0 : 1;
            if (this.legs.getValue()) {
               for (Direction direction : Direction.values()) {
                  if (direction != Direction.DOWN && direction != Direction.UP) {
                     BlockPos blockpos1 = var2.offset(direction);
                     byte b2 = this.legAnchor.getValue() ? (byte)1 : (byte)0;
                     boolean flag = false;
                     byte b1 = 0;
                     byte b0 = b2;
                     BlockPos blockpos2 = blockpos1;
                     this.method790(blockpos2, (long)b0 << 32 | b1 & 4294967295L, flag);
                     if (Type083.method1763(blockpos1) == null
                        && Type083.method1745(blockpos1, this.breakSetting.getValue())
                        && this.method675(blockpos1) != null) {
                        this.method677(this.method675(blockpos1));
                     }
                  }
               }
            }

            if (this.headExtend.getValue()) {
               int[] aint = new int[]{1, 0, -1};

               for (int i2 : aint) {
                  for (int k : aint) {
                     BlockPos blockpos = var2.add(k, 0, i2);
                     if (this.ESCSRJOu(new BlockPos(blockpos))) {
                        BlockPos blockpos13 = blockpos.up(j);
                        int k2 = this.blockForHead.getValue() == AutoTrapModule.Mode.Anchor ? 1 : 0;
                        int j3 = this.blockForHead.getValue() == AutoTrapModule.Mode.Concrete ? 1 : 0;
                        boolean flag1 = this.blockForHead.getValue() == AutoTrapModule.Mode.Web;
                        int i1 = j3;
                        int l = k2;
                        BlockPos blockpos3 = blockpos13;
                        this.method790(blockpos3, (long)l << 32 | i1 & 4294967295L, flag1);
                     }
                  }
               }
            }

            if (this.head.getValue() && Type083.method1745(var2.up(j), this.breakSetting.getValue())) {
               if (Type083.method1763(var2.up(j)) == null) {
                  boolean flag3 = this.helper.getValue();
                  if (this.method675(var2.up(j)) != null) {
                     this.method677(this.method675(var2.up(j)));
                     flag3 = false;
                  }

                  if (flag3) {
                     for (Direction direction1 : Direction.values()) {
                        if (direction1 != Direction.DOWN && direction1 != Direction.UP) {
                           BlockPos blockpos9 = var2.offset(direction1).up(i);
                           if (Type083.method1769(var2.offset(direction1).up(), direction1.getOpposite())
                              && Type083.method1745(blockpos9.up(i), this.breakSetting.getValue())
                              && Type083.method1744(blockpos9, this.placeRange.getValue(), this.breakSetting.getValue())) {
                              this.method677(blockpos9);
                              flag3 = false;
                              break;
                           }
                        }
                     }

                     if (flag3) {
                        for (Direction direction2 : Direction.values()) {
                           if (direction2 != Direction.DOWN && direction2 != Direction.UP) {
                              BlockPos blockpos10 = var2.offset(direction2).up(i);
                              if (Type083.method1769(var2.offset(direction2).up(), direction2.getOpposite())
                                 && Type083.method1745(blockpos10.up(i), this.breakSetting.getValue())
                                 && Type083.method1763(blockpos10) == null
                                 && Type083.method1745(blockpos10, this.breakSetting.getValue())
                                 && this.method675(blockpos10) != null) {
                                 this.method677(this.method675(blockpos10));
                                 flag3 = false;
                                 break;
                              }
                           }
                        }

                        if (flag3) {
                           for (Direction direction3 : Direction.values()) {
                              if (direction3 != Direction.DOWN && direction3 != Direction.UP) {
                                 BlockPos blockpos11 = var2.offset(direction3).up(i);
                                 if (Type083.method1769(var2.offset(direction3).up(), direction3.getOpposite())
                                    && Type083.method1745(blockpos11.up(i), this.breakSetting.getValue())
                                    && Type083.method1763(blockpos11) == null
                                    && Type083.method1745(blockpos11, this.breakSetting.getValue())
                                    && this.method675(blockpos11) != null
                                    && Type083.method1763(blockpos11.down()) == null
                                    && Type083.method1745(blockpos11.down(), this.breakSetting.getValue())
                                    && this.method675(blockpos11.down()) != null) {
                                    this.method677(this.method675(blockpos11.down()));
                                    break;
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               BlockPos blockpos12 = var2.up(j);
               int l2 = this.blockForHead.getValue() == AutoTrapModule.Mode.Anchor ? 1 : 0;
               int i3 = this.blockForHead.getValue() == AutoTrapModule.Mode.Concrete ? 1 : 0;
               boolean flag2 = this.blockForHead.getValue() == AutoTrapModule.Mode.Web;
               int k1 = i3;
               int j1 = l2;
               BlockPos blockpos4 = blockpos12;
               this.method790(blockpos4, (long)j1 << 32 | k1 & 4294967295L, flag2);
            }

            if (this.antiStep.getValue() && (Frog.BREAK.method1352(var2.up(j)) || !this.onlyBreak.getValue())) {
               if (Type083.method1763(var2.up(3)) == null
                  && Type083.method1745(var2.up(3), this.breakSetting.getValue())
                  && this.method789(var2.up(3), Direction.DOWN) != null) {
                  this.method677(this.method675(var2.up(3)));
               }

               this.method677(var2.up(3));
            }

            if (this.down.getValue()) {
               BlockPos blockpos6 = var2.down();
               this.method677(blockpos6);
               if (Type083.method1763(blockpos6) == null && Type083.method1745(blockpos6, this.breakSetting.getValue()) && this.method675(blockpos6) != null) {
                  this.method677(this.method675(blockpos6));
               }
            }

            if (this.chestUp.getValue()) {
               for (Direction direction4 : Direction.values()) {
                  if (direction4 != Direction.DOWN && direction4 != Direction.UP) {
                     BlockPos blockpos7 = var2.offset(direction4).up(j);
                     if (!this.onlyBreaking.getValue() || Frog.BREAK.method1352(var2.up(j))) {
                        this.method677(blockpos7);
                        if (Type083.method1763(blockpos7) == null && Type083.method1745(blockpos7, this.breakSetting.getValue())) {
                           if (this.method675(blockpos7) != null) {
                              this.method677(this.method675(blockpos7));
                           } else if (Type083.method1763(blockpos7.down()) == null
                              && Type083.method1745(blockpos7.down(), this.breakSetting.getValue())
                              && this.method675(blockpos7.down()) != null) {
                              this.method677(this.method675(blockpos7.down()));
                           }
                        }
                     }
                  }
               }
            }

            if (this.chest.getValue()
               && (!this.onlyGround.getValue() || this.field_5RC1.isOnGround())
               && (!this.ignoreCrawling.getValue() || !this.field_5RC1.isCrawling())) {
               for (Direction direction5 : Direction.values()) {
                  if (direction5 != Direction.DOWN && direction5 != Direction.UP) {
                     BlockPos blockpos8 = var2.offset(direction5).up(i);
                     this.method677(blockpos8);
                     if (Type083.method1763(blockpos8) == null && Type083.method1745(blockpos8, this.breakSetting.getValue())) {
                        if (this.method675(blockpos8) != null) {
                           this.method677(this.method675(blockpos8));
                        } else if (Type083.method1763(blockpos8.down()) == null
                           && Type083.method1745(blockpos8.down(), this.breakSetting.getValue())
                           && this.method675(blockpos8.down()) != null) {
                           this.method677(this.method675(blockpos8.down()));
                        }
                     }
                  }
               }
            }

            if (this.extend.getValue()) {
               for (int l1 : new int[]{1, 0, -1}) {
                  for (int j2 : new int[]{1, 0, -1}) {
                     BlockPos blockpos5 = var2.add(l1, 0, j2);
                     if (this.ESCSRJOu(new BlockPos(blockpos5))) {
                        this.method788(var1, blockpos5);
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public String getInfo() {
      return this.field_5RC1 != null ? this.field_5RC1.getName().getString() : null;
   }

   public BlockPos method675(BlockPos var1) {
      if (!this.helper.getValue()) {
         return null;
      }

      for (Direction direction : Direction.values()) {
         if ((!this.detectMining.getValue() || !Frog.BREAK.method1352(var1.offset(direction)))
            && Type083.method1769(var1.offset(direction), direction.getOpposite())
            && Type083.method1744(var1.offset(direction), this.placeRange.getValue(), this.breakSetting.getValue())) {
            return var1.offset(direction);
         }
      }

      return null;
   }

   public BlockPos method789(BlockPos var1, Direction var2) {
      if (!this.helper.getValue()) {
         return null;
      }

      for (Direction direction : Direction.values()) {
         if (direction != var2
            && (!this.detectMining.getValue() || !Frog.BREAK.method1352(var1.offset(direction)))
            && Type083.method1769(var1.offset(direction), direction.getOpposite())
            && Type083.method1744(var1.offset(direction), this.placeRange.getValue(), this.breakSetting.getValue())) {
            return var1.offset(direction);
         }
      }

      return null;
   }

   private boolean ESCSRJOu(BlockPos var1) {
      if (mc.player.getBoundingBox().intersects(new Box(var1))) {
         return false;
      }

      for (Entity entity : Frog.THREAD.method230()) {
         if (entity.getBoundingBox().intersects(new Box(var1)) && entity.isAlive()) {
            return true;
         }
      }

      return false;
   }

   private void method790(BlockPos var1, long var2, boolean var4) {
      int l = (int)(var2 >> 32);
      int var3 = (int)var2;
      int k = l;
      if (!this.field_6w0seaIk.contains(var1)) {
         if (!Frog.BREAK.method1352(var1)) {
            if (Type083.method1744(var1, 6.0, this.breakSetting.getValue())) {
               if (this.N9Zo < this.blocksPer.getValue()) {
                  if (!(MathHelper.sqrt((float)mc.player.getEyePos().squaredDistanceTo(var1.toCenterPos())) > this.placeRange.getValue())) {
                     int j = mc.player.getInventory().selectedSlot;
                     int i;
                     if (var3 != 0) {
                        i = this.jfQSmAs();
                     } else if (var4) {
                        i = this.method791() != -1 ? this.method791() : this.method52();
                     } else {
                        i = k != 0 && this.ZeiID() != -1 ? this.ZeiID() : this.method52();
                     }

                     if (i != -1) {
                        this.field_6w0seaIk.add(var1);
                        Type036.method762(var1, this.rotate.getValue(), this.usingPause.getValue());
                        this.cry2dN3u(i);
                        Type083.method859(var1, this.rotate.getValue());
                        if (this.inventorySwap.getValue()) {
                           this.cry2dN3u(i);
                           Type046.method947();
                        } else {
                           this.cry2dN3u(j);
                        }

                        this.Ps95K8D.reset();
                        this.N9Zo++;
                     }
                  }
               }
            }
         }
      }
   }

   private void method677(BlockPos var1) {
      if (var1 != null) {
         if (!this.field_6w0seaIk.contains(var1)) {
            if (!Frog.BREAK.method1352(var1)) {
               if (Type083.method1744(var1, 6.0, this.breakSetting.getValue())) {
                  if (this.N9Zo < this.blocksPer.getValue()) {
                     if (!(MathHelper.sqrt((float)mc.player.getEyePos().squaredDistanceTo(var1.toCenterPos())) > this.placeRange.getValue())) {
                        int i = mc.player.getInventory().selectedSlot;
                        int j = this.method52();
                        if (j != -1) {
                           Type083.aR186Z.add(var1);
                           this.field_6w0seaIk.add(var1);
                           Type036.method762(var1, this.rotate.getValue(), this.usingPause.getValue());
                           this.cry2dN3u(j);
                           Type083.method859(var1, this.rotate.getValue());
                           if (this.inventorySwap.getValue()) {
                              this.cry2dN3u(j);
                              Type046.method947();
                           } else {
                              this.cry2dN3u(i);
                           }

                           this.Ps95K8D.reset();
                           this.N9Zo++;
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

   private int jfQSmAs() {
      return this.inventorySwap.getValue() ? Type082.method1729(ConcretePowderBlock.class) : Type082.method1234(ConcretePowderBlock.class);
   }

   private int method791() {
      return this.inventorySwap.getValue() ? Type082.method1731(Blocks.COBWEB) : Type082.method108(Blocks.COBWEB);
   }

   private int ZeiID() {
      return this.inventorySwap.getValue() ? Type082.method1731(Blocks.RESPAWN_ANCHOR) : Type082.method108(Blocks.RESPAWN_ANCHOR);
   }

   private enum Mode {
      Obsidian,
      Anchor,
      Web,
      Concrete;
   }

   public enum TargetMode {
      Single,
      Multi;
   }
}
