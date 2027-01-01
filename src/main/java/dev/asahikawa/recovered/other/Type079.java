package dev.asahikawa.recovered.other;

import com.mojang.authlib.GameProfile;
import dev.asahikawa.asm.accessors.ILivingEntity;
import dev.asahikawa.recovered.ClientAccess;
import java.util.ArrayList;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;

public class Type079 extends PlayerEntity {
   private final boolean field_554w6;

   public Type079(PlayerEntity var1) {
      this(var1, false, 0.0, 0, 0, false, false, false, false);
   }

   public Type079(PlayerEntity var1, boolean var2) {
      super(ClientAccess.mc.world, var1.getBlockPos(), var1.getYaw(), new GameProfile(var1.getGameProfile().getId(), var1.getGameProfile().getName()));
      this.copyPositionAndRotation(var1);
      this.prevX = var1.prevX;
      this.prevZ = var1.prevZ;
      this.prevY = var1.prevY;
      this.bodyYaw = var1.bodyYaw;
      this.headYaw = var1.headYaw;
      this.handSwingProgress = var1.handSwingProgress;
      this.handSwingTicks = var1.handSwingTicks;
      this.limbAnimator.setSpeed(var1.limbAnimator.getSpeed());
      this.limbAnimator.pos = var1.limbAnimator.getPos();
      ((ILivingEntity)this).setLeaningPitch(((ILivingEntity)var1).getLeaningPitch());
      ((ILivingEntity)this).setLastLeaningPitch(((ILivingEntity)var1).getLeaningPitch());
      this.touchingWater = var1.isTouchingWater();
      this.setSneaking(var1.isSneaking());
      this.setPose(var1.getPose());
      this.setFlag(7, var1.isFallFlying());
      this.field_554w6 = var1.isOnGround();
      this.setOnGround(this.field_554w6);
      this.setVelocity(var1.getVelocity());
      this.getInventory().clone(var1.getInventory());
      if (var2) {
         for (StatusEffectInstance statuseffectinstance : new ArrayList<>(var1.getStatusEffects())) {
            this.addStatusEffect(statuseffectinstance);
         }
      }

      this.setAbsorptionAmountUnclamped(var1.getAbsorptionAmount());
      this.setHealth(var1.getHealth());
      this.setBoundingBox(var1.getBoundingBox());
   }

   public Type079(PlayerEntity var1, boolean var2, double var3, int var5, int var6, boolean var7, boolean var8, boolean var9, boolean var10) {
      this(var1, var2);
      if (var5 > 0) {
         this.setPosition(Type007.method167(var1, var3, var5, var6, var7, var8, var9, var10));
      }
   }

   public boolean isOnGround() {
      return this.field_554w6;
   }

   public boolean isSpectator() {
      return false;
   }

   public boolean isCreative() {
      return false;
   }
}
