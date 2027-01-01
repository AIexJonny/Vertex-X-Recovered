package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.DrawUtil;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;

public class CrosshairModule extends ClientModule {
   public static CrosshairModule INSTANCE;
   public final NumberSetting length = this.register(new NumberSetting("Length", 1.4, 0.0, 20.0, 0.1));
   public final NumberSetting thickness = this.register(new NumberSetting("Thickness", 0.8, 0.0, 20.0, 0.1));
   public final NumberSetting interval = this.register(new NumberSetting("Interval", 1.0, 0.0, 20.0, 0.1));
   private final ColorSetting color = this.register(new ColorSetting("Color"));

   public CrosshairModule() {
      super("Crosshair", ClientModule.Category.Render);
      this.setLocalizedName("准星");
      INSTANCE = this;
   }

   public void lTCAr(DrawContext var1) {
      MatrixStack matrixstack = var1.getMatrices();
      float f = mc.getWindow().getScaledWidth() / 2.0F;
      float f1 = mc.getWindow().getScaledHeight() / 2.0F;
      DrawUtil.method551(
         matrixstack,
         f - this.thickness.getFloat() / 2.0F,
         f1 - this.length.getFloat() - this.interval.getFloat(),
         this.thickness.getFloat(),
         this.length.getFloat(),
         this.color.getValue()
      );
      DrawUtil.method551(
         matrixstack,
         f - this.thickness.getFloat() / 2.0F,
         f1 + this.interval.getFloat(),
         this.thickness.getFloat(),
         this.length.getFloat(),
         this.color.getValue()
      );
      DrawUtil.method551(
         matrixstack,
         f + this.interval.getFloat(),
         f1 - this.thickness.getFloat() / 2.0F,
         this.length.getFloat(),
         this.thickness.getFloat(),
         this.color.getValue()
      );
      DrawUtil.method551(
         matrixstack,
         f - this.interval.getFloat() - this.length.getFloat(),
         f1 - this.thickness.getFloat() / 2.0F,
         this.length.getFloat(),
         this.thickness.getFloat(),
         this.color.getValue()
      );
   }
}
