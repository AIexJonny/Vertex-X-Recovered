package dev.asahikawa.asm.mixins;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.module.NoRenderModule;
import dev.asahikawa.recovered.module.ShaderModule;
import dev.asahikawa.recovered.module.VelocityModule;
import dev.asahikawa.recovered.other.Event062;
import dev.asahikawa.recovered.other.SprintEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(Entity.class)
public abstract class MixinEntity {
   @Shadow
   private static final int SPRINTING_FLAG_INDEX = 3;

   @Inject(method = "changeLookDirection", at = @At("HEAD"), cancellable = true)
   private void hookChangeLookDirection(double var1, double var3, CallbackInfo var5) {
      if (Entity.class.cast(this) == ClientAccess.mc.player) {
         Event062 event062 = Event062.method1476(Entity.class.cast(this), var1, var3);
         Frog.EVENT_BUS.post(event062);
         if (event062.isCancelled()) {
            var5.cancel();
         }
      }
   }

   @Inject(at = @At("HEAD"), method = "isInvisibleTo(Lnet/minecraft/entity/player/PlayerEntity;)Z", cancellable = true)
   private void onIsInvisibleCheck(PlayerEntity var1, CallbackInfoReturnable<Boolean> var2) {
      if (NoRenderModule.INSTANCE.isEnabled() && NoRenderModule.INSTANCE.invisible.getValue()) {
         var2.setReturnValue(false);
      }
   }

   @Inject(method = "isGlowing", at = @At("HEAD"), cancellable = true)
   void isGlowingHook(CallbackInfoReturnable<Boolean> var1) {
      if (ShaderModule.INSTANCE.isEnabled()) {
         var1.setReturnValue(ShaderModule.INSTANCE.method950(Entity.class.cast(this)));
      }
   }

   @ModifyArgs(method = "pushAwayFrom", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;addVelocity(DDD)V"))
   private void pushAwayFromHook(Args var1) {
      if (Entity.class.cast(this) == MinecraftClient.getInstance().player
         && VelocityModule.INSTANCE.isEnabled()
         && VelocityModule.INSTANCE.noEntityPush.getValue()) {
         var1.set(0, 0.0);
         var1.set(1, 0.0);
         var1.set(2, 0.0);
      }
   }

   @Inject(method = "isOnFire", at = @At("HEAD"), cancellable = true)
   void isOnFireHook(CallbackInfoReturnable<Boolean> var1) {
      if (NoRenderModule.INSTANCE.isEnabled() && NoRenderModule.INSTANCE.entityFire.getValue()) {
         var1.setReturnValue(false);
      }
   }

   @Inject(method = "setSprinting", at = @At("HEAD"), cancellable = true)
   public void setSprintingHook(boolean var1, CallbackInfo var2) {
      if (Entity.class.cast(this) == MinecraftClient.getInstance().player) {
         SprintEvent sprintevent = SprintEvent.method634();
         Frog.EVENT_BUS.post(sprintevent);
         if (sprintevent.isCancelled()) {
            var2.cancel();
            var1 = sprintevent.method635();
            this.setFlag(3, var1);
         }
      }
   }

   @Shadow
   protected void setFlag(int var1, boolean var2) {
   }
}
