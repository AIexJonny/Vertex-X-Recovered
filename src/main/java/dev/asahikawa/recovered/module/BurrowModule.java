package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.CommandManager;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.RotationManager;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.Type008;
import dev.asahikawa.recovered.other.Type036;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class BurrowModule extends ClientModule {
   public static BurrowModule INSTANCE;
   private final EnumSetting<BurrowModule.RotateMode> rotateMode = this.register(new EnumSetting<>("RotateMode", BurrowModule.RotateMode.Bypass));
   private final EnumSetting<BurrowModule.LagBackMode> lagMode = this.register(new EnumSetting<>("LagMode", BurrowModule.LagBackMode.TrollHack));
   private final EnumSetting<BurrowModule.LagBackMode> moveLagMode = this.register(new EnumSetting<>("MoveLagMode", BurrowModule.LagBackMode.Smart));
   private final List<BlockPos> Je7q74 = new ArrayList<>();
   private final Stopwatch field_9N3ygO = new Stopwatch();
   private final Stopwatch cYT2y = new Stopwatch();
   private final BooleanSetting disable = this.register(new BooleanSetting("Disable", true));
   private final BooleanSetting jumpDisable = this.register(new BooleanSetting("JumpDisable", true, () -> {
      boolean flag;
      if (!this.disable.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting delay = this.register(new NumberSetting("Delay", 500, 0, 1000, () -> {
      boolean flag;
      if (!this.disable.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting webTime = this.register(new NumberSetting("WebTime", 0, 0, 500));
   private final BooleanSetting enderChest = this.register(new BooleanSetting("EnderChest", true));
   private final BooleanSetting antiLag = this.register(new BooleanSetting("AntiLag", false));
   private final BooleanSetting singleBlock = this.register(new BooleanSetting("SingleBlock", false));
   private final BooleanSetting detectMining = this.register(new BooleanSetting("DetectMining", false));
   private final BooleanSetting headFill = this.register(new BooleanSetting("HeadFill", false));
   private final BooleanSetting usingPause = this.register(new BooleanSetting("UsingPause", false));
   private final BooleanSetting down = this.register(new BooleanSetting("Down", true));
   private final BooleanSetting noSelfPos = this.register(new BooleanSetting("NoSelfPos", false));
   private final BooleanSetting packetPlace = this.register(new BooleanSetting("PacketPlace", true));
   private final BooleanSetting sound = this.register(new BooleanSetting("Sound", true));
   private final NumberSetting blocksPer = this.register(new NumberSetting("BlocksPer", 4.0, 1.0, 4.0, 1.0));
   private final BooleanSetting breakSetting = this.register(new BooleanSetting("Break", true));
   private final BooleanSetting wait = this.register(new BooleanSetting("Wait", true, this.disable::getValue));
   private final BooleanSetting fakeMove = this.register(new BooleanSetting("FakeMove", true).method1830());
   private final BooleanSetting allowCenter = this.register(new BooleanSetting("AllowCenter", true, this.fakeMove::Fuhpk));
   private final NumberSetting preCorrect = this.register(new NumberSetting("PreCorrect", 0.25, 0.0, 1.0, 0.001, this.fakeMove::Fuhpk));
   private final NumberSetting moveDis = this.register(new NumberSetting("MoveDis", 0.25, 0.0, 1.0, 0.001, this.fakeMove::Fuhpk));
   private final NumberSetting moveDis2 = this.register(new NumberSetting("MoveDis2", 0.25, 0.0, 1.0, 0.001, this.fakeMove::Fuhpk));
   private final NumberSetting correct = this.register(new NumberSetting("Correct", 0.25, 0.0, 1.0, 0.001, this.fakeMove::Fuhpk));
   private final NumberSetting yOffset = this.register(new NumberSetting("YOffset", 0.01, 0.0, 1.0, 0.001, this.fakeMove::Fuhpk));
   private final BooleanSetting inventorySwap = this.register(new BooleanSetting("InventorySwap", true));
   private final NumberSetting smartXZ = this.register(new NumberSetting("SmartXZ", 3.0, 0.0, 10.0, 0.1, () -> {
      boolean flag;
      if (this.lagMode.getValue() != BurrowModule.LagBackMode.Smart && this.moveLagMode.getValue() != BurrowModule.LagBackMode.Smart) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }));
   private final NumberSetting smartUp = this.register(new NumberSetting("SmartUp", 3.0, 0.0, 10.0, 0.1, () -> {
      boolean flag;
      if (this.lagMode.getValue() != BurrowModule.LagBackMode.Smart && this.moveLagMode.getValue() != BurrowModule.LagBackMode.Smart) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }));
   private final NumberSetting smartDown = this.register(new NumberSetting("SmartDown", 3.0, 0.0, 10.0, 0.1, () -> {
      boolean flag;
      if (this.lagMode.getValue() != BurrowModule.LagBackMode.Smart && this.moveLagMode.getValue() != BurrowModule.LagBackMode.Smart) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }));
   private final NumberSetting smartDistance = this.register(new NumberSetting("SmartDistance", 2.0, 0.0, 10.0, 0.1, () -> {
      boolean flag;
      if (this.lagMode.getValue() != BurrowModule.LagBackMode.Smart && this.moveLagMode.getValue() != BurrowModule.LagBackMode.Smart) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }));
   private int VVEk0CmDT = 0;
   private Vec3d vPcx9v7c1;

   public BurrowModule() {
      super("Burrow", ClientModule.Category.Combat);
      this.setLocalizedName("卡黑曜石");
      INSTANCE = this;
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!this.inventorySwap.getValue() || Type046.IJOI2()) {
         if (var1.method180()) {
            if (!this.disable.getValue() && this.jumpDisable.getValue() && mc.player.input.jumping) {
               this.disable();
               return;
            }

            if (Frog.PLAYER.method62(mc.player)) {
               this.cYT2y.reset();
               return;
            }

            if (this.usingPause.getValue() && mc.player.isUsingItem()) {
               return;
            }

            if (!this.cYT2y.passedMillis(this.webTime.getValue())) {
               return;
            }

            if (!this.disable.getValue() && !this.field_9N3ygO.passedMillis(this.delay.getValue())) {
               return;
            }

            if (!mc.player.isOnGround()) {
               return;
            }

            if (this.antiLag.getValue() && !Type083.method1782(mc.player, new Box(Type046.method943(true).down()))) {
               return;
            }

            if (this.singleBlock.getValue() && Type046.method938()) {
               if (this.disable.getValue()) {
                  this.disable();
               }

               return;
            }

            if (BlinkModule.INSTANCE.isEnabled() && BlinkModule.INSTANCE.pauseModule.getValue()) {
               return;
            }

            int i = mc.player.getInventory().selectedSlot;
            int j = this.method52();
            if (j == -1) {
               CommandManager.method1539("§4No block found.", this.hashCode() - 1);
               this.disable();
               return;
            }

            this.VVEk0CmDT = 0;
            this.Je7q74.clear();
            double d0 = this.singleBlock.getValue() ? 0.0 : AntiCheatModule.method1497();
            Type008 type008 = new Type008(mc.player.getX() + d0, mc.player.getY() + 0.5, mc.player.getZ() + d0);
            Type008 type0081 = new Type008(mc.player.getX() - d0, mc.player.getY() + 0.5, mc.player.getZ() + d0);
            Type008 type0082 = new Type008(mc.player.getX() + d0, mc.player.getY() + 0.5, mc.player.getZ() - d0);
            Type008 type0083 = new Type008(mc.player.getX() - d0, mc.player.getY() + 0.5, mc.player.getZ() - d0);
            Type008 type0084 = new Type008(mc.player.getX() + d0, mc.player.getY() + 1.5, mc.player.getZ() + d0);
            Type008 type0085 = new Type008(mc.player.getX() - d0, mc.player.getY() + 1.5, mc.player.getZ() + d0);
            Type008 type0086 = new Type008(mc.player.getX() + d0, mc.player.getY() + 1.5, mc.player.getZ() - d0);
            Type008 type0087 = new Type008(mc.player.getX() - d0, mc.player.getY() + 1.5, mc.player.getZ() - d0);
            Type008 type0088 = new Type008(mc.player.getX() + d0, mc.player.getY() - 1.0, mc.player.getZ() + d0);
            Type008 type0089 = new Type008(mc.player.getX() - d0, mc.player.getY() - 1.0, mc.player.getZ() + d0);
            Type008 type00810 = new Type008(mc.player.getX() + d0, mc.player.getY() - 1.0, mc.player.getZ() - d0);
            Type008 type00811 = new Type008(mc.player.getX() - d0, mc.player.getY() - 1.0, mc.player.getZ() - d0);
            BlockPos blockpos = Type046.method943(true);
            boolean flag = false;
            if (!this.method298(type008) && !this.method298(type0081) && !this.method298(type0082) && !this.method298(type0083)) {
               boolean flag2 = !this.headFill.getValue()
                  || !this.method298(type0084) && !this.method298(type0085) && !this.method298(type0086) && !this.method298(type0087);
               boolean flag1 = !this.down.getValue()
                  || !this.method298(type0088) && !this.method298(type0089) && !this.method298(type00810) && !this.method298(type00811);
               if (flag2) {
                  if (flag1) {
                     if (!this.wait.getValue() && this.disable.getValue()) {
                        this.disable();
                     }

                     return;
                  }
               } else {
                  flag = true;
               }
            }

            boolean flag4 = false;
            BlockPos blockpos1 = Type046.method943(true).up(2);
            boolean flag3 = this.rotateMode.getValue() == BurrowModule.RotateMode.Normal;
            Type036.method762(type008, flag3, false);
            Type036.method762(type0081, flag3, false);
            Type036.method762(type0082, flag3, false);
            Type036.method762(type0083, flag3, false);
            if (!flag
               && !mc.player.isCrawling()
               && !this.method861(blockpos1)
               && !this.method861(blockpos1.add(1, 0, 0))
               && !this.method861(blockpos1.add(-1, 0, 0))
               && !this.method861(blockpos1.add(0, 0, 1))
               && !this.method861(blockpos1.add(0, 0, -1))
               && !this.method861(blockpos1.add(1, 0, -1))
               && !this.method861(blockpos1.add(-1, 0, -1))
               && !this.method861(blockpos1.add(1, 0, 1))
               && !this.method861(blockpos1.add(-1, 0, 1))) {
               mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 0.4199999868869781, mc.player.getZ(), false));
               mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 0.7531999805212017, mc.player.getZ(), false));
               mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 0.9999957640154541, mc.player.getZ(), false));
               mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 1.1661092609382138, mc.player.getZ(), false));
               this.vPcx9v7c1 = new Vec3d(mc.player.getX(), mc.player.getY() + 1.1661092609382138, mc.player.getZ());
            } else {
               flag4 = true;
               if (!this.fakeMove.getValue()) {
                  if (!this.wait.getValue() && this.disable.getValue()) {
                     this.disable();
                  }

                  return;
               }

               if (!this.method858()) {
                  return;
               }
            }

            this.field_9N3ygO.reset();
            this.cry2dN3u(j);
            if (this.rotateMode.getValue() == BurrowModule.RotateMode.Bypass) {
               if (flag4) {
                  float[] afloat = RotationManager.method343(this.vPcx9v7c1.add(0.0, mc.player.getEyeHeight(mc.player.getPose()), 0.0), mc.player.getPos());
                  Frog.ROTATION.method1562(afloat[0], afloat[1]);
               } else {
                  Frog.ROTATION.method1562(Frog.ROTATION.field_81uc, 90.0F);
               }
            }

            this.method859(blockpos, flag3);
            this.method859(type008, flag3);
            this.method859(type0081, flag3);
            this.method859(type0082, flag3);
            this.method859(type0083, flag3);
            if (this.down.getValue()) {
               this.method859(type0088, flag3);
               this.method859(type0089, flag3);
               this.method859(type00810, flag3);
               this.method859(type00811, flag3);
            }

            if (this.headFill.getValue() && flag4) {
               this.method859(type0084, flag3);
               this.method859(type0085, flag3);
               this.method859(type0086, flag3);
               this.method859(type0087, flag3);
            }

            if (this.inventorySwap.getValue()) {
               this.cry2dN3u(j);
               Type046.method947();
            } else {
               this.cry2dN3u(i);
            }

            switch (flag4 ? (BurrowModule.LagBackMode)this.moveLagMode.getValue() : (BurrowModule.LagBackMode)this.lagMode.getValue()) {
               case Smart:
                  ArrayList<BlockPos> arraylist = new ArrayList();

                  for (double d1 = mc.player.getPos().getX() - this.smartXZ.getValue(); d1 < mc.player.getPos().getX() + this.smartXZ.getValue(); d1++) {
                     for (double d2 = mc.player.getPos().getZ() - this.smartXZ.getValue(); d2 < mc.player.getPos().getZ() + this.smartXZ.getValue(); d2++) {
                        for (double d3 = mc.player.getPos().getY() - this.smartDown.getValue(); d3 < mc.player.getPos().getY() + this.smartUp.getValue(); d3++) {
                           arraylist.add(new Type008(d1, d3, d2));
                        }
                     }
                  }

                  double d4 = 0.0;
                  BlockPos blockpos2 = null;

                  for (BlockPos blockpos3 : arraylist) {
                     if (this.V8sxcw(blockpos3)
                        && !(MathHelper.sqrt((float)mc.player.squaredDistanceTo(blockpos3.toCenterPos().add(0.0, -0.5, 0.0))) < this.smartDistance.getValue())
                        && (blockpos2 == null || mc.player.squaredDistanceTo(blockpos3.toCenterPos()) < d4)) {
                        blockpos2 = blockpos3;
                        d4 = mc.player.squaredDistanceTo(blockpos3.toCenterPos());
                     }
                  }

                  if (blockpos2 != null) {
                     mc.getNetworkHandler().sendPacket(new PositionAndOnGround(blockpos2.getX() + 0.5, blockpos2.getY(), blockpos2.getZ() + 0.5, false));
                  }
                  break;
               case Invalid:
                  for (int k = 0; k < 20; k++) {
                     mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 1337.0, mc.player.getZ(), false));
                  }
                  break;
               case TrollHack:
                  mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 2.3400880035762786, mc.player.getZ(), false));
                  break;
               case ToVoid:
                  mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), -70.0, mc.player.getZ(), false));
                  break;
               case ToVoid2:
                  mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), -7.0, mc.player.getZ(), false));
                  break;
               case Normal:
                  mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 1.9, mc.player.getZ(), false));
                  break;
               case Rotation:
                  mc.getNetworkHandler().sendPacket(new LookAndOnGround(-180.0F, -90.0F, false));
                  mc.getNetworkHandler().sendPacket(new LookAndOnGround(180.0F, 90.0F, false));
                  break;
               case Fly:
                  mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 1.16610926093821, mc.player.getZ(), false));
                  mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 1.170005801788139, mc.player.getZ(), false));
                  mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 1.2426308013947485, mc.player.getZ(), false));
                  mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 2.3400880035762786, mc.player.getZ(), false));
                  mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 2.640088003576279, mc.player.getZ(), false));
                  break;
               case Glide:
                  mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 1.1001, mc.player.getZ(), false));
                  mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 1.0605, mc.player.getZ(), false));
                  mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 1.0802, mc.player.getZ(), false));
                  mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 1.1127, mc.player.getZ(), false));
            }

            if (this.disable.getValue()) {
               this.disable();
            }
         }
      }
   }

   private boolean method858() {
      double[] adouble = new double[]{1.0, 0.0, -1.0};
      ArrayList<BlockPos> arraylist = new ArrayList();
      BlockPos blockpos = mc.player.getBlockPos();

      for (double d0 : adouble) {
         for (double d1 : adouble) {
            arraylist.add(new Type008(mc.player.getX() + d0, mc.player.getY(), mc.player.getZ() + d1));
         }
      }

      for (BlockPos blockpos2 : arraylist) {
         if (this.A3b5mhqG(blockpos2) && !Type083.gyPM(blockpos2) && (!this.headFill.getValue() || !Type083.gyPM(blockpos2.up()))) {
            this.D0383(blockpos2);
            return true;
         }
      }

      ArrayList<BlockPos> arraylist1 = new ArrayList();

      for (BlockPos blockpos3 : arraylist) {
         if (!blockpos.equals(blockpos3) && this.A3b5mhqG(blockpos3) && this.V8sxcw(blockpos3)) {
            arraylist1.add(blockpos3);
         }
      }

      if (!arraylist1.isEmpty()) {
         double d3 = 10.0;
         BlockPos blockpos6 = null;

         for (BlockPos blockpos8 : arraylist1) {
            double d5 = mc.player.getPos().distanceTo(blockpos8.toCenterPos().add(0.0, -0.5, 0.0));
            if (d5 < d3 || blockpos6 == null) {
               blockpos6 = blockpos8;
               d3 = d5;
            }
         }

         this.D0383(blockpos6);
         return true;
      } else {
         for (BlockPos blockpos4 : arraylist) {
            if (!blockpos.equals(blockpos4) && this.A3b5mhqG(blockpos4)) {
               arraylist1.add(blockpos4);
            }
         }

         if (!arraylist1.isEmpty()) {
            double d2 = 10.0;
            BlockPos blockpos1 = null;

            for (BlockPos blockpos7 : arraylist1) {
               double d4 = mc.player.getPos().distanceTo(blockpos7.toCenterPos().add(0.0, -0.5, 0.0));
               if (d4 < d2 || blockpos1 == null) {
                  blockpos1 = blockpos7;
                  d2 = d4;
               }
            }

            this.D0383(blockpos1);
            return true;
         } else {
            if (!this.allowCenter.getValue()) {
               return false;
            }

            arraylist.clear();
            arraylist.add(new Type008(mc.player.getX() + 1.0, mc.player.getY(), mc.player.getZ()));
            arraylist.add(new Type008(mc.player.getX() - 1.0, mc.player.getY(), mc.player.getZ()));
            arraylist.add(new Type008(mc.player.getX(), mc.player.getY(), mc.player.getZ() - 1.0));
            arraylist.add(new Type008(mc.player.getX(), mc.player.getY(), mc.player.getZ() + 1.0));

            for (BlockPos blockpos5 : arraylist) {
               if (this.V8sxcw(blockpos5)) {
                  this.D0383(blockpos5);
                  return true;
               }
            }

            if (!this.wait.getValue() && this.disable.getValue()) {
               this.disable();
            }

            return false;
         }
      }
   }

   private void method859(BlockPos var1, boolean var2) {
      if (this.method298(var1) && !this.Je7q74.contains(var1) && this.VVEk0CmDT < this.blocksPer.getInt()) {
         this.Je7q74.add(var1);
         if (Type083.method1783()) {
            this.VVEk0CmDT++;
            Type083.aR186Z.add(var1);
            if (this.sound.getValue()) {
               mc.world.playSound(mc.player, var1, SoundEvents.BLOCK_STONE_PLACE, SoundCategory.BLOCKS, 1.0F, 0.8F);
            }

            this.method860(var1, Direction.DOWN, var2, Hand.MAIN_HAND, this.packetPlace.getValue());
         }

         Direction direction;
         if ((direction = Type083.method1763(var1)) == null) {
            return;
         }

         this.VVEk0CmDT++;
         Type083.aR186Z.add(var1);
         if (this.sound.getValue()) {
            mc.world.playSound(mc.player, var1, SoundEvents.BLOCK_STONE_PLACE, SoundCategory.BLOCKS, 1.0F, 0.8F);
         }

         this.method860(var1.offset(direction), direction.getOpposite(), var2, Hand.MAIN_HAND, this.packetPlace.getValue());
      }
   }

   public void method860(BlockPos var1, Direction var2, boolean var3, Hand var4, boolean var5) {
      Vec3d vec3d = new Vec3d(
         var1.getX() + 0.5 + var2.getVector().getX() * 0.5,
         var1.getY() + 0.5 + var2.getVector().getY() * 0.5,
         var1.getZ() + 0.5 + var2.getVector().getZ() * 0.5
      );
      if (var3) {
         float[] afloat = RotationManager.method343(this.vPcx9v7c1.add(0.0, mc.player.getEyeHeight(mc.player.getPose()), 0.0), vec3d);
         Frog.ROTATION.method1562(afloat[0], afloat[1]);
      }

      Type046.method946(var4, AntiCheatModule.INSTANCE.interactSwing.getValue());
      BlockHitResult blockhitresult = new BlockHitResult(vec3d, var2, var1, false);
      if (var5) {
         ClientModule.method1298(var2x -> new PlayerInteractBlockC2SPacket(var4, blockhitresult, var2x));
      } else {
         mc.interactionManager.interactBlock(mc.player, var4, blockhitresult);
      }

      if (var3) {
         Frog.ROTATION.method1559();
      }
   }

   private void cry2dN3u(int var1) {
      if (this.inventorySwap.getValue()) {
         Type082.fre9(var1, mc.player.getInventory().selectedSlot);
      } else {
         Type082.fre9(var1);
      }
   }

   private void D0383(BlockPos var1) {
      double d0 = var1.getX() + 0.5;
      double d1 = var1.getZ() + 0.5;
      double d2 = mc.player.getX();
      double d3 = mc.player.getZ();
      double d4 = mc.player.getY() + this.yOffset.getValue();
      double d5 = Math.abs(d2 - d0);
      double d6 = Math.abs(d3 - d1);
      double d7 = this.preCorrect.getValue();
      if (d7 > 0.0) {
         if (d5 >= d7) {
            double d8;
            if (d2 > d0) {
               double d16;
               d8 = d16 = d2 - d7;
            } else {
               double d17;
               d8 = d17 = d2 + d7;
            }

            d2 = d8;
            mc.player.networkHandler.sendPacket(new PositionAndOnGround(d2, d4, d3, false));
         }

         if (d6 >= d7) {
            double d9;
            if (d3 > d1) {
               double d24;
               d9 = d24 = d3 - d7;
            } else {
               double d25;
               d9 = d25 = d3 + d7;
            }

            d3 = d9;
            mc.player.networkHandler.sendPacket(new PositionAndOnGround(d2, d4, d3, false));
         }
      }

      d5 = Math.abs(d2 - d0);
      d6 = Math.abs(d3 - d1);
      d7 = this.moveDis.getValue();
      if (d7 > 0.0) {
         while (d5 > d7) {
            double d10;
            if (d2 > d0) {
               double d18;
               d10 = d18 = d2 - d7;
            } else {
               double d19;
               d10 = d19 = d2 + d7;
            }

            d2 = d10;
            mc.player.networkHandler.sendPacket(new PositionAndOnGround(d2, d4, d3, false));
            d5 = Math.abs(d2 - d0);
         }

         while (d6 > d7) {
            double d11;
            if (d3 > d1) {
               double d26;
               d11 = d26 = d3 - d7;
            } else {
               double d27;
               d11 = d27 = d3 + d7;
            }

            d3 = d11;
            mc.player.networkHandler.sendPacket(new PositionAndOnGround(d2, d4, d3, false));
            d6 = Math.abs(d3 - d1);
         }
      }

      if ((d7 = this.moveDis2.getValue()) > 0.0) {
         while (d5 > d7) {
            double d12;
            if (d2 > d0) {
               double d20;
               d12 = d20 = d2 - d7;
            } else {
               double d21;
               d12 = d21 = d2 + d7;
            }

            d2 = d12;
            mc.player.networkHandler.sendPacket(new PositionAndOnGround(d2, d4, d3, false));
            d5 = Math.abs(d2 - d0);
         }

         while (d6 > d7) {
            double d13;
            if (d3 > d1) {
               double d28;
               d13 = d28 = d3 - d7;
            } else {
               double d29;
               d13 = d29 = d3 + d7;
            }

            d3 = d13;
            mc.player.networkHandler.sendPacket(new PositionAndOnGround(d2, d4, d3, false));
            d6 = Math.abs(d3 - d1);
         }
      }

      if ((d7 = this.correct.getValue()) > 0.0) {
         if (d5 >= d7) {
            double d14;
            if (d2 > d0) {
               double d22;
               d14 = d22 = d2 - d7;
            } else {
               double d23;
               d14 = d23 = d2 + d7;
            }

            d2 = d14;
            mc.player.networkHandler.sendPacket(new PositionAndOnGround(d2, d4, d3, false));
         }

         if (d6 >= d7) {
            double d15;
            if (d3 > d1) {
               double d30;
               d15 = d30 = d3 - d7;
            } else {
               double d31;
               d15 = d31 = d3 + d7;
            }

            d3 = d15;
            mc.player.networkHandler.sendPacket(new PositionAndOnGround(d2, d4, d3, false));
         }
      }

      this.vPcx9v7c1 = new Vec3d(d2, d4, d3);
   }

   private boolean V8sxcw(BlockPos var1) {
      boolean flag;
      if (mc.world.isAir(var1) && mc.world.isAir(var1.up())) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private boolean method298(BlockPos var1) {
      if (this.noSelfPos.getValue() && var1.equals(Type046.method943(true))) {
         return false;
      }

      if (!Type083.method1783() && Type083.method1763(var1) == null) {
         return false;
      }

      if (!Type083.gyPM(var1)) {
         return false;
      }

      if (this.detectMining.getValue() && Frog.BREAK.method1352(var1)) {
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
            && (!(entity instanceof EndCrystalEntity) || !this.breakSetting.getValue())) {
            return true;
         }
      }

      return false;
   }

   private boolean A3b5mhqG(BlockPos var1) {
      return mc.player.getBoundingBox().intersects(new Box(var1));
   }

   private boolean method861(BlockPos var1) {
      boolean flag;
      if ((Type083.method1782(mc.player, new Box(var1)) || Type083.method54(var1) == Blocks.COBWEB) && this.A3b5mhqG(var1.down(2))) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private int method52() {
      if (this.inventorySwap.getValue()) {
         return Type082.method1731(Blocks.OBSIDIAN) == -1 && this.enderChest.getValue()
            ? Type082.method1731(Blocks.ENDER_CHEST)
            : Type082.method1731(Blocks.OBSIDIAN);
      } else {
         return Type082.method108(Blocks.OBSIDIAN) == -1 && this.enderChest.getValue()
            ? Type082.method108(Blocks.ENDER_CHEST)
            : Type082.method108(Blocks.OBSIDIAN);
      }
   }

   private enum LagBackMode {
      Smart,
      Invalid,
      TrollHack,
      ToVoid,
      ToVoid2,
      Normal,
      Rotation,
      Fly,
      Glide;
   }

   private enum RotateMode {
      Bypass,
      Normal,
      None;
   }
}
