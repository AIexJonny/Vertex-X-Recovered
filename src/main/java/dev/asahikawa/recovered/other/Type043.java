package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.Animation;
import dev.asahikawa.recovered.AutoEzSetting;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.Easing;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.GuiButton;
import dev.asahikawa.recovered.GuiComponent;
import dev.asahikawa.recovered.KeybindSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Setting;
import dev.asahikawa.recovered.StringSetting;
import dev.asahikawa.recovered.module.ClickGuiModule;
import dev.asahikawa.recovered.module.HoverSoundModule;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.math.RotationAxis;

public class Type043 extends GuiButton {
   private final ClientModule field_2fnx;
   private List<GuiComponent> field_4J2OWvP = new ArrayList<>();
   public boolean field_1X6co2Vs;
   public double j5kI0xkH;
   public final Animation field_22n56b = new Animation();
   private final Animation field_176LC6 = new Animation();
   private final Animation BZ5sBiSjG = new Animation();
   private final HashMap<BooleanSetting, Animation> field_8z393dn1X = new HashMap<>();
   private boolean VUaRVzvw;

   public Type043(ClientModule var1) {
      super(var1.getName());
      this.field_2fnx = var1;
      this.method888();
   }

   public void method888() {
      ArrayList arraylist = new ArrayList();

      for (Setting setting : this.field_2fnx.getSettings()) {
         if (setting instanceof BooleanSetting booleansetting) {
            arraylist.add(new Type018(booleansetting));
         }

         if (setting instanceof KeybindSetting keybindsetting) {
            arraylist.add(new Type037(keybindsetting));
         }

         if (setting instanceof StringSetting stringsetting) {
            arraylist.add(new Type041(stringsetting));
         }

         if (setting instanceof NumberSetting numbersetting) {
            arraylist.add(new Type074(numbersetting));
         }

         if (setting instanceof EnumSetting enumsetting) {
            arraylist.add(new Type065(enumsetting));
         }

         if (setting instanceof AutoEzSetting autoezsetting) {
            arraylist.add(new Type023(autoezsetting));
         }

         if (setting instanceof ColorSetting colorsetting) {
            arraylist.add(new Type017(colorsetting));
         }
      }

      this.field_4J2OWvP = arraylist;
   }

   private void method889(DrawContext var1, String var2, long var3, int var5, float var6) {
      float f3 = Float.intBitsToFloat((int)(var3 >> 32));
      float var4 = Float.intBitsToFloat((int)var3);
      float f2 = f3;
      if (var6 <= 0.01F) {
         this.method717(var2, f2, var4, var5);
      } else {
         float f = 1.0F + 0.035F * var6;
         float f1 = var4 + this.method739() / 2.0F;
         var1.getMatrices().push();
         var1.getMatrices().translate(f2, f1, 0.0);
         var1.getMatrices().scale(f, f, 1.0F);
         var1.getMatrices().translate(-f2, -f1, 0.0);
         this.method1037(var2, f2, var4, var5, true);
         var1.getMatrices().pop();
      }
   }

   private float xgUYAXiuD() {
      double d0 = this.Asxg1116();
      return d0 <= 0.0 ? 0.0F : (float)Math.max(0.0, Math.min(1.0, this.j5kI0xkH / d0));
   }

   private void method890(String var1, String var2, long var3, int var5, float var6) {
      float f3 = Float.intBitsToFloat((int)(var3 >> 32));
      float var4 = Float.intBitsToFloat((int)var3);
      float f2 = f3;
      int i = var5 >>> 24 & 0xFF;
      float f = var6 < 0.5F ? 1.0F - var6 * 2.0F : 0.0F;
      float f1 = var6 < 0.5F ? 0.0F : (var6 - 0.5F) * 2.0F;
      if (f > 0.01F) {
         this.method717(var1, f2, var4, ColorUtil.method520(var5, Math.round(i * f)));
      }

      if (f1 > 0.01F) {
         this.method717(var2, f2, var4, ColorUtil.method520(var5, Math.round(i * f1)));
      }
   }

   @Override
   public void method380() {
      for (GuiComponent guicomponent : this.field_4J2OWvP) {
         guicomponent.method380();
      }
   }

   @Override
   public void method378(DrawContext var1, int var2, int var3, float var4) {
      boolean flag = this.method1290(var2, var3);
      if (flag && !this.field_2fnx.method1296().isEmpty()) {
         Type050.V8sxcw(this.field_2fnx.method1296());
      }

      if (flag && !this.VUaRVzvw && mc.currentScreen instanceof Type050) {
         HoverSoundModule.sqiVJHQ7n();
      }

      this.VUaRVzvw = flag;
      boolean flag1 = this.WJ7R();
      double d0 = this.field_176LC6.method1843(flag ? 1.0 : 0.0, 100L, Easing.CubicInOut);
      double d1 = this.BZ5sBiSjG.method1843(flag1 ? 1.0 : 0.0, 160L, Easing.CubicInOut);
      double d2 = this.method692();
      Color color = ClickGuiModule.method613().defaultColor.getValue();
      Color color1 = ClickGuiModule.method613().hoverColor.getValue();
      Color color2 = color;
      float f = this.Hp1TqA - 0.5F;
      float f1 = 0.0F;
      float f2 = (float)Math.max(0.0, Math.min(1.0, d1));
      float f3 = this.trZf * f2;
      if (ClickGuiModule.method613().colorMode.getValue() == ClickGuiModule.ColorMode.Spectrum) {
         DrawUtil.method551(var1.getMatrices(), this.FqxwxK7, this.h93pkM0Wz, this.trZf, f, color2);
         if (f3 > 0.01F) {
            DrawUtil.method554(
               var1.getMatrices(),
               this.FqxwxK7,
               this.h93pkM0Wz,
               f3,
               f,
               ClickGuiModule.method613().method617(),
               ClickGuiModule.method613().method618(),
               ClickGuiModule.method613().topAlpha.getInt()
            );
         }
      } else {
         Color color3 = ClickGuiModule.method613().activeColor.getValue();
         method1288(var1, this.FqxwxK7, this.h93pkM0Wz, this.trZf, f, f2, color2, color3);
      }

      float f28 = this.method1038(this.h93pkM0Wz, this.Hp1TqA - 0.5F);
      boolean flag2 = flag && InputUtil.isKeyPressed(mc.getWindow().getHandle(), 340);
      String s = flag2 ? "Reset Default" : this.field_2fnx.getDisplayName();
      int i = flag2 ? O47L0QMcm : (this.WJ7R() ? O47L0QMcm : Bdw137Bs6);
      float f36 = this.FqxwxK7 + 2.3F;
      float f21 = (float)d0;
      int l4 = i;
      float f20 = f28;
      float f19 = f36;
      String s1 = s;
      DrawContext drawcontext = var1;
      this.method889(drawcontext, s1, (long)Float.floatToRawIntBits(f19) << 32 | Float.floatToRawIntBits(f20) & 4294967295L, l4, f21);
      if (ClickGuiModule.method613().gear.g55D5fC) {
         float f4 = this.xgUYAXiuD();
         int j = ClickGuiModule.method613().gear.getValue().getRGB();
         switch ((ClickGuiModule.ExpandIcon)ClickGuiModule.method613().expandIcon.getValue()) {
            case PlusMinus:
               f36 = this.FqxwxK7 + this.trZf - 8.0F;
               float f24 = f4;
               int i5 = j;
               float f23 = f28;
               float f22 = f36;
               String s3 = "-";
               String s2 = "+";
               this.method890(s2, s3, (long)Float.floatToRawIntBits(f22) << 32 | Float.floatToRawIntBits(f23) & 4294967295L, i5, f24);
               break;
            case Chevron:
               f36 = this.FqxwxK7 + this.trZf - 8.0F;
               float f27 = f4;
               int j5 = j;
               float f26 = f28;
               float f25 = f36;
               String s5 = "v";
               String s4 = ">";
               this.method890(s4, s5, (long)Float.floatToRawIntBits(f25) << 32 | Float.floatToRawIntBits(f26) & 4294967295L, j5, f27);
               break;
            case Gear:
               if (FontManager.m12h1pRj != null) {
                  float f5 = FontManager.m12h1pRj.getWidth("d");
                  float f6 = FontManager.m12h1pRj.getFontHeight("d");
                  float f7 = this.FqxwxK7 + this.trZf - f1;
                  float f8 = this.h93pkM0Wz + f / 2.0F;
                  float f9 = f7 - f5 / 2.0F;
                  float f10 = f8 - f6 / 2.0F;
                  if (f4 > 0.001F) {
                     float f11 = (float)(System.currentTimeMillis() % 2000L) / 2000.0F * 360.0F * f4;
                     var1.getMatrices().push();
                     var1.getMatrices().translate(f7, f8, 0.0F);
                     var1.getMatrices().multiply(RotationAxis.POSITIVE_Z.rotationDegrees(f11));
                     FontManager.m12h1pRj.drawString(var1.getMatrices(), "d", -f5 / 2.0F, -f6 / 2.0F, j);
                     var1.getMatrices().pop();
                  } else {
                     FontManager.m12h1pRj.drawString(var1.getMatrices(), "d", f9, f10, j);
                  }
               }
         }
      }

      if (this.field_1X6co2Vs || this.j5kI0xkH > 0.0) {
         double d7 = this.Asxg1116();
         double d8 = Math.max(0.0, Math.min(this.j5kI0xkH, d7));
         float f29 = d7 <= 0.0 ? 0.0F : (float)(d8 / d7);
         if (this.field_1X6co2Vs && f29 < 0.9F) {
            for (GuiComponent guicomponent3 : this.field_4J2OWvP) {
               if (guicomponent3 instanceof Type074) {
                  ((Type074)guicomponent3).method1621();
               }
            }
         }

         float f30 = (1.0F - f29) * 6.0F;
         if (ClickGuiModule.method613().line.getValue() && d8 > 0.01) {
            float f31 = this.h93pkM0Wz + this.Hp1TqA - 0.5F;
            float f33 = (float)(this.h93pkM0Wz + this.Hp1TqA + d8 - 0.5);
            float f34 = (float)(this.h93pkM0Wz + this.Hp1TqA + d8 - 0.7F);
            double d3 = 0.25;
            float f12 = 1.0F;
            float f13 = this.FqxwxK7 + 0.6F;
            float f14 = this.FqxwxK7 + this.trZf - 0.6F;
            int k = Math.min(160, ClickGuiModule.method613().topAlpha.getInt());
            if (ClickGuiModule.method613().colorMode.getValue() == ClickGuiModule.ColorMode.Spectrum) {
               DrawUtil.method554(
                  var1.getMatrices(), f13, f31, f12, f33 - f31, ClickGuiModule.method613().method617(), ClickGuiModule.method613().method618(), k
               );
               DrawUtil.method554(
                  var1.getMatrices(), f14 - f12, f31, f12, f33 - f31, ClickGuiModule.method613().method617(), ClickGuiModule.method613().method618(), k
               );
            } else {
               float f15 = 2.0F;
               DrawUtil.method553(
                  var1.getMatrices(), f13, f31, f12, f33 - f31, f15, var3x -> ColorUtil.method520(ClickGuiModule.method613().method76(var3x * d3).getRGB(), k)
               );
               DrawUtil.method553(
                  var1.getMatrices(),
                  f14 - f12,
                  f31,
                  f12,
                  f33 - f31,
                  f15,
                  var3x -> ColorUtil.method520(ClickGuiModule.method613().method76(var3x * d3).getRGB(), k)
               );
            }

            int j6 = ColorUtil.method520(ClickGuiModule.method613().method76(f33 * d3).getRGB(), k);
            DrawUtil.method541(var1.getMatrices(), f13, f34 - f12, f14, f34, j6);
         }

         float f32 = this.Hp1TqA + 2;
         List list = this.field_2fnx.getSettings();
         int k5 = 0;

         while (k5 < this.field_4J2OWvP.size() && k5 < list.size()) {
            Setting setting = (Setting)list.get(k5);
            GuiComponent guicomponent = this.field_4J2OWvP.get(k5);
            guicomponent.method705(this.Hp1TqA);
            double d9 = guicomponent.lTCAr();
            if (d9 <= 0.01 && guicomponent.method706()) {
               k5++;
            } else {
               guicomponent.method1035(this.FqxwxK7 + 1.0F, this.h93pkM0Wz + f32 + f30);
               guicomponent.method704(this.trZf - 9);
               if (setting instanceof BooleanSetting && ((BooleanSetting)setting).method1829()) {
                  guicomponent.method378(var1, var2, var3, var4);
                  f32 += (float)(d9 + 2.0);
                  BooleanSetting booleansetting = (BooleanSetting)setting;
                  double d10 = this.method895(booleansetting);
                  int l6 = k5 + 1;

                  while (l6 < list.size() && this.method896(booleansetting, (Setting)list.get(l6))) {
                     l6++;
                  }

                  double d4 = 0.0;

                  for (int i1 = k5 + 1; i1 < l6 && i1 < this.field_4J2OWvP.size(); i1++) {
                     if (this.method897(booleansetting, (Setting)list.get(i1))) {
                        GuiComponent guicomponent1 = this.field_4J2OWvP.get(i1);
                        guicomponent1.method705(this.Hp1TqA);
                        double d5 = guicomponent1.lTCAr();
                        if (!(d5 <= 0.01) || !guicomponent1.method706()) {
                           d4 += d5 + 2.0;
                        }
                     }
                  }

                  double d11 = d4 * d10;
                  if (d11 > 0.01) {
                     float f35 = (1.0F - (float)d10) * 6.0F;
                     float f16 = this.h93pkM0Wz + f32 + f30 + f35;
                     float f17 = this.FqxwxK7 + 2.0F;
                     int j1 = this.trZf - 11;
                     int k1 = (int)f17 - 1;
                     int l1 = (int)f16 - 1;
                     int i2 = (int)(f17 + j1 + 8.0F) + 1;
                     int j2 = (int)Math.round(f16 + d11) + 1;
                     var1.enableScissor(k1, l1, i2, j2);
                     float f18 = f16;

                     for (int k2 = k5 + 1; k2 < l6 && k2 < this.field_4J2OWvP.size(); k2++) {
                        if (this.method897(booleansetting, (Setting)list.get(k2))) {
                           GuiComponent guicomponent2 = this.field_4J2OWvP.get(k2);
                           guicomponent2.method705(this.Hp1TqA);
                           double d6 = guicomponent2.lTCAr();
                           if (!(d6 <= 0.01) || !guicomponent2.method706()) {
                              guicomponent2.method1035(f17, f18);
                              guicomponent2.method704(j1);
                              if (d6 < guicomponent2.method385() - 0.01) {
                                 int l2 = (int)guicomponent2.D0383() - 1;
                                 int i3 = (int)guicomponent2.gyPM() - 1;
                                 int j3 = (int)(guicomponent2.D0383() + guicomponent2.method703() + 7.0F) + 1;
                                 int k3 = (int)(guicomponent2.gyPM() + d6) + 1;
                                 int l3 = Math.max(k1, l2);
                                 int i4 = Math.max(l1, i3);
                                 int j4 = Math.min(i2, j3);
                                 int k4 = Math.min(j2, k3);
                                 if (j4 > l3 && k4 > i4) {
                                    var1.enableScissor(l3, i4, j4, k4);
                                    guicomponent2.method378(var1, var2, var3, var4);
                                    var1.disableScissor();
                                 }
                              } else {
                                 guicomponent2.method378(var1, var2, var3, var4);
                              }

                              f18 += (float)(d6 + 2.0);
                           }
                        }
                     }

                     var1.disableScissor();
                  }

                  f32 += (float)d11;
                  k5 = l6;
               } else {
                  if (d9 < guicomponent.method385() - 0.01) {
                     int l5 = (int)guicomponent.D0383() - 1;
                     int i6 = (int)guicomponent.gyPM() - 1;
                     int k6 = (int)(guicomponent.D0383() + guicomponent.method703() + 7.0F) + 1;
                     int l = (int)(guicomponent.gyPM() + d9) + 1;
                     var1.enableScissor(l5, i6, k6, l);
                     guicomponent.method378(var1, var2, var3, var4);
                     var1.disableScissor();
                  } else {
                     guicomponent.method378(var1, var2, var3, var4);
                  }

                  f32 += (float)(d9 + 2.0);
                  k5++;
               }
            }
         }
      }
   }

   @Override
   public void method379(int var1, int var2, int var3) {
      if (var3 == 0 && this.method1290(var1, var2) && InputUtil.isKeyPressed(mc.getWindow().getHandle(), 340)) {
         this.method892();
         method1036();
      } else if (var3 == 0 && this.method1290(var1, var2) && ClickGuiModule.method613().gear.g55D5fC && var1 >= this.FqxwxK7 + this.trZf - 11.0F) {
         Type043 type0432;
         boolean flag;
         if (!this.field_1X6co2Vs) {
            Type043 type043 = this;
            flag = true;
            type0432 = type043;
         } else {
            Type043 type0431 = this;
            flag = false;
            type0432 = type0431;
         }

         type0432.field_1X6co2Vs = flag;
         if (this.field_1X6co2Vs) {
            for (GuiComponent guicomponent2 : this.field_4J2OWvP) {
               if (guicomponent2 instanceof Type074) {
                  ((Type074)guicomponent2).method1621();
               }
            }
         }

         if (!HoverSoundModule.method1314()) {
            method1036();
         }
      } else {
         super.method379(var1, var2, var3);
         if (!this.field_4J2OWvP.isEmpty()) {
            if (var3 == 1 && this.method1290(var1, var2)) {
               Type043 type0435;
               boolean flag1;
               if (!this.field_1X6co2Vs) {
                  Type043 type0433 = this;
                  flag1 = true;
                  type0435 = type0433;
               } else {
                  Type043 type0434 = this;
                  flag1 = false;
                  type0435 = type0434;
               }

               type0435.field_1X6co2Vs = flag1;
               if (this.field_1X6co2Vs) {
                  for (GuiComponent guicomponent : this.field_4J2OWvP) {
                     if (guicomponent instanceof Type074) {
                        ((Type074)guicomponent).method1621();
                     }
                  }
               }

               if (!HoverSoundModule.method1314()) {
                  method1036();
               }
            }

            if (this.field_1X6co2Vs && this.xgUYAXiuD() >= 0.99F) {
               for (GuiComponent guicomponent1 : this.field_4J2OWvP) {
                  if (!guicomponent1.method706()) {
                     guicomponent1.method379(var1, var2, var3);
                  }
               }
            }
         }
      }
   }

   @Override
   public void method693(char var1, int var2) {
      super.method693(var1, var2);
      if (!this.field_4J2OWvP.isEmpty() && this.field_1X6co2Vs) {
         for (GuiComponent guicomponent : this.field_4J2OWvP) {
            if (!guicomponent.method706()) {
               guicomponent.method693(var1, var2);
            }
         }
      }
   }

   @Override
   public void method694(int var1) {
      super.method694(var1);
      if (!this.field_4J2OWvP.isEmpty() && this.field_1X6co2Vs) {
         for (GuiComponent guicomponent : this.field_4J2OWvP) {
            if (!guicomponent.method706()) {
               guicomponent.method694(var1);
            }
         }
      }
   }

   @Override
   protected void method891() {
      if (!HoverSoundModule.JXTh()) {
         super.method891();
      }
   }

   public int rowHeight() {
      return super.method385();
   }

   public double Asxg1116() {
      double d0 = 3.0;
      List list = this.field_2fnx.getSettings();
      int i = 0;

      while (i < this.field_4J2OWvP.size() && i < list.size()) {
         Setting setting = (Setting)list.get(i);
         GuiComponent guicomponent = this.field_4J2OWvP.get(i);
         guicomponent.method705(this.Hp1TqA);
         double d1 = guicomponent.lTCAr();
         if (d1 <= 0.01 && guicomponent.method706()) {
            i++;
         } else {
            d0 += d1 + 2.0;
            if (setting instanceof BooleanSetting && ((BooleanSetting)setting).method1829()) {
               BooleanSetting booleansetting = (BooleanSetting)setting;
               double d2 = this.method895(booleansetting);
               int j = i + 1;

               while (j < list.size() && this.method896(booleansetting, (Setting)list.get(j))) {
                  j++;
               }

               double d3 = 0.0;

               for (int k = i + 1; k < j && k < this.field_4J2OWvP.size(); k++) {
                  if (this.method897(booleansetting, (Setting)list.get(k))) {
                     GuiComponent guicomponent1 = this.field_4J2OWvP.get(k);
                     guicomponent1.method705(this.Hp1TqA);
                     double d4 = guicomponent1.lTCAr();
                     if (!(d4 <= 0.01) || !guicomponent1.method706()) {
                        d3 += d4 + 2.0;
                     }
                  }
               }

               d0 += d3 * d2;
               i = j;
            } else {
               i++;
            }
         }
      }

      return d0;
   }

   public int expandedHeight() {
      return (int)Math.round(this.Asxg1116());
   }

   private void method892() {
      for (Setting setting : this.field_2fnx.getSettings()) {
         this.method898(setting);
      }
   }

   public void method893(BooleanSetting var1) {
      boolean flag = var1.Fuhpk();

      for (Setting setting : this.field_2fnx.getSettings()) {
         if (setting != var1) {
            var1.method973(true);
            boolean flag1 = setting.isVisible();
            var1.method973(false);
            boolean flag2 = setting.isVisible();
            var1.method973(flag);
            if (flag1 && !flag2) {
               if (setting instanceof BooleanSetting booleansetting && booleansetting.method1829()) {
                  this.method893(booleansetting);
               }

               this.method898(setting);
            }
         }
      }
   }

   public void method894(EnumSetting<?> var1) {
      Enum oenum = var1.getValue();
      Enum[] aenum = (Enum[])oenum.getDeclaringClass().getEnumConstants();
      String s = oenum.name();
      var1.cry2dN3u(s);

      for (Setting setting : this.field_2fnx.getSettings()) {
         if (setting != var1) {
            var1.cry2dN3u(s);
            boolean flag = setting.isVisible();
            if (flag) {
               boolean flag1 = true;

               for (Enum oenum1 : aenum) {
                  var1.cry2dN3u(oenum1.name());
                  if (!setting.isVisible()) {
                     flag1 = false;
                     break;
                  }
               }

               var1.cry2dN3u(s);
               if (!flag1) {
                  if (setting instanceof BooleanSetting booleansetting && booleansetting.method1829()) {
                     this.method893(booleansetting);
                  }

                  this.method898(setting);
               }
            }
         }
      }

      var1.cry2dN3u(s);
   }

   private double method895(BooleanSetting var1) {
      Animation animation = this.field_8z393dn1X.get(var1);
      if (animation == null) {
         animation = new Animation();
         this.field_8z393dn1X.put(var1, animation);
      }

      Animation animation3;
      double d0;
      if (var1.Fuhpk()) {
         Animation animation1 = animation;
         d0 = 1.0;
         animation3 = animation1;
      } else {
         Animation animation2 = animation;
         d0 = 0.0;
         animation3 = animation2;
      }

      return animation3.method1843(d0, 200L, Easing.CubicInOut);
   }

   private boolean method896(BooleanSetting var1, Setting var2) {
      boolean flag = var1.Fuhpk();
      var1.method973(true);
      boolean flag1 = var2.isVisible();
      var1.method973(false);
      boolean flag2 = var2.isVisible();
      var1.method973(flag);
      boolean flag3;
      if (flag1 && !flag2) {
         flag3 = true;
      } else {
         flag3 = false;
      }

      return flag3;
   }

   private boolean method897(BooleanSetting var1, Setting var2) {
      boolean flag = var1.Fuhpk();
      var1.method973(true);
      boolean flag1 = var2.isVisible();
      var1.method973(flag);
      return flag1;
   }

   private void method898(Setting var1) {
      if (var1 instanceof BooleanSetting booleansetting) {
         booleansetting.setValue(booleansetting.getDefaultValue());
         if (booleansetting.method1829()) {
            booleansetting.method973(false);
         }
      } else if (var1 instanceof NumberSetting numbersetting) {
         numbersetting.setValue(numbersetting.getDefaultValue());
      } else if (var1 instanceof StringSetting stringsetting) {
         stringsetting.setValue(stringsetting.getDefaultValue());
      } else if (var1 instanceof KeybindSetting keybindsetting) {
         keybindsetting.setKey(keybindsetting.getDefaultKey());
         keybindsetting.method1798(false);
         keybindsetting.fre9(false);
         keybindsetting.field_7FYb = false;
      } else if (var1 instanceof EnumSetting enumsetting) {
         Enum oenum = enumsetting.getDefaultValue();
         enumsetting.cry2dN3u(oenum.name());
      } else if (var1 instanceof ColorSetting colorsetting) {
         colorsetting.setValue(colorsetting.method209());
         colorsetting.JD4fEM07 = colorsetting.method211();
         if (colorsetting.tTz6) {
            colorsetting.g55D5fC = colorsetting.method210();
         }
      } else {
         if (var1 instanceof AutoEzSetting) {
            ((AutoEzSetting)var1).P5BRdkx();
         }
      }
   }

   @Override
   public int method385() {
      if (this.field_1X6co2Vs) {
         int i = super.method385();

         for (GuiComponent guicomponent : this.field_4J2OWvP) {
            if (!guicomponent.method706()) {
               i += guicomponent.method385() + 1;
            }
         }

         return i + 2;
      } else {
         return super.method385();
      }
   }

   public ClientModule method899() {
      return this.field_2fnx;
   }

   @Override
   public void method391() {
      this.field_2fnx.toggle();
   }

   @Override
   public boolean WJ7R() {
      return this.field_2fnx.isEnabled();
   }
}
