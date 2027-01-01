package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.ShaderManager;
import java.awt.Color;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.util.math.Vec3d;

public class SkyboxModule extends ClientModule {
   public static SkyboxModule INSTANCE;
   public final EnumSetting<SkyboxModule.Style> style = this.register(new EnumSetting<>("Style", SkyboxModule.Style.Plasma));
   public final ColorSetting color = this.register(new ColorSetting("Color", new Color(255, 255, 255, 255)));
   public final ColorSetting backgroundColor = this.register(new ColorSetting("BackgroundColor", new Color(0, 0, 0, 255)));
   public final NumberSetting scale = this.register(new NumberSetting("Scale", 1.0, 0.1, 5.0, 0.05));
   public final NumberSetting speed = this.register(new NumberSetting("Speed", 4.0, 0.0, 20.0, 0.1));
   public final NumberSetting opacity = this.register(new NumberSetting("Opacity", 1.0, 0.0, 1.0, 0.01));
   private final Map<SkyboxModule.Style, NumberSetting[]> Rm9DXFuLY = new EnumMap<>(SkyboxModule.Style.class);

   public SkyboxModule() {
      super("Skybox", ClientModule.Category.Render);
      this.setLocalizedName("天空盒");
      this.method200(SkyboxModule.Style.Plasma, "Plasma Detail", 1.4, 0.6, 3.0, 0.05, "Plasma Brightness", 1.0, 0.2, 2.5, 0.05);
      this.method200(SkyboxModule.Style.Nebula, "Nebula Density", 1.0, 0.2, 1.6, 0.05, "Nebula Brightness", 1.0, 0.2, 2.0, 0.05);
      this.method200(SkyboxModule.Style.Aurora, "Aurora Intensity", 1.0, 0.2, 2.0, 0.05, "Aurora Height", 1.0, 0.3, 2.0, 0.05);
      this.method200(SkyboxModule.Style.Vortex, "Vortex Twist", 5.0, 1.0, 15.0, 0.5, "Vortex Rings", 11.0, 2.0, 30.0, 1.0);
      this.method200(SkyboxModule.Style.Stars, "Stars Density", 1.0, 0.2, 2.5, 0.05, "Stars Brightness", 1.0, 0.2, 2.0, 0.05);
      this.method200(SkyboxModule.Style.Galaxy, "Galaxy Core", 1.0, 0.2, 3.0, 0.05, "Galaxy Arms", 1.0, 0.3, 2.5, 0.05);
      this.method200(SkyboxModule.Style.Sunset, "Sun Size", 1.0, 0.3, 3.0, 0.05, "Sun Glow", 1.0, 0.2, 2.0, 0.05);
      this.method200(SkyboxModule.Style.Clouds, "Cloud Coverage", 0.5, 0.1, 1.0, 0.01, "Cloud Brightness", 1.0, 0.4, 1.6, 0.05);
      this.method200(SkyboxModule.Style.Ripple, "Ripple Rings", 26.0, 5.0, 60.0, 1.0, "Ripple Intensity", 1.0, 0.2, 2.0, 0.05);
      this.method200(SkyboxModule.Style.BlackHole, "BlackHole Size", 3.4, 1.0, 6.0, 0.1, "BlackHole Brightness", 1.0, 0.2, 2.5, 0.05);
      this.method200(SkyboxModule.Style.Lava, "Lava Heat", 0.5, 0.0, 1.0, 0.01, "Lava Cracks", 1.0, 0.2, 2.5, 0.05);
      this.method200(SkyboxModule.Style.Frost, "Frost Brightness", 1.0, 0.3, 1.6, 0.05, "Frost Veins", 1.0, 0.3, 2.0, 0.05);
      this.method200(SkyboxModule.Style.Warp, "Warp Spokes", 55.0, 10.0, 120.0, 1.0, "Warp Stretch", 1.0, 0.3, 2.2, 0.05);
      this.method200(SkyboxModule.Style.Ocean, "Ocean Caustics", 1.0, 0.0, 2.5, 0.05, "Ocean Brightness", 1.0, 0.3, 1.8, 0.05);
      this.method200(SkyboxModule.Style.Matrix, "Matrix Trail", 1.0, 0.2, 2.0, 0.05, "Matrix Brightness", 1.0, 0.3, 1.8, 0.05);
      this.method200(SkyboxModule.Style.Tunnel, "Tunnel Ribs", 16.0, 4.0, 48.0, 1.0, "Tunnel Brightness", 1.0, 0.3, 2.0, 0.05);
      this.method200(SkyboxModule.Style.Kaleido, "Kaleido Sectors", 8.0, 3.0, 24.0, 1.0, "Kaleido Brightness", 1.0, 0.3, 2.0, 0.05);
      this.method200(SkyboxModule.Style.SolarFlare, "Sun Radius", 1.0, 0.4, 3.0, 0.05, "Corona Brightness", 1.0, 0.2, 2.0, 0.05);
      this.method200(SkyboxModule.Style.CyberGrid, "Grid Density", 1.0, 0.3, 3.0, 0.05, "Grid Brightness", 1.0, 0.3, 2.0, 0.05);
      this.method200(SkyboxModule.Style.SolasEnd, "Nebula Brightness", 1.0, 0.2, 3.0, 0.05, "Exposure", 1.0, 0.3, 2.0, 0.05);
      this.method200(SkyboxModule.Style.IterationtEnd, "Disk Brightness", 1.0, 0.2, 3.0, 0.05, "Exposure", 10.0, 2.0, 25.0, 0.5);
      this.method200(SkyboxModule.Style.IterationtEndSky, "Planet Size", 1.0, 0.4, 2.0, 0.05, "Exposure", 1.0, 0.3, 2.5, 0.05);
      INSTANCE = this;
   }

   private void method200(
      SkyboxModule.Style var1,
      String var2,
      double var3,
      double var5,
      double var7,
      double var9,
      String var11,
      double var12,
      double var14,
      double var16,
      double var18
   ) {
      NumberSetting numbersetting = this.register(new NumberSetting(var2, var3, var5, var7, var9, () -> {
         boolean flag;
         if (this.style.getValue() == var1) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      }));
      NumberSetting numbersetting1 = this.register(new NumberSetting(var11, var12, var14, var16, var18, () -> {
         boolean flag;
         if (this.style.getValue() == var1) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      }));
      this.Rm9DXFuLY.put(var1, new NumberSetting[]{numbersetting, numbersetting1});
   }

   @Override
   public String getInfo() {
      return this.style.getValue().name();
   }

   public void method201(Vec3d var1, Vec3d var2, Vec3d var3, float var4, float var5) {
      if (this.isEnabled()) {
         ShaderManager shadermanager = Frog.SHADER;
         if (shadermanager != null && !shadermanager.method1095()) {
            NumberSetting[] anumbersetting = this.Rm9DXFuLY.get(this.style.getValue());
            float f2;
            if (anumbersetting == null) {
               f2 = 1.0F;
            } else {
               f2 = anumbersetting[0].getFloat();
            }

            float f = f2;
            float f3;
            if (anumbersetting == null) {
               f3 = 1.0F;
            } else {
               f3 = anumbersetting[1].getFloat();
            }

            float f1 = f3;
            shadermanager.method1096(
               this.color.getValue(),
               this.backgroundColor.getValue(),
               this.scale.getFloat(),
               this.speed.getFloat(),
               this.opacity.getFloat(),
               this.style.getValue().ordinal(),
               f,
               f1,
               var1,
               var2,
               var3,
               var4,
               var5
            );
         }
      }
   }

   public enum Style {
      Plasma,
      Nebula,
      Aurora,
      Vortex,
      Stars,
      Galaxy,
      Sunset,
      Clouds,
      Ripple,
      BlackHole,
      Lava,
      Frost,
      Warp,
      Ocean,
      Matrix,
      Tunnel,
      Kaleido,
      SolarFlare,
      CyberGrid,
      SolasEnd,
      IterationtEnd,
      IterationtEndSky;
   }
}
