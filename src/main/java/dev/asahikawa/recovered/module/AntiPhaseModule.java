package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.Type008;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type020;
import dev.asahikawa.recovered.other.Type036;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import net.minecraft.block.Blocks;
import net.minecraft.block.ScaffoldingBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class AntiPhaseModule extends ClientModule {
   private final NumberSetting placeRange = this.register(new NumberSetting("PlaceRange", 4, 0, 8));
   private final BooleanSetting ladder = this.register(new BooleanSetting("Ladder", true).method1830());
   private final BooleanSetting onlyHard = this.register(new BooleanSetting("OnlyHard", true, this.ladder::Fuhpk));
   private final BooleanSetting itemFrame = this.register(new BooleanSetting("ItemFrame", true).method1830());
   private final BooleanSetting fill = this.register(new BooleanSetting("Fill", false, this.itemFrame::Fuhpk));
   private final BooleanSetting scaffolding = this.register(new BooleanSetting("Scaffolding", true));
   private final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", true));
   private final BooleanSetting eatingPause = this.register(new BooleanSetting("EatingPause", true));
   private final BooleanSetting collideSkip = this.register(new BooleanSetting("CollideSkip", true));
   private final BooleanSetting crawlingSkip = this.register(new BooleanSetting("CrawlingSkip", true));
   private final BooleanSetting inAirSkip = this.register(new BooleanSetting("InAirSkip", false));
   private final NumberSetting targetRange = this.register(new NumberSetting("TargetRange", 5.0, 0.0, 7.0, 0.1));
   private final NumberSetting delay = this.register(new NumberSetting("Delay", 100.0, 0.0, 2000.0, 1.0));
   private final BooleanSetting inventorySwap = this.register(new BooleanSetting("InventorySwap", true));
   private final Stopwatch field_48GGBmk = new Stopwatch();

   public AntiPhaseModule() {
      super("AntiPhase", ClientModule.Category.Combat);
      this.setLocalizedName("反穿墙");
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (!this.eatingPause.getValue() || !mc.player.isUsingItem()) {
         if (!BlinkModule.INSTANCE.isEnabled() || !BlinkModule.INSTANCE.pauseModule.getValue()) {
            for (Entity entity : Type036.method761(this.targetRange.getValue())) {
               if ((!this.crawlingSkip.getValue() || !entity.isCrawling())
                  && (!this.inAirSkip.getValue() || entity.isOnGround())
                  && (!this.collideSkip.getValue() || !Type083.method1782(entity, entity.getBoundingBox()))
                  && this.field_48GGBmk.passedMillis(this.delay.getInt())) {
                  int i;
                  if (this.scaffolding.getValue() && Type083.gyPM(entity.getBlockPos()) && (i = this.method226()) != -1) {
                     BlockPos blockpos = entity.getBlockPos();
                     Direction direction1 = null;
                     Direction direction2 = Type083.method1765(blockpos, 6.0);
                     if (direction2 != null
                        || (direction1 = this.method221(blockpos.down())) != null
                           && Type083.method54(blockpos.down()) instanceof ScaffoldingBlock
                           && !mc.player.isSneaking()
                        || mc.player.isSneaking()
                           && (direction1 = this.method220(blockpos.down())) != null
                           && Type083.method54(blockpos.down()) instanceof ScaffoldingBlock) {
                        Vec3d vec3d = direction2 != null
                           ? blockpos.offset(direction2)
                              .toCenterPos()
                              .add(
                                 direction2.getOpposite().getVector().getX() * 0.5,
                                 direction2.getOpposite().getVector().getY() * 0.5,
                                 direction2.getOpposite().getVector().getZ() * 0.5
                              )
                           : blockpos.down()
                              .toCenterPos()
                              .add(direction1.getVector().getX() * 0.5, direction1.getVector().getY() * 0.5, direction1.getVector().getZ() * 0.5);
                        double d0 = mc.player.getEyePos().distanceTo(vec3d);
                        if (d0 <= this.placeRange.getValue()) {
                           int k = mc.player.getInventory().selectedSlot;
                           this.cry2dN3u(i);
                           if (Type083.method54(blockpos.down()) instanceof ScaffoldingBlock && direction1 != null) {
                              Type083.method1755(blockpos.down(), direction1, this.rotate.getValue());
                           } else {
                              Type083.method859(blockpos, this.rotate.getValue());
                           }

                           this.field_48GGBmk.reset();
                           if (this.inventorySwap.getValue()) {
                              this.cry2dN3u(i);
                              Type046.method947();
                           } else {
                              this.cry2dN3u(k);
                           }
                        }
                     }
                  }

                  if (this.itemFrame.getValue() && mc.world.isAir(entity.getBlockPos())) {
                     ItemFrameEntity itemframeentity = this.method222(new Box(entity.getBlockPos()));
                     int l;
                     if (itemframeentity == null && (l = this.jzlPi0()) != -1) {
                        BlockPos blockpos2 = entity.getBlockPos().down();
                        double d2 = mc.player.getEyePos().distanceTo(blockpos2.toBottomCenterPos().add(0.0, 1.0, 0.0));
                        if (d2 <= this.placeRange.getValue()
                           && Type083.method1769(blockpos2, Direction.UP)
                           && !Type083.gyPM(blockpos2)
                           && Type083.D0383(blockpos2)) {
                           int j = mc.player.getInventory().selectedSlot;
                           this.cry2dN3u(l);
                           Type083.method1755(blockpos2, Direction.UP, this.rotate.getValue());
                           this.field_48GGBmk.reset();
                           if (this.inventorySwap.getValue()) {
                              this.cry2dN3u(l);
                              Type046.method947();
                           } else {
                              this.cry2dN3u(j);
                           }
                        }
                     }

                     if (this.fill.getValue() && itemframeentity != null && itemframeentity.getHeldItemStack().isEmpty()) {
                        Vec3d vec3d1 = Type020.method490(mc.player.getEyePos(), itemframeentity.getBoundingBox());
                        int i1;
                        if (mc.player.getEyePos().distanceTo(vec3d1) <= AntiCheatModule.INSTANCE.interactEntityRange.getValue()
                           && (i1 = this.method224()) != -1) {
                           int k1 = mc.player.getInventory().selectedSlot;
                           this.cry2dN3u(i1);
                           if (this.rotate.getValue()) {
                              Frog.ROTATION.method1563(vec3d1);
                           }

                           mc.player.networkHandler.sendPacket(PlayerInteractEntityC2SPacket.interact(itemframeentity, mc.player.isSneaking(), Hand.MAIN_HAND));
                           this.field_48GGBmk.reset();
                           if (this.inventorySwap.getValue()) {
                              this.cry2dN3u(i1);
                              Type046.method947();
                           } else {
                              this.cry2dN3u(k1);
                           }

                           if (this.rotate.getValue()) {
                              Frog.ROTATION.method1559();
                           }
                        }
                     }
                  }

                  Direction direction;
                  if (this.ladder.getValue()
                     && (i = this.method225()) != -1
                     && Type083.gyPM(entity.getBlockPos())
                     && (direction = this.method227(entity.getPos())) != null) {
                     BlockPos blockpos1 = entity.getBlockPos().offset(direction);
                     double d1 = mc.player
                        .getEyePos()
                        .distanceTo(
                           blockpos1.toCenterPos()
                              .add(
                                 direction.getOpposite().getVector().getX() * 0.5,
                                 direction.getOpposite().getVector().getY() * 0.5,
                                 direction.getOpposite().getVector().getZ() * 0.5
                              )
                        );
                     if (d1 <= this.placeRange.getValue()) {
                        Type083.aR186Z.add(entity.getBlockPos());
                        int j1 = mc.player.getInventory().selectedSlot;
                        this.cry2dN3u(i);
                        Type083.method1755(blockpos1, direction.getOpposite(), this.rotate.getValue());
                        this.field_48GGBmk.reset();
                        if (this.inventorySwap.getValue()) {
                           this.cry2dN3u(i);
                           Type046.method947();
                        } else {
                           this.cry2dN3u(j1);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private Direction method220(BlockPos var1) {
      return Type083.method1769(var1, Direction.UP) ? Direction.UP : null;
   }

   private Direction method221(BlockPos var1) {
      for (Direction direction : Direction.values()) {
         if (direction != Direction.UP && Type083.method1769(var1, direction)) {
            return direction;
         }
      }

      return null;
   }

   private ItemFrameEntity method222(Box var1) {
      for (Entity entity : Type083.method1746(var1)) {
         if (entity instanceof ItemFrameEntity itemframeentity && entity.getFacing() == Direction.UP) {
            return itemframeentity;
         }
      }

      return null;
   }

   private static Box method223(Direction var0, BlockPos var1) {
      Box box = null;
      double d0 = 0.1875;
      double d1 = var0.getOffsetX() * 0.5 + var1.getX() + 0.5;
      double d2 = var1.getY();
      double d3 = var0.getOffsetZ() * 0.5 + var1.getZ() + 0.5;
      switch (var0) {
         case WEST:
            box = new Box(d1, d2, d3, d1 + d0, d2 + 1.0, d3 + 1.0);
            break;
         case EAST:
            box = new Box(d1, d2, d3, d1 - d0, d2 + 1.0, d3 + 1.0);
            break;
         case NORTH:
            box = new Box(d1, d2, d3, d1 + 1.0, d2 + 1.0, d3 + d0);
            break;
         case SOUTH:
            box = new Box(d1, d2, d3, d1 + 1.0, d2 + 1.0, d3 - d0);
      }

      return box;
   }

   private void cry2dN3u(int var1) {
      if (this.inventorySwap.getValue()) {
         Type082.fre9(var1, mc.player.getInventory().selectedSlot);
      } else {
         Type082.fre9(var1);
      }
   }

   private int A3b5mhqG() {
      return this.inventorySwap.getValue() ? Type082.method433(Items.FLINT_AND_STEEL) : Type082.method1709(Items.FLINT_AND_STEEL);
   }

   private int method224() {
      return this.inventorySwap.getValue() ? Type082.method433(Items.OBSIDIAN) : Type082.method1709(Items.OBSIDIAN);
   }

   private int jzlPi0() {
      return this.inventorySwap.getValue() ? Type082.method433(Items.ITEM_FRAME) : Type082.method1709(Items.ITEM_FRAME);
   }

   private int method225() {
      return this.inventorySwap.getValue() ? Type082.method1731(Blocks.LADDER) : Type082.method108(Blocks.LADDER);
   }

   private int method226() {
      return this.inventorySwap.getValue() ? Type082.method1731(Blocks.SCAFFOLDING) : Type082.method108(Blocks.SCAFFOLDING);
   }

   private Direction method227(Vec3d var1) {
      Type008 type008 = new Type008(var1);
      Vec3d vec3d = type008.toBottomCenterPos();
      float f = 0.4F;
      double d0 = Double.MAX_VALUE;
      Direction direction = null;

      for (Direction direction1 : Direction.values()) {
         BlockPos blockpos;
         if (direction1 != Direction.UP
            && direction1 != Direction.DOWN
            && Type083.method1769(blockpos = type008.offset(direction1), direction1.getOpposite())
            && (!this.onlyHard.getValue() ? !Type083.gyPM(blockpos) && Type083.D0383(blockpos) : Frog.HOLE.jfQSmAs(blockpos))) {
            Box box = method223(direction1, type008);
            double d1;
            if (box != null && !method228(box) && (d1 = vec3d.add(direction1.getOffsetX() * f, 0.0, direction1.getOffsetZ() * f).distanceTo(var1)) < d0) {
               d0 = d1;
               direction = direction1;
            }
         }
      }

      return direction;
   }

   public static boolean method228(Box var0) {
      for (Entity entity : Type083.method1746(var0)) {
         if (entity.isAlive()
            && !(entity instanceof ItemEntity)
            && !(entity instanceof ExperienceOrbEntity)
            && !(entity instanceof ExperienceBottleEntity)
            && !(entity instanceof ArrowEntity)
            && !(entity instanceof ItemFrameEntity)) {
            return true;
         }
      }

      return false;
   }
}
