package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.asm.accessors.IPlayerInteractEntityC2SPacket;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.Enum054;
import dev.asahikawa.recovered.other.PlayerMoveEvent;
import dev.asahikawa.recovered.other.Type007;
import dev.asahikawa.recovered.other.Type009;
import dev.asahikawa.recovered.other.Type019;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type059;
import dev.asahikawa.recovered.other.Type067;
import dev.asahikawa.recovered.other.Type072;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import java.awt.Color;
import java.lang.System.Logger.Level;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
import net.minecraft.network.packet.s2c.play.DeathMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.UpdateSelectedSlotS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class AutoCrystalModule extends ClientModule {
   public static AutoCrystalModule INSTANCE;
   private static final ExecutorService jpGYIL9e3 = Executors.newVirtualThreadPerTaskExecutor();
   private static final float NtZl3FkA7 = 12.0F;
   private static final double field_1Gd8D = 0.5;
   private static final double Qy9B = 1.0E-4;
   public final BooleanSetting place = this.register(new BooleanSetting("Place", true).method1830()).method334("Places crystals to damage enemies.");
   public final NumberSetting placeDelay = this.register(new NumberSetting("PlaceDelay", 0, 0, 1000, () -> this.place.Fuhpk()))
      .suffix("ms")
      .method334("Delay between crystal placements.");
   public final NumberSetting placeRange = this.register(new NumberSetting("PlaceRange", 6.0, 0.1, 6.0, 0.01, () -> this.place.Fuhpk()))
      .suffix("m")
      .method334("Range used to place crystals.");
   public final NumberSetting placeWallRange = this.register(new NumberSetting("PlaceWallRange", 6.0, 0.1, 6.0, 0.01, () -> this.place.Fuhpk()))
      .suffix("m")
      .method334("Range used to place crystals through walls.");
   public final NumberSetting minPlaceDamage = this.register(new NumberSetting("MinPlaceDamage", 6.0, 0.0, 36.0, 0.1, () -> this.place.Fuhpk()))
      .suffix("dmg")
      .method334("Minimum target damage required to place a crystal.");
   public final NumberSetting maxSelfPlace = this.register(new NumberSetting("MaxSelfPlace", 12.0, 0.0, 36.0, 0.1, () -> this.place.Fuhpk()))
      .suffix("dmg")
      .method334("Maximum self damage allowed when placing.");
   public final NumberSetting damageRatio = this.register(new NumberSetting("DamageRatio", 1.0, 0.1, 10.0, 0.1, () -> this.place.Fuhpk()))
      .method334("Minimum target damage divided by self damage required to accept a placement.");
   public final EnumSetting<AutoCrystalModule.Sequential> sequential = this.register(
         new EnumSetting<>("Sequential", AutoCrystalModule.Sequential.Strict, () -> this.place.Fuhpk())
      )
      .method334("Places a new crystal immediately after attacking.");
   public final BooleanSetting n112 = this.register(new BooleanSetting("1.12", false, () -> this.place.Fuhpk()))
      .method334("Uses 1.12 crystal placement rules (fire and two-block air).");
   public final BooleanSetting strictDirection = this.register(new BooleanSetting("StrictDirection", false, () -> this.place.Fuhpk()))
      .method334("Only uses placement sides that are legally visible.");
   public final BooleanSetting mineIgnore = this.register(new BooleanSetting("MineIgnore", true, () -> this.place.Fuhpk()))
      .method334("Integrates with SpeedMine by predicting broken blocks.");
   public final BooleanSetting limit = this.register(new BooleanSetting("Limit", false, () -> this.place.Fuhpk()))
      .method334("Uses the strict placement check before placing.");
   public final BooleanSetting lowerHitBox = this.register(new BooleanSetting("LowerHitBox", false, () -> this.place.Fuhpk()))
      .method334("Lowers the hitbox used by the crystal placement check.");
   public final BooleanSetting smartTrace = this.register(new BooleanSetting("SmartTrace", false, () -> this.place.Fuhpk()))
      .method334("Allows placements through walls when no visible side exists.");
   public final BooleanSetting basePlace = this.register(new BooleanSetting("BasePlace", false, () -> this.place.Fuhpk()))
      .method334("Places an obsidian base when no valid support block exists.");
   public final BooleanSetting air = this.register(new BooleanSetting("Air", false, () -> {
      boolean flag;
      if (this.place.Fuhpk() && this.basePlace.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   })).method334("Allows the obsidian base to be placed without an adjacent support block.");
   public final BooleanSetting replace = this.register(new BooleanSetting("Replace", false, () -> false))
      .method334("Allows replacing cobwebs and other replaceable blocks when placing crystals.");
   public final BooleanSetting breakSetting = this.register(new BooleanSetting("Break", true).method1830()).method334("Attacks crystals that damage enemies.");
   public final NumberSetting hitDelay = this.register(new NumberSetting("HitDelay", 0, 0, 1000, () -> this.breakSetting.Fuhpk()))
      .suffix("ms")
      .method334("Delay between crystal attacks.");
   public final NumberSetting hitFactor = this.register(new NumberSetting("HitFactor", 1, 1, 5, () -> this.breakSetting.Fuhpk()))
      .method334("Number of attack packets sent per crystal break.");
   public final NumberSetting breakRange = this.register(new NumberSetting("BreakRange", 6.0, 0.1, 6.0, 0.01, () -> this.breakSetting.Fuhpk()))
      .suffix("m")
      .method334("Range used to attack crystals.");
   public final NumberSetting breakWallRange = this.register(new NumberSetting("BreakWallRange", 6.0, 0.1, 6.0, 0.01, () -> this.breakSetting.Fuhpk()))
      .suffix("m")
      .method334("Range used to attack crystals through walls.");
   public final NumberSetting minBreakDamage = this.register(new NumberSetting("MinBreakDamage", 3.0, 0.0, 36.0, 0.1, () -> this.breakSetting.Fuhpk()))
      .suffix("dmg")
      .method334("Minimum target damage required to attack a crystal.");
   public final NumberSetting maxSelfHit = this.register(new NumberSetting("MaxSelfHit", 8.0, 0.0, 36.0, 0.1, () -> this.breakSetting.Fuhpk()))
      .suffix("dmg")
      .method334("Maximum self damage allowed when attacking.");
   public final BooleanSetting antiSuicide = this.register(new BooleanSetting("AntiSuicide", true, () -> this.breakSetting.Fuhpk()))
      .method334("Does not attack crystals that would kill you.");
   public final BooleanSetting balance = this.register(new BooleanSetting("Balance", true, () -> this.breakSetting.Fuhpk()))
      .method334("Requires the target damage to be higher than your own damage.");
   public final BooleanSetting resync = this.register(new BooleanSetting("Resync", false, () -> this.breakSetting.Fuhpk()))
      .method334("Re-evaluates the best crystal every tick.");
   public final BooleanSetting inhibit = this.register(new BooleanSetting("Inhibit", true, () -> this.breakSetting.Fuhpk()))
      .method334("Prevents excessive attacks on crystals that are likely already broken.");
   public final EnumSetting<AutoCrystalModule.Instant> instant = this.register(
         new EnumSetting<>("Instant", AutoCrystalModule.Instant.Always, () -> this.breakSetting.Fuhpk())
      )
      .method334("Attacks crystals immediately when they spawn.");
   public final BooleanSetting await = this.register(new BooleanSetting("Await", true)).method334("Waits for the crystal to fully spawn before attacking.");
   public final NumberSetting ticksExisted = this.register(new NumberSetting("TicksExisted", 2, 0, 10, () -> this.breakSetting.Fuhpk()))
      .suffix("t")
      .method334("Minimum crystal age in ticks before it can be attacked.");
   public final EnumSetting<AutoCrystalModule.Weakness> weakness = this.register(
         new EnumSetting<>("Weakness", AutoCrystalModule.Weakness.None, () -> this.breakSetting.Fuhpk())
      )
      .method334("Uses weak-hand attacks that bypass some anti-cheats.");
   public final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", false).method1830())
      .method334("Rotates before placing and breaking crystals.");
   public final BooleanSetting placeRotate = this.register(new BooleanSetting("PlaceRotate", true, () -> this.rotate.Fuhpk()))
      .method334("Rotates when placing crystals.");
   public final BooleanSetting breakRotate = this.register(new BooleanSetting("BreakRotate", true, () -> this.rotate.Fuhpk()))
      .method334("Rotates when attacking crystals.");
   public final BooleanSetting facePlace = this.register(new BooleanSetting("FacePlace", false).method1830())
      .method334("Lowers the damage requirement against low health or low armor targets.");
   public final NumberSetting facePlaceHealth = this.register(new NumberSetting("FacePlaceHealth", 4.0, 0.0, 36.0, 0.1, () -> this.facePlace.Fuhpk()))
      .suffix("hp")
      .method334("Target health below which the damage requirement is relaxed.");
   public final NumberSetting facePlaceArmor = this.register(new NumberSetting("FacePlaceArmor", 10, 0, 100, () -> this.facePlace.Fuhpk()))
      .suffix("%")
      .method334("Target armor durability below which the damage requirement is relaxed.");
   public final BooleanSetting damageSync = this.register(new BooleanSetting("DamageSync", false, () -> this.facePlace.Fuhpk()))
      .method334("Avoids placements that can be safely countered by the enemy.");
   public final BooleanSetting extraTicks = this.register(new BooleanSetting("ExtraTicks", true).method1830())
      .method334("Predicts target movement when calculating damage.");
   public final NumberSetting ticks = this.register(new NumberSetting("Ticks", 4, 0, 10, () -> this.extraTicks.Fuhpk()))
      .suffix("t")
      .method334("Number of ticks used to extrapolate entity positions.");
   public final BooleanSetting draw = this.register(new BooleanSetting("Draw", false, () -> this.extraTicks.Fuhpk()))
      .method334("Draws the extrapolated target hitbox.");
   public final BooleanSetting render = this.register(new BooleanSetting("Render", true).method1830()).method334("Renders the current placement position.");
   public final ColorSetting fill = this.register(new ColorSetting("Fill", new Color(189, 153, 255, 67), () -> this.render.Fuhpk()))
      .method334("Fill color of the placement box.");
   public final ColorSetting outline = this.register(new ColorSetting("Outline", new Color(189, 153, 255, 201), () -> this.render.Fuhpk()))
      .method334("Outline color of the placement box.");
   public final NumberSetting lineWidth = this.register(new NumberSetting("LineWidth", 1.0, 0.1, 5.0, 0.1, () -> this.render.Fuhpk()))
      .method334("Outline width of the placement box.");
   public final BooleanSetting fade = this.register(new BooleanSetting("Fade", true, () -> this.render.Fuhpk()).method1830())
      .method334("Fades the placement box out over time.");
   public final BooleanSetting multiFade = this.register(new BooleanSetting("MultiFade", false, () -> {
      boolean flag;
      if (this.render.Fuhpk() && this.fade.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   })).method334("Keeps fading previously rendered positions.");
   public final NumberSetting fadeTime = this.register(new NumberSetting("FadeTime", 1.0, 0.0, 10.0, 0.1, () -> {
      boolean flag;
      if (this.render.Fuhpk() && this.fade.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   })).suffix("s").method334("Lifetime of a faded placement box.");
   public final BooleanSetting pause = this.register(new BooleanSetting("Pause", false).method1831()).method334("Groups the pause conditions.");
   public final BooleanSetting mining = this.register(new BooleanSetting("Mining", false, () -> this.pause.Fuhpk()))
      .method334("Pauses while you are mining a block.");
   public final BooleanSetting eating = this.register(new BooleanSetting("Eating", false, () -> this.pause.Fuhpk()))
      .method334("Pauses while you are using an item.");
   public final NumberSetting health = this.register(new NumberSetting("Health", 4.0, 0.0, 20.0, 0.1, () -> this.pause.Fuhpk()))
      .suffix("hp")
      .method334("Pauses when your health is below this value.");
   public final BooleanSetting targeting = this.register(new BooleanSetting("Targeting", false).method1831())
      .method334("Groups the target selection settings.");
   public final NumberSetting targetRange = this.register(new NumberSetting("TargetRange", 12.0, 1.0, 20.0, 0.1, () -> this.targeting.Fuhpk()))
      .suffix("m")
      .method334("Range used to search for potential targets.");
   public final NumberSetting crystalRange = this.register(new NumberSetting("CrystalRange", 8.0, 1.0, 20.0, 0.1, () -> this.targeting.Fuhpk()))
      .suffix("m")
      .method334("Maximum distance between a placement and its target.");
   public final BooleanSetting antiFriendKill = this.register(new BooleanSetting("AntiFriendKill", false, () -> this.targeting.Fuhpk()))
      .method334("Does not damage friends.");
   public final BooleanSetting forceSuicide = this.register(new BooleanSetting("ForceSuicide", false, () -> this.targeting.Fuhpk()))
      .method334("Allows attacks even when they would kill you.");
   public final BooleanSetting ignoreNakeds = this.register(new BooleanSetting("IgnoreNakeds", false, () -> this.targeting.Fuhpk()))
      .method334("Ignores players without armor.");
   public final BooleanSetting assumeBestArmor = this.register(new BooleanSetting("AssumeBestArmor", false, () -> this.targeting.Fuhpk()))
      .method334("Assumes the target wears the best possible armor.");
   public final BooleanSetting assumeInvincibility = this.register(new BooleanSetting("AssumeInvincibility", false, () -> this.targeting.Fuhpk()).method1830())
      .method334("Assumes the target recently respawned and is invincible.");
   public final BooleanSetting self = this.register(new BooleanSetting("Self", true, () -> {
      boolean flag;
      if (this.targeting.Fuhpk() && this.assumeInvincibility.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   })).method334("Allows targeting yourself when no enemy is present.");
   public final NumberSetting invincTimeout = this.register(new NumberSetting("InvincTimeout", 0.0, 0.0, 30.0, 0.1, () -> {
      boolean flag;
      if (this.targeting.Fuhpk() && this.assumeInvincibility.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   })).suffix("s").method334("Respawn invincibility timeout.");
   public final BooleanSetting misc = this.register(new BooleanSetting("Misc", false).method1831()).method334("Groups the remaining settings.");
   public final EnumSetting<AutoCrystalModule.AutoSwap> autoSwap = this.register(
         new EnumSetting<>("AutoSwap", AutoCrystalModule.AutoSwap.None, () -> this.misc.Fuhpk())
      )
      .method334("Swaps an end crystal into your hand automatically.");
   public final EnumSetting<AutoCrystalModule.Silent> silent = this.register(new EnumSetting<>("Silent", AutoCrystalModule.Silent.Normal))
      .method334("Swap method used by AutoSwap.");
   public final BooleanSetting swapBack = this.register(new BooleanSetting("SwapBack", true)).method334("Restores the previous hotbar slot after swapping.");
   public final BooleanSetting strictTiming = this.register(new BooleanSetting("StrictTiming", false)).method334("Only swaps back after a successful action.");
   public final NumberSetting swapDelay = this.register(new NumberSetting("SwapDelay", 0.0, 0.0, 10.0, 0.1))
      .suffix("t")
      .method334("Delay between inventory swaps.");
   public final NumberSetting swapPenalty = this.register(new NumberSetting("SwapPenalty", 0.0, 0.0, 10.0, 0.1, () -> this.misc.Fuhpk()))
      .suffix("t")
      .method334("Delay applied to attacks after changing the selected slot.");
   public final EnumSetting<AutoCrystalModule.Multipoint> multipoint = this.register(
         new EnumSetting<>("Multipoint", AutoCrystalModule.Multipoint.Fast, () -> this.misc.Fuhpk())
      )
      .method334("Hit points used when placing a crystal.");
   public final BooleanSetting hBFix = this.register(new BooleanSetting("HBFix", false, () -> this.misc.Fuhpk()))
      .method334("Expands player hitboxes slightly when checking placement collisions.");
   public final AtomicReference<AutoCrystalModule.PlaceResult> field_36ZR6fY = new AtomicReference<>();
   public final AtomicReference<Vec3d> EUiF1 = new AtomicReference<>();
   public final Stopwatch field_7DZtluP = new Stopwatch();
   public final Stopwatch w65NP554x = new Stopwatch();
   public final Stopwatch w66FF6ss = new Stopwatch();
   public final Stopwatch U0cW0Ebo = new Stopwatch();
   public final Stopwatch J1emHlW = new Stopwatch();
   public final Stopwatch ij53dTC = new Stopwatch();
   public final Stopwatch field_3L80 = new Stopwatch();
   public final Stopwatch YBHt4Drk = new Stopwatch();
   public final Stopwatch IGU6FQ = new Stopwatch();
   public final LinkedList<Long> field_485t = new LinkedList<>();
   public final List<Integer> qSoCeiOd8 = Collections.synchronizedList(new ArrayList<>());
   public CompletableFuture<AutoCrystalModule.PlaceResult> field_0h4DTv;
   public volatile BlockPos kepJNS3;
   public volatile BlockPos cCqtZ;
   public volatile BlockPos rf1Me873;
   public volatile Direction field_4H2g8 = Direction.DOWN;
   public volatile boolean field_9T6h3Wz;
   public volatile boolean rfq5;
   public volatile boolean ob8cp5;
   public volatile float nbeX;
   public int field_5ZuQomDE = -1;
   public int tvJ3l;
   public int oRo8gr1d;
   public int field_0gpP1vC3v = -1;
   private int field_2Ia42 = -1;
   public BlockPos r1hyrvq8;
   public boolean VTp95qzwo;
   public float[] D2SKi;
   public PlayerEntity VJ0VBO;
   private volatile int GlnexYk6e = -1;
   private volatile EntityType<?> field_5q0Z;
   private final Set<Integer> p7Yg = ConcurrentHashMap.newKeySet();
   private final Map<UUID, Long> h2dy = new ConcurrentHashMap<>();
   private final Map<BlockPos, Long> BgF40MuxU = new ConcurrentHashMap<>();
   public BlockPos lnob;
   public final Stopwatch mr0JY = new Stopwatch();
   public float field_0PJ8K;
   public float tB297;
   public Entity xn67m9;

   public AutoCrystalModule() {
      super("AutoCrystal", "Kills people with end crystals (if you're good).", ClientModule.Category.Combat);
      this.setLocalizedName("自动水晶");
      INSTANCE = this;
   }

   @Override
   public void onEnable() {
      this.method1118();
      this.U0cW0Ebo.reset();
      this.YBHt4Drk.setElapsedMillis(-1L);
   }

   private void method1118() {
      this.method1119();
      this.field_5ZuQomDE = -1;
      this.VJ0VBO = null;
      this.field_4H2g8 = Direction.DOWN;
      this.kepJNS3 = null;
      this.r1hyrvq8 = null;
      this.cCqtZ = null;
      this.rf1Me873 = null;
      this.EUiF1.set(null);
      this.tvJ3l = 0;
      this.VTp95qzwo = false;
      this.ob8cp5 = false;
      this.p7Yg.clear();
      this.h2dy.clear();
      this.BgF40MuxU.clear();
      this.field_485t.clear();
      this.qSoCeiOd8.clear();
      this.field_0gpP1vC3v = -1;
   }

   @Override
   public void onDisable() {
      this.method1146();
      this.method1118();
   }

   @Override
   public void onTick() {
      this.method1118();
   }

   @Override
   public String getInfo() {
      String s;
      if (this.VJ0VBO != null && !this.method1153(this.VJ0VBO)) {
         s = "%s, %.1f, %d".formatted(this.VJ0VBO.getGameProfile().getName(), this.nbeX, this.field_485t.size());
      } else {
         s = null;
      }

      return s;
   }

   @EventHandler
   public void onPlayerMove(PlayerMoveEvent var1) {
      this.field_9T6h3Wz = false;
      if (this.ob8cp5) {
         this.ob8cp5 = false;
      } else {
         this.ob8cp5 = false;
         if (!isClientUnavailable()) {
            if (this.VJ0VBO != null) {
               for (Entity entity : mc.world.getEntities()) {
                  if (entity instanceof ItemEntity itementity
                     && itementity.getStack().getItem() == Items.OBSIDIAN
                     && itementity.getStack().getCount() >= 8
                     && entity.isAlive()) {
                     Box box = this.VJ0VBO.getBoundingBox();
                     if (entity.getBoundingBox().intersects(box.withMinY(box.getCenter().getY()).expand(0.5, 0.0, 0.5))) {
                        this.ob8cp5 = true;
                        break;
                     }
                  }
               }
            }
         }
      }
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (var1.method181() && !isClientUnavailable()) {
         this.field_2Ia42 = -1;
         this.method1154();
         this.qSoCeiOd8.removeIf(var0 -> {
            boolean flag;
            if (mc.world.getEntityById(var0) != null) {
               flag = true;
            } else {
               flag = false;
            }

            return flag;
         });
         if (this.method1153(this.VJ0VBO)) {
            this.method1119();
            this.VJ0VBO = null;
            double d0 = Double.MAX_VALUE;

            for (PlayerEntity playerentity : mc.world.getPlayers()) {
               double d1 = mc.player.squaredDistanceTo(playerentity);
               if (d1 < d0 && !this.method1153(playerentity)) {
                  d0 = d1;
                  this.VJ0VBO = playerentity;
               }
            }
         }

         if (this.VJ0VBO != null
            && this.place.getValue()
            && (mc.player.isHolding(Items.END_CRYSTAL) || this.autoSwap.getValue() != AutoCrystalModule.AutoSwap.None && this.method1132() != -1)) {
            if (this.field_0h4DTv != null) {
               if (!this.field_0h4DTv.isDone()) {
                  return;
               }

               AutoCrystalModule.PlaceResult autocrystalmodule$placeresult = this.field_0h4DTv.join();
               this.method1120(
                  autocrystalmodule$placeresult != null && !this.method1153(autocrystalmodule$placeresult.target()) ? autocrystalmodule$placeresult : null
               );
            }

            List list = List.copyOf(mc.world.getPlayers());
            ArrayList arraylist = new ArrayList();
            mc.world.getEntities().forEach(arraylist::add);
            this.field_0h4DTv = CompletableFuture.<AutoCrystalModule.PlaceResult>supplyAsync(() -> this.method1123(list, arraylist), jpGYIL9e3)
               .exceptionally(var0 -> {
                  System.getLogger(AutoCrystalModule.class.getName()).log(Level.WARNING, "AutoCrystal placement calculation failed", var0);
                  return null;
               });
         } else {
            this.method1119();
            this.method1146();
         }
      }
   }

   private void method1119() {
      if (this.field_0h4DTv != null) {
         this.field_0h4DTv.cancel(false);
         this.field_0h4DTv = null;
      }

      this.method1120(null);
   }

   private void method1120(AutoCrystalModule.PlaceResult var1) {
      this.field_36ZR6fY.set(var1);
      AutoCrystalModule autocrystalmodule2;
      float f;
      if (var1 == null) {
         AutoCrystalModule autocrystalmodule = this;
         f = 0.0F;
         autocrystalmodule2 = autocrystalmodule;
      } else {
         AutoCrystalModule autocrystalmodule1 = this;
         f = (float)var1.damage();
         autocrystalmodule2 = autocrystalmodule1;
      }

      autocrystalmodule2.nbeX = f;
      AutoCrystalModule autocrystalmodule5;
      BlockPos blockpos;
      if (var1 == null) {
         AutoCrystalModule autocrystalmodule3 = this;
         blockpos = null;
         autocrystalmodule5 = autocrystalmodule3;
      } else {
         AutoCrystalModule autocrystalmodule4 = this;
         blockpos = var1.pos();
         autocrystalmodule5 = autocrystalmodule4;
      }

      autocrystalmodule5.lnob = blockpos;
      AutoCrystalModule autocrystalmodule8;
      PlayerEntity playerentity;
      if (var1 == null) {
         AutoCrystalModule autocrystalmodule6 = this;
         playerentity = null;
         autocrystalmodule8 = autocrystalmodule6;
      } else {
         AutoCrystalModule autocrystalmodule7 = this;
         playerentity = var1.target();
         autocrystalmodule8 = autocrystalmodule7;
      }

      autocrystalmodule8.xn67m9 = playerentity;
      this.field_0PJ8K = this.nbeX;
      if (var1 != null) {
         this.VJ0VBO = var1.target();
      }
   }

   @EventHandler
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      if (var1.getPacket() instanceof UpdateSelectedSlotS2CPacket) {
         if (this.oRo8gr1d > 0) {
            this.oRo8gr1d--;
         } else {
            this.J1emHlW.reset();
            this.U0cW0Ebo.reset();
         }
      }
   }

   @EventHandler
   public void onClientTick2(ClientTickEvent var1) {
      if (var1.method180() && !isClientUnavailable()) {
         this.rfq5 = false;
         this.cCqtZ = null;
         Entity entity = mc.world.getEntityById(this.field_5ZuQomDE);
         if (entity == null || !entity.isAlive()) {
            this.tvJ3l = 0;
         }

         if (mc.player.age % 4 == 0) {
            long i = System.currentTimeMillis();

            while (!this.field_485t.isEmpty() && this.field_485t.get(0) != null && i - this.field_485t.get(0) > 1000L) {
               try {
                  this.field_485t.remove();
               } catch (NullPointerException nullpointerexception) {
               }
            }
         }

         if (!this.method1142()) {
            this.method1133();
            this.method1128();
            Vec3d vec3d = this.EUiF1.get();
            if (this.rotate.getValue() && vec3d != null) {
               Frog.ROTATION.method1564(vec3d);
               if (this.field_7DZtluP.passedMillis(500L)) {
                  this.EUiF1.lazySet(null);
               }
            }
         }
      }
   }

   @EventHandler
   public void method77(Type072 var1) {
      if (!this.isDisabled() && this.render.getValue()) {
         if (this.draw.getValue() && this.extraTicks.getValue() && this.VJ0VBO != null) {
            for (int i = 0; i < this.ticks.getInt(); i++) {
               var1.method1611(this.method1158(this.VJ0VBO, i), this.outline.getValue());
            }
         }

         long k = System.currentTimeMillis();
         long j = Math.max(1L, (long)(this.fadeTime.getValue() * 1000.0));
         this.BgF40MuxU.entrySet().removeIf(var4x -> k - var4x.getValue() > j);

         for (Entry entry : this.BgF40MuxU.entrySet()) {
            double d0 = this.fade.getValue() ? 1.0 - MathHelper.clamp((double)(k - (Long)entry.getValue()) / j, 0.0, 1.0) : 1.0;
            if (!(d0 <= 0.0)) {
               Color color = this.method1173(this.fill.getValue(), (int)(this.fill.getValue().getAlpha() * d0));
               Color color1 = this.method1173(this.outline.getValue(), (int)(this.outline.getValue().getAlpha() * d0));
               Type059.method1434(var1.field_85aP, new Box((BlockPos)entry.getKey()), color, color1, true, true, this.lineWidth.getFloat());
            }
         }
      }
   }

   @EventHandler
   public void onPacketEventReceive2(PacketEvent.Receive var1) {
      if (!isClientUnavailable()) {
         Packet packet = var1.getPacket();
         if (!(packet instanceof BundleS2CPacket bundles2cpacket)) {
            this.method1121(packet);
         } else {
            for (Packet packet1 : bundles2cpacket.getPackets()) {
               this.method1121(packet1);
            }
         }
      }
   }

   private void method1121(Packet<?> var1) {
      if (var1 instanceof EntityStatusS2CPacket entitystatuss2cpacket && entitystatuss2cpacket.getStatus() == 3) {
         Entity entity = entitystatuss2cpacket.getEntity(mc.world);
         if (entity != null && entity == this.VJ0VBO) {
            this.p7Yg.add(entity.getId());
         }
      }

      if (var1 instanceof DeathMessageS2CPacket) {
         this.forceSuicide.setValue(false);
      }
   }

   @EventHandler
   public void method1122(Type067 var1) {
      Entity entity = var1.method508();
      if (entity instanceof PlayerEntity) {
         this.p7Yg.remove(entity.getId());
      }

      this.GlnexYk6e = entity.getId();
      this.field_5q0Z = entity.getType();
      if (!isClientUnavailable() && entity instanceof EndCrystalEntity endcrystalentity) {
         if (this.VJ0VBO != null && !this.a67Amyr() && !this.method1142()) {
            Vec3d vec3d = endcrystalentity.getPos();
            if (this.kepJNS3 != null && vec3d.squaredDistanceTo(this.kepJNS3.toCenterPos()) <= 9.0) {
               this.field_485t.add(System.currentTimeMillis());
            }

            if (this.instant.getValue() != AutoCrystalModule.Instant.None
               && this.breakSetting.getValue()
               && this.w66FF6ss.passedMillis(this.hitDelay.getInt())
               && !this.method1148(this.VJ0VBO)) {
               boolean flag = mc.player.canSee(endcrystalentity);
               double d6 = mc.player.getEyePos().distanceTo(vec3d);
               double d4;
               double d5;
               if (flag) {
                  double d2 = d6;
                  d5 = this.breakRange.getValue();
                  d4 = d2;
               } else {
                  double d3 = d6;
                  d5 = this.breakWallRange.getValue();
                  d4 = d3;
               }

               if (d4 > d5) {
                  return;
               }

               double d0 = Type009.method240(this.VJ0VBO, this.method1159(this.VJ0VBO), vec3d, 12.0F);
               double d1 = Type009.method240(mc.player, mc.player, vec3d, 12.0F);
               AutoCrystalModule.LethalState autocrystalmodule$lethalstate = AutoCrystalModule.LethalState.method1291(this.VJ0VBO, d0);
               if (this.balance.getValue() && d0 <= d1 && !this.forceSuicide.getValue() && !autocrystalmodule$lethalstate.kills()) {
                  return;
               }

               if (d0 < this.method1139(true, this.VJ0VBO) || this.method1141(true, this.VJ0VBO, d1, d0, autocrystalmodule$lethalstate)) {
                  return;
               }

               BlockPos blockpos = BlockPos.ofFloored(vec3d);
               if (this.instant.getValue() == AutoCrystalModule.Instant.Strict && blockpos.equals(this.r1hyrvq8)) {
                  return;
               }

               if (this.rotate.getValue() && this.breakRotate.getValue()) {
                  this.method1172(endcrystalentity.getBoundingBox().getCenter());
               }

               if (!this.method1137(endcrystalentity, true)) {
                  return;
               }

               this.cCqtZ = blockpos.down();
               this.r1hyrvq8 = blockpos;
               this.field_5ZuQomDE = endcrystalentity.getId();
               this.tvJ3l = 1;
               boolean flag2;
               if (!mc.player.isHolding(Items.END_CRYSTAL) && !(this.method1162(mc.player) >= 8.0F)) {
                  flag2 = false;
               } else {
                  flag2 = true;
               }

               boolean flag1 = flag2;
               if (this.sequential.getValue().isEnabled() && !this.field_9T6h3Wz && flag1) {
                  this.ij53dTC.reset();
                  this.method1128();
                  if (this.sequential.getValue() == AutoCrystalModule.Sequential.Strict) {
                     this.field_9T6h3Wz = true;
                  }
               }

               this.D0383(endcrystalentity.getId());
            }
         }
      }
   }

   private AutoCrystalModule.PlaceResult method1123(List<AbstractClientPlayerEntity> var1, List<Entity> var2) {
      if (mc.player != null && mc.world != null) {
         int i = this.extraTicks.getValue() ? this.ticks.getInt() : 0;
         double d0 = this.placeRange.getValue();
         double d1 = this.placeWallRange.getValue();
         double d2 = d0 * d0;
         double d3 = d1 * d1;
         boolean flag = this.strictDirection.getValue();
         boolean flag1 = this.smartTrace.getValue();
         boolean flag2 = this.basePlace.getValue();
         AutoCrystalModule.Multipoint autocrystalmodule$multipoint = this.multipoint.getValue();
         HashMap hashmap = new HashMap(var1.size() * 2);
         HashMap hashmap1 = new HashMap(var1.size() * 2);
         if (i > 0) {
            for (AbstractClientPlayerEntity abstractclientplayerentity : var1) {
               if (abstractclientplayerentity != mc.player) {
                  Box[] abox = new Box[i];

                  for (int j = 1; j <= i; j++) {
                     abox[j - 1] = this.method1158(abstractclientplayerentity, j);
                  }

                  hashmap1.put(abstractclientplayerentity.getUuid(), abox);
               }
            }
         }

         PlayerEntity playerentity1 = this.method1126(mc.player, hashmap, i);
         Mutable mutable = new Mutable();
         AutoCrystalModule.PlaceResult autocrystalmodule$placeresult = null;
         AutoCrystalModule.PlaceFilter autocrystalmodule$placefilter = new AutoCrystalModule.PlaceFilter(
            this.n112.getValue(), this.lowerHitBox.getValue(), this.hBFix.getValue(), flag2 && this.method1171(), i, this.breakRange.getFloat(), var2, hashmap1
         );
         double d4 = mc.player.getX();
         double d5 = mc.player.getEyeY();
         double d6 = mc.player.getZ();
         int k = (int)Math.ceil(d0);

         for (int l = -k; l <= k; l++) {
            for (int i1 = -k; i1 <= k; i1++) {
               for (int j1 = -k; j1 <= k; j1++) {
                  mutable.set(d4 + l, d5 + i1, d6 + j1);
                  double d7 = mutable.getX() + 0.5;
                  double d8 = mutable.getY() + 0.5;
                  double d9 = mutable.getZ() + 0.5;
                  double d10 = d7 - d4;
                  double d11 = d8 - d5;
                  double d12 = d9 - d6;
                  double d13 = d10 * d10 + d11 * d11 + d12 * d12;
                  if (!(d13 > d2)) {
                     boolean flag3 = this.method336(mutable);
                     if ((autocrystalmodule$placeresult == null || autocrystalmodule$placeresult.restriction() == AutoCrystalModule.Restriction.Base || flag3)
                        && autocrystalmodule$placefilter.method335(mutable)) {
                        List list = autocrystalmodule$multipoint.pointsAt(mutable);
                        boolean flag4 = this.method1167(list);
                        if ((flag4 || !(d13 > d3) || flag1) && (!flag || !this.method1166(mutable).isEmpty())) {
                           double d14 = Type009.method240(mc.player, playerentity1, this.method1155(mutable), 12.0F);
                           AutoCrystalModule.DamageResult autocrystalmodule$damageresult = this.method1125(mutable, flag3, var1, hashmap, i);
                           if (autocrystalmodule$damageresult != null
                              && !this.method1141(
                                 false,
                                 autocrystalmodule$damageresult.target(),
                                 d14,
                                 autocrystalmodule$damageresult.damage(),
                                 autocrystalmodule$damageresult.lethal()
                              )) {
                              AutoCrystalModule.Restriction autocrystalmodule$restriction = AutoCrystalModule.Restriction.Normal;
                              if (!flag4 && d13 > d3) {
                                 autocrystalmodule$restriction = AutoCrystalModule.Restriction.Wall;
                              }

                              if (flag2 && !flag3) {
                                 PlayerEntity playerentity = this.method1126(autocrystalmodule$damageresult.target(), hashmap, i);
                                 if (playerentity.getBoundingBox().union(autocrystalmodule$damageresult.target().getBoundingBox()).intersects(new Box(mutable))
                                    || !this.method1165(mutable)) {
                                    continue;
                                 }

                                 autocrystalmodule$restriction = AutoCrystalModule.Restriction.Base;
                              }

                              AutoCrystalModule.PlaceResult autocrystalmodule$placeresult1 = new AutoCrystalModule.PlaceResult(
                                 mutable.toImmutable(),
                                 autocrystalmodule$damageresult.target(),
                                 autocrystalmodule$damageresult.damage(),
                                 autocrystalmodule$restriction
                              );
                              autocrystalmodule$placeresult = method1127(autocrystalmodule$placeresult, autocrystalmodule$placeresult1);
                           }
                        }
                     }
                  }
               }
            }
         }

         return autocrystalmodule$placeresult;
      } else {
         return null;
      }
   }

   public AutoCrystalModule.DamageResult method1124(BlockPos var1, boolean var2) {
      int j;
      if (this.extraTicks.getValue()) {
         j = this.ticks.getInt();
      } else {
         j = 0;
      }

      int i = j;
      return this.method1125(var1, var2, new ArrayList<>(mc.world.getPlayers()), new HashMap<>(), i);
   }

   private AutoCrystalModule.DamageResult method1125(
      BlockPos var1, boolean var2, List<AbstractClientPlayerEntity> var3, HashMap<UUID, PlayerEntity> var4, int var5
   ) {
      AutoCrystalModule.DamageResult autocrystalmodule$damageresult = null;
      double d0 = this.crystalRange.getValue();
      Vec3d vec3d = Vec3d.ofBottomCenter(var1);
      Vec3d vec3d1 = this.method1155(var1);

      for (AbstractClientPlayerEntity abstractclientplayerentity : var3) {
         if (!this.method1153(abstractclientplayerentity) && (!(var1.getY() > abstractclientplayerentity.getY() + 1.5) || var2)) {
            PlayerEntity playerentity = this.method1126(abstractclientplayerentity, var4, var5);
            Box box = playerentity.getBoundingBox();
            double d1 = this.method1139(false, abstractclientplayerentity);
            double d2 = Type009.method240(abstractclientplayerentity, playerentity, vec3d1, 12.0F);
            AutoCrystalModule.LethalState autocrystalmodule$lethalstate = AutoCrystalModule.LethalState.method1291(abstractclientplayerentity, d2);
            if ((!this.ignoreNakeds.getValue() || this.method1164(abstractclientplayerentity))
               && (!(this.method1160(box).distanceTo(vec3d) > d0) || autocrystalmodule$lethalstate.kills() || this.ob8cp5)) {
               if (Frog.FRIEND.method1585(abstractclientplayerentity) && abstractclientplayerentity != mc.player) {
                  if (this.antiFriendKill.getValue() && d2 > this.method1161(abstractclientplayerentity)) {
                     return null;
                  }
               } else if ((d1 <= d2 && d2 >= 0.5 || autocrystalmodule$lethalstate.kills())
                  && (autocrystalmodule$damageresult == null || d2 > autocrystalmodule$damageresult.damage())) {
                  autocrystalmodule$damageresult = new AutoCrystalModule.DamageResult(abstractclientplayerentity, d2, autocrystalmodule$lethalstate);
               }
            }
         }
      }

      return autocrystalmodule$damageresult;
   }

   private PlayerEntity method1126(PlayerEntity var1, HashMap<UUID, PlayerEntity> var2, int var3) {
      if (var1 != null && var3 > 0) {
         PlayerEntity playerentity = (PlayerEntity)var2.get(var1.getUuid());
         if (playerentity != null) {
            return playerentity;
         }

         PlayerEntity playerentity1 = (new Type019(var1, 0.0, var3, 2, false, false, false, false)).O18V813;
         var2.put(var1.getUuid(), playerentity1);
         return playerentity1;
      } else {
         return var1;
      }
   }

   private static AutoCrystalModule.PlaceResult method1127(AutoCrystalModule.PlaceResult var0, AutoCrystalModule.PlaceResult var1) {
      if (var0 == null) {
         return var1;
      }

      if (var1.restriction().ordinal() < var0.restriction().ordinal()) {
         return var1;
      }

      if (var1.restriction().ordinal() > var0.restriction().ordinal()) {
         return var0;
      }

      AutoCrystalModule.PlaceResult autocrystalmodule$placeresult;
      if (var1.damage() > var0.damage()) {
         autocrystalmodule$placeresult = var1;
      } else {
         autocrystalmodule$placeresult = var0;
      }

      return autocrystalmodule$placeresult;
   }

   public void method1128() {
      if (this.place.getValue() && !this.a67Amyr() && this.w65NP554x.passedMillis(this.placeDelay.getInt())) {
         boolean flag = mc.player.getOffHandStack().isOf(Items.END_CRYSTAL);
         boolean flag1 = mc.player.isHolding(Items.END_CRYSTAL);
         if (!this.damageSync.getValue() && !this.ob8cp5
            || this.nbeX >= this.minPlaceDamage.getValue()
            || this.nbeX >= 5.0F
            || this.w65NP554x.passedMillis(this.method1147())) {
            AutoCrystalModule.PlaceResult autocrystalmodule$placeresult = this.field_36ZR6fY.get();
            if (autocrystalmodule$placeresult == null) {
               this.method1146();
            } else {
               BlockPos blockpos = autocrystalmodule$placeresult.pos();
               if (autocrystalmodule$placeresult.target() == this.VJ0VBO
                  && !this.method1153(this.VJ0VBO)
                  && !(mc.player.getEyePos().distanceTo(blockpos.toCenterPos()) > this.placeRange.getValue())) {
                  double d0 = this.method1139(false, this.VJ0VBO);
                  double d1 = Type009.method240(this.VJ0VBO, this.method1159(this.VJ0VBO), this.method1155(blockpos), 12.0F);
                  if (this.extraTicks.getValue() && this.ticks.getInt() > 0 && d1 > 2.0 && d1 < d0) {
                     d1 = Math.max(d1, this.method1156(blockpos, this.VJ0VBO, this.VJ0VBO));
                  }

                  double d2 = this.method1156(blockpos, mc.player, mc.player);
                  if (d1 < d0 || this.method1141(false, this.VJ0VBO, d2, d1, AutoCrystalModule.LethalState.method1291(this.VJ0VBO, d1))) {
                     this.method1120(null);
                     this.method1146();
                  } else if (!this.method336(blockpos)) {
                     if (autocrystalmodule$placeresult.restriction() == AutoCrystalModule.Restriction.Base && this.basePlace.getValue()) {
                        this.method1130(blockpos);
                     }
                  } else if (!this.limit.getValue()
                     || this.method1169(blockpos, this.n112.getValue(), true, true, true, this.lowerHitBox.getValue(), this.hBFix.getValue())) {
                     if (mc.world.getBlockState(blockpos.up()).getBlock() == Blocks.FIRE) {
                        if (mc.getNetworkHandler() != null) {
                           mc.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(Action.START_DESTROY_BLOCK, blockpos.up(), Direction.DOWN));
                           mc.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(Action.STOP_DESTROY_BLOCK, blockpos.up(), Direction.DOWN));
                        }
                     } else {
                        boolean flag5;
                        if (!flag1 && this.method1144() && this.silent.getValue() == AutoCrystalModule.Silent.Alternative) {
                           flag5 = true;
                        } else {
                           flag5 = false;
                        }

                        boolean flag2 = flag5;
                        if (!flag2 || this.VTp95qzwo && this.method1131()) {
                           int i = mc.player.getInventory().selectedSlot;
                           int j = -1;
                           boolean flag3 = false;
                           boolean flag4 = false;
                           if (this.autoSwap.getValue() != AutoCrystalModule.AutoSwap.None && !flag1 && !this.method1143()) {
                              int k = this.method1132();
                              if (k == -1) {
                                 return;
                              }

                              j = k;
                              if (flag2) {
                                 Type082.fre9(k, i);
                                 flag3 = true;
                              } else if (this.method1144() && this.silent.getValue() == AutoCrystalModule.Silent.Pick) {
                                 mc.interactionManager.pickFromInventory(k);
                              } else {
                                 if (this.method1145()) {
                                    this.field_0gpP1vC3v = i;
                                 }

                                 Type082.fre9(k);
                              }

                              flag4 = true;
                           }

                           if (flag4 || flag1) {
                              this.method1129(blockpos, flag, this.field_4H2g8);
                              if (this.method1144() || flag3) {
                                 if (j != -1) {
                                    if (flag3) {
                                       Type082.fre9(j, i);
                                    } else if (this.autoSwap.getValue() == AutoCrystalModule.AutoSwap.Silent) {
                                       if (this.method1144() && this.silent.getValue() == AutoCrystalModule.Silent.Pick) {
                                          mc.interactionManager.pickFromInventory(j);
                                       } else {
                                          this.method1152();
                                          Type082.fre9(i);
                                       }
                                    }
                                 }

                                 if (this.strictTiming.getValue() || flag3 || this.VTp95qzwo) {
                                    AutoCrystalModule autocrystalmodule2;
                                    boolean flag6;
                                    if (!this.VTp95qzwo) {
                                       AutoCrystalModule autocrystalmodule = this;
                                       flag6 = true;
                                       autocrystalmodule2 = autocrystalmodule;
                                    } else {
                                       AutoCrystalModule autocrystalmodule1 = this;
                                       flag6 = false;
                                       autocrystalmodule2 = autocrystalmodule1;
                                    }

                                    autocrystalmodule2.VTp95qzwo = flag6;
                                 }
                              }
                           }
                        } else {
                           this.VTp95qzwo = true;
                        }
                     }
                  }
               } else {
                  this.method1120(null);
                  this.method1146();
               }
            }
         }
      }
   }

   public void method1129(BlockPos var1, boolean var2, Direction var3) {
      if (var1 != null && var3 != null) {
         if (var1.equals(this.cCqtZ) || this.cCqtZ == null || this.sequential.getValue().isEnabled()) {
            List list = this.method1166(var1);
            Direction direction = var3;
            if (!list.isEmpty()) {
               direction = (Direction)list.get(0);
            }

            Vec3d vec3d = var1.toCenterPos().offset(direction, 0.5);
            double d0 = Double.MAX_VALUE;
            double[] adouble = new double[]{0.05, 0.95};

            for (double d1 : adouble) {
               for (double d2 : new double[]{0.05, 0.95, 0.99}) {
                  for (double d3 : adouble) {
                     Vec3d vec3d1 = Vec3d.of(var1).add(d1, d2, d3);
                     BlockHitResult blockhitresult = mc.world
                        .raycast(new RaycastContext(mc.player.getEyePos(), vec3d1, ShapeType.COLLIDER, FluidHandling.NONE, mc.player));
                     double d4 = blockhitresult.getPos().distanceTo(mc.player.getEyePos());
                     if ((blockhitresult.getType() == Type.MISS || blockhitresult.getBlockPos().equals(var1))
                        && vec3d1.distanceTo(mc.player.getEyePos()) <= this.placeRange.getValue()
                        && d4 < d0
                        && (list.contains(blockhitresult.getSide()) || !this.strictDirection.getValue())) {
                        vec3d = blockhitresult.getPos();
                        direction = blockhitresult.getSide();
                        d0 = d4;
                     }
                  }
               }
            }

            if (this.placeRotate.getValue() && this.rotate.getValue() && !this.rfq5) {
               this.method1172(vec3d);
            }

            Hand hand = var2 ? Hand.OFF_HAND : Hand.MAIN_HAND;
            BlockHitResult blockhitresult1 = new BlockHitResult(vec3d, direction, var1, false);
            method1298(var2x -> new PlayerInteractBlockC2SPacket(hand, blockhitresult1, var2x));
            mc.player.swingHand(hand);
            this.kepJNS3 = var1;
            if (this.render.getValue()) {
               if (!this.multiFade.getValue()) {
                  this.BgF40MuxU.clear();
               }

               this.BgF40MuxU.put(var1, System.currentTimeMillis());
            }

            this.lnob = var1;
            this.cCqtZ = var1;
            this.field_4H2g8 = direction;
            this.w65NP554x.reset();
         }
      }
   }

   public void method1130(BlockPos var1) {
      if (this.method1171()) {
         if (mc.player.isHolding(Items.END_CRYSTAL) || this.autoSwap.getValue() != AutoCrystalModule.AutoSwap.None && this.method1132() != -1) {
            int i = mc.player.getInventory().selectedSlot;
            boolean flag3;
            if (this.method1144() && this.silent.getValue() == AutoCrystalModule.Silent.Alternative) {
               flag3 = true;
            } else {
               flag3 = false;
            }

            boolean flag = flag3;
            if (!flag || this.method1131()) {
               int k;
               if (flag) {
                  k = Type082.method1731(Blocks.OBSIDIAN);
               } else {
                  k = Type082.method108(Blocks.OBSIDIAN);
               }

               int j = k;
               Direction direction = Type083.method1763(var1);
               if (j != -1 && (direction != null || this.air.getValue()) && Type083.gyPM(var1)) {
                  boolean flag1 = false;
                  int j1;
                  int k1;
                  if (flag) {
                     int l = j;
                     k1 = i + 36;
                     j1 = l;
                  } else {
                     int i1 = j;
                     k1 = i;
                     j1 = i1;
                  }

                  if (j1 != k1) {
                     if (flag) {
                        Type082.fre9(j, i);
                     } else {
                        Type082.fre9(j);
                     }

                     flag1 = true;
                  }

                  Hand hand = Hand.MAIN_HAND;
                  boolean flag4;
                  if (this.air.getValue() && direction == null) {
                     flag4 = true;
                  } else {
                     flag4 = false;
                  }

                  boolean flag2 = flag4;
                  if (flag2) {
                     if (mc.getNetworkHandler() != null) {
                        mc.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ORIGIN, Direction.DOWN));
                     }

                     hand = Hand.OFF_HAND;
                  }

                  if (direction != null) {
                     Type083.method1754(var1, false, true);
                     this.IGU6FQ.reset();
                  } else {
                     Type083.method1760(var1, false, hand, true);
                     this.IGU6FQ.reset();
                  }

                  this.YBHt4Drk.reset();
                  if (flag2 && mc.getNetworkHandler() != null) {
                     mc.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ORIGIN, Direction.DOWN));
                  }

                  if (this.placeRotate.getValue() && this.rotate.getValue()) {
                     Vec3d vec3d = var1.toCenterPos();
                     if (direction != null) {
                        vec3d = vec3d.offset(direction, 0.5);
                     }

                     this.method1172(vec3d);
                  }

                  this.rf1Me873 = var1;
                  if (flag1) {
                     if (flag) {
                        Type082.fre9(j, i);
                     } else {
                        Type082.fre9(i);
                     }
                  }
               }
            }
         }
      }
   }

   private boolean method1131() {
      boolean flag;
      if (Type046.IJOI2() && mc.player.currentScreenHandler == mc.player.playerScreenHandler && mc.player.currentScreenHandler.getCursorStack().isEmpty()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private int method1132() {
      int i;
      if (this.method1144() && this.silent.getValue() == AutoCrystalModule.Silent.Alternative) {
         i = Type082.method433(Items.END_CRYSTAL);
      } else {
         i = Type082.method1709(Items.END_CRYSTAL);
      }

      return i;
   }

   public void method1133() {
      if (this.breakSetting.getValue() && this.w66FF6ss.passedMillis(this.hitDelay.getInt()) && !this.a67Amyr() && !this.method1148(this.VJ0VBO)) {
         if (this.ij53dTC.passedMillis(100L) || this.instant.getValue() == AutoCrystalModule.Instant.None || !this.method1151()) {
            EndCrystalEntity endcrystalentity = null;
            double d0 = -1337.0;

            for (Entity entity : mc.world.getEntities()) {
               if (entity instanceof EndCrystalEntity endcrystalentity1 && this.method1135(endcrystalentity1)) {
                  double d1 = this.method1157(endcrystalentity1.getPos(), this.VJ0VBO, this.method1159(this.VJ0VBO));
                  double d2 = Type009.method240(mc.player, mc.player, endcrystalentity1.getPos(), 12.0F);
                  AutoCrystalModule.LethalState autocrystalmodule$lethalstate = AutoCrystalModule.LethalState.method1291(this.VJ0VBO, d1);
                  if ((!this.balance.getValue() || !(d1 <= d2) || this.forceSuicide.getValue() || autocrystalmodule$lethalstate.kills())
                     && !this.method1141(true, this.VJ0VBO, d2, d1, autocrystalmodule$lethalstate)) {
                     if (this.kepJNS3 != null
                        && endcrystalentity1.getBoundingBox().intersects(new Box(this.kepJNS3.up()).stretch(0.0, 1.0, 0.0))
                        && endcrystalentity == null) {
                        endcrystalentity = endcrystalentity1;
                     }

                     if (d1 >= this.method1139(true, this.VJ0VBO) && d1 > d0) {
                        d0 = d1;
                        endcrystalentity = endcrystalentity1;
                     }
                  }
               }
            }

            if (endcrystalentity != null) {
               this.method1134(endcrystalentity);
            }
         }
      }
   }

   public void method1134(EndCrystalEntity var1) {
      if (var1.getId() != this.field_5ZuQomDE) {
         this.tvJ3l = 0;
      }

      if (this.resync.getValue() && this.tvJ3l >= 5) {
         if (!this.field_3L80.passedMillis(this.method1147())) {
            return;
         }

         this.tvJ3l = 0;
      }

      if (this.method1136(var1)) {
         this.field_5ZuQomDE = var1.getId();
         if (++this.tvJ3l == 5) {
            this.field_3L80.reset();
         }

         this.D0383(var1.getId());
         this.cCqtZ = var1.getBlockPos().down();
         if (this.breakRotate.getValue() && this.rotate.getValue()) {
            this.method1172(var1.getBoundingBox().getCenter());
            this.rfq5 = true;
         }
      }
   }

   public boolean method1135(EndCrystalEntity var1) {
      if (var1.age < this.ticksExisted.getInt()) {
         return false;
      }

      if (!var1.isRemoved() && this.VJ0VBO != null) {
         boolean flag = mc.player.canSee(var1);
         double d4 = mc.player.getEyePos().distanceTo(var1.getPos());
         double d2;
         double d3;
         if (flag) {
            double d0 = d4;
            d3 = this.breakRange.getValue();
            d2 = d0;
         } else {
            double d1 = d4;
            d3 = this.breakWallRange.getValue();
            d2 = d1;
         }

         boolean flag1;
         if (d2 <= d3) {
            flag1 = true;
         } else {
            flag1 = false;
         }

         return flag1;
      } else {
         return false;
      }
   }

   public void D0383(int var1) {
      if (this.hitFactor.getInt() > 1) {
         for (int i = 1; i < this.hitFactor.getInt(); i++) {
            int j = var1 + i;
            if (AntiCheatModule.INSTANCE.method1496()) {
               j--;
            }

            if (this.field_5q0Z != null && this.field_5q0Z != EntityType.END_CRYSTAL && this.GlnexYk6e == j) {
               break;
            }

            if (this.method1138(j)) {
               this.qSoCeiOd8.add(j);
            }
         }
      }
   }

   private boolean method1136(EndCrystalEntity var1) {
      return this.method1137(var1, false);
   }

   private boolean method1137(EndCrystalEntity var1, boolean var2) {
      if (mc.getNetworkHandler() == null || mc.player == null) {
         return false;
      }

      if (!var2 && this.field_2Ia42 != -1) {
         return false;
      }

      this.field_2Ia42 = var1.getId();
      Hand hand1;
      if (mc.player.getOffHandStack().getItem() == Items.END_CRYSTAL) {
         hand1 = Hand.OFF_HAND;
      } else {
         hand1 = Hand.MAIN_HAND;
      }

      Hand hand = hand1;
      mc.getNetworkHandler().sendPacket(PlayerInteractEntityC2SPacket.attack(var1, mc.player.isSneaking()));
      Type046.method946(hand, Enum054.All);
      this.w66FF6ss.reset();
      this.YBHt4Drk.reset();
      this.mr0JY.reset();
      return true;
   }

   private boolean method1138(int var1) {
      if (mc.getNetworkHandler() != null && mc.player != null) {
         PlayerInteractEntityC2SPacket playerinteractentityc2spacket = PlayerInteractEntityC2SPacket.attack(mc.player, mc.player.isSneaking());
         ((IPlayerInteractEntityC2SPacket)playerinteractentityc2spacket).setEntityId(var1);
         mc.getNetworkHandler().sendPacket(playerinteractentityc2spacket);
         Type046.method946(Hand.MAIN_HAND, Enum054.All);
         return true;
      } else {
         return false;
      }
   }

   public double method1139(boolean var1, PlayerEntity var2) {
      if (this.ob8cp5) {
         return 0.1;
      }

      if (!this.facePlace.getValue() || !(this.method1161(var2) <= this.facePlaceHealth.getValue()) && this.method1163(var2) > this.facePlaceArmor.getInt()) {
         if (mc.world.getBlockState(mc.player.getBlockPos()).isOf(Blocks.NETHER_PORTAL)) {
            return 0.6;
         }

         double d0 = this.minPlaceDamage.getValue();
         double d1 = this.minBreakDamage.getValue();
         double d2;
         if (var1) {
            d2 = d1;
         } else {
            d2 = d0;
         }

         return Math.min(d2, this.method1161(var2));
      } else {
         return 0.6;
      }
   }

   public double method1140(boolean var1) {
      double d0;
      if (this.method1149()) {
         d0 = 999.0;
      } else if (var1) {
         d0 = this.maxSelfHit.getValue();
      } else {
         d0 = this.maxSelfPlace.getValue();
      }

      return d0;
   }

   public boolean method1141(boolean var1, PlayerEntity var2, double var3, double var5, AutoCrystalModule.LethalState var7) {
      boolean flag = mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING) || mc.player.getMainHandStack().isOf(Items.TOTEM_OF_UNDYING);
      boolean flag1 = var7 == AutoCrystalModule.LethalState.Dead;
      if (this.forceSuicide.getValue()) {
         return false;
      }

      if (this.method1149()) {
         var3 = 0.0;
      }

      if (!(var3 >= this.method1162(mc.player)) || !this.antiSuicide.getValue() || flag1 && flag) {
         if (flag1) {
            return false;
         } else {
            return !var1 && var3 > 0.0 && var5 / var3 < this.damageRatio.getValue()
               ? true
               : var5 < this.method1161(var2) && (var5 < this.method1139(var1, var2) || var3 > this.method1140(var1));
         }
      } else {
         return true;
      }
   }

   public boolean method1142() {
      if (isClientUnavailable()) {
         return true;
      }

      if (!this.IGU6FQ.passedMillis(50L)) {
         return true;
      }

      if (this.method1153(this.VJ0VBO)) {
         return true;
      }

      if (mc.player.isSleeping()) {
         return true;
      }

      if (mc.player.isUsingItem() && this.eating.getValue()) {
         return true;
      }

      boolean flag1;
      if (mc.interactionManager != null && mc.interactionManager.isBreakingBlock()) {
         flag1 = true;
      } else {
         flag1 = false;
      }

      boolean flag = flag1;
      if (flag && this.mining.getValue()) {
         return true;
      }

      if (this.forceSuicide.getValue()) {
         return false;
      }

      boolean flag2;
      if (this.method1161(mc.player) < this.health.getValue() && !this.forceSuicide.getValue()) {
         flag2 = true;
      } else {
         flag2 = false;
      }

      return flag2;
   }

   public boolean a67Amyr() {
      boolean flag;
      if (!this.J1emHlW.passedMillis((long)(50.0 * this.swapPenalty.getValue()))) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public boolean method1143() {
      boolean flag;
      if (this.autoSwap.getValue() == AutoCrystalModule.AutoSwap.Normal && !this.U0cW0Ebo.passedMillis((long)(50.0 * this.swapDelay.getValue()))) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public boolean method1144() {
      boolean flag;
      if (this.autoSwap.getValue() == AutoCrystalModule.AutoSwap.Silent) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public boolean method1145() {
      boolean flag;
      if (this.autoSwap.getValue() == AutoCrystalModule.AutoSwap.Normal && this.swapBack.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public void method1146() {
      if (!isClientUnavailable()) {
         if (this.method1145() && this.field_0gpP1vC3v != -1) {
            Type082.fre9(this.field_0gpP1vC3v);
            this.field_0gpP1vC3v = -1;
         }
      }
   }

   public long method1147() {
      return (long)(500.0F / Math.max(0.5F, Frog.SERVER.method1465()));
   }

   public float G458() {
      float f;
      if (!this.assumeInvincibility.getValue()) {
         f = -1.0F;
      } else {
         f = this.invincTimeout.getFloat();
      }

      return f;
   }

   public boolean method1148(PlayerEntity var1) {
      if (var1 != null && !this.method1149()) {
         Long olong = this.h2dy.get(var1.getUuid());
         boolean flag;
         if (olong != null && (float)(System.currentTimeMillis() - olong) <= this.G458() * 1000.0F) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      } else {
         return false;
      }
   }

   public boolean method1149() {
      boolean flag;
      if (this.self.getValue() && mc.player.age / 20.0F < this.G458()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public boolean method1150() {
      return false;
   }

   public boolean method1151() {
      return this.await.getValue();
   }

   public void method1152() {
      this.oRo8gr1d++;
   }

   public boolean method1153(LivingEntity var1) {
      if (var1 == null || var1.isRemoved() || var1.getWorld() != mc.world) {
         return true;
      }

      if (this.forceSuicide.getValue()) {
         boolean flag;
         if (var1 != mc.player) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      } else {
         boolean flag1;
         if (!Frog.FRIEND.method1585((PlayerEntity)var1)
            && var1.isAlive()
            && !var1.isDead()
            && var1.distanceTo(mc.player) <= this.targetRange.getValue()
            && !this.p7Yg.contains(var1.getId())
            && mc.player != var1
            && !var1.isSpectator()
            && !((PlayerEntity)var1).getAbilities().creativeMode) {
            flag1 = false;
         } else {
            flag1 = true;
         }

         return flag1;
      }
   }

   private void method1154() {
      if (mc.getNetworkHandler() != null) {
         long i = System.currentTimeMillis();

         for (PlayerListEntry playerlistentry : mc.getNetworkHandler().getPlayerList()) {
            this.h2dy.putIfAbsent(playerlistentry.getProfile().getId(), i);
         }
      }
   }

   private Vec3d method1155(BlockPos var1) {
      return Vec3d.ofCenter(var1, 1.0);
   }

   public float method1156(BlockPos var1, PlayerEntity var2, PlayerEntity var3) {
      return this.method1157(this.method1155(var1), var2, var3);
   }

   public float method1157(Vec3d var1, PlayerEntity var2, PlayerEntity var3) {
      return Type009.method240(var2, var3, var1, 12.0F);
   }

   private Box method1158(PlayerEntity var1, int var2) {
      Vec3d vec3d = Type007.method167(var1, 0.0, var2, 2, false, false, false, false);
      return var1.getBoundingBox().offset(vec3d.subtract(var1.getPos()));
   }

   private PlayerEntity method1159(PlayerEntity var1) {
      if (this.extraTicks.getValue() && this.ticks.getInt() > 0) {
         Type019 type019 = new Type019(var1, 0.0, this.ticks.getInt(), 2, false, false, false, false);
         return type019.O18V813;
      } else {
         return var1;
      }
   }

   private Vec3d method1160(Box var1) {
      return new Vec3d(var1.getCenter().x, var1.minY, var1.getCenter().z);
   }

   private float method1161(Entity var1) {
      return Type046.method941(var1);
   }

   private float method1162(PlayerEntity var1) {
      return var1.getHealth() + var1.getAbsorptionAmount();
   }

   private int method1163(PlayerEntity var1) {
      int i = 100;

      for (ItemStack itemstack : var1.getArmorItems()) {
         i = Math.min(i, Type046.method939(itemstack));
      }

      return i;
   }

   private boolean method1164(PlayerEntity var1) {
      for (ItemStack itemstack : var1.getArmorItems()) {
         if (!itemstack.isEmpty()) {
            return true;
         }
      }

      return false;
   }

   private boolean method336(BlockPos var1) {
      Block block = mc.world.getBlockState(var1).getBlock();
      boolean flag;
      if (block != Blocks.OBSIDIAN && block != Blocks.BEDROCK) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   private boolean method1165(BlockPos var1) {
      boolean flag;
      if (!Type083.gyPM(var1) || !this.air.getValue() && Type083.method1763(var1) == null) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   private List<Direction> method1166(BlockPos var1) {
      ArrayList arraylist = new ArrayList<>(List.of(Direction.values()));

      for (Direction direction : Direction.values()) {
         BlockPos blockpos = var1.offset(direction);
         if (!mc.world.getBlockState(blockpos).isReplaceable() && mc.world.getBlockState(blockpos).isOpaqueFullCube(mc.world, blockpos)) {
            arraylist.remove(direction);
         }
      }

      if (var1.getY() + 1 >= mc.world.getTopY()) {
         arraylist.remove(Direction.UP);
      }

      double d0 = mc.player.getEyePos().x - var1.toCenterPos().x;
      double d1 = mc.player.getEyePos().z - var1.toCenterPos().z;
      if (d0 > 0.5) {
         arraylist.remove(Direction.WEST);
      } else if (d0 < -0.5) {
         arraylist.remove(Direction.EAST);
      } else {
         arraylist.remove(Direction.WEST);
         arraylist.remove(Direction.EAST);
      }

      if (d1 > 0.5) {
         arraylist.remove(Direction.NORTH);
      } else if (d1 < -0.5) {
         arraylist.remove(Direction.SOUTH);
      } else {
         arraylist.remove(Direction.NORTH);
         arraylist.remove(Direction.SOUTH);
      }

      if (mc.player.getEyePos().y < var1.getY()) {
         arraylist.remove(Direction.UP);
      }

      if (mc.player.getEyePos().y > var1.getY()) {
         arraylist.remove(Direction.DOWN);
      }

      return arraylist;
   }

   private boolean method1167(List<Vec3d> var1) {
      for (Vec3d vec3d : var1) {
         if (this.method1168(vec3d)) {
            return true;
         }
      }

      return false;
   }

   private boolean method1168(Vec3d var1) {
      Vec3d vec3d = mc.player.getEyePos();
      if (var1.distanceTo(vec3d) > 128.0) {
         return false;
      }

      BlockHitResult blockhitresult = mc.world.raycast(new RaycastContext(vec3d, var1, ShapeType.COLLIDER, FluidHandling.NONE, mc.player));
      BlockPos blockpos = BlockPos.ofFloored(var1);
      boolean flag;
      if (blockhitresult.getType() != Type.MISS && !blockhitresult.getPos().equals(var1) && !blockhitresult.getBlockPos().equals(blockpos)) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public boolean method1169(BlockPos var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7) {
      if (!this.method336(var1)) {
         return false;
      }

      BlockPos blockpos = var1.up();
      Block block = mc.world.getBlockState(blockpos).getBlock();
      if (var5) {
         if (block != Blocks.AIR && block != Blocks.FIRE) {
            return false;
         }
      } else if (block != Blocks.AIR) {
         return false;
      }

      if (var2 && mc.world.getBlockState(var1.up(2)).getBlock() != Blocks.AIR) {
         return false;
      }

      Box box5 = new Box(blockpos);
      double d4 = blockpos.getY();
      Box box4;
      double d2;
      double d3;
      if (var6) {
         double d0 = d4;
         Box box2 = box5;
         d3 = 0.9;
         d2 = d0;
         box4 = box2;
      } else {
         double d1 = d4;
         Box box3 = box5;
         d3 = 2.0;
         d2 = d1;
         box4 = box3;
      }

      Box box = box4.withMaxY(d2 + d3);
      int i = 0;

      for (Entity entity : mc.world.getEntities()) {
         if (!entity.isRemoved() && entity.isAlive()) {
            Box box1 = entity.getBoundingBox();
            if (entity instanceof PlayerEntity && entity != mc.player && var7) {
               box1 = box1.expand(0.01);
            } else if (entity instanceof EndCrystalEntity && !var4) {
               continue;
            }

            if (box1.intersects(box)) {
               i++;
               break;
            }
         }
      }

      boolean flag;
      if (var3 && i != 0) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public boolean method1170(BlockPos var1, boolean var2, boolean var3) {
      boolean flag7 = this.n112.getValue();
      AutoCrystalModule autocrystalmodule2;
      BlockPos blockpos2;
      boolean flag4;
      boolean flag5;
      boolean flag6;
      if (!var2) {
         boolean flag1 = true;
         boolean flag = flag7;
         BlockPos blockpos = var1;
         AutoCrystalModule autocrystalmodule = this;
         flag6 = true;
         flag5 = flag1;
         flag4 = flag;
         blockpos2 = blockpos;
         autocrystalmodule2 = autocrystalmodule;
      } else {
         boolean flag3 = true;
         boolean flag2 = flag7;
         BlockPos blockpos1 = var1;
         AutoCrystalModule autocrystalmodule1 = this;
         flag6 = false;
         flag5 = flag3;
         flag4 = flag2;
         blockpos2 = blockpos1;
         autocrystalmodule2 = autocrystalmodule1;
      }

      return autocrystalmodule2.method1169(blockpos2, flag4, flag5, flag6, true, this.lowerHitBox.getValue(), this.hBFix.getValue());
   }

   private boolean method1171() {
      if (this.rf1Me873 != null && this.VJ0VBO != null) {
         if (!this.method1169(this.rf1Me873, this.n112.getValue(), true, false, true, this.lowerHitBox.getValue(), this.hBFix.getValue())) {
            return true;
         }

         List list = this.multipoint.getValue().pointsAt(this.rf1Me873);
         boolean flag = this.method1167(list);
         double d0 = mc.player.getEyePos().distanceTo(this.rf1Me873.toCenterPos());
         if (d0 > this.placeRange.getValue()) {
            return true;
         }

         if (!flag && d0 > this.placeWallRange.getValue() && !this.smartTrace.getValue()) {
            return true;
         }

         double d1 = Type009.method240(this.VJ0VBO, this.method1159(this.VJ0VBO), this.method1155(this.rf1Me873), 12.0F);
         return d1 >= this.method1139(false, this.VJ0VBO) ? false : this.YBHt4Drk.passedMillis(this.method1147());
      } else {
         return this.YBHt4Drk.passedMillis(this.method1147());
      }
   }

   public void method1172(Vec3d var1) {
      if (var1 != null) {
         Frog.ROTATION.method1564(var1);
         this.field_7DZtluP.reset();
         this.EUiF1.set(var1);
      }
   }

   private Color method1173(Color var1, int var2) {
      return new Color(var1.getRed(), var1.getGreen(), var1.getBlue(), MathHelper.clamp(var2, 0, 255));
   }

   public void method416() {
   }

   public enum AutoSwap {
      None,
      Normal,
      Silent;
   }

   public record DamageResult(PlayerEntity target, double damage, AutoCrystalModule.LethalState lethal) {
   }

   public enum Instant {
      Always,
      Strict,
      None;
   }

   public enum LethalState {
      None,
      Totem,
      Dead;

      public static AutoCrystalModule.LethalState method1291(LivingEntity var0, double var1) {
         boolean flag = var1 >= var0.getHealth() + var0.getAbsorptionAmount();
         boolean flag1 = var0.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING) || var0.getMainHandStack().isOf(Items.TOTEM_OF_UNDYING);
         if (!flag) {
            return None;
         } else {
            return flag1 ? Totem : Dead;
         }
      }

      public boolean kills() {
         boolean flag;
         if (this != None) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      }
   }

   public enum Multipoint {
      Fast(0.5, 0.5, 0.5),
      X2(0.5, 0.05, 0.5, 0.5, 1.0, 0.5),
      X4(0.05, 0.05, 0.05, 0.05, 0.05, 0.95, 0.95, 0.05, 0.05, 0.95, 0.05, 0.95),
      X8(0.05, 0.05, 0.05, 0.05, 0.05, 0.95, 0.05, 0.95, 0.05, 0.05, 0.95, 0.95, 0.95, 0.05, 0.05, 0.95, 0.05, 0.95, 0.95, 0.95, 0.05, 0.95, 0.95, 0.95);

      private final double[] pm4f8;

      Multipoint(double... var3) {
         this.pm4f8 = var3;
      }

      public List<Vec3d> pointsAt(BlockPos var1) {
         ArrayList arraylist = new ArrayList();

         for (byte b0 = 0; b0 + 2 < this.pm4f8.length; b0 += 3) {
            Vec3d vec3d = new Vec3d(this.pm4f8[b0], this.pm4f8[b0 + 1], this.pm4f8[b0 + 2]).add(Vec3d.of(var1));
            if (this == X4 && ClientAccess.mc.player.getEyeY() > var1.getY() + 1) {
               vec3d = vec3d.add(0.0, 0.9, 0.0);
            }

            arraylist.add(vec3d);
         }

         return arraylist;
      }
   }

   private static final class PlaceFilter {
      private final boolean n2sV;
      private final boolean mS17guoHC;
      private final boolean GhV93K;
      private final boolean XiXF5SC0;
      private final int hoCC;
      private final double field_5RKj46K8;
      private final List<Entity> bg7ksA;
      private final Map<UUID, Box[]> fPB2ozss;
      private final Vec3d field_0x32u;

      PlaceFilter(boolean var1, boolean var2, boolean var3, boolean var4, int var5, float var6, List<Entity> var7, Map<UUID, Box[]> var8) {
         this.n2sV = var1;
         this.mS17guoHC = var2;
         this.GhV93K = var3;
         this.XiXF5SC0 = var4;
         this.hoCC = var5;
         this.field_5RKj46K8 = (double)var6 * var6;
         this.bg7ksA = var7;
         this.fPB2ozss = var8;
         this.field_0x32u = ClientAccess.mc.player != null ? ClientAccess.mc.player.getEyePos() : Vec3d.ZERO;
      }

      boolean method335(BlockPos var1) {
         if (!this.XiXF5SC0 && !this.method336(var1)) {
            return false;
         }

         BlockPos blockpos = var1.up();
         Block block = ClientAccess.mc.world.getBlockState(blockpos).getBlock();
         boolean flag1;
         if (block == Blocks.AIR) {
            flag1 = true;
         } else {
            flag1 = false;
         }

         boolean flag = flag1;
         if (!flag && block != Blocks.FIRE) {
            return false;
         }

         if (this.n2sV && ClientAccess.mc.world.getBlockState(var1.up(2)).getBlock() != Blocks.AIR) {
            return false;
         }

         Box box6 = new Box(blockpos);
         int j1 = blockpos.getY();
         Box box5;
         int i1;
         byte b0;
         if (this.mS17guoHC) {
            int k = j1;
            Box box3 = box6;
            b0 = 1;
            i1 = k;
            box5 = box3;
         } else {
            int l = j1;
            Box box4 = box6;
            b0 = 2;
            i1 = l;
            box5 = box4;
         }

         Box box = box5.withMaxY(i1 + b0);
         Iterator iterator = this.bg7ksA.iterator();

         while (true) {
            Box box1;
            label137:
            while (true) {
               if (!iterator.hasNext()) {
                  return true;
               }

               Entity entity = (Entity)iterator.next();
               if (entity != null && !entity.isRemoved() && entity.isAlive()) {
                  box1 = entity.getBoundingBox();
                  if (entity instanceof PlayerEntity playerentity && playerentity != ClientAccess.mc.player) {
                     if (this.GhV93K) {
                        box1 = box1.expand(1.0E-4, 0.0, 1.0E-4);
                     }

                     Box[] abox2;
                     if (this.hoCC > 0) {
                        abox2 = this.fPB2ozss.get(playerentity.getUuid());
                     } else {
                        abox2 = null;
                     }

                     Box[] abox = abox2;
                     if (abox == null) {
                        break;
                     }

                     Box[] abox1 = abox;
                     int i = abox1.length;
                     int j = 0;

                     while (true) {
                        if (j >= i) {
                           break label137;
                        }

                        Box box2 = abox1[j];
                        if (box2.withMaxY(box1.maxY).withMinY(box1.minY).intersects(box)) {
                           return false;
                        }

                        j++;
                     }
                  }

                  if (!(entity instanceof EndCrystalEntity) || !(this.field_0x32u.squaredDistanceTo(entity.getPos()) <= this.field_5RKj46K8)) {
                     break;
                  }
               }
            }

            if (box1.intersects(box)) {
               return false;
            }
         }
      }

      private boolean method336(BlockPos var1) {
         Block block = ClientAccess.mc.world.getBlockState(var1).getBlock();
         boolean flag;
         if (block != Blocks.OBSIDIAN && block != Blocks.BEDROCK) {
            flag = false;
         } else {
            flag = true;
         }

         return flag;
      }
   }

   public record PlaceResult(BlockPos pos, PlayerEntity target, double damage, AutoCrystalModule.Restriction restriction) {
   }

   public enum Restriction {
      Normal,
      Wall,
      Base;
   }

   public enum Sequential {
      None,
      Strict,
      Strong;

      public boolean isEnabled() {
         boolean flag;
         if (this != None) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      }
   }

   public enum Silent {
      Normal,
      Alternative,
      Pick;
   }

   public enum Weakness {
      None,
      Normal,
      Silent;
   }
}
