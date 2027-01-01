package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type053;

public class AutoRotateModule extends ClientModule {
   public static AutoRotateModule INSTANCE;
   private final NumberSetting speed = this.register(new NumberSetting("Speed", 3.0, 1.0, 10.0, 0.1));
   private float field_5Wtsl7;

   public AutoRotateModule() {
      super("AutoRotate", ClientModule.Category.Player);
      this.setLocalizedName("幻影旋转");
      INSTANCE = this;
   }

   @Override
   public void onEnable() {
      if (isClientUnavailable()) {
         this.disable();
      } else {
         this.field_5Wtsl7 = mc.player.getYaw();
      }
   }

   @Override
   public void onDisable() {
      if (!isClientUnavailable()) {
         mc.player.input.pressingForward = false;
         mc.player.input.pressingBack = false;
         mc.player.input.pressingLeft = false;
         mc.player.input.pressingRight = false;
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      float f = this.speed.getFloat();
      float f1 = f * 360.0F / 20.0F;
      this.field_5Wtsl7 += f1;
   }

   @EventHandler(priority = -9999)
   public void method1266(Type053 var1) {
      if (!isClientUnavailable()) {
         var1.method398(this.field_5Wtsl7);
      }
   }
}
