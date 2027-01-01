package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.CommandManager;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.Enum073;
import dev.asahikawa.recovered.other.MoveEvent;
import dev.asahikawa.recovered.other.Type002;
import dev.asahikawa.recovered.other.Type008;
import dev.asahikawa.recovered.other.Type036;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type071;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import java.util.Objects;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

public class SurroundModule extends ClientModule {
   public static SurroundModule INSTANCE;
   public final EnumSetting<SurroundModule.Page> page = this.register(new EnumSetting<>("Page", SurroundModule.Page.General));
   public final NumberSetting placeDelay = this.register(new NumberSetting("PlaceDelay", 50, 0, 500, () -> this.page.is(SurroundModule.Page.General)));
   private final BooleanSetting mineDownward = this.register(new BooleanSetting("MineDownward", false, () -> this.page.is(SurroundModule.Page.General)));
   public final BooleanSetting extend = this.register(new BooleanSetting("Extend", true, () -> this.page.is(SurroundModule.Page.General))).method1830();
   public final BooleanSetting onlySelf = this.register(new BooleanSetting("OnlySelf", false, () -> {
      boolean flag;
      if (this.page.is(SurroundModule.Page.General) && this.extend.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting inAir = this.register(new BooleanSetting("InAir", true, () -> this.page.is(SurroundModule.Page.Check)));
   private final Stopwatch field_2vBA = new Stopwatch();
   private final NumberSetting blocksPer = this.register(new NumberSetting("BlocksPer", 1, 1, 8, () -> this.page.is(SurroundModule.Page.General)));
   private final BooleanSetting packetPlace = this.register(new BooleanSetting("PacketPlace", true, () -> this.page.is(SurroundModule.Page.General)));
   private final EnumSetting<Enum073> timing = this.register(new EnumSetting<>("Timing", Enum073.All, () -> this.page.is(SurroundModule.Page.General)));
   private final BooleanSetting breakSetting = this.register(new BooleanSetting("Break", true, () -> this.page.is(SurroundModule.Page.General)).method1830());
   private final BooleanSetting eatingPause = this.register(new BooleanSetting("EatingPause", true, () -> {
      boolean flag;
      if (this.page.is(SurroundModule.Page.General) && this.breakSetting.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting center = this.register(new BooleanSetting("Center", true, () -> this.page.is(SurroundModule.Page.General)));
   private final BooleanSetting inventorySwap = this.register(new BooleanSetting("InventorySwap", true, () -> this.page.is(SurroundModule.Page.General)));
   private final BooleanSetting enderChest = this.register(new BooleanSetting("EnderChest", true, () -> this.page.is(SurroundModule.Page.General)));
   private final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", true, () -> {
      boolean flag;
      if (this.page.getValue() == SurroundModule.Page.Rotate) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting yawStep = this.register(new BooleanSetting("YawStep", false, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.page.getValue() == SurroundModule.Page.Rotate) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method1830());
   private final BooleanSetting fallFlying = this.register(new BooleanSetting("FallFlying", true, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.yawStep.Fuhpk() && this.page.getValue() == SurroundModule.Page.Rotate) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting steps = this.register(new NumberSetting("Steps", 0.05, 0.0, 1.0, 0.01, () -> {
      boolean flag;
      if (this.page.getValue() == SurroundModule.Page.Rotate && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting onlyLooking = this.register(new BooleanSetting("OnlyLooking", true, () -> {
      boolean flag;
      if (this.page.getValue() == SurroundModule.Page.Rotate && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method1830());
   private final NumberSetting fov = this.register(new NumberSetting("Fov", 20.0, 0.0, 360.0, 0.1, () -> {
      boolean flag;
      if (this.onlyLooking.Fuhpk() && this.page.getValue() == SurroundModule.Page.Rotate && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting priority = this.register(new NumberSetting("Priority", 10, 0, 100, () -> {
      boolean flag;
      if (this.page.getValue() == SurroundModule.Page.Rotate && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting detectMining = this.register(new BooleanSetting("DetectMining", false, () -> this.page.is(SurroundModule.Page.Check)));
   private final BooleanSetting usingPause = this.register(new BooleanSetting("UsingPause", true, () -> this.page.is(SurroundModule.Page.Check)));
   private final BooleanSetting moveDisable = this.register(new BooleanSetting("MoveDisable", true, () -> this.page.is(SurroundModule.Page.Check)));
   private final BooleanSetting jumpDisable = this.register(new BooleanSetting("JumpDisable", true, () -> this.page.is(SurroundModule.Page.Check)));
   public Vec3d field_823S7 = null;
   double field_53jBr3v7y = 0.0;
   double NtSAm7j8G = 0.0;
   double LRbBjW3Ne = 0.0;
   int field_0ETg = 0;
   private boolean UNp1MCDG1 = true;

   public SurroundModule() {
      super("Surround", "Surrounds you with Obsidian", ClientModule.Category.Combat);
      this.setLocalizedName("围脚");
      INSTANCE = this;
   }

   public static boolean method907(BlockPos var0) {
      return mc.player.getBoundingBox().intersects(new Box(var0));
   }

   public static boolean method908(BlockPos var0) {
      for (AbstractClientPlayerEntity abstractclientplayerentity : Frog.THREAD.method230()) {
         if (abstractclientplayerentity.getBoundingBox().intersects(new Box(var0))) {
            return true;
         }
      }

      return false;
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

   @EventHandler
   public void method22(Type002 var1) {
      if (this.field_823S7 != null && this.rotate.getValue() && this.method27()) {
         var1.method7(this.field_823S7, this.steps.getFloat(), this.priority.getFloat());
      }
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!isClientUnavailable()) {
         if (!this.inventorySwap.getValue() || Type046.IJOI2()) {
            if ((!this.timing.is(Enum073.Pre) || !var1.method180()) && (!this.timing.is(Enum073.Post) || !var1.method181())) {
               if (this.field_2vBA.passedMillis((long)this.placeDelay.getValue())) {
                  this.field_823S7 = null;
                  this.field_0ETg = 0;
                  if (!Type071.method1546() && !mc.options.jumpKey.isPressed()) {
                     this.field_53jBr3v7y = mc.player.getX();
                     this.NtSAm7j8G = mc.player.getY();
                     this.LRbBjW3Ne = mc.player.getZ();
                  }

                  double d0 = MathHelper.sqrt((float)mc.player.squaredDistanceTo(this.field_53jBr3v7y, this.NtSAm7j8G, this.LRbBjW3Ne));
                  if (this.method52() == -1) {
                     CommandManager.method1539("§4No block found", this.hashCode() - 1);
                     this.disable();
                  } else if ((!this.moveDisable.getValue() || !(d0 > 1.0)) && (!this.jumpDisable.getValue() || !mc.player.input.jumping)) {
                     if (!BlinkModule.INSTANCE.isEnabled() || !BlinkModule.INSTANCE.pauseModule.getValue()) {
                        if (!this.usingPause.getValue() || !mc.player.isUsingItem()) {
                           if (this.inAir.getValue() || mc.player.isOnGround()) {
                              this.method912(new Type008(mc.player.getX(), mc.player.getY(), mc.player.getZ()));
                              this.method912(new Type008(mc.player.getX(), mc.player.getY() + 0.8, mc.player.getZ()));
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

   public void method912(BlockPos var1) {
      for (Direction direction : Direction.values()) {
         if (direction != Direction.UP) {
            BlockPos blockpos = var1.offset(direction);
            if (Type083.method1763(blockpos) != null) {
               this.method906(blockpos);
            } else if (Type083.gyPM(blockpos)) {
               this.method906(this.method913(blockpos));
            }

            if ((method907(blockpos) || !this.onlySelf.getValue() && method908(blockpos)) && this.extend.getValue()) {
               for (Direction direction1 : Direction.values()) {
                  if (direction1 != Direction.UP) {
                     BlockPos blockpos1 = blockpos.offset(direction1);
                     if (method907(blockpos1) || !this.onlySelf.getValue() && method908(blockpos1)) {
                        for (Direction direction2 : Direction.values()) {
                           if (direction2 != Direction.UP) {
                              SurroundModule surroundmodule3;
                              BlockPos blockpos3;
                              label110: {
                                 this.method906(blockpos1);
                                 BlockPos blockpos2 = blockpos1.offset(direction2);
                                 SurroundModule surroundmodule1;
                                 if (Type083.method1763(blockpos2) == null) {
                                    SurroundModule surroundmodule = this;
                                    if (Type083.gyPM(blockpos2)) {
                                       SurroundModule surroundmodule2 = surroundmodule;
                                       blockpos3 = this.method913(blockpos2);
                                       surroundmodule3 = surroundmodule2;
                                       break label110;
                                    }

                                    surroundmodule1 = surroundmodule;
                                 } else {
                                    surroundmodule1 = this;
                                 }

                                 blockpos3 = blockpos2;
                                 surroundmodule3 = surroundmodule1;
                              }

                              surroundmodule3.method906(blockpos3);
                           }
                        }
                     }

                     SurroundModule surroundmodule7;
                     BlockPos blockpos4;
                     label103: {
                        SurroundModule surroundmodule5;
                        if (Type083.method1763(blockpos1) == null) {
                           SurroundModule surroundmodule4 = this;
                           if (Type083.gyPM(blockpos1)) {
                              SurroundModule surroundmodule6 = surroundmodule4;
                              blockpos4 = this.method913(blockpos1);
                              surroundmodule7 = surroundmodule6;
                              break label103;
                           }

                           surroundmodule5 = surroundmodule4;
                        } else {
                           surroundmodule5 = this;
                        }

                        blockpos4 = blockpos1;
                        surroundmodule7 = surroundmodule5;
                     }

                     surroundmodule7.method906(blockpos4);
                  }
               }
            }
         }
      }
   }

   @Override
   public void onEnable() {
      if (!isClientUnavailable()) {
         this.field_53jBr3v7y = mc.player.getX();
         this.NtSAm7j8G = mc.player.getY();
         this.LRbBjW3Ne = mc.player.getZ();
         this.UNp1MCDG1 = true;
      } else {
         if (this.moveDisable.getValue() || this.jumpDisable.getValue()) {
            this.disable();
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
            if (this.UNp1MCDG1 && (mc.player.isOnGround() || Type071.method1546())) {
               var1.method412(0.0);
               var1.method414(0.0);
               this.UNp1MCDG1 = false;
            }
         } else if (this.UNp1MCDG1) {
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

   private void method906(BlockPos var1) {
      if (var1 != null) {
         if (!this.detectMining.getValue() || !Frog.BREAK.method1352(var1)) {
            if (this.field_0ETg < this.blocksPer.getValue()) {
               BlockPos blockpos = Type046.method943(true);
               if (!this.mineDownward.getValue()
                  || !Objects.equals(PacketMineModule.method94(), blockpos.down())
                  || !Objects.equals(PacketMineModule.method94(), var1)) {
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

                              this.field_2vBA.reset();
                              if (this.inventorySwap.getValue()) {
                                 this.cry2dN3u(i);
                                 Type046.method947();
                              } else {
                                 this.cry2dN3u(j);
                              }

                              if (this.rotate.getValue() && !this.method27()) {
                                 Frog.ROTATION.method1559();
                              }

                              this.field_0ETg++;
                           }
                        }
                     }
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

      this.field_823S7 = var1;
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
      Check;
   }
}
