package dev.asahikawa.recovered;

import net.minecraft.util.Identifier;
import org.ladysnake.satin.api.managed.ManagedShaderEffect;
import org.ladysnake.satin.api.managed.ShaderEffectManager;

public class BlurManager implements ClientAccess {
   public static final ManagedShaderEffect Sc4DTU = ShaderEffectManager.getInstance().manage(Identifier.of("shaders/post/blurarea.json"));

   public void method864(float var1, float var2, float var3, float var4, float var5) {
      this.method865(var1, var2, var3, var4, var5, 0.0F);
   }

   public void method865(float var1, float var2, float var3, float var4, float var5, float var6) {
      this.method866(var1, var2, var3, var4, var5, var6, 0.0F);
   }

   public void method866(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      float f = (float)mc.getWindow().getScaleFactor() / 2.0F;
      Sc4DTU.setUniformValue("Radius", var1);
      Sc4DTU.setUniformValue("BlurType", var6);
      Sc4DTU.setUniformValue("BlurXY", var2 * f, mc.getWindow().getHeight() / 2.0F - (var3 + var5) * f);
      Sc4DTU.setUniformValue("BlurCoord", var4 * f, var5 * f);
      Sc4DTU.setUniformValue("Feather", Math.max(var7, 0.0F) * f);
      Sc4DTU.render(mc.getRenderTickCounter().getTickDelta(true));
   }
}
