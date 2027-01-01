package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.asm.accessors.IFireworkRocketEntity;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.KeybindSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PathingHelper;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.KeyboardInputEvent;
import dev.asahikawa.recovered.other.MoveEvent;
import dev.asahikawa.recovered.other.TravelEvent;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type053;
import dev.asahikawa.recovered.other.Type082;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.item.ElytraItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;

public class ElytraFlyPlusModule extends ClientModule {
   public static ElytraFlyPlusModule INSTANCE;
   public final EnumSetting<ElytraFlyPlusModule.Mode> mode = this.register(new EnumSetting<>("Mode", ElytraFlyPlusModule.Mode.CONTROL))
      .method334("Elytra control style: Control steers with the mouse, Vanilla rotates for you.");
   public final NumberSetting speed = this.register(new NumberSetting("Speed", 2.5, 0.1, 10.0, () -> this.mode.is(ElytraFlyPlusModule.Mode.CONTROL)))
      .method334("The horizontal flight speed.");
   public final BooleanSetting noMove = this.register(new BooleanSetting("NoMove", false, () -> this.mode.is(ElytraFlyPlusModule.Mode.VANILLA)))
      .method334("Prevent movement input changes while flying.");
   private final BooleanSetting sneakingFix = this.register(new BooleanSetting("SneakingFix", true))
      .method334("Fix the sneaking bug when the module is disabled.");
   private final BooleanSetting swapAlternative = this.register(new BooleanSetting("SwapAlternative", false))
      .method334("Use the whole inventory when swapping the elytra or fireworks.");
   private final BooleanSetting freeze = this.register(new BooleanSetting("Freeze", false)).method334("Freeze when you are not moving.");
   private final EnumSetting<ElytraFlyPlusModule.FreezeMode> freezeMode = this.register(
         new EnumSetting<>("FreezeMode", ElytraFlyPlusModule.FreezeMode.Static, this.freeze::getValue)
      )
      .method334("How the freeze is applied.");
   private final BooleanSetting noRotation = this.register(new BooleanSetting("NoRotation", true, this.freeze::getValue))
      .method334("Keep the previous rotation while frozen.");
   private final BooleanSetting packet = this.register(new BooleanSetting("Packet", false))
      .method334("Start flying with packets using the elytra from the inventory.");
   private final BooleanSetting grimV3 = this.register(new BooleanSetting("GrimV3", false, this.packet::getValue))
      .method334("Bypass packet elytra flight on 2b2t.org (Grim v3).");
   private final NumberSetting grimDelay = this.register(new NumberSetting("GrimDelay", 5.0, 0.0, 20.0, () -> {
      boolean flag;
      if (this.packet.getValue() && this.grimV3.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   })).method334("Delay in ticks between packet elytra starts in Grim mode.");
   private final BooleanSetting autoJump = this.register(new BooleanSetting("AutoJump", false)).method334("Auto jump when you are on the ground.");
   private final BooleanSetting autoFly = this.register(new BooleanSetting("AutoFly", false)).method334("Auto start flying when airborne.");
   private final BooleanSetting fireworks = this.register(new BooleanSetting("Fireworks", false)).method334("Use fireworks while flying.");
   private final NumberSetting delay = this.register(new NumberSetting("Delay", 4.0, 1.0, 40.0, () -> this.fireworks.getValue()))
      .method334("Delay in ticks between firework uses.");
   private final KeybindSetting fireWorkBind = this.register(new KeybindSetting("FireWorkBind", -1, this.fireworks::getValue))
      .method334("Key to use a firework manually.");
   private final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", false)).method334("Rotate the player automatically when moving.");
   private final NumberSetting flyPitch = this.register(new NumberSetting("FlyPitch", 0.0, -90.0, 90.0, this.rotate::getValue))
      .method334("Pitch used in Vanilla mode when moving horizontally.");
   private final NumberSetting rotateHold = this.register(new NumberSetting("RotateHold", 0, 0, 20, this.rotate::getValue))
      .method334("Ticks to keep rotating after the module is disabled.");
   private final Stopwatch field_4sqD71Ic = new Stopwatch();
   private boolean field_2EAqS;
   private float vY5tb06m;
   private float PvbP;
   private boolean PBg90Zx;
   private boolean d0jnOe;
   private boolean dLHLD;
   private boolean LH56;
   private float field_63NXS9Q;
   private float field_6iYl8Sf;
   private int jBRE1g2ek;
   private int field_9xGe5;
   private int field_8Xvr0;

   public ElytraFlyPlusModule() {
      super("ElytraFly+", "Allows you to fly freely using an elytra.", ClientModule.Category.Movement);
      this.setLocalizedName("鞘翅飞行+");
      INSTANCE = this;
      Frog.EVENT_BUS.subscribe(new ElytraFlyPlusModule.FireworkBindHandler());
      Frog.EVENT_BUS.subscribe(new ElytraFlyPlusModule.RotationHoldHandler());
   }

   @Override
   public String getInfo() {
      return this.mode.getValue().name();
   }

   @Override
   public void onEnable() {
      if (!isClientUnavailable()) {
         this.field_2EAqS = false;
         this.PBg90Zx = false;
         this.dLHLD = false;
         this.LH56 = false;
         this.jBRE1g2ek = 0;
         this.field_9xGe5 = 0;
         this.vY5tb06m = mc.player.getYaw();
         this.PvbP = 0.0F;
      }
   }

   @Override
   public void onDisable() {
      if (!isClientUnavailable()) {
         if (this.d0jnOe) {
            Frog.TIMER.method313();
            this.d0jnOe = false;
         }

         if (this.sneakingFix.getValue()) {
            mc.getNetworkHandler()
               .sendPacket(new ClientCommandC2SPacket(mc.player, net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode.RELEASE_SHIFT_KEY));
         }

         if (this.rotate.getValue() && this.method1518() && this.rotateHold.getInt() > 0) {
            this.field_8Xvr0 = this.rotateHold.getInt();
         }

         this.field_2EAqS = false;
         this.PBg90Zx = false;
      }
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!var1.method180() && !isClientUnavailable()) {
         this.jBRE1g2ek++;
         this.field_9xGe5++;
         this.dLHLD = false;
         if (this.d0jnOe && this.ZxNsPpo()) {
            Frog.TIMER.method313();
            this.d0jnOe = false;
         }

         this.method1507();
      }
   }

   private void method1507() {
      this.field_2EAqS = false;
      if (!mc.player.hasVehicle() && !mc.player.isClimbing() && !mc.player.isTouchingWater()) {
         ItemStack itemstack = mc.player.getEquippedStack(EquipmentSlot.CHEST);
         boolean flag1;
         if (itemstack.isOf(Items.ELYTRA) && ElytraItem.isUsable(itemstack)) {
            flag1 = true;
         } else {
            flag1 = false;
         }

         boolean flag = flag1;
         int i = -1;
         if (!flag && this.packet.getValue()) {
            i = this.method1511();
         }

         if (!flag) {
            if (i == -1) {
               this.PpIx();
            } else if (mc.player.isOnGround()) {
               if (this.autoJump.getValue()) {
                  mc.player.jump();
               }
            } else {
               if (this.rotate.getValue()) {
                  this.method1508();
               }

               if (!this.grimV3.getValue() || this.field_4sqD71Ic.passedMillis((long)(this.grimDelay.getValue() * 50.0))) {
                  this.field_4sqD71Ic.reset();
                  this.method1512(i);
                  this.method1510(this.grimV3.getValue());
                  this.field_2EAqS = true;
                  this.PpIx();
                  this.method1513(i);
               }
            }
         } else if (!mc.player.isOnGround()) {
            if (this.autoFly.getValue() && !mc.player.isFallFlying() && mc.player.checkFallFlying()) {
               this.method1510(false);
            }

            this.PpIx();
         } else {
            if (this.autoJump.getValue()) {
               mc.player.jump();
            }

            this.PpIx();
         }
      } else {
         this.PpIx();
      }
   }

   private void PpIx() {
      if (!this.method1518()) {
         this.vY5tb06m = mc.player.getYaw();
         this.PvbP = 0.0F;
      } else {
         if (this.rotate.getValue()) {
            this.method1508();
         }

         if (this.freeze.getValue() && !this.ZxNsPpo()) {
            boolean flag = mc.options.jumpKey.isPressed();
            boolean flag1 = mc.options.sneakKey.isPressed();
            if (flag == flag1) {
               return;
            }
         }

         if (this.fireworks.getValue() && !this.method1516() && this.jBRE1g2ek >= this.delay.getInt()) {
            this.method1514();
            this.jBRE1g2ek = 0;
         }
      }
   }

   private void method1508() {
      boolean flag = this.method1517();
      if (!flag) {
         boolean flag3 = mc.options.jumpKey.isPressed();
         boolean flag4 = mc.options.sneakKey.isPressed();
         if (this.mode.is(ElytraFlyPlusModule.Mode.VANILLA)) {
            if (flag3 && !flag4) {
               this.PvbP = -89.0F;
            } else if (flag4 && !flag3) {
               this.PvbP = 89.0F;
            } else {
               this.PBg90Zx = this.freeze.getValue();
            }

            this.method1509();
         } else if (flag3 && !flag4 || flag4 && !flag3) {
            this.PBg90Zx = this.freeze.getValue();
         }
      } else {
         boolean flag1 = mc.options.jumpKey.isPressed();
         boolean flag2 = mc.options.sneakKey.isPressed();
         if (!this.mode.is(ElytraFlyPlusModule.Mode.VANILLA)) {
            this.PBg90Zx = this.freeze.getValue();
         } else {
            if (flag1 && !flag2) {
               this.PvbP = -45.0F;
            } else if (flag2 && !flag1) {
               this.PvbP = 45.0F;
            } else {
               this.PvbP = this.flyPitch.getFloat();
            }

            this.vY5tb06m = SprintModule.method918(mc.player.getYaw());
            this.method1509();
         }
      }
   }

   private void method1509() {
      if (this.PBg90Zx) {
         if (this.noRotation.getValue()) {
            this.dLHLD = true;
         }
      } else {
         this.field_9xGe5 = 0;
         this.dLHLD = true;
      }
   }

   @EventHandler(priority = 1000)
   public void method359(Type053 var1) {
      if (!isClientUnavailable() && this.dLHLD) {
         var1.method398(this.vY5tb06m);
         var1.method399(MathHelper.clamp(this.PvbP, -90.0F, 90.0F));
         this.dLHLD = false;
      }
   }

   @EventHandler
   public void onTravel(TravelEvent var1) {
      if (!isClientUnavailable()) {
         if (var1.method181()) {
            if (this.dLHLD && this.method1518()) {
               this.field_63NXS9Q = mc.player.getYaw();
               this.field_6iYl8Sf = mc.player.getPitch();
               mc.player.setYaw(this.vY5tb06m);
               mc.player.setPitch(MathHelper.clamp(this.PvbP, -90.0F, 90.0F));
               this.LH56 = true;
            }

            if (!PathingHelper.method293() && this.PBg90Zx) {
               if (this.freezeMode.is(ElytraFlyPlusModule.FreezeMode.Static)) {
                  this.PBg90Zx = false;
                  var1.cancel();
               } else if (this.freezeMode.is(ElytraFlyPlusModule.FreezeMode.Tick)) {
                  this.PBg90Zx = false;
                  if (this.field_9xGe5 >= 20) {
                     this.field_9xGe5 = 0;
                  } else {
                     var1.cancel();
                  }
               }
            }
         } else if (this.LH56) {
            this.LH56 = false;
            mc.player.setYaw(this.field_63NXS9Q);
            mc.player.setPitch(this.field_6iYl8Sf);
         }
      }
   }

   @EventHandler
   public void onMove(MoveEvent var1) {
      if (this.d0jnOe) {
         Frog.TIMER.method313();
         this.d0jnOe = false;
      }

      if (!isClientUnavailable() && !PathingHelper.method293() && this.PBg90Zx) {
         this.PBg90Zx = false;
         if (this.freezeMode.is(ElytraFlyPlusModule.FreezeMode.Timer)) {
            Frog.TIMER.fre9(0.1F);
            this.d0jnOe = true;
         }
      }
   }

   @EventHandler
   public void onKeyboardInput(KeyboardInputEvent var1) {
      if (!isClientUnavailable()) {
         if (this.mode.is(ElytraFlyPlusModule.Mode.VANILLA) && this.noMove.getValue() && this.method1518()) {
            mc.player.input.movementSideways = 0.0F;
            mc.player.input.movementForward = 0.0F;
         }
      }
   }

   private void method1510(boolean var1) {
      mc.getNetworkHandler()
         .sendPacket(new ClientCommandC2SPacket(mc.player, net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode.START_FALL_FLYING));
      if (var1) {
         mc.player.startFallFlying();
      }
   }

   private int method1511() {
      byte b1;
      if (this.swapAlternative.getValue()) {
         b1 = 36;
      } else {
         b1 = 9;
      }

      byte b0 = b1;

      for (int i = 0; i < b0; i++) {
         if (mc.player.getInventory().getStack(i).getItem() instanceof ElytraItem) {
            return i;
         }
      }

      return -1;
   }

   private void method1512(int var1) {
      int i = mc.player.currentScreenHandler.syncId;
      if (var1 >= 9) {
         mc.interactionManager.clickSlot(i, var1, 8, SlotActionType.SWAP, mc.player);
         mc.interactionManager.clickSlot(i, 6, 8, SlotActionType.SWAP, mc.player);
      } else {
         mc.interactionManager.clickSlot(i, 6, var1, SlotActionType.SWAP, mc.player);
      }
   }

   private void method1513(int var1) {
      int i = mc.player.currentScreenHandler.syncId;
      if (var1 >= 9) {
         mc.interactionManager.clickSlot(i, 6, 8, SlotActionType.SWAP, mc.player);
         mc.interactionManager.clickSlot(i, var1, 8, SlotActionType.SWAP, mc.player);
      } else {
         mc.interactionManager.clickSlot(i, 6, var1, SlotActionType.SWAP, mc.player);
      }
   }

   private void method1514() {
      byte b1;
      if (this.swapAlternative.getValue()) {
         b1 = 36;
      } else {
         b1 = 9;
      }

      byte b0 = b1;
      int i = -1;

      for (int j = 0; j < b0; j++) {
         if (mc.player.getInventory().getStack(j).getItem() == Items.FIREWORK_ROCKET) {
            i = j;
            break;
         }
      }

      if (i != -1) {
         if (i >= 9) {
            int k = mc.player.getInventory().selectedSlot;
            Type082.fre9(i, k);
            this.method1515();
            Type082.fre9(i, k);
            Type046.method947();
         } else {
            int l = mc.player.getInventory().selectedSlot;
            Type082.fre9(i);
            this.method1515();
            Type082.fre9(l);
         }
      }
   }

   private void method1515() {
      method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582()));
   }

   private boolean method1516() {
      for (Entity entity : mc.world.getEntities()) {
         if (entity instanceof FireworkRocketEntity fireworkrocketentity) {
            IFireworkRocketEntity ifireworkrocketentity = (IFireworkRocketEntity)fireworkrocketentity;
            if (ifireworkrocketentity.hookWasShotByEntity() && ifireworkrocketentity.getShooter() == mc.player) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean method1517() {
      boolean flag;
      if (!mc.options.forwardKey.isPressed() && !mc.options.backKey.isPressed() && !mc.options.leftKey.isPressed() && !mc.options.rightKey.isPressed()) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   private boolean ZxNsPpo() {
      boolean flag;
      if (!this.method1517() && !mc.options.jumpKey.isPressed() && !mc.options.sneakKey.isPressed()) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   private boolean method1518() {
      boolean flag;
      if (!mc.player.isFallFlying() && (!this.field_2EAqS || this.grimV3.getValue())) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public static class FireworkBindHandler {
      private boolean S33CHmh3h;

      @EventHandler
      public void onClientTick(ClientTickEvent var1) {
         if (!var1.method180() && !ClientModule.isClientUnavailable() && ElytraFlyPlusModule.mc.currentScreen == null) {
            ElytraFlyPlusModule elytraflyplusmodule = ElytraFlyPlusModule.INSTANCE;
            if (elytraflyplusmodule != null
               && elytraflyplusmodule.isEnabled()
               && elytraflyplusmodule.fireworks.getValue()
               && elytraflyplusmodule.fireWorkBind.method1797()) {
               if (!this.S33CHmh3h && elytraflyplusmodule.jBRE1g2ek >= elytraflyplusmodule.delay.getInt() && elytraflyplusmodule.method1518()) {
                  elytraflyplusmodule.method1514();
                  elytraflyplusmodule.jBRE1g2ek = 0;
               }

               this.S33CHmh3h = true;
            } else {
               this.S33CHmh3h = false;
            }
         } else {
            this.S33CHmh3h = false;
         }
      }
   }

   public enum FreezeMode {
      Static,
      Timer,
      Tick;
   }

   public enum Mode {
      CONTROL,
      VANILLA;
   }

   public static class RotationHoldHandler {
      @EventHandler
      public void onClientTick(ClientTickEvent var1) {
         if (!var1.method180() && !ClientModule.isClientUnavailable()) {
            ElytraFlyPlusModule elytraflyplusmodule = ElytraFlyPlusModule.INSTANCE;
            if (elytraflyplusmodule != null && !elytraflyplusmodule.isEnabled() && elytraflyplusmodule.field_8Xvr0 > 0) {
               elytraflyplusmodule.method1508();
               elytraflyplusmodule.field_8Xvr0--;
            }
         }
      }
   }
}
