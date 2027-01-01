package dev.asahikawa.recovered.other;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.module.AirPlaceModule;
import dev.asahikawa.recovered.module.AntiCheatModule;
import dev.asahikawa.recovered.module.AutoCrystalModule;
import dev.asahikawa.recovered.module.AutoWebModule;
import dev.asahikawa.recovered.module.ClientSettingModule;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.block.AbstractPressurePlateBlock;
import net.minecraft.block.AnvilBlock;
import net.minecraft.block.BedBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.Blocks;
import net.minecraft.block.ButtonBlock;
import net.minecraft.block.CartographyTableBlock;
import net.minecraft.block.CraftingTableBlock;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.FenceGateBlock;
import net.minecraft.block.GrindstoneBlock;
import net.minecraft.block.LoomBlock;
import net.minecraft.block.NoteBlock;
import net.minecraft.block.StonecutterBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockCollisionSpliterator;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;
import org.jetbrains.annotations.Nullable;

public class Type083 implements ClientAccess {
   public static final List<BlockPos> aR186Z = new ArrayList<>();
   private static final double zrh7 = 0.4;
   private static final double BIK9Oz = 1.62;
   private static final double Ae1u = 2.0E-4;

   public static boolean method298(BlockPos var0) {
      return method1743(var0, 1000.0);
   }

   public static boolean method1743(BlockPos var0, double var1) {
      if (method1765(var0, var1) == null) {
         return false;
      } else {
         return !gyPM(var0) ? false : !method1748(var0, false);
      }
   }

   public static boolean method1744(BlockPos var0, double var1, boolean var3) {
      if (method1765(var0, var1) == null) {
         return false;
      } else {
         return !gyPM(var0) ? false : !method1748(var0, var3);
      }
   }

   public static boolean method1745(BlockPos var0, boolean var1) {
      if (!gyPM(var0)) {
         return false;
      }

      boolean flag;
      if (!method1748(var0, var1)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public static List<Entity> method1746(Box var0) {
      ArrayList arraylist = new ArrayList();

      for (Entity entity : Frog.THREAD.method229()) {
         if (entity != null
            && (!(entity instanceof ArmorStandEntity) || !AntiCheatModule.INSTANCE.ignoreArmorStand.getValue())
            && entity.getBoundingBox().intersects(var0)) {
            arraylist.add(entity);
         }
      }

      return arraylist;
   }

   public static List<EndCrystalEntity> method1747(Box var0) {
      ArrayList arraylist = new ArrayList();

      for (Entity entity : Frog.THREAD.method229()) {
         EndCrystalEntity endcrystalentity;
         if (entity instanceof EndCrystalEntity && (endcrystalentity = (EndCrystalEntity)entity).getBoundingBox().intersects(var0)) {
            arraylist.add(endcrystalentity);
         }
      }

      return arraylist;
   }

   public static boolean method1748(BlockPos var0, boolean var1) {
      return method1749(new Box(var0), var1);
   }

   public static boolean method1749(Box var0, boolean var1) {
      for (Entity entity : method1746(var0)) {
         if (entity.isAlive()
            && !(entity instanceof ItemEntity)
            && !(entity instanceof ExperienceOrbEntity)
            && !(entity instanceof ExperienceBottleEntity)
            && !(entity instanceof ArrowEntity)
            && (
               !var1
                  || !(entity instanceof EndCrystalEntity)
                  || !(mc.player.getEyePos().distanceTo(Type020.method491(entity)) <= AntiCheatModule.INSTANCE.interactEntityRange.getValue())
            )) {
            return true;
         }
      }

      return false;
   }

   public static boolean method1750(BlockPos var0) {
      for (Entity entity : method1747(new Box(var0))) {
         if (entity.isAlive() && entity instanceof EndCrystalEntity) {
            return true;
         }
      }

      return false;
   }

   public static boolean method1751(BlockPos var0, boolean var1) {
      return method1752(var0, var1, false);
   }

   public static boolean method1752(BlockPos var0, boolean var1, boolean var2) {
      for (Entity entity : method1746(new Box(var0))) {
         if (entity.isAlive()
            && (!var2 || !(entity instanceof ItemEntity))
            && (
               !var1
                  || !(entity instanceof EndCrystalEntity)
                  || !(mc.player.getEyePos().distanceTo(Type020.method491(entity)) <= AntiCheatModule.INSTANCE.interactEntityRange.getValue())
            )) {
            return false;
         }
      }

      return true;
   }

   public static boolean method51(BlockPos var0) {
      BlockPos blockpos = var0.down();
      BlockPos blockpos1 = blockpos.up();
      boolean flag;
      if (method54(blockpos) != Blocks.BEDROCK && method54(blockpos) != Blocks.OBSIDIAN
         || method1767(blockpos) == null
         || !mc.world.isAir(blockpos1)
         || !method1751(blockpos1, false)
         || !method1751(blockpos1.up(), false)
         || ClientSettingModule.INSTANCE.n112.getValue() && !mc.world.isAir(blockpos1.up())) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public static void method1753(BlockPos var0, boolean var1) {
      boolean flag1;
      if (mc.player.getOffHandStack().getItem() == Items.END_CRYSTAL) {
         flag1 = true;
      } else {
         flag1 = false;
      }

      boolean flag = flag1;
      BlockPos blockpos = var0.down();
      Direction direction = method1766(blockpos);
      Vec3d vec3d = blockpos.toCenterPos().add(direction.getVector().getX() * 0.5, direction.getVector().getY() * 0.5, direction.getVector().getZ() * 0.5);
      if (var1) {
         Frog.ROTATION.method1560(vec3d);
      }

      BlockPos blockpos3;
      Direction direction3;
      boolean flag4;
      Hand hand;
      if (flag) {
         boolean flag2 = false;
         Direction direction1 = direction;
         BlockPos blockpos1 = blockpos;
         hand = Hand.OFF_HAND;
         flag4 = flag2;
         direction3 = direction1;
         blockpos3 = blockpos1;
      } else {
         boolean flag3 = false;
         Direction direction2 = direction;
         BlockPos blockpos2 = blockpos;
         hand = Hand.MAIN_HAND;
         flag4 = flag3;
         direction3 = direction2;
         blockpos3 = blockpos2;
      }

      method1756(blockpos3, direction3, flag4, hand);
   }

   public static void method859(BlockPos var0, boolean var1) {
      method1754(var0, var1, AntiCheatModule.INSTANCE.packetPlace.getValue());
   }

   public static void method1754(BlockPos var0, boolean var1, boolean var2) {
      if (method1783()) {
         aR186Z.add(var0);
         method1760(var0, var1, Hand.MAIN_HAND, var2);
      } else {
         Direction direction = method1763(var0);
         if (direction != null) {
            aR186Z.add(var0);
            method860(var0.offset(direction), direction.getOpposite(), var1, Hand.MAIN_HAND, var2);
         }
      }
   }

   public static void method1755(BlockPos var0, Direction var1, boolean var2) {
      method1756(var0, var1, var2, Hand.MAIN_HAND);
   }

   public static void method1756(BlockPos var0, Direction var1, boolean var2, Hand var3) {
      method860(var0, var1, var2, var3, AntiCheatModule.INSTANCE.packetPlace.getValue());
   }

   public static void method1757(BlockPos var0, Direction var1, boolean var2, boolean var3) {
      method860(var0, var1, var2, Hand.MAIN_HAND, var3);
   }

   public static void method860(BlockPos var0, Direction var1, boolean var2, Hand var3, boolean var4) {
      Vec3d vec3d = new Vec3d(
         var0.getX() + 0.5 + var1.getVector().getX() * 0.5,
         var0.getY() + 0.5 + var1.getVector().getY() * 0.5,
         var0.getZ() + 0.5 + var1.getVector().getZ() * 0.5
      );
      if (var2) {
         Frog.ROTATION.method1560(vec3d);
      }

      Type046.method946(var3, AntiCheatModule.INSTANCE.interactSwing.getValue());
      BlockHitResult blockhitresult = new BlockHitResult(vec3d, var1, var0, false);
      if (var4) {
         ClientModule.method1298(var2x -> new PlayerInteractBlockC2SPacket(var3, blockhitresult, var2x));
      } else {
         mc.interactionManager.interactBlock(mc.player, var3, blockhitresult);
      }

      mc.itemUseCooldown = 4;
      if (var2) {
         Frog.ROTATION.method1559();
      }
   }

   public static void method1758(BlockPos var0, Direction var1, boolean var2, Hand var3, Enum054 var4) {
      Vec3d vec3d = new Vec3d(
         var0.getX() + 0.5 + var1.getVector().getX() * 0.5,
         var0.getY() + 0.5 + var1.getVector().getY() * 0.5,
         var0.getZ() + 0.5 + var1.getVector().getZ() * 0.5
      );
      if (var2) {
         Frog.ROTATION.method1560(vec3d);
      }

      Type046.method946(var3, var4);
      BlockHitResult blockhitresult = new BlockHitResult(vec3d, var1, var0, false);
      ClientModule.method1298(var2x -> new PlayerInteractBlockC2SPacket(var3, blockhitresult, var2x));
      mc.itemUseCooldown = 4;
      if (var2) {
         Frog.ROTATION.method1559();
      }
   }

   public static void method1759(BlockPos var0, boolean var1) {
      method1760(var0, var1, Hand.MAIN_HAND, AntiCheatModule.INSTANCE.packetPlace.getValue());
   }

   public static void method1760(BlockPos var0, boolean var1, Hand var2, boolean var3) {
      boolean flag1;
      if (var2 == Hand.MAIN_HAND && AirPlaceModule.INSTANCE.grimBypass.getValue()) {
         flag1 = true;
      } else {
         flag1 = false;
      }

      boolean flag = flag1;
      if (flag) {
         mc.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(Action.SWAP_ITEM_WITH_OFFHAND, new BlockPos(0, 0, 0), Direction.DOWN));
         var2 = Hand.OFF_HAND;
      }

      Direction direction = method1766(var0);
      Vec3d vec3d = new Vec3d(
         var0.getX() + 0.5 + direction.getVector().getX() * 0.5,
         var0.getY() + 0.5 + direction.getVector().getY() * 0.5,
         var0.getZ() + 0.5 + direction.getVector().getZ() * 0.5
      );
      if (var1) {
         Frog.ROTATION.method1560(vec3d);
      }

      Type046.method946(var2, AntiCheatModule.INSTANCE.interactSwing.getValue());
      BlockHitResult blockhitresult = new BlockHitResult(vec3d, direction, var0, false);
      if (var3) {
         Hand hand = var2;
         ClientModule.method1298(var2x -> new PlayerInteractBlockC2SPacket(hand, blockhitresult, var2x));
      } else {
         mc.interactionManager.interactBlock(mc.player, var2, blockhitresult);
      }

      mc.itemUseCooldown = 4;
      if (var1) {
         Frog.ROTATION.method1559();
      }

      if (flag) {
         mc.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(Action.SWAP_ITEM_WITH_OFFHAND, new BlockPos(0, 0, 0), Direction.DOWN));
      }
   }

   public static double method1761(double var0, double var2, double var4, double var6) {
      double d0 = var4 - var0;
      double d1 = var6 - var2;
      return Math.sqrt(d0 * d0 + d1 * d1);
   }

   public static double method1762(double var0, double var2) {
      return method1761(var0, var2, mc.player.getX(), mc.player.getZ());
   }

   public static Direction method1763(BlockPos var0) {
      if (method1783()) {
         return method1766(var0);
      }

      double d0 = Double.MAX_VALUE;
      Direction direction = null;

      for (Direction direction1 : Direction.values()) {
         double d1;
         if (D0383(var0.offset(direction1))
            && !gyPM(var0.offset(direction1))
            && method1769(var0.offset(direction1), direction1.getOpposite())
            && !(
               (
                     d1 = mc.player
                        .getEyePos()
                        .squaredDistanceTo(
                           var0.toCenterPos()
                              .add(direction1.getVector().getX() * 0.5, direction1.getVector().getY() * 0.5, direction1.getVector().getZ() * 0.5)
                        )
                  )
                  > d0
            )) {
            direction = direction1;
            d0 = d1;
         }
      }

      return direction;
   }

   public static Direction method1764(BlockPos var0, Direction var1) {
      Direction direction = null;
      double d0 = 0.0;

      for (Direction direction1 : Direction.values()) {
         if ((var1 == null || !var0.offset(direction1).equals(var0.offset(var1, -1)))
            && direction1 != Direction.DOWN
            && method1763(var0) != null
            && (direction == null || mc.player.getEyePos().squaredDistanceTo(var0.offset(direction1).toCenterPos()) < d0)) {
            direction = direction1;
            d0 = mc.player.getEyePos().squaredDistanceTo(var0.offset(direction1).toCenterPos());
         }
      }

      return direction;
   }

   public static Direction method1765(BlockPos var0, double var1) {
      if (method1783()) {
         Direction direction2 = method1766(var0);
         double d1 = mc.player
            .getEyePos()
            .squaredDistanceTo(
               var0.toCenterPos().add(direction2.getVector().getX() * 0.5, direction2.getVector().getY() * 0.5, direction2.getVector().getZ() * 0.5)
            );
         return Math.sqrt(d1) > var1 ? null : Direction.DOWN;
      }

      double d0 = Double.MAX_VALUE;
      Direction direction = null;

      for (Direction direction1 : Direction.values()) {
         double d2;
         if (D0383(var0.offset(direction1))
            && !gyPM(var0.offset(direction1))
            && method1769(var0.offset(direction1), direction1.getOpposite())
            && !(
               Math.sqrt(
                     d2 = mc.player
                        .getEyePos()
                        .squaredDistanceTo(
                           var0.toCenterPos()
                              .add(direction1.getVector().getX() * 0.5, direction1.getVector().getY() * 0.5, direction1.getVector().getZ() * 0.5)
                        )
                  )
                  > var1
            )
            && !(d2 > d0)) {
            direction = direction1;
            d0 = d2;
         }
      }

      return direction;
   }

   public static Direction method1766(BlockPos var0) {
      Direction direction = Direction.UP;
      double d0 = Double.MAX_VALUE;

      for (Direction direction1 : Direction.values()) {
         double d1;
         if (method1769(var0, direction1) && !((d1 = mc.player.getEyePos().squaredDistanceTo(var0.offset(direction1).toCenterPos())) > d0)) {
            direction = direction1;
            d0 = d1;
         }
      }

      return direction;
   }

   public static Direction method1767(BlockPos var0) {
      Direction direction = null;
      double d0 = Double.MAX_VALUE;

      for (Direction direction1 : Direction.values()) {
         double d1;
         if (method1769(var0, direction1) && !((d1 = mc.player.getEyePos().squaredDistanceTo(var0.offset(direction1).toCenterPos())) > d0)) {
            direction = direction1;
            d0 = d1;
         }
      }

      return direction;
   }

   public static boolean method1768(BlockPos var0, Direction var1, double var2) {
      double d0 = mc.player
         .getEyePos()
         .squaredDistanceTo(var0.toCenterPos().add(var1.getVector().getX() * 0.5, var1.getVector().getY() * 0.5, var1.getVector().getZ() * 0.5));
      return Math.sqrt(d0) > var2 ? false : method1769(var0, var1);
   }

   public static boolean method1769(BlockPos var0, Direction var1) {
      switch ((Enum006)AntiCheatModule.INSTANCE.placement.getValue()) {
         case Vanilla:
            return true;
         case Legit:
            return Type046.method945(var0, var1);
         case Grim:
            return method1770(var0, var1, mc.world, mc.player);
         case NCP:
            if (mc.world.getBlockState(var0.offset(var1)).isFullCube(mc.world, var0.offset(var1))) {
               return false;
            }

            Vec3d vec3d = mc.player.getEyePos();
            Vec3d vec3d1 = var0.toCenterPos();
            ArrayList arraylist = new ArrayList();
            arraylist.addAll(method1773(vec3d.x - vec3d1.x, Direction.WEST, Direction.EAST, false));
            arraylist.addAll(method1773(vec3d.y - vec3d1.y, Direction.DOWN, Direction.UP, true));
            arraylist.addAll(method1773(vec3d.z - vec3d1.z, Direction.NORTH, Direction.SOUTH, false));
            return arraylist.contains(var1);
         default:
            return true;
      }
   }

   public static boolean method1770(BlockPos var0, Direction var1, ClientWorld var2, ClientPlayerEntity var3) {
      Box box = method1771(var0, var2);
      Box box1 = new Box(var3.getX(), var3.getY() + 0.4, var3.getZ(), var3.getX(), var3.getY() + 1.62, var3.getZ()).expand(2.0E-4);
      if (method1772(box1, box)) {
         return true;
      }

      switch (var1) {
         case NORTH:
            if (!(box1.minZ > box.minZ)) {
               return true;
            }
            break;
         case SOUTH:
            if (!(box1.maxZ < box.maxZ)) {
               return true;
            }
            break;
         case EAST:
            if (!(box1.maxX < box.maxX)) {
               return true;
            }
            break;
         case WEST:
            if (!(box1.minX > box.minX)) {
               return true;
            }
            break;
         case UP:
            if (!(box1.maxY < box.maxY)) {
               return true;
            }
            break;
         case DOWN:
            if (!(box1.minY > box.minY)) {
               return true;
            }
            break;
         default:
            throw new MatchException(null, null);
      }

      return false;
   }

   private static Box method1771(BlockPos var0, World var1) {
      VoxelShape voxelshape = var1.getBlockState(var0).getCollisionShape(var1, var0).offset(var0.getX(), var0.getY(), var0.getZ());
      Box box = new Box(var0);

      for (Box box1 : voxelshape.getBoundingBoxes()) {
         double d0 = Math.max(box1.minX, box.minX);
         double d1 = Math.max(box1.minY, box.minY);
         double d2 = Math.max(box1.minZ, box.minZ);
         double d3 = Math.min(box1.maxX, box.maxX);
         double d4 = Math.min(box1.maxY, box.maxY);
         double d5 = Math.min(box1.maxZ, box.maxZ);
         box = new Box(d0, d1, d2, d3, d4, d5);
      }

      return box;
   }

   private static boolean method1772(Box var0, Box var1) {
      boolean flag;
      if (var1.maxX - 1.0E-7 > var0.minX
         && var1.minX + 1.0E-7 < var0.maxX
         && var1.maxY - 1.0E-7 > var0.minY
         && var1.minY + 1.0E-7 < var0.maxY
         && var1.maxZ - 1.0E-7 > var0.minZ
         && var1.minZ + 1.0E-7 < var0.maxZ) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public static ArrayList<Direction> method1773(double var0, Direction var2, Direction var3, boolean var4) {
      ArrayList arraylist = new ArrayList();
      if (var4) {
         if (var0 < -0.5) {
            arraylist.add(var2);
         }

         if (AntiCheatModule.INSTANCE.uPDirectionLimit.getValue()) {
            if (var0 > 0.5) {
               arraylist.add(var3);
            }
         } else if (var0 > -0.5) {
            arraylist.add(var3);
         }
      } else {
         if (var0 < -0.5) {
            arraylist.add(var2);
         }

         if (var0 > 0.5) {
            arraylist.add(var3);
         }
      }

      return arraylist;
   }

   public static ArrayList<BlockEntity> method1774() {
      return method1775().flatMap(var0 -> var0.getBlockEntities().values().stream()).collect(Collectors.toCollection(ArrayList::new));
   }

   public static Stream<WorldChunk> method1775() {
      int i = Math.max(2, mc.options.getClampedViewDistance()) + 3;
      int j = i * 2 + 1;
      ChunkPos chunkpos = mc.player.getChunkPos();
      ChunkPos chunkpos1 = new ChunkPos(chunkpos.x - i, chunkpos.z - i);
      ChunkPos chunkpos2 = new ChunkPos(chunkpos.x + i, chunkpos.z + i);
      return Stream.<ChunkPos>iterate(chunkpos1, var2x -> {
         int k = var2x.x;
         int l = var2x.z;
         if (++k > chunkpos2.x) {
            k = chunkpos1.x;
            l++;
         }

         return new ChunkPos(k, l);
      }).limit((long)j * j).filter(var0x -> mc.world.isChunkLoaded(var0x.x, var0x.z)).map(var0x -> mc.world.getChunk(var0x.x, var0x.z)).filter(Objects::nonNull);
   }

   public static ArrayList<BlockPos> method1776(float var0) {
      return method1779(var0, mc.player.getEyePos());
   }

   public static BlockPos method1777(Block var0, float var1) {
      for (BlockPos blockpos : method1776(var1)) {
         if (mc.world.getBlockState(blockpos).getBlock() == var0) {
            return blockpos;
         }
      }

      return null;
   }

   public static BlockPos method1778(Class<?> var0, float var1) {
      for (BlockPos blockpos : method1776(var1)) {
         if (var0.isInstance(mc.world.getBlockState(blockpos).getBlock())) {
            return blockpos;
         }
      }

      return null;
   }

   public static ArrayList<BlockPos> method1779(float var0, Vec3d var1) {
      ArrayList arraylist = new ArrayList();

      for (double d0 = var1.getY() + var0; d0 > var1.getY() - var0; d0--) {
         if (!(d0 < -64.0)) {
            for (double d1 = var1.getX() - var0; d1 < var1.getX() + var0; d1++) {
               for (double d2 = var1.getZ() - var0; d2 < var1.getZ() + var0; d2++) {
                  Type008 type008 = new Type008(d1, d0, d2);
                  if (!(type008.toCenterPos().distanceTo(var1) > var0)) {
                     arraylist.add(type008);
                  }
               }
            }
         }
      }

      return arraylist;
   }

   public static Block method54(BlockPos var0) {
      return mc.world.getBlockState(var0).getBlock();
   }

   public static boolean gyPM(BlockPos var0) {
      if (var0.getY() >= 320) {
         return false;
      }

      if (AntiCheatModule.INSTANCE.multiPlace.getValue() && aR186Z.contains(var0)) {
         return false;
      }

      BlockState blockstate = mc.world.getBlockState(var0);
      return blockstate.getBlock() == Blocks.COBWEB && AutoWebModule.field_0xFBtS41 && AutoCrystalModule.INSTANCE.replace.getValue()
         ? true
         : blockstate.isReplaceable();
   }

   public static boolean D0383(BlockPos var0) {
      if (AntiCheatModule.INSTANCE.multiPlace.getValue() && aR186Z.contains(var0)) {
         return true;
      }

      BlockState blockstate = mc.world.getBlockState(var0);
      Block block = blockstate.getBlock();
      if (block == Blocks.COBWEB && AutoWebModule.field_0xFBtS41) {
         return AutoCrystalModule.INSTANCE.air.getValue();
      }

      boolean flag;
      if (!mc.player.isSneaking() && method1780(block)) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public static boolean method1780(Block var0) {
      boolean flag;
      if (!(var0 instanceof CraftingTableBlock)
         && !(var0 instanceof AnvilBlock)
         && !(var0 instanceof LoomBlock)
         && !(var0 instanceof CartographyTableBlock)
         && !(var0 instanceof GrindstoneBlock)
         && !(var0 instanceof StonecutterBlock)
         && !(var0 instanceof ButtonBlock)
         && !(var0 instanceof AbstractPressurePlateBlock)
         && !(var0 instanceof BlockWithEntity)
         && !(var0 instanceof BedBlock)
         && !(var0 instanceof FenceGateBlock)
         && !(var0 instanceof DoorBlock)
         && !(var0 instanceof NoteBlock)
         && !(var0 instanceof TrapdoorBlock)) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public static boolean method1781(Box var0) {
      return method1782(mc.player, var0);
   }

   public static boolean method1782(@Nullable Entity var0, Box var1) {
      BlockCollisionSpliterator blockcollisionspliterator = new BlockCollisionSpliterator(mc.world, var0, var1, false, (var0x, var1x) -> var1x);

      while (blockcollisionspliterator.hasNext()) {
         if (!((VoxelShape)blockcollisionspliterator.next()).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   public static boolean method1783() {
      boolean flag;
      if (AirPlaceModule.INSTANCE.isEnabled() && AirPlaceModule.INSTANCE.module.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }
}
