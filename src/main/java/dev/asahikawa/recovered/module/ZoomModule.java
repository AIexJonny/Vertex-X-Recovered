package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.Animation;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.Easing;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.Type072;

public class ZoomModule extends ClientModule {
   public static ZoomModule INSTANCE;
   public static boolean mbG8 = false;
   public final EnumSetting<Easing> ease = this.register(new EnumSetting<>("Ease", Easing.CubicInOut));
   final NumberSetting zoomFov = this.register(new NumberSetting("ZoomFov", 60.0, 0.0, 130.0, 1.0));
   final Animation field_1HOa3n9 = new Animation();
   private final NumberSetting animTime = this.register(new NumberSetting("AnimTime", 300, 0, 1000));
   public double field_36Nb;

   public ZoomModule() {
      super("Zoom", ClientModule.Category.Render);
      this.setLocalizedName("放大");
      INSTANCE = this;
      Frog.EVENT_BUS.subscribe(new ZoomModule.ZoomAnim());
   }

   @Override
   public void onEnable() {
      if (isClientUnavailable()) {
         this.disable();
      }
   }

   public class ZoomAnim {
      @EventHandler
      public void method77(Type072 var1) {
         if (ZoomModule.this.isEnabled()) {
            ZoomModule.this.field_36Nb = ZoomModule.this.field_1HOa3n9
               .method1843(ZoomModule.this.zoomFov.getValue(), ZoomModule.this.animTime.getInt(), ZoomModule.this.ease.getValue());
            ZoomModule.mbG8 = true;
         } else if (ZoomModule.mbG8) {
            ZoomModule.this.field_36Nb = ZoomModule.this.field_1HOa3n9.method1843(0.0, ZoomModule.this.animTime.getInt(), ZoomModule.this.ease.getValue());
            if ((int)ZoomModule.this.field_36Nb == 0) {
               ZoomModule.mbG8 = false;
            }
         }
      }
   }
}
