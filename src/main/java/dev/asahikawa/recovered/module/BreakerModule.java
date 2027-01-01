package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.Type008;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type036;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type083;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;

public class BreakerModule extends ClientModule {
   public static BreakerModule INSTANCE;
   public final NumberSetting targetRange = this.register(new NumberSetting("TargetRange", 6.0, 0.0, 8.0, 0.1).suffix("m"));
   public final NumberSetting range = this.register(new NumberSetting("Range", 6.0, 0.0, 8.0, 0.1).suffix("m"));
   private final BooleanSetting burrow = this.register(new BooleanSetting("Burrow", true));
   private final BooleanSetting head = this.register(new BooleanSetting("Head", true));
   private final BooleanSetting face = this.register(new BooleanSetting("Face", true));
   private final BooleanSetting down = this.register(new BooleanSetting("Down", false));
   private final BooleanSetting web = this.register(new BooleanSetting("Web", false));
   private final BooleanSetting surround = this.register(new BooleanSetting("Surround", true));
   private final BooleanSetting cevPause = this.register(new BooleanSetting("CevPause", true));
   private final BooleanSetting forceDouble = this.register(new BooleanSetting("ForceDouble", false));
   private PlayerEntity field_4JFkrMe2;
   public static final List<Block> V1884af = Arrays.asList(
      Blocks.OBSIDIAN, Blocks.ENDER_CHEST, Blocks.NETHERITE_BLOCK, Blocks.CRYING_OBSIDIAN, Blocks.RESPAWN_ANCHOR, Blocks.ANCIENT_DEBRIS, Blocks.ANVIL
   );

   public BreakerModule() {
      super("Breaker", ClientModule.Category.Combat);
      this.setLocalizedName("自动挖掘");
      INSTANCE = this;
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (!CevBreakerModule.INSTANCE.isEnabled() || !this.cevPause.getValue()) {
         if (!AntiCrawlModule.INSTANCE.field_3XxKDTA) {
            if (!BlinkModule.INSTANCE.isEnabled() || !BlinkModule.INSTANCE.pauseModule.getValue()) {
               PlayerEntity playerentity = Type036.method769(this.targetRange.getValue());
               if (playerentity == null) {
                  this.field_4JFkrMe2 = null;
               } else {
                  this.field_4JFkrMe2 = playerentity;
                  this.method299(playerentity);
               }
            }
         }
      }
   }

   private void method299(PlayerEntity var1) {
      BlockPos blockpos = Type046.method944(var1, true);
      if (PacketMineModule.method94() == null
         || PacketMineModule.method94().equals(PacketMineModule.iV9FO3Zv)
         || PacketMineModule.iV9FO3Zv == null
         || mc.world.isAir(PacketMineModule.iV9FO3Zv)
         || !this.forceDouble.getValue()) {
         double[] adouble = new double[]{-0.8, 0.3, 1.1, 2.3};
         double[] adouble1 = new double[]{0.3, -0.3};

         for (PlayerEntity playerentity : Type036.method761(this.targetRange.getValue())) {
            for (double d0 : adouble) {
               for (double d1 : adouble1) {
                  for (double d2 : adouble1) {
                     Type008 type008 = new Type008(playerentity.getX() + d1, playerentity.getY() + d0, playerentity.getZ() + d2);
                     if (this.method18(type008) && type008.equals(PacketMineModule.method94())) {
                        return;
                     }
                  }
               }
            }
         }

         if (Type046.method937(var1)) {
            for (BlockPos blockpos1 : this.method300(var1)) {
               if (this.method18(blockpos1)) {
                  PacketMineModule.INSTANCE.cry2dN3u(blockpos1);
                  return;
               }
            }
         }

         ArrayList arraylist = new ArrayList();
         if (this.down.getValue()) {
            arraylist.add(-0.8F);
         }

         if (this.head.getValue()) {
            arraylist.add(2.3F);
         }

         if (this.burrow.getValue()) {
            arraylist.add(0.3F);
         }

         if (this.face.getValue()) {
            arraylist.add(1.1F);
         }

         Iterator iterator = arraylist.iterator();

         while (iterator.hasNext()) {
            double d3 = ((Float)iterator.next()).floatValue();

            for (double d5 : adouble1) {
               Type008 type0081 = new Type008(var1.getX() + d5, var1.getY() + d3, var1.getZ() + d5);
               if (this.method18(type0081)) {
                  PacketMineModule.INSTANCE.cry2dN3u(type0081);
                  return;
               }
            }
         }

         Iterator iterator1 = arraylist.iterator();

         while (iterator1.hasNext()) {
            double d4 = ((Float)iterator1.next()).floatValue();

            for (double d6 : adouble1) {
               for (double d7 : adouble1) {
                  Type008 type0082 = new Type008(var1.getX() + d7, var1.getY() + d4, var1.getZ() + d6);
                  if (this.method18(type0082)) {
                     PacketMineModule.INSTANCE.cry2dN3u(type0082);
                     return;
                  }
               }
            }
         }

         if (this.surround.getValue()) {
            for (Direction direction : Direction.values()) {
               if (direction != Direction.UP
                  && direction != Direction.DOWN
                  && !(Math.sqrt(mc.player.getEyePos().squaredDistanceTo(blockpos.offset(direction).toCenterPos())) > this.range.getValue())
                  && (mc.world.isAir(blockpos.offset(direction)) || blockpos.offset(direction).equals(PacketMineModule.method94()))
                  && this.method301(blockpos.offset(direction), false)
                  && !blockpos.offset(direction).equals(PacketMineModule.iV9FO3Zv)) {
                  return;
               }
            }

            ArrayList<BlockPos> arraylist1 = new ArrayList();

            for (Direction direction1 : Direction.values()) {
               if (direction1 != Direction.UP
                  && direction1 != Direction.DOWN
                  && !(Math.sqrt(mc.player.getEyePos().squaredDistanceTo(blockpos.offset(direction1).toCenterPos())) > this.range.getValue())
                  && this.method18(blockpos.offset(direction1))
                  && this.method301(blockpos.offset(direction1), true)
                  && !this.LAxlce6(blockpos.offset(direction1))) {
                  arraylist1.add(blockpos.offset(direction1));
               }
            }

            if (!arraylist1.isEmpty()) {
               PacketMineModule.INSTANCE
                  .cry2dN3u(arraylist1.stream().min(Comparator.comparingDouble(var0 -> var0.getSquaredDistance(mc.player.getEyePos()))).get());
            } else {
               for (Direction direction2 : Direction.values()) {
                  if (direction2 != Direction.UP
                     && direction2 != Direction.DOWN
                     && !(Math.sqrt(mc.player.getEyePos().squaredDistanceTo(blockpos.offset(direction2).toCenterPos())) > this.range.getValue())
                     && this.method18(blockpos.offset(direction2))
                     && this.method301(blockpos.offset(direction2), false)) {
                     arraylist1.add(blockpos.offset(direction2));
                  }
               }

               if (!arraylist1.isEmpty()) {
                  PacketMineModule.INSTANCE
                     .cry2dN3u(arraylist1.stream().min(Comparator.comparingDouble(var0 -> var0.getSquaredDistance(mc.player.getEyePos()))).get());
               }
            }
         }
      }
   }

   private List<BlockPos> method300(PlayerEntity var1) {
      Box box = var1.getBoundingBox();
      ArrayList arraylist = new ArrayList();
      Type008 type008 = new Type008(box.minX, box.minY, box.minZ);
      Type008 type0081 = new Type008(box.maxX - 1.0E-4, box.maxY - 1.0E-4, box.maxZ - 1.0E-4);

      for (int i = type008.getX(); i <= type0081.getX(); i++) {
         for (int j = type008.getY(); j <= type0081.getY(); j++) {
            for (int k = type008.getZ(); k <= type0081.getZ(); k++) {
               arraylist.add(new BlockPos(i, j, k));
            }
         }
      }

      return arraylist;
   }

   private boolean LAxlce6(BlockPos var1) {
      for (Direction direction : Direction.values()) {
         if (direction != Direction.UP && direction != Direction.DOWN && Type046.method943(true).offset(direction).equals(var1)) {
            return true;
         }
      }

      return false;
   }

   public boolean method301(BlockPos var1, boolean var2) {
      BlockPos blockpos = var1.down();
      BlockPos blockpos1 = blockpos.up();
      boolean flag;
      if ((Type083.method54(blockpos) == Blocks.BEDROCK || Type083.method54(blockpos) == Blocks.OBSIDIAN || !var2)
         && Type083.method1752(blockpos1, true, true)
         && Type083.method1752(blockpos1.up(), true, true)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private boolean method302(BlockPos var1) {
      BlockState blockstate = mc.world.getBlockState(var1);
      if (blockstate.getBlock() == Blocks.COBWEB && !this.web.getValue()) {
         return false;
      }

      boolean flag;
      if (mc.player.getEyePos().distanceTo(var1.toCenterPos()) <= PacketMineModule.INSTANCE.range.getValue()
         && !blockstate.isAir()
         && !blockstate.isReplaceable()
         && !PacketMineModule.isMiningRestricted(var1)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private boolean ZeiID(BlockPos var1) {
      boolean flag;
      if (this.field_4JFkrMe2 != null && new Box(var1).intersects(this.field_4JFkrMe2.getBoundingBox())) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private boolean method18(BlockPos var1) {
      boolean flag;
      if (!this.method302(var1)
         || Type083.method1767(var1) == null && !this.ZeiID(var1) && !Type046.method938() && !var1.equals(PacketMineModule.method94())
         || !var1.equals(PacketMineModule.method94()) && var1.equals(PacketMineModule.iV9FO3Zv)) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }
}
