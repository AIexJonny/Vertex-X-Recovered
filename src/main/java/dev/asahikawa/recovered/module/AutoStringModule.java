package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.Type036;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class AutoStringModule extends ClientModule {
   public static AutoStringModule INSTANCE;
   public final NumberSetting speed = this.register(new NumberSetting("Speed", 1, 1, 10)).method334("How many strings can be placed per tick.");
   public final NumberSetting delay = this.register(new NumberSetting("Delay", 100, 0, 1000)).suffix("ms").method334("Delay between each placement cycle.");
   public final NumberSetting count = this.register(new NumberSetting("Count", 1, 1, 8)).method334("How many strings to keep around the target.");
   public final NumberSetting targetRange = this.register(new NumberSetting("TargetRange", 8.0, 1.0, 12.0, 0.1))
      .suffix("m")
      .method334("Range used to search for enemies.");
   public final NumberSetting maxPlayers = this.register(new NumberSetting("MaxPlayers", 1, 0, 10))
      .method334("Stops placing when more non-friend players are nearby.");
   public final EnumSetting<AutoStringModule.Position> position = this.register(new EnumSetting<>("Position", AutoStringModule.Position.Feet))
      .method334("Where to place the string.");
   public final EnumSetting<AutoStringModule.When> when = this.register(new EnumSetting<>("When", AutoStringModule.When.Always))
      .method334("When the target should get a string.");
   public final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", true)).method334("Rotates before placing.");
   public final BooleanSetting inventorySwap = this.register(new BooleanSetting("InventorySwap", true)).method334("Uses strings from your inventory.");
   public final BooleanSetting usingPause = this.register(new BooleanSetting("UsingPause", true)).method334("Pauses while you are eating or using an item.");
   private final Stopwatch field_57C06s2N = new Stopwatch();
   private int field_7f9KKUQC;

   public AutoStringModule() {
      super("AutoString", "Places string under your enemies.", ClientModule.Category.Combat);
      this.setLocalizedName("自动放线");
      INSTANCE = this;
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (var1.method180() && !isClientUnavailable()) {
         if (!this.usingPause.getValue() || !mc.player.isUsingItem()) {
            if (!this.inventorySwap.getValue() || Type046.IJOI2()) {
               if (this.field_57C06s2N.passedMillis(this.delay.getInt())) {
                  this.field_7f9KKUQC = 0;
                  List<PlayerEntity> list = Type036.method761(this.targetRange.getValue());
                  if (list.size() <= this.maxPlayers.getInt()) {
                     for (PlayerEntity playerentity : list) {
                        if (playerentity != mc.player && !Frog.FRIEND.method1585(playerentity)) {
                           if (this.field_7f9KKUQC >= this.speed.getInt()) {
                              break;
                           }

                           if (this.method1378(playerentity)) {
                              int i = this.method1380(playerentity);
                              if (i < this.count.getInt()) {
                                 int j = 0;

                                 for (BlockPos blockpos : this.method1379(playerentity)) {
                                    if (i + j >= this.count.getInt() || this.field_7f9KKUQC >= this.speed.getInt()) {
                                       break;
                                    }

                                    if (this.method298(blockpos) && this.method1381(blockpos)) {
                                       j++;
                                       this.field_7f9KKUQC++;
                                       this.field_57C06s2N.reset();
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
      }
   }

   private boolean method1378(PlayerEntity var1) {
      double d0 = var1.getX() - var1.prevX;
      double d1 = var1.getZ() - var1.prevZ;
      double d2 = Math.sqrt(d0 * d0 + d1 * d1);

      return switch ((AutoStringModule.When)this.when.getValue()) {
         case Always -> true;
         case Moving -> {
            if (d2 > 0.003) {
               yield true;
            } else {
               yield false;
            }
         }
         case Standing -> {
            if (d2 <= 0.003) {
               yield true;
            } else {
               yield false;
            }
         }
         case Sneaking -> var1.isSneaking();
         case InAir -> {
            if (!var1.isOnGround()) {
               yield true;
            } else {
               yield false;
            }
         }
         case OnGround -> var1.isOnGround();
      };
   }

   private List<BlockPos> method1379(PlayerEntity var1) {
      BlockPos blockpos = var1.getBlockPos();
      BlockPos blockpos1 = blockpos.up();
      ArrayList arraylist = new ArrayList();
      boolean flag2;
      if (this.position.getValue() != AutoStringModule.Position.Feet && this.position.getValue() != AutoStringModule.Position.Both) {
         flag2 = false;
      } else {
         flag2 = true;
      }

      boolean flag = flag2;
      boolean flag3;
      if (this.position.getValue() != AutoStringModule.Position.Head && this.position.getValue() != AutoStringModule.Position.Both) {
         flag3 = false;
      } else {
         flag3 = true;
      }

      boolean flag1 = flag3;
      if (flag) {
         arraylist.add(blockpos);
      }

      if (flag1) {
         arraylist.add(blockpos1);
      }

      if (flag) {
         arraylist.add(blockpos.north());
         arraylist.add(blockpos.south());
         arraylist.add(blockpos.east());
         arraylist.add(blockpos.west());
      }

      if (flag1) {
         arraylist.add(blockpos1.north());
         arraylist.add(blockpos1.south());
         arraylist.add(blockpos1.east());
         arraylist.add(blockpos1.west());
      }

      return arraylist;
   }

   private int method1380(PlayerEntity var1) {
      BlockPos blockpos = var1.getBlockPos();
      int i = 0;
      if ((this.position.getValue() == AutoStringModule.Position.Feet || this.position.getValue() == AutoStringModule.Position.Both)
         && mc.world.getBlockState(blockpos).isOf(Blocks.TRIPWIRE)) {
         i++;
      }

      if ((this.position.getValue() == AutoStringModule.Position.Head || this.position.getValue() == AutoStringModule.Position.Both)
         && mc.world.getBlockState(blockpos.up()).isOf(Blocks.TRIPWIRE)) {
         i++;
      }

      return i;
   }

   private boolean method298(BlockPos var1) {
      if (var1.getY() >= 320 || mc.world.getBlockState(var1).isOf(Blocks.TRIPWIRE)) {
         return false;
      }

      if (!Type083.gyPM(var1)) {
         return false;
      }

      boolean flag;
      if (mc.player.getEyePos().squaredDistanceTo(var1.toCenterPos()) <= 20.25) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private boolean method1381(BlockPos var1) {
      int i = this.method1384();
      if (i == -1) {
         return false;
      }

      int j = mc.player.getInventory().selectedSlot;
      byte b1 = this.rotate.getValue() ? (byte)1 : (byte)0;
      int k = i;
      byte b0 = b1;
      BlockPos blockpos = var1;
      if (!this.method1382(blockpos, (long)b0 << 32 | k & 4294967295L)) {
         return false;
      }

      Type083.aR186Z.add(var1);
      if (this.inventorySwap.getValue()) {
         this.cry2dN3u(i);
         Type046.method947();
      } else {
         this.cry2dN3u(j);
      }

      return true;
   }

   private boolean method1382(BlockPos var1, long var2) {
      int j1 = (int)(var2 >> 32);
      int var3 = (int)var2;
      int i1 = j1;
      Direction direction = Type083.method1763(var1);
      if (direction == null) {
         if (Type083.method1783()) {
            int j = var3;
            int i = i1;
            Direction direction1 = Direction.DOWN;
            BlockPos blockpos = var1;
            return this.method1383(blockpos, direction1, (long)i << 32 | j & 4294967295L);
         } else {
            return false;
         }
      } else {
         BlockPos blockpos2 = var1.offset(direction);
         Direction direction3 = direction.getOpposite();
         int l = var3;
         int k = i1;
         Direction direction2 = direction3;
         BlockPos blockpos1 = blockpos2;
         return this.method1383(blockpos1, direction2, (long)k << 32 | l & 4294967295L);
      }
   }

   private boolean method1383(BlockPos var1, Direction var2, long var3) {
      int j = (int)(var3 >> 32);
      int var4 = (int)var3;
      int i = j;
      Vec3d vec3d = new Vec3d(
         var1.getX() + 0.5 + var2.getVector().getX() * 0.5,
         var1.getY() + 0.5 + var2.getVector().getY() * 0.5,
         var1.getZ() + 0.5 + var2.getVector().getZ() * 0.5
      );
      if (mc.player.getEyePos().distanceTo(vec3d) > 4.5) {
         return false;
      }

      if (i != 0) {
         Frog.ROTATION.method1560(vec3d);
      }

      this.cry2dN3u(var4);
      Type046.method946(Hand.MAIN_HAND, AntiCheatModule.INSTANCE.interactSwing.getValue());
      BlockHitResult blockhitresult = new BlockHitResult(vec3d, var2, var1, false);
      ClientModule.method1298(var1x -> new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, blockhitresult, var1x));
      if (i != 0) {
         Frog.ROTATION.method1559();
      }

      return true;
   }

   private void cry2dN3u(int var1) {
      if (this.inventorySwap.getValue()) {
         Type082.fre9(var1, mc.player.getInventory().selectedSlot);
      } else {
         Type082.fre9(var1);
      }
   }

   private int method1384() {
      return this.inventorySwap.getValue() ? Type082.method433(Items.STRING) : Type082.method1709(Items.STRING);
   }

   public enum Position {
      Feet,
      Head,
      Both;
   }

   public enum When {
      Always,
      Moving,
      Standing,
      Sneaking,
      InAir,
      OnGround;
   }
}
