package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.asm.accessors.IPlayerMoveC2SPacket;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.Enum054;
import dev.asahikawa.recovered.other.Event062;
import dev.asahikawa.recovered.other.RenderTickEvent;
import dev.asahikawa.recovered.other.Type020;
import dev.asahikawa.recovered.other.Type036;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type059;
import dev.asahikawa.recovered.other.Type071;
import dev.asahikawa.recovered.other.Type082;
import java.awt.Color;
import java.util.ArrayList;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.OnGroundOnly;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class MaceAuraModule extends ClientModule {
   private static final double[] g1KpQEE5 = new double[]{0.4199999868869781, 0.7531999805212017, 0.9999957640154541, 1.1661092609382138};
   private static final double ZV2p2I = 0.25;
   public static MaceAuraModule INSTANCE;
   private final NumberSetting targetRange;
   private final NumberSetting attackRange;
   private final NumberSetting triggerDistance;
   private final NumberSetting lagbackDistance;
   private final NumberSetting spoofHeight;
   private final NumberSetting cooldownTicks;
   private final BooleanSetting timer;
   private final NumberSetting timerSpeed;
   private final BooleanSetting maceOnly;
   private final BooleanSetting silent;
   private final EnumSetting<MaceAuraModule.RenderMode> renderMode;
   private final ColorSetting silentPlayerBox;
   private final BooleanSetting inventorySwap;
   private final BooleanSetting onlyFalling;
   private final BooleanSetting onlyAir;
   private final BooleanSetting autoAttack;
   private final BooleanSetting set;
   private final BooleanSetting groundSpoof;
   private final BooleanSetting attackPull;
   private final EnumSetting<MaceAuraModule.LagMode> lagMode;
   private final NumberSetting delay;
   private final NumberSetting delayUntilSwitch;
   private final NumberSetting lagDelay;
   private final NumberSetting delayUntilAttack;
   private final NumberSetting setRange;
   private final NumberSetting lagFly;
   private final NumberSetting smartXZ;
   private final NumberSetting smartUp;
   private final NumberSetting smartDown;
   private final NumberSetting smartDist;
   private final BooleanSetting noWait;
   private final EnumSetting<Enum054> swing;
   private PlayerEntity field_7F360447;
   private Vec3d field_3KKr;
   private Vec3d field_2b5lQwk;
   private int field_5500;
   private boolean OkICGu5Z;
   private final Stopwatch S4L3WhG = new Stopwatch();
   private final Stopwatch field_9dA9Vg = new Stopwatch();
   private int bn1WnXi3;
   private boolean o0ZgYP;
   private boolean Rb5J0;
   private boolean gXu7szz9;
   private boolean field_2G7G88M3;
   private PlayerEntity ZvW31Ncb4;
   private Vec3d field_9skGm;
   private boolean zRRo;
   private boolean E7rCAUN0;
   private float j4DQnW2D;
   private float TzqXvymk3;
   private float tpcV;
   private float field_31Zk;

   public MaceAuraModule() {
      super("MaceAura", ClientModule.Category.Combat);
      this.targetRange = this.register(new NumberSetting("TargetRange", 5.0, 1.0, 8.0, 0.1));
      this.attackRange = this.register(new NumberSetting("AttackRange", 3.0, 1.0, 8.0, 0.1));
      this.triggerDistance = this.register(new NumberSetting("TriggerDistance", 2.0, 0.1, 20.0, 0.1));
      this.lagbackDistance = this.register(new NumberSetting("LagbackDistance", 5.0, 0.0, 10.0, 0.1));
      this.spoofHeight = this.register(new NumberSetting("SpoofHeight", 25.0, 0.0, 2000.0, 0.1));
      this.cooldownTicks = this.register(new NumberSetting("CooldownTicks", 3, 0, 20));
      this.timer = this.register(new BooleanSetting("Timer", false).method1830());
      this.timerSpeed = this.register(new NumberSetting("TimerSpeed", 2.0, 1.0, 100.0, 0.1, () -> this.timer.Fuhpk()).suffix("x"));
      this.maceOnly = this.register(new BooleanSetting("MaceOnly", true));
      this.silent = this.register(new BooleanSetting("Silent", false));
      this.renderMode = this.register(new EnumSetting<>("RenderMode", MaceAuraModule.RenderMode.Normal));
      this.silentPlayerBox = this.register(
         new ColorSetting("SilentPlayerBox", new Color(255, 80, 80, 180), () -> this.renderMode.is(MaceAuraModule.RenderMode.Silent))
      );
      this.inventorySwap = this.register(new BooleanSetting("InventorySwap", false, () -> this.silent.getValue()));
      this.onlyFalling = this.register(new BooleanSetting("OnlyFalling", true));
      this.onlyAir = this.register(new BooleanSetting("OnlyAir", true));
      this.autoAttack = this.register(new BooleanSetting("AutoAttack", true));
      this.set = this.register(new BooleanSetting("Set", false).method1830());
      this.groundSpoof = this.register(new BooleanSetting("GroundSpoof", true, () -> this.set.Fuhpk()));
      this.attackPull = this.register(new BooleanSetting("AttackPull", false, () -> this.set.Fuhpk()));
      this.lagMode = this.register(new EnumSetting<>("LagMode", MaceAuraModule.LagMode.Fly, () -> this.set.Fuhpk()));
      this.delay = this.register(new NumberSetting("Delay", 400.0, 100.0, 3000.0, 10.0, () -> this.set.Fuhpk()).suffix("ms"));
      this.delayUntilSwitch = this.register(new NumberSetting("DelayUntilSwitch", 50.0, 0.0, 1000.0, 10.0, () -> this.set.Fuhpk()).suffix("ms"));
      this.lagDelay = this.register(new NumberSetting("LagDelay", 80.0, 0.0, 1000.0, 10.0, () -> this.set.Fuhpk()).suffix("ms"));
      this.delayUntilAttack = this.register(new NumberSetting("DelayUntilAttack", 80.0, 0.0, 1000.0, 10.0, () -> this.set.Fuhpk()).suffix("ms"));
      this.setRange = this.register(new NumberSetting("SetRange", 5.0, 1.0, 10.0, 0.1, () -> this.set.Fuhpk()));
      this.lagFly = this.register(new NumberSetting("LagFly", 4.0, 0.1, 10.0, 0.1, () -> {
         boolean flag;
         if (this.set.Fuhpk() && this.lagMode.is(MaceAuraModule.LagMode.Fly)) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      }));
      this.smartXZ = this.register(new NumberSetting("SmartXZ", 3.0, 0.0, 10.0, 0.1, () -> {
         boolean flag;
         if (this.set.Fuhpk() && this.lagMode.is(MaceAuraModule.LagMode.Smart)) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      }));
      this.smartUp = this.register(new NumberSetting("SmartUp", 3.0, 0.0, 10.0, 0.1, () -> {
         boolean flag;
         if (this.set.Fuhpk() && this.lagMode.is(MaceAuraModule.LagMode.Smart)) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      }));
      this.smartDown = this.register(new NumberSetting("SmartDown", 3.0, 0.0, 10.0, 0.1, () -> {
         boolean flag;
         if (this.set.Fuhpk() && this.lagMode.is(MaceAuraModule.LagMode.Smart)) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      }));
      this.smartDist = this.register(new NumberSetting("SmartDist", 2.0, 0.0, 10.0, 0.1, () -> {
         boolean flag;
         if (this.set.Fuhpk() && this.lagMode.is(MaceAuraModule.LagMode.Smart)) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      }));
      this.noWait = this.register(new BooleanSetting("NoWait", false));
      this.swing = this.register(new EnumSetting<>("Swing", Enum054.All));
      this.setLocalizedName("风锤光环");
      INSTANCE = this;
   }

   @Override
   public void onEnable() {
      this.method452();
      this.field_2G7G88M3 = false;
      this.field_9skGm = null;
      this.zRRo = false;
      this.E7rCAUN0 = false;
      this.method467();
   }

   @Override
   public String getInfo() {
      String s;
      if (this.field_7F360447 == null) {
         s = null;
      } else {
         s = this.field_7F360447.getName().getString();
      }

      return s;
   }

   @Override
   public void onDisable() {
      this.field_7F360447 = null;
      this.field_3KKr = null;
      this.field_2b5lQwk = null;
      this.field_5500 = 0;
      this.OkICGu5Z = false;
      this.method452();
      this.field_2G7G88M3 = false;
      this.field_9skGm = null;
      this.zRRo = false;
      this.E7rCAUN0 = false;
   }

   @EventHandler
   public void onRenderTick(RenderTickEvent var1) {
      if (this.timer.getValue() && this.OkICGu5Z) {
         var1.fre9(this.timerSpeed.getFloat());
      }
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!var1.method180() && !isClientUnavailable()) {
         if (this.field_5500 > 0) {
            this.field_5500--;
         }

         this.method460();
         this.method459();
         if (this.set.getValue()) {
            this.method446();
         } else if (this.bn1WnXi3 != 0 || this.ZvW31Ncb4 != null || this.gXu7szz9) {
            this.method452();
         }

         this.field_7F360447 = Type036.method769(this.targetRange.getValue());
         if (this.field_7F360447 != null) {
            if (this.autoAttack.getValue() && this.OkICGu5Z && this.method468(this.field_7F360447) && this.method469()) {
               if (this.set.getValue() && this.attackPull.getValue()) {
                  this.method448();
               }

               if (this.field_3KKr != null) {
                  this.method445(this.field_3KKr);
                  return;
               }
            }

            if (!this.maceOnly.getValue() || this.mjpWvKTPb()) {
               if (this.onlyAir.getValue() && mc.player.isOnGround()) {
                  this.method473();
               } else if (!mc.player.isSwimming() && !mc.player.isClimbing() && !mc.player.isRiding()) {
                  if ((!this.onlyFalling.getValue() || !(mc.player.getVelocity().y >= 0.0))
                     && this.field_3KKr != null
                     && !(this.field_3KKr.y - mc.player.getY() < this.triggerDistance.getValue())
                     && this.field_5500 <= 0) {
                     if (this.lagbackDistance.getValue() > 0.0) {
                        double d0 = mc.player.distanceTo(this.field_7F360447);
                        if (d0 > this.lagbackDistance.getValue()) {
                           return;
                        }
                     }

                     if (this.method470() && this.method444()) {
                        this.field_5500 = this.cooldownTicks.getInt();
                     }
                  }
               } else {
                  this.method473();
               }
            }
         }
      }
   }

   private boolean method444() {
      Vec3d vec3d = this.field_3KKr;
      if (vec3d == null) {
         return false;
      }

      if (!this.noWait.getValue() && mc.player.getAttackCooldownProgress(0.5F) < 1.0F) {
         return false;
      }

      this.method445(vec3d);
      return true;
   }

   private void method445(Vec3d var1) {
      this.field_2G7G88M3 = true;

      try {
         this.method454(var1);
         mc.player.setPosition(var1.x, var1.y, var1.z);
         mc.player.setVelocity(mc.player.getVelocity().x, 0.0, mc.player.getVelocity().z);
         mc.player.fallDistance = 0.0F;
         this.method473();
         this.field_5500 = this.cooldownTicks.getInt();
         if (this.set.getValue()) {
            this.method452();
         }
      } finally {
         this.field_2G7G88M3 = false;
      }
   }

   @EventHandler
   public void onPacketEventSend(PacketEvent.Send var1) {
      if (!isClientUnavailable() && this.set.getValue() && this.groundSpoof.getValue() && var1.getPacket() instanceof PlayerMoveC2SPacket) {
         PlayerMoveC2SPacket playermovec2spacket = (PlayerMoveC2SPacket)var1.getPacket();
         if (playermovec2spacket.isOnGround()) {
            ((IPlayerMoveC2SPacket)playermovec2spacket).setOnGround(false);
         }
      }
   }

   private void method446() {
      if (this.gXu7szz9 && mc.player.isOnGround() && this.bn1WnXi3 == 0) {
         this.gXu7szz9 = false;
         this.S4L3WhG.reset();
      }

      PlayerEntity playerentity = this.method453(this.setRange.getValue());
      if (playerentity == null) {
         this.method451();
      } else if (this.bn1WnXi3 == 0) {
         if (!this.gXu7szz9 && !this.OkICGu5Z && this.field_5500 <= 0 && this.S4L3WhG.passedMillis(this.delay.getInt()) && this.method448()) {
            this.ZvW31Ncb4 = playerentity;
            this.gXu7szz9 = true;
            this.field_9dA9Vg.reset();
            this.o0ZgYP = false;
            this.Rb5J0 = false;
            this.bn1WnXi3 = 1;
         }
      } else {
         if (!this.o0ZgYP && this.field_9dA9Vg.passedMillis(this.delayUntilSwitch.getInt())) {
            int i = Type082.method1709(Items.MACE);
            if (i != -1 && mc.player.getInventory().selectedSlot != i) {
               mc.player.getInventory().selectedSlot = i;
               mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(i));
            }

            this.o0ZgYP = true;
         }

         if (!this.Rb5J0 && this.field_9dA9Vg.passedMillis(this.lagDelay.getInt())) {
            this.method447();
            this.Rb5J0 = true;
         }

         if (this.field_9dA9Vg.passedMillis(this.delayUntilAttack.getInt())) {
            if (this.OkICGu5Z && this.ZvW31Ncb4 != null && this.ZvW31Ncb4.isAlive() && mc.player.distanceTo(this.ZvW31Ncb4) <= this.setRange.getValue()) {
               mc.player.networkHandler.sendPacket(PlayerInteractEntityC2SPacket.attack(this.ZvW31Ncb4, mc.player.isSneaking()));
               mc.player.networkHandler.sendPacket(new HandSwingC2SPacket(Hand.MAIN_HAND));
               Vec3d vec3d = this.field_3KKr;
               if (vec3d != null) {
                  this.method445(vec3d);
                  return;
               }
            }

            this.method451();
         }
      }
   }

   private void method447() {
      switch ((MaceAuraModule.LagMode)this.lagMode.getValue()) {
         case Smart:
            ArrayList<BlockPos> arraylist = new ArrayList();

            for (double d0 = mc.player.getX() - this.smartXZ.getValue(); d0 < mc.player.getX() + this.smartXZ.getValue(); d0++) {
               for (double d1 = mc.player.getZ() - this.smartXZ.getValue(); d1 < mc.player.getZ() + this.smartXZ.getValue(); d1++) {
                  for (double d2 = mc.player.getY() - this.smartDown.getValue(); d2 < mc.player.getY() + this.smartUp.getValue(); d2++) {
                     arraylist.add(BlockPos.ofFloored(d0, d2, d1));
                  }
               }
            }

            double d4 = Double.MAX_VALUE;
            BlockPos blockpos = null;

            for (BlockPos blockpos1 : arraylist) {
               if (this.method449(blockpos1)) {
                  float f = MathHelper.sqrt((float)mc.player.squaredDistanceTo(blockpos1.toCenterPos().add(0.0, -0.5, 0.0)));
                  if (f >= this.smartDist.getValue()) {
                     double d3 = mc.player.squaredDistanceTo(blockpos1.toCenterPos());
                     if (d3 < d4) {
                        d4 = d3;
                        blockpos = blockpos1;
                     }
                  }
               }
            }

            if (blockpos != null) {
               this.method450(blockpos.getX() + 0.5, blockpos.getY(), blockpos.getZ() + 0.5, false);
            }
            break;
         case Invalid:
            for (int i = 0; i < 20; i++) {
               this.method450(mc.player.getX(), mc.player.getY() + 1337.0, mc.player.getZ(), false);
            }
            break;
         case TrollHack:
            this.method450(mc.player.getX(), mc.player.getY() + 2.3400880035762786, mc.player.getZ(), false);
            break;
         case ToVoid:
            this.method450(mc.player.getX(), -70.0, mc.player.getZ(), false);
            break;
         case ToVoid2:
            this.method450(mc.player.getX(), -7.0, mc.player.getZ(), false);
            break;
         case Normal:
            this.method450(mc.player.getX(), mc.player.getY() + 1.9, mc.player.getZ(), false);
            break;
         case Rotation:
            mc.player.networkHandler.sendPacket(new LookAndOnGround(-180.0F, -90.0F, false));
            mc.player.networkHandler.sendPacket(new LookAndOnGround(180.0F, 90.0F, false));
            break;
         case Fly:
            this.method450(mc.player.getX(), mc.player.getY() + this.lagFly.getValue(), mc.player.getZ(), false);
            break;
         case Glide:
            this.method450(mc.player.getX(), mc.player.getY() + 1.1001, mc.player.getZ(), false);
            this.method450(mc.player.getX(), mc.player.getY() + 1.0605, mc.player.getZ(), false);
            this.method450(mc.player.getX(), mc.player.getY() + 1.0802, mc.player.getZ(), false);
            this.method450(mc.player.getX(), mc.player.getY() + 1.1127, mc.player.getZ(), false);
      }
   }

   private boolean method448() {
      boolean flag = false;
      int i;
      if (mc.player.getMainHandStack().getItem() == Items.WIND_CHARGE) {
         i = mc.player.getInventory().selectedSlot;
      } else {
         int j = Type082.method1709(Items.WIND_CHARGE);
         if (j != -1) {
            i = j;
         } else {
            int k = Type082.method1732(Items.WIND_CHARGE);
            if (k == -1) {
               return false;
            }

            i = k;
            flag = true;
         }
      }

      float f = mc.player.getYaw();
      Frog.ROTATION.method1562(f, 90.0F);
      if (mc.player.getMainHandStack().getItem() == Items.WIND_CHARGE) {
         mc.player.networkHandler.sendPacket(new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, 0, f, 90.0F));
         mc.player.swingHand(Hand.MAIN_HAND);
      } else if (flag) {
         Type082.fre9(i, mc.player.getInventory().selectedSlot);
         mc.player.networkHandler.sendPacket(new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, 0, f, 90.0F));
         mc.player.swingHand(Hand.MAIN_HAND);
         Type082.fre9(i, mc.player.getInventory().selectedSlot);
         Type046.method947();
      } else {
         int l = mc.player.getInventory().selectedSlot;
         Type082.fre9(i);
         mc.player.networkHandler.sendPacket(new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, 0, f, 90.0F));
         mc.player.swingHand(Hand.MAIN_HAND);
         Type082.fre9(l);
      }

      Frog.ROTATION.method1559();
      return true;
   }

   private boolean method449(BlockPos var1) {
      boolean flag;
      if (mc.world.getBlockState(var1).isAir() && mc.world.getBlockState(var1.up()).isAir()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private void method450(double var1, double var3, double var5, boolean var7) {
      mc.player.networkHandler.sendPacket(new PositionAndOnGround(var1, var3, var5, var7));
   }

   private void method451() {
      this.bn1WnXi3 = 0;
      this.o0ZgYP = false;
      this.Rb5J0 = false;
      this.ZvW31Ncb4 = null;
      this.S4L3WhG.reset();
   }

   private void method452() {
      this.method451();
      this.gXu7szz9 = false;
   }

   private PlayerEntity method453(double var1) {
      PlayerEntity playerentity = null;
      double d0 = Double.MAX_VALUE;

      for (PlayerEntity playerentity1 : mc.world.getPlayers()) {
         if (playerentity1 != mc.player && playerentity1.isAlive() && !Frog.FRIEND.method1585(playerentity1)) {
            double d1 = mc.player.distanceTo(playerentity1);
            if (d1 <= var1 && d1 < d0) {
               d0 = d1;
               playerentity = playerentity1;
            }
         }
      }

      return playerentity;
   }

   private void method454(Vec3d var1) {
      double d0 = mc.player.getX();
      double d1 = mc.player.getY();
      double d2 = mc.player.getZ();

      for (double d3 : g1KpQEE5) {
         this.method457(d0, d1 + d3, d2);
      }

      Vec3d vec3d = new Vec3d(d0, d1 + g1KpQEE5[g1KpQEE5.length - 1], d2);
      this.method455(vec3d, var1);
      Vec3d vec3d1 = new Vec3d(var1.x, var1.y + this.spoofHeight.getValue(), var1.z);
      this.method456(vec3d, vec3d1);
      this.method458(vec3d1.x, vec3d1.y, vec3d1.z, false);
      this.method456(vec3d1, var1);
      this.method458(var1.x, var1.y, var1.z, true);
   }

   private void method455(Vec3d var1, Vec3d var2) {
      double d0 = var1.x;
      double d1 = var1.z;
      double d2 = var1.y;

      while (Math.abs(d0 - var2.x) > 0.25) {
         double d5;
         double d6;
         if (d0 > var2.x) {
            double d3 = d0;
            d6 = -0.25;
            d5 = d3;
         } else {
            double d4 = d0;
            d6 = 0.25;
            d5 = d4;
         }

         d0 = d5 + d6;
         this.method457(d0, d2, d1);
      }

      while (Math.abs(d1 - var2.z) > 0.25) {
         double d9;
         double d10;
         if (d1 > var2.z) {
            double d7 = d1;
            d10 = -0.25;
            d9 = d7;
         } else {
            double d8 = d1;
            d10 = 0.25;
            d9 = d8;
         }

         d1 = d9 + d10;
         this.method457(d0, d2, d1);
      }

      if (d0 != var2.x || d1 != var2.z) {
         this.method457(var2.x, d2, var2.z);
      }
   }

   private void method456(Vec3d var1, Vec3d var2) {
      int i = (int)Math.ceil(var1.distanceTo(var2) / 10.0) - 1;

      for (int j = 0; j < i; j++) {
         mc.player.networkHandler.sendPacket(new OnGroundOnly(true));
      }
   }

   private void method457(double var1, double var3, double var5) {
      mc.player.networkHandler.sendPacket(new PositionAndOnGround(var1, var3, var5, false));
   }

   private void method458(double var1, double var3, double var5, boolean var7) {
      mc.player.networkHandler.sendPacket(new Full(var1, var3, var5, mc.player.getYaw(), mc.player.getPitch(), var7));
   }

   private void method459() {
      if (!mc.player.isSwimming() && !mc.player.isClimbing() && !mc.player.isRiding()) {
         if (mc.player.isOnGround() || mc.player.getVelocity().y >= 0.0) {
            this.field_2b5lQwk = mc.player.getPos();
            this.OkICGu5Z = false;
         } else if (!this.OkICGu5Z) {
            this.OkICGu5Z = true;
            MaceAuraModule maceauramodule2;
            Vec3d vec3d;
            if (this.field_2b5lQwk != null) {
               MaceAuraModule maceauramodule = this;
               vec3d = this.field_2b5lQwk;
               maceauramodule2 = maceauramodule;
            } else {
               MaceAuraModule maceauramodule1 = this;
               vec3d = mc.player.getPos();
               maceauramodule2 = maceauramodule1;
            }

            maceauramodule2.field_3KKr = vec3d;
            if (this.renderMode.is(MaceAuraModule.RenderMode.Silent)) {
               this.field_9skGm = this.field_3KKr.add(0.0, mc.player.getEyeHeight(mc.player.getPose()), 0.0);
               this.method467();
            }
         }
      } else {
         this.field_2b5lQwk = mc.player.getPos();
         this.method473();
      }
   }

   private void method460() {
      if (!this.renderMode.is(MaceAuraModule.RenderMode.Silent)) {
         this.zRRo = false;
         this.E7rCAUN0 = false;
      } else {
         if (Type071.method1546()) {
            if (!this.zRRo) {
               this.zRRo = true;
               this.ESCSRJOu();
            }
         } else {
            this.zRRo = false;
         }

         boolean flag1;
         if (ElytraFlyModule.INSTANCE != null && ElytraFlyModule.INSTANCE.isEnabled() && ElytraFlyModule.INSTANCE.method1518()) {
            flag1 = true;
         } else {
            flag1 = false;
         }

         boolean flag = flag1;
         if (flag) {
            if (!this.E7rCAUN0) {
               this.E7rCAUN0 = true;
               this.ESCSRJOu();
            }
         } else {
            this.E7rCAUN0 = false;
         }
      }
   }

   private void ESCSRJOu() {
      if (this.OkICGu5Z && this.field_3KKr != null) {
         this.method445(this.field_3KKr);
      }
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      if (this.P5BRdkx()) {
         Type059.method1430(var1, mc.player.getBoundingBox(), this.silentPlayerBox.getValue());
      }

      this.tpcV = this.j4DQnW2D;
      this.field_31Zk = this.TzqXvymk3;
   }

   @EventHandler
   public void method369(Event062 var1) {
      if (this.P5BRdkx()) {
         this.j4DQnW2D = (float)(this.j4DQnW2D + var1.method1477() * 0.15F);
         this.TzqXvymk3 = MathHelper.clamp((float)(this.TzqXvymk3 + var1.jfQSmAs() * 0.15F), -90.0F, 90.0F);
         var1.cancel();
      }
   }

   public boolean P5BRdkx() {
      boolean flag;
      if (this.isEnabled() && this.renderMode.is(MaceAuraModule.RenderMode.Silent) && this.OkICGu5Z && this.field_9skGm != null && this.method463()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public boolean method461() {
      boolean flag;
      if (this.isEnabled() && this.OkICGu5Z && this.field_7F360447 != null && Type036.method768(this.field_7F360447)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private boolean method462(Entity var1) {
      if (!Type036.method768(var1)) {
         return false;
      }

      Vec3d vec3d = this.method25(var1);
      double d0 = mc.player.getX() - vec3d.x;
      double d1 = mc.player.getZ() - vec3d.z;
      boolean flag;
      if (d0 * d0 + d1 * d1 <= this.attackRange.getValue() * this.attackRange.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private boolean method463() {
      for (PlayerEntity playerentity : mc.world.getPlayers()) {
         if (this.method462(playerentity)) {
            return true;
         }
      }

      return false;
   }

   public Vec3d method464() {
      return this.field_9skGm;
   }

   public float method465() {
      return MathHelper.lerpAngleDegrees(mc.getRenderTickCounter().getTickDelta(true), this.tpcV, this.j4DQnW2D);
   }

   public float method466() {
      return MathHelper.lerpAngleDegrees(mc.getRenderTickCounter().getTickDelta(true), this.field_31Zk, this.TzqXvymk3);
   }

   private void method467() {
      if (mc.player != null) {
         this.j4DQnW2D = mc.player.getYaw();
         this.TzqXvymk3 = mc.player.getPitch();
         this.tpcV = this.j4DQnW2D;
         this.field_31Zk = this.TzqXvymk3;
      }
   }

   private boolean mjpWvKTPb() {
      if (mc.player.getMainHandStack().getItem() == Items.MACE) {
         return true;
      }

      boolean flag;
      if (this.silent.getValue() && this.method405() != -1) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private boolean method468(Entity var1) {
      if (!Type036.method768(var1)) {
         return false;
      }

      Vec3d vec3d = this.method25(var1);
      boolean flag;
      if (mc.player.getEyePos().distanceTo(vec3d) <= this.attackRange.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private Vec3d method25(Entity var1) {
      return Type020.method490(mc.player.getEyePos(), var1.getBoundingBox());
   }

   private boolean method469() {
      int i = mc.player.getInventory().selectedSlot;
      int j = this.method405();
      boolean flag = false;
      Vec3d vec3d = this.method25(this.field_7F360447);
      if (mc.player.getMainHandStack().getItem() != Items.MACE) {
         if (!this.silent.getValue() || j == -1) {
            return false;
         }

         this.cry2dN3u(j);
         flag = true;
      }

      Frog.ROTATION.method1560(vec3d);
      mc.player.networkHandler.sendPacket(PlayerInteractEntityC2SPacket.attack(this.field_7F360447, mc.player.isSneaking()));
      mc.player.swingHand(Hand.MAIN_HAND);
      Type046.method946(Hand.MAIN_HAND, this.swing.getValue());
      Frog.ROTATION.method1559();
      if (flag) {
         if (this.inventorySwap.getValue()) {
            this.cry2dN3u(j);
            Type046.method947();
         } else {
            Type082.fre9(i);
         }
      }

      return true;
   }

   private boolean method470() {
      long i = this.method471();
      boolean flag;
      if (i != Long.MAX_VALUE && i <= 42 + this.method472()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private long method471() {
      if (mc.player.getVelocity().y >= 0.0) {
         return Long.MAX_VALUE;
      }

      Vec3d vec3d = mc.player.getPos().add(0.0, 0.01, 0.0);
      RaycastContext raycastcontext = new RaycastContext(vec3d, vec3d.add(0.0, -256.0, 0.0), ShapeType.COLLIDER, FluidHandling.WATER, mc.player);
      BlockHitResult blockhitresult = mc.world.raycast(raycastcontext);
      if (blockhitresult.getType() == Type.MISS) {
         return Long.MAX_VALUE;
      }

      double d0 = mc.player.getY() - blockhitresult.getPos().y;
      if (d0 <= 0.0) {
         return 0L;
      }

      double d1 = mc.player.getVelocity().y;
      double d2 = 0.0;
      double d4;
      if (this.timer.getValue()) {
         d4 = 50.0 / this.timerSpeed.getValue();
      } else {
         d4 = 50.0;
      }

      double d3 = d4;

      for (int i = 1; i <= 200; i++) {
         d1 = (d1 - 0.08) * 0.98;
         d2 -= d1;
         if (d2 >= d0) {
            return (long)Math.ceil(i * d3);
         }
      }

      return Long.MAX_VALUE;
   }

   private int method472() {
      PlayerListEntry playerlistentry = mc.player.networkHandler.getPlayerListEntry(mc.player.getUuid());
      int i;
      if (playerlistentry == null) {
         i = 0;
      } else {
         i = playerlistentry.getLatency();
      }

      return i;
   }

   private void cry2dN3u(int var1) {
      if (this.inventorySwap.getValue()) {
         Type082.fre9(var1, mc.player.getInventory().selectedSlot);
      } else {
         Type082.fre9(var1);
      }
   }

   private int method405() {
      int i;
      if (this.inventorySwap.getValue()) {
         i = Type082.method433(Items.MACE);
      } else {
         i = Type082.method1709(Items.MACE);
      }

      return i;
   }

   private void method473() {
      this.field_3KKr = null;
      this.OkICGu5Z = false;
      this.field_9skGm = null;
   }

   public enum LagMode {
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

   public enum RenderMode {
      Normal,
      Silent;
   }
}
