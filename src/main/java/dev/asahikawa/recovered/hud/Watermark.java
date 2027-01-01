package dev.asahikawa.recovered.hud;

import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.HudModule;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.StringSetting;
import dev.asahikawa.recovered.module.HUDModule;
import dev.asahikawa.recovered.other.Type031;
import java.awt.Color;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;

public class Watermark extends HudModule {
   public static Watermark INSTANCE;
   public final StringSetting title = this.register(new StringSetting("Title", "%hackname% %version%"));
   public final ColorSetting gradient = this.register(new ColorSetting("Gradient", new Color(255, 255, 255, 255)).method207(true));
   public final NumberSetting offset = this.register(new NumberSetting("Offset", 1.0, 0.0, 100.0, -1.0));

   public Watermark() {
      super("Watermark", "Client watermark.", HUDModule.Element.Watermark, true);
      INSTANCE = this;
   }

   @Override
   public void renderHud(DrawContext var1) {
      HUDModule hudmodule = HUDModule.INSTANCE;
      float f = this.method79();
      String s = this.title.getValue().replaceAll("%version%", "0.0.1").replaceAll("%hackname%", "Vertex-X");
      float f1 = hudmodule.method1039(s) * f;
      float f2 = hudmodule.method385() * f;
      float f3 = this.method1840(this.offset.getFloat());
      float f4 = this.method1841(this.offset.getFloat());
      f3 = Math.max(0.0F, Math.min(f3, Math.max(0.0F, mc.getWindow().getScaledWidth() - f1)));
      f4 = Math.max(0.0F, Math.min(f4, Math.max(0.0F, mc.getWindow().getScaledHeight() - f2)));
      MatrixStack matrixstack = var1.getMatrices();
      matrixstack.push();
      matrixstack.scale(f, f, 1.0F);
      if (this.gradient.g55D5fC) {
         Type031.method689(
            var1,
            s,
            f3 / f,
            f4 / f,
            hudmodule.color.getValue(),
            this.gradient.getValue(),
            hudmodule.method1364(),
            hudmodule.method1365(),
            hudmodule.font.getValue(),
            hudmodule.shadow.getValue()
         );
      } else {
         Type031.method687(var1, s, f3 / f, f4 / f, hudmodule.color.getValue().getRGB(), hudmodule.font.getValue(), hudmodule.shadow.getValue());
      }

      matrixstack.pop();
      this.method1837(f3, f4, f1, f2);
   }
}
