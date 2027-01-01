package dev.asahikawa.asm.mixins;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.other.Event086;
import dev.asahikawa.recovered.other.FireworkTickEvent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FireworkRocketEntity.class)
public class MixinFireworkRocketEntity implements ClientAccess {
   @Shadow
   private int life;

   @Inject(
      method = "tick",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/projectile/FireworkRocketEntity;updateRotation()V", shift = Shift.AFTER),
      cancellable = true
   )
   private void hookTickPre(CallbackInfo var1) {
      FireworkRocketEntity fireworkrocketentity = FireworkRocketEntity.class.cast(this);
      FireworkTickEvent fireworktickevent = FireworkTickEvent.method1817(fireworkrocketentity);
      Frog.EVENT_BUS.post(fireworktickevent);
      if (fireworktickevent.isCancelled()) {
         var1.cancel();
         if (this.life == 0 && !fireworkrocketentity.isSilent()) {
            mc.world
               .playSound(
                  null,
                  fireworkrocketentity.getX(),
                  fireworkrocketentity.getY(),
                  fireworkrocketentity.getZ(),
                  SoundEvents.ENTITY_FIREWORK_ROCKET_LAUNCH,
                  SoundCategory.AMBIENT,
                  3.0F,
                  1.0F
               );
         }

         this.life++;
         if (mc.world.isClient) {
            mc.world
               .addParticle(
                  ParticleTypes.FIREWORK,
                  fireworkrocketentity.getX(),
                  fireworkrocketentity.getY(),
                  fireworkrocketentity.getZ(),
                  mc.world.random.nextGaussian() * 0.05,
                  -fireworkrocketentity.getVelocity().y * 0.5,
                  mc.world.random.nextGaussian() * 0.05
               );
         }
      }
   }

   @Redirect(
      method = "tick",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getRotationVector()Lnet/minecraft/util/math/Vec3d;"),
      require = 0
   )
   public Vec3d hook(LivingEntity var1) {
      Event086 event086 = Event086.method1819(var1, var1.getYaw(), var1.getPitch());
      Frog.EVENT_BUS.post(event086);
      return event086.isCancelled() ? event086.method1820() : var1.getRotationVector();
   }
}
