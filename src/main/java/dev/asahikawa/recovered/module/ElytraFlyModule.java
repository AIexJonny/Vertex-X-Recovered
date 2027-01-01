package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.asm.accessors.IFireworkRocketEntity;
import dev.asahikawa.asm.accessors.ILivingEntity;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.KeybindSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.MoveEvent;
import dev.asahikawa.recovered.other.TravelEvent;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type020;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type053;
import dev.asahikawa.recovered.other.Type071;
import dev.asahikawa.recovered.other.Type082;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.item.ElytraItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class ElytraFlyModule extends ClientModule {
   public static ElytraFlyModule INSTANCE;
   public final EnumSetting<ElytraFlyModule.Mode> mode = this.register(new EnumSetting<>("Mode", ElytraFlyModule.Mode.Control));
   public final BooleanSetting infiniteDura = this.register(new BooleanSetting("InfiniteDura", false));
   public final BooleanSetting packet = this.register(new BooleanSetting("Packet", false).method1830());
   private final NumberSetting packetDelay = this.register(new NumberSetting("PacketDelay", 0.0, 0.0, 20.0, 1.0, this.packet::Fuhpk));
   private final BooleanSetting setFlag = this.register(new BooleanSetting("SetFlag", false, () -> {
      boolean flag;
      if (!this.mode.is(ElytraFlyModule.Mode.Bounce)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting firework = this.register(new BooleanSetting("Firework", false).method1830());
   public final KeybindSetting fireWorkBind = this.register(new KeybindSetting("FireWorkBind", -1, this.firework::Fuhpk));
   public final BooleanSetting packetInteract = this.register(new BooleanSetting("PacketInteract", true, this.firework::Fuhpk));
   public final BooleanSetting inventorySwap = this.register(new BooleanSetting("InventorySwap", true, this.firework::Fuhpk));
   public final BooleanSetting onlyOne = this.register(new BooleanSetting("OnlyOne", true, this.firework::Fuhpk));
   private final BooleanSetting usingPause = this.register(new BooleanSetting("UsingPause", true, this.firework::Fuhpk));
   public final BooleanSetting autoJump = this.register(new BooleanSetting("AutoJump", true, () -> this.mode.is(ElytraFlyModule.Mode.Bounce)));
   public final NumberSetting upPitch = this.register(new NumberSetting("UpPitch", 0.0, 0.0, 90.0, () -> {
      boolean flag;
      if (this.mode.getValue() == ElytraFlyModule.Mode.Control) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final NumberSetting upFactor = this.register(new NumberSetting("UpFactor", 1.0, 0.0, 10.0, () -> {
      boolean flag;
      if (this.mode.getValue() == ElytraFlyModule.Mode.Control) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final NumberSetting fallSpeed = this.register(new NumberSetting("FallSpeed", 1.0, 0.0, 10.0, () -> {
      boolean flag;
      if (this.mode.getValue() == ElytraFlyModule.Mode.Control) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final NumberSetting speed = this.register(new NumberSetting("Speed", 1.0, 0.1F, 10.0, () -> {
      boolean flag;
      if (this.mode.getValue() == ElytraFlyModule.Mode.Control) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting speedLimit = this.register(new BooleanSetting("SpeedLimit", true, () -> {
      boolean flag;
      if (this.mode.getValue() == ElytraFlyModule.Mode.Control) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final NumberSetting maxSpeed = this.register(new NumberSetting("MaxSpeed", 2.5, 0.1F, 10.0, () -> {
      boolean flag;
      if (this.speedLimit.getValue() && this.mode.getValue() == ElytraFlyModule.Mode.Control) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting noDrag = this.register(new BooleanSetting("NoDrag", false, () -> {
      boolean flag;
      if (this.mode.getValue() == ElytraFlyModule.Mode.Control) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final Stopwatch l3jCC1 = new Stopwatch();
   private final BooleanSetting autoStop = this.register(new BooleanSetting("AutoStop", true));
   private final BooleanSetting sprint = this.register(new BooleanSetting("Sprint", true, () -> this.mode.is(ElytraFlyModule.Mode.Bounce)));
   private final NumberSetting pitch = this.register(new NumberSetting("Pitch", 88.0, -90.0, 90.0, 0.1, () -> this.mode.is(ElytraFlyModule.Mode.Bounce)));
   private final BooleanSetting autoStart = this.register(new BooleanSetting("AutoStart", true, () -> {
      boolean flag;
      if (!this.mode.is(ElytraFlyModule.Mode.Bounce)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting checkSpeed = this.register(new BooleanSetting("CheckSpeed", false, () -> {
      boolean flag;
      if (!this.mode.is(ElytraFlyModule.Mode.Bounce)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final NumberSetting minSpeed = this.register(new NumberSetting("MinSpeed", 70.0, 0.1, 200.0, () -> {
      boolean flag;
      if (!this.mode.is(ElytraFlyModule.Mode.Bounce)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting delay = this.register(new NumberSetting("Delay", 1000.0, 0.0, 20000.0, 50.0, () -> {
      boolean flag;
      if (!this.mode.is(ElytraFlyModule.Mode.Bounce)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting timeout = this.register(new NumberSetting("Timeout", 0.0, 0.1, 1.0, 0.1, () -> {
      boolean flag;
      if (!this.mode.is(ElytraFlyModule.Mode.Bounce)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting downSpeed = this.register(new NumberSetting("DownSpeed", 1.0, 0.1, 10.0, () -> {
      boolean flag;
      if (this.mode.getValue() == ElytraFlyModule.Mode.Control) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting boost = this.register(new NumberSetting("Boost", 1.0, 0.1, 4.0, () -> {
      boolean flag;
      if (this.mode.getValue() == ElytraFlyModule.Mode.Boost) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting freeze = this.register(new BooleanSetting("Freeze", false, () -> this.mode.is(ElytraFlyModule.Mode.Rotation)));
   private final BooleanSetting motionStop = this.register(new BooleanSetting("MotionStop", false, () -> this.mode.is(ElytraFlyModule.Mode.Rotation)));
   private final NumberSetting infiniteMaxSpeed = this.register(new NumberSetting("InfiniteMaxSpeed", 150.0, 50.0, 170.0, () -> {
      boolean flag;
      if (this.mode.getValue() == ElytraFlyModule.Mode.Pitch) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting infiniteMinSpeed = this.register(new NumberSetting("InfiniteMinSpeed", 25.0, 10.0, 70.0, () -> {
      boolean flag;
      if (this.mode.getValue() == ElytraFlyModule.Mode.Pitch) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting infiniteMaxHeight = this.register(new NumberSetting("InfiniteMaxHeight", 200, -50, 360, () -> {
      boolean flag;
      if (this.mode.getValue() == ElytraFlyModule.Mode.Pitch) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting releaseSneak = this.register(new BooleanSetting("ReleaseSneak", false));
   private final BooleanSetting resistanceAdapt = this.register(new BooleanSetting("ResistanceAdapt", false).method1830());
   private final NumberSetting resistanceInitSpeed = this.register(new NumberSetting("ResistanceInitSpeed", 0.7, 0.1, 10.0, this.resistanceAdapt::Fuhpk));
   private final NumberSetting resistanceStep = this.register(new NumberSetting("ResistanceStep", 0.1, 0.01, 1.0, this.resistanceAdapt::Fuhpk));
   private final NumberSetting resistanceDelay = this.register(new NumberSetting("ResistanceDelay", 500.0, 100.0, 5000.0, this.resistanceAdapt::Fuhpk));
   private final NumberSetting resistanceMaxSpeed = this.register(new NumberSetting("ResistanceMaxSpeed", 3.0, 0.1, 10.0, this.resistanceAdapt::Fuhpk));
   private final BooleanSetting resistanceAdaptMinus = this.register(new BooleanSetting("ResistanceAdapt-", false).method1830());
   private final NumberSetting resistanceMinusInitSpeed = this.register(
      new NumberSetting("ResistanceMinusInitSpeed", 0.7, 0.1, 10.0, this.resistanceAdaptMinus::Fuhpk)
   );
   private final NumberSetting resistanceMinusStep = this.register(new NumberSetting("ResistanceMinusStep", 0.1, 0.01, 1.0, this.resistanceAdaptMinus::Fuhpk));
   private final NumberSetting resistanceMinusDelay = this.register(
      new NumberSetting("ResistanceMinusDelay", 500.0, 100.0, 5000.0, this.resistanceAdaptMinus::Fuhpk)
   );
   private final NumberSetting resistanceMinusMaxSpeed = this.register(
      new NumberSetting("ResistanceMinusMaxSpeed", 3.0, 0.1, 10.0, this.resistanceAdaptMinus::Fuhpk)
   );
   private final Stopwatch ez24d = new Stopwatch();
   boolean field_8SM8zg8;
   float O35PfTY9;
   private boolean field_7l7jW = false;
   float field_404BG = 0.0F;
   float Il34zv4 = 0.0F;
   boolean hpx8T = false;
   int KbH0X1td = 0;
   private boolean lz9Kqg52;
   private float Br15;
   private float field_65B1P4z;
   private boolean field_5kyC = false;
   private double field_04a7I = 0.7;
   private final Stopwatch field_84Izc = new Stopwatch();
   private ItemStack t4TKBwv = null;
   private boolean JiE7R7h = false;
   private double field_9pz6 = 0.7;
   private final Stopwatch gQoc9O2f = new Stopwatch();
   private ItemStack k7090nc = null;

   public ElytraFlyModule() {
      super("ElytraFly", ClientModule.Category.Movement);
      this.setLocalizedName("鞘翅飞行");
      INSTANCE = this;
      Frog.EVENT_BUS.subscribe(new ElytraFlyModule.FireWorkTweak());
   }

   public void method1666() {
      if (!this.inventorySwap.getValue() || Type046.IJOI2()) {
         if (this.onlyOne.getValue()) {
            for (Entity entity : Frog.THREAD.method229()) {
               FireworkRocketEntity fireworkrocketentity;
               if (entity instanceof FireworkRocketEntity
                  && ((IFireworkRocketEntity)(fireworkrocketentity = (FireworkRocketEntity)entity)).getShooter() == mc.player) {
                  return;
               }
            }
         }

         INSTANCE.l3jCC1.reset();
         if (mc.player.getMainHandStack().getItem() == Items.FIREWORK_ROCKET) {
            if (this.packetInteract.getValue()) {
               method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582()));
            } else {
               mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
            }
         } else {
            int i;
            if (this.inventorySwap.getValue() && (i = Type082.method433(Items.FIREWORK_ROCKET)) != -1) {
               Type082.fre9(i, mc.player.getInventory().selectedSlot);
               if (this.packetInteract.getValue()) {
                  method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582()));
               } else {
                  mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
               }

               Type082.fre9(i, mc.player.getInventory().selectedSlot);
               Type046.method947();
            } else {
               i = Type082.method1709(Items.FIREWORK_ROCKET);
               if (i != -1) {
                  int j = mc.player.getInventory().selectedSlot;
                  Type082.fre9(i);
                  if (this.packetInteract.getValue()) {
                     method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582()));
                  } else {
                     mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
                  }

                  Type082.fre9(j);
               }
            }
         }
      }
   }

   public static boolean method1667(ClientPlayerEntity var0) {
      if (method1668(var0) && method1669(var0)) {
         var0.networkHandler.sendPacket(new ClientCommandC2SPacket(var0, net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode.START_FALL_FLYING));
         if (INSTANCE.setFlag.getValue()) {
            mc.player.startFallFlying();
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean method1668(ClientPlayerEntity var0) {
      ItemStack itemstack = var0.getEquippedStack(EquipmentSlot.CHEST);
      boolean flag;
      if (!var0.getAbilities().flying && !var0.hasVehicle() && !var0.isClimbing() && itemstack.isOf(Items.ELYTRA) && ElytraItem.isUsable(itemstack)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private static boolean method1669(ClientPlayerEntity var0) {
      if (!var0.isTouchingWater() && !var0.hasStatusEffect(StatusEffects.LEVITATION)) {
         ItemStack itemstack = var0.getEquippedStack(EquipmentSlot.CHEST);
         if (itemstack.isOf(Items.ELYTRA) && ElytraItem.isUsable(itemstack)) {
            var0.startFallFlying();
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public String getInfo() {
      return this.mode.getValue().name();
   }

   @Override
   public void onEnable() {
      if (!isClientUnavailable()) {
         this.field_7l7jW = false;
         this.field_404BG = mc.player.getYaw();
         this.Il34zv4 = mc.player.getPitch();
         this.field_5kyC = false;
         this.JiE7R7h = false;
      }
   }

   @Override
   public void onDisable() {
      if (!isClientUnavailable()) {
         if (this.releaseSneak.getValue()) {
            mc.getNetworkHandler()
               .sendPacket(new ClientCommandC2SPacket(mc.player, net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode.RELEASE_SHIFT_KEY));
         }

         this.field_5kyC = false;
         this.JiE7R7h = false;
      }
   }

   private void method1670() {
      if (this.field_7l7jW) {
         if (!this.method1518()) {
            return;
         }

         float f = (float)Math.toRadians(mc.player.getYaw());
         if (mc.options.forwardKey.isPressed()) {
            mc.player.addVelocity(-MathHelper.sin(f) * this.boost.getFloat() / 10.0F, 0.0, MathHelper.cos(f) * this.boost.getFloat() / 10.0F);
         }
      }
   }

   @EventHandler(priority = -9999)
   public void method1266(Type053 var1) {
      if (!isClientUnavailable()) {
         if (this.mode.is(ElytraFlyModule.Mode.Rotation)) {
            if (this.method1518()) {
               if (Type071.method1546()) {
                  if (mc.options.jumpKey.isPressed()) {
                     this.Il34zv4 = -45.0F;
                  } else if (mc.options.sneakKey.isPressed()) {
                     this.Il34zv4 = 45.0F;
                  } else {
                     this.Il34zv4 = -1.9F;
                     if (this.motionStop.getValue()) {
                        this.method413(0.0);
                     }
                  }
               } else if (mc.options.jumpKey.isPressed()) {
                  this.Il34zv4 = -89.0F;
               } else if (mc.options.sneakKey.isPressed()) {
                  this.Il34zv4 = 89.0F;
               } else if (this.motionStop.getValue()) {
                  this.method413(0.0);
               }

               if (mc.options.forwardKey.isPressed() || mc.options.backKey.isPressed() || mc.options.leftKey.isPressed() || mc.options.rightKey.isPressed()) {
                  this.field_404BG = SprintModule.method918(mc.player.getYaw());
               } else if (this.motionStop.getValue()) {
                  this.method412(0.0);
                  this.method414(0.0);
               }

               var1.method398(this.field_404BG);
               var1.method399(this.Il34zv4);
            }
         } else if (this.mode.is(ElytraFlyModule.Mode.Pitch)) {
            if (this.method1518()) {
               var1.method399(this.field_65B1P4z);
            }
         } else if (this.mode.is(ElytraFlyModule.Mode.Bounce) && this.method1518()) {
            var1.method399(this.pitch.getFloat());
         }
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      this.method1674();
      this.hpx8T = false;
      if (this.resistanceAdapt.getValue()) {
         boolean flag = mc.player.hasStatusEffect(StatusEffects.RESISTANCE) && mc.player.getStatusEffect(StatusEffects.RESISTANCE).getAmplifier() >= 2;
         if (flag) {
            if (!this.field_5kyC) {
               this.field_5kyC = true;
               this.field_04a7I = this.resistanceInitSpeed.getValue();
               this.field_84Izc.reset();
               this.t4TKBwv = mc.player.getEquippedStack(EquipmentSlot.CHEST);
            }

            ItemStack itemstack = mc.player.getEquippedStack(EquipmentSlot.CHEST);
            boolean flag1 = this.t4TKBwv == null || itemstack.getItem() != this.t4TKBwv.getItem();
            double d0 = Math.hypot(mc.player.getX() - mc.player.prevX, mc.player.getZ() - mc.player.prevZ) * 72.0;
            boolean flag3 = d0 < 20.0;
            if (flag1 || flag3) {
               this.field_04a7I = this.resistanceInitSpeed.getValue();
               this.field_84Izc.reset();
               this.t4TKBwv = itemstack;
            }

            if (this.field_84Izc.passedMillis(this.resistanceDelay.getInt())) {
               this.field_04a7I = Math.min(this.field_04a7I + this.resistanceStep.getValue(), this.resistanceMaxSpeed.getValue());
               this.field_84Izc.reset();
            }
         } else {
            this.field_5kyC = false;
            this.t4TKBwv = null;
         }
      } else {
         this.field_5kyC = false;
      }

      if (this.resistanceAdaptMinus.getValue()) {
         if (!this.JiE7R7h) {
            this.JiE7R7h = true;
            this.field_9pz6 = this.resistanceMinusInitSpeed.getValue();
            this.gQoc9O2f.reset();
            this.k7090nc = mc.player.getEquippedStack(EquipmentSlot.CHEST);
         }

         ItemStack itemstack1 = mc.player.getEquippedStack(EquipmentSlot.CHEST);
         boolean flag4 = this.k7090nc == null || itemstack1.getItem() != this.k7090nc.getItem();
         double d5 = Math.hypot(mc.player.getX() - mc.player.prevX, mc.player.getZ() - mc.player.prevZ) * 72.0;
         boolean flag2 = d5 < 20.0;
         if (flag4 || flag2) {
            this.field_9pz6 = this.resistanceMinusInitSpeed.getValue();
            this.gQoc9O2f.reset();
            this.k7090nc = itemstack1;
         }

         if (this.gQoc9O2f.passedMillis(this.resistanceMinusDelay.getInt())) {
            this.field_9pz6 = Math.min(this.field_9pz6 + this.resistanceMinusStep.getValue(), this.resistanceMinusMaxSpeed.getValue());
            this.gQoc9O2f.reset();
         }
      } else {
         this.JiE7R7h = false;
      }

      if (this.packet.getValue()) {
         this.field_7l7jW = Type082.method433(Items.ELYTRA) != -1;
      } else {
         this.field_7l7jW = false;

         for (ItemStack itemstack2 : mc.player.getArmorItems()) {
            if (itemstack2.getItem() instanceof ElytraItem) {
               this.field_7l7jW = true;
               break;
            }
         }

         if (this.infiniteDura.getValue() && !mc.player.isOnGround() && this.field_7l7jW) {
            this.hpx8T = true;
            mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, 6, 0, SlotActionType.PICKUP, mc.player);
            mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, 6, 0, SlotActionType.PICKUP, mc.player);
            mc.getNetworkHandler()
               .sendPacket(new ClientCommandC2SPacket(mc.player, net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode.START_FALL_FLYING));
            if (this.setFlag.getValue()) {
               mc.player.startFallFlying();
            }
         }

         if (this.mode.is(ElytraFlyModule.Mode.Bounce)) {
            ((ILivingEntity)mc.player).setLastJumpCooldown(0);
            return;
         }
      }

      double d4 = mc.player.getX() - mc.player.prevX;
      double d6 = mc.player.getY() - mc.player.prevY;
      double d7 = mc.player.getZ() - mc.player.prevZ;
      double d1 = Math.sqrt(d4 * d4 + d7 * d7 + d6 * d6) / 1000.0;
      double d2 = 1.388888888888889E-5;
      float f = Frog.TIMER.method760();
      double d3 = d1 / d2 * f;
      if (this.mode.getValue() == ElytraFlyModule.Mode.Boost) {
         this.method1670();
      }

      if (this.packet.getValue()) {
         if (!mc.player.isOnGround()) {
            this.KbH0X1td++;
            if (!(this.KbH0X1td <= this.packetDelay.getValue())) {
               int i = Type082.method1709(Items.ELYTRA);
               if (i != -1) {
                  mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, 6, i, SlotActionType.SWAP, mc.player);
                  mc.getNetworkHandler()
                     .sendPacket(new ClientCommandC2SPacket(mc.player, net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode.START_FALL_FLYING));
                  mc.player.startFallFlying();
                  if ((!this.checkSpeed.getValue() || d3 <= this.minSpeed.getValue())
                     && this.firework.getValue()
                     && this.l3jCC1.passedMillis(this.delay.getInt())
                     && (Type071.method1546() || this.mode.is(ElytraFlyModule.Mode.Rotation) && mc.options.jumpKey.isPressed())
                     && (!mc.player.isUsingItem() || !this.usingPause.getValue())
                     && this.method1518()) {
                     this.method1666();
                     this.l3jCC1.reset();
                  }

                  mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, 6, i, SlotActionType.SWAP, mc.player);
                  this.KbH0X1td = 0;
               } else {
                  i = Type082.method433(Items.ELYTRA);
                  if (i != -1) {
                     mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, i, 0, SlotActionType.PICKUP, mc.player);
                     mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, 6, 0, SlotActionType.PICKUP, mc.player);
                     mc.getNetworkHandler()
                        .sendPacket(new ClientCommandC2SPacket(mc.player, net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode.START_FALL_FLYING));
                     mc.player.startFallFlying();
                     if ((!this.checkSpeed.getValue() || d3 <= this.minSpeed.getValue())
                        && this.firework.getValue()
                        && this.l3jCC1.passedMillis(this.delay.getInt())
                        && (Type071.method1546() || this.mode.is(ElytraFlyModule.Mode.Rotation) && mc.options.jumpKey.isPressed())
                        && (!mc.player.isUsingItem() || !this.usingPause.getValue())
                        && this.method1518()) {
                        this.method1666();
                        this.l3jCC1.reset();
                     }

                     mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, 6, 0, SlotActionType.PICKUP, mc.player);
                     mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, i, 0, SlotActionType.PICKUP, mc.player);
                     this.KbH0X1td = 0;
                  }
               }
            }
         }
      } else {
         if ((!this.checkSpeed.getValue() || d3 <= this.minSpeed.getValue())
            && this.firework.getValue()
            && this.l3jCC1.passedMillis(this.delay.getInt())
            && (Type071.method1546() || this.mode.is(ElytraFlyModule.Mode.Rotation) && mc.options.jumpKey.isPressed())
            && (!mc.player.isUsingItem() || !this.usingPause.getValue())
            && this.method1518()) {
            this.method1666();
            this.l3jCC1.reset();
         }

         if (!this.method1518() && this.field_7l7jW) {
            this.l3jCC1.setElapsedMillis(99999999L);
            if (!mc.player.isOnGround() && this.autoStart.getValue() && mc.player.getVelocity().getY() < 0.0 && !this.infiniteDura.getValue()) {
               if (!this.ez24d.passedMillis((long)(1000.0 * this.timeout.getValue()))) {
                  return;
               }

               this.ez24d.reset();
               mc.getNetworkHandler()
                  .sendPacket(new ClientCommandC2SPacket(mc.player, net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode.START_FALL_FLYING));
               if (this.setFlag.getValue()) {
                  mc.player.startFallFlying();
               }
            }
         }
      }
   }

   protected final Vec3d method1671(float var1, float var2) {
      float f = var1 * (float) (Math.PI / 180.0);
      float f1 = -var2 * (float) (Math.PI / 180.0);
      float f2 = MathHelper.cos(f1);
      float f3 = MathHelper.sin(f1);
      float f4 = MathHelper.cos(f);
      float f5 = MathHelper.sin(f);
      return new Vec3d(f3 * f4, -f5, f2 * f4);
   }

   public Vec3d method1672(float var1) {
      return this.method1671(-this.upPitch.getFloat(), mc.player.getYaw(var1));
   }

   @EventHandler
   private void onMove(MoveEvent var1) {
      if (this.autoStop.getValue() && this.method1518()) {
         int i = (int)(mc.player.getX() / 16.0);
         int j = (int)(mc.player.getZ() / 16.0);
         if (!mc.world.getChunkManager().isChunkLoaded(i, j)) {
            var1.cancel();
         }
      }
   }

   @EventHandler
   private void onClientTick(ClientTickEvent var1) {
      if (!isClientUnavailable()) {
         if (this.mode.is(ElytraFlyModule.Mode.Bounce) && this.field_7l7jW) {
            if (this.autoJump.getValue()) {
               mc.options.jumpKey.setPressed(true);
            }

            if (var1.method180()) {
               if (!this.method1518()) {
                  mc.getNetworkHandler()
                     .sendPacket(new ClientCommandC2SPacket(mc.player, net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode.START_FALL_FLYING));
               }

               if (method1668(mc.player) && !this.sprint.getValue()) {
                  if (this.method1518()) {
                     mc.player.setSprinting(mc.player.isOnGround());
                  } else {
                     mc.player.setSprinting(true);
                  }
               }
            } else if (method1668(mc.player) && this.sprint.getValue()) {
               mc.player.setSprinting(true);
            }
         }
      }
   }

   @EventHandler
   private void onPacketEventSend(PacketEvent.Send var1) {
      if (!isClientUnavailable()) {
         if (this.mode.is(ElytraFlyModule.Mode.Bounce)
            && this.field_7l7jW
            && var1.getPacket() instanceof ClientCommandC2SPacket
            && ((ClientCommandC2SPacket)var1.getPacket()).getMode().equals(net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode.START_FALL_FLYING)
            && !this.sprint.getValue()) {
            mc.player.setSprinting(true);
         }
      }
   }

   @EventHandler
   private void onPacketEventReceive(PacketEvent.Receive var1) {
      if (!isClientUnavailable()) {
         if (this.mode.is(ElytraFlyModule.Mode.Bounce) && this.field_7l7jW && var1.getPacket() instanceof PlayerPositionLookS2CPacket) {
            mc.player.stopFallFlying();
         }
      }
   }

   @EventHandler
   public void onTravel(TravelEvent var1) {
      if (!isClientUnavailable()) {
         if (!AntiCheatModule.INSTANCE.method1496()) {
            if (this.mode.is(ElytraFlyModule.Mode.Bounce) && this.field_7l7jW) {
               if (var1.method181()) {
                  this.field_8SM8zg8 = true;
                  this.O35PfTY9 = mc.player.getPitch();
                  mc.player.setPitch(this.pitch.getFloat());
               } else if (this.field_8SM8zg8) {
                  this.field_8SM8zg8 = false;
                  mc.player.setPitch(this.O35PfTY9);
               }
            } else if (this.mode.is(ElytraFlyModule.Mode.Pitch) && this.method1518()) {
               if (var1.method181()) {
                  this.field_8SM8zg8 = true;
                  this.O35PfTY9 = mc.player.getPitch();
                  mc.player.setPitch(this.Br15);
               } else if (this.field_8SM8zg8) {
                  this.field_8SM8zg8 = false;
                  mc.player.setPitch(this.O35PfTY9);
               }
            }
         }
      }
   }

   @EventHandler
   public void onTravel2(TravelEvent var1) {
      if (!isClientUnavailable() && this.field_7l7jW && this.method1518() && !var1.method180()) {
         if ((this.mode.is(ElytraFlyModule.Mode.Freeze) || this.mode.is(ElytraFlyModule.Mode.Rotation) && this.freeze.getValue())
            && !Type071.method1546()
            && !mc.options.jumpKey.isPressed()
            && !mc.options.sneakKey.isPressed()) {
            var1.cancel();
         } else {
            if (this.mode.getValue() == ElytraFlyModule.Mode.Control) {
               if (this.firework.getValue()) {
                  if (mc.options.sneakKey.isPressed() && mc.player.input.jumping) {
                     this.method413(0.0);
                  } else if (mc.options.sneakKey.isPressed()) {
                     this.method413(-this.downSpeed.getValue());
                  } else if (mc.player.input.jumping) {
                     this.method413(this.upFactor.getValue());
                  } else {
                     this.method413(-3.0E-11 * this.fallSpeed.getValue());
                  }

                  double[] adouble = Type071.method1550(this.method1673());
                  this.method412(adouble[0]);
                  this.method414(adouble[1]);
               } else {
                  Vec3d vec3d = this.method1672(mc.getRenderTickCounter().getTickDelta(true));
                  double d0 = Math.sqrt(vec3d.x * vec3d.x + vec3d.z * vec3d.z);
                  double d1 = Math.sqrt(this.DyfdmL4() * this.DyfdmL4() + this.D0383() * this.D0383());
                  if (mc.player.input.sneaking) {
                     this.method413(-this.downSpeed.getValue());
                  } else if (!mc.player.input.jumping) {
                     this.method413(-3.0E-11 * this.fallSpeed.getValue());
                  }

                  if (mc.player.input.jumping) {
                     if (d1 > this.upFactor.getValue() / this.upFactor.getMax()) {
                        double d2 = d1 * 0.01325;
                        this.method413(this.cry2dN3u() + d2 * 3.2);
                        this.method412(this.DyfdmL4() - vec3d.x * d2 / d0);
                        this.method414(this.D0383() - vec3d.z * d2 / d0);
                     } else {
                        double[] adouble1 = Type071.method1550(this.method1673());
                        this.method412(adouble1[0]);
                        this.method414(adouble1[1]);
                     }
                  }

                  if (d0 > 0.0) {
                     this.method412(this.DyfdmL4() + (vec3d.x / d0 * d1 - this.DyfdmL4()) * 0.1);
                     this.method414(this.D0383() + (vec3d.z / d0 * d1 - this.D0383()) * 0.1);
                  }

                  if (!mc.player.input.jumping) {
                     double[] adouble2 = Type071.method1550(this.method1673());
                     this.method412(adouble2[0]);
                     this.method414(adouble2[1]);
                  }

                  if (!this.noDrag.getValue()) {
                     this.method413(this.cry2dN3u() * 0.99F);
                     this.method412(this.DyfdmL4() * 0.98F);
                     this.method414(this.D0383() * 0.99F);
                  }

                  double d3 = Math.sqrt(this.DyfdmL4() * this.DyfdmL4() + this.D0383() * this.D0383());
                  if (this.speedLimit.getValue() && d3 > this.maxSpeed.getValue()) {
                     this.method412(this.DyfdmL4() * this.maxSpeed.getValue() / d3);
                     this.method414(this.D0383() * this.maxSpeed.getValue() / d3);
                  }

                  var1.cancel();
                  mc.player.move(MovementType.SELF, mc.player.getVelocity());
               }
            }
         }
      }
   }

   private double DyfdmL4() {
      return Type071.method1552();
   }

   private void method412(double var1) {
      Type071.method1553(var1);
   }

   private double cry2dN3u() {
      return Type071.method1554();
   }

   private void method413(double var1) {
      Type071.method1555(var1);
   }

   private double D0383() {
      return Type071.fre9();
   }

   private void method414(double var1) {
      Type071.method1556(var1);
   }

   private double method1673() {
      if (this.field_5kyC) {
         return this.field_04a7I;
      } else {
         return this.JiE7R7h ? this.field_9pz6 : this.speed.getValue();
      }
   }

   private void method1674() {
      this.Br15 = this.field_65B1P4z;
      double d0 = Math.hypot(mc.player.getX() - mc.player.prevX, mc.player.getZ() - mc.player.prevZ);
      if (mc.player.getY() < this.infiniteMaxHeight.getValue()) {
         if (d0 * 72.0 < this.infiniteMinSpeed.getValue() && !this.lz9Kqg52) {
            this.lz9Kqg52 = true;
         }

         if (d0 * 72.0 > this.infiniteMaxSpeed.getValue() && this.lz9Kqg52) {
            this.lz9Kqg52 = false;
         }
      } else {
         this.lz9Kqg52 = true;
      }

      ElytraFlyModule elytraflymodule2;
      float f;
      if (this.lz9Kqg52) {
         ElytraFlyModule elytraflymodule = this;
         f = this.field_65B1P4z += 3.0F;
         elytraflymodule2 = elytraflymodule;
      } else {
         ElytraFlyModule elytraflymodule1 = this;
         f = this.field_65B1P4z -= 3.0F;
         elytraflymodule2 = elytraflymodule1;
      }

      elytraflymodule2.field_65B1P4z = f;
      this.field_65B1P4z = Type020.method475(this.field_65B1P4z, -40.0F, 40.0F);
   }

   public boolean method1518() {
      boolean flag;
      if (!mc.player.isFallFlying() && (!this.packet.getValue() || !this.field_7l7jW || mc.player.isOnGround()) && !this.hpx8T) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public class FireWorkTweak {
      boolean field_4U31M;

      @EventHandler
      public void onClientTick(ClientTickEvent var1) {
         if (!ClientModule.isClientUnavailable() && !var1.method180()) {
            if (!ElytraFlyModule.this.inventorySwap.getValue() || Type046.IJOI2()) {
               if (ClientAccess.mc.currentScreen == null) {
                  if (ElytraFlyModule.this.fireWorkBind.method1797()) {
                     if (!this.field_4U31M
                        && ElytraFlyModule.this.l3jCC1.passedMillis(ElytraFlyModule.this.delay.getInt())
                        && (!ClientAccess.mc.player.isUsingItem() || !ElytraFlyModule.this.usingPause.getValue())
                        && ElytraFlyModule.this.method1518()) {
                        ElytraFlyModule.this.method1666();
                        ElytraFlyModule.this.l3jCC1.reset();
                     }

                     this.field_4U31M = true;
                  } else {
                     this.field_4U31M = false;
                  }
               } else {
                  this.field_4U31M = false;
               }
            }
         }
      }
   }

   public enum Mode {
      Control,
      Boost,
      Bounce,
      Freeze,
      None,
      Rotation,
      Pitch;
   }
}
