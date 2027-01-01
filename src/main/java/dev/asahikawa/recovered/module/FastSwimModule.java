package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.KeyboardInputEvent;
import dev.asahikawa.recovered.other.MoveEvent;
import dev.asahikawa.recovered.other.Type071;

public class FastSwimModule extends ClientModule {
   public static FastSwimModule INSTANCE;
   public final NumberSetting speed = this.register(new NumberSetting("Speed", 0.2, 0.0, 1.0, 0.01));
   public final NumberSetting downFactor = this.register(new NumberSetting("DownFactor", 0.0, 0.0, 1.0, 1.0E-6));
   private final NumberSetting downSpeed = this.register(new NumberSetting("DownSpeed", 0.2, 0.0, 1.0, 0.01));
   private final NumberSetting upSpeed = this.register(new NumberSetting("UpSpeed", 0.2, 0.0, 1.0, 0.01));
   private MoveEvent sWZC;

   public FastSwimModule() {
      super("FastSwim", ClientModule.Category.Movement);
      this.setLocalizedName("快速游泳");
      INSTANCE = this;
   }

   @EventHandler
   public void onKeyboardInput(KeyboardInputEvent var1) {
      if (mc.player.isInFluid()) {
         mc.player.input.sneaking = false;
      }
   }

   @EventHandler
   public void onMove(MoveEvent var1) {
      if (!isClientUnavailable()) {
         if (mc.player.isInFluid()) {
            this.sWZC = var1;
            if (mc.options.sneakKey.isPressed() && mc.player.input.jumping) {
               this.method413(0.0);
            } else if (mc.options.sneakKey.isPressed()) {
               this.method413(-this.downSpeed.getValue());
            } else if (mc.player.input.jumping) {
               this.method413(this.upSpeed.getValue());
            } else {
               this.method413(-this.downFactor.getValue());
            }

            double[] adouble = Type071.method1550(this.speed.getValue());
            this.method412(adouble[0]);
            this.method414(adouble[1]);
         }
      }
   }

   private void method412(double var1) {
      this.sWZC.method412(var1);
      Type071.method1553(var1);
   }

   private void method413(double var1) {
      this.sWZC.method413(var1);
      Type071.method1555(var1);
   }

   private void method414(double var1) {
      this.sWZC.method414(var1);
      Type071.method1556(var1);
   }
}
