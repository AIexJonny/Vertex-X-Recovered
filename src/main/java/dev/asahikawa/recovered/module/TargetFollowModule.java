package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.RotationManager;
import dev.asahikawa.recovered.other.KeyboardInputEvent;
import dev.asahikawa.recovered.other.TravelEvent;
import dev.asahikawa.recovered.other.Type020;
import dev.asahikawa.recovered.other.Type053;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class TargetFollowModule extends ClientModule {
   private final NumberSetting range = this.register(new NumberSetting("Range", 50.0, 1.0, 100.0, 1.0));
   private float field_8V7o;
   private float field_4D9X578D;
   private boolean No977q;

   public TargetFollowModule() {
      super("TargetFollow", ClientModule.Category.Movement);
      this.setLocalizedName("跟随目标");
   }

   @EventHandler(priority = -9999)
   public void method1266(Type053 var1) {
      if (!isClientUnavailable() && this.isEnabled()) {
         PlayerEntity playerentity = this.method1588(this.range.getValue());
         if (playerentity == null) {
            this.No977q = false;
         } else {
            Vec3d vec3d = Type020.method490(mc.player.getEyePos(), playerentity.getBoundingBox());
            float[] afloat = RotationManager.method1573(vec3d);
            var1.method398(afloat[0]);
            var1.method399(afloat[1]);
            this.field_8V7o = afloat[0];
            this.field_4D9X578D = afloat[1];
            this.No977q = true;
         }
      } else {
         this.No977q = false;
      }
   }

   @EventHandler
   public void onTravel(TravelEvent var1) {
      if (this.isEnabled() && this.No977q && mc.player != null) {
         if (var1.method181()) {
            mc.player.setYaw(this.field_8V7o);
            mc.player.setPitch(this.field_4D9X578D);
         }
      }
   }

   @EventHandler
   public void onKeyboardInput(KeyboardInputEvent var1) {
      if (this.isEnabled() && this.No977q && mc.player != null) {
         float f = mc.player.input.movementForward;
         float f1 = mc.player.input.movementSideways;
         float f2 = (mc.player.getYaw() - this.field_8V7o) * (float) (Math.PI / 180.0);
         float f3 = MathHelper.cos(f2);
         float f4 = MathHelper.sin(f2);
         mc.player.input.movementSideways = Math.round(f1 * f3 - f * f4);
         mc.player.input.movementForward = Math.round(f * f3 + f1 * f4);
      }
   }

   private PlayerEntity method1588(double var1) {
      PlayerEntity playerentity = null;
      double d0 = var1;

      for (Entity entity : Frog.THREAD.field_6Z6H61) {
         if (entity instanceof PlayerEntity playerentity1
            && entity != mc.player
            && !Frog.FRIEND.method1584(playerentity1.getName().getString())
            && mc.player.distanceTo(entity) <= var1) {
            if (playerentity == null) {
               playerentity = playerentity1;
               d0 = mc.player.distanceTo(entity);
            } else if (mc.player.distanceTo(entity) < d0) {
               playerentity = playerentity1;
               d0 = mc.player.distanceTo(entity);
            }
         }
      }

      return playerentity;
   }
}
