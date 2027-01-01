package dev.asahikawa.asm.mixins;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.module.AntiEffectsModule;
import dev.asahikawa.recovered.module.ElytraFlyModule;
import dev.asahikawa.recovered.module.NoSlowModule;
import dev.asahikawa.recovered.module.VelocityModule;
import dev.asahikawa.recovered.module.ViewModelModule;
import dev.asahikawa.recovered.other.EntityLerpEvent;
import dev.asahikawa.recovered.other.SprintEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.entity.attribute.AttributeContainer;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class MixinLivingEntity extends Entity {
   @Final
   @Shadow
   private static EntityAttributeModifier SPRINTING_SPEED_BOOST;
   @Unique
   private boolean previousElytra = false;
   @Unique
   private long lastLerp = 0L;

   public MixinLivingEntity(EntityType<?> var1, World var2) {
      super(var1, var2);
   }

   @Shadow
   @Nullable
   public EntityAttributeInstance getAttributeInstance(RegistryEntry<EntityAttribute> var1) {
      return this.getAttributes().getCustomInstance(var1);
   }

   @Shadow
   public AttributeContainer getAttributes() {
      return null;
   }

   @Shadow
   public abstract void remove(RemovalReason var1);

   @Inject(method = "getHandSwingDuration", at = @At("HEAD"), cancellable = true)
   private void getArmSwingAnimationEnd(CallbackInfoReturnable<Integer> var1) {
      if (ViewModelModule.INSTANCE.isEnabled() && ViewModelModule.INSTANCE.swingSpeed.getValue()) {
         var1.setReturnValue(ViewModelModule.INSTANCE.value.getInt());
      }
   }

   @Inject(method = "isFallFlying", at = @At("TAIL"), cancellable = true)
   public void recastOnLand(CallbackInfoReturnable<Boolean> var1) {
      boolean flag = (Boolean)var1.getReturnValue();
      if (this.previousElytra && !flag && ElytraFlyModule.INSTANCE.isEnabled() && ElytraFlyModule.INSTANCE.mode.is(ElytraFlyModule.Mode.Bounce)) {
         var1.setReturnValue(ElytraFlyModule.method1667(MinecraftClient.getInstance().player));
      }

      this.previousElytra = flag;
   }

   @Redirect(
      method = "travel",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;hasStatusEffect(Lnet/minecraft/registry/entry/RegistryEntry;)Z"),
      require = 0
   )
   private boolean travelEffectHook(LivingEntity var1, RegistryEntry<StatusEffect> var2) {
      if (AntiEffectsModule.INSTANCE.isEnabled()) {
         if (var2 == StatusEffects.SLOW_FALLING && AntiEffectsModule.INSTANCE.slowFalling.getValue()) {
            return false;
         }

         if (var2 == StatusEffects.LEVITATION && AntiEffectsModule.INSTANCE.levitation.getValue()) {
            return false;
         }
      }

      return var1.hasStatusEffect(var2);
   }

   @Redirect(method = "applyMovementInput", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;isClimbing()Z"), require = 0)
   public boolean climbingHook(LivingEntity var1) {
      return VelocityModule.INSTANCE.isEnabled()
            && VelocityModule.INSTANCE.noClimb.getValue()
            && LivingEntity.class.cast(this) == MinecraftClient.getInstance().player
         ? false
         : var1.isClimbing();
   }

   @Redirect(method = "applyClimbingSpeed", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;isClimbing()Z"), require = 0)
   public boolean climbingHook2(LivingEntity var1) {
      return NoSlowModule.INSTANCE.method1737() && LivingEntity.class.cast(this) == MinecraftClient.getInstance().player ? false : var1.isClimbing();
   }

   @Inject(method = "updateTrackedPositionAndAngles", at = @At("HEAD"))
   private void lerpToHook(double var1, double var3, double var5, float var7, float var8, int var9, CallbackInfo var10) {
      Frog.EVENT_BUS.post(EntityLerpEvent.method641(LivingEntity.class.cast(this), var1, var3, var5, var7, var8, this.lastLerp));
      this.lastLerp = System.currentTimeMillis();
   }

   @Inject(method = "setSprinting", at = @At("HEAD"), cancellable = true)
   public void setSprintingHook(boolean var1, CallbackInfo var2) {
      if (LivingEntity.class.cast(this) == MinecraftClient.getInstance().player) {
         SprintEvent sprintevent = SprintEvent.method634();
         Frog.EVENT_BUS.post(sprintevent);
         if (sprintevent.isCancelled()) {
            var2.cancel();
            var1 = sprintevent.method635();
            super.setSprinting(var1);
            EntityAttributeInstance entityattributeinstance = this.getAttributeInstance(EntityAttributes.GENERIC_MOVEMENT_SPEED);
            entityattributeinstance.removeModifier(SPRINTING_SPEED_BOOST.id());
            if (var1) {
               entityattributeinstance.addTemporaryModifier(SPRINTING_SPEED_BOOST);
            }
         }
      }
   }
}
