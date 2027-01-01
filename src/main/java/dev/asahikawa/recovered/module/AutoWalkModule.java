package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.PathingHelper;
import dev.asahikawa.recovered.other.Type014;

public class AutoWalkModule extends ClientModule {
   public static AutoWalkModule INSTANCE;
   private final EnumSetting<AutoWalkModule.Mode> mode = this.register(new EnumSetting<>("Mode", AutoWalkModule.Mode.Forward));
   boolean H9QC = false;

   public AutoWalkModule() {
      super("AutoWalk", ClientModule.Category.Movement);
      this.setLocalizedName("自动前进");
      INSTANCE = this;
   }

   @Override
   public void onEnable() {
      this.H9QC = false;
   }

   @Override
   public void onTick() {
      this.disable();
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (this.mode.is(AutoWalkModule.Mode.Forward)) {
         mc.options.forwardKey.setPressed(true);
      } else if (this.mode.is(AutoWalkModule.Mode.Path)) {
         if (!this.H9QC) {
            PathingHelper.method291();
            this.H9QC = true;
         } else if (!PathingHelper.method295()) {
            this.disable();
         }
      }
   }

   @Override
   public void onDisable() {
      PathingHelper.method294();
   }

   public boolean method78() {
      boolean flag;
      if (this.isEnabled() && this.mode.is(AutoWalkModule.Mode.Forward)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public enum Mode {
      Forward,
      Path;
   }
}
