package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.Type010;
import dev.asahikawa.recovered.other.Type020;

public class MotionCameraModule extends ClientModule {
   public static MotionCameraModule INSTANCE;
   public final BooleanSetting noFirstPerson = this.register(new BooleanSetting("NoFirstPerson", true));
   public final NumberSetting firstPersonSpeed = this.register(new NumberSetting("FirstPersonSpeed", 0.6, 0.0, 1.0, 0.01));
   public final NumberSetting speed = this.register(new NumberSetting("Speed", 0.3, 0.0, 1.0, 0.01));
   private double QMY8;
   private double fC10;
   private double W5xq;
   private double HfW2;
   private double tweeO6r8;
   private double brre;

   public MotionCameraModule() {
      super("MotionCamera", ClientModule.Category.Render);
      INSTANCE = this;
      this.setLocalizedName("运动相机");
   }

   public boolean method311() {
      boolean flag;
      if (!this.isEnabled() || this.noFirstPerson.getValue() && mc.options.getPerspective().isFirstPerson()) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   @Override
   public void onEnable() {
      if (!isClientUnavailable()) {
         this.QMY8 = mc.player.getX();
         this.fC10 = mc.player.getY() + mc.player.getEyeHeight(mc.player.getPose());
         this.W5xq = mc.player.getZ();
         this.HfW2 = this.QMY8;
         this.tweeO6r8 = this.fC10;
         this.brre = this.W5xq;
      }
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!var1.method181() && !isClientUnavailable()) {
         this.HfW2 = this.QMY8;
         this.tweeO6r8 = this.fC10;
         this.brre = this.W5xq;
         double d1;
         if (mc.options.getPerspective().isFirstPerson()) {
            d1 = this.firstPersonSpeed.getValue();
         } else {
            d1 = this.speed.getValue();
         }

         double d0 = d1;
         this.QMY8 = Type010.method287(this.QMY8, mc.player.getX(), d0);
         this.fC10 = Type010.method287(this.fC10, mc.player.getY() + mc.player.getEyeHeight(mc.player.getPose()), d0);
         this.W5xq = Type010.method287(this.W5xq, mc.player.getZ(), d0);
      }
   }

   public double method312() {
      return Type020.method482(this.HfW2, this.QMY8, mc.getRenderTickCounter().getTickDelta(true));
   }

   public double LAxlce6() {
      return Type020.method482(this.tweeO6r8, this.fC10, mc.getRenderTickCounter().getTickDelta(true));
   }

   public double ZeiID() {
      return Type020.method482(this.brre, this.W5xq, mc.getRenderTickCounter().getTickDelta(true));
   }
}
