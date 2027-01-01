package dev.asahikawa.asm.mixins;

import dev.asahikawa.recovered.module.VelocityModule;
import java.util.Iterator;
import net.minecraft.fluid.FlowableFluid;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(FlowableFluid.class)
public class MixinFlowableFluid {
   @Redirect(method = "getVelocity", at = @At(value = "INVOKE", target = "Ljava/util/Iterator;hasNext()Z", ordinal = 0), require = 0)
   private boolean getVelocity_hasNext(Iterator<Direction> var1) {
      return VelocityModule.INSTANCE.isEnabled() && VelocityModule.INSTANCE.noWaterPush.getValue() ? false : var1.hasNext();
   }
}
