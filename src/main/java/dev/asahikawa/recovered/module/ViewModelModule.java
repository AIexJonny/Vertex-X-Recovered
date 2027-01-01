package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.HeldItemRenderEvent;
import net.minecraft.util.Hand;
import net.minecraft.util.math.RotationAxis;

public class ViewModelModule extends ClientModule {
   public static ViewModelModule INSTANCE;
   public final BooleanSetting mainhandSwap = this.register(new BooleanSetting("MainhandSwap", true));
   public final BooleanSetting offhandSwap = this.register(new BooleanSetting("OffhandSwap", true));
   public final NumberSetting scaleMainX = this.register(new NumberSetting("ScaleMainX", 1.0, 0.1F, 5.0, 0.01));
   public final NumberSetting scaleMainY = this.register(new NumberSetting("ScaleMainY", 1.0, 0.1F, 5.0, 0.01));
   public final NumberSetting scaleMainZ = this.register(new NumberSetting("ScaleMainZ", 1.0, 0.1F, 5.0, 0.01));
   public final NumberSetting positionMainX = this.register(new NumberSetting("PositionMainX", 0.0, -3.0, 3.0, 0.01));
   public final NumberSetting positionMainY = this.register(new NumberSetting("PositionMainY", 0.0, -3.0, 3.0, 0.01));
   public final NumberSetting positionMainZ = this.register(new NumberSetting("PositionMainZ", 0.0, -3.0, 3.0, 0.01));
   public final NumberSetting rotationMainX = this.register(new NumberSetting("RotationMainX", 0.0, -180.0, 180.0, 0.01));
   public final NumberSetting rotationMainY = this.register(new NumberSetting("RotationMainY", 0.0, -180.0, 180.0, 0.01));
   public final NumberSetting rotationMainZ = this.register(new NumberSetting("RotationMainZ", 0.0, -180.0, 180.0, 0.01));
   public final NumberSetting scaleOffX = this.register(new NumberSetting("ScaleOffX", 1.0, 0.1F, 5.0, 0.01));
   public final NumberSetting scaleOffY = this.register(new NumberSetting("ScaleOffY", 1.0, 0.1F, 5.0, 0.01));
   public final NumberSetting scaleOffZ = this.register(new NumberSetting("ScaleOffZ", 1.0, 0.1F, 5.0, 0.01));
   public final NumberSetting positionOffX = this.register(new NumberSetting("PositionOffX", 0.0, -3.0, 3.0, 0.01));
   public final NumberSetting positionOffY = this.register(new NumberSetting("PositionOffY", 0.0, -3.0, 3.0, 0.01));
   public final NumberSetting positionOffZ = this.register(new NumberSetting("PositionOffZ", 0.0, -3.0, 3.0, 0.01));
   public final NumberSetting rotationOffX = this.register(new NumberSetting("RotationOffX", 0.0, -180.0, 180.0, 0.01));
   public final NumberSetting rotationOffY = this.register(new NumberSetting("RotationOffY", 0.0, -180.0, 180.0, 0.01));
   public final NumberSetting rotationOffZ = this.register(new NumberSetting("RotationOffZ", 0.0, -180.0, 180.0, 0.01));
   public final BooleanSetting swingSpeed = this.register(new BooleanSetting("SwingSpeed", true));
   public final NumberSetting value = this.register(new NumberSetting("Value", 6, 1, 50));

   public ViewModelModule() {
      super("ViewModel", ClientModule.Category.Render);
      this.setLocalizedName("手持模型");
      INSTANCE = this;
   }

   @EventHandler
   private void onRenderHeldItem(HeldItemRenderEvent var1) {
      if (var1.method1712() == Hand.MAIN_HAND) {
         var1.method1715().translate(this.positionMainX.getFloat(), this.positionMainY.getFloat(), this.positionMainZ.getFloat());
         var1.method1715().scale(this.scaleMainX.getFloat(), this.scaleMainY.getFloat(), this.scaleMainZ.getFloat());
         var1.method1715().multiply(RotationAxis.POSITIVE_X.rotationDegrees(this.rotationMainX.getFloat()));
         var1.method1715().multiply(RotationAxis.POSITIVE_Y.rotationDegrees(this.rotationMainY.getFloat()));
         var1.method1715().multiply(RotationAxis.POSITIVE_Z.rotationDegrees(this.rotationMainZ.getFloat()));
      } else {
         var1.method1715().translate(this.positionOffX.getFloat(), this.positionOffY.getFloat(), this.positionOffZ.getFloat());
         var1.method1715().scale(this.scaleOffX.getFloat(), this.scaleOffY.getFloat(), this.scaleOffZ.getFloat());
         var1.method1715().multiply(RotationAxis.POSITIVE_X.rotationDegrees(this.rotationOffX.getFloat()));
         var1.method1715().multiply(RotationAxis.POSITIVE_Y.rotationDegrees(this.rotationOffY.getFloat()));
         var1.method1715().multiply(RotationAxis.POSITIVE_Z.rotationDegrees(this.rotationOffZ.getFloat()));
      }
   }
}
