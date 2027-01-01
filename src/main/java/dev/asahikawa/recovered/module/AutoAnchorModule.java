package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.ColorUtil;
import dev.asahikawa.recovered.other.Enum054;
import dev.asahikawa.recovered.other.Enum073;
import dev.asahikawa.recovered.other.Type002;
import dev.asahikawa.recovered.other.Type010;
import dev.asahikawa.recovered.other.Type019;
import dev.asahikawa.recovered.other.Type036;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type056;
import dev.asahikawa.recovered.other.Type072;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Blocks;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class AutoAnchorModule extends ClientModule {
   public static AutoAnchorModule INSTANCE;
   static Vec3d gqM53;
   static Vec3d field_21Tb1159c;
   public final EnumSetting<AutoAnchorModule.Page> page = this.register(new EnumSetting<>("Page", AutoAnchorModule.Page.General));
   public final NumberSetting range = this.register(new NumberSetting("Range", 5.0, 0.0, 6.0, 0.1, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).suffix("m"));
   public final NumberSetting targetRange = this.register(new NumberSetting("TargetRange", 8.0, 0.1, 12.0, 0.1, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).suffix("m"));
   public final NumberSetting min = this.register(new NumberSetting("Min", 4.0, 0.0, 36.0, 0.1, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Interact) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).suffix("dmg"));
   public final NumberSetting explosionMin = this.register(new NumberSetting("ExplosionMin", 4.0, 0.0, 36.0, 0.1, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Interact) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).suffix("dmg"));
   public final NumberSetting forceHead = this.register(new NumberSetting("ForceHead", 7.0, 0.0, 36.0, 0.1, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Interact) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).suffix("dmg"));
   private final NumberSetting selfPredict = this.register(new NumberSetting("SelfPredict", 4, 0, 10, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Predict) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).suffix("ticks"));
   private final NumberSetting predict = this.register(new NumberSetting("Predict", 4, 0, 10, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Predict) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).suffix("ticks"));
   private final NumberSetting simulation = this.register(new NumberSetting("Simulation", 5.0, 0.0, 20.0, 1.0, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Predict) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting maxMotionY = this.register(new NumberSetting("MaxMotionY", 0.34, 0.0, 2.0, 0.01, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Predict) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting step = this.register(new BooleanSetting("Step", false, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Predict) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting doubleStep = this.register(new BooleanSetting("DoubleStep", false, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Predict) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting jump = this.register(new BooleanSetting("Jump", false, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Predict) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting inBlockPause = this.register(new BooleanSetting("InBlockPause", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Predict) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   final ArrayList<BlockPos> EtMIB6gpZ = new ArrayList<>();
   private final BooleanSetting assist = this.register(new BooleanSetting("Assist", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Assist) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting obsidian = this.register(new BooleanSetting("Obsidian", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Assist) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting detectMining = this.register(new BooleanSetting("DetectMining", false, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Assist) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting assistRange = this.register(new NumberSetting("AssistRange", 5.0, 0.0, 6.0, 0.1, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Assist) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).suffix("m"));
   private final NumberSetting assistDamage = this.register(new NumberSetting("AssistDamage", 6.0, 0.0, 36.0, 0.1, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Assist) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).suffix("h"));
   private final NumberSetting assistDelay = this.register(new NumberSetting("AssistDelay", 0.1, 0.0, 1.0, 0.01, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Assist) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).suffix("s"));
   private final BooleanSetting preferCrystal = this.register(new BooleanSetting("PreferCrystal", false, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting thread = this.register(new BooleanSetting("Thread", false, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method1833(this::method233));
   private final BooleanSetting lessCPU = this.register(new BooleanSetting("LessCPU", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting inventorySwap = this.register(new BooleanSetting("InventorySwap", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting breakCrystal = this.register(new BooleanSetting("BreakCrystal", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method1830());
   private final BooleanSetting spam = this.register(new BooleanSetting("Spam", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method1830());
   private final BooleanSetting onlyMining = this.register(new BooleanSetting("OnlyMining", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.General && this.spam.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting fast = this.register(new BooleanSetting("Fast", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method1830());
   private final BooleanSetting whenSpamming = this.register(new BooleanSetting("WhenSpamming", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.General && this.fast.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting usingPause = this.register(new BooleanSetting("UsingPause", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final EnumSetting<Enum054> swing = this.register(new EnumSetting<>("Swing", Enum054.All, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final EnumSetting<Enum073> timing = this.register(new EnumSetting<>("Timing", Enum073.All, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting placeDelay = this.register(new NumberSetting("PlaceDelay", 100.0, 0.0, 500.0, 1.0, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).suffix("ms"));
   private final NumberSetting fillDelay = this.register(new NumberSetting("FillDelay", 100.0, 0.0, 500.0, 1.0, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).suffix("ms"));
   private final NumberSetting breakDelay = this.register(new NumberSetting("BreakDelay", 100.0, 0.0, 500.0, 1.0, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).suffix("ms"));
   private final NumberSetting spamDelay = this.register(new NumberSetting("SpamDelay", 200.0, 0.0, 1000.0, 1.0, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).suffix("ms"));
   private final NumberSetting updateDelay = this.register(new NumberSetting("UpdateDelay", 200.0, 0.0, 1000.0, 1.0, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).suffix("ms"));
   private final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Rotate) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method1830());
   private final BooleanSetting yawStep = this.register(new BooleanSetting("YawStep", true, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.page.getValue() == AutoAnchorModule.Page.Rotate) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method1830());
   private final BooleanSetting fallFlying = this.register(new BooleanSetting("FallFlying", true, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.yawStep.Fuhpk() && this.page.getValue() == AutoAnchorModule.Page.Rotate) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting steps = this.register(new NumberSetting("Steps", 0.05, 0.0, 1.0, 0.01, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.yawStep.Fuhpk() && this.page.getValue() == AutoAnchorModule.Page.Rotate) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting onlyLooking = this.register(new BooleanSetting("OnlyLooking", true, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.yawStep.Fuhpk() && this.page.getValue() == AutoAnchorModule.Page.Rotate) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting fov = this.register(new NumberSetting("Fov", 20.0, 0.0, 360.0, 0.1, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.yawStep.Fuhpk() && this.onlyLooking.getValue() && this.page.getValue() == AutoAnchorModule.Page.Rotate) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting priority = this.register(new NumberSetting("Priority", 10, 0, 100, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.yawStep.Fuhpk() && this.page.getValue() == AutoAnchorModule.Page.Rotate) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting noSuicide = this.register(new BooleanSetting("NoSuicide", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Interact) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting smart = this.register(new BooleanSetting("Smart", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Interact) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting terrainIgnore = this.register(new BooleanSetting("TerrainIgnore", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Interact) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting prefer = this.register(new NumberSetting("Prefer", 7.0, 0.0, 36.0, 0.1, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Interact) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).suffix("dmg"));
   private final NumberSetting maxSelf = this.register(new NumberSetting("MaxSelf", 8.0, 0.0, 36.0, 0.1, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Interact) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).suffix("dmg"));
   private final EnumSetting<AuraModule.TargetESP> targetESP = this.register(new EnumSetting<>("TargetESP", AuraModule.TargetESP.Jello, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Render) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final ColorSetting targetColor = this.register(new ColorSetting("TargetColor", new Color(255, 255, 255, 250), () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Render) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final ColorSetting targetOutlineColor = this.register(new ColorSetting("TargetOutlineColor", new Color(255, 255, 255, 250), () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Render) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting render = this.register(new BooleanSetting("Render", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Render) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting shrink = this.register(new BooleanSetting("Shrink", true, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Render && this.render.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final ColorSetting box = this.register(new ColorSetting("Box", new Color(255, 255, 255, 255), () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Render && this.render.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method207(true));
   private final ColorSetting fill = this.register(new ColorSetting("Fill", new Color(255, 255, 255, 100), () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Render && this.render.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method207(true));
   private final NumberSetting sliderSpeed = this.register(new NumberSetting("SliderSpeed", 0.2, 0.0, 1.0, 0.01, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Render && this.render.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting startFade = this.register(new NumberSetting("StartFade", 0.3, 0.0, 2.0, 0.01, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Render && this.render.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).suffix("s"));
   private final NumberSetting fadeSpeed = this.register(new NumberSetting("FadeSpeed", 0.2, 0.01, 1.0, 0.01, () -> {
      boolean flag;
      if (this.page.getValue() == AutoAnchorModule.Page.Render && this.render.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final Stopwatch field_1ZT37nWN1 = new Stopwatch();
   private final Stopwatch dm3pN = new Stopwatch();
   private final Stopwatch field_2WC9fF7b1 = new Stopwatch();
   private final Stopwatch field_8E1n = new Stopwatch();
   public Vec3d field_7P57 = null;
   public PlayerEntity qEv879;
   public BlockPos Z3a1l;
   public BlockPos JeRqm70k;
   public double field_53Q9;
   double G6xbqtY = 0.0;
   BlockPos Nh6ZF;

   public AutoAnchorModule() {
      super("AutoAnchor", ClientModule.Category.Combat);
      this.setLocalizedName("重生锚光环");
      INSTANCE = this;
      Frog.EVENT_BUS.subscribe(new AutoAnchorModule.AnchorRender());
   }

   public static boolean method1807(Vec3d var0, Vec3d var1) {
      BlockHitResult blockhitresult = mc.world.raycast(new RaycastContext(var0, var1, ShapeType.COLLIDER, FluidHandling.NONE, mc.player));
      boolean flag;
      if (blockhitresult != null && blockhitresult.getType() != Type.MISS) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   @Override
   public String getInfo() {
      return this.qEv879 != null && this.Z3a1l != null ? this.qEv879.getName().getString() : null;
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      if (this.qEv879 != null && this.Z3a1l != null) {
         AuraModule.method19(
            var1,
            mc.getRenderTickCounter().getTickDelta(true),
            this.qEv879,
            this.targetColor.getValue(),
            this.targetOutlineColor.getValue(),
            this.targetESP.getValue()
         );
      }
   }

   @EventHandler
   public void method22(Type002 var1) {
      if (this.Z3a1l != null && this.rotate.getValue() && this.method27() && this.field_7P57 != null) {
         var1.method7(this.field_7P57, this.steps.getFloat(), this.priority.getFloat());
      }
   }

   @Override
   public void onDisable() {
      this.JeRqm70k = null;
      this.Z3a1l = null;
   }

   public boolean method1808() {
      boolean flag;
      if (this.isEnabled() && this.thread.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   @Override
   public void onToggle() {
      this.method233();
   }

   private void method233() {
      if (Frog.THREAD != null) {
         Frog.THREAD.method233();
      }
   }

   public void method416() {
      if (!this.isDisabled() && !isClientUnavailable()) {
         if (this.thread.getValue()) {
            if (BlinkModule.INSTANCE.isEnabled() && BlinkModule.INSTANCE.pauseModule.getValue()) {
               this.Z3a1l = null;
               return;
            }

            if (AutoCrystalModule.INSTANCE.isEnabled() && AutoCrystalModule.INSTANCE.lnob != null && this.preferCrystal.getValue()) {
               this.Z3a1l = null;
               return;
            }

            int l;
            if (this.inventorySwap.getValue()) {
               l = Type082.method1731(Blocks.RESPAWN_ANCHOR);
            } else {
               l = Type082.method108(Blocks.RESPAWN_ANCHOR);
            }

            int j = l;
            int i1;
            if (this.inventorySwap.getValue()) {
               i1 = Type082.method1731(Blocks.GLOWSTONE);
            } else {
               i1 = Type082.method108(Blocks.GLOWSTONE);
            }

            int k = i1;
            int j1;
            if (this.inventorySwap.getValue()) {
               j1 = j;
            } else {
               j1 = Type082.xgUYAXiuD();
            }

            int i = j1;
            if (j == -1) {
               this.Z3a1l = null;
               return;
            }

            if (k == -1) {
               this.Z3a1l = null;
               return;
            }

            if (i == -1) {
               this.Z3a1l = null;
               return;
            }

            if (mc.player.isSneaking()) {
               this.Z3a1l = null;
               return;
            }

            if (this.usingPause.getValue() && mc.player.isUsingItem()) {
               this.Z3a1l = null;
               return;
            }

            this.method1809();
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

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!isClientUnavailable()) {
         if ((!this.timing.is(Enum073.Pre) || !var1.method180()) && (!this.timing.is(Enum073.Post) || !var1.method181())) {
            int i1;
            if (this.inventorySwap.getValue()) {
               i1 = Type082.method1731(Blocks.RESPAWN_ANCHOR);
            } else {
               i1 = Type082.method108(Blocks.RESPAWN_ANCHOR);
            }

            int i = i1;
            int j1;
            if (this.inventorySwap.getValue()) {
               j1 = Type082.method1731(Blocks.GLOWSTONE);
            } else {
               j1 = Type082.method108(Blocks.GLOWSTONE);
            }

            int j = j1;
            int k1;
            if (this.inventorySwap.getValue()) {
               k1 = i;
            } else {
               k1 = Type082.xgUYAXiuD();
            }

            int k = k1;
            int l = mc.player.getInventory().selectedSlot;
            if (BlinkModule.INSTANCE.isEnabled() && BlinkModule.INSTANCE.pauseModule.getValue()) {
               this.Z3a1l = null;
            } else if (AutoCrystalModule.INSTANCE.isEnabled() && AutoCrystalModule.INSTANCE.lnob != null) {
               this.Z3a1l = null;
            } else if (i == -1) {
               this.Z3a1l = null;
            } else if (j == -1) {
               this.Z3a1l = null;
            } else if (k == -1) {
               this.Z3a1l = null;
            } else if (mc.player.isSneaking()) {
               this.Z3a1l = null;
            } else if (this.usingPause.getValue() && mc.player.isUsingItem()) {
               this.Z3a1l = null;
            } else if (!this.inventorySwap.getValue() || Type046.IJOI2()) {
               if (this.assist.getValue()) {
                  this.method1814();
               }

               if (!this.thread.getValue()) {
                  this.method1809();
               }

               BlockPos blockpos = this.Z3a1l;
               if (this.Z3a1l != null) {
                  if (this.breakCrystal.getValue()) {
                     Type036.method762(new BlockPos(blockpos), this.rotate.getValue(), false);
                  }

                  boolean flag1;
                  if (!this.spam.getValue() || this.onlyMining.getValue() && !Frog.BREAK.method1352(blockpos)) {
                     flag1 = false;
                  } else {
                     flag1 = true;
                  }

                  boolean flag = flag1;
                  if (flag) {
                     if (!this.field_1ZT37nWN1.passedMillis((long)this.spamDelay.getFloat())) {
                        return;
                     }

                     this.field_1ZT37nWN1.reset();
                     if (Type083.method1744(blockpos, this.range.getValue(), this.breakCrystal.getValue())) {
                        this.method1811(blockpos, this.rotate.getValue(), i);
                     }

                     if (!this.EtMIB6gpZ.contains(blockpos)) {
                        this.field_1ZT37nWN1.reset();
                        this.method1812(blockpos, Type083.method1766(blockpos), this.rotate.getValue(), j);
                        this.EtMIB6gpZ.add(blockpos);
                     }

                     this.EtMIB6gpZ.remove(blockpos);
                     this.method1812(blockpos, Type083.method1766(blockpos), this.rotate.getValue(), k);
                     if (this.fast.getValue() && this.whenSpamming.getValue()) {
                        if (this.method27() && this.onlyLooking.getValue()) {
                           Direction direction1 = Type083.method1766(blockpos);
                           Vec3d vec3d1 = new Vec3d(
                              blockpos.getX() + 0.5 + direction1.getVector().getX() * 0.5,
                              blockpos.getY() + 0.5 + direction1.getVector().getY() * 0.5,
                              blockpos.getZ() + 0.5 + direction1.getVector().getZ() * 0.5
                           );
                           if (Frog.ROTATION.method1565(vec3d1, this.fov.getFloat())) {
                              Type036.haI3H = blockpos;
                              Type036.ntS5 = Blocks.AIR.getDefaultState();
                              this.method1811(blockpos, this.rotate.getValue(), i);
                              Type036.haI3H = null;
                           }
                        } else {
                           Type036.haI3H = blockpos;
                           Type036.ntS5 = Blocks.AIR.getDefaultState();
                           this.method1811(blockpos, this.rotate.getValue(), i);
                           Type036.haI3H = null;
                        }
                     }
                  } else if (Type083.method1744(blockpos, this.range.getValue(), this.breakCrystal.getValue())) {
                     if (!this.field_1ZT37nWN1.passedMillis((long)this.placeDelay.getFloat())) {
                        return;
                     }

                     this.field_1ZT37nWN1.reset();
                     this.method1811(blockpos, this.rotate.getValue(), i);
                  } else if (Type083.method54(blockpos) == Blocks.RESPAWN_ANCHOR) {
                     if (!this.EtMIB6gpZ.contains(blockpos)) {
                        if (!this.field_1ZT37nWN1.passedMillis((long)this.fillDelay.getFloat())) {
                           return;
                        }

                        this.field_1ZT37nWN1.reset();
                        this.method1812(blockpos, Type083.method1766(blockpos), this.rotate.getValue(), j);
                        this.EtMIB6gpZ.add(blockpos);
                     } else {
                        if (!this.field_1ZT37nWN1.passedMillis((long)this.breakDelay.getFloat())) {
                           return;
                        }

                        this.field_1ZT37nWN1.reset();
                        this.EtMIB6gpZ.remove(blockpos);
                        this.method1812(blockpos, Type083.method1766(blockpos), this.rotate.getValue(), k);
                        if (this.fast.getValue()) {
                           if (this.method27() && this.onlyLooking.getValue()) {
                              Direction direction = Type083.method1766(blockpos);
                              Vec3d vec3d = new Vec3d(
                                 blockpos.getX() + 0.5 + direction.getVector().getX() * 0.5,
                                 blockpos.getY() + 0.5 + direction.getVector().getY() * 0.5,
                                 blockpos.getZ() + 0.5 + direction.getVector().getZ() * 0.5
                              );
                              if (Frog.ROTATION.method1565(vec3d, this.fov.getFloat())) {
                                 Type036.haI3H = blockpos;
                                 Type036.ntS5 = Blocks.AIR.getDefaultState();
                                 this.method1811(blockpos, this.rotate.getValue(), i);
                                 Type036.haI3H = null;
                              }
                           } else {
                              Type036.haI3H = blockpos;
                              Type036.ntS5 = Blocks.AIR.getDefaultState();
                              this.method1811(blockpos, this.rotate.getValue(), i);
                              Type036.haI3H = null;
                           }
                        }
                     }
                  }

                  if (!this.inventorySwap.getValue()) {
                     this.cry2dN3u(l);
                  }
               }
            }
         }
      }
   }

   private void method1809() {
      if (!isClientUnavailable()) {
         if (this.dm3pN.passedMillis((long)this.updateDelay.getFloat())) {
            this.dm3pN.reset();
            Type019 type019 = new Type019(
               mc.player,
               this.maxMotionY.getValue(),
               this.selfPredict.getInt(),
               this.simulation.getInt(),
               this.step.getValue(),
               this.doubleStep.getValue(),
               this.jump.getValue(),
               this.inBlockPause.getValue()
            );
            this.JeRqm70k = null;
            double d1 = this.min.getValue();
            double d2 = this.explosionMin.getValue();
            boolean flag = false;
            List<PlayerEntity> list = Type036.method761(this.targetRange.getValue());
            ArrayList<Type019> arraylist = new ArrayList();

            for (PlayerEntity playerentity : list) {
               arraylist.add(
                  new Type019(
                     playerentity,
                     this.maxMotionY.getValue(),
                     this.predict.getInt(),
                     this.simulation.getInt(),
                     this.step.getValue(),
                     this.doubleStep.getValue(),
                     this.jump.getValue(),
                     this.inBlockPause.getValue()
                  )
               );
            }

            for (Type019 type0192 : arraylist) {
               BlockPos blockpos = Type046.method944(type0192.MF87Z2J, true).up(2);
               double d3;
               if ((
                     Type083.method1744(blockpos, this.range.getValue(), this.breakCrystal.getValue())
                        || Type083.method54(blockpos) == Blocks.RESPAWN_ANCHOR && Type083.method1767(blockpos) != null
                  )
                  && !((d3 = this.method1810(blockpos, type019.MF87Z2J, type019.O18V813)) > this.maxSelf.getValue())
                  && (!this.noSuicide.getValue() || !(d3 > mc.player.getHealth() + mc.player.getAbsorptionAmount()))) {
                  double d0 = this.method1810(blockpos, type0192.MF87Z2J, type0192.O18V813);
                  if (d0 > this.forceHead.getFloat() && (!this.smart.getValue() || !(d3 > d0))) {
                     this.field_53Q9 = d0;
                     this.qEv879 = type0192.MF87Z2J;
                     this.JeRqm70k = blockpos;
                     break;
                  }
               }
            }

            if (this.JeRqm70k == null) {
               for (BlockPos blockpos1 : Type083.method1779(this.range.getFloat() + 1.0F, mc.player.getEyePos())) {
                  for (Type019 type0191 : arraylist) {
                     if (this.lessCPU.getValue()) {
                        Type036.haI3H = blockpos1;
                        Type036.ntS5 = Blocks.AIR.getDefaultState();
                        boolean flag1 = !method1807(blockpos1.toCenterPos(), type0191.O18V813.getPos());
                        Type036.haI3H = null;
                        if (flag1) {
                           continue;
                        }
                     }

                     if (Type083.method54(blockpos1) != Blocks.RESPAWN_ANCHOR) {
                        if (!flag && Type083.method1744(blockpos1, this.range.getValue(), this.breakCrystal.getValue())) {
                           Type036.haI3H = blockpos1;
                           Type036.ntS5 = Blocks.OBSIDIAN.getDefaultState();
                           boolean flag2 = Type083.method1767(blockpos1) == null;
                           Type036.haI3H = null;
                           double d5;
                           double d7;
                           if (!flag2
                              && (d5 = this.method1810(blockpos1, type0191.MF87Z2J, type0191.O18V813)) >= d1
                              && (
                                 AutoCrystalModule.INSTANCE.lnob == null
                                    || AutoCrystalModule.INSTANCE.isDisabled()
                                    || AutoCrystalModule.INSTANCE.field_0PJ8K < d5
                              )
                              && !((d7 = this.method1810(blockpos1, type019.MF87Z2J, type019.O18V813)) > this.maxSelf.getValue())
                              && (!this.noSuicide.getValue() || !(d7 > mc.player.getHealth() + mc.player.getAbsorptionAmount()))
                              && (!this.smart.getValue() || !(d7 > d5))) {
                              this.field_53Q9 = d5;
                              this.qEv879 = type0191.MF87Z2J;
                              d1 = d5;
                              this.JeRqm70k = blockpos1;
                           }
                        }
                     } else {
                        double d4 = this.method1810(blockpos1, type0191.MF87Z2J, type0191.O18V813);
                        if (Type083.method1767(blockpos1) != null && d4 >= d2) {
                           if (d4 >= this.prefer.getValue()) {
                              flag = true;
                           }

                           double d6;
                           if ((flag || !(d4 < d1))
                              && (
                                 AutoCrystalModule.INSTANCE.lnob == null
                                    || AutoCrystalModule.INSTANCE.isDisabled()
                                    || AutoCrystalModule.INSTANCE.field_0PJ8K < d4
                              )
                              && !((d6 = this.method1810(blockpos1, type019.MF87Z2J, type019.O18V813)) > this.maxSelf.getValue())
                              && (!this.noSuicide.getValue() || !(d6 > mc.player.getHealth() + mc.player.getAbsorptionAmount()))
                              && (!this.smart.getValue() || !(d6 > d4))) {
                              this.field_53Q9 = d4;
                              this.qEv879 = type0191.MF87Z2J;
                              d2 = d4;
                              this.JeRqm70k = blockpos1;
                           }
                        }
                     }
                  }
               }
            }
         }

         this.Z3a1l = this.JeRqm70k;
      }
   }

   public double method1810(BlockPos var1, PlayerEntity var2, PlayerEntity var3) {
      if (this.terrainIgnore.getValue()) {
         Type036.field_8uOxMi13 = true;
      }

      double d0 = Type056.method1349(var1, var2, var3);
      Type036.field_8uOxMi13 = false;
      return d0;
   }

   public void method1811(BlockPos var1, boolean var2, int var3) {
      if (Type083.method1783()) {
         this.method1813(var1, var2, var3);
      } else {
         Direction direction = Type083.method1763(var1);
         if (direction != null) {
            this.method1812(var1.offset(direction), direction.getOpposite(), var2, var3);
         }
      }
   }

   public void method1812(BlockPos var1, Direction var2, boolean var3, int var4) {
      if (var1 != null) {
         Vec3d vec3d = new Vec3d(
            var1.getX() + 0.5 + var2.getVector().getX() * 0.5,
            var1.getY() + 0.5 + var2.getVector().getY() * 0.5,
            var1.getZ() + 0.5 + var2.getVector().getZ() * 0.5
         );
         if (!var3 || this.method28(vec3d)) {
            this.cry2dN3u(var4);
            Type046.method946(Hand.MAIN_HAND, this.swing.getValue());
            BlockHitResult blockhitresult = new BlockHitResult(vec3d, var2, var1, false);
            ClientModule.method1298(var1x -> new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, blockhitresult, var1x));
            if (this.inventorySwap.getValue()) {
               this.cry2dN3u(var4);
            }

            if (var3 && !this.method27()) {
               Frog.ROTATION.method1559();
            }
         }
      }
   }

   public void method1813(BlockPos var1, boolean var2, int var3) {
      if (var1 != null) {
         Direction direction = Type083.method1766(var1);
         Vec3d vec3d = new Vec3d(
            var1.getX() + 0.5 + direction.getVector().getX() * 0.5,
            var1.getY() + 0.5 + direction.getVector().getY() * 0.5,
            var1.getZ() + 0.5 + direction.getVector().getZ() * 0.5
         );
         if (!var2 || this.method28(vec3d)) {
            this.cry2dN3u(var3);
            boolean flag = AirPlaceModule.INSTANCE.grimBypass.getValue();
            if (flag) {
               mc.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(Action.SWAP_ITEM_WITH_OFFHAND, new BlockPos(0, 0, 0), Direction.DOWN));
            }

            Type046.method946(Hand.MAIN_HAND, this.swing.getValue());
            BlockHitResult blockhitresult = new BlockHitResult(vec3d, direction, var1, false);
            ClientModule.method1298(var2x -> new PlayerInteractBlockC2SPacket(flag ? Hand.OFF_HAND : Hand.MAIN_HAND, blockhitresult, var2x));
            if (flag) {
               mc.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(Action.SWAP_ITEM_WITH_OFFHAND, new BlockPos(0, 0, 0), Direction.DOWN));
            }

            if (this.inventorySwap.getValue()) {
               this.cry2dN3u(var3);
            }

            if (var2 && !this.method27()) {
               Frog.ROTATION.method1559();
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

   public boolean method28(Vec3d var1) {
      if (!this.method27()) {
         Frog.ROTATION.method1560(var1);
         return true;
      }

      this.field_7P57 = var1;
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

   public void method1814() {
      this.Nh6ZF = null;
      int i = this.inventorySwap.getValue() ? Type082.method1731(Blocks.RESPAWN_ANCHOR) : Type082.method108(Blocks.RESPAWN_ANCHOR);
      int j = this.inventorySwap.getValue() ? Type082.method1731(Blocks.GLOWSTONE) : Type082.method108(Blocks.GLOWSTONE);
      int k = mc.player.getInventory().selectedSlot;
      if (i != -1) {
         if (this.obsidian.getValue()) {
            i = this.inventorySwap.getValue() ? Type082.method1731(Blocks.OBSIDIAN) : Type082.method108(Blocks.OBSIDIAN);
            if (i == -1) {
               return;
            }
         }

         if (j != -1) {
            if (!mc.player.isSneaking()) {
               if (!this.usingPause.getValue() || !mc.player.isUsingItem()) {
                  if (!BlinkModule.INSTANCE.isEnabled() || !BlinkModule.INSTANCE.pauseModule.getValue()) {
                     if (this.field_8E1n.passedMillis((long)(this.assistDelay.getFloat() * 1000.0F))) {
                        this.field_8E1n.reset();
                        ArrayList<Type019> arraylist = new ArrayList();

                        for (PlayerEntity playerentity : Type036.method761(this.assistRange.getValue())) {
                           arraylist.add(
                              new Type019(
                                 playerentity,
                                 this.maxMotionY.getValue(),
                                 this.predict.getInt(),
                                 this.simulation.getInt(),
                                 this.step.getValue(),
                                 this.doubleStep.getValue(),
                                 this.jump.getValue(),
                                 this.inBlockPause.getValue()
                              )
                           );
                        }

                        double d2 = this.assistDamage.getValue();

                        for (Type019 type019 : arraylist) {
                           BlockPos blockpos1 = Type046.method944(type019.MF87Z2J, true).up(2);
                           if (mc.world.getBlockState(blockpos1).getBlock() == Blocks.RESPAWN_ANCHOR) {
                              return;
                           }

                           double d0;
                           if (Type083.method1745(blockpos1, false) && (d0 = this.method1810(blockpos1, type019.MF87Z2J, type019.O18V813)) >= d2) {
                              d2 = d0;
                              this.Nh6ZF = blockpos1;
                           }

                           for (Direction direction : Direction.values()) {
                              double d1;
                              if (direction != Direction.UP
                                 && direction != Direction.DOWN
                                 && Type083.method1745(blockpos1.offset(direction), false)
                                 && (d1 = this.method1810(blockpos1.offset(direction), type019.MF87Z2J, type019.O18V813)) >= d2) {
                                 d2 = d1;
                                 this.Nh6ZF = blockpos1.offset(direction);
                              }
                           }
                        }

                        BlockPos blockpos;
                        if (this.Nh6ZF != null
                           && Type083.method1765(this.Nh6ZF, this.range.getValue()) == null
                           && (blockpos = this.method675(this.Nh6ZF)) != null) {
                           this.cry2dN3u(i);
                           Type083.method859(blockpos, this.rotate.getValue());
                           if (this.inventorySwap.getValue()) {
                              this.cry2dN3u(i);
                           } else {
                              this.cry2dN3u(k);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public BlockPos method675(BlockPos var1) {
      for (Direction direction : Direction.values()) {
         if ((!this.detectMining.getValue() || !Frog.BREAK.method1352(var1.offset(direction)))
            && Type083.method1769(var1.offset(direction), direction.getOpposite())
            && Type083.method298(var1.offset(direction))) {
            return var1.offset(direction);
         }
      }

      return null;
   }

   public class AnchorRender {
      @EventHandler
      public void method77(Type072 var1) {
         BlockPos blockpos = AutoAnchorModule.INSTANCE.Z3a1l;
         if (blockpos != null) {
            AutoAnchorModule.this.field_2WC9fF7b1.reset();
            AutoAnchorModule.gqM53 = blockpos.toCenterPos();
         }

         if (AutoAnchorModule.gqM53 != null) {
            AutoAnchorModule autoanchormodule8 = AutoAnchorModule.this;
            AutoAnchorModule autoanchormodule7;
            double d4;
            if (AutoAnchorModule.this.fadeSpeed.getValue() >= 1.0) {
               AutoAnchorModule autoanchormodule = autoanchormodule8;
               if (AutoAnchorModule.this.field_2WC9fF7b1.passedMillis((long)(AutoAnchorModule.this.startFade.getValue() * 1000.0))) {
                  AutoAnchorModule autoanchormodule1 = autoanchormodule;
                  d4 = 0.0;
                  autoanchormodule7 = autoanchormodule1;
               } else {
                  AutoAnchorModule autoanchormodule2 = autoanchormodule;
                  d4 = 0.5;
                  autoanchormodule7 = autoanchormodule2;
               }
            } else {
               AutoAnchorModule autoanchormodule3 = autoanchormodule8;
               double d5 = AutoAnchorModule.this.G6xbqtY;
               AutoAnchorModule autoanchormodule6;
               double d2;
               double d3;
               if (AutoAnchorModule.this.field_2WC9fF7b1.passedMillis((long)(AutoAnchorModule.this.startFade.getValue() * 1000.0))) {
                  double d0 = d5;
                  AutoAnchorModule autoanchormodule4 = autoanchormodule3;
                  d3 = 0.0;
                  d2 = d0;
                  autoanchormodule6 = autoanchormodule4;
               } else {
                  double d1 = d5;
                  AutoAnchorModule autoanchormodule5 = autoanchormodule3;
                  d3 = 0.5;
                  d2 = d1;
                  autoanchormodule6 = autoanchormodule5;
               }

               d4 = Type010.method287(d2, d3, AutoAnchorModule.this.fadeSpeed.getValue() / 10.0);
               autoanchormodule7 = autoanchormodule6;
            }

            autoanchormodule7.G6xbqtY = d4;
            if (AutoAnchorModule.this.G6xbqtY == 0.0) {
               AutoAnchorModule.field_21Tb1159c = null;
            } else {
               Vec3d vec3d;
               if (AutoAnchorModule.field_21Tb1159c != null && !(AutoAnchorModule.this.sliderSpeed.getValue() >= 1.0)) {
                  vec3d = new Vec3d(
                     Type010.method287(AutoAnchorModule.field_21Tb1159c.x, AutoAnchorModule.gqM53.x, AutoAnchorModule.this.sliderSpeed.getValue() / 10.0),
                     Type010.method287(AutoAnchorModule.field_21Tb1159c.y, AutoAnchorModule.gqM53.y, AutoAnchorModule.this.sliderSpeed.getValue() / 10.0),
                     Type010.method287(AutoAnchorModule.field_21Tb1159c.z, AutoAnchorModule.gqM53.z, AutoAnchorModule.this.sliderSpeed.getValue() / 10.0)
                  );
               } else {
                  vec3d = AutoAnchorModule.gqM53;
               }

               AutoAnchorModule.field_21Tb1159c = vec3d;
               if (AutoAnchorModule.this.render.getValue()) {
                  Box box = new Box(AutoAnchorModule.field_21Tb1159c, AutoAnchorModule.field_21Tb1159c);
                  Box box1;
                  if (AutoAnchorModule.this.shrink.getValue()) {
                     box1 = box.expand(AutoAnchorModule.this.G6xbqtY);
                  } else {
                     box1 = box.expand(0.5);
                  }

                  box = box1;
                  if (AutoAnchorModule.this.fill.g55D5fC) {
                     var1.method1612(
                        box,
                        ColorUtil.method519(
                           AutoAnchorModule.this.fill.getValue(), (int)(AutoAnchorModule.this.fill.getValue().getAlpha() * AutoAnchorModule.this.G6xbqtY * 2.0)
                        )
                     );
                  }

                  if (AutoAnchorModule.this.box.g55D5fC) {
                     var1.method1611(
                        box,
                        ColorUtil.method519(
                           AutoAnchorModule.this.box.getValue(), (int)(AutoAnchorModule.this.box.getValue().getAlpha() * AutoAnchorModule.this.G6xbqtY * 2.0)
                        )
                     );
                  }
               }
            }
         }
      }
   }

   public enum Page {
      General,
      Interact,
      Predict,
      Rotate,
      Assist,
      Render;
   }
}
