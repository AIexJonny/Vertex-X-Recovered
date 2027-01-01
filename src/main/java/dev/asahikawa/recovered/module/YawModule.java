package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.Event062;
import dev.asahikawa.recovered.other.Type014;
import net.minecraft.client.network.ClientPlayerEntity;

public class YawModule extends ClientModule {
   public static YawModule INSTANCE;
   private final BooleanSetting yawLock = this.register(new BooleanSetting("YawLock", true)).method334("Locks the player's yaw.");
   private final BooleanSetting smart = this.register(new BooleanSetting("Smart", true)).method334("Locks player yaw to a cardinal axis.");
   private final NumberSetting yaw = this.register(new NumberSetting("Yaw", 0.0, -180.0, 180.0, 0.1, () -> {
      boolean flag;
      if (!this.smart.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   })).method334("Custom yaw angle used when Smart is disabled.");
   private final BooleanSetting pitchLock = this.register(new BooleanSetting("PitchLock", true)).method334("Locks the player's pitch.");
   private final NumberSetting pitch = this.register(new NumberSetting("Pitch", 0.0, -90.0, 90.0, 0.1)).method334("Custom pitch angle.");
   private final BooleanSetting lock = this.register(new BooleanSetting("Lock", true)).method334("Cancels manual look direction changes.");

   public YawModule() {
      super("Yaw", "Locks your yaw and pitch to fixed angles.", ClientModule.Category.Player);
      this.setLocalizedName("视角锁定");
      INSTANCE = this;
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (this.yawLock.getValue()) {
         ClientPlayerEntity clientplayerentity3 = mc.player;
         ClientPlayerEntity clientplayerentity2;
         float f;
         if (this.smart.getValue()) {
            ClientPlayerEntity clientplayerentity = clientplayerentity3;
            f = Math.round((mc.player.getYaw() + 1.0F) / 45.0F) * 45.0F;
            clientplayerentity2 = clientplayerentity;
         } else {
            ClientPlayerEntity clientplayerentity1 = clientplayerentity3;
            f = this.yaw.getFloat();
            clientplayerentity2 = clientplayerentity1;
         }

         clientplayerentity2.setYaw(f);
      }

      if (this.pitchLock.getValue()) {
         mc.player.setPitch(this.pitch.getFloat());
      }
   }

   @EventHandler
   public void method369(Event062 var1) {
      if (this.lock.getValue()) {
         var1.cancel();
      }
   }
}
