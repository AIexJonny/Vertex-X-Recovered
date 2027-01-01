package dev.asahikawa.recovered.module;

import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.pathing.calc.IPathingControlManager;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.pathing.goals.GoalXZ;
import baritone.api.process.IBaritoneProcess;
import baritone.api.process.ICustomGoalProcess;
import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.Type014;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class BaritoneModule extends ClientModule {
   public static BaritoneModule INSTANCE;
   private final NumberSetting range = this.register(new NumberSetting("Range", 4.0, 1.0, 5.0));
   private final BooleanSetting place = this.register(new BooleanSetting("Place", true));
   private final BooleanSetting breakSetting = this.register(new BooleanSetting("Break", true));
   private final BooleanSetting sprint = this.register(new BooleanSetting("Sprint", true));
   private final BooleanSetting useInventory = this.register(new BooleanSetting("UseInventory", false));
   private final BooleanSetting vines = this.register(new BooleanSetting("Vines", true));
   private final BooleanSetting jumpAt256 = this.register(new BooleanSetting("JumpAt256", false));
   private final BooleanSetting waterBucketFall = this.register(new BooleanSetting("WaterBucketFall", false));
   private final BooleanSetting parkour = this.register(new BooleanSetting("Parkour", true));
   private final BooleanSetting parkourPlace = this.register(new BooleanSetting("ParkourPlace", false));
   private final BooleanSetting parkourAscend = this.register(new BooleanSetting("ParkourAscend", true));
   private final BooleanSetting diagonalAscend = this.register(new BooleanSetting("DiagonalAscend", false));
   private final BooleanSetting diagonalDescend = this.register(new BooleanSetting("DiagonalDescend", false));
   private final BooleanSetting mineDownward = this.register(new BooleanSetting("MineDownward", true));
   private final BooleanSetting legitMine = this.register(new BooleanSetting("LegitMine", false));
   private final BooleanSetting logOnArrival = this.register(new BooleanSetting("LogOnArrival", false));
   private final BooleanSetting freeLook = this.register(new BooleanSetting("FreeLook", true));
   private final BooleanSetting antiCheat = this.register(new BooleanSetting("AntiCheat", true));
   private final BooleanSetting strictLiquid = this.register(new BooleanSetting("Strict-Liquid", false));
   private final BooleanSetting censorCoords = this.register(new BooleanSetting("CensorCoords", false));
   private final BooleanSetting censorCommands = this.register(new BooleanSetting("CensorCommands", false));
   private final BooleanSetting chatControl = this.register(new BooleanSetting("ChatControl", false));
   private final BooleanSetting debug = this.register(new BooleanSetting("Debug", false));

   public BaritoneModule() {
      super("Baritone", ClientModule.Category.Client);
      Frog.EVENT_BUS.subscribe(this);
      INSTANCE = this;
      this.setLocalizedName("寻路设置");
   }

   public static void method291() {
      Direction direction = mc.player.getHorizontalFacing();
      int i = mc.player.getBlockX() + direction.getVector().getX() * 30000000;
      int j = mc.player.getBlockZ() + direction.getVector().getZ() * 30000000;
      method294();
      IBaritone ibaritone = BaritoneAPI.getProvider().getPrimaryBaritone();
      ICustomGoalProcess icustomgoalprocess;
      if (ibaritone != null && (icustomgoalprocess = ibaritone.getCustomGoalProcess()) != null) {
         icustomgoalprocess.setGoalAndPath(new GoalXZ(i, j));
      }
   }

   public static boolean method293() {
      IBaritone ibaritone = BaritoneAPI.getProvider().getPrimaryBaritone();
      boolean flag;
      if (ibaritone != null && ibaritone.getPathingBehavior() != null && ibaritone.getPathingBehavior().isPathing()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public static void D0383(BlockPos var0) {
      IBaritone ibaritone = BaritoneAPI.getProvider().getPrimaryBaritone();
      if (ibaritone != null) {
         ICustomGoalProcess icustomgoalprocess = ibaritone.getCustomGoalProcess();
         if (icustomgoalprocess == null) {
            return;
         }

         icustomgoalprocess.setGoalAndPath(new GoalBlock(var0.getX(), var0.getY(), var0.getZ()));
      }
   }

   public static void method290(int var0, int var1) {
      IBaritone ibaritone = BaritoneAPI.getProvider().getPrimaryBaritone();
      if (ibaritone != null) {
         ICustomGoalProcess icustomgoalprocess = ibaritone.getCustomGoalProcess();
         if (icustomgoalprocess == null) {
            return;
         }

         icustomgoalprocess.setGoalAndPath(new GoalXZ(var0, var1));
      }
   }

   public static void method292(Block var0) {
      IBaritone ibaritone = BaritoneAPI.getProvider().getPrimaryBaritone();
      if (ibaritone != null) {
         ibaritone.getMineProcess().mine(new Block[]{var0});
      }
   }

   public static void method294() {
      IBaritone ibaritone = BaritoneAPI.getProvider().getPrimaryBaritone();
      if (ibaritone != null && ibaritone.getPathingBehavior() != null) {
         ibaritone.getPathingBehavior().cancelEverything();
      }
   }

   public static boolean method295() {
      IBaritone ibaritone = BaritoneAPI.getProvider().getPrimaryBaritone();
      if (ibaritone != null) {
         ICustomGoalProcess icustomgoalprocess = ibaritone.getCustomGoalProcess();
         if (icustomgoalprocess != null && icustomgoalprocess.isActive()) {
            return true;
         }

         IPathingControlManager ipathingcontrolmanager = ibaritone.getPathingControlManager();
         if (ipathingcontrolmanager != null && ipathingcontrolmanager.mostRecentInControl().isPresent()) {
            return ((IBaritoneProcess)ipathingcontrolmanager.mostRecentInControl().get()).isActive();
         }
      }

      return false;
   }

   @EventHandler
   public void method17(Type014 var1) {
      BaritoneAPI.getSettings().blockReachDistance.value = this.range.getFloat();
      BaritoneAPI.getSettings().allowPlace.value = this.place.getValue();
      BaritoneAPI.getSettings().allowBreak.value = this.breakSetting.getValue();
      BaritoneAPI.getSettings().allowSprint.value = this.sprint.getValue();
      BaritoneAPI.getSettings().allowInventory.value = this.useInventory.getValue();
      BaritoneAPI.getSettings().allowVines.value = this.vines.getValue();
      BaritoneAPI.getSettings().allowJumpAt256.value = this.jumpAt256.getValue();
      BaritoneAPI.getSettings().allowWaterBucketFall.value = this.waterBucketFall.getValue();
      BaritoneAPI.getSettings().allowParkour.value = this.parkour.getValue();
      BaritoneAPI.getSettings().allowParkourAscend.value = this.parkourAscend.getValue();
      BaritoneAPI.getSettings().allowParkourPlace.value = this.parkourPlace.getValue();
      BaritoneAPI.getSettings().allowDiagonalAscend.value = this.diagonalAscend.getValue();
      BaritoneAPI.getSettings().allowDiagonalDescend.value = this.diagonalDescend.getValue();
      BaritoneAPI.getSettings().allowDownward.value = this.mineDownward.getValue();
      BaritoneAPI.getSettings().legitMine.value = this.legitMine.getValue();
      BaritoneAPI.getSettings().disconnectOnArrival.value = this.logOnArrival.getValue();
      BaritoneAPI.getSettings().freeLook.value = this.freeLook.getValue();
      BaritoneAPI.getSettings().antiCheatCompatibility.value = this.antiCheat.getValue();
      BaritoneAPI.getSettings().strictLiquidCheck.value = this.strictLiquid.getValue();
      BaritoneAPI.getSettings().censorCoordinates.value = this.censorCoords.getValue();
      BaritoneAPI.getSettings().censorRanCommands.value = this.censorCommands.getValue();
      BaritoneAPI.getSettings().chatControl.value = this.chatControl.getValue();
      BaritoneAPI.getSettings().chatDebug.value = this.debug.getValue();
   }

   @Override
   public void enable() {
      this.enabled = true;
   }

   @Override
   public void disable() {
      this.enabled = true;
   }

   @Override
   public boolean isEnabled() {
      return true;
   }
}
