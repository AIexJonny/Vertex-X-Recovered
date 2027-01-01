package dev.asahikawa.recovered;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.Framebuffer;

public class ShaderManager$MyFramebuffer extends Framebuffer {
   public ShaderManager$MyFramebuffer(int var1, int var2) {
      super(false);
      RenderSystem.assertOnRenderThreadOrInit();
      this.resize(var1, var2, true);
      this.setClearColor(0.0F, 0.0F, 0.0F, 0.0F);
   }
}
