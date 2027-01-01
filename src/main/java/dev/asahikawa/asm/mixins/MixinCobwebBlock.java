package dev.asahikawa.asm.mixins;

import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.module.FastWebModule;
import dev.asahikawa.recovered.module.SyncBlockSpeedModule;
import net.minecraft.block.BlockState;
import net.minecraft.block.CobwebBlock;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CobwebBlock.class)
public class MixinCobwebBlock {
   @Inject(at = @At("HEAD"), method = "onEntityCollision", cancellable = true)
   private void onGetVelocityMultiplier(BlockState var1, World var2, BlockPos var3, Entity var4, CallbackInfo var5) {
      if (SyncBlockSpeedModule.INSTANCE.isEnabled() && var4 == ClientAccess.mc.player) {
         var5.cancel();
         var4.onLanding();
         if (SyncBlockSpeedModule.INSTANCE.mode.is(SyncBlockSpeedModule.Mode.Custom)) {
            var4.slowMovement(var1, new Vec3d(1.0, SyncBlockSpeedModule.INSTANCE.ySpeed.getValue() / 100.0, 1.0));
         }
      } else {
         if (FastWebModule.INSTANCE.isEnabled() && (ClientAccess.mc.options.sneakKey.isPressed() || !FastWebModule.INSTANCE.onlySneak.getValue())) {
            if (FastWebModule.INSTANCE.mode.is(FastWebModule.Mode.Ignore)) {
               var5.cancel();
               var4.onLanding();
            } else if (FastWebModule.INSTANCE.mode.is(FastWebModule.Mode.Custom)) {
               var5.cancel();
               var4.slowMovement(
                  var1,
                  new Vec3d(
                     FastWebModule.INSTANCE.xZSpeed.getValue() / 100.0,
                     FastWebModule.INSTANCE.ySpeed.getValue() / 100.0,
                     FastWebModule.INSTANCE.xZSpeed.getValue() / 100.0
                  )
               );
            }
         }
      }
   }
}
