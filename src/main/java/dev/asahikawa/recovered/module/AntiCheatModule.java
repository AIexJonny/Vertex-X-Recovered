package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.Enum006;
import dev.asahikawa.recovered.other.Enum054;
import dev.asahikawa.recovered.other.Enum064;

public class AntiCheatModule extends ClientModule {
   public static AntiCheatModule INSTANCE;
   public final EnumSetting<AntiCheatModule.Page> page = this.register(new EnumSetting<>("Page", AntiCheatModule.Page.General));
   public final BooleanSetting trueAttackCD = this.register(new BooleanSetting("TrueAttackCD", false, () -> this.page.is(AntiCheatModule.Page.General)));
   public final BooleanSetting multiPlace = this.register(new BooleanSetting("MultiPlace", true, () -> this.page.is(AntiCheatModule.Page.General)));
   public final BooleanSetting packetPlace = this.register(new BooleanSetting("PacketPlace", true, () -> this.page.is(AntiCheatModule.Page.General)));
   public final BooleanSetting attackRotation = this.register(new BooleanSetting("AttackRotation", false, () -> this.page.is(AntiCheatModule.Page.General)));
   public final BooleanSetting pickSwap = this.register(new BooleanSetting("PickSwap", false, () -> this.page.is(AntiCheatModule.Page.General)));
   public final BooleanSetting priorHotbar = this.register(new BooleanSetting("PriorHotbar", false, () -> this.page.is(AntiCheatModule.Page.General)));
   public final NumberSetting interactEntityRange = this.register(
      new NumberSetting("InteractEntityRange", 3.0, 0.0, 8.0, 0.1, () -> this.page.is(AntiCheatModule.Page.General))
   );
   public final NumberSetting hitBoxSize = this.register(new NumberSetting("HitBoxSize", 0.6, 0.0, 1.0, 0.01, () -> this.page.is(AntiCheatModule.Page.General)));
   public final NumberSetting breakDelay = this.register(
      new NumberSetting("BreakDelay", 0.2, 0.0, 1.0, 0.01, () -> this.page.is(AntiCheatModule.Page.General)).suffix("s")
   );
   public final BooleanSetting noBadSlot = this.register(new BooleanSetting("NoBadSlot", false, () -> this.page.is(AntiCheatModule.Page.General)));
   public final EnumSetting<Enum006> placement = this.register(
      new EnumSetting<>("Placement", Enum006.Vanilla, () -> this.page.is(AntiCheatModule.Page.General))
   );
   public final BooleanSetting uPDirectionLimit = this.register(new BooleanSetting("UPDirectionLimit", true, () -> {
      boolean flag;
      if (this.page.is(AntiCheatModule.Page.General) && this.placement.is(Enum006.NCP)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final EnumSetting<Enum054> interactSwing = this.register(
      new EnumSetting<>("InteractSwing", Enum054.All, () -> this.page.is(AntiCheatModule.Page.General))
   );
   public final EnumSetting<Enum054> attackSwing = this.register(
      new EnumSetting<>("AttackSwing", Enum054.All, () -> this.page.is(AntiCheatModule.Page.General))
   );
   public final BooleanSetting grimRotation = this.register(new BooleanSetting("GrimRotation", false, () -> this.page.is(AntiCheatModule.Page.Rotation)));
   public final EnumSetting<Enum064> snapBack = this.register(new EnumSetting<>("SnapBack", Enum064.None, () -> this.page.is(AntiCheatModule.Page.Rotation)));
   public final BooleanSetting look = this.register(new BooleanSetting("Look", true, () -> this.page.is(AntiCheatModule.Page.Rotation)));
   public final NumberSetting lookTime = this.register(new NumberSetting("LookTime", 0.5, 0.0, 1.0, 0.01, () -> this.page.is(AntiCheatModule.Page.Rotation)));
   public final BooleanSetting random = this.register(new BooleanSetting("Random", true, () -> this.page.is(AntiCheatModule.Page.Rotation)));
   public final NumberSetting steps = this.register(new NumberSetting("Steps", 0.6, 0.0, 1.0, 0.01, () -> this.page.is(AntiCheatModule.Page.Rotation)));
   public final BooleanSetting serverSide = this.register(new BooleanSetting("ServerSide", false, () -> this.page.is(AntiCheatModule.Page.Rotation)));
   public final BooleanSetting fullPackets = this.register(
      new BooleanSetting("FullPackets", false, () -> this.page.is(AntiCheatModule.Page.Rotation)).method1830()
   );
   public final BooleanSetting alwaysSend = this.register(new BooleanSetting("AlwaysSend", false, () -> {
      boolean flag;
      if (this.page.is(AntiCheatModule.Page.Rotation) && this.fullPackets.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting forceSync = this.register(new BooleanSetting("ForceSync", true, () -> this.page.is(AntiCheatModule.Page.Rotation)));
   public final BooleanSetting interactRotation = this.register(
      new BooleanSetting("InteractRotation", false, () -> this.page.is(AntiCheatModule.Page.Rotation))
   );
   public final BooleanSetting detectDouble = this.register(new BooleanSetting("DetectDouble", true, () -> this.page.is(AntiCheatModule.Page.Misc)));
   public final NumberSetting doubleTimeout = this.register(
      new NumberSetting("DoubleTimeout", 2.0, 0.0, 3.0, 0.1, () -> this.page.is(AntiCheatModule.Page.Misc)).suffix("*")
   );
   public final NumberSetting minTimeout = this.register(
      new NumberSetting("MinTimeout", 2.0, 0.0, 10.0, 0.1, () -> this.page.is(AntiCheatModule.Page.Misc)).suffix("s")
   );
   public final NumberSetting breakFailed = this.register(
      new NumberSetting("BreakFailed", 1.5, 0.0, 3.0, 0.1, () -> this.page.is(AntiCheatModule.Page.Misc)).suffix("*")
   );
   public final BooleanSetting ignoreArmorStand = this.register(new BooleanSetting("IgnoreArmorStand", false, () -> this.page.is(AntiCheatModule.Page.Misc)));
   public final BooleanSetting closeScreen = this.register(new BooleanSetting("CloseScreen", false, () -> this.page.is(AntiCheatModule.Page.Misc)));
   public final EnumSetting<AntiCheatModule.Motion> motion = this.register(new EnumSetting<>("Motion", AntiCheatModule.Motion.Position, () -> {
      boolean flag;
      if (this.page.getValue() == AntiCheatModule.Page.Predict) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final NumberSetting predict = this.register(new NumberSetting("Predict", 4, 0, 10, () -> {
      boolean flag;
      if (this.page.getValue() == AntiCheatModule.Page.Predict) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).suffix("ticks"));
   public final NumberSetting simulation = this.register(new NumberSetting("Simulation", 5.0, 0.0, 20.0, 1.0, () -> {
      boolean flag;
      if (this.page.getValue() == AntiCheatModule.Page.Predict) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final NumberSetting maxMotionY = this.register(new NumberSetting("MaxMotionY", 0.34, 0.0, 2.0, 0.01, () -> {
      boolean flag;
      if (this.page.getValue() == AntiCheatModule.Page.Predict) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting step = this.register(new BooleanSetting("Step", false, () -> {
      boolean flag;
      if (this.page.getValue() == AntiCheatModule.Page.Predict) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting doubleStep = this.register(new BooleanSetting("DoubleStep", false, () -> {
      boolean flag;
      if (this.page.getValue() == AntiCheatModule.Page.Predict) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting jump = this.register(new BooleanSetting("Jump", false, () -> {
      boolean flag;
      if (this.page.getValue() == AntiCheatModule.Page.Predict) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting inBlockPause = this.register(new BooleanSetting("InBlockPause", true, () -> {
      boolean flag;
      if (this.page.getValue() == AntiCheatModule.Page.Predict) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));

   public AntiCheatModule() {
      super("AntiCheat", ClientModule.Category.Client);
      this.setLocalizedName("反作弊选项");
      INSTANCE = this;
   }

   public boolean method1496() {
      return MovementSyncModule.INSTANCE.isEnabled();
   }

   public static double method1497() {
      return INSTANCE != null ? INSTANCE.hitBoxSize.getValue() / 2.0 : 0.3;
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

   public enum Motion {
      Velocity,
      Position;
   }

   public enum Page {
      General,
      Rotation,
      Misc,
      Predict;
   }
}
