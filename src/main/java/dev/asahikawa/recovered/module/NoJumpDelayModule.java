package dev.asahikawa.recovered.module;

import dev.asahikawa.asm.accessors.ILivingEntity;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.other.Type014;

public class NoJumpDelayModule extends ClientModule {
   public static NoJumpDelayModule INSTANCE;

   public NoJumpDelayModule() {
      super("NoJumpDelay", ClientModule.Category.Movement);
      this.setLocalizedName("无跳跃冷却");
      INSTANCE = this;
   }

   @EventHandler
   public void method17(Type014 var1) {
      ((ILivingEntity)mc.player).setLastJumpCooldown(0);
   }
}
