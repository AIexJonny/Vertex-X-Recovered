package dev.asahikawa.recovered.module;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.Frog;
import dev.asahikawa.recovered.Animation;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.Easing;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.GuiButton;
import dev.asahikawa.recovered.GuiComponent;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.ColorUtil;
import dev.asahikawa.recovered.other.Record055;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type032;
import dev.asahikawa.recovered.other.Type050;
import dev.asahikawa.recovered.other.Type080;
import java.awt.Color;
import java.util.ArrayList;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.NativeImage.Format;
import net.minecraft.util.Identifier;

public class ClickGuiModule extends ClientModule {
   private static ClickGuiModule INSTANCE;
   public final EnumSetting<ClickGuiModule.Style> style = this.register(new EnumSetting<>("Style", ClickGuiModule.Style.Static).method61(this::method628));
   public final EnumSetting<ClickGuiModule.BackgroundStyle> backgroundStyle = this.register(
      new EnumSetting<>("BackgroundStyle", ClickGuiModule.BackgroundStyle.Transparent).method61(this::A3b5mhqG)
   );
   public final EnumSetting<ClickGuiModule.Ui> uI = this.register(new EnumSetting<>("UI", ClickGuiModule.Ui.Purple).method61(this::method626));
   public final BooleanSetting disableNotification = this.register(new BooleanSetting("DisableNotification", false));
   public final BooleanSetting sound = this.register(new BooleanSetting("Sound", true).method1830());
   public final NumberSetting soundPitch = this.register(new NumberSetting("SoundPitch", 1.0, 0.0, 2.0, 0.1, this.sound::Fuhpk));
   public final BooleanSetting guiSound = this.register(new BooleanSetting("GuiSound", true));
   public final NumberSetting moduleButtonHeight = this.register(new NumberSetting("ModuleButtonHeight", 13, 10, 25).method1374(this::method615));
   public final NumberSetting moduleButtonWidth = this.register(new NumberSetting("ModuleButtonWidth", 93, 60, 160).method1374(this::method615));
   public final NumberSetting categoryWidth = this.register(new NumberSetting("CategoryWidth", 95, 60, 200).method1374(this::method615));
   public final NumberSetting categoryBarHeight = this.register(new NumberSetting("CategoryBarHeight", 17, 8, 30).method1374(this::method615));
   public final NumberSetting textOffset = this.register(new NumberSetting("TextOffset", 0.0, -5.0, 5.0, 1.0));
   public final NumberSetting titleOffset = this.register(new NumberSetting("TitleOffset", 1.0, -5.0, 5.0, 1.0));
   public final NumberSetting alpha = this.register(new NumberSetting("Alpha", 150, 0, 255));
   public final NumberSetting hoverAlpha = this.register(new NumberSetting("HoverAlpha", 220, 0, 255));
   public final NumberSetting topAlpha = this.register(new NumberSetting("TopAlpha", 210, 0, 255));
   public final NumberSetting backgroundAlpha = this.register(new NumberSetting("BackgroundAlpha", 0.0, 0.0, 255.0));
   public final BooleanSetting fade = this.register(new BooleanSetting("Fade", true).method1830());
   public final NumberSetting length = this.register(new NumberSetting("Length", 400, 0, 1000, this.fade::Fuhpk));
   public final EnumSetting<Easing> easing = this.register(new EnumSetting<>("Easing", Easing.BackInOut, this.fade::Fuhpk));
   public final BooleanSetting scrollAnim = this.register(new BooleanSetting("ScrollAnim", false).method1830());
   public final NumberSetting scrollAnimLength = this.register(new NumberSetting("ScrollAnimLength", 220, 1, 1000, this.scrollAnim::Fuhpk));
   public final EnumSetting<Easing> scrollAnimEasing = this.register(new EnumSetting<>("ScrollAnimEasing", Easing.SineOut, this.scrollAnim::Fuhpk));
   public final BooleanSetting mouseMove = this.register(new BooleanSetting("MouseMove", false).method1830());
   public final NumberSetting mouseMoveStrength = this.register(new NumberSetting("MouseMoveStrength", 16.0, 0.0, 30.0, 0.5, this.mouseMove::Fuhpk));
   public final NumberSetting mouseMoveSmooth = this.register(new NumberSetting("MouseMoveSmooth", 10.0, 0.0, 30.0, 0.5, this.mouseMove::Fuhpk));
   public final BooleanSetting walkShake = this.register(new BooleanSetting("WalkShake", false).method1830());
   public final NumberSetting walkShakeStrength = this.register(new NumberSetting("WalkShakeStrength", 8.0, 0.0, 20.0, 0.5, this.walkShake::Fuhpk));
   public final NumberSetting walkShakeSpeed = this.register(new NumberSetting("WalkShakeSpeed", 12.0, 0.0, 30.0, 0.5, this.walkShake::Fuhpk));
   public final NumberSetting walkShakeSmooth = this.register(new NumberSetting("WalkShakeSmooth", 14.0, 0.0, 30.0, 0.5, this.walkShake::Fuhpk));
   public final NumberSetting walkShakeMax = this.register(new NumberSetting("WalkShakeMax", 8.0, 0.0, 30.0, 0.5, this.walkShake::Fuhpk));
   public final BooleanSetting blur = this.register(new BooleanSetting("Blur", true).method1830());
   public final EnumSetting<ClickGuiModule.BlurType> blurType = this.register(new EnumSetting<>("BlurType", ClickGuiModule.BlurType.Kawase, this.blur::Fuhpk));
   public final NumberSetting radius = this.register(new NumberSetting("Radius", 5.0, 0.0, 100.0, this.blur::Fuhpk));
   public final BooleanSetting snow = this.register(new BooleanSetting("Snow", false).method1830());
   public final EnumSetting<ClickGuiModule.SnowShape> snowShape = this.register(
      new EnumSetting<>("SnowShape", ClickGuiModule.SnowShape.Snowflake, this.snow::Fuhpk)
   );
   public final NumberSetting snowAmount = this.register(new NumberSetting("SnowAmount", 120, 0, 600, this.snow::Fuhpk));
   public final NumberSetting snowSpeed = this.register(new NumberSetting("SnowSpeed", 38.0, 1.0, 160.0, 1.0, this.snow::Fuhpk));
   public final NumberSetting snowSize = this.register(new NumberSetting("SnowSize", 1.8, 0.5, 5.0, 0.1, this.snow::Fuhpk));
   public final NumberSetting snowAlpha = this.register(new NumberSetting("SnowAlpha", 160, 0, 255, this.snow::Fuhpk));
   public final NumberSetting snowWind = this.register(new NumberSetting("SnowWind", 10.0, -80.0, 80.0, 1.0, this.snow::Fuhpk));
   public final BooleanSetting tips = this.register(new BooleanSetting("Tips", false));
   public final NumberSetting tooltipFade = this.register(new NumberSetting("TooltipFade", 400.0, 1.0, 1000.0, 10.0))
      .method334("Speed of the module/setting tooltip fade in and out animation.");
   public final BooleanSetting elements = this.register(new BooleanSetting("Elements", false).method1830().method1833(this::DyfdmL4));
   public final BooleanSetting line = this.register(new BooleanSetting("Line", true, this.elements::Fuhpk));
   public final ColorSetting gear = this.register(new ColorSetting("Gear", -1, this.elements::Fuhpk).method207(false));
   public final EnumSetting<ClickGuiModule.ExpandIcon> expandIcon = this.register(
      new EnumSetting<>("ExpandIcon", ClickGuiModule.ExpandIcon.PlusMinus, this.elements::Fuhpk)
   );
   public final BooleanSetting recenterLayout = this.register(new BooleanSetting("RecenterLayout", false, this.elements::Fuhpk).method1833(this::method614));
   public final BooleanSetting colors = this.register(new BooleanSetting("Colors", false).method1830().method1833(this::lTCAr));
   public final EnumSetting<ClickGuiModule.ColorMode> colorMode = this.register(
      new EnumSetting<>("ColorMode", ClickGuiModule.ColorMode.Custom, this.colors::Fuhpk)
   );
   public final NumberSetting rainbowSpeed = this.register(
      new NumberSetting(
         "RainbowSpeed",
         1.0,
         1.0,
         10.0,
         0.1,
         () -> {
            boolean flag;
            if (!this.colors.Fuhpk()
               || this.colorMode.getValue() != ClickGuiModule.ColorMode.Rainbow && this.colorMode.getValue() != ClickGuiModule.ColorMode.Spectrum) {
               flag = false;
            } else {
               flag = true;
            }

            return flag;
         }
      )
   );
   public final NumberSetting saturation = this.register(
      new NumberSetting(
         "Saturation",
         210.0,
         1.0,
         255.0,
         () -> {
            boolean flag;
            if (!this.colors.Fuhpk()
               || this.colorMode.getValue() != ClickGuiModule.ColorMode.Rainbow && this.colorMode.getValue() != ClickGuiModule.ColorMode.Spectrum) {
               flag = false;
            } else {
               flag = true;
            }

            return flag;
         }
      )
   );
   public final NumberSetting delay = this.register(
      new NumberSetting(
         "Delay",
         50,
         0,
         1000,
         () -> {
            boolean flag;
            if (!this.colors.Fuhpk()
               || this.colorMode.getValue() != ClickGuiModule.ColorMode.Rainbow && this.colorMode.getValue() != ClickGuiModule.ColorMode.Spectrum) {
               flag = false;
            } else {
               flag = true;
            }

            return flag;
         }
      )
   );
   public final ColorSetting firstColor = this.register(new ColorSetting("FirstColor", new Color(186, 220, 245, 255), () -> {
      boolean flag;
      if (this.colors.Fuhpk() && this.colorMode.getValue() == ClickGuiModule.ColorMode.Custom) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final ColorSetting secondColor = this.register(new ColorSetting("SecondColor", new Color(255, 0, 0, 255), () -> {
      boolean flag;
      if (this.colors.Fuhpk() && this.colorMode.getValue() == ClickGuiModule.ColorMode.Pulse) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method207(false));
   public final NumberSetting pulseSpeed = this.register(new NumberSetting("PulseSpeed", 1.1, 0.0, 5.0, 0.1, () -> {
      boolean flag;
      if (this.colors.Fuhpk() && this.colorMode.getValue() == ClickGuiModule.ColorMode.Pulse) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final NumberSetting counter = this.register(new NumberSetting("Counter", 14.0, 1.0, 50.0, () -> {
      boolean flag;
      if (this.colors.Fuhpk() && this.colorMode.getValue() == ClickGuiModule.ColorMode.Pulse) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final ColorSetting activeColor = this.register(new ColorSetting("ActiveColor", new Color(173, 208, 235, 255), () -> {
      boolean flag;
      if (this.colors.Fuhpk() && this.colorMode.getValue() == ClickGuiModule.ColorMode.Custom) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final ColorSetting hoverColor = this.register(new ColorSetting("HoverColor", new Color(50, 50, 50, 200), this.colors::Fuhpk));
   public final ColorSetting defaultColor = this.register(new ColorSetting("DefaultColor", new Color(0, 0, 0, 0), this.colors::Fuhpk));
   public final ColorSetting defaultTextColor = this.register(new ColorSetting("DefaultTextColor", new Color(220, 220, 220), this.colors::Fuhpk));
   public final ColorSetting enableTextColor = this.register(new ColorSetting("EnableTextColor", new Color(255, 255, 255), this.colors::Fuhpk));
   public final ColorSetting backGround = this.register(new ColorSetting("BackGround", new Color(30, 30, 30, 236), this.colors::Fuhpk).method207(false));
   public final ColorSetting tint = this.register(new ColorSetting("Tint", new Color(0, 112, 212, 36)).method206(false).method207(false));
   public final ColorSetting end = this.register(new ColorSetting("End", new Color(0, 0, 255, 50), () -> this.tint.g55D5fC));
   public double u8F3AEz2;
   private final Animation TPNN = new Animation();
   public static String initializationMarker = "";
   private int w4udi = -1;
   private ClickGuiModule.Ui dXOkCp9K = null;
   private static final Identifier field_7Rd37u5 = Identifier.of("frogclient", "clickgui_spectrum_lut");
   private NativeImage field_3D6W34o;
   private NativeImageBackedTexture l00Piv7;
   private int Dbr7 = -1;
   private double equrW3m5 = -1.0;
   private double Dx98jTj16 = -1.0;
   private float YK2HNWB36 = -1.0F;
   private int kHEv = -1;

   public ClickGuiModule() {
      super("ClickGui", ClientModule.Category.Client);
      this.setLocalizedName("点击界面");
      INSTANCE = this;
      Frog.EVENT_BUS.subscribe(new ClickGuiModule.FadeOut());
   }

   public static ClickGuiModule method613() {
      return INSTANCE;
   }

   public void DyfdmL4() {
      this.elements.setSilently(false);
      BooleanSetting booleansetting3 = this.elements;
      BooleanSetting booleansetting2;
      boolean flag;
      if (!this.elements.Fuhpk()) {
         BooleanSetting booleansetting = booleansetting3;
         flag = true;
         booleansetting2 = booleansetting;
      } else {
         BooleanSetting booleansetting1 = booleansetting3;
         flag = false;
         booleansetting2 = booleansetting1;
      }

      booleansetting2.method973(flag);
   }

   public void lTCAr() {
      this.colors.setSilently(false);
      BooleanSetting booleansetting3 = this.colors;
      BooleanSetting booleansetting2;
      boolean flag;
      if (!this.colors.Fuhpk()) {
         BooleanSetting booleansetting = booleansetting3;
         flag = true;
         booleansetting2 = booleansetting;
      } else {
         BooleanSetting booleansetting1 = booleansetting3;
         flag = false;
         booleansetting2 = booleansetting1;
      }

      booleansetting2.method973(flag);
   }

   public void method614() {
      this.recenterLayout.setSilently(false);
      this.gyPM();
   }

   private void method615() {
      ArrayList arraylist = Type050.method1179().method1189();
      int i = this.categoryWidth.getInt();
      int j = this.moduleButtonWidth.getInt();
      int k = Math.max(i, j);
      boolean flag = this.w4udi != k;
      this.w4udi = k;
      int l = k + 1;
      int i1 = arraylist.size();
      int j1 = 10;
      int k1 = 4;
      boolean flag1 = this.uI.getValue() == ClickGuiModule.Ui.Purple;
      if (flag1) {
         j1 = 9;
         k1 = 5;
      } else if (mc != null && mc.getWindow() != null) {
         int l1 = mc.getWindow().getScaledWidth();
         int i2 = mc.getWindow().getScaledHeight();
         int j2 = i1 * k + (i1 - 1);
         j1 = Math.round(((float)l1 - j2) / 2.0F);
         k1 = Math.round(i2 / 6.0F);
      }

      boolean flag2 = true;
      int j3 = Math.round(((float)k - j) / 2.0F);
      int k3 = j1 + j3;

      for (int k2 = 0; k2 < arraylist.size(); k2++) {
         Type032 type032 = (Type032)arraylist.get(k2);
         if (type032.method696() != k3 || type032.method699() != k1) {
            flag2 = false;
            break;
         }

         k3 += l;
      }

      boolean flag3 = flag && mc != null && mc.currentScreen instanceof Type050;
      int l3 = this.categoryBarHeight.getInt() + 5;
      int l2 = j1 + j3;

      for (int i3 = 0; i3 < arraylist.size(); i3++) {
         Type032 type0321 = (Type032)arraylist.get(i3);
         type0321.method704(j);
         type0321.method705(l3);
         if (flag2 || flag3 || flag1) {
            type0321.method698(l2);
            type0321.method701(k1);
            l2 += l;
         }

         for (GuiComponent guicomponent : type0321.method709()) {
            guicomponent.method705(this.moduleButtonHeight.getInt());
         }
      }
   }

   private void gyPM() {
      ArrayList arraylist = Type050.method1179().method1189();
      int i = this.categoryWidth.getInt();
      int j = this.moduleButtonWidth.getInt();
      int k = Math.max(i, j);
      int l = k + 1;
      int i1 = arraylist.size();
      int j1;
      int k1;
      if (this.uI.getValue() == ClickGuiModule.Ui.Purple) {
         j1 = 9;
         k1 = 5;
      } else {
         if (mc == null || mc.getWindow() == null) {
            return;
         }

         int l1 = mc.getWindow().getScaledWidth();
         int i2 = mc.getWindow().getScaledHeight();
         int j2 = i1 * k + (i1 - 1);
         j1 = Math.round(((float)l1 - j2) / 2.0F);
         k1 = Math.round(i2 / 6.0F);
      }

      int l2 = this.categoryBarHeight.getInt() + 5;
      int i3 = Math.round(((float)k - j) / 2.0F);
      int j3 = j1 + i3;

      for (int k2 = 0; k2 < arraylist.size(); k2++) {
         Type032 type032 = (Type032)arraylist.get(k2);
         type032.method704(j);
         type032.method705(l2);
         type032.method698(j3);
         type032.method701(k1);
         j3 += l;

         for (GuiComponent guicomponent : type032.method709()) {
            guicomponent.method705(this.moduleButtonHeight.getInt());
         }
      }
   }

   @Override
   public void onEnable() {
      if (isClientUnavailable()) {
         this.disable();
      } else {
         if (!"GOUTOURENNIMASILECAONIMA".equals(initializationMarker)) {
            throw new IllegalStateException("Client initialization check failed");
         }

         this.method627();
         this.dXOkCp9K = this.uI.getValue();
         this.jzlPi0();
         if (this.guiSound.getValue() && mc.getSoundManager() != null) {
            mc.getSoundManager().play(PositionedSoundInstance.master(HoverSoundModule.Qh7Vr, this.soundPitch.getFloat()));
         }

         this.method615();
         mc.setScreen(Type050.method1179());
      }
   }

   @Override
   public void onDisable() {
      Frog.save();
      if (mc.currentScreen instanceof Type050) {
         mc.currentScreen.close();
      }

      if (this.guiSound.getValue() && mc.getSoundManager() != null) {
         mc.getSoundManager().play(PositionedSoundInstance.master(HoverSoundModule.Qh7Vr, this.soundPitch.getFloat()));
      }

      if (mc != null && this.l00Piv7 != null) {
         mc.getTextureManager().destroyTexture(field_7Rd37u5);
         this.l00Piv7 = null;
      }

      if (this.field_3D6W34o != null) {
         this.field_3D6W34o.close();
         this.field_3D6W34o = null;
      }

      this.Dbr7 = -1;
   }

   @EventHandler
   public void method17(Type014 var1) {
      this.jzlPi0();
      if (!(mc.currentScreen instanceof Type050)) {
         this.disable();
      }
   }

   @EventHandler
   public void method616(Record055 var1) {
      if (mc != null && mc.currentScreen instanceof Type050) {
         this.gyPM();
      }
   }

   public void jzlPi0() {
      GuiButton.XiLYIAJ = this.hoverColor.getValue().getRGB();
      GuiButton.Bdw137Bs6 = this.defaultTextColor.getValue().getRGB();
      GuiButton.field_8B9g7KFl = this.defaultColor.getValue().getRGB();
      GuiButton.O47L0QMcm = this.enableTextColor.getValue().getRGB();
   }

   public Identifier method617() {
      return field_7Rd37u5;
   }

   public int method618() {
      return this.Dbr7;
   }

   public void method619(int var1) {
      if (var1 > 0 && mc != null) {
         long i = System.currentTimeMillis();
         double d0 = this.rainbowSpeed.getValue();
         double d1 = this.delay.getValue();
         float f = this.saturation.getFloat() / 255.0F;
         boolean flag2;
         if (d0 == this.equrW3m5 && d1 == this.Dx98jTj16 && f == this.YK2HNWB36) {
            flag2 = false;
         } else {
            flag2 = true;
         }

         boolean flag = flag2;
         boolean flag3;
         if (this.kHEv != var1) {
            flag3 = true;
         } else {
            flag3 = false;
         }

         boolean flag1 = flag3;
         if (flag1 || this.l00Piv7 == null || this.field_3D6W34o == null) {
            this.method620(var1);
            flag = true;
         }

         if (this.l00Piv7 != null && this.field_3D6W34o != null && this.Dbr7 > 0) {
            if (flag) {
               this.equrW3m5 = d0;
               this.Dx98jTj16 = d1;
               this.YK2HNWB36 = f;
               this.kHEv = var1;
               int j = this.Dbr7;

               for (int k = 0; k < j; k++) {
                  double d2 = k * 0.25;
                  double d3 = Math.ceil((i * d0 + d2 * d1) / 20.0);
                  int l = Color.getHSBColor((float)(d3 % 360.0 / 360.0), f, 1.0F).getRGB();
                  this.field_3D6W34o.setColor(0, k, method621(l));
               }

               if (RenderSystem.isOnRenderThread()) {
                  this.l00Piv7.upload();
               } else {
                  RenderSystem.recordRenderCall(() -> this.l00Piv7.upload());
               }
            }
         }
      }
   }

   private void method620(int var1) {
      if (mc != null) {
         if (this.l00Piv7 != null) {
            mc.getTextureManager().destroyTexture(field_7Rd37u5);
            this.l00Piv7 = null;
         }

         if (this.field_3D6W34o != null) {
            this.field_3D6W34o.close();
            this.field_3D6W34o = null;
         }

         this.Dbr7 = var1;
         this.field_3D6W34o = new NativeImage(Format.RGBA, 1, var1, false);
         this.l00Piv7 = new NativeImageBackedTexture(this.field_3D6W34o);
         if (RenderSystem.isOnRenderThread()) {
            this.l00Piv7.upload();
            mc.getTextureManager().registerTexture(field_7Rd37u5, this.l00Piv7);
         } else {
            RenderSystem.recordRenderCall(() -> {
               this.l00Piv7.upload();
               mc.getTextureManager().registerTexture(field_7Rd37u5, this.l00Piv7);
            });
         }
      }
   }

   private static int method621(int var0) {
      int i = var0 >> 24 & 0xFF;
      int j = var0 >> 16 & 0xFF;
      int k = var0 >> 8 & 0xFF;
      int l = var0 & 0xFF;
      return i << 24 | l << 16 | k << 8 | j;
   }

   public Color method75() {
      return this.method76(0.0);
   }

   public Color method76(double var1) {
      return this.method624(this.firstColor.getValue(), var1);
   }

   public Color method622() {
      return this.method623(0.0);
   }

   public Color method623(double var1) {
      return this.method624(this.activeColor.getValue(), var1);
   }

   private Color method624(Color var1, double var2) {
      return this.colorMode.getValue() == ClickGuiModule.ColorMode.Custom ? var1 : this.method625(var2);
   }

   private Color method625(double var1) {
      if (this.colorMode.getValue() == ClickGuiModule.ColorMode.Pulse) {
         return this.secondColor.g55D5fC
            ? ColorUtil.method521(this.firstColor.getValue(), this.secondColor.getValue(), var1, this.counter.getInt(), this.pulseSpeed.getValue())
            : ColorUtil.method522(this.firstColor.getValue(), var1, this.counter.getInt(), this.pulseSpeed.getValue());
      }

      if (this.colorMode.getValue() != ClickGuiModule.ColorMode.Rainbow && this.colorMode.getValue() != ClickGuiModule.ColorMode.Spectrum) {
         return this.firstColor.getValue();
      }

      double d0 = Math.ceil((System.currentTimeMillis() * this.rainbowSpeed.getValue() + var1 * this.delay.getValue()) / 20.0);
      return Color.getHSBColor((float)(d0 % 360.0 / 360.0), this.saturation.getFloat() / 255.0F, 1.0F);
   }

   public void A3b5mhqG() {
      ClickGuiModule.BackgroundStyle clickguimodule$backgroundstyle = this.backgroundStyle.getValue();
      if (clickguimodule$backgroundstyle == null) {
         clickguimodule$backgroundstyle = ClickGuiModule.BackgroundStyle.Dark;
      }

      if (clickguimodule$backgroundstyle == ClickGuiModule.BackgroundStyle.Dark) {
         this.backGround.setValue(new Color(30, 30, 30, 236));
         this.backGround.g55D5fC = true;
         this.backgroundAlpha.setValue(236.0);
      } else {
         if (clickguimodule$backgroundstyle == ClickGuiModule.BackgroundStyle.Transparent) {
            this.backGround.g55D5fC = false;
            this.defaultColor.setValue(new Color(0, 0, 0, 50));
            this.backgroundAlpha.setValue(0.0);
         }
      }
   }

   public void method626() {
      this.fre9();
      this.jzlPi0();
      this.method615();
      this.gyPM();
   }

   public void V8sxcw() {
      ClickGuiModule.Ui clickguimodule$ui = this.uI.getValue();
      if (clickguimodule$ui != this.dXOkCp9K) {
         this.dXOkCp9K = clickguimodule$ui;
         this.fre9();
         this.jzlPi0();
         this.method615();
         this.gyPM();
      }
   }

   private void fre9() {
      this.method627();
   }

   private void method627() {
      this.firstColor.setValue(new Color(189, 153, 255));
      this.activeColor.setValue(new Color(189, 153, 255, 115));
      this.hoverColor.setValue(new Color(189, 153, 255, 42));
      this.defaultColor.setValue(new Color(189, 153, 255, 42));
      this.defaultTextColor.setValue(new Color(249, 244, 255));
      this.enableTextColor.setValue(new Color(221, 201, 255));
      this.backGround.setValue(new Color(2, 0, 8));
      this.backGround.g55D5fC = true;
      this.colorMode.setValue(ClickGuiModule.ColorMode.Custom);
      this.firstColor.JD4fEM07 = false;
      this.activeColor.JD4fEM07 = false;
      this.tint.JD4fEM07 = false;
      this.end.JD4fEM07 = false;
      this.tint.g55D5fC = true;
      this.tint.setValue(new Color(96, 62, 77, 37));
      this.end.setValue(new Color(0, 0, 0, 0));
      this.secondColor.g55D5fC = false;
      this.line.setValue(true);
      this.gear.g55D5fC = true;
      this.gear.setValue(new Color(255, 255, 255));
      this.expandIcon.setValue(ClickGuiModule.ExpandIcon.PlusMinus);
      this.alpha.setValue(115.0);
      this.hoverAlpha.setValue(115.0);
      this.topAlpha.setValue(115.0);
      this.backgroundAlpha.setValue(119.0);
      this.categoryWidth.setValue(98.0);
      this.moduleButtonWidth.setValue(98.0);
      this.categoryBarHeight.setValue(14.0);
      this.moduleButtonHeight.setValue(13.0);
   }

   public void method628() {
      ClickGuiModule.Style clickguimodule$style = this.style.getValue();
      if (clickguimodule$style == null) {
         clickguimodule$style = ClickGuiModule.Style.Static;
      }

      this.firstColor.setValue(new Color(0, 120, 212));
      this.activeColor.setValue(new Color(0, 120, 212));
      this.hoverColor.setValue(new Color(50, 50, 50, 200));
      this.defaultColor.setValue(new Color(30, 30, 30, 236));
      this.defaultTextColor.setValue(new Color(220, 220, 220));
      this.enableTextColor.setValue(new Color(255, 255, 255));
      this.backGround.setValue(new Color(30, 30, 30, 236));
      this.backGround.g55D5fC = true;
      this.firstColor.JD4fEM07 = false;
      this.activeColor.JD4fEM07 = false;
      this.tint.JD4fEM07 = false;
      this.end.JD4fEM07 = false;
      this.alpha.setValue(150.0);
      this.hoverAlpha.setValue(220.0);
      this.topAlpha.setValue(210.0);
      this.backgroundAlpha.setValue(236.0);
      if (clickguimodule$style == ClickGuiModule.Style.Static) {
         this.colors.setSilently(false);
         this.colors.method973(false);
         this.colorMode.setValue(ClickGuiModule.ColorMode.Custom);
         this.tint.g55D5fC = true;
         this.tint.JD4fEM07 = false;
         this.tint.setValue(new Color(0, 120, 212, 36));
         this.end.JD4fEM07 = false;
         this.end.setValue(new Color(0, 0, 255, 50));
         this.secondColor.g55D5fC = false;
         this.A3b5mhqG();
      } else {
         this.colors.setSilently(true);
         this.colors.method973(true);
         if (clickguimodule$style == ClickGuiModule.Style.RainbowDelay) {
            this.colorMode.setValue(ClickGuiModule.ColorMode.Rainbow);
            this.rainbowSpeed.setValue(1.0);
            this.saturation.setValue(210.0);
            this.delay.setValue(50.0);
            this.defaultTextColor.setValue(new Color(255, 255, 255));
            this.tint.g55D5fC = true;
            this.tint.JD4fEM07 = true;
            this.end.JD4fEM07 = false;
            this.end.setValue(new Color(255, 255, 255, 50));
            this.secondColor.g55D5fC = false;
            this.A3b5mhqG();
         } else if (clickguimodule$style == ClickGuiModule.Style.SimpleRainbow) {
            this.colorMode.setValue(ClickGuiModule.ColorMode.Custom);
            this.firstColor.JD4fEM07 = true;
            this.activeColor.JD4fEM07 = true;
            this.tint.g55D5fC = true;
            this.tint.JD4fEM07 = true;
            this.end.JD4fEM07 = false;
            this.end.setValue(new Color(255, 255, 255, 50));
            this.secondColor.g55D5fC = false;
            this.A3b5mhqG();
         } else if (clickguimodule$style == ClickGuiModule.Style.Spectrum) {
            this.colorMode.setValue(ClickGuiModule.ColorMode.Spectrum);
            this.rainbowSpeed.setValue(1.0);
            this.saturation.setValue(210.0);
            this.delay.setValue(50.0);
            this.tint.g55D5fC = true;
            this.tint.JD4fEM07 = true;
            this.end.JD4fEM07 = false;
            this.end.setValue(new Color(255, 255, 255, 50));
            this.secondColor.g55D5fC = false;
            this.A3b5mhqG();
         } else {
            if (clickguimodule$style == ClickGuiModule.Style.Pulse) {
               this.colorMode.setValue(ClickGuiModule.ColorMode.Pulse);
               this.pulseSpeed.setValue(1.15);
               this.counter.setValue(14.0);
               this.firstColor.setValue(new Color(0, 120, 212));
               this.activeColor.setValue(new Color(0, 120, 212));
               this.secondColor.setValue(new Color(255, 0, 0, 255));
               this.secondColor.g55D5fC = true;
               this.tint.g55D5fC = true;
               this.tint.JD4fEM07 = false;
               this.tint.setValue(new Color(0, 120, 212, 36));
               this.end.JD4fEM07 = false;
               this.end.setValue(new Color(255, 0, 0, 24));
               this.A3b5mhqG();
            }
         }
      }
   }

   public Color method629(int var1) {
      return this.method625(var1);
   }

   public enum BackgroundStyle {
      Dark,
      Transparent;
   }

   public enum BlurType {
      Box,
      Tent,
      Gaussian,
      Kawase,
      Radial,
      Cross,
      Wide,
      Bokeh;
   }

   public enum ColorMode {
      Custom,
      Pulse,
      Rainbow,
      Spectrum;
   }

   public enum ExpandIcon {
      PlusMinus,
      Chevron,
      Gear;
   }

   public class FadeOut {
      @EventHandler(priority = -99999)
      public void method1105(Type080 var1) {
         if (ClickGuiModule.this.fade.getValue()) {
            if (ClickGuiModule.this.u8F3AEz2 > 0.0 || ClickGuiModule.this.isEnabled()) {
               Animation animation3 = ClickGuiModule.this.TPNN;
               Animation animation2;
               double d1;
               if (ClickGuiModule.this.isEnabled()) {
                  Animation animation = animation3;
                  d1 = 1.0;
                  animation2 = animation;
               } else {
                  Animation animation1 = animation3;
                  d1 = 0.0;
                  animation2 = animation1;
               }

               double d0 = animation2.method1843(d1, ClickGuiModule.this.length.getInt(), ClickGuiModule.this.easing.getValue());
               ClickGuiModule.this.u8F3AEz2 = Math.max(0.0, Math.min(1.0, d0));
            }

            if (ClickGuiModule.this.u8F3AEz2 > 0.0 && !(ClientAccess.mc.currentScreen instanceof Type050)) {
               var1.CgwUv.getMatrices().push();
               var1.CgwUv.getMatrices().translate(0.0F, 0.0F, 5000.0F);
               Type050.method1179().render(var1.CgwUv, 0, 0, var1.W169);
               var1.CgwUv.getMatrices().pop();
            }
         } else {
            ClickGuiModule.this.u8F3AEz2 = 1.0;
         }
      }
   }

   public enum SnowShape {
      Snowflake,
      Circle;
   }

   public enum Style {
      Static,
      RainbowDelay,
      SimpleRainbow,
      Spectrum,
      Pulse;
   }

   public enum Ui {
      Purple;
   }
}
