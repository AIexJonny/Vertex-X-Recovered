package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.asm.accessors.IPlayerMoveC2SPacket;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.Easing;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.KeybindSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.AttackBlockEvent;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.Enum054;
import dev.asahikawa.recovered.other.Enum073;
import dev.asahikawa.recovered.other.FadeAnimation;
import dev.asahikawa.recovered.other.Type002;
import dev.asahikawa.recovered.other.Type036;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type059;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.block.AirBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AirBlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;

public class PacketMineModule extends ClientModule {
   public static PacketMineModule INSTANCE;
   public static BlockPos iV9FO3Zv;
   public static double Un4Dz99r = 0.0;
   private final FadeAnimation F1MOOTk3m = new FadeAnimation(1000L);
   private final FadeAnimation field_203wVkjlY = new FadeAnimation(1000L);
   private final DecimalFormat eLy06Lz4f = new DecimalFormat("0.0");
   private final EnumSetting<PacketMineModule.Page> page = this.register(new EnumSetting<>("Page", PacketMineModule.Page.General));
   private final NumberSetting stopDelay = this.register(
      new NumberSetting("StopDelay", 50.0, 0.0, 500.0, 1.0, () -> this.page.is(PacketMineModule.Page.General))
   );
   private final NumberSetting startDelay = this.register(
      new NumberSetting("StartDelay", 200.0, 0.0, 500.0, 1.0, () -> this.page.is(PacketMineModule.Page.General))
   );
   private final NumberSetting damage = this.register(new NumberSetting("Damage", 0.7F, 0.0, 2.0, 0.01, () -> this.page.is(PacketMineModule.Page.General)));
   private final NumberSetting maxBreak = this.register(new NumberSetting("MaxBreak", 3.0, 0.0, 20.0, 1.0, () -> this.page.is(PacketMineModule.Page.General)));
   public final BooleanSetting n121 = this.register(new BooleanSetting("1.21", false, () -> this.page.is(PacketMineModule.Page.General)));
   public final BooleanSetting noCollide = this.register(new BooleanSetting("NoCollide", true, () -> this.page.is(PacketMineModule.Page.General)));
   private final EnumSetting<Enum073> timing = this.register(new EnumSetting<>("Timing", Enum073.All, () -> {
      boolean flag;
      if (this.page.getValue() == PacketMineModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting grimDisabler = this.register(new BooleanSetting("GrimDisabler", false, () -> this.page.is(PacketMineModule.Page.General)));
   private final BooleanSetting instant = this.register(new BooleanSetting("Instant", false, () -> this.page.is(PacketMineModule.Page.General)));
   private final BooleanSetting wait = this.register(new BooleanSetting("Wait", true, () -> {
      boolean flag;
      if (!this.instant.getValue() && this.page.is(PacketMineModule.Page.General)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting mineAir = this.register(new BooleanSetting("MineAir", true, () -> {
      boolean flag;
      if (this.wait.getValue() && !this.instant.getValue() && this.page.is(PacketMineModule.Page.General)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting hotbarSwap = this.register(new BooleanSetting("HotbarSwap", false, () -> this.page.is(PacketMineModule.Page.General)));
   private final BooleanSetting doubleBreak = this.register(new BooleanSetting("DoubleBreak", true, () -> this.page.is(PacketMineModule.Page.General)))
      .method1830();
   public final BooleanSetting autoSwitch = this.register(new BooleanSetting("AutoSwitch", true, () -> {
      boolean flag;
      if (this.page.is(PacketMineModule.Page.General) && this.doubleBreak.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting start = this.register(new NumberSetting("Start", 0.9F, 0.0, 2.0, 0.01, () -> {
      boolean flag;
      if (this.page.is(PacketMineModule.Page.General) && this.doubleBreak.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting timeOut = this.register(new NumberSetting("TimeOut", 1.2F, 0.0, 2.0, 0.01, () -> {
      boolean flag;
      if (this.page.is(PacketMineModule.Page.General) && this.doubleBreak.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting breakCheck = this.register(new BooleanSetting("BreakCheck", true, () -> this.page.is(PacketMineModule.Page.Check)))
      .method334("Wait for server updates and retry failed mining at the same position. Overrides SetAir.");
   private final BooleanSetting setAir = this.register(new BooleanSetting("SetAir", false, () -> {
      boolean flag;
      if (this.page.is(PacketMineModule.Page.General) && !this.breakCheck.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting swing = this.register(new BooleanSetting("Swing", true, () -> this.page.is(PacketMineModule.Page.General)));
   private final BooleanSetting endSwing = this.register(new BooleanSetting("EndSwing", false, () -> this.page.is(PacketMineModule.Page.General)));
   public final NumberSetting range = this.register(new NumberSetting("Range", 6.0, 3.0, 10.0, 0.1, () -> this.page.is(PacketMineModule.Page.General)));
   private final EnumSetting<Enum054> swingSide = this.register(new EnumSetting<>("SwingSide", Enum054.All, () -> this.page.is(PacketMineModule.Page.General)));
   private final BooleanSetting unbreakableCancel = this.register(
      new BooleanSetting("UnbreakableCancel", true, () -> this.page.is(PacketMineModule.Page.Check))
   );
   private final BooleanSetting switchReset = this.register(new BooleanSetting("SwitchReset", false, () -> this.page.is(PacketMineModule.Page.Check)));
   private final BooleanSetting preferWeb = this.register(new BooleanSetting("PreferWeb", true, () -> this.page.is(PacketMineModule.Page.Check)));
   private final BooleanSetting preferHead = this.register(new BooleanSetting("PreferHead", true, () -> this.page.is(PacketMineModule.Page.Check)));
   private final BooleanSetting farCancel = this.register(new BooleanSetting("FarCancel", false, () -> this.page.is(PacketMineModule.Page.Check)));
   private final BooleanSetting onlyGround = this.register(new BooleanSetting("OnlyGround", true, () -> this.page.is(PacketMineModule.Page.Check)));
   private final BooleanSetting checkWeb = this.register(new BooleanSetting("CheckWeb", true, () -> this.page.is(PacketMineModule.Page.Check)));
   private final BooleanSetting checkGround = this.register(new BooleanSetting("CheckGround", true, () -> this.page.is(PacketMineModule.Page.Check)));
   private final BooleanSetting smart = this.register(new BooleanSetting("Smart", true, () -> {
      boolean flag;
      if (this.page.is(PacketMineModule.Page.Check) && this.checkGround.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting usingPause = this.register(
      new BooleanSetting("UsingPause", false, () -> this.page.is(PacketMineModule.Page.Check)).method1830()
   );
   private final BooleanSetting allowOffhand = this.register(new BooleanSetting("AllowOffhand", true, () -> {
      boolean flag;
      if (this.page.is(PacketMineModule.Page.Check) && this.usingPause.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting bypassGround = this.register(new BooleanSetting("BypassGround", true, () -> this.page.is(PacketMineModule.Page.Check)));
   private final NumberSetting bypassTime = this.register(new NumberSetting("BypassTime", 400, 0, 2000, () -> {
      boolean flag;
      if (this.bypassGround.getValue() && this.page.is(PacketMineModule.Page.Check)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final KeybindSetting pause = this.register(new KeybindSetting("Pause", -1, () -> this.page.is(PacketMineModule.Page.Check)));
   private final BooleanSetting startRotate = this.register(new BooleanSetting("StartRotate", true, () -> this.page.is(PacketMineModule.Page.Rotation)));
   private final BooleanSetting endRotate = this.register(new BooleanSetting("EndRotate", false, () -> this.page.is(PacketMineModule.Page.Rotation)));
   private final NumberSetting sync = this.register(new NumberSetting("Sync", 300, 0, 1000, () -> this.page.is(PacketMineModule.Page.Rotation)));
   private final BooleanSetting yawStep = this.register(new BooleanSetting("YawStep", false, () -> this.page.is(PacketMineModule.Page.Rotation)).method1830());
   private final BooleanSetting fallFlying = this.register(new BooleanSetting("FallFlying", true, () -> {
      boolean flag;
      if (this.page.is(PacketMineModule.Page.Rotation) && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting steps = this.register(new NumberSetting("Steps", 0.05, 0.0, 1.0, 0.01, () -> {
      boolean flag;
      if (this.page.is(PacketMineModule.Page.Rotation) && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting onlyLooking = this.register(new BooleanSetting("OnlyLooking", true, () -> {
      boolean flag;
      if (this.page.is(PacketMineModule.Page.Rotation) && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting fov = this.register(new NumberSetting("Fov", 20.0, 0.0, 360.0, 0.1, () -> {
      boolean flag;
      if (this.page.is(PacketMineModule.Page.Rotation) && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting priority = this.register(new NumberSetting("Priority", 10, 0, 100, () -> {
      boolean flag;
      if (this.page.is(PacketMineModule.Page.Rotation) && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting crystal = this.register(new BooleanSetting("Crystal", false, () -> this.page.is(PacketMineModule.Page.Place)).method1830());
   private final BooleanSetting onlyCev = this.register(new BooleanSetting("OnlyCev", true, () -> {
      boolean flag;
      if (this.page.is(PacketMineModule.Page.Place) && this.crystal.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting waitPlace = this.register(new BooleanSetting("WaitPlace", true, () -> {
      boolean flag;
      if (this.page.is(PacketMineModule.Page.Place) && this.crystal.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting spamPlace = this.register(new BooleanSetting("SpamPlace", false, () -> {
      boolean flag;
      if (this.page.is(PacketMineModule.Page.Place) && this.crystal.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting afterBreak = this.register(new BooleanSetting("AfterBreak", true, () -> {
      boolean flag;
      if (this.page.is(PacketMineModule.Page.Place) && this.crystal.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting detectProgress = this.register(new BooleanSetting("DetectProgress", true, () -> {
      boolean flag;
      if (this.page.is(PacketMineModule.Page.Place) && this.crystal.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting progress = this.register(new NumberSetting("Progress", 0.9F, 0.0, 1.0, 0.01, () -> {
      boolean flag;
      if (this.page.is(PacketMineModule.Page.Place) && this.crystal.Fuhpk() && this.detectProgress.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final KeybindSetting obsidian = this.register(new KeybindSetting("Obsidian", -1, () -> this.page.is(PacketMineModule.Page.Place)));
   private final KeybindSetting enderChest = this.register(new KeybindSetting("EnderChest", -1, () -> this.page.is(PacketMineModule.Page.Place)));
   private final BooleanSetting placeRotate = this.register(new BooleanSetting("PlaceRotate", true, () -> this.page.is(PacketMineModule.Page.Place)));
   private final BooleanSetting inventorySwap = this.register(new BooleanSetting("InventorySwap", true, () -> this.page.is(PacketMineModule.Page.Place)));
   private final NumberSetting placeDelay = this.register(new NumberSetting("PlaceDelay", 100, 0, 1000, () -> this.page.is(PacketMineModule.Page.Place)));
   private final BooleanSetting checkDouble = this.register(new BooleanSetting("CheckDouble", false, () -> this.page.is(PacketMineModule.Page.Render)));
   private final EnumSetting<PacketMineModule.Animation> animation = this.register(
      new EnumSetting<>("Animation", PacketMineModule.Animation.Up, () -> this.page.is(PacketMineModule.Page.Render))
   );
   private final EnumSetting<Easing> ease = this.register(new EnumSetting<>("Ease", Easing.CubicInOut, () -> this.page.is(PacketMineModule.Page.Render)));
   private final EnumSetting<Easing> fadeEase = this.register(
      new EnumSetting<>("FadeEase", Easing.CubicInOut, () -> this.page.is(PacketMineModule.Page.Render))
   );
   private final NumberSetting expandLine = this.register(new NumberSetting("ExpandLine", 0.0, 0.0, 1.0, () -> this.page.is(PacketMineModule.Page.Render)));
   private final ColorSetting startFill = this.register(
      new ColorSetting("StartFill", new Color(255, 255, 255, 100), () -> this.page.is(PacketMineModule.Page.Render))
   );
   private final ColorSetting startOutline = this.register(
      new ColorSetting("StartOutline", new Color(255, 255, 255, 100), () -> this.page.is(PacketMineModule.Page.Render))
   );
   private final ColorSetting endFill = this.register(
      new ColorSetting("EndFill", new Color(255, 255, 255, 100), () -> this.page.is(PacketMineModule.Page.Render))
   );
   private final ColorSetting endOutline = this.register(
      new ColorSetting("EndOutline", new Color(255, 255, 255, 100), () -> this.page.is(PacketMineModule.Page.Render))
   );
   private final ColorSetting doubleFill = this.register(new ColorSetting("DoubleFill", new Color(88, 94, 255, 100), () -> {
      boolean flag;
      if (this.doubleBreak.getValue() && this.page.is(PacketMineModule.Page.Render)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final ColorSetting doubleOutline = this.register(new ColorSetting("DoubleOutline", new Color(88, 94, 255, 100), () -> {
      boolean flag;
      if (this.doubleBreak.getValue() && this.page.is(PacketMineModule.Page.Render)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting text = this.register(new BooleanSetting("Text", true, () -> this.page.is(PacketMineModule.Page.Render)));
   private final BooleanSetting box = this.register(new BooleanSetting("Box", true, () -> this.page.is(PacketMineModule.Page.Render)));
   private final BooleanSetting outline = this.register(new BooleanSetting("Outline", true, () -> this.page.is(PacketMineModule.Page.Render)));
   private final Stopwatch field_3zaPgGl7 = new Stopwatch();
   private final Stopwatch field_0yT7xm = new Stopwatch();
   private final Stopwatch field_52jzVG = new Stopwatch();
   private final Stopwatch field_25vJ = new Stopwatch();
   private final Stopwatch field_4YC8P = new Stopwatch();
   private final Stopwatch i1RF = new Stopwatch();
   public static boolean juZU7667z = false;
   public static boolean KWPP = false;
   int field_5yWD1Tx = -1;
   Vec3d field_4cKPVcI = null;
   Runnable wrGAhn0;
   BlockPos GUP3TX;
   private volatile BlockPos z26Shp5oZ;
   private PacketMineModule.BreakCheck WZdjqv67A;
   boolean cofK6Qkk = false;
   int field_3t00G = 0;
   double lXN32rsW;
   double field_45ZvgX86;
   boolean F1T9uRR6 = false;
   boolean JBKh1 = false;
   int mKpz4RO = 0;

   public PacketMineModule() {
      super("PacketMine", ClientModule.Category.Player);
      this.setLocalizedName("发包挖掘");
      INSTANCE = this;
   }

   public static BlockPos method94() {
      return INSTANCE.isEnabled() ? INSTANCE.GUP3TX : null;
   }

   @Override
   public String getInfo() {
      if (this.method97()) {
         return "Checking";
      }

      if (Un4Dz99r >= 1.0) {
         return "Done";
      }

      String s = this.eLy06Lz4f.format(Un4Dz99r * 100.0);
      return s + "%";
   }

   @EventHandler
   public void method22(Type002 var1) {
      if (this.startRotate.getValue() && this.method27() && this.field_4cKPVcI != null && !this.field_0yT7xm.passedMillis(this.sync.getValue())) {
         var1.method7(this.field_4cKPVcI, this.steps.getFloat(), this.priority.getFloat());
      }
   }

   @Override
   public void onUpdate() {
      this.method95();
   }

   @Override
   public void onDisable() {
      this.method95();
   }

   @Override
   public void onTick() {
      this.method95();
   }

   private void method95() {
      this.z26Shp5oZ = null;
      this.WZdjqv67A = null;
      this.wrGAhn0 = null;
      KWPP = false;
      juZU7667z = false;
      this.cofK6Qkk = false;
      iV9FO3Zv = null;
      this.GUP3TX = null;
      this.field_3t00G = 0;
      Un4Dz99r = 0.0;
   }

   private boolean method96() {
      int i = this.maxBreak.getInt();
      boolean flag;
      if (i > 0 && this.field_3t00G >= i && !KWPP) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private boolean method97() {
      boolean flag;
      if (this.WZdjqv67A != null && !this.WZdjqv67A.JW1a) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public void method98(ClientWorld var1, BlockPos var2, BlockState var3) {
      if (this.WZdjqv67A != null && this.WZdjqv67A.Kj6sW == var1 && this.WZdjqv67A.field_97RLGK2pa.equals(var2) && !var3.isOf(this.WZdjqv67A.j44aw8e)) {
         this.WZdjqv67A.d6KtB = true;
      }
   }

   public void method99(ClientWorld var1, int var2) {
      if (this.method97() && this.WZdjqv67A.Kj6sW == var1 && var2 >= this.WZdjqv67A.h8cs) {
         this.WZdjqv67A.nIldZQK7 = Math.min(this.WZdjqv67A.nIldZQK7, System.nanoTime() + 200000000L);
      }
   }

   private boolean method100() {
      if (this.WZdjqv67A == null) {
         return false;
      }

      if (!this.breakCheck.getValue() || !this.WZdjqv67A.field_97RLGK2pa.equals(this.GUP3TX)) {
         this.WZdjqv67A = null;
         return false;
      }

      if (this.WZdjqv67A.Kj6sW == mc.world && mc.world.isChunkLoaded(this.WZdjqv67A.field_97RLGK2pa) && !mc.player.isDead()) {
         BlockState blockstate = mc.world.getBlockState(this.WZdjqv67A.field_97RLGK2pa);
         if (!this.WZdjqv67A.d6KtB && blockstate.isOf(this.WZdjqv67A.j44aw8e)) {
            if (this.WZdjqv67A.JW1a) {
               return false;
            }

            if (System.nanoTime() < this.WZdjqv67A.nIldZQK7) {
               return true;
            }

            this.WZdjqv67A.JW1a = true;
            this.cofK6Qkk = false;
            KWPP = false;
            juZU7667z = false;
            if (this.WZdjqv67A.field_97RLGK2pa.equals(iV9FO3Zv)) {
               iV9FO3Zv = null;
            }

            Un4Dz99r = 0.0;
            this.field_3zaPgGl7.reset();
            this.F1MOOTk3m.method313();
            return false;
         } else {
            if (!this.WZdjqv67A.d6KtB && System.nanoTime() < this.WZdjqv67A.nIldZQK7) {
               return true;
            }

            boolean flag1;
            if (this.WZdjqv67A.d6KtB && blockstate.isAir()) {
               flag1 = true;
            } else {
               flag1 = false;
            }

            boolean flag = flag1;
            this.z26Shp5oZ = null;
            this.WZdjqv67A = null;
            juZU7667z = false;
            this.field_3t00G = 0;
            KWPP = flag;
            if (!KWPP) {
               this.cofK6Qkk = false;
               if (this.GUP3TX.equals(iV9FO3Zv)) {
                  iV9FO3Zv = null;
               }

               this.GUP3TX = null;
               Un4Dz99r = 0.0;
               return true;
            } else {
               return false;
            }
         }
      } else {
         this.method95();
         return true;
      }
   }

   private void method101() {
      if (this.autoSwitch.getValue() && this.doubleBreak.getValue()) {
         int i = -1;
         if (iV9FO3Zv != null) {
            float f = 1.0F;

            for (int j = 0; j < 9; j++) {
               ItemStack itemstack = mc.player.getInventory().getStack(j);
               float f1;
               float f2;
               if (itemstack != ItemStack.EMPTY
                  && (
                           f2 = EnchantmentHelper.getLevel(
                              (RegistryEntry)mc.world
                                 .getRegistryManager()
                                 .get(Enchantments.EFFICIENCY.getRegistryRef())
                                 .getEntry(Enchantments.EFFICIENCY)
                                 .get(),
                              itemstack
                           )
                        )
                        + (f1 = itemstack.getMiningSpeedMultiplier(mc.world.getBlockState(iV9FO3Zv)))
                     > f) {
                  f = f2 + f1;
                  i = j;
               }
            }
         }

         if (i != -1
            && !mc.options.useKey.isPressed()
            && !mc.options.attackKey.isPressed()
            && !mc.player.isUsingItem()
            && this.field_52jzVG.passedMillis(this.method112(iV9FO3Zv, i, this.start.getValue()))) {
            if (i != mc.player.getInventory().selectedSlot) {
               this.mKpz4RO = mc.player.getInventory().selectedSlot;
               Type082.fre9(i);
               this.JBKh1 = true;
            }
         } else if (this.JBKh1) {
            Type082.fre9(this.mKpz4RO);
            this.JBKh1 = false;
         }
      }
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!isClientUnavailable()) {
         if (this.z26Shp5oZ == null || !mc.player.isDead() && !mc.player.isCreative() && mc.world.isChunkLoaded(this.z26Shp5oZ)) {
            if (iV9FO3Zv != null) {
               int i = this.method117(iV9FO3Zv);
               if (i == -1) {
                  i = mc.player.getInventory().selectedSlot;
               }

               this.field_45ZvgX86 = this.method112(iV9FO3Zv, i, 1.0);
               if (!this.fre9(iV9FO3Zv) && !isMiningRestricted(iV9FO3Zv)) {
                  double d0 = this.method112(iV9FO3Zv, mc.player.getInventory().selectedSlot, 1.0);
                  if (this.field_52jzVG.passedMillis(d0 * this.timeOut.getValue())) {
                     iV9FO3Zv = null;
                  }
               } else {
                  iV9FO3Zv = null;
               }
            }

            if (this.wrGAhn0 != null && var1.method181() && !mc.player.isUsingItem()) {
               this.wrGAhn0.run();
               this.wrGAhn0 = null;
            }

            if ((!this.timing.is(Enum073.Pre) || !var1.method180()) && (!this.timing.is(Enum073.Post) || !var1.method181())) {
               if (mc.player.isDead()) {
                  iV9FO3Zv = null;
               }

               this.method101();
               if (mc.player.isCreative()) {
                  this.WZdjqv67A = null;
                  this.cofK6Qkk = false;
                  juZU7667z = false;
                  KWPP = false;
                  this.field_3t00G = 0;
                  this.GUP3TX = null;
                  Un4Dz99r = 0.0;
               } else if (this.wrGAhn0 == null && !this.method100()) {
                  if (this.GUP3TX == null) {
                     this.field_3t00G = 0;
                     this.cofK6Qkk = false;
                     juZU7667z = false;
                     KWPP = false;
                     Un4Dz99r = 0.0;
                  } else {
                     int j = this.method117(this.GUP3TX);
                     if (j == -1) {
                        j = mc.player.getInventory().selectedSlot;
                     }

                     this.lXN32rsW = this.method111(this.GUP3TX, j);
                     if (this.WZdjqv67A != null && this.WZdjqv67A.JW1a) {
                        double d1 = this.method112(this.GUP3TX, j, 1.0);
                        this.lXN32rsW = Math.max(this.lXN32rsW, Math.ceil(d1 / 50.0) * 50.0 + 50.0);
                     }

                     Un4Dz99r = this.field_3zaPgGl7.elapsedMillis() / this.lXN32rsW;
                     if (this.fre9(this.GUP3TX)) {
                        this.z26Shp5oZ = null;
                        KWPP = true;
                        this.field_3t00G = 0;
                     }

                     if (!this.method96() && (this.wait.getValue() || !this.fre9(this.GUP3TX) || this.instant.getValue())) {
                        if (isMiningRestricted(this.GUP3TX)) {
                           if (this.unbreakableCancel.getValue()) {
                              this.z26Shp5oZ = null;
                              this.WZdjqv67A = null;
                              this.GUP3TX = null;
                              this.cofK6Qkk = false;
                              juZU7667z = false;
                              KWPP = false;
                           }

                           this.field_3t00G = 0;
                        } else if (MathHelper.sqrt((float)mc.player.getEyePos().squaredDistanceTo(this.GUP3TX.toCenterPos())) > this.range.getValue()) {
                           if (this.farCancel.getValue()) {
                              this.z26Shp5oZ = null;
                              this.WZdjqv67A = null;
                              this.cofK6Qkk = false;
                              juZU7667z = false;
                              KWPP = false;
                              this.field_3t00G = 0;
                              this.GUP3TX = null;
                           }
                        } else if (!this.usingPause.getValue()
                           || !mc.player.isUsingItem()
                           || this.allowOffhand.getValue() && mc.player.getActiveHand() != Hand.MAIN_HAND) {
                           if (!this.pause.method1797()) {
                              if (!BlinkModule.INSTANCE.isEnabled() || !BlinkModule.INSTANCE.pauseModule.getValue()) {
                                 if (!this.GUP3TX.equals(AutoAnchorModule.INSTANCE.Z3a1l) || !(Type083.method54(method94()) instanceof RespawnAnchorBlock)) {
                                    if (this.hotbarSwap.getValue() || Type046.IJOI2()) {
                                       if (this.fre9(this.GUP3TX)) {
                                          if (this.method109()) {
                                             for (Direction direction : Direction.values()) {
                                                Type036.method762(this.GUP3TX.offset(direction), this.placeRotate.getValue(), true);
                                             }
                                          }

                                          if (this.field_4YC8P.passedMillis(this.placeDelay.getValue())
                                             && Type083.method298(this.GUP3TX)
                                             && mc.currentScreen == null) {
                                             if (this.enderChest.method1797()) {
                                                int l = this.method108(Blocks.ENDER_CHEST);
                                                if (l != -1) {
                                                   int k1 = mc.player.getInventory().selectedSlot;
                                                   this.DyfdmL4(l, l);
                                                   Type083.method1754(this.GUP3TX, this.placeRotate.getValue(), true);
                                                   this.DyfdmL4(k1, l);
                                                   this.field_4YC8P.reset();
                                                }
                                             } else {
                                                int k;
                                                if (this.obsidian.method1797() && (k = this.method108(Blocks.OBSIDIAN)) != -1) {
                                                   boolean flag1 = false;
                                                   if (this.method109()) {
                                                      for (Entity entity : Type083.method1746(new Box(this.GUP3TX.up()))) {
                                                         if (entity instanceof EndCrystalEntity) {
                                                            flag1 = true;
                                                            break;
                                                         }
                                                      }
                                                   }

                                                   if (!flag1 || this.spamPlace.getValue()) {
                                                      int j1 = mc.player.getInventory().selectedSlot;
                                                      this.DyfdmL4(k, k);
                                                      Type083.method1754(this.GUP3TX, this.placeRotate.getValue(), true);
                                                      this.DyfdmL4(j1, k);
                                                      this.field_4YC8P.reset();
                                                   }
                                                }
                                             }
                                          }

                                          this.field_3t00G = 0;
                                       } else if (this.method51(this.GUP3TX.up())
                                          && this.method109()
                                          && (
                                             this.field_4YC8P.passedMillis(this.placeDelay.getValue())
                                                ? (
                                                   this.detectProgress.getValue()
                                                      ? this.field_3zaPgGl7.elapsedMillis() / this.lXN32rsW >= this.progress.getValue() && !this.method104()
                                                      : !this.method104()
                                                )
                                                : this.cofK6Qkk
                                          )) {
                                          return;
                                       }

                                       if (this.waitPlace.getValue()) {
                                          for (Direction direction2 : Direction.values()) {
                                             if (this.GUP3TX.offset(direction2).equals(AutoCrystalModule.INSTANCE.lnob)) {
                                                if (AutoCrystalModule.INSTANCE.method1170(this.GUP3TX, false, false)) {
                                                   return;
                                                }
                                                break;
                                             }
                                          }
                                       }

                                       if (this.field_25vJ.passedMillis((long)this.stopDelay.getValue())) {
                                          if (this.cofK6Qkk) {
                                             if (this.fre9(this.GUP3TX)) {
                                                return;
                                             }

                                             if (this.onlyGround.getValue() && !mc.player.isOnGround() && !Type046.method938()) {
                                                return;
                                             }

                                             if (this.field_3zaPgGl7.passedMillis((long)this.lXN32rsW)) {
                                                if (mc.player.isUsingItem()) {
                                                   return;
                                                }

                                                if (this.endRotate.getValue()
                                                   && this.method27()
                                                   && !this.method28(this.GUP3TX.toCenterPos().offset(Type083.method1766(this.GUP3TX), 0.5))) {
                                                   return;
                                                }

                                                int i1 = mc.player.getInventory().selectedSlot;
                                                boolean flag;
                                                if (this.hotbarSwap.getValue()) {
                                                   flag = j != i1;
                                                } else {
                                                   if (j < 9) {
                                                      j += 36;
                                                   }

                                                   flag = i1 + 36 != j;
                                                }

                                                if (flag) {
                                                   if (this.hotbarSwap.getValue()) {
                                                      Type082.fre9(j);
                                                   } else {
                                                      mc.interactionManager
                                                         .clickSlot(mc.player.currentScreenHandler.syncId, j, i1, SlotActionType.SWAP, mc.player);
                                                   }
                                                }

                                                int l1 = j;
                                                BlockPos blockpos = this.GUP3TX.toImmutable();
                                                Block block = mc.world.getBlockState(blockpos).getBlock();
                                                ClientWorld clientworld = mc.world;
                                                this.wrGAhn0 = () -> {
                                                   if (clientworld == mc.world) {
                                                      if (blockpos.equals(this.GUP3TX)
                                                         && mc.world.getBlockState(blockpos).isOf(block)
                                                         && (this.WZdjqv67A == null || !this.WZdjqv67A.d6KtB)
                                                         && (
                                                            !this.endRotate.getValue()
                                                               || this.method28(blockpos.toCenterPos().offset(Type083.method1766(blockpos), 0.5))
                                                         )) {
                                                         method1298(
                                                            var3xx -> {
                                                               PacketMineModule packetminemodule2;
                                                               PacketMineModule.BreakCheck packetminemodule$breakcheck;
                                                               if (this.breakCheck.getValue()) {
                                                                  PacketMineModule packetminemodule = this;
                                                                  packetminemodule$breakcheck = new PacketMineModule.BreakCheck(blockpos, block, var3xx);
                                                                  packetminemodule2 = packetminemodule;
                                                               } else {
                                                                  PacketMineModule packetminemodule1 = this;
                                                                  packetminemodule$breakcheck = null;
                                                                  packetminemodule2 = packetminemodule1;
                                                               }

                                                               packetminemodule2.WZdjqv67A = packetminemodule$breakcheck;
                                                               return new PlayerActionC2SPacket(
                                                                  Action.STOP_DESTROY_BLOCK, blockpos, Type083.method1766(blockpos), var3xx
                                                               );
                                                            }
                                                         );
                                                         if (this.endSwing.getValue()) {
                                                            Type046.method946(Hand.MAIN_HAND, this.swingSide.getValue());
                                                         }

                                                         if (flag) {
                                                            if (this.hotbarSwap.getValue()) {
                                                               Type082.fre9(i1);
                                                            } else {
                                                               mc.interactionManager
                                                                  .clickSlot(mc.player.currentScreenHandler.syncId, l1, i1, SlotActionType.SWAP, mc.player);
                                                               Type046.method947();
                                                            }
                                                         }

                                                         this.field_3t00G++;
                                                         this.field_25vJ.reset();
                                                         this.i1RF.reset();
                                                         if (this.afterBreak.getValue() && this.method109()) {
                                                            for (Direction direction3 : Direction.values()) {
                                                               Type036.method762(this.GUP3TX.offset(direction3), this.placeRotate.getValue(), true);
                                                            }
                                                         }

                                                         if (!this.breakCheck.getValue() && this.setAir.getValue()) {
                                                            mc.world.setBlockState(this.GUP3TX, Blocks.AIR.getDefaultState());
                                                         }

                                                         if (this.endRotate.getValue() && !this.method27()) {
                                                            Frog.ROTATION.method1559();
                                                         }

                                                         boolean flag2;
                                                         if (!this.breakCheck.getValue()) {
                                                            flag2 = true;
                                                         } else {
                                                            flag2 = false;
                                                         }

                                                         juZU7667z = flag2;
                                                      } else {
                                                         if (flag) {
                                                            if (this.hotbarSwap.getValue()) {
                                                               Type082.fre9(i1);
                                                            } else {
                                                               mc.interactionManager
                                                                  .clickSlot(mc.player.currentScreenHandler.syncId, l1, i1, SlotActionType.SWAP, mc.player);
                                                               Type046.method947();
                                                            }
                                                         }
                                                      }
                                                   }
                                                };
                                                if (!this.n121.getValue()) {
                                                   this.wrGAhn0.run();
                                                   this.wrGAhn0 = null;
                                                }
                                             }
                                          } else {
                                             if (!this.i1RF.passedMillis(this.startDelay.getInt())) {
                                                return;
                                             }

                                             if (!this.mineAir.getValue() && this.fre9(this.GUP3TX)) {
                                                return;
                                             }

                                             Direction direction1 = Type083.method1766(this.GUP3TX);
                                             if (this.startRotate.getValue()) {
                                                Vec3i vec3i = direction1.getVector();
                                                if (!this.method28(
                                                   this.GUP3TX.toCenterPos().add(new Vec3d(vec3i.getX() * 0.5, vec3i.getY() * 0.5, vec3i.getZ() * 0.5))
                                                )) {
                                                   return;
                                                }
                                             }

                                             this.field_3zaPgGl7.reset();
                                             this.F1MOOTk3m.method313();
                                             if (this.swing.getValue()) {
                                                Type046.method946(Hand.MAIN_HAND, this.swingSide.getValue());
                                             }

                                             if (this.doubleBreak.getValue() && this.WZdjqv67A == null) {
                                                if (iV9FO3Zv == null || this.fre9(iV9FO3Zv)) {
                                                   double d2 = this.method112(this.GUP3TX, j, 1.0);
                                                   this.field_203wVkjlY.method313();
                                                   this.field_203wVkjlY.method1331((long)d2);
                                                   this.field_52jzVG.reset();
                                                   iV9FO3Zv = this.GUP3TX;
                                                }

                                                this.method103(direction1);
                                             }

                                             method1298(var2x -> new PlayerActionC2SPacket(Action.START_DESTROY_BLOCK, this.GUP3TX, direction1, var2x));
                                             if (this.startRotate.getValue() && !this.method27()) {
                                                Frog.ROTATION.method1559();
                                             }

                                             this.i1RF.reset();
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     } else {
                        this.z26Shp5oZ = null;
                        this.WZdjqv67A = null;
                        if (this.GUP3TX.equals(iV9FO3Zv)) {
                           iV9FO3Zv = null;
                        }

                        this.cofK6Qkk = false;
                        juZU7667z = false;
                        KWPP = false;
                        this.field_3t00G = 0;
                        this.GUP3TX = null;
                     }
                  }
               }
            }
         } else {
            this.method95();
            this.method101();
         }
      }
   }

   private void method102(BlockPos var1) {
      mc.world.getBlockState(var1).getBlock().onBreak(mc.world, var1, mc.world.getBlockState(var1), mc.player);
   }

   void method103(Direction var1) {
      method1298(var2 -> new PlayerActionC2SPacket(Action.START_DESTROY_BLOCK, this.GUP3TX, var1, var2));
      method1298(var2 -> new PlayerActionC2SPacket(Action.STOP_DESTROY_BLOCK, this.GUP3TX, var1, var2));
   }

   boolean method104() {
      int i = this.method107();
      if (i != -1) {
         int j = mc.player.getInventory().selectedSlot;
         this.DyfdmL4(i, i);
         Type083.method1753(this.GUP3TX.up(), this.placeRotate.getValue());
         this.DyfdmL4(j, i);
         this.field_4YC8P.reset();
         boolean flag;
         if (!this.waitPlace.getValue()) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      } else {
         return true;
      }
   }

   @EventHandler
   public void onAttackBlock(AttackBlockEvent var1) {
      if (!isClientUnavailable()) {
         if (!mc.player.isCreative()) {
            var1.cancel();
            BlockPos blockpos = var1.method163();
            if (blockpos.equals(this.GUP3TX)) {
               if (this.z26Shp5oZ == null && (this.WZdjqv67A != null || !this.fre9(blockpos))) {
                  if (!blockpos.equals(iV9FO3Zv)) {
                     iV9FO3Zv = null;
                  }

                  this.z26Shp5oZ = this.GUP3TX;
               }
            } else if (!isMiningRestricted(blockpos)) {
               if (Type083.method1767(blockpos) != null || this.method118(blockpos)) {
                  if (!(MathHelper.sqrt((float)mc.player.getEyePos().squaredDistanceTo(blockpos.toCenterPos())) > this.range.getValue())) {
                     if (this.z26Shp5oZ == null) {
                        iV9FO3Zv = null;
                     }

                     this.WZdjqv67A = null;
                     this.GUP3TX = blockpos.toImmutable();
                     this.z26Shp5oZ = this.GUP3TX;
                     this.field_3t00G = 0;
                     this.cofK6Qkk = false;
                     juZU7667z = false;
                     KWPP = false;
                     this.field_3zaPgGl7.reset();
                     this.F1MOOTk3m.method313();
                     if (!BlinkModule.INSTANCE.isEnabled() || !BlinkModule.INSTANCE.pauseModule.getValue()) {
                        Direction direction = Type083.method1766(this.GUP3TX);
                        if (this.startRotate.getValue()) {
                           Vec3i vec3i = direction.getVector();
                           if (!this.method28(this.GUP3TX.toCenterPos().add(new Vec3d(vec3i.getX() * 0.5, vec3i.getY() * 0.5, vec3i.getZ() * 0.5)))) {
                              return;
                           }
                        }

                        if (this.i1RF.passedMillis(this.startDelay.getInt())) {
                           if (this.swing.getValue()) {
                              Type046.method946(Hand.MAIN_HAND, this.swingSide.getValue());
                           }

                           if (this.doubleBreak.getValue()) {
                              if (iV9FO3Zv == null || this.fre9(iV9FO3Zv)) {
                                 int j = this.method117(this.GUP3TX);
                                 if (j == -1) {
                                    j = mc.player.getInventory().selectedSlot;
                                 }

                                 this.field_45ZvgX86 = this.method112(this.GUP3TX, j, 1.0);
                                 this.field_203wVkjlY.method313();
                                 this.field_203wVkjlY.method1331((long)this.field_45ZvgX86);
                                 this.field_52jzVG.reset();
                                 iV9FO3Zv = this.GUP3TX;
                              }

                              this.method103(direction);
                           }

                           int i;
                           if ((i = this.method117(this.GUP3TX)) == -1) {
                              i = mc.player.getInventory().selectedSlot;
                           }

                           this.lXN32rsW = this.method111(this.GUP3TX, i);
                           method1298(var2x -> new PlayerActionC2SPacket(Action.START_DESTROY_BLOCK, this.GUP3TX, direction, var2x));
                           if (this.startRotate.getValue() && !this.method27()) {
                              Frog.ROTATION.method1559();
                           }

                           this.i1RF.reset();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public void cry2dN3u(BlockPos var1) {
      if (!isClientUnavailable()) {
         if (mc.player.isCreative()) {
            mc.interactionManager.attackBlock(var1, Type083.method1766(var1));
         } else if (this.isDisabled()) {
            mc.interactionManager.attackBlock(var1, Type083.method1766(var1));
         } else if (this.z26Shp5oZ == null) {
            if (!var1.equals(this.GUP3TX)) {
               if (!isMiningRestricted(var1)) {
                  if (this.GUP3TX == null || !this.preferWeb.getValue() || Type083.method54(this.GUP3TX) != Blocks.COBWEB) {
                     if (this.GUP3TX == null || !this.preferHead.getValue() || !mc.player.isCrawling() || !Type046.method943(true).up().equals(this.GUP3TX)) {
                        if (Type083.method1767(var1) != null || this.method118(var1)) {
                           if (!(MathHelper.sqrt((float)mc.player.getEyePos().squaredDistanceTo(var1.toCenterPos())) > this.range.getValue())) {
                              this.WZdjqv67A = null;
                              this.GUP3TX = var1.toImmutable();
                              this.field_3t00G = 0;
                              this.cofK6Qkk = false;
                              juZU7667z = false;
                              KWPP = false;
                              this.field_3zaPgGl7.reset();
                              this.F1MOOTk3m.method313();
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   boolean method28(Vec3d var1) {
      if (!this.method27()) {
         Frog.ROTATION.method1560(var1);
         return true;
      }

      this.field_0yT7xm.reset();
      this.field_4cKPVcI = var1;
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

   @Override
   public void onRender3D(MatrixStack var1) {
      if (!mc.player.isCreative()) {
         if (iV9FO3Zv != null) {
            if (this.fre9(iV9FO3Zv)) {
               iV9FO3Zv = null;
               return;
            }

            if (!this.checkDouble.getValue() || !iV9FO3Zv.equals(this.GUP3TX)) {
               this.field_203wVkjlY.method1331((long)this.field_45ZvgX86);
               double d0 = this.field_203wVkjlY.method1475(this.ease.getValue());
               if (this.box.getValue()) {
                  Type059.method1429(var1, this.method105(iV9FO3Zv, d0), this.doubleFill.getValue());
               }

               if (this.outline.getValue()) {
                  Type059.method1430(var1, this.method106(iV9FO3Zv, d0), this.doubleOutline.getValue());
               }
            }
         }

         if (this.GUP3TX != null) {
            Un4Dz99r = this.field_3zaPgGl7.elapsedMillis() / this.lXN32rsW;
            this.F1MOOTk3m.method1331((long)this.lXN32rsW);
            double d1 = this.F1MOOTk3m.method1475(this.ease.getValue());
            if (isMiningRestricted(this.GUP3TX)) {
               if (this.box.getValue()) {
                  Type059.method1429(var1, new Box(this.GUP3TX), this.startFill.getValue());
               }

               if (this.outline.getValue()) {
                  Type059.method1430(var1, new Box(this.GUP3TX), this.startOutline.getValue());
               }

               return;
            }

            if (this.box.getValue()) {
               Type059.method1429(var1, this.method105(this.GUP3TX, d1), this.method76(this.F1MOOTk3m.method1475(this.fadeEase.getValue())));
            }

            if (this.outline.getValue()) {
               Type059.method1430(var1, this.method106(this.GUP3TX, d1), this.method116(this.F1MOOTk3m.method1475(this.fadeEase.getValue())));
            }

            if (this.text.getValue()) {
               if (this.method97()) {
                  Type059.method1426("Checking", this.GUP3TX.toCenterPos(), -1);
               } else if (this.fre9(this.GUP3TX)) {
                  Type059.method1426("Waiting", this.GUP3TX.toCenterPos(), -1);
               } else if ((int)this.field_3zaPgGl7.elapsedMillis() < this.lXN32rsW) {
                  String s = this.eLy06Lz4f.format(Un4Dz99r * 100.0);
                  Type059.method1426(s + "%", this.GUP3TX.toCenterPos(), -1);
               } else {
                  Type059.method1426("100.0%", this.GUP3TX.toCenterPos(), -1);
               }
            }
         } else {
            Un4Dz99r = 0.0;
         }
      } else {
         Un4Dz99r = 0.0;
      }
   }

   private Box method105(BlockPos var1, double var2) {
      switch ((PacketMineModule.Animation)this.animation.getValue()) {
         case Center:
            var2 = (1.0 - var2) / 2.0;
            return new Box(var1).shrink(var2, var2, var2).shrink(-var2, -var2, -var2);
         case Grow:
            var2 = (1.0 - var2) / 2.0;
            return new Box(var1).shrink(var2, 0.0, var2).shrink(-var2, 0.0, -var2);
         case Up:
            return new Box(var1.getX(), var1.getY(), var1.getZ(), var1.getX() + 1, var1.getY() + var2, var1.getZ() + 1);
         case Down:
            return new Box(var1.getX(), var1.getY() + 1 - var2, var1.getZ(), var1.getX() + 1, var1.getY() + 1, var1.getZ() + 1);
         case Oscillation:
            return new Box(var1).shrink(var2, var2, var2).shrink(-var2, -var2, -var2);
         default:
            return new Box(var1);
      }
   }

   private Box method106(BlockPos var1, double var2) {
      var2 = Math.min(var2 + this.expandLine.getValue(), 1.0);
      switch ((PacketMineModule.Animation)this.animation.getValue()) {
         case Center:
            var2 = (1.0 - var2) / 2.0;
            return new Box(var1).shrink(var2, var2, var2).shrink(-var2, -var2, -var2);
         case Grow:
            var2 = (1.0 - var2) / 2.0;
            return new Box(var1).shrink(var2, 0.0, var2).shrink(-var2, 0.0, -var2);
         case Up:
            return new Box(var1.getX(), var1.getY(), var1.getZ(), var1.getX() + 1, var1.getY() + var2, var1.getZ() + 1);
         case Down:
            return new Box(var1.getX(), var1.getY() + 1 - var2, var1.getZ(), var1.getX() + 1, var1.getY() + 1, var1.getZ() + 1);
         case Oscillation:
            return new Box(var1).shrink(var2, var2, var2).shrink(-var2, -var2, -var2);
         default:
            return new Box(var1);
      }
   }

   @EventHandler(priority = 1000)
   public void onPacketEventSend(PacketEvent.Send var1) {
      BlockPos blockpos = this.z26Shp5oZ;
      if (blockpos != null && var1.getPacket() instanceof PlayerActionC2SPacket playeractionc2spacket) {
         switch (playeractionc2spacket.getAction()) {
            case START_DESTROY_BLOCK:
            case STOP_DESTROY_BLOCK:
               if (!blockpos.equals(playeractionc2spacket.getPos())) {
                  var1.cancel();
               }
               break;
            case ABORT_DESTROY_BLOCK:
               var1.cancel();
         }
      }
   }

   @EventHandler(priority = -200)
   public void onPacketEventSend2(PacketEvent.Send var1) {
      if (!isClientUnavailable() && !mc.player.isCreative()) {
         if (var1.getPacket() instanceof PlayerMoveC2SPacket) {
            if (this.bypassGround.getValue()
               && !mc.player.isFallFlying()
               && this.GUP3TX != null
               && !this.fre9(this.GUP3TX)
               && this.bypassTime.getValue() > 0.0
               && MathHelper.sqrt((float)this.GUP3TX.toCenterPos().squaredDistanceTo(mc.player.getEyePos())) <= this.range.getFloat() + 2.0F) {
               double d0 = this.lXN32rsW - this.bypassTime.getValue();
               if (d0 <= 0.0 || this.field_3zaPgGl7.passedMillis((long)d0)) {
                  this.F1T9uRR6 = true;
                  ((IPlayerMoveC2SPacket)var1.getPacket()).setOnGround(true);
               }
            } else {
               this.F1T9uRR6 = false;
            }
         } else if (var1.getPacket() instanceof UpdateSelectedSlotC2SPacket updateselectedslotc2spacket) {
            if (updateselectedslotc2spacket.getSelectedSlot() != this.field_5yWD1Tx) {
               this.field_5yWD1Tx = updateselectedslotc2spacket.getSelectedSlot();
               if (this.switchReset.getValue()) {
                  this.cofK6Qkk = false;
                  juZU7667z = false;
                  KWPP = false;
                  this.field_3zaPgGl7.reset();
                  this.F1MOOTk3m.method313();
               }
            }
         } else if (var1.getPacket() instanceof PlayerActionC2SPacket playeractionc2spacket) {
            if (playeractionc2spacket.getAction() == Action.START_DESTROY_BLOCK) {
               if (this.GUP3TX == null || !playeractionc2spacket.getPos().equals(this.GUP3TX)) {
                  return;
               }

               if (this.grimDisabler.getValue()) {
                  mc.getNetworkHandler()
                     .sendPacket(new PlayerActionC2SPacket(Action.STOP_DESTROY_BLOCK, playeractionc2spacket.getPos(), playeractionc2spacket.getDirection()));
               }

               this.cofK6Qkk = true;
            } else if (playeractionc2spacket.getAction() == Action.STOP_DESTROY_BLOCK) {
               if (this.GUP3TX == null || !playeractionc2spacket.getPos().equals(this.GUP3TX)) {
                  return;
               }

               if (!this.instant.getValue()) {
                  this.cofK6Qkk = false;
                  juZU7667z = false;
                  KWPP = false;
               }
            }
         }
      }
   }

   boolean method51(BlockPos var1) {
      BlockPos blockpos = var1.down();
      BlockPos blockpos1 = blockpos.up();
      boolean flag;
      if (Type083.method54(blockpos) != Blocks.BEDROCK && Type083.method54(blockpos) != Blocks.OBSIDIAN
         || Type083.method1767(blockpos) == null
         || !this.DyfdmL4(blockpos1)
         || !this.DyfdmL4(blockpos1.up())
         || ClientSettingModule.INSTANCE.n112.getValue() && !mc.world.isAir(blockpos1.up())) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   boolean DyfdmL4(BlockPos var1) {
      for (Entity entity : Type083.method1746(new Box(var1))) {
         if (!(entity instanceof ItemEntity) && (!(entity instanceof ArmorStandEntity) || !AntiCheatModule.INSTANCE.ignoreArmorStand.getValue())) {
            return false;
         }
      }

      return true;
   }

   void DyfdmL4(int var1, int var2) {
      if (!this.inventorySwap.getValue()) {
         Type082.fre9(var1);
      } else {
         Type082.fre9(var2, mc.player.getInventory().selectedSlot);
      }
   }

   int method107() {
      return this.inventorySwap.getValue() ? Type082.method433(Items.END_CRYSTAL) : Type082.method1709(Items.END_CRYSTAL);
   }

   int method108(Block var1) {
      return this.inventorySwap.getValue() ? Type082.method1731(var1) : Type082.method108(var1);
   }

   boolean method109() {
      boolean flag;
      if ((!this.crystal.getValue() || this.onlyCev.getValue() && !this.obsidian.method1797()) && !CevBreakerModule.INSTANCE.isEnabled()) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public static double method110(BlockPos var0) {
      int i = INSTANCE.method117(var0);
      if (i == -1) {
         i = mc.player.getInventory().selectedSlot;
      }

      return INSTANCE.method111(var0, i);
   }

   double method111(BlockPos var1, int var2) {
      return this.method112(var1, var2, this.damage.getValue());
   }

   double method112(BlockPos var1, int var2, double var3) {
      return 1.0F / this.method113(var1, mc.player.getInventory().getStack(var2)) / 20.0F * 1000.0F * var3;
   }

   float method113(BlockPos var1, ItemStack var2) {
      BlockState blockstate = mc.world.getBlockState(var1);
      float f = blockstate.getHardness(mc.world, var1);
      if (f < 0.0F) {
         return 0.0F;
      }

      float f2;
      if (blockstate.isToolRequired() && !var2.isSuitableFor(blockstate)) {
         f2 = 100.0F;
      } else {
         f2 = 30.0F;
      }

      float f1 = f2;
      return this.method114(blockstate, var2) / f / f1;
   }

   float method114(BlockState var1, ItemStack var2) {
      float f = this.method115(var1, var2);
      int i;
      if (f > 1.0F
         && (
               i = EnchantmentHelper.getLevel(
                  (RegistryEntry)mc.world.getRegistryManager().get(Enchantments.EFFICIENCY.getRegistryRef()).getEntry(Enchantments.EFFICIENCY).get(), var2
               )
            )
            > 0
         && !var2.isEmpty()) {
         f += (float)(StrictMath.pow(i, 2.0) + 1.0);
      }

      if (mc.player.hasStatusEffect(StatusEffects.HASTE)) {
         f *= 1.0F + (mc.player.getStatusEffect(StatusEffects.HASTE).getAmplifier() + 1) * 0.2F;
      }

      if (mc.player.hasStatusEffect(StatusEffects.MINING_FATIGUE)) {
         float f5;
         float f6;
         switch (mc.player.getStatusEffect(StatusEffects.MINING_FATIGUE).getAmplifier()) {
            case 0:
               float f1 = f;
               f6 = 0.3F;
               f5 = f1;
               break;
            case 1:
               float f2 = f;
               f6 = 0.09F;
               f5 = f2;
               break;
            case 2:
               float f3 = f;
               f6 = 0.0027F;
               f5 = f3;
               break;
            default:
               float f4 = f;
               f6 = 8.1E-4F;
               f5 = f4;
         }

         f = f5 * f6;
      }

      if (mc.player.isSubmergedInWater()) {
         f *= (float)mc.player.getAttributeInstance(EntityAttributes.PLAYER_SUBMERGED_MINING_SPEED).getValue();
      }

      boolean flag1;
      if (this.checkWeb.getValue() && Frog.PLAYER.method62(mc.player) && mc.world.getBlockState(this.GUP3TX).getBlock() == Blocks.COBWEB) {
         flag1 = true;
      } else {
         flag1 = false;
      }

      boolean flag = flag1;
      if ((!mc.player.isOnGround() || flag)
         && INSTANCE.checkGround.getValue()
         && (
            !this.smart.getValue()
               || CriticalsModule.INSTANCE.mode.is(CriticalsModule.Mode.Ground) && CriticalsModule.INSTANCE.isEnabled()
               || mc.player.isFallFlying()
               || flag
         )) {
         f /= 5.0F;
      }

      float f7;
      if (f < 0.0F) {
         f7 = 0.0F;
      } else {
         f7 = f;
      }

      return f7;
   }

   float method115(BlockState var1, ItemStack var2) {
      float f = 1.0F;
      if (var2 != null && !var2.isEmpty()) {
         f *= var2.getMiningSpeedMultiplier(var1);
      }

      return f;
   }

   Color method76(double var1) {
      int i = this.startFill.getValue().getRed();
      int j = this.startFill.getValue().getGreen();
      int k = this.startFill.getValue().getBlue();
      int l = this.startFill.getValue().getAlpha();
      int i1 = this.endFill.getValue().getRed();
      int j1 = this.endFill.getValue().getGreen();
      int k1 = this.endFill.getValue().getBlue();
      int l1 = this.endFill.getValue().getAlpha();
      return new Color((int)(i + (i1 - i) * var1), (int)(j + (j1 - j) * var1), (int)(k + (k1 - k) * var1), (int)(l + (l1 - l) * var1));
   }

   Color method116(double var1) {
      int i = this.startOutline.getValue().getRed();
      int j = this.startOutline.getValue().getGreen();
      int k = this.startOutline.getValue().getBlue();
      int l = this.startOutline.getValue().getAlpha();
      int i1 = this.endOutline.getValue().getRed();
      int j1 = this.endOutline.getValue().getGreen();
      int k1 = this.endOutline.getValue().getBlue();
      int l1 = this.endOutline.getValue().getAlpha();
      return new Color((int)(i + (i1 - i) * var1), (int)(j + (j1 - j) * var1), (int)(k + (k1 - k) * var1), (int)(l + (l1 - l) * var1));
   }

   int method117(BlockPos var1) {
      if (this.hotbarSwap.getValue()) {
         int i = -1;
         float f3 = 1.0F;

         for (int j = 0; j < 9; j++) {
            ItemStack itemstack = mc.player.getInventory().getStack(j);
            float f4;
            float f5;
            if (itemstack != ItemStack.EMPTY
               && (
                        f5 = EnchantmentHelper.getLevel(
                           (RegistryEntry)mc.world.getRegistryManager().get(Enchantments.EFFICIENCY.getRegistryRef()).getEntry(Enchantments.EFFICIENCY).get(),
                           itemstack
                        )
                     )
                     + (f4 = itemstack.getMiningSpeedMultiplier(mc.world.getBlockState(var1)))
                  > f3) {
               f3 = f5 + f4;
               i = j;
            }
         }

         return i;
      } else {
         AtomicInteger atomicinteger = new AtomicInteger();
         atomicinteger.set(-1);
         float f = 1.0F;

         for (Entry entry : Type082.method1733().entrySet()) {
            float f1;
            float f2;
            if (!(((ItemStack)entry.getValue()).getItem() instanceof AirBlockItem)
               && (
                        f2 = EnchantmentHelper.getLevel(
                           (RegistryEntry)mc.world.getRegistryManager().get(Enchantments.EFFICIENCY.getRegistryRef()).getEntry(Enchantments.EFFICIENCY).get(),
                           (ItemStack)entry.getValue()
                        )
                     )
                     + (f1 = ((ItemStack)entry.getValue()).getMiningSpeedMultiplier(mc.world.getBlockState(var1)))
                  > f) {
               f = f2 + f1;
               atomicinteger.set((Integer)entry.getKey());
            }
         }

         return atomicinteger.get();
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

   private boolean method118(BlockPos var1) {
      if (Type046.method938()) {
         return true;
      }

      BlockPos blockpos = Type046.method943(true);
      return !this.method119(mc.player, blockpos) && !this.method119(mc.player, blockpos.up()) ? this.lTCAr(var1) : true;
   }

   private boolean lTCAr(BlockPos var1) {
      Box boxx = new Box(var1);
      if (this.method119(mc.player, var1)) {
         return true;
      }

      for (Entity entity : Type083.method1746(boxx)) {
         if (entity instanceof PlayerEntity) {
            return true;
         }
      }

      return false;
   }

   private boolean method119(PlayerEntity var1, BlockPos var2) {
      boolean flag;
      if (!mc.world.isAir(var2) && new Box(var2).intersects(var1.getBoundingBox())) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   boolean fre9(BlockPos var1) {
      boolean flag;
      if (!mc.world.isAir(var1) && (Type083.method54(var1) != Blocks.FIRE || !Type083.method1750(var1))) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public static boolean isMiningRestricted(BlockPos var0) {
      Block block = mc.world.getBlockState(var0).getBlock();
      boolean flag;
      if (block instanceof AirBlock || block.getHardness() != -1.0F && block.getHardness() != 100.0F) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   private enum Animation {
      Center,
      Grow,
      Up,
      Down,
      Oscillation,
      None;
   }

   private static final class BreakCheck {
      final ClientWorld Kj6sW = ClientAccess.mc.world;
      final BlockPos field_97RLGK2pa;
      final Block j44aw8e;
      final int h8cs;
      long nIldZQK7;
      boolean d6KtB;
      boolean JW1a;

      BreakCheck(BlockPos var1, Block var2, int var3) {
         this.field_97RLGK2pa = var1.toImmutable();
         this.j44aw8e = var2;
         this.h8cs = var3;
         PlayerListEntry playerlistentry = ClientAccess.mc.player.networkHandler.getPlayerListEntry(ClientAccess.mc.player.getUuid());
         int i = playerlistentry == null ? 0 : Math.max(0, playerlistentry.getLatency());
         this.nIldZQK7 = System.nanoTime() + Math.max(750L, 2L * i + 350L) * 1000000L;
      }
   }

   public enum Page {
      General,
      Check,
      Place,
      Rotation,
      Render;
   }
}
