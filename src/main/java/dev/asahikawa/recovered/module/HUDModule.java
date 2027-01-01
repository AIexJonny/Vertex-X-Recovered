package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.Animation;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.Easing;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.HudModule;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.hud.ChatBlur;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.ColorUtil;
import dev.asahikawa.recovered.other.DrawUtil;
import dev.asahikawa.recovered.other.FontManager;
import dev.asahikawa.recovered.other.Type031;
import dev.asahikawa.recovered.other.Type066;
import java.awt.Color;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.function.BooleanSupplier;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.effect.StatusEffectInstance;

public class HUDModule extends ClientModule {
   public static HUDModule INSTANCE;
   public final BooleanSetting hudEditor = this.register(new BooleanSetting("HudEditor", false));
   public final BooleanSetting renderingUp = this.register(new BooleanSetting("RenderingUp", false));
   public final BooleanSetting font = this.register(new BooleanSetting("Font", false));
   public final BooleanSetting shadow = this.register(new BooleanSetting("Shadow", true));
   public final BooleanSetting lowerCase = this.register(new BooleanSetting("LowerCase", false));
   public final NumberSetting xOffset = this.register(new NumberSetting("XOffset", 0.0, 0.0, 50.0, 0.1));
   public final NumberSetting yOffset = this.register(new NumberSetting("YOffset", 0.0, 0.0, 50.0, 0.1));
   public final NumberSetting textOffset = this.register(new NumberSetting("TextOffset", 0.0, -10.0, 10.0, 0.1));
   public final NumberSetting interval = this.register(new NumberSetting("Interval", 0.0, 0.0, 15.0, 0.1));
   public final NumberSetting enableLength = this.register(new NumberSetting("EnableLength", 200, 0, 1000));
   public final NumberSetting disableLength = this.register(new NumberSetting("DisableLength", 200, 0, 1000));
   public final NumberSetting fadeLength = this.register(new NumberSetting("FadeLength", 200, 0, 1000));
   public final EnumSetting<Easing> easing = this.register(new EnumSetting<>("Easing", Easing.CircInOut));
   private final EnumSetting<HUDModule.ColorMode> colorMode = this.register(new EnumSetting<>("ColorMode", HUDModule.ColorMode.Custom));
   public final ColorSetting color = this.register(new ColorSetting("Color", new Color(189, 153, 255, 255), () -> {
      boolean flag;
      if (this.colorMode.getValue() == HUDModule.ColorMode.Custom) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting rainbowSpeed = this.register(new NumberSetting("RainbowSpeed", 1.0, 1.0, 10.0, 0.1, () -> {
      boolean flag;
      if (this.colorMode.getValue() == HUDModule.ColorMode.Rainbow) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting saturation = this.register(new NumberSetting("Saturation", 220.0, 1.0, 255.0, () -> {
      boolean flag;
      if (this.colorMode.getValue() == HUDModule.ColorMode.Rainbow) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting delay = this.register(new NumberSetting("Delay", 220, 0, 1000, () -> {
      boolean flag;
      if (this.colorMode.getValue() == HUDModule.ColorMode.Rainbow) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final ColorSetting secondColor = this.register(new ColorSetting("SecondColor", new Color(105, 86, 143, 255), () -> {
      boolean flag;
      if (this.colorMode.getValue() == HUDModule.ColorMode.Pulse) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method207(true));
   public final NumberSetting pulseSpeed = this.register(new NumberSetting("PulseSpeed", 1.0, 0.0, 5.0, 0.1, () -> {
      boolean flag;
      if (this.colorMode.getValue() == HUDModule.ColorMode.Pulse) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final NumberSetting counter = this.register(new NumberSetting("Counter", 10, 1, 50, () -> {
      boolean flag;
      if (this.colorMode.getValue() == HUDModule.ColorMode.Pulse) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting blur = this.register(new BooleanSetting("Blur", false).method1830());
   public final NumberSetting radius = this.register(new NumberSetting("Radius", 10.0, 0.0, 100.0, this.blur::Fuhpk));
   private final BooleanSetting backGround = this.register(new BooleanSetting("BackGround", false).method1830());
   public final NumberSetting width = this.register(new NumberSetting("Width", 0.0, 0.0, 15.0, this.backGround::Fuhpk));
   private final ColorSetting bGColor = this.register(new ColorSetting("BGColor", new Color(0, 0, 0, 100), this.backGround::Fuhpk));
   private final ColorSetting rect = this.register(new ColorSetting("Rect", new Color(208, 0, 0, 255)).method207(false));
   private final ColorSetting glow = this.register(new ColorSetting("Glow", new Color(208, 0, 36, 255)).method207(false));
   private final Map<HUDModule.Element, float[]> I4C7lX = new EnumMap<>(HUDModule.Element.class);

   public HUDModule() {
      super("HUD", ClientModule.Category.Client);
      this.setLocalizedName("界面");
      INSTANCE = this;

      for (HUDModule.Element hudmodule$element : HUDModule.Element.values()) {
         this.I4C7lX.put(hudmodule$element, new float[]{0.0F, 0.0F, 0.0F, 0.0F});
      }

      this.hudEditor.method1833(() -> {
         if (this.hudEditor.getValue() && !(mc.currentScreen instanceof Type066)) {
            mc.setScreen(new Type066());
         }
      });
   }

   public static String method1354(StatusEffectInstance var0) {
      if (var0.isInfinite()) {
         return "∞";
      }

      int i = var0.getDuration();
      int j = i / 1200;
      int k = i % 1200 / 20;
      return String.format("%d:%02d", j, k);
   }

   @Override
   public void onRender2D(DrawContext var1, float var2) {
      for (HudModule hudmodule : HudModule.TW38n9) {
         if (hudmodule.isEnabled()) {
            hudmodule.renderHud(var1);
         } else {
            hudmodule.method1836();
         }
      }
   }

   @EventHandler(priority = -999)
   public void onClientTick(ClientTickEvent var1) {
      if (!isClientUnavailable()) {
         if (!"GOUTOURENNIMASILECAONIMA".equals(ClickGuiModule.initializationMarker)) {
            throw new IllegalStateException("Client initialization check failed");
         }

         if (var1.method180()) {
            for (HudModule hudmodule : HudModule.TW38n9) {
               hudmodule.method216();
            }
         }
      }
   }

   public int method1039(String var1) {
      if (this.lowerCase.getValue()) {
         var1 = var1.toLowerCase();
      }

      return this.font.getValue() ? (int)FontManager.field_18LrfxnG.getWidth(var1) : mc.textRenderer.getWidth(var1);
   }

   public int method385() {
      return this.font.getValue() ? (int)FontManager.field_18LrfxnG.getFontHeight() : 9;
   }

   public int method739() {
      return this.font.getValue() ? (int)FontManager.field_18LrfxnG.getFontHeight() : 9;
   }

   public float[] method1355(HUDModule.Element var1) {
      return this.I4C7lX.get(var1);
   }

   public void method1356(HUDModule.Element var1, float var2, float var3, float var4, float var5) {
      float[] afloat = this.I4C7lX.get(var1);
      if (afloat != null) {
         afloat[0] = var2;
         afloat[1] = var3;
         afloat[2] = var4;
         afloat[3] = var5;
      }
   }

   public void method1357(HUDModule.Element var1, float[] var2) {
      this.method1356(var1, var2[0], var2[1], var2[2], var2[3]);
   }

   public HudModule method1358(HUDModule.Element var1) {
      for (HudModule hudmodule : HudModule.TW38n9) {
         if (hudmodule.method1835() == var1) {
            return hudmodule;
         }
      }

      return null;
   }

   public void method1359(HUDModule.Element var1, float var2, float var3, float var4, float var5) {
      float f = mc.getWindow().getScaledWidth();
      float f1 = mc.getWindow().getScaledHeight();
      var2 = Math.max(0.0F, Math.min(var2, Math.max(0.0F, f - var4)));
      var3 = Math.max(0.0F, Math.min(var3, Math.max(0.0F, f1 - var5)));
      HudModule hudmodule = this.method1358(var1);
      if (hudmodule != null) {
         hudmodule.method80(var2, var3, var4, var5);
      }
   }

   public void method1360(HUDModule.Element var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      HudModule hudmodule = this.method1358(var1);
      if (hudmodule != null) {
         hudmodule.method82(var2, var3, var4, var5, var6, var7, var8);
      }
   }

   public float method1361(HUDModule.Element var1) {
      HudModule hudmodule = this.method1358(var1);
      float f;
      if (hudmodule == null) {
         f = 1.0F;
      } else {
         f = hudmodule.method79();
      }

      return f;
   }

   public void method1362(HUDModule.Element var1) {
      HudModule hudmodule = this.method1358(var1);
      if (hudmodule != null) {
         hudmodule.method81();
      }
   }

   public int method1363(double var1) {
      return this.colorMode.getValue() != HUDModule.ColorMode.Custom ? this.method1366(var1).getRGB() : this.color.getValue().getRGB();
   }

   public double method1364() {
      return this.pulseSpeed.getValue();
   }

   public int method1365() {
      return this.counter.getInt();
   }

   private Color method1366(double var1) {
      if (this.colorMode.getValue() == HUDModule.ColorMode.Pulse) {
         return this.secondColor.g55D5fC
            ? ColorUtil.method521(this.color.getValue(), this.secondColor.getValue(), var1, this.counter.getInt(), this.pulseSpeed.getValue())
            : ColorUtil.method522(this.color.getValue(), var1, this.counter.getInt(), this.pulseSpeed.getValue());
      } else if (this.colorMode.getValue() == HUDModule.ColorMode.Rainbow) {
         double d0 = Math.ceil((System.currentTimeMillis() * this.rainbowSpeed.getValue() + var1 * this.delay.getValue()) / 20.0);
         return Color.getHSBColor((float)(d0 % 360.0 / 360.0), this.saturation.getFloat() / 255.0F, 1.0F);
      } else {
         return this.color.getValue();
      }
   }

   public void method83(boolean var1) {
      if (ChatBlur.INSTANCE != null) {
         ChatBlur.INSTANCE.method83(var1);
      }
   }

   public void method1367(DrawContext var1) {
      if (ChatBlur.INSTANCE != null) {
         ChatBlur.INSTANCE.method84(var1);
      }
   }

   public void method1368(DrawContext var1) {
      if (ChatBlur.INSTANCE != null) {
         ChatBlur.INSTANCE.method85(var1);
      }
   }

   public void method1369() {
      if (ChatBlur.INSTANCE != null) {
         if (!ChatBlur.INSTANCE.isEnabled()) {
            this.method1356(HUDModule.Element.ChatBlur, 0.0F, 0.0F, 0.0F, 0.0F);
         } else {
            ChatBlur.INSTANCE.method87();
         }
      }
   }

   private enum ColorMode {
      Custom,
      Pulse,
      Rainbow;
   }

   public enum Element {
      Watermark,
      InfoList,
      ModuleList,
      Coords,
      ChatBlur,
      Items,
      Totems,
      Direction,
      Welcomer,
      Inventory,
      EntityList,
      TextRadar,
      Armor,
      Navigator,
      RegearBox;
   }

   public static class Info {
      public final Callable<String> um1tO;
      public String iR3n;
      public final BooleanSupplier Ow63;
      public double field_91KQY4 = 0.0;
      public boolean q78Z54U9m;
      public final Animation DUt7Yc7 = new Animation();
      public final Animation t5mq4 = new Animation();
      static double DJF5IgjZS;
      static double QqNV6fO;
      static int field_2F475ni;
      static boolean U0Hbh54W6;
      static double field_1NuE;
      static float u65ax = 1.0F;
      static double G3VPbWZ;

      public Info(Callable<String> var1, BooleanSupplier var2) {
         this.um1tO = var1;
         this.Ow63 = var2;

         try {
            this.iR3n = this.um1tO.call();
         } catch (Exception exception) {
         }
      }

      public static float[] method1821(DrawContext var0, List<HUDModule.Info> var1, boolean var2, boolean var3, float var4, float var5, float var6) {
         field_1NuE = 20.0;
         U0Hbh54W6 = var2;
         u65ax = var6 <= 0.0F ? 1.0F : var6;
         DJF5IgjZS = (double)HUDModule.INSTANCE.method739() * u65ax;
         double d0 = HUDModule.INSTANCE.interval.getValue() * u65ax;
         field_2F475ni = ClientAccess.mc.getWindow().getScaledWidth();
         G3VPbWZ = var4;
         if (var3) {
            int i = 0;

            for (HUDModule.Info hudmodule$info : var1) {
               if (hudmodule$info.q78Z54U9m) {
                  i++;
               }
            }

            QqNV6fO = var2 ? var5 : var5 + Math.max(0, i - 1) * (DJF5IgjZS + d0);
         } else {
            double d1 = HUDModule.INSTANCE.yOffset.getValue();
            QqNV6fO = var2
               ? 1.0 + d1
               : ClientAccess.mc.getWindow().getScaledHeight()
                  - DJF5IgjZS
                  - 1.0
                  - (ClientAccess.mc.currentScreen instanceof ChatScreen && d1 < 12.0 ? 12.0 - d1 + HUDModule.INSTANCE.interval.getValue() / 2.0 : 0.0)
                  - d1;
         }

         float[] afloat = new float[]{Float.MAX_VALUE, Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE};

         for (HUDModule.Info hudmodule$info1 : var1) {
            hudmodule$info1.method1823(var0, afloat);
         }

         return afloat[2] <= afloat[0] ? new float[]{0.0F, 0.0F, 0.0F, 0.0F} : new float[]{afloat[0], afloat[1], afloat[2] - afloat[0], afloat[3] - afloat[1]};
      }

      public static void method1822(List<HUDModule.Info> var0, boolean var1) {
         for (HUDModule.Info hudmodule$info : var0) {
            hudmodule$info.q3q0nmpF7();
         }

         if (var1) {
            var0.sort(Comparator.comparingInt(var0x -> {
               int i;
               if (var0x.iR3n == null) {
                  i = 0;
               } else {
                  i = -HUDModule.INSTANCE.method1039(var0x.iR3n);
               }

               return i;
            }));
         }
      }

      public void q3q0nmpF7() {
         this.q78Z54U9m = this.Ow63.getAsBoolean();
         if (this.q78Z54U9m) {
            try {
               this.iR3n = HUDModule.INSTANCE.lowerCase.getValue() ? this.um1tO.call().toLowerCase() : this.um1tO.call();
            } catch (Exception exception) {
               exception.printStackTrace();
            }
         }
      }

      public void method1823(DrawContext var1, float[] var2) {
         if (!(this.field_91KQY4 <= 0.0) || this.q78Z54U9m) {
            HUDModule.Info hudmodule$info2;
            Animation animation2;
            double d9;
            if (this.q78Z54U9m) {
               Animation animation = this.DUt7Yc7;
               HUDModule.Info hudmodule$info = this;
               d9 = HUDModule.INSTANCE.method1039(this.iR3n) + 1;
               animation2 = animation;
               hudmodule$info2 = hudmodule$info;
            } else {
               Animation animation1 = this.DUt7Yc7;
               HUDModule.Info hudmodule$info1 = this;
               d9 = 0.0;
               animation2 = animation1;
               hudmodule$info2 = hudmodule$info1;
            }

            HUDModule.Info hudmodule$info5;
            Animation animation5;
            double d12;
            long j;
            if (this.q78Z54U9m) {
               double d10 = d9;
               Animation animation3 = animation2;
               HUDModule.Info hudmodule$info3 = hudmodule$info2;
               j = HUDModule.INSTANCE.enableLength.getInt();
               d12 = d10;
               animation5 = animation3;
               hudmodule$info5 = hudmodule$info3;
            } else {
               double d11 = d9;
               Animation animation4 = animation2;
               HUDModule.Info hudmodule$info4 = hudmodule$info2;
               j = HUDModule.INSTANCE.disableLength.getInt();
               d12 = d11;
               animation5 = animation4;
               hudmodule$info5 = hudmodule$info4;
            }

            hudmodule$info5.field_91KQY4 = animation5.method1843(d12, j, HUDModule.INSTANCE.easing.getValue());
            double d0 = this.field_91KQY4 * u65ax;
            Animation animation8;
            double d13;
            if (this.q78Z54U9m) {
               Animation animation6 = this.t5mq4;
               d13 = 1.0;
               animation8 = animation6;
            } else {
               Animation animation7 = this.t5mq4;
               d13 = 0.0;
               animation8 = animation7;
            }

            double d1 = animation8.method1843(d13, HUDModule.INSTANCE.fadeLength.getInt(), HUDModule.INSTANCE.easing.getValue());
            if (!(d1 <= 0.04)) {
               HUDModule hudmodule2;
               double d16;
               double d17;
               if (U0Hbh54W6) {
                  double d14 = field_1NuE;
                  HUDModule hudmodule = HUDModule.INSTANCE;
                  d17 = d1;
                  d16 = d14;
                  hudmodule2 = hudmodule;
               } else {
                  double d15 = field_1NuE;
                  HUDModule hudmodule1 = HUDModule.INSTANCE;
                  d17 = -d1;
                  d16 = d15;
                  hudmodule2 = hudmodule1;
               }

               int i = ColorUtil.method520(hudmodule2.method1363(field_1NuE = d16 + d17), (int)(HUDModule.INSTANCE.color.getValue().getAlpha() * d1));
               double d2 = G3VPbWZ - d0;
               double d3 = DJF5IgjZS + HUDModule.INSTANCE.interval.getValue() * u65ax;
               double d4 = d2 - HUDModule.INSTANCE.width.getFloat() / 2.0;
               double d5 = QqNV6fO - 1.0 - HUDModule.INSTANCE.interval.getValue() * u65ax / 2.0;
               double d6 = d0 + HUDModule.INSTANCE.width.getFloat();
               double d7 = d3;
               if (HUDModule.INSTANCE.blur.getValue() && Frog.BLUR != null) {
                  Frog.BLUR.method864((float)(HUDModule.INSTANCE.radius.getValue() * d1), (float)d4, (float)d5, (float)d6, (float)d7);
               }

               if (HUDModule.INSTANCE.backGround.getValue()) {
                  MatrixStack matrixstack12 = var1.getMatrices();
                  float f43 = (float)d4;
                  float f44 = (float)d5;
                  float f45 = (float)d6;
                  float f46 = (float)d7;
                  MatrixStack matrixstack3;
                  float f8;
                  float f9;
                  float f10;
                  float f11;
                  int k;
                  if (HUDModule.INSTANCE.bGColor.JD4fEM07) {
                     float f3 = f46;
                     float f2 = f45;
                     float f1 = f44;
                     float f = f43;
                     MatrixStack matrixstack1 = matrixstack12;
                     k = i;
                     f11 = f3;
                     f10 = f2;
                     f9 = f1;
                     f8 = f;
                     matrixstack3 = matrixstack1;
                  } else {
                     float f7 = f46;
                     float f6 = f45;
                     float f5 = f44;
                     float f4 = f43;
                     MatrixStack matrixstack2 = matrixstack12;
                     k = HUDModule.INSTANCE.bGColor.getValue().getRGB();
                     f11 = f7;
                     f10 = f6;
                     f9 = f5;
                     f8 = f4;
                     matrixstack3 = matrixstack2;
                  }

                  DrawUtil.method550(matrixstack3, f8, f9, f10, f11, ColorUtil.method520(k, (int)(HUDModule.INSTANCE.bGColor.getValue().getAlpha() * d1)));
               }

               if (HUDModule.INSTANCE.glow.g55D5fC) {
                  MatrixStack matrixstack10 = var1.getMatrices();
                  float f36 = (float)d4;
                  float f38 = (float)d5;
                  float f40 = (float)d6;
                  float f41 = (float)d7;
                  MatrixStack matrixstack6;
                  float f20;
                  float f21;
                  float f22;
                  float f23;
                  int l;
                  if (HUDModule.INSTANCE.glow.JD4fEM07) {
                     float f15 = f41;
                     float f14 = f40;
                     float f13 = f38;
                     float f12 = f36;
                     MatrixStack matrixstack4 = matrixstack10;
                     l = i;
                     f23 = f15;
                     f22 = f14;
                     f21 = f13;
                     f20 = f12;
                     matrixstack6 = matrixstack4;
                  } else {
                     float f19 = f41;
                     float f18 = f40;
                     float f17 = f38;
                     float f16 = f36;
                     MatrixStack matrixstack5 = matrixstack10;
                     l = HUDModule.INSTANCE.glow.getValue().getRGB();
                     f23 = f19;
                     f22 = f18;
                     f21 = f17;
                     f20 = f16;
                     matrixstack6 = matrixstack5;
                  }

                  DrawUtil.method556(matrixstack6, f20, f21, f22, f23, ColorUtil.method520(l, (int)(HUDModule.INSTANCE.glow.getValue().getAlpha() * d1)));
               }

               MatrixStack matrixstack = var1.getMatrices();
               matrixstack.push();
               matrixstack.scale(u65ax, u65ax, 1.0F);
               Type031.method687(
                  var1,
                  this.iR3n,
                  d2 / u65ax,
                  (QqNV6fO + (double)HUDModule.INSTANCE.textOffset.getFloat() * u65ax) / u65ax,
                  i,
                  HUDModule.INSTANCE.font.getValue(),
                  HUDModule.INSTANCE.shadow.getValue()
               );
               matrixstack.pop();
               if (HUDModule.INSTANCE.rect.g55D5fC) {
                  MatrixStack matrixstack11 = var1.getMatrices();
                  float f37 = (float)(G3VPbWZ + HUDModule.INSTANCE.width.getFloat() / 2.0);
                  float f39 = (float)d5;
                  float f42 = (float)d7;
                  MatrixStack matrixstack9;
                  float f32;
                  float f33;
                  float f34;
                  float f35;
                  int i1;
                  if (HUDModule.INSTANCE.rect.JD4fEM07) {
                     float f27 = f42;
                     float f26 = 1.0F;
                     float f25 = f39;
                     float f24 = f37;
                     MatrixStack matrixstack7 = matrixstack11;
                     i1 = i;
                     f35 = f27;
                     f34 = f26;
                     f33 = f25;
                     f32 = f24;
                     matrixstack9 = matrixstack7;
                  } else {
                     float f31 = f42;
                     float f30 = 1.0F;
                     float f29 = f39;
                     float f28 = f37;
                     MatrixStack matrixstack8 = matrixstack11;
                     i1 = ColorUtil.method519(HUDModule.INSTANCE.rect.getValue(), (int)(HUDModule.INSTANCE.rect.getValue().getAlpha() * d1)).getRGB();
                     f35 = f31;
                     f34 = f30;
                     f33 = f29;
                     f32 = f28;
                     matrixstack9 = matrixstack8;
                  }

                  DrawUtil.method550(matrixstack9, f32, f33, f34, f35, i1);
               }

               var2[0] = Math.min(var2[0], (float)d2);
               var2[1] = Math.min(var2[1], (float)QqNV6fO);
               var2[2] = Math.max(var2[2], (float)G3VPbWZ);
               var2[3] = Math.max(var2[3], (float)(QqNV6fO + d3));
               double d8 = (DJF5IgjZS + HUDModule.INSTANCE.interval.getValue() * u65ax) * d1;
               double d20;
               double d21;
               if (U0Hbh54W6) {
                  double d18 = QqNV6fO;
                  d21 = d8;
                  d20 = d18;
               } else {
                  double d19 = QqNV6fO;
                  d21 = -d8;
                  d20 = d19;
               }

               QqNV6fO = d20 + d21;
            }
         }
      }
   }
}
