package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.Enum073;
import dev.asahikawa.recovered.other.Type002;
import dev.asahikawa.recovered.other.Type007;
import dev.asahikawa.recovered.other.Type008;
import dev.asahikawa.recovered.other.Type036;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.UUID;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class AutoWebModule extends ClientModule {
   public static AutoWebModule INSTANCE;
   public static boolean field_6jgQ114BG = false;
   public static boolean field_0xFBtS41 = false;
   public final EnumSetting<AutoWebModule.Page> page = this.register(new EnumSetting<>("Page", AutoWebModule.Page.General));
   public final NumberSetting placeDelay = this.register(new NumberSetting("PlaceDelay", 50, 0, 500, () -> {
      boolean flag;
      if (this.page.getValue() == AutoWebModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final NumberSetting blocksPer = this.register(new NumberSetting("BlocksPer", 2, 1, 10, () -> {
      boolean flag;
      if (this.page.getValue() == AutoWebModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final NumberSetting predictTicks = this.register(new NumberSetting("PredictTicks", 2.0, 0.0, 50.0, 1.0, () -> {
      boolean flag;
      if (this.page.getValue() == AutoWebModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final NumberSetting maxWebs = this.register(new NumberSetting("MaxWebs", 2.0, 1.0, 8.0, 1.0, () -> {
      boolean flag;
      if (this.page.getValue() == AutoWebModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final NumberSetting offset = this.register(new NumberSetting("Offset", 0.25, 0.0, 0.3, 0.01, () -> {
      boolean flag;
      if (this.page.getValue() == AutoWebModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final NumberSetting placeRange = this.register(new NumberSetting("PlaceRange", 5.0, 0.0, 6.0, 0.1, () -> {
      boolean flag;
      if (this.page.getValue() == AutoWebModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final NumberSetting targetRange = this.register(new NumberSetting("TargetRange", 8.0, 0.0, 8.0, 0.1, () -> {
      boolean flag;
      if (this.page.getValue() == AutoWebModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   final ArrayList<BlockPos> Kj38D0Fb = new ArrayList<>();
   private final BooleanSetting preferAnchor = this.register(new BooleanSetting("PreferAnchor", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoWebModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting detectMining = this.register(new BooleanSetting("DetectMining", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoWebModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final EnumSetting<Enum073> timing = this.register(new EnumSetting<>("Timing", Enum073.All, () -> {
      boolean flag;
      if (this.page.getValue() == AutoWebModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting feet = this.register(new BooleanSetting("Feet", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoWebModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting feetExtend = this.register(new BooleanSetting("FeetExtend", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoWebModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting face = this.register(new BooleanSetting("Face", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoWebModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting smartPlace = this.register(new BooleanSetting("SmartPlace", false, () -> {
      boolean flag;
      if (this.page.getValue() == AutoWebModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting smartStillTime = this.register(new NumberSetting("SmartStillTime", 3000.0, 500.0, 10000.0, 100.0, () -> {
      boolean flag;
      if (this.page.getValue() == AutoWebModule.Page.General && this.smartPlace.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   })).suffix("ms");
   private final BooleanSetting down = this.register(new BooleanSetting("Down", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoWebModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting inventorySwap = this.register(new BooleanSetting("InventorySwap", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoWebModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting usingPause = this.register(new BooleanSetting("UsingPause", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoWebModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoWebModule.Page.Rotate) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method1830());
   private final BooleanSetting yawStep = this.register(new BooleanSetting("YawStep", false, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.page.getValue() == AutoWebModule.Page.Rotate) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method1830());
   private final BooleanSetting fallFlying = this.register(new BooleanSetting("FallFlying", true, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.yawStep.Fuhpk() && this.page.getValue() == AutoWebModule.Page.Rotate) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting steps = this.register(new NumberSetting("Steps", 0.3, 0.1, 1.0, 0.01, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.yawStep.Fuhpk() && this.page.getValue() == AutoWebModule.Page.Rotate) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting onlyLooking = this.register(new BooleanSetting("OnlyLooking", true, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.yawStep.Fuhpk() && this.page.getValue() == AutoWebModule.Page.Rotate) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting fov = this.register(new NumberSetting("Fov", 20.0, 0.0, 360.0, 0.1, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.yawStep.Fuhpk() && this.onlyLooking.getValue() && this.page.getValue() == AutoWebModule.Page.Rotate) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting priority = this.register(new NumberSetting("Priority", 10, 0, 100, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.yawStep.Fuhpk() && this.page.getValue() == AutoWebModule.Page.Rotate) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final Stopwatch lnV0agt8 = new Stopwatch();
   private final Map<UUID, Vec3d> field_4AsSLM42 = new HashMap<>();
   private final Map<UUID, Long> U720BR07 = new HashMap<>();
   public Vec3d S4oiEIs = null;
   int Gg5gRB = 0;

   public AutoWebModule() {
      super("AutoWeb", ClientModule.Category.Combat);
      this.setLocalizedName("蜘蛛网光环");
      INSTANCE = this;
   }

   @Override
   public String getInfo() {
      return this.Kj38D0Fb.isEmpty() ? null : "Working";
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

   @EventHandler
   public void method22(Type002 var1) {
      if (this.rotate.getValue() && this.method27() && this.S4oiEIs != null) {
         var1.method7(this.S4oiEIs, this.steps.getFloat(), this.priority.getFloat());
      }
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!isClientUnavailable()) {
         if ((!this.timing.is(Enum073.Pre) || !var1.method180()) && (!this.timing.is(Enum073.Post) || !var1.method181())) {
            if (field_6jgQ114BG) {
               field_0xFBtS41 = true;
            }

            this.method380();
            field_0xFBtS41 = false;
         }
      }
   }

   @Override
   public void onDisable() {
      field_6jgQ114BG = false;
      this.field_4AsSLM42.clear();
      this.U720BR07.clear();
   }

   private void method380() {
      if (this.lnV0agt8.passedMillis(this.placeDelay.getInt())) {
         if (!this.inventorySwap.getValue() || Type046.IJOI2()) {
            this.Kj38D0Fb.clear();
            this.Gg5gRB = 0;
            this.S4oiEIs = null;
            if (!this.preferAnchor.getValue() || AutoAnchorModule.INSTANCE.Z3a1l == null) {
               if (this.ESCSRJOu() != -1) {
                  if (!BlinkModule.INSTANCE.isEnabled() || !BlinkModule.INSTANCE.pauseModule.getValue()) {
                     if (!this.usingPause.getValue() || !mc.player.isUsingItem()) {
                        HashSet hashset = new HashSet();

                        label198:
                        for (PlayerEntity playerentity : Type036.method761(this.targetRange.getValue())) {
                           hashset.add(playerentity.getUuid());
                           Vec3d vec3d = this.predictTicks.getValue() > 0.0
                              ? Type007.method166(playerentity, this.predictTicks.getInt())
                              : playerentity.getPos();
                           boolean flag = this.smartPlace.getValue();
                           if (!flag
                              || (field_0xFBtS41 || !this.method62(playerentity)) && (!this.method1304(playerentity) || !this.method1305(vec3d, playerentity))) {
                              int i = 0;
                              if (this.feet.getValue() && this.G458(new Type008(vec3d.getX(), vec3d.getY(), vec3d.getZ()))) {
                                 i++;
                              }

                              if (!flag || i <= 0) {
                                 if (this.down.getValue()) {
                                    this.G458(new Type008(vec3d.getX(), vec3d.getY() - 0.8, vec3d.getZ()));
                                 }

                                 ArrayList arraylist = new ArrayList();

                                 for (float f : new float[]{0.0F, this.offset.getFloat(), -this.offset.getFloat()}) {
                                    for (float f1 : new float[]{0.0F, this.offset.getFloat(), -this.offset.getFloat()}) {
                                       for (float f2 : new float[]{0.0F, 1.0F, -1.0F}) {
                                          Type008 type008 = new Type008(vec3d.getX() + f, vec3d.getY() + f2, vec3d.getZ() + f1);
                                          if (!arraylist.contains(type008)) {
                                             arraylist.add(type008);
                                             if (this.method1307(type008, playerentity)
                                                && mc.world.getBlockState(type008).getBlock() == Blocks.COBWEB
                                                && !Frog.BREAK.method1352(type008)) {
                                                i++;
                                             }
                                          }
                                       }
                                    }
                                 }

                                 if (!(i >= this.maxWebs.getFloat()) || field_0xFBtS41) {
                                    boolean flag1 = false;
                                    if (this.feetExtend.getValue()) {
                                       label172:
                                       for (float f3 : new float[]{0.0F, this.offset.getFloat(), -this.offset.getFloat()}) {
                                          for (float f5 : new float[]{0.0F, this.offset.getFloat(), -this.offset.getFloat()}) {
                                             Type008 type0081 = new Type008(vec3d.getX() + f3, vec3d.getY(), vec3d.getZ() + f5);
                                             if (this.method1307(type0081, playerentity) && this.G458(type0081)) {
                                                if (++i >= this.maxWebs.getFloat()) {
                                                   flag1 = true;
                                                   break label172;
                                                }
                                             }
                                          }
                                       }
                                    }

                                    if (!flag1 && this.face.getValue()) {
                                       for (float f4 : new float[]{0.0F, this.offset.getFloat(), -this.offset.getFloat()}) {
                                          for (float f6 : new float[]{0.0F, this.offset.getFloat(), -this.offset.getFloat()}) {
                                             Type008 type0082 = new Type008(vec3d.getX() + f4, vec3d.getY() + 1.1, vec3d.getZ() + f6);
                                             if (this.method1307(type0082, playerentity) && this.G458(type0082)) {
                                                if (++i >= this.maxWebs.getFloat()) {
                                                   continue label198;
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        this.field_4AsSLM42.keySet().retainAll(hashset);
                        this.U720BR07.keySet().retainAll(hashset);
                     }
                  }
               }
            }
         }
      }
   }

   private boolean method1304(PlayerEntity var1) {
      long i = System.currentTimeMillis();
      UUID uuid = var1.getUuid();
      Vec3d vec3d = var1.getPos();
      Vec3d vec3d1 = this.field_4AsSLM42.get(uuid);
      if (vec3d1 != null && !(vec3d1.squaredDistanceTo(vec3d) > 0.04)) {
         Long olong = this.U720BR07.get(uuid);
         if (olong == null) {
            this.U720BR07.put(uuid, i);
            return false;
         }

         boolean flag;
         if (i - olong > this.smartStillTime.getInt()) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      } else {
         this.field_4AsSLM42.put(uuid, vec3d);
         this.U720BR07.put(uuid, i);
         return false;
      }
   }

   private boolean method62(PlayerEntity var1) {
      Box box = var1.getBoundingBox().contract(0.001);
      int i = (int)Math.floor(box.minX);
      int j = (int)Math.floor(box.minY);
      int k = (int)Math.floor(box.minZ);
      int l = (int)Math.floor(box.maxX);
      int i1 = (int)Math.floor(box.maxY);
      int j1 = (int)Math.floor(box.maxZ);

      for (int k1 = i; k1 <= l; k1++) {
         for (int l1 = j; l1 <= i1; l1++) {
            for (int i2 = k; i2 <= j1; i2++) {
               if (mc.world.getBlockState(new BlockPos(k1, l1, i2)).isOf(Blocks.COBWEB)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private boolean method1305(Vec3d var1, PlayerEntity var2) {
      float f = this.offset.getFloat();
      boolean flag = false;

      for (float f1 : new float[]{0.0F, f, -f}) {
         for (float f2 : new float[]{0.0F, f, -f}) {
            Type008 type008 = new Type008(var1.getX() + f1, var1.getY() + 1.0, var1.getZ() + f2);
            if (this.method1307(type008, var2) && mc.world.isAir(type008) && this.method1306(type008)) {
               flag = true;
               if (this.G458(type008)) {
                  return true;
               }
            }
         }
      }

      return flag;
   }

   private boolean method1306(BlockPos var1) {
      for (Direction direction : Direction.values()) {
         BlockPos blockpos = var1.offset(direction);
         if (mc.world.getBlockState(blockpos).isSideSolidFullSquare(mc.world, blockpos, direction.getOpposite())) {
            return true;
         }
      }

      return false;
   }

   private boolean method1307(BlockPos var1, PlayerEntity var2) {
      return new Box(var1).intersects(var2.getBoundingBox());
   }

   private boolean G458(BlockPos var1) {
      if (this.Kj38D0Fb.contains(var1)) {
         return false;
      }

      this.Kj38D0Fb.add(var1);
      if (this.Gg5gRB >= this.blocksPer.getInt()) {
         return false;
      }

      if (this.ESCSRJOu() == -1) {
         return false;
      }

      if (this.detectMining.getValue() && Frog.BREAK.method1352(var1)) {
         return false;
      }

      if (Type083.method1765(var1, this.placeRange.getValue()) != null
         && (mc.world.isAir(var1) || field_0xFBtS41 && Type083.method54(var1) == Blocks.COBWEB)
         && var1.getY() < 320) {
         int i = mc.player.getInventory().selectedSlot;
         int j = this.ESCSRJOu();
         if (!this.method1308(var1, this.rotate.getValue(), j)) {
            return false;
         }

         Type083.aR186Z.add(var1);
         this.Gg5gRB++;
         if (this.inventorySwap.getValue()) {
            this.cry2dN3u(j);
            Type046.method947();
         } else {
            this.cry2dN3u(i);
         }

         field_6jgQ114BG = false;
         this.lnV0agt8.reset();
         return true;
      } else {
         return false;
      }
   }

   public boolean method1308(BlockPos var1, boolean var2, int var3) {
      Direction direction = Type083.method1763(var1);
      if (direction == null) {
         return Type083.method1783() ? this.method1309(var1, Direction.DOWN, var2, var3) : false;
      } else {
         return this.method1309(var1.offset(direction), direction.getOpposite(), var2, var3);
      }
   }

   public boolean method1309(BlockPos var1, Direction var2, boolean var3, int var4) {
      Vec3d vec3d = new Vec3d(
         var1.getX() + 0.5 + var2.getVector().getX() * 0.5,
         var1.getY() + 0.5 + var2.getVector().getY() * 0.5,
         var1.getZ() + 0.5 + var2.getVector().getZ() * 0.5
      );
      if (var3 && !this.method28(vec3d)) {
         return false;
      }

      this.cry2dN3u(var4);
      Type046.method946(Hand.MAIN_HAND, AntiCheatModule.INSTANCE.interactSwing.getValue());
      BlockHitResult blockhitresult = new BlockHitResult(vec3d, var2, var1, false);
      ClientModule.method1298(var1x -> new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, blockhitresult, var1x));
      if (var3 && !this.method27()) {
         Frog.ROTATION.method1559();
      }

      return true;
   }

   private boolean method28(Vec3d var1) {
      if (!this.method27()) {
         Frog.ROTATION.method1560(var1);
         return true;
      }

      this.S4oiEIs = var1;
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

   private int ESCSRJOu() {
      return this.inventorySwap.getValue() ? Type082.method1731(Blocks.COBWEB) : Type082.method108(Blocks.COBWEB);
   }

   public enum Page {
      General,
      Rotate;
   }
}
