package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.Easing;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.FadeAnimation;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.util.math.MatrixStack;

public class CameraClipModule extends ClientModule {
   public static CameraClipModule INSTANCE;
   public final NumberSetting distance = this.register(new NumberSetting("Distance", 4.0, 1.0, 20.0));
   public final NumberSetting animationTime = this.register(new NumberSetting("AnimationTime", 200, 0, 1000));
   private final EnumSetting<Easing> ease = this.register(new EnumSetting<>("Ease", Easing.CubicInOut));
   final FadeAnimation GSG4u603 = new FadeAnimation(300L);
   private final BooleanSetting noFront = this.register(new BooleanSetting("NoFront", false));
   boolean LM7p37gC = false;

   public CameraClipModule() {
      super("CameraClip", ClientModule.Category.Render);
      this.setLocalizedName("摄像机穿墙");
      INSTANCE = this;
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      if (mc.options.getPerspective() == Perspective.THIRD_PERSON_FRONT && this.noFront.getValue()) {
         mc.options.setPerspective(Perspective.FIRST_PERSON);
      }

      this.GSG4u603.method1331(this.animationTime.getInt());
      if (mc.options.getPerspective() == Perspective.FIRST_PERSON) {
         if (!this.LM7p37gC) {
            this.LM7p37gC = true;
            this.GSG4u603.method313();
         }
      } else if (this.LM7p37gC) {
         this.LM7p37gC = false;
         this.GSG4u603.method313();
      }
   }

   public double A3b5mhqG() {
      double d1;
      if (mc.options.getPerspective() == Perspective.FIRST_PERSON) {
         d1 = 1.0 - this.GSG4u603.method1475(this.ease.getValue());
      } else {
         d1 = this.GSG4u603.method1475(this.ease.getValue());
      }

      double d0 = d1;
      return this.distance.getValue() * d0 - 1.0 + 1.0;
   }
}
