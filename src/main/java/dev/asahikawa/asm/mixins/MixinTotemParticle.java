package dev.asahikawa.asm.mixins;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.other.TotemParticleEvent;
import java.awt.Color;
import net.minecraft.client.particle.SpriteProvider;
import net.minecraft.client.particle.TotemParticle;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TotemParticle.class)
public abstract class MixinTotemParticle extends MixinParticle {
   @Inject(method = "<init>", at = @At("TAIL"))
   private void hookInit(
      ClientWorld var1, double var2, double var4, double var6, double var8, double var10, double var12, SpriteProvider var14, CallbackInfo var15
   ) {
      TotemParticleEvent totemparticleevent = TotemParticleEvent.method1371(var8, var10, var12);
      Frog.EVENT_BUS.post(totemparticleevent);
      if (totemparticleevent.isCancelled()) {
         this.velocityX = totemparticleevent.b6I9vEC5;
         this.velocityY = totemparticleevent.wcgqoe;
         this.velocityZ = totemparticleevent.gC1n0DVa;
         Color color = totemparticleevent.Ywr43RBC;
         if (color != null) {
            this.setColor(color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F);
            this.setAlpha(color.getAlpha() / 255.0F);
         }
      }
   }
}
