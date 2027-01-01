package dev.asahikawa.recovered.module;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.recovered.Animation;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.Easing;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.Type051;
import dev.asahikawa.recovered.other.Type069;
import dev.asahikawa.recovered.other.Type079;
import java.awt.Color;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;

public class PopChamsModule extends ClientModule {
   public static PopChamsModule INSTANCE;
   public final EnumSetting<Easing> ease = this.register(new EnumSetting<>("Ease", Easing.CubicInOut));
   private final ColorSetting fill = this.register(new ColorSetting("Fill", new Color(255, 255, 255, 100)).method207(true));
   private final ColorSetting line = this.register(new ColorSetting("Line", new Color(255, 255, 255, 100)).method207(true));
   private final BooleanSetting glow = this.register(new BooleanSetting("Glow", true)).method334("Burns the ghost model to white and adds an additive halo.");
   private final ColorSetting glowColor = this.register(new ColorSetting("GlowColor", new Color(255, 255, 255, 255), this.glow::getValue))
      .method207(true)
      .method334("Color of the glow.");
   private final NumberSetting glowRadius = this.register(new NumberSetting("GlowRadius", 1.0, 0.1, 3.0, 0.01, this.glow::getValue))
      .method334("How far the halo spreads past the model.");
   private final NumberSetting glowLayers = this.register(new NumberSetting("GlowLayers", 24, 1, 48, this.glow::getValue))
      .method334("More layers give a smoother halo. Each layer costs a single draw call.");
   private final NumberSetting glowAlpha = this.register(new NumberSetting("GlowAlpha", 0.9, 0.05, 2.0, 0.01, this.glow::getValue))
      .method334("Brightness of the glow. Values above 1 blow the model out faster.");
   final CopyOnWriteArrayList<PopChamsModule.Person> gAi4 = new CopyOnWriteArrayList<>();
   private final BooleanSetting alpha = this.register(new BooleanSetting("Alpha", true));
   private final BooleanSetting forceSneak = this.register(new BooleanSetting("ForceSneak", false));
   private final BooleanSetting noSelf = this.register(new BooleanSetting("NoSelf", true));
   private final BooleanSetting noLimb = this.register(new BooleanSetting("NoLimb", true));
   private final NumberSetting fadeTime = this.register(new NumberSetting("FadeTime", 300, 0, 1000));
   private final NumberSetting yOffset = this.register(new NumberSetting("YOffset", 0.0, -10.0, 10.0, 0.01));
   private final NumberSetting scale = this.register(new NumberSetting("Scale", 1.0, 0.0, 2.0, 0.01));
   private final NumberSetting yaw = this.register(new NumberSetting("Yaw", 0.0, 0.0, 720.0, 0.01));

   public PopChamsModule() {
      super("PopChams", ClientModule.Category.Render);
      this.setLocalizedName("爆图腾上色");
      INSTANCE = this;
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      RenderSystem.depthMask(false);
      this.gAi4.removeIf(var1x -> var1x.method662(var1));
      RenderSystem.depthMask(true);
   }

   @EventHandler
   private void method1536(Type069 var1) {
      if (!this.noSelf.getValue() || !var1.method1282().equals(mc.player)) {
         this.gAi4.add(new PopChamsModule.Person(new Type079(var1.method1282())));
      }
   }

   private class Person {
      public final Type051 field_74HoP9;
      final Animation field_12kYGD2;
      private double field_610pFa9;
      private double gyP7E84w0;
      private double R2t6;
      private double field_5Y1HQfQ8;

      public Person(PlayerEntity var2) {
         this.field_74HoP9 = new Type051(var2);
         this.field_12kYGD2 = new Animation();
      }

      public boolean method662(MatrixStack var1) {
         double d0 = this.field_12kYGD2.method1843(1.0, PopChamsModule.this.fadeTime.getInt(), PopChamsModule.this.ease.getValue());
         if (d0 >= 1.0) {
            return true;
         }

         PopChamsModule.Person popchamsmodule$person2;
         double d1;
         if (PopChamsModule.this.alpha.getValue()) {
            PopChamsModule.Person popchamsmodule$person = this;
            d1 = 1.0 - d0;
            popchamsmodule$person2 = popchamsmodule$person;
         } else {
            PopChamsModule.Person popchamsmodule$person1 = this;
            d1 = 1.0;
            popchamsmodule$person2 = popchamsmodule$person1;
         }

         popchamsmodule$person2.field_610pFa9 = d1;
         this.gyP7E84w0 = PopChamsModule.this.yOffset.getValue() * d0;
         this.R2t6 = 1.0 + (PopChamsModule.this.scale.getValue() - 1.0) * d0;
         this.field_5Y1HQfQ8 = PopChamsModule.this.yaw.getValue() * d0;
         this.field_74HoP9
            .method1241(
               var1,
               PopChamsModule.this.fill,
               PopChamsModule.this.line,
               this.field_610pFa9,
               this.gyP7E84w0,
               this.R2t6,
               this.field_5Y1HQfQ8,
               PopChamsModule.this.noLimb.getValue(),
               PopChamsModule.this.forceSneak.getValue()
            );
         if (PopChamsModule.this.glow.getValue()) {
            this.method663(var1);
         }

         return false;
      }

      private void method663(MatrixStack var1) {
         int i = Math.max(1, PopChamsModule.this.glowLayers.getInt());
         float f = PopChamsModule.this.glowRadius.getFloat();
         float f1 = PopChamsModule.this.glowAlpha.getFloat();
         boolean flag = PopChamsModule.this.noLimb.getValue();
         boolean flag1 = PopChamsModule.this.forceSneak.getValue();
         RenderSystem.enableBlend();
         RenderSystem.blendFunc(SrcFactor.SRC_ALPHA, DstFactor.ONE);
         double d0 = Math.min(1.0, 0.35 + f1 * 0.45) * this.field_610pFa9;
         this.field_74HoP9.method1242(var1, PopChamsModule.this.glowColor, d0, this.gyP7E84w0, this.R2t6, this.field_5Y1HQfQ8, flag, flag1, 1.0);
         double d1 = 2.4 * f1 * this.field_610pFa9 / i;

         for (int j = 1; j <= i; j++) {
            double d2 = (double)j / i;
            double d3 = 1.0 + f * d2 * 0.35;
            double d4 = d1 * (1.0 - d2 * 0.92);
            this.field_74HoP9.method1242(var1, PopChamsModule.this.glowColor, d4, this.gyP7E84w0, this.R2t6, this.field_5Y1HQfQ8, flag, flag1, d3);
         }

         RenderSystem.defaultBlendFunc();
         RenderSystem.disableBlend();
      }
   }
}
