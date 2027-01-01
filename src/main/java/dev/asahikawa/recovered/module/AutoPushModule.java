package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.RotationManager;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.Type008;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type020;
import dev.asahikawa.recovered.other.Type036;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FacingBlock;
import net.minecraft.block.PistonBlock;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;

public class AutoPushModule extends ClientModule {
   public static AutoPushModule INSTANCE;
   private static final Direction[] field_0lXiH8I = new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST};
   private final BooleanSetting torch = this.register(new BooleanSetting("Torch", false));
   private final BooleanSetting rotation = this.register(new BooleanSetting("Rotation", true));
   private final BooleanSetting yawDeceive = this.register(new BooleanSetting("YawDeceive", true));
   private final BooleanSetting pistonPacket = this.register(new BooleanSetting("PistonPacket", false));
   private final BooleanSetting powerPacket = this.register(new BooleanSetting("PowerPacket", true));
   private final BooleanSetting eatingPause = this.register(new BooleanSetting("EatingPause", true));
   private final EnumSetting<AutoPushModule.Timing> timing = this.register(new EnumSetting<>("Timing", AutoPushModule.Timing.Auto));
   private final BooleanSetting allowWeb = this.register(new BooleanSetting("AllowWeb", true));
   private final NumberSetting delay = this.register(new NumberSetting("Delay", 100, 0, 1000));
   private final BooleanSetting selfGround = this.register(new BooleanSetting("SelfGround", true));
   private final BooleanSetting onlyGround = this.register(new BooleanSetting("OnlyGround", false));
   private final BooleanSetting onlyHole = this.register(new BooleanSetting("OnlyHole", true));
   private final BooleanSetting autoDisable = this.register(new BooleanSetting("AutoDisable", true));
   private final NumberSetting range = this.register(new NumberSetting("Range", 5.0, 0.0, 6.0));
   private final NumberSetting placeRange = this.register(new NumberSetting("PlaceRange", 5.0, 0.0, 6.0));
   private final NumberSetting surroundCheck = this.register(new NumberSetting("SurroundCheck", 2, 0, 4));
   private final BooleanSetting inventorySwap = this.register(new BooleanSetting("InventorySwap", true));
   private final Stopwatch FJc6 = new Stopwatch();
   private volatile AutoPushModule.Pending field_31R5JPj5i;

   public AutoPushModule() {
      super("AutoPush", ClientModule.Category.Combat);
      this.setLocalizedName("活塞推人");
      INSTANCE = this;
   }

   public static void method1211(Direction var0) {
      if (var0 == Direction.EAST) {
         Frog.ROTATION.method1562(-90.0F, 5.0F);
      } else if (var0 == Direction.WEST) {
         Frog.ROTATION.method1562(90.0F, 5.0F);
      } else if (var0 == Direction.NORTH) {
         Frog.ROTATION.method1562(180.0F, 5.0F);
      } else if (var0 == Direction.SOUTH) {
         Frog.ROTATION.method1562(0.0F, 5.0F);
      }
   }

   @Override
   public void onEnable() {
      this.field_31R5JPj5i = null;
      AutoCrystalModule.INSTANCE.mr0JY.reset();
   }

   @Override
   public void onDisable() {
      this.field_31R5JPj5i = null;
   }

   @Override
   public void onTick() {
      this.field_31R5JPj5i = null;
   }

   @EventHandler
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      AutoPushModule.Pending autopushmodule$pending = this.field_31R5JPj5i;
      if (autopushmodule$pending != null
         && (autopushmodule$pending.field_1z2Z36l == AutoPushModule.Phase.BASE || autopushmodule$pending.field_1z2Z36l == AutoPushModule.Phase.PISTON)) {
         if (var1.getPacket() instanceof BundleS2CPacket bundles2cpacket) {
            for (Packet packet : bundles2cpacket.getPackets()) {
               method1212(autopushmodule$pending, packet);
            }
         } else {
            method1212(autopushmodule$pending, var1.getPacket());
         }
      }
   }

   private static void method1212(AutoPushModule.Pending var0, Packet<?> var1) {
      if (var1 instanceof BlockUpdateS2CPacket blockupdates2cpacket) {
         var0.method633(blockupdates2cpacket.getPos(), blockupdates2cpacket.getState());
      } else if (var1 instanceof ChunkDeltaUpdateS2CPacket chunkdeltaupdates2cpacket) {
         chunkdeltaupdates2cpacket.visitUpdates(var0::method633);
      }
   }

   boolean method1213(BlockPos var1, Entity var2) {
      return new Box(var1).intersects(var2.getBoundingBox());
   }

   @EventHandler
   public void method17(Type014 var1) {
      AutoPushModule.Pending autopushmodule$pending = this.field_31R5JPj5i;
      if (autopushmodule$pending != null && autopushmodule$pending.field_1z2Z36l == AutoPushModule.Phase.EXTENDING) {
         this.method1225(autopushmodule$pending);
      } else if (autopushmodule$pending != null && autopushmodule$pending.field_1z2Z36l == AutoPushModule.Phase.READY
         || this.FJc6.passedMillis(this.delay.getValue())) {
         if ((!this.selfGround.getValue() || mc.player.isOnGround())
            && (!this.eatingPause.getValue() || !mc.player.isUsingItem())
            && (!BlinkModule.INSTANCE.isEnabled() || !BlinkModule.INSTANCE.pauseModule.getValue())
            && (!this.inventorySwap.getValue() || Type046.IJOI2())) {
            if (autopushmodule$pending != null) {
               this.method1223(autopushmodule$pending);
            } else {
               for (PlayerEntity playerentity : Type036.method761(this.range.getValue())) {
                  Type008 type008 = this.method1214(playerentity);
                  if (this.method1238(playerentity, type008) && (!this.onlyHole.getValue() || this.method1235(playerentity, type008))) {
                     AutoPushModule.Push autopushmodule$push = this.method1216(playerentity, type008, false);
                     if (autopushmodule$push == null) {
                        autopushmodule$push = this.method1216(playerentity, type008, true);
                     }

                     if (autopushmodule$push != null) {
                        this.method1224(autopushmodule$push);
                        return;
                     }
                  }
               }

               if (this.autoDisable.getValue() && (this.method1234(PistonBlock.class) == -1 || this.method108(this.method1239()) == -1)) {
                  this.disable();
               }
            }
         }
      }
   }

   private Type008 method1214(PlayerEntity var1) {
      Type008 type008 = this.method1229(var1);
      if (!var1.isOnGround()) {
         Type008 type0081 = new Type008(var1.getX(), var1.getY(), var1.getZ());
         if (mc.world.isAir(type0081) && this.method1235(var1, type0081)) {
            return type0081;
         }

         Type008 type0082 = new Type008(var1.getX(), type0081.getY() - 1, var1.getZ());
         if (mc.world.isAir(type0082) && this.method1235(var1, type0082)) {
            return type0082;
         }
      }

      return type008;
   }

   private boolean method1215() {
      if (this.timing.getValue() != AutoPushModule.Timing.Auto) {
         boolean flag;
         if (this.timing.getValue() == AutoPushModule.Timing.Direct) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      } else {
         ServerInfo serverinfo = mc.getCurrentServerEntry();
         if (serverinfo == null) {
            return mc.isInSingleplayer();
         }

         boolean flag1;
         if (serverinfo.protocolVersion >= 763 && serverinfo.protocolVersion <= 767) {
            flag1 = true;
         } else {
            flag1 = false;
         }

         return flag1;
      }
   }

   private AutoPushModule.Push method1216(PlayerEntity var1, BlockPos var2, boolean var3) {
      for (boolean flag : new boolean[]{true, false}) {
         if (flag || this.method1234(PistonBlock.class) >= 0) {
            for (BlockPos blockpos : new BlockPos[]{var2.up(), var2}) {
               if ((!var3 || !blockpos.equals(var2)) && mc.world.isAir(blockpos) && this.method1213(blockpos, var1)) {
                  for (Direction direction : field_0lXiH8I) {
                     BlockPos blockpos1 = blockpos.offset(direction.getOpposite());
                     AutoPushModule.Push autopushmodule$push = new AutoPushModule.Push(var1, var2, blockpos1, direction, var3);
                     BlockState blockstate = mc.world.getBlockState(blockpos1);
                     if (flag == (blockstate.getBlock() instanceof PistonBlock)
                        && (flag ? method1217(blockstate, direction) && !(Boolean)blockstate.get(PistonBlock.EXTENDED) : this.method1218(autopushmodule$push))
                        && this.method1221(autopushmodule$push)) {
                        boolean flag2;
                        if (!flag && Type083.method1765(blockpos1, this.placeRange.getValue()) == null) {
                           flag2 = false;
                        } else {
                           flag2 = true;
                        }

                        boolean flag1 = flag2;
                        if (flag1 && this.method1226(blockpos1, direction)) {
                           return autopushmodule$push;
                        }

                        if (this.method108(this.method1239()) >= 0
                           && (
                              !flag1
                                 ? !this.torch.getValue() && this.method1227(autopushmodule$push, true) != null
                                 : this.method1227(autopushmodule$push, false) != null
                           )) {
                           return autopushmodule$push;
                        }
                     }
                  }
               }
            }
         }
      }

      return null;
   }

   private static boolean method1217(BlockState var0, Direction var1) {
      boolean flag;
      if (var0.getBlock() instanceof PistonBlock && var0.get(FacingBlock.FACING) == var1) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private boolean method1218(AutoPushModule.Push var1) {
      BlockPos blockpos = var1.piston;
      boolean flag;
      if (mc.world.isAir(blockpos)
         && !this.method1228(var1.target, blockpos)
         && Type083.method1745(blockpos, false)
         && this.method1232(blockpos)
         && this.method1233(blockpos, var1.facing)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private Box method1219(AutoPushModule.Push var1, double var2) {
      Box box = var1.target.getBoundingBox();
      BlockPos blockpos = var1.exit();
      double d0 = var2 + box.maxY - box.minY;
      return (var1.facing.getAxis() == Axis.X
            ? new Box(blockpos.getX(), var2, box.minZ, blockpos.getX() + 1, d0, box.maxZ)
            : new Box(box.minX, var2, blockpos.getZ(), box.maxX, d0, blockpos.getZ() + 1))
         .contract(1.0E-6);
   }

   private boolean method1220(AutoPushModule.Push var1, Box var2) {
      boolean flag;
      if (!mc.world.getBlockCollisions(var1.target, var2).iterator().hasNext()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private boolean method1221(AutoPushModule.Push var1) {
      double d0 = var1.origin.getY();
      if (!var1.ledge) {
         return this.method1220(var1, this.method1219(var1, d0));
      }

      if (this.method1220(var1, this.method1219(var1, d0))) {
         return true;
      }

      if (this.method1220(var1, new Box(var1.exit()).contract(1.0E-6))) {
         return false;
      }

      Box box = var1.target.getBoundingBox();
      boolean flag;
      if (this.method1220(var1, box.offset(0.0, d0 + 1.0 - box.minY, 0.0).contract(1.0E-6)) && this.method1220(var1, this.method1219(var1, d0 + 1.0))) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private boolean method1222(AutoPushModule.Push var1) {
      if (this.onlyGround.getValue() && !var1.target.isOnGround()) {
         return false;
      }

      if (var1.ledge && !this.method1220(var1, this.method1219(var1, var1.origin.getY()))) {
         PlayerEntity playerentity = var1.target;
         double d0 = var1.origin.getY() + 1.0;
         double d1 = playerentity.getLerpTargetY();
         if (d1 >= d0 - 1.0E-5) {
            boolean flag;
            if (d1 < d0 + 1.0 && d1 >= playerentity.getY() - 1.0E-5 && this.method1220(var1, this.method1219(var1, d1))) {
               flag = true;
            } else {
               flag = false;
            }

            return flag;
         } else {
            boolean flag1;
            if (!playerentity.isOnGround() || !this.method1215() && !(d1 + playerentity.getStepHeight() >= d0)) {
               flag1 = false;
            } else {
               flag1 = true;
            }

            return flag1;
         }
      } else {
         return true;
      }
   }

   private void method1223(AutoPushModule.Pending var1) {
      AutoPushModule.Push autopushmodule$push = var1.Mdmh6;
      PlayerEntity playerentity = autopushmodule$push.target;
      int i = mc.player.age - var1.B7P08P1;
      if (i >= 0 && (var1.field_1z2Z36l == AutoPushModule.Phase.READY || i <= 60) && playerentity.getWorld() == mc.world && !playerentity.isRemoved()) {
         BlockState blockstate = mc.world.getBlockState(autopushmodule$push.piston);
         if (method1217(blockstate, autopushmodule$push.facing) && (Boolean)blockstate.get(PistonBlock.EXTENDED)) {
            this.field_31R5JPj5i = new AutoPushModule.Pending(autopushmodule$push, AutoPushModule.Phase.EXTENDING, autopushmodule$push.piston);
         } else {
            double d0 = playerentity.getLerpTargetY();
            Type008 type008 = new Type008(playerentity.getLerpTargetX(), autopushmodule$push.origin.getY(), playerentity.getLerpTargetZ());
            if (Type036.method767(playerentity, this.range.getValue())
               && type008.equals(autopushmodule$push.origin)
               && !(d0 < autopushmodule$push.origin.getY() - 0.1)
               && !(d0 >= autopushmodule$push.front().getY() + 1)
               && this.method1213(autopushmodule$push.front(), playerentity)
               && mc.world.isAir(autopushmodule$push.front())
               && (this.allowWeb.getValue() || !Frog.PLAYER.method62(playerentity))
               && this.method1221(autopushmodule$push)) {
               if (var1.field_1z2Z36l == AutoPushModule.Phase.READY) {
                  if (!method1217(blockstate, autopushmodule$push.facing)
                     && (!mc.world.isAir(autopushmodule$push.piston) || !this.method1226(autopushmodule$push.piston, autopushmodule$push.facing))) {
                     this.field_31R5JPj5i = null;
                     return;
                  }

                  if (!this.method1222(autopushmodule$push)) {
                     return;
                  }
               } else {
                  BlockState blockstate1 = var1.An0782hu4;
                  if (blockstate1 == null) {
                     return;
                  }

                  if (var1.field_1z2Z36l == AutoPushModule.Phase.BASE && !blockstate1.isOf(Blocks.REDSTONE_BLOCK)
                     || var1.field_1z2Z36l == AutoPushModule.Phase.PISTON && !method1217(blockstate1, autopushmodule$push.facing)) {
                     this.field_31R5JPj5i = null;
                     return;
                  }

                  if (!mc.world.getBlockState(var1.field_7VN2r348).equals(blockstate1)) {
                     return;
                  }
               }

               this.field_31R5JPj5i = null;
               this.method1224(autopushmodule$push);
            } else {
               this.field_31R5JPj5i = null;
            }
         }
      } else {
         this.field_31R5JPj5i = null;
      }
   }

   private void method1224(AutoPushModule.Push var1) {
      BlockPos blockpos = var1.piston;
      BlockState blockstate = mc.world.getBlockState(blockpos);
      boolean flag = this.method1226(blockpos, var1.facing);
      if (method1217(blockstate, var1.facing)) {
         if (!(Boolean)blockstate.get(PistonBlock.EXTENDED) && !flag) {
            if (!this.method1222(var1)) {
               this.field_31R5JPj5i = new AutoPushModule.Pending(var1, AutoPushModule.Phase.READY, blockpos);
               return;
            }

            BlockPos blockpos2 = this.method1227(var1, false);
            int k = this.method108(this.method1239());
            if (blockpos2 == null || k < 0) {
               return;
            }

            this.field_31R5JPj5i = new AutoPushModule.Pending(var1, AutoPushModule.Phase.EXTENDING, blockpos);
            this.method1231(blockpos2, k);
         } else {
            this.field_31R5JPj5i = new AutoPushModule.Pending(var1, AutoPushModule.Phase.EXTENDING, blockpos);
         }
      } else {
         int i = this.method1234(PistonBlock.class);
         if (i < 0 || !this.method1218(var1)) {
            return;
         }

         Direction direction = Type083.method1765(blockpos, this.placeRange.getValue());
         if (direction == null) {
            int j = this.method108(this.method1239());
            if (flag || j < 0 || this.torch.getValue()) {
               return;
            }

            BlockPos blockpos1 = this.method1227(var1, true);
            if (blockpos1 == null) {
               return;
            }

            this.field_31R5JPj5i = new AutoPushModule.Pending(var1, AutoPushModule.Phase.BASE, blockpos1);
            this.method1231(blockpos1, j);
         } else {
            if (flag && !this.method1222(var1)) {
               this.field_31R5JPj5i = new AutoPushModule.Pending(var1, AutoPushModule.Phase.READY, blockpos);
               return;
            }

            if (!flag && (this.method108(this.method1239()) < 0 || this.method1227(var1, false) == null)) {
               return;
            }

            this.field_31R5JPj5i = new AutoPushModule.Pending(var1, AutoPushModule.Phase.PISTON, blockpos);
            this.method1230(blockpos.offset(direction), direction.getOpposite(), var1.facing, i);
         }
      }

      this.FJc6.reset();
   }

   private void method1225(AutoPushModule.Pending var1) {
      AutoPushModule.Push autopushmodule$push = var1.Mdmh6;
      int i = mc.player.age - var1.B7P08P1;
      if (i >= 0 && i <= 60 && autopushmodule$push.target.getWorld() == mc.world && !autopushmodule$push.target.isRemoved()) {
         BlockState blockstate = mc.world.getBlockState(autopushmodule$push.piston);
         if (method1217(blockstate, autopushmodule$push.facing) && (Boolean)blockstate.get(PistonBlock.EXTENDED)) {
            if (mc.world.getBlockState(autopushmodule$push.front()).isOf(Blocks.PISTON_HEAD)) {
               boolean flag = autopushmodule$push.pushedOut();
               if (flag || i >= 12) {
                  this.field_31R5JPj5i = null;
                  this.FJc6.reset();
                  if (flag && this.autoDisable.getValue()) {
                     this.disable();
                  }
               }
            }
         }
      } else {
         this.field_31R5JPj5i = null;
      }
   }

   private boolean method1226(BlockPos var1, Direction var2) {
      for (Direction direction : Direction.values()) {
         if (direction != var2 && mc.world.isEmittingRedstonePower(var1.offset(direction), direction)) {
            return true;
         }
      }

      return false;
   }

   private BlockPos method1227(AutoPushModule.Push var1, boolean var2) {
      BlockPos blockpos = null;
      double d0 = Double.MAX_VALUE;
      int l = var1.origin.getY();
      AutoPushModule autopushmodule2;
      AutoPushModule.Push autopushmodule$push2;
      int k;
      byte b0;
      if (var1.ledge) {
         int i = l;
         AutoPushModule.Push autopushmodule$push = var1;
         AutoPushModule autopushmodule = this;
         b0 = 1;
         k = i;
         autopushmodule$push2 = autopushmodule$push;
         autopushmodule2 = autopushmodule;
      } else {
         int j = l;
         AutoPushModule.Push autopushmodule$push1 = var1;
         AutoPushModule autopushmodule1 = this;
         b0 = 0;
         k = j;
         autopushmodule$push2 = autopushmodule$push1;
         autopushmodule2 = autopushmodule1;
      }

      Box box = autopushmodule2.method1219(autopushmodule$push2, k + b0);

      for (Direction direction : Direction.values()) {
         if (direction != var1.facing) {
            BlockPos blockpos1 = var1.piston.offset(direction);
            if (!this.method1228(var1.target, blockpos1)
               && !new Box(blockpos1).intersects(box)
               && Type083.method1745(blockpos1, false)
               && (
                  this.torch.getValue()
                     ? direction != Direction.UP
                        && Blocks.REDSTONE_TORCH.getDefaultState().canPlaceAt(mc.world, blockpos1)
                        && Type083.D0383(blockpos1.down())
                        && Type083.method1768(blockpos1.down(), Direction.UP, this.placeRange.getValue())
                     : Type083.method1765(blockpos1, this.placeRange.getValue()) != null
                        || !var2 && mc.world.isAir(var1.piston) && Type083.method1768(var1.piston, direction, this.placeRange.getValue())
               )
               && (!var2 || Type083.method1768(blockpos1, direction.getOpposite(), this.placeRange.getValue()))) {
               double d1 = mc.player.getEyePos().squaredDistanceTo(blockpos1.toCenterPos());
               if (d1 < d0) {
                  blockpos = blockpos1;
                  d0 = d1;
               }
            }
         }
      }

      return blockpos;
   }

   private boolean method1228(PlayerEntity var1, BlockPos var2) {
      Box box = new Box(var2);
      boolean flag;
      if (!box.intersects(var1.getBoundingBox()) && !box.intersects(mc.player.getBoundingBox())) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   private Type008 method1229(Entity var1) {
      return new Type008(var1.getX(), var1.getY() + 0.5, var1.getZ());
   }

   private void method1230(BlockPos var1, Direction var2, Direction var3, int var4) {
      if (this.rotation.getValue()) {
         Frog.ROTATION.method1561(var1, var2);
      }

      if (this.yawDeceive.getValue()) {
         method1211(var3.getOpposite());
      }

      int i = mc.player.getInventory().selectedSlot;
      this.cry2dN3u(var4);

      try {
         Type083.method1757(var1, var2, false, this.pistonPacket.getValue());
      } finally {
         int k = i;
         int j = var4;
         this.method1116((long)j << 32 | k & 4294967295L);
         if (this.rotation.getValue() || this.yawDeceive.getValue()) {
            Frog.ROTATION.method1559();
         }
      }
   }

   private void method1231(BlockPos var1, int var2) {
      int i = mc.player.getInventory().selectedSlot;
      this.cry2dN3u(var2);

      try {
         if (this.torch.getValue()) {
            Type083.method1757(var1.down(), Direction.UP, this.rotation.getValue(), this.powerPacket.getValue());
         } else {
            Type083.method1754(var1, this.rotation.getValue(), this.powerPacket.getValue());
         }
      } finally {
         int k = i;
         int j = var2;
         this.method1116((long)j << 32 | k & 4294967295L);
      }
   }

   private void method1116(long var1) {
      int j = (int)(var1 >> 32);
      int var2 = (int)var1;
      int i = j;
      this.cry2dN3u(this.inventorySwap.getValue() ? i : var2);
      if (this.inventorySwap.getValue()) {
         Type046.method947();
      }
   }

   private boolean method1232(BlockPos var1) {
      if (!ClientSettingModule.INSTANCE.n112.getValue()) {
         return true;
      }

      Direction direction = Type020.method485(var1, mc.player);
      boolean flag;
      if (direction != Direction.UP && direction != Direction.DOWN) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private boolean method1233(BlockPos var1, Direction var2) {
      if (this.yawDeceive.getValue()) {
         return true;
      }

      Direction direction = Type083.method1763(var1);
      if (direction == null) {
         return false;
      }

      Vec3d vec3d = new Vec3d(
         var1.getX() + 0.5 + direction.getVector().getX() * 0.5,
         var1.getY() + 0.5 + direction.getVector().getY() * 0.5,
         var1.getZ() + 0.5 + direction.getVector().getZ() * 0.5
      );
      float[] afloat = RotationManager.method1573(vec3d);
      boolean flag;
      if (Type020.method484(afloat[0], afloat[1]).getOpposite() == var2) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private void cry2dN3u(int var1) {
      if (this.inventorySwap.getValue()) {
         Type082.fre9(var1, mc.player.getInventory().selectedSlot);
      } else {
         Type082.fre9(var1);
      }
   }

   public int method108(Block var1) {
      return this.inventorySwap.getValue() ? Type082.method1731(var1) : Type082.method108(var1);
   }

   public int method1234(Class<?> var1) {
      return this.inventorySwap.getValue() ? Type082.method1729(var1) : Type082.method1234(var1);
   }

   private boolean method119(PlayerEntity var1, BlockPos var2) {
      boolean flag;
      if (mc.world.canCollide(var1, new Box(var2)) && this.method1213(var2, var1)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private boolean method1235(PlayerEntity var1, Type008 var2) {
      if (this.method119(var1, var2) || this.method119(var1, var2.up())) {
         return true;
      }

      if (this.method1237(var2.down())) {
         return false;
      }

      int i = 0;
      int j = 0;

      for (Direction direction : field_0lXiH8I) {
         if (this.method1236(var1, var2.offset(direction))) {
            i++;
         }

         if (this.method1236(var1, var2.up().offset(direction))) {
            j++;
         }
      }

      boolean flag;
      if (i < 3 && (i < 2 || j < 4)) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   private boolean method1236(PlayerEntity var1, BlockPos var2) {
      return mc.world.canCollide(var1, new Box(var2));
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

   private boolean method1238(PlayerEntity var1, Type008 var2) {
      if (this.onlyGround.getValue() && !var1.isOnGround()) {
         return false;
      }

      if (!this.allowWeb.getValue() && Frog.PLAYER.method62(var1)) {
         return false;
      }

      float[] afloat = new float[]{-0.25F, 0.0F, 0.25F};
      int i = 0;

      for (Direction direction : field_0lXiH8I) {
         if (this.method1236(var1, var2.offset(direction))) {
            i++;
         }
      }

      if (!(i >= this.surroundCheck.getValue()) && !Frog.HOLE.jfQSmAs(var2)) {
         for (float f1 : afloat) {
            for (float f : afloat) {
               Type008 type008 = new Type008(var1.getX() + f1, var1.getY() + 0.5, var1.getZ() + f);

               for (Direction direction1 : Direction.values()) {
                  BlockPos blockpos;
                  if (direction1 != Direction.UP
                     && direction1 != Direction.DOWN
                     && this.method1213(blockpos = type008.offset(direction1), var1)
                     && mc.world.canCollide(var1, new Box(blockpos))) {
                     return true;
                  }
               }
            }
         }

         if (!mc.world.canCollide(var1, new Box(new Type008(var1.getX(), var1.getY() + 2.5, var1.getZ())))) {
            for (Direction direction2 : Direction.values()) {
               if (direction2 != Direction.UP && direction2 != Direction.DOWN) {
                  BlockPos blockpos1 = Type046.method942(var1).offset(direction2);
                  Box box = var1.getBoundingBox().offset(new Vec3d(direction2.getOffsetX(), direction2.getOffsetY(), direction2.getOffsetZ()));
                  if (this.method54(blockpos1.up()) != Blocks.PISTON_HEAD
                     && !mc.world.canCollide(var1, box.offset(0.0, 1.0, 0.0))
                     && !this.method1213(blockpos1, var1)
                     && mc.world.canCollide(var1, new Box(new Type008(var1.getX(), var1.getY() + 0.5, var1.getZ())))) {
                     return true;
                  }
               }
            }
         }

         return false;
      } else {
         return true;
      }
   }

   private Block method54(BlockPos var1) {
      return mc.world.getBlockState(var1).getBlock();
   }

   private Block method1239() {
      return this.torch.getValue() ? Blocks.REDSTONE_TORCH : Blocks.REDSTONE_BLOCK;
   }

   private static final class Pending {
      final AutoPushModule.Push Mdmh6;
      final AutoPushModule.Phase field_1z2Z36l;
      final BlockPos field_7VN2r348;
      final int B7P08P1;
      volatile BlockState An0782hu4;

      Pending(AutoPushModule.Push var1, AutoPushModule.Phase var2, BlockPos var3) {
         this.Mdmh6 = var1;
         this.field_1z2Z36l = var2;
         this.field_7VN2r348 = var3;
         this.B7P08P1 = ClientAccess.mc.player.age;
      }

      void method633(BlockPos var1, BlockState var2) {
         if (this.field_7VN2r348.equals(var1)) {
            this.An0782hu4 = var2;
         }
      }
   }

   private enum Phase {
      BASE,
      PISTON,
      READY,
      EXTENDING;
   }

   private record Push(PlayerEntity target, BlockPos origin, BlockPos piston, Direction facing, boolean ledge) {
      BlockPos exit() {
         return this.origin.offset(this.facing);
      }

      BlockPos front() {
         return this.piston.offset(this.facing);
      }

      boolean pushedOut() {
         boolean flag;
         if (!this.target.getBlockPos().equals(this.exit()) && !this.target.getBlockPos().equals(this.exit().up())) {
            flag = false;
         } else {
            flag = true;
         }

         return flag;
      }
   }

   public enum Timing {
      Auto,
      Direct,
      OnLift;
   }
}
