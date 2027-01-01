package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.Easing;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.ColorUtil;
import dev.asahikawa.recovered.other.FadeAnimation;
import dev.asahikawa.recovered.other.Type059;
import java.awt.Color;
import java.util.HashMap;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

public class PlaceRenderModule extends ClientModule {
   public static final HashMap<BlockPos, PlaceRenderModule.PlacePos> field_87rxh1 = new HashMap<>();
   public static PlaceRenderModule INSTANCE;
   public final NumberSetting fadeTime = this.register(new NumberSetting("FadeTime", 500, 0, 3000));
   public final NumberSetting timeOut = this.register(new NumberSetting("TimeOut", 500, 0, 3000));
   private final ColorSetting box = this.register(new ColorSetting("Box", new Color(255, 255, 255, 255)).method207(true));
   private final ColorSetting fill = this.register(new ColorSetting("Fill", new Color(255, 255, 255, 100)).method207(true));
   private final ColorSetting tryPlaceBox = this.register(new ColorSetting("TryPlaceBox", new Color(178, 178, 178, 255)).method207(true));
   private final ColorSetting tryPlaceFill = this.register(new ColorSetting("TryPlaceFill", new Color(255, 119, 119, 157)).method207(true));
   private final BooleanSetting noFail = this.register(new BooleanSetting("NoFail", false));
   private final EnumSetting<Easing> ease = this.register(new EnumSetting<>("Ease", Easing.CubicInOut));
   private final EnumSetting<PlaceRenderModule.Mode> mode = this.register(new EnumSetting<>("Mode", PlaceRenderModule.Mode.All));

   public PlaceRenderModule() {
      super("PlaceRender", ClientModule.Category.Render);
      this.setLocalizedName("放置显示");
      this.enable();
      INSTANCE = this;
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      field_87rxh1.values().removeIf(var1x -> var1x.method1208(var1));
   }

   public void jzlPi0(BlockPos var1) {
      field_87rxh1.put(var1, new PlaceRenderModule.PlacePos(var1));
   }

   private enum Mode {
      Fade,
      Shrink,
      All;
   }

   public class PlacePos {
      public final FadeAnimation btntLo = new FadeAnimation((long)PlaceRenderModule.this.fadeTime.getValue());
      public final BlockPos hlNm;
      public final Stopwatch field_0YkuwO;
      public boolean field_6Cu524z;

      public PlacePos(BlockPos var2) {
         this.hlNm = var2;
         this.field_0YkuwO = new Stopwatch();
         this.field_6Cu524z = true;
      }

      public boolean method1208(MatrixStack var1) {
         if (this.field_6Cu524z) {
            if (!PlaceRenderModule.this.noFail.getValue() && ClientAccess.mc.world.isAir(this.hlNm)) {
               if (!this.field_0YkuwO.passedMillis(PlaceRenderModule.this.timeOut.getValue())) {
                  this.btntLo.method313();
                  Box box1 = new Box(this.hlNm);
                  if (PlaceRenderModule.this.tryPlaceFill.g55D5fC) {
                     Type059.method1429(var1, box1, PlaceRenderModule.this.tryPlaceFill.getValue());
                  }

                  if (PlaceRenderModule.this.tryPlaceBox.g55D5fC) {
                     Type059.method1430(var1, box1, PlaceRenderModule.this.tryPlaceBox.getValue());
                  }
               }

               return false;
            }

            this.field_6Cu524z = false;
         }

         double d0;
         if ((d0 = this.btntLo.method1475(PlaceRenderModule.this.ease.getValue())) == 1.0) {
            return true;
         }

         double d1 = PlaceRenderModule.this.mode.getValue() != PlaceRenderModule.Mode.Fade
               && PlaceRenderModule.this.mode.getValue() != PlaceRenderModule.Mode.All
            ? 1.0
            : 1.0 - d0;
         double d2 = PlaceRenderModule.this.mode.getValue() != PlaceRenderModule.Mode.Shrink
               && PlaceRenderModule.this.mode.getValue() != PlaceRenderModule.Mode.All
            ? 0.0
            : d0;
         Box box = new Box(this.hlNm).expand(-d2 * 0.5, -d2 * 0.5, -d2 * 0.5);
         if (PlaceRenderModule.this.fill.g55D5fC) {
            Type059.method1429(
               var1, box, ColorUtil.method519(PlaceRenderModule.this.fill.getValue(), (int)(PlaceRenderModule.this.fill.getValue().getAlpha() * d1))
            );
         }

         if (PlaceRenderModule.this.box.g55D5fC) {
            Type059.method1430(
               var1, box, ColorUtil.method519(PlaceRenderModule.this.box.getValue(), (int)(PlaceRenderModule.this.box.getValue().getAlpha() * d1))
            );
         }

         return false;
      }
   }
}
