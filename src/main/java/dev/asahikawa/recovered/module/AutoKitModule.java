package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.StringSetting;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type075;

public class AutoKitModule extends ClientModule {
   public static AutoKitModule INSTANCE;
   final StringSetting command = this.register(new StringSetting("Command", "kit 1"));
   boolean E8h6X = false;
   final Stopwatch h36tgUw9i = new Stopwatch();

   public AutoKitModule() {
      super("AutoKit", ClientModule.Category.Misc);
      this.setLocalizedName("自动配装命令");
      INSTANCE = this;
   }

   @Override
   public void onUpdate() {
      this.E8h6X = true;
      this.h36tgUw9i.reset();
   }

   @EventHandler
   public void method1404(Type075 var1) {
      if (var1.method1282() == mc.player) {
         this.E8h6X = true;
         this.h36tgUw9i.reset();
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (this.E8h6X && this.h36tgUw9i.passedSeconds(2.0)) {
         this.E8h6X = false;
         mc.player.networkHandler.sendCommand(this.command.getValue());
      }
   }
}
