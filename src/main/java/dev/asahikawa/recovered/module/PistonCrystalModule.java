package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type036;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type071;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import java.util.ArrayDeque;
import java.util.HashSet;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FacingBlock;
import net.minecraft.block.PistonBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;

public class PistonCrystalModule extends ClientModule {
   public static PistonCrystalModule INSTANCE;
   private static final Direction[] field_9I0ajxJ = new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST};
   private final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", false));
   private final BooleanSetting pistonPacket = this.register(new BooleanSetting("PistonPacket", false));
   private final BooleanSetting noEating = this.register(new BooleanSetting("NoEating", true));
   private final BooleanSetting eatingBreak = this.register(new BooleanSetting("EatingBreak", false));
   private final NumberSetting placeRange = this.register(new NumberSetting("PlaceRange", 5.0, 1.0, 8.0));
   private final NumberSetting range = this.register(new NumberSetting("Range", 4.0, 1.0, 8.0));
   private final BooleanSetting fire = this.register(new BooleanSetting("Fire", true));
   private final BooleanSetting switchSetting = this.register(new BooleanSetting("Switch", false));
   private final BooleanSetting selfGround = this.register(new BooleanSetting("SelfGround", true));
   private final BooleanSetting movingPause = this.register(new BooleanSetting("MovingPause", true));
   private final BooleanSetting onlyHole = this.register(new BooleanSetting("OnlyHole", true));
   private final NumberSetting placeDelay = this.register(new NumberSetting("PlaceDelay", 100, 0, 500));
   private final NumberSetting posUpdateDelay = this.register(new NumberSetting("PosUpdateDelay", 500, 0, 1000));
   private final NumberSetting stage = this.register(new NumberSetting("Stage", 4, 1, 10));
   private final NumberSetting pistonStage = this.register(new NumberSetting("PistonStage", 1, 1, 10));
   private final NumberSetting pistonMaxStage = this.register(new NumberSetting("PistonMaxStage", 1, 1, 10));
   private final NumberSetting powerStage = this.register(new NumberSetting("PowerStage", 3, 1, 10));
   private final NumberSetting powerMaxStage = this.register(new NumberSetting("PowerMaxStage", 3, 1, 10));
   private final NumberSetting crystalStage = this.register(new NumberSetting("CrystalStage", 4, 1, 10));
   private final NumberSetting crystalMaxStage = this.register(new NumberSetting("CrystalMaxStage", 4, 1, 10));
   private final NumberSetting fireStage = this.register(new NumberSetting("FireStage", 2, 1, 10));
   private final NumberSetting fireMaxStage = this.register(new NumberSetting("FireMaxStage", 2, 1, 10));
   private final BooleanSetting inventorySwap = this.register(new BooleanSetting("InventorySwap", true));
   private final BooleanSetting debug = this.register(new BooleanSetting("Debug", false));
   private final BooleanSetting autoMine = this.register(new BooleanSetting("AutoMine", true));
   private final Stopwatch field_0Kznm = new Stopwatch();
   private final Stopwatch field_8oHCfwko = new Stopwatch();
   private final Stopwatch MZ7q0y = new Stopwatch();
   public BlockPos dxt9ePY = null;
   public BlockPos CuCFJsF = null;
   public Direction hUL86dgH = null;
   public Direction G5QhwP55 = null;
   public double field_4jW23W = 100.0;
   public boolean NJ2Bn7C = false;
   public int field_4WcEEx1 = 1;
   private PlayerEntity Z6J54k = null;
   private boolean W1zv348 = false;
   private boolean rggeAQ21 = true;
   private BlockPos field_3MD8I4 = null;
   private BlockPos zI4zv6G = null;
   private long c7Z823 = 0L;

   public PistonCrystalModule() {
      super("PistonCrystal", ClientModule.Category.Combat);
      this.setLocalizedName("活塞水晶");
      INSTANCE = this;
   }

   private static boolean method1686(BlockPos var0) {
      if (Type083.gyPM(var0.down())) {
         return false;
      } else if (!mc.world.isAir(var0)) {
         return false;
      } else {
         return !Type083.D0383(var0.offset(Direction.DOWN)) ? false : Type083.method1769(var0.down(), Direction.UP);
      }
   }

   public void method1687() {
      if (this.pistonStage.getValue() > this.stage.getValue()) {
         this.pistonStage.setValue(this.stage.getValue());
      }

      if (this.fireStage.getValue() > this.stage.getValue()) {
         this.fireStage.setValue(this.stage.getValue());
      }

      if (this.powerStage.getValue() > this.stage.getValue()) {
         this.powerStage.setValue(this.stage.getValue());
      }

      if (this.crystalStage.getValue() > this.stage.getValue()) {
         this.crystalStage.setValue(this.stage.getValue());
      }

      if (this.pistonMaxStage.getValue() > this.stage.getValue()) {
         this.pistonMaxStage.setValue(this.stage.getValue());
      }

      if (this.fireMaxStage.getValue() > this.stage.getValue()) {
         this.fireMaxStage.setValue(this.stage.getValue());
      }

      if (this.powerMaxStage.getValue() > this.stage.getValue()) {
         this.powerMaxStage.setValue(this.stage.getValue());
      }

      if (this.crystalMaxStage.getValue() > this.stage.getValue()) {
         this.crystalMaxStage.setValue(this.stage.getValue());
      }

      if (this.crystalMaxStage.getValue() < this.crystalStage.getValue()) {
         this.crystalStage.setValue(this.crystalMaxStage.getValue());
      }

      if (this.powerMaxStage.getValue() < this.powerStage.getValue()) {
         this.powerStage.setValue(this.powerMaxStage.getValue());
      }

      if (this.pistonMaxStage.getValue() < this.pistonStage.getValue()) {
         this.pistonStage.setValue(this.pistonMaxStage.getValue());
      }

      if (this.fireMaxStage.getValue() < this.fireStage.getValue()) {
         this.fireStage.setValue(this.fireMaxStage.getValue());
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      this.method1687();
      this.Z6J54k = Type036.method769(this.range.getValue());
      if (this.Z6J54k != null) {
         if (this.onlyHole.getValue() && !this.fre9(this.Z6J54k)) {
            this.a67Amyr();
            this.rggeAQ21 = true;
         } else if (!this.noEating.getValue() || !mc.player.isUsingItem()) {
            boolean flag4 = this.movingPause.getValue();
            PistonCrystalModule pistoncrystalmodule2;
            boolean flag2;
            boolean flag3;
            if (!mc.player.isOnGround()) {
               boolean flag = flag4;
               PistonCrystalModule pistoncrystalmodule = this;
               flag3 = true;
               flag2 = flag;
               pistoncrystalmodule2 = pistoncrystalmodule;
            } else {
               boolean flag1 = flag4;
               PistonCrystalModule pistoncrystalmodule1 = this;
               flag3 = false;
               flag2 = flag1;
               pistoncrystalmodule2 = pistoncrystalmodule1;
            }

            if (!pistoncrystalmodule2.method1694(flag2, flag3, this.selfGround.getValue())) {
               BlockPos blockpos = Type046.method944(this.Z6J54k, true);
               if (!mc.player.isUsingItem() || this.eatingBreak.getValue()) {
                  if (this.method1695(blockpos.up(0))) {
                     Type036.method762(blockpos.up(0), this.rotate.getValue(), true);
                  }

                  if (this.method1695(blockpos.up(1))) {
                     Type036.method762(blockpos.up(1), this.rotate.getValue(), true);
                  }

                  if (this.method1695(blockpos.up(2))) {
                     Type036.method762(blockpos.up(2), this.rotate.getValue(), true);
                  }
               }

               if (this.dxt9ePY != null && mc.world.getBlockState(this.dxt9ePY).getBlock() instanceof PistonBlock) {
                  this.W1zv348 = true;
               } else if (this.W1zv348) {
                  this.W1zv348 = false;
                  this.a67Amyr();
               }

               if (this.dxt9ePY != null && this.method1690(this.dxt9ePY)) {
                  this.method1691();
                  this.a67Amyr();
                  this.rggeAQ21 = true;
               }

               this.method1692();
               if (this.CuCFJsF != null && this.method1688(this.CuCFJsF, blockpos) > 1.5) {
                  this.a67Amyr();
                  this.rggeAQ21 = true;
               }

               if (this.rggeAQ21 || this.field_8oHCfwko.passedMillis(this.posUpdateDelay.getInt())) {
                  this.rggeAQ21 = false;
                  this.field_4WcEEx1 = 0;
                  this.field_4jW23W = 100.0;
                  this.dxt9ePY = null;
                  this.CuCFJsF = null;
                  this.hUL86dgH = null;
                  this.G5QhwP55 = null;
                  this.NJ2Bn7C = false;
                  this.method1697(blockpos.up(2));
                  this.method1697(blockpos.up());
                  this.method1697(blockpos);
               }

               if (this.field_0Kznm.passedMillis(this.placeDelay.getInt())) {
                  if (this.NJ2Bn7C && this.dxt9ePY != null && this.CuCFJsF != null && this.hUL86dgH != null) {
                     this.field_0Kznm.reset();
                     if (this.debug.getValue()) {
                        String s3 = String.valueOf(this.dxt9ePY);
                        String s4 = String.valueOf(this.hUL86dgH);
                        String s2 = String.valueOf(this.CuCFJsF.offset(this.hUL86dgH));
                        String s1 = s4;
                        String s = s3;
                        this.sendMessage("[Debug] PistonPos:" + s + " Facing:" + s1 + " CrystalPos:" + s2);
                     }

                     if (!this.method1702(this.dxt9ePY, this.hUL86dgH, this.CuCFJsF)) {
                        this.a67Amyr();
                        this.rggeAQ21 = true;
                     }
                  }
               }
            }
         }
      }
   }

   private double method1688(BlockPos var1, BlockPos var2) {
      double d0 = var1.getX() - var2.getX();
      double d1 = var1.getY() - var2.getY();
      double d2 = var1.getZ() - var2.getZ();
      return Math.sqrt(d0 * d0 + d1 * d1 + d2 * d2);
   }

   private void a67Amyr() {
      this.dxt9ePY = null;
      this.CuCFJsF = null;
      this.hUL86dgH = null;
      this.G5QhwP55 = null;
      this.NJ2Bn7C = false;
      this.W1zv348 = false;
      this.field_4WcEEx1 = 0;
   }

   private boolean fre9(PlayerEntity var1) {
      BlockPos blockpos = Type046.method944(var1, true);
      if (!this.method1237(blockpos)) {
         return false;
      }

      HashSet<BlockPos> hashset = new HashSet();
      ArrayDeque arraydeque = new ArrayDeque();
      hashset.add(blockpos);
      arraydeque.add(blockpos);

      while (!arraydeque.isEmpty()) {
         BlockPos blockpos1 = (BlockPos)arraydeque.poll();

         for (Direction direction : field_9I0ajxJ) {
            BlockPos blockpos2 = blockpos1.offset(direction);
            if (!hashset.contains(blockpos2) && this.method1237(blockpos2) && this.method1689(blockpos2)) {
               hashset.add(blockpos2);
               if (hashset.size() > 4) {
                  return false;
               }

               arraydeque.add(blockpos2);
            }
         }
      }

      int i = Integer.MAX_VALUE;
      int j = Integer.MIN_VALUE;
      int k = Integer.MAX_VALUE;
      int l = Integer.MIN_VALUE;

      for (BlockPos blockpos3 : hashset) {
         i = Math.min(i, blockpos3.getX());
         j = Math.max(j, blockpos3.getX());
         k = Math.min(k, blockpos3.getZ());
         l = Math.max(l, blockpos3.getZ());
         if (!this.method1689(blockpos3)) {
            return false;
         }
      }

      int i1 = j - i + 1;
      int j1 = l - k + 1;
      return hashset.size() == 1 && i1 == 1 && j1 == 1
         || hashset.size() == 2 && (i1 == 2 && j1 == 1 || i1 == 1 && j1 == 2)
         || hashset.size() == 4 && i1 == 2 && j1 == 2;
   }

   private boolean method1689(BlockPos var1) {
      boolean flag;
      if (!this.method1237(var1.down())) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private boolean method1237(BlockPos var1) {
      boolean flag;
      if (!mc.world.isAir(var1) && this.method54(var1) != Blocks.COBWEB) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   private boolean method1690(BlockPos var1) {
      BlockState blockstate = mc.world.getBlockState(var1);
      if (!(blockstate.getBlock() instanceof PistonBlock)) {
         return false;
      }

      try {
         return (Boolean)blockstate.get(PistonBlock.EXTENDED);
      } catch (Exception exception) {
         return false;
      }
   }

   private void method1691() {
      if (this.autoMine.getValue() && this.dxt9ePY != null && this.zI4zv6G == null) {
         this.zI4zv6G = this.dxt9ePY;
         PistonCrystalModule pistoncrystalmodule2;
         BlockPos blockpos;
         if (this.G5QhwP55 == null) {
            PistonCrystalModule pistoncrystalmodule = this;
            blockpos = null;
            pistoncrystalmodule2 = pistoncrystalmodule;
         } else {
            PistonCrystalModule pistoncrystalmodule1 = this;
            blockpos = this.dxt9ePY.offset(this.G5QhwP55);
            pistoncrystalmodule2 = pistoncrystalmodule1;
         }

         pistoncrystalmodule2.field_3MD8I4 = blockpos;
         this.c7Z823 = System.currentTimeMillis();
      }
   }

   private void method1692() {
      if (this.zI4zv6G != null || this.field_3MD8I4 != null) {
         if (System.currentTimeMillis() - this.c7Z823 > 4000L) {
            this.zI4zv6G = null;
            this.field_3MD8I4 = null;
         } else {
            if (this.field_3MD8I4 != null) {
               if (!mc.world.isAir(this.field_3MD8I4)) {
                  this.method102(this.field_3MD8I4);
                  return;
               }

               this.field_3MD8I4 = null;
            }

            if (this.zI4zv6G != null) {
               if (!(mc.world.getBlockState(this.zI4zv6G).getBlock() instanceof PistonBlock)) {
                  this.zI4zv6G = null;
               } else {
                  this.method102(this.zI4zv6G);
               }
            }

            if (this.zI4zv6G == null && this.field_3MD8I4 == null) {
               this.rggeAQ21 = true;
            }
         }
      }
   }

   private void method102(BlockPos var1) {
      if (PacketMineModule.INSTANCE.isEnabled()) {
         PacketMineModule.INSTANCE.cry2dN3u(var1);
      } else {
         Direction direction = Type083.method1766(var1);
         if (direction != null) {
            mc.interactionManager.updateBlockBreakingProgress(var1, direction);
            mc.player.swingHand(Hand.MAIN_HAND);
         }
      }
   }

   private boolean method1693(BlockPos var1) {
      if (var1 == null) {
         return false;
      }

      boolean flag;
      if (!var1.equals(this.zI4zv6G) && !var1.equals(this.field_3MD8I4)) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public boolean method1694(boolean var1, boolean var2, boolean var3) {
      if (Type071.method1546() && var1) {
         return true;
      }

      if (var2 && var3) {
         return true;
      }

      if (this.method108(Blocks.REDSTONE_BLOCK) == -1) {
         return true;
      }

      if (this.method1234(PistonBlock.class) == -1) {
         return true;
      }

      boolean flag;
      if (this.method1709(Items.END_CRYSTAL) == -1) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private boolean method1695(BlockPos var1) {
      for (Entity entity : Type083.method1746(new Box(var1))) {
         if (entity instanceof EndCrystalEntity && AutoCrystalModule.INSTANCE.method1157(entity.getPos(), this.Z6J54k, this.Z6J54k) > 7.0F) {
            return true;
         }
      }

      return false;
   }

   private boolean method1696(BlockPos var1) {
      for (Entity entity : Type083.method1746(new Box(var1))) {
         if (entity instanceof EndCrystalEntity && Type046.method942(entity).equals(var1)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public String getInfo() {
      return this.Z6J54k != null ? this.Z6J54k.getName().getString() : null;
   }

   private void method1697(BlockPos var1) {
      for (Direction direction : Direction.values()) {
         if (direction != Direction.DOWN && direction != Direction.UP) {
            this.method1698(var1, direction);
         }
      }
   }

   private void method1698(BlockPos var1, Direction var2) {
      if (Type083.method51(var1.offset(var2)) || this.method1696(var1.offset(var2))) {
         this.method1699(var1.offset(var2, 3), var2, var1);
         this.method1699(var1.offset(var2, 3).up(), var2, var1);
         int i = var1.offset(var2).getX() - var1.getX();
         int j = var1.offset(var2).getZ() - var1.getZ();
         this.method1699(var1.offset(var2, 3).add(j, 0, i), var2, var1);
         this.method1699(var1.offset(var2, 3).add(-j, 0, -i), var2, var1);
         this.method1699(var1.offset(var2, 3).add(j, 1, i), var2, var1);
         this.method1699(var1.offset(var2, 3).add(-j, 1, -i), var2, var1);
         this.method1699(var1.offset(var2, 2), var2, var1);
         this.method1699(var1.offset(var2, 2).up(), var2, var1);
         this.method1699(var1.offset(var2, 2).add(j, 0, i), var2, var1);
         this.method1699(var1.offset(var2, 2).add(-j, 0, -i), var2, var1);
         this.method1699(var1.offset(var2, 2).add(j, 1, i), var2, var1);
         this.method1699(var1.offset(var2, 2).add(-j, 1, -i), var2, var1);
      }
   }

   private void method1699(BlockPos var1, Direction var2, BlockPos var3) {
      if (!this.method1693(var1) && !this.method1690(var1)) {
         BlockPos blockpos = var3.offset(var2);
         if (!this.switchSetting.getValue() || this.dxt9ePY == null || !this.dxt9ePY.equals(var1) || !mc.world.isAir(this.dxt9ePY)) {
            boolean flag = this.method1706(var1, var2);
            if (flag || Type083.method1743(var1, this.placeRange.getValue())) {
               if (this.method1234(PistonBlock.class) != -1) {
                  if (!ClientSettingModule.INSTANCE.n112.getValue()
                     || flag
                     || !(mc.player.getY() - var1.getY() <= -2.0) && !(mc.player.getY() - var1.getY() >= 3.0)
                     || !(Type083.method1762(var1.getX() + 0.5, var1.getZ() + 0.5) < 2.6)) {
                     if (mc.world.isAir(var1.offset(var2, -1))
                        && mc.world.getBlockState(var1.offset(var2, -1)).getBlock() != Blocks.FIRE
                        && (this.method54(var1.offset(var2.getOpposite())) != Blocks.MOVING_PISTON || this.method1696(var1.offset(var2.getOpposite())))) {
                        if (flag || Type083.method1765(var1, this.placeRange.getValue()) != null) {
                           Direction direction = null;
                           if (!this.method1701(var1)) {
                              direction = this.method1700(var1, var2, blockpos);
                              if (direction == null) {
                                 return;
                              }
                           }

                           double d0 = MathHelper.sqrt((float)mc.player.getEyePos().squaredDistanceTo(var1.toCenterPos()));
                           if (this.dxt9ePY == null || !(d0 >= this.field_4jW23W)) {
                              this.dxt9ePY = var1;
                              this.CuCFJsF = var3;
                              this.hUL86dgH = var2;
                              this.G5QhwP55 = direction;
                              this.field_4jW23W = d0;
                              this.NJ2Bn7C = true;
                              this.field_8oHCfwko.reset();
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private Direction method1700(BlockPos var1, Direction var2, BlockPos var3) {
      Direction direction = null;
      double d0 = Double.MAX_VALUE;

      for (Direction direction1 : Direction.values()) {
         if (direction1 != var2) {
            BlockPos blockpos = var1.offset(direction1);
            if (!blockpos.equals(var3) && Type083.method1743(blockpos, this.placeRange.getValue())) {
               double d1 = mc.player.getEyePos().squaredDistanceTo(blockpos.toCenterPos());
               if (!(d1 >= d0)) {
                  direction = direction1;
                  d0 = d1;
               }
            }
         }
      }

      return direction;
   }

   private boolean method1701(BlockPos var1) {
      for (Direction direction : Direction.values()) {
         if (this.method54(var1.offset(direction)) == Blocks.REDSTONE_BLOCK) {
            return true;
         }
      }

      return false;
   }

   private boolean method1702(BlockPos var1, Direction var2, BlockPos var3) {
      if (this.field_4WcEEx1 >= this.stage.getValue()) {
         this.field_4WcEEx1 = 0;
      }

      this.field_4WcEEx1++;
      if (this.field_4WcEEx1 >= this.pistonStage.getInt() && this.field_4WcEEx1 <= this.pistonMaxStage.getInt() && !this.method1703(var1, var2)) {
         return false;
      } else if (this.field_4WcEEx1 >= this.powerStage.getInt()
         && this.field_4WcEEx1 <= this.powerMaxStage.getInt()
         && !this.method1704(var1, var2, var3.offset(var2))) {
         return false;
      } else {
         return this.field_4WcEEx1 >= this.crystalStage.getInt() && this.field_4WcEEx1 <= this.crystalMaxStage.getInt() && !this.method1705(var3, var2)
            ? false
            : this.field_4WcEEx1 < this.fireStage.getInt() || this.field_4WcEEx1 > this.fireMaxStage.getInt() || this.method1707(var3, var2);
      }
   }

   private boolean method1703(BlockPos var1, Direction var2) {
      if (this.method1706(var1, var2)) {
         return true;
      }

      if (mc.world.isAir(var1) && Type083.method1743(var1, this.placeRange.getValue())) {
         Direction direction = Type083.method1765(var1, this.placeRange.getValue());
         if (direction == null) {
            return false;
         }

         int i = this.method1234(PistonBlock.class);
         if (i == -1) {
            return false;
         }

         int j = mc.player.getInventory().selectedSlot;
         AutoPushModule.method1211(var2);
         this.cry2dN3u(i);
         Type083.method1754(var1, false, this.pistonPacket.getValue());
         if (this.inventorySwap.getValue()) {
            this.cry2dN3u(i);
            Type046.method947();
         } else {
            this.cry2dN3u(j);
         }

         if (this.rotate.getValue()) {
            Frog.ROTATION.method1561(var1.offset(direction), direction.getOpposite());
         }

         return true;
      } else {
         return false;
      }
   }

   private boolean method1704(BlockPos var1, Direction var2, BlockPos var3) {
      if (this.method1701(var1)) {
         return true;
      }

      BlockPos blockpos = this.G5QhwP55 == null ? null : var1.offset(this.G5QhwP55);
      if (blockpos == null || blockpos.equals(var3) || !Type083.method1743(blockpos, this.placeRange.getValue())) {
         Direction direction = this.method1700(var1, var2, var3);
         if (direction == null) {
            return false;
         }

         blockpos = var1.offset(direction);
      }

      int j = this.method108(Blocks.REDSTONE_BLOCK);
      if (j == -1) {
         return false;
      }

      int i = mc.player.getInventory().selectedSlot;
      this.cry2dN3u(j);
      Type083.method859(blockpos, this.rotate.getValue());
      if (this.inventorySwap.getValue()) {
         this.cry2dN3u(j);
         Type046.method947();
      } else {
         this.cry2dN3u(i);
      }

      return true;
   }

   private boolean method1705(BlockPos var1, Direction var2) {
      BlockPos blockpos = var1.offset(var2);
      if (this.method1696(blockpos)) {
         return true;
      }

      if (!Type083.method51(blockpos)) {
         return false;
      }

      int i = this.method1709(Items.END_CRYSTAL);
      if (i == -1) {
         return false;
      }

      int j = mc.player.getInventory().selectedSlot;
      this.cry2dN3u(i);
      Type083.method1753(blockpos, true);
      if (this.inventorySwap.getValue()) {
         this.cry2dN3u(i);
         Type046.method947();
      } else {
         this.cry2dN3u(j);
      }

      return true;
   }

   private boolean method1706(BlockPos var1, Direction var2) {
      if (!(mc.world.getBlockState(var1).getBlock() instanceof PistonBlock)) {
         return false;
      }

      if (((Direction)mc.world.getBlockState(var1).get(FacingBlock.FACING)).getOpposite() != var2) {
         return false;
      }

      boolean flag;
      if (!mc.world.isAir(var1.offset(var2, -1))
         && this.method54(var1.offset(var2, -1)) != Blocks.FIRE
         && this.method54(var1.offset(var2.getOpposite())) != Blocks.MOVING_PISTON) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   private boolean method1707(BlockPos var1, Direction var2) {
      if (!this.fire.getValue()) {
         return true;
      }

      int i = this.method1709(Items.FLINT_AND_STEEL);
      if (i == -1) {
         return true;
      }

      int j = mc.player.getInventory().selectedSlot;
      int[] aint = new int[]{0, var2.getOffsetZ(), -var2.getOffsetZ()};
      int[] aint1 = new int[]{0, 1};
      int[] aint2 = new int[]{0, var2.getOffsetX(), -var2.getOffsetX()};

      for (int k : aint) {
         for (int l : aint1) {
            for (int i1 : aint2) {
               if (this.method54(var1.add(k, l, i1)) == Blocks.FIRE) {
                  return true;
               }
            }
         }
      }

      for (int j1 : aint) {
         for (int k1 : aint1) {
            for (int l1 : aint2) {
               if (method1686(var1.add(j1, k1, l1))) {
                  this.cry2dN3u(i);
                  this.method1708(var1.add(j1, k1, l1));
                  if (this.inventorySwap.getValue()) {
                     this.cry2dN3u(i);
                     Type046.method947();
                  } else {
                     this.cry2dN3u(j);
                  }

                  return true;
               }
            }
         }
      }

      return true;
   }

   public void method1708(BlockPos var1) {
      BlockPos blockpos = var1.offset(Direction.DOWN);
      Type083.method1755(blockpos, Direction.UP, this.rotate.getValue());
   }

   private void cry2dN3u(int var1) {
      if (this.inventorySwap.getValue()) {
         Type082.fre9(var1, mc.player.getInventory().selectedSlot);
      } else {
         Type082.fre9(var1);
      }
   }

   public int method1709(Item var1) {
      return this.inventorySwap.getValue() ? Type082.method433(var1) : Type082.method1709(var1);
   }

   public int method108(Block var1) {
      return this.inventorySwap.getValue() ? Type082.method1731(var1) : Type082.method108(var1);
   }

   public int method1234(Class<?> var1) {
      return this.inventorySwap.getValue() ? Type082.method1729(var1) : Type082.method1234(var1);
   }

   private Block method54(BlockPos var1) {
      return mc.world.getBlockState(var1).getBlock();
   }
}
