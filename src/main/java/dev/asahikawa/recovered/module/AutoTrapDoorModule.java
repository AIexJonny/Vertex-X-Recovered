package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.Type002;
import dev.asahikawa.recovered.other.Type007;
import dev.asahikawa.recovered.other.Type008;
import dev.asahikawa.recovered.other.Type036;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class AutoTrapDoorModule extends ClientModule {
   public static AutoTrapDoorModule INSTANCE;
   public Vec3d field_7h25l7Z = null;
   private final EnumSetting<AutoTrapDoorModule.Page> page = this.register(new EnumSetting<>("Page", AutoTrapDoorModule.Page.General));
   private final NumberSetting delay = this.register(new NumberSetting("Delay", 100, 0, 500, () -> this.page.is(AutoTrapDoorModule.Page.General)).suffix("ms"));
   private final NumberSetting range = this.register(new NumberSetting("Range", 5.0, 0.0, 8.0, () -> this.page.is(AutoTrapDoorModule.Page.General)).suffix("m"));
   private final NumberSetting placeRange = this.register(
      new NumberSetting("PlaceRange", 4.5, 0.0, 6.0, () -> this.page.is(AutoTrapDoorModule.Page.General)).suffix("m")
   );
   private final NumberSetting predictTicks = this.register(
      new NumberSetting("PredictTicks", 2.0, 0.0, 50.0, 1.0, () -> this.page.is(AutoTrapDoorModule.Page.General))
   );
   private final NumberSetting closeDelay = this.register(
      new NumberSetting("CloseDelay", 75, 0, 500, () -> this.page.is(AutoTrapDoorModule.Page.General)).suffix("ms")
   );
   private final BooleanSetting autoDisable = this.register(new BooleanSetting("AutoDisable", false, () -> this.page.is(AutoTrapDoorModule.Page.General)));
   private final BooleanSetting ignoreNakeds = this.register(new BooleanSetting("IgnoreNakeds", false, () -> this.page.is(AutoTrapDoorModule.Page.General)));
   private final BooleanSetting antiStandUp = this.register(new BooleanSetting("AntiStandUp", true, () -> this.page.is(AutoTrapDoorModule.Page.General)));
   private final BooleanSetting ghostHand = this.register(new BooleanSetting("GhostHand", true, () -> this.page.is(AutoTrapDoorModule.Page.General)));
   private final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", true, () -> this.page.is(AutoTrapDoorModule.Page.Rotate)));
   private final BooleanSetting yawStep = this.register(new BooleanSetting("YawStep", false, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.page.is(AutoTrapDoorModule.Page.Rotate)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method1830());
   private final BooleanSetting fallFlying = this.register(new BooleanSetting("FallFlying", true, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.yawStep.Fuhpk() && this.page.is(AutoTrapDoorModule.Page.Rotate)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting steps = this.register(new NumberSetting("Steps", 0.05, 0.0, 1.0, 0.01, () -> {
      boolean flag;
      if (this.page.is(AutoTrapDoorModule.Page.Rotate) && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting onlyLooking = this.register(new BooleanSetting("OnlyLooking", true, () -> {
      boolean flag;
      if (this.page.is(AutoTrapDoorModule.Page.Rotate) && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method1830());
   private final NumberSetting fov = this.register(new NumberSetting("Fov", 20.0, 0.0, 360.0, 0.1, () -> {
      boolean flag;
      if (this.onlyLooking.Fuhpk() && this.page.is(AutoTrapDoorModule.Page.Rotate) && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting priority = this.register(new NumberSetting("Priority", 10, 0, 100, () -> {
      boolean flag;
      if (this.page.is(AutoTrapDoorModule.Page.Rotate) && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting silent = this.register(new BooleanSetting("Silent", false, () -> this.page.is(AutoTrapDoorModule.Page.Swap)));
   private final BooleanSetting inventorySwap = this.register(new BooleanSetting("InventorySwap", true, () -> this.page.is(AutoTrapDoorModule.Page.Swap)));
   private final BooleanSetting usingPause = this.register(new BooleanSetting("UsingPause", true, () -> this.page.is(AutoTrapDoorModule.Page.Misc)));
   private final BooleanSetting pauseEat = this.register(new BooleanSetting("PauseEat", true, () -> this.page.is(AutoTrapDoorModule.Page.Misc)));
   private final Stopwatch lIuhzT = new Stopwatch();
   private final Stopwatch field_6i238 = new Stopwatch();
   private boolean field_961D = false;
   private BlockPos field_2jCt = null;
   private BlockPos E6DF = null;
   private PlayerEntity vE84U = null;

   public AutoTrapDoorModule() {
      super("AutoTrapDoor", ClientModule.Category.Combat);
      this.setLocalizedName("活板门光环");
      INSTANCE = this;
   }

   @Override
   public String getInfo() {
      return this.vE84U != null ? this.vE84U.getName().getString() : null;
   }

   @Override
   public void onEnable() {
      this.method313();
   }

   @Override
   public void onDisable() {
      this.method313();
   }

   private void method313() {
      this.field_961D = false;
      this.field_2jCt = null;
      this.E6DF = null;
      this.vE84U = null;
      this.lIuhzT.reset();
      this.field_6i238.reset();
      this.field_7h25l7Z = null;
   }

   @EventHandler
   public void method22(Type002 var1) {
      if (this.field_7h25l7Z != null && this.rotate.getValue() && this.method27()) {
         var1.method7(this.field_7h25l7Z, this.steps.getFloat(), this.priority.getFloat());
      }
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!isClientUnavailable()) {
         if (!var1.method180()) {
            if (this.field_961D) {
               if (this.field_2jCt != null && this.field_6i238.passedMillis((long)this.closeDelay.getValue())) {
                  if (this.method1111(this.field_2jCt, false)) {
                     this.E6DF = this.field_2jCt;
                     this.lIuhzT.reset();
                  }

                  this.field_2jCt = null;
                  this.field_961D = false;
               }
            } else if (!this.method1108() && this.lIuhzT.passedMillis((long)this.delay.getValue())) {
               PlayerEntity playerentity = Type036.method769(this.range.getValue());
               if (playerentity == null) {
                  if (this.autoDisable.getValue()) {
                     this.disable();
                  }

                  this.vE84U = null;
               } else {
                  this.vE84U = playerentity;
                  if (!this.ignoreNakeds.getValue() || !this.method1114(playerentity)) {
                     int i = (int)this.predictTicks.getValue();
                     Vec3d vec3d1;
                     if (this.predictTicks.getValue() > 0.0) {
                        vec3d1 = Type007.method166(playerentity, i);
                     } else {
                        vec3d1 = playerentity.getPos();
                     }

                     Vec3d vec3d = vec3d1;
                     Type008 type008 = new Type008(vec3d.getX(), vec3d.getY() + 1.0, vec3d.getZ());
                     if (type008.getY() < 320 && type008.getY() >= -64) {
                        if (this.method1112(type008)) {
                           this.fre9(type008);
                        } else {
                           if (this.E6DF != null && this.E6DF.equals(type008)) {
                              this.E6DF = null;
                           }

                           this.lTCAr(type008);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean method1108() {
      if (BlinkModule.INSTANCE != null && BlinkModule.INSTANCE.isEnabled() && BlinkModule.INSTANCE.pauseModule.getValue()) {
         return true;
      }

      if (this.usingPause.getValue() && mc.player.isUsingItem()) {
         return true;
      }

      boolean flag;
      if (this.pauseEat.getValue() && mc.player.isUsingItem()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private boolean method27() {
      return !this.fallFlying.getValue() && mc.player.isFallFlying() ? false : this.yawStep.getValue();
   }

   private void fre9(BlockPos var1) {
      boolean flag = (Boolean)mc.world.getBlockState(var1).get(TrapdoorBlock.OPEN);
      if (flag) {
         if (this.method1111(var1, false)) {
            this.E6DF = var1;
            this.lIuhzT.reset();
         }
      } else {
         if (this.E6DF != null && this.E6DF.equals(var1)) {
            return;
         }

         if (this.method1111(var1, true)) {
            this.field_961D = true;
            this.field_2jCt = var1;
            this.field_6i238.reset();
            this.lIuhzT.reset();
         }
      }
   }

   private void lTCAr(BlockPos var1) {
      if (this.method1109(var1)) {
         int i = this.method1110();
         if (i != -1) {
            int j = mc.player.getInventory().selectedSlot;
            int l = j;
            int k = i;
            this.method1115((long)k << 32 | l & 4294967295L);
            int j1 = j;
            int i1 = i;
            this.method1116((long)i1 << 32 | j1 & 4294967295L);
            if (this.antiStandUp.getValue()) {
               this.field_961D = true;
               this.field_2jCt = var1;
               this.field_6i238.reset();
            }

            this.lIuhzT.reset();
         }
      }
   }

   private boolean method1109(BlockPos var1) {
      if (!Type083.gyPM(var1)) {
         return false;
      } else if (this.ghostHand.getValue() ? !this.method1113(var1) : !Type083.method1748(var1, false)) {
         return this.placeRange.getValue() > 0.0 && mc.player.getPos().distanceTo(var1.toCenterPos()) > this.placeRange.getValue()
            ? false
            : Type083.method1765(var1, this.placeRange.getValue()) != null || Type083.method1783();
      } else {
         return false;
      }
   }

   private int method1110() {
      return this.inventorySwap.getValue() ? Type082.method1729(TrapdoorBlock.class) : Type082.method1234(TrapdoorBlock.class);
   }

   private boolean method1111(BlockPos var1, boolean var2) {
      if (!this.method1112(var1)) {
         return false;
      }

      boolean flag = (Boolean)mc.world.getBlockState(var1).get(TrapdoorBlock.OPEN);
      if (flag == var2) {
         return false;
      }

      if (this.placeRange.getValue() > 0.0 && mc.player.getPos().distanceTo(var1.toCenterPos()) > this.placeRange.getValue()) {
         return false;
      }

      Direction direction = Type083.method1766(var1);
      return direction != null;
   }

   private boolean method28(Vec3d var1) {
      if (!this.method27()) {
         Frog.ROTATION.method1560(var1);
         return true;
      }

      this.field_7h25l7Z = var1;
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

   private boolean method1112(BlockPos var1) {
      return mc.world.getBlockState(var1).getBlock() instanceof TrapdoorBlock;
   }

   private boolean method1113(BlockPos var1) {
      for (Entity entity : Type083.method1746(new Box(var1))) {
         if (entity != null && entity.isLiving() && !(entity instanceof PlayerEntity)) {
            return true;
         }
      }

      return false;
   }

   private boolean method1114(PlayerEntity var1) {
      for (int i = 0; i < 4; i++) {
         if (!((ItemStack)var1.getInventory().armor.get(i)).isEmpty()) {
            return false;
         }
      }

      return true;
   }

   private void method1115(long var1) {
      int j = (int)(var1 >> 32);
      int var2 = (int)var1;
      int i = j;
      if (this.inventorySwap.getValue()) {
         Type082.fre9(i, var2);
      } else if (this.silent.getValue()) {
         mc.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(i));
      } else {
         Type082.fre9(i);
      }
   }

   private void method1116(long var1) {
      int j = (int)(var1 >> 32);
      int var2 = (int)var1;
      int i = j;
      if (this.inventorySwap.getValue()) {
         Type082.fre9(i, var2);
         Type046.method947();
      } else if (this.silent.getValue()) {
         mc.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(var2));
      } else {
         Type082.fre9(var2);
      }
   }

   public enum Page {
      General,
      Rotate,
      Swap,
      Misc;
   }
}
