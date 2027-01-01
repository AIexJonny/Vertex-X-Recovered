package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.BreakManager;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.KeybindSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.Enum073;
import dev.asahikawa.recovered.other.MoveEvent;
import dev.asahikawa.recovered.other.Type002;
import dev.asahikawa.recovered.other.Type036;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type071;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

public class SelfTrapModule extends ClientModule {
   public static SelfTrapModule INSTANCE;
   private final EnumSetting<SelfTrapModule.Page> page = this.register(new EnumSetting<>("Page", SelfTrapModule.Page.General));
   private final BooleanSetting godMode = this.register(new BooleanSetting("GodMode", true, () -> this.page.is(SelfTrapModule.Page.GodMode)));
   private final NumberSetting breakTime = this.register(new NumberSetting("BreakTime", 2.0, 0.0, 3.0, () -> this.page.is(SelfTrapModule.Page.GodMode)));
   private final BooleanSetting failedSkip = this.register(new BooleanSetting("FailedSkip", true, () -> this.page.is(SelfTrapModule.Page.GodMode)));
   private final NumberSetting placeDelay = this.register(new NumberSetting("PlaceDelay", 50, 0, 500, () -> this.page.is(SelfTrapModule.Page.General)));
   private final BooleanSetting mineDownward = this.register(new BooleanSetting("MineDownward", false, () -> this.page.is(SelfTrapModule.Page.General)));
   private final BooleanSetting extend = this.register(new BooleanSetting("Extend", true, () -> this.page.is(SelfTrapModule.Page.General)));
   private final Stopwatch field_7A5nH = new Stopwatch();
   private final NumberSetting blocksPer = this.register(new NumberSetting("BlocksPer", 1, 1, 8, () -> this.page.is(SelfTrapModule.Page.General)));
   private final EnumSetting<Enum073> timing = this.register(new EnumSetting<>("Timing", Enum073.All, () -> this.page.is(SelfTrapModule.Page.General)));
   private final BooleanSetting packetPlace = this.register(new BooleanSetting("PacketPlace", true, () -> this.page.is(SelfTrapModule.Page.General)));
   private final BooleanSetting breakSetting = this.register(new BooleanSetting("Break", true, () -> this.page.is(SelfTrapModule.Page.General)).method1830());
   private final BooleanSetting eatingPause = this.register(new BooleanSetting("EatingPause", true, () -> {
      boolean flag;
      if (this.page.is(SelfTrapModule.Page.General) && this.breakSetting.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting center = this.register(new BooleanSetting("Center", true, () -> this.page.is(SelfTrapModule.Page.General)));
   private final BooleanSetting inventorySwap = this.register(new BooleanSetting("InventorySwap", true, () -> this.page.is(SelfTrapModule.Page.General)));
   private final BooleanSetting enderChest = this.register(new BooleanSetting("EnderChest", true, () -> this.page.is(SelfTrapModule.Page.General)));
   private final BooleanSetting head = this.register(new BooleanSetting("Head", true, () -> this.page.is(SelfTrapModule.Page.General)));
   private final BooleanSetting feet = this.register(new BooleanSetting("Feet", true, () -> this.page.is(SelfTrapModule.Page.General)));
   private final BooleanSetting chest = this.register(new BooleanSetting("Chest", true, () -> this.page.is(SelfTrapModule.Page.General)));
   private final KeybindSetting headKey = this.register(new KeybindSetting("HeadKey", -1, () -> this.page.is(SelfTrapModule.Page.General)));
   private final BooleanSetting inAir = this.register(new BooleanSetting("InAir", true, () -> this.page.is(SelfTrapModule.Page.Check)));
   private final BooleanSetting detectMining = this.register(new BooleanSetting("DetectMining", false, () -> this.page.is(SelfTrapModule.Page.Check)));
   private final BooleanSetting usingPause = this.register(new BooleanSetting("UsingPause", true, () -> this.page.is(SelfTrapModule.Page.Check)));
   private final BooleanSetting noBlockDisable = this.register(new BooleanSetting("NoBlockDisable", true, () -> this.page.is(SelfTrapModule.Page.Check)));
   private final BooleanSetting moveDisable = this.register(new BooleanSetting("MoveDisable", true, () -> this.page.is(SelfTrapModule.Page.Check)));
   private final BooleanSetting jumpDisable = this.register(new BooleanSetting("JumpDisable", true, () -> this.page.is(SelfTrapModule.Page.Check)));
   private final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", true, () -> {
      boolean flag;
      if (this.page.getValue() == SelfTrapModule.Page.Rotate) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting yawStep = this.register(new BooleanSetting("YawStep", false, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.page.getValue() == SelfTrapModule.Page.Rotate) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method1830());
   private final BooleanSetting fallFlying = this.register(new BooleanSetting("FallFlying", true, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.yawStep.Fuhpk() && this.page.getValue() == SelfTrapModule.Page.Rotate) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting steps = this.register(new NumberSetting("Steps", 0.05, 0.0, 1.0, 0.01, () -> {
      boolean flag;
      if (this.page.getValue() == SelfTrapModule.Page.Rotate && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting onlyLooking = this.register(new BooleanSetting("OnlyLooking", true, () -> {
      boolean flag;
      if (this.page.getValue() == SelfTrapModule.Page.Rotate && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method1830());
   private final NumberSetting fov = this.register(new NumberSetting("Fov", 20.0, 0.0, 360.0, 0.1, () -> {
      boolean flag;
      if (this.onlyLooking.Fuhpk() && this.page.getValue() == SelfTrapModule.Page.Rotate && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting priority = this.register(new NumberSetting("Priority", 10, 0, 100, () -> {
      boolean flag;
      if (this.page.getValue() == SelfTrapModule.Page.Rotate && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public Vec3d mwNh = null;
   double AmqgB70 = 0.0;
   double field_5s8A45 = 0.0;
   double s3g4f3 = 0.0;
   int hC8jXEoo = 0;
   private boolean jvlg7kw = true;
   public static final List<BlockPos> n7euo = new ArrayList<>();

   public SelfTrapModule() {
      super("SelfTrap", ClientModule.Category.Combat);
      this.setLocalizedName("自我困住");
      INSTANCE = this;
      Frog.EVENT_BUS.subscribe(new SelfTrapModule.SelfTrapTick());
   }

   public static boolean method907(BlockPos var0) {
      return mc.player.getBoundingBox().intersects(new Box(var0));
   }

   public static Vec2f method909(Vec3d var0, Vec3d var1) {
      Vec3d vec3d = var1.subtract(var0);
      return method910(vec3d);
   }

   private static Vec2f method910(Vec3d var0) {
      double d0 = var0.x;
      double d1 = var0.z;
      double d2 = Math.hypot(d0, d1);
      d1 = var0.z;
      double d3 = var0.x;
      double d4 = method911(Math.toDegrees(Math.atan2(d1, d3)) - 90.0);
      double d5 = method911(Math.toDegrees(-Math.atan2(var0.y, d2)));
      return new Vec2f((float)d4, (float)d5);
   }

   @EventHandler
   public void method22(Type002 var1) {
      if (this.mwNh != null && this.rotate.getValue() && this.method27()) {
         var1.method7(this.mwNh, this.steps.getFloat(), this.priority.getFloat());
      }
   }

   private static double method911(double var0) {
      double d0 = var0;
      d0 %= 360.0;
      if (d0 >= 180.0) {
         d0 -= 360.0;
      }

      if (d0 < -180.0) {
         d0 += 360.0;
      }

      return d0;
   }

   @Override
   public void onEnable() {
      if (!isClientUnavailable()) {
         this.AmqgB70 = mc.player.getX();
         this.field_5s8A45 = mc.player.getY();
         this.s3g4f3 = mc.player.getZ();
         this.jvlg7kw = true;
      } else {
         if (this.moveDisable.getValue() || this.jumpDisable.getValue()) {
            this.disable();
         }
      }
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!isClientUnavailable()) {
         if (!this.inventorySwap.getValue() || Type046.IJOI2()) {
            if ((!this.timing.is(Enum073.Pre) || !var1.method180()) && (!this.timing.is(Enum073.Post) || !var1.method181())) {
               if (this.field_7A5nH.passedMillis((long)this.placeDelay.getValue())) {
                  this.mwNh = null;
                  this.hC8jXEoo = 0;
                  if (!Type071.method1546() && !mc.options.jumpKey.isPressed()) {
                     this.AmqgB70 = mc.player.getX();
                     this.field_5s8A45 = mc.player.getY();
                     this.s3g4f3 = mc.player.getZ();
                  }

                  BlockPos blockpos = Type046.method943(true);
                  double d0 = MathHelper.sqrt((float)mc.player.squaredDistanceTo(this.AmqgB70, this.field_5s8A45, this.s3g4f3));
                  if (this.method52() == -1) {
                     if (this.noBlockDisable.getValue()) {
                        this.disable();
                     }
                  } else if ((!this.moveDisable.getValue() || !(d0 > 1.0)) && (!this.jumpDisable.getValue() || !mc.player.input.jumping)) {
                     if (!BlinkModule.INSTANCE.isEnabled() || !BlinkModule.INSTANCE.pauseModule.getValue()) {
                        if (!this.usingPause.getValue() || !mc.player.isUsingItem()) {
                           if (this.inAir.getValue() || mc.player.isOnGround()) {
                              if (this.head.getValue()) {
                                 Block block = Type083.method54(blockpos.up());
                                 if (block != Blocks.OBSIDIAN && block != Blocks.BEDROCK) {
                                    this.method906(blockpos.up(2));
                                 } else {
                                    this.method1051(blockpos.up(2));
                                 }
                              }

                              if (this.feet.getValue()) {
                                 this.method912(blockpos);
                              }

                              if (this.chest.getValue()) {
                                 this.method912(blockpos.up());
                              }

                              n7euo.clear();
                           }
                        }
                     }
                  } else {
                     this.disable();
                  }
               }
            }
         }
      }
   }

   @EventHandler
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      if (!isClientUnavailable() && this.moveDisable.getValue()) {
         if (var1.getPacket() instanceof PlayerPositionLookS2CPacket playerpositionlooks2cpacket) {
            this.AmqgB70 = playerpositionlooks2cpacket.getX();
            this.field_5s8A45 = playerpositionlooks2cpacket.getY();
            this.s3g4f3 = playerpositionlooks2cpacket.getZ();
         }
      }
   }

   private boolean method27() {
      if (this.fallFlying.getValue() || !mc.player.isFallFlying() && (!ElytraFlyModule.INSTANCE.isEnabled() || !ElytraFlyModule.INSTANCE.method1518())) {
         boolean flag;
         if (this.yawStep.getValue() && !VelocityModule.INSTANCE.c1gbd7Qj()) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      } else {
         return false;
      }
   }

   @EventHandler(priority = -1)
   public void onMove(MoveEvent var1) {
      if (!isClientUnavailable() && this.center.getValue() && !mc.player.isFallFlying()) {
         BlockPos blockpos = Type046.method943(true);
         if (mc.player.getX() - blockpos.getX() - 0.5 <= 0.2
            && mc.player.getX() - blockpos.getX() - 0.5 >= -0.2
            && mc.player.getZ() - blockpos.getZ() - 0.5 <= 0.2
            && mc.player.getZ() - 0.5 - blockpos.getZ() >= -0.2) {
            if (this.jvlg7kw && (mc.player.isOnGround() || Type071.method1546())) {
               var1.method412(0.0);
               var1.method414(0.0);
               this.jvlg7kw = false;
            }
         } else if (this.jvlg7kw) {
            Vec3d vec3d = Type046.method943(true).toCenterPos();
            float f = method909(mc.player.getPos(), vec3d).x;
            float f1 = f / 180.0F * (float) Math.PI;
            double d0 = mc.player.getPos().distanceTo(new Vec3d(vec3d.x, mc.player.getY(), vec3d.z));
            double d1 = Math.min(0.2873, d0);
            double d2 = -((float)Math.sin(f1)) * d1;
            double d3 = (float)Math.cos(f1) * d1;
            var1.method412(d2);
            var1.method414(d3);
         }
      }
   }

   private void method912(BlockPos var1) {
      for (Direction direction : Direction.values()) {
         if (direction != Direction.UP) {
            BlockPos blockpos = var1.offset(direction);
            if (this.godMode.getValue()) {
               for (BreakManager.BreakData breakmanager$breakdata : Frog.BREAK.v9no.values()) {
                  if (breakmanager$breakdata.method508() != null
                     && (!this.failedSkip.getValue() || !breakmanager$breakdata.field_7f8U0v6)
                     && breakmanager$breakdata.hv6U6p.equals(blockpos)) {
                     if (breakmanager$breakdata.Zq6q.elapsedMillis() >= this.breakTime.getValue() * 1000.0) {
                        n7euo.add(blockpos);
                     }
                     break;
                  }
               }
            }

            if (Type083.method1763(blockpos) != null) {
               this.method906(blockpos);
            } else if (Type083.gyPM(blockpos)) {
               this.method906(this.method913(blockpos));
            }

            if (method907(blockpos) && this.extend.getValue()) {
               for (Direction direction1 : Direction.values()) {
                  if (direction1 != Direction.UP) {
                     BlockPos blockpos1 = blockpos.offset(direction1);
                     if (this.godMode.getValue()) {
                        for (BreakManager.BreakData breakmanager$breakdata1 : Frog.BREAK.v9no.values()) {
                           if (breakmanager$breakdata1.method508() != null
                              && (!this.failedSkip.getValue() || !breakmanager$breakdata1.field_7f8U0v6)
                              && breakmanager$breakdata1.hv6U6p.equals(blockpos1)) {
                              if (breakmanager$breakdata1.Zq6q.elapsedMillis() >= this.breakTime.getValue() * 1000.0) {
                                 n7euo.add(blockpos1);
                              }
                              break;
                           }
                        }
                     }

                     if (method907(blockpos1)) {
                        for (Direction direction2 : Direction.values()) {
                           if (direction2 != Direction.UP) {
                              this.method906(blockpos1);
                              BlockPos blockpos2 = blockpos1.offset(direction2);
                              this.method906(Type083.method1763(blockpos2) == null && Type083.gyPM(blockpos2) ? this.method913(blockpos2) : blockpos2);
                           }
                        }
                     }

                     this.method906(Type083.method1763(blockpos1) == null && Type083.gyPM(blockpos1) ? this.method913(blockpos1) : blockpos1);
                  }
               }
            }
         }
      }
   }

   private boolean method28(Vec3d var1) {
      if (!this.method27()) {
         Frog.ROTATION.method1560(var1);
         return true;
      }

      this.mwNh = var1;
      if (Frog.ROTATION.method1565(var1, this.fov.getFloat())) {
         return true;
      }

      boolean flag;
      if (!this.onlyLooking.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private void method1051(BlockPos var1) {
      if (var1 != null) {
         if (!this.detectMining.getValue() || !Frog.BREAK.method1352(var1)) {
            int i = this.method52();
            if (i != -1) {
               Direction direction = Direction.DOWN;
               Vec3d vec3d = new Vec3d(
                  var1.getX() + 0.5 + direction.getVector().getX() * 0.5,
                  var1.getY() + 0.5 + direction.getVector().getY() * 0.5,
                  var1.getZ() + 0.5 + direction.getVector().getZ() * 0.5
               );
               if (Type083.method1745(var1, true) && n7euo.contains(var1)) {
                  if (!this.rotate.getValue() || this.method28(vec3d)) {
                     if (this.breakSetting.getValue()) {
                        Type036.method762(var1, this.rotate.getValue(), this.eatingPause.getValue());
                     } else if (Type083.method1748(var1, false)) {
                        return;
                     }

                     int j = mc.player.getInventory().selectedSlot;
                     this.cry2dN3u(i);
                     Type083.aR186Z.add(var1);
                     if (Type083.method1783()) {
                        Type083.method1760(var1, false, Hand.MAIN_HAND, this.packetPlace.getValue());
                     } else {
                        Type083.method860(var1.offset(direction), direction.getOpposite(), false, Hand.MAIN_HAND, this.packetPlace.getValue());
                     }

                     if (this.inventorySwap.getValue()) {
                        this.cry2dN3u(i);
                        Type046.method947();
                     } else {
                        this.cry2dN3u(j);
                     }

                     if (this.rotate.getValue() && !this.method27()) {
                        Frog.ROTATION.method1559();
                     }

                     this.hC8jXEoo++;
                     this.field_7A5nH.reset();
                  }
               }
            }
         }
      }
   }

   private void method906(BlockPos var1) {
      if (var1 != null) {
         if (!this.detectMining.getValue() || !Frog.BREAK.method1352(var1)) {
            BlockPos blockpos = Type046.method943(true);
            if (!this.mineDownward.getValue()
               || !Objects.equals(PacketMineModule.method94(), blockpos.down())
               || !Objects.equals(PacketMineModule.method94(), var1)) {
               if (this.hC8jXEoo < this.blocksPer.getValue()) {
                  int i = this.method52();
                  if (i != -1) {
                     Direction direction = Type083.method1763(var1);
                     if (direction != null) {
                        Vec3d vec3d = new Vec3d(
                           var1.getX() + 0.5 + direction.getVector().getX() * 0.5,
                           var1.getY() + 0.5 + direction.getVector().getY() * 0.5,
                           var1.getZ() + 0.5 + direction.getVector().getZ() * 0.5
                        );
                        if (Type083.method1744(var1, 6.0, true)) {
                           if (!this.rotate.getValue() || this.method28(vec3d)) {
                              if (this.breakSetting.getValue()) {
                                 Type036.method762(var1, this.rotate.getValue(), this.eatingPause.getValue());
                              } else if (Type083.method1748(var1, false)) {
                                 return;
                              }

                              int j = mc.player.getInventory().selectedSlot;
                              this.cry2dN3u(i);
                              Type083.aR186Z.add(var1);
                              if (Type083.method1783()) {
                                 Type083.method1760(var1, false, Hand.MAIN_HAND, this.packetPlace.getValue());
                              } else {
                                 Type083.method860(var1.offset(direction), direction.getOpposite(), false, Hand.MAIN_HAND, this.packetPlace.getValue());
                              }

                              this.field_7A5nH.reset();
                              if (this.inventorySwap.getValue()) {
                                 this.cry2dN3u(i);
                                 Type046.method947();
                              } else {
                                 this.cry2dN3u(j);
                              }

                              if (this.rotate.getValue() && !this.method27()) {
                                 Frog.ROTATION.method1559();
                              }

                              this.hC8jXEoo++;
                           }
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

   public BlockPos method913(BlockPos var1) {
      for (Direction direction : Direction.values()) {
         if ((!this.detectMining.getValue() || !Frog.BREAK.method1352(var1.offset(direction)))
            && Type083.method1769(var1.offset(direction), direction.getOpposite())
            && Type083.method298(var1.offset(direction))) {
            return var1.offset(direction);
         }
      }

      return null;
   }

   public enum Page {
      General,
      Rotate,
      Check,
      GodMode;
   }

   public class SelfTrapTick {
      boolean p9VeRVyh1 = false;

      @EventHandler
      public void onClientTick(ClientTickEvent var1) {
         if (!ClientModule.isClientUnavailable()) {
            if ((!SelfTrapModule.this.timing.is(Enum073.Pre) || !var1.method180()) && (!SelfTrapModule.this.timing.is(Enum073.Post) || !var1.method181())) {
               if (!SelfTrapModule.this.headKey.method1797()) {
                  this.p9VeRVyh1 = false;
               } else if (!this.p9VeRVyh1) {
                  this.p9VeRVyh1 = true;
                  SelfTrapModule.this.mwNh = null;
                  SelfTrapModule.this.hC8jXEoo = 0;
                  BlockPos blockpos = Type046.method943(true);
                  if (SelfTrapModule.this.method52() != -1) {
                     if (SelfTrapModule.this.inAir.getValue() || ClientAccess.mc.player.isOnGround()) {
                        Block block = Type083.method54(blockpos.up());
                        if (block != Blocks.OBSIDIAN && block != Blocks.BEDROCK) {
                           SelfTrapModule.this.method906(blockpos.up(2));
                        } else {
                           SelfTrapModule.this.method1051(blockpos.up(2));
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
