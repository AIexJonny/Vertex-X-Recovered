package dev.asahikawa.asm.mixins;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.module.InteractTweaksModule;
import dev.asahikawa.recovered.other.AttackBlockEvent;
import dev.asahikawa.recovered.other.AttackEntityEvent;
import dev.asahikawa.recovered.other.InteractBlockEvent;
import dev.asahikawa.recovered.other.InteractItemEvent;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public class MixinClientPlayerInteractionManager {
   @Shadow
   private ItemStack selectedStack;

   @ModifyVariable(method = "isCurrentlyBreaking", at = @At("STORE"))
   private ItemStack stack(ItemStack var1) {
      return InteractTweaksModule.INSTANCE.method347() ? this.selectedStack : var1;
   }

   @ModifyConstant(method = "updateBlockBreakingProgress", constant = @Constant(intValue = 5))
   private int MiningCooldownFix(int var1) {
      return InteractTweaksModule.INSTANCE.method348() ? 0 : var1;
   }

   @Inject(method = "interactItem", at = @At("HEAD"), cancellable = true)
   private void hookInteractItem(PlayerEntity var1, Hand var2, CallbackInfoReturnable<ActionResult> var3) {
      InteractItemEvent interactitemevent = InteractItemEvent.method434(var2);
      Frog.EVENT_BUS.post(interactitemevent);
      if (interactitemevent.isCancelled()) {
         var3.setReturnValue(ActionResult.PASS);
      }
   }

   @Inject(method = "interactItem", at = @At("RETURN"))
   private void hookInteractItemReturn(PlayerEntity var1, Hand var2, CallbackInfoReturnable<ActionResult> var3) {
      Frog.EVENT_BUS.post(InteractItemEvent.method435(var2));
   }

   @Inject(method = "interactBlock", at = @At("HEAD"), cancellable = true)
   private void hookInteractBlock(ClientPlayerEntity var1, Hand var2, BlockHitResult var3, CallbackInfoReturnable<ActionResult> var4) {
      InteractBlockEvent interactblockevent = InteractBlockEvent.method352(var2);
      Frog.EVENT_BUS.post(interactblockevent);
      if (interactblockevent.isCancelled()) {
         var4.setReturnValue(ActionResult.PASS);
      }
   }

   @Inject(method = "interactBlock", at = @At("RETURN"))
   private void hookInteractBlockReturn(ClientPlayerEntity var1, Hand var2, BlockHitResult var3, CallbackInfoReturnable<ActionResult> var4) {
      Frog.EVENT_BUS.post(InteractBlockEvent.method353(var2));
   }

   @Inject(method = "cancelBlockBreaking", at = @At("HEAD"), cancellable = true)
   private void hookCancelBlockBreaking(CallbackInfo var1) {
      if (InteractTweaksModule.INSTANCE.method346()) {
         var1.cancel();
      }
   }

   @Inject(method = "attackBlock", at = @At("HEAD"), cancellable = true)
   private void onAttackBlock(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      AttackBlockEvent attackblockevent = AttackBlockEvent.method164(var1, var2);
      Frog.EVENT_BUS.post(attackblockevent);
      if (attackblockevent.isCancelled()) {
         var3.setReturnValue(false);
      }
   }

   @Inject(method = "attackEntity", at = @At("HEAD"))
   private void onAttackEntity(PlayerEntity var1, Entity var2, CallbackInfo var3) {
      Frog.EVENT_BUS.post(new AttackEntityEvent(var1, var2));
   }
}
