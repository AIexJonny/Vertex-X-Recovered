package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.KeyboardInputEvent;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type071;

public class FlyModule extends ClientModule {
   public static FlyModule INSTANCE;
   private final NumberSetting speed = this.register(new NumberSetting("Speed", 2.5, 0.1, 10.0));
   private final NumberSetting verticalSpeed = this.register(new NumberSetting("VerticalSpeed", 1.0, 0.1, 5.0));
   private final BooleanSetting antiKick = this.register(new BooleanSetting("AntiKick", true).method1830());
   private final BooleanSetting up = this.register(new BooleanSetting("Up", true, this.antiKick::Fuhpk));
   private final BooleanSetting allowSneak = this.register(new BooleanSetting("AllowSneak", false));
   private final Stopwatch I3vt = new Stopwatch();
   private final Stopwatch BI3ep4w = new Stopwatch();

   public FlyModule() {
      super("Fly", ClientModule.Category.Movement);
      this.setLocalizedName("飞行");
      INSTANCE = this;
   }

   @Override
   public void onUpdate() {
      this.I3vt.reset();
      this.BI3ep4w.reset();
   }

   @Override
   public void onEnable() {
      if (!isClientUnavailable()) {
         this.I3vt.reset();
         this.BI3ep4w.reset();
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (this.I3vt.passedMillis(3900L) && this.antiKick.getValue() && !mc.player.isOnGround()) {
         Type071.method1555(-0.04);
         this.I3vt.reset();
      } else if (this.BI3ep4w.passedMillis(4000L) && this.antiKick.getValue() && !mc.player.isOnGround() && this.up.getValue()) {
         Type071.method1555(0.04);
         this.BI3ep4w.reset();
      } else {
         Type071.method1555(0.0);
         if (mc.options.jumpKey.isPressed()) {
            Type071.method1555(this.verticalSpeed.getValue());
         } else if (mc.options.sneakKey.isPressed()) {
            Type071.method1555(-this.verticalSpeed.getValue());
         }
      }

      double[] adouble = Type071.method1550(this.speed.getFloat());
      Type071.method1553(adouble[0]);
      Type071.method1556(adouble[1]);
   }

   @EventHandler(priority = -100)
   public void onKeyboardInput(KeyboardInputEvent var1) {
      if (!this.allowSneak.getValue()) {
         mc.player.input.sneaking = false;
      }
   }
}
