package dev.asahikawa.asm.mixins;

import dev.asahikawa.asm.accessors.IPostProcessShader;
import dev.asahikawa.recovered.other.Interface044;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.PostEffectPass;
import net.minecraft.client.gl.PostEffectProcessor;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PostEffectProcessor.class)
public class MixinShaderEffect implements Interface044 {
   @Unique
   private final Map<String, Framebuffer> frogClient$ownedTargets = new HashMap<>();
   @Shadow
   @Final
   private Map<String, Framebuffer> targetsByName;
   @Shadow
   @Final
   private List<PostEffectPass> passes;

   @Override
   public void frogClient$addHook(String var1, Framebuffer var2) {
      if (var2 != null && this.targetsByName != null) {
         Framebuffer framebuffer = this.targetsByName.get(var1);
         if (framebuffer != null && framebuffer != var2) {
            for (PostEffectPass posteffectpass : this.passes) {
               if (posteffectpass.input == framebuffer) {
                  ((IPostProcessShader)posteffectpass).setInput(var2);
               }

               if (posteffectpass.output == framebuffer) {
                  ((IPostProcessShader)posteffectpass).setOutput(var2);
               }
            }

            this.frogClient$ownedTargets.putIfAbsent(var1, framebuffer);
            this.targetsByName.put(var1, var2);
         }
      }
   }

   @Inject(method = "close", at = @At("HEAD"))
   void deleteFakeBuffersHook(CallbackInfo var1) {
      this.targetsByName.putAll(this.frogClient$ownedTargets);
      this.frogClient$ownedTargets.clear();
   }
}
