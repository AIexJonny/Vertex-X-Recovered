package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PathingHelper;
import dev.asahikawa.recovered.RotationManager;
import dev.asahikawa.recovered.other.KeyboardInputEvent;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type020;
import dev.asahikawa.recovered.other.Type053;
import dev.asahikawa.recovered.other.Type071;
import net.minecraft.client.util.math.MatrixStack;

public class FreecamModule extends ClientModule {
   public static FreecamModule INSTANCE;
   private final NumberSetting hSpeed = this.register(new NumberSetting("HSpeed", 1.0, 0.0, 3.0));
   private final NumberSetting vSpeed = this.register(new NumberSetting("VSpeed", 0.42, 0.0, 3.0));
   private final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", true));
   private float Q9lfQsT59;
   private float sP7ns;
   private float field_2qdL;
   private float xZewvVGt9;
   private double Fol3HQb30;
   private double field_5743O7k81;
   private double R5FZIENQ;
   private double QbZ42;
   private double bK2r526H;
   private double hk5N;
   private float HVlO;
   private float w4IY56;

   public FreecamModule() {
      super("Freecam", ClientModule.Category.Player);
      this.setLocalizedName("自由相机");
      INSTANCE = this;
   }

   @Override
   public void onEnable() {
      if (isClientUnavailable()) {
         this.disable();
      } else {
         this.HVlO = this.wiNR();
         this.w4IY56 = this.method6();
         this.sP7ns = this.method6();
         this.Q9lfQsT59 = this.wiNR();
         this.xZewvVGt9 = this.sP7ns;
         this.field_2qdL = this.Q9lfQsT59;
         this.Fol3HQb30 = mc.player.getX();
         this.field_5743O7k81 = mc.player.getY() + mc.player.getEyeHeight(mc.player.getPose());
         this.R5FZIENQ = mc.player.getZ();
         this.QbZ42 = this.Fol3HQb30;
         this.bK2r526H = this.field_5743O7k81;
         this.hk5N = this.R5FZIENQ;
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (this.rotate.getValue() && mc.crosshairTarget != null && mc.crosshairTarget.getPos() != null) {
         float[] afloat = RotationManager.method1573(mc.crosshairTarget.getPos());
         this.HVlO = afloat[0];
         this.w4IY56 = afloat[1];
      }

      if (PathingHelper.method293()) {
         double[] adouble = Type071.method1550(this.hSpeed.getValue());
         this.QbZ42 = this.Fol3HQb30;
         this.bK2r526H = this.field_5743O7k81;
         this.hk5N = this.R5FZIENQ;
         this.Fol3HQb30 = this.Fol3HQb30 + adouble[0];
         this.R5FZIENQ = this.R5FZIENQ + adouble[1];
         if (mc.options.jumpKey.isPressed()) {
            this.field_5743O7k81 = this.field_5743O7k81 + this.vSpeed.getValue();
         }

         if (mc.options.sneakKey.isPressed()) {
            this.field_5743O7k81 = this.field_5743O7k81 - this.vSpeed.getValue();
         }
      }
   }

   @EventHandler(priority = 200)
   public void method359(Type053 var1) {
      if (!PathingHelper.method293()) {
         if (!var1.method1268()) {
            var1.method1270(this.HVlO);
            var1.method1271(this.w4IY56);
         }
      }
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      this.field_2qdL = this.Q9lfQsT59;
      this.xZewvVGt9 = this.sP7ns;
      this.Q9lfQsT59 = this.wiNR();
      this.sP7ns = this.method6();
   }

   private float wiNR() {
      return mc.player.getYaw();
   }

   private float method6() {
      return mc.player.getPitch();
   }

   @EventHandler
   public void onKeyboardInput(KeyboardInputEvent var1) {
      if (mc.player != null) {
         double[] adouble = Type071.method1550(this.hSpeed.getValue());
         this.QbZ42 = this.Fol3HQb30;
         this.bK2r526H = this.field_5743O7k81;
         this.hk5N = this.R5FZIENQ;
         this.Fol3HQb30 = this.Fol3HQb30 + adouble[0];
         this.R5FZIENQ = this.R5FZIENQ + adouble[1];
         if (mc.options.jumpKey.isPressed()) {
            this.field_5743O7k81 = this.field_5743O7k81 + this.vSpeed.getValue();
         }

         if (mc.options.sneakKey.isPressed()) {
            this.field_5743O7k81 = this.field_5743O7k81 - this.vSpeed.getValue();
         }

         mc.player.input.movementForward = 0.0F;
         mc.player.input.movementSideways = 0.0F;
         mc.player.input.jumping = false;
         mc.player.input.sneaking = false;
      }
   }

   public float ZeiID() {
      return Type020.method483(this.field_2qdL, this.Q9lfQsT59, mc.getRenderTickCounter().getTickDelta(true));
   }

   public float LAxlce6() {
      return Type020.method483(this.xZewvVGt9, this.sP7ns, mc.getRenderTickCounter().getTickDelta(true));
   }

   public double method312() {
      return Type020.method482(this.QbZ42, this.Fol3HQb30, mc.getRenderTickCounter().getTickDelta(true));
   }

   public double cameraY() {
      return Type020.method482(this.bK2r526H, this.field_5743O7k81, mc.getRenderTickCounter().getTickDelta(true));
   }

   public double cameraZ() {
      return Type020.method482(this.hk5N, this.R5FZIENQ, mc.getRenderTickCounter().getTickDelta(true));
   }
}
