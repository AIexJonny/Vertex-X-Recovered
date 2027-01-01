package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.Animation;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.Easing;
import dev.asahikawa.recovered.GuiButton;
import dev.asahikawa.recovered.module.ClickGuiModule;
import java.awt.Color;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.InputUtil;

public class Type018 extends GuiButton {
   private final BooleanSetting field_1H6Y;
   private final Animation siNc66Z8 = new Animation();

   public Type018(BooleanSetting var1) {
      super(var1.getName());
      this.field_1H6Y = var1;
      double d0 = var1.getValue() ? 1.0 : 0.0;
      this.siNc66Z8.NaS2 = d0;
      this.siNc66Z8.field_8z31PK63 = d0;
   }

   @Override
   public void method378(DrawContext var1, int var2, int var3, float var4) {
      boolean flag = this.method1290(var2, var3);
      this.method1287(flag, this.field_1H6Y);
      boolean flag1 = this.field_1H6Y.method1832();
      double d0 = this.method1284(flag);
      double d1 = this.siNc66Z8.method1843(this.WJ7R() ? 1.0 : 0.0, 160L, Easing.CubicInOut);
      double d2 = this.method692();
      int i = this.method1286(d0);
      Color color = this.method1285(d0);
      float f = this.trZf + 7.0F;
      float f1 = this.Hp1TqA - 0.5F;
      float f2 = f * (float)Math.max(0.0, Math.min(1.0, d1));
      if (!flag1) {
         if (ClickGuiModule.method613().colorMode.getValue() == ClickGuiModule.ColorMode.Spectrum) {
            DrawUtil.method541(var1.getMatrices(), this.FqxwxK7, this.h93pkM0Wz, this.FqxwxK7 + f, this.h93pkM0Wz + f1, color.getRGB());
            if (f2 > 0.01F) {
               DrawUtil.method554(
                  var1.getMatrices(), this.FqxwxK7, this.h93pkM0Wz, f2, f1, ClickGuiModule.method613().method617(), ClickGuiModule.method613().method618(), i
               );
            }
         } else {
            Color color1 = ClickGuiModule.method613().method76(d2);
            Color color2 = new Color(color1.getRed(), color1.getGreen(), color1.getBlue(), i);
            method1288(var1, this.FqxwxK7, this.h93pkM0Wz, f, f1, (float)d1, color, color2);
         }
      }

      float f4 = this.method1038(this.h93pkM0Wz, this.Hp1TqA - 0.5F);
      if (flag && InputUtil.isKeyPressed(mc.getWindow().getHandle(), 340) && !flag1) {
         this.method717("Reset Default", this.FqxwxK7 + 3.0F, f4, O47L0QMcm);
      } else {
         this.method717(this.field_1H6Y.method1828(), this.FqxwxK7 + 3.0F, f4, Bdw137Bs6);
      }

      if (this.field_1H6Y.method1829()) {
         String s = flag1 ? "..." : (this.field_1H6Y.Fuhpk() ? "-" : "+");
         float f3 = flag1 ? this.FqxwxK7 + this.trZf - 1.0F - this.method1039(s) : this.FqxwxK7 + this.trZf - 1.0F;
         this.method716(s, f3, f4, ClickGuiModule.method613().gear.getValue());
      }
   }

   @Override
   public void method380() {
      Type018 type0182;
      boolean flag;
      if (!this.field_1H6Y.isVisible()) {
         Type018 type018 = this;
         flag = true;
         type0182 = type018;
      } else {
         Type018 type0181 = this;
         flag = false;
         type0182 = type0181;
      }

      type0182.DyfdmL4(flag);
   }

   @Override
   public void method379(int var1, int var2, int var3) {
      if (this.field_1H6Y.method1832()) {
         if (this.method1290(var1, var2) && (var3 == 0 || var3 == 1)) {
            BooleanSetting booleansetting10 = this.field_1H6Y;
            BooleanSetting booleansetting2;
            boolean flag1;
            if (!this.field_1H6Y.Fuhpk()) {
               BooleanSetting booleansetting = booleansetting10;
               flag1 = true;
               booleansetting2 = booleansetting;
            } else {
               BooleanSetting booleansetting1 = booleansetting10;
               flag1 = false;
               booleansetting2 = booleansetting1;
            }

            booleansetting2.method973(flag1);
            method1036();
         }
      } else if (var3 == 0 && this.method1290(var1, var2) && InputUtil.isKeyPressed(mc.getWindow().getHandle(), 340)) {
         if (this.field_1H6Y.method1829()) {
            boolean flag = false;

            for (Type032 type032 : Type050.method1179().method1189()) {
               for (Type043 type043 : type032.method709()) {
                  if (type043.method899().getSettings().contains(this.field_1H6Y)) {
                     type043.method893(this.field_1H6Y);
                     flag = true;
                     break;
                  }
               }

               if (flag) {
                  break;
               }
            }
         }

         this.field_1H6Y.setValue(this.field_1H6Y.getDefaultValue());
         method1036();
      } else if (var3 == 0 && this.method1290(var1, var2) && this.field_1H6Y.method1829() && var1 >= this.FqxwxK7 + this.trZf - 7.0F) {
         BooleanSetting booleansetting9 = this.field_1H6Y;
         BooleanSetting booleansetting5;
         boolean flag2;
         if (!this.field_1H6Y.Fuhpk()) {
            BooleanSetting booleansetting3 = booleansetting9;
            flag2 = true;
            booleansetting5 = booleansetting3;
         } else {
            BooleanSetting booleansetting4 = booleansetting9;
            flag2 = false;
            booleansetting5 = booleansetting4;
         }

         booleansetting5.method973(flag2);
         method1036();
      } else {
         super.method379(var1, var2, var3);
         if (var3 == 1 && this.method1290(var1, var2)) {
            method1036();
            BooleanSetting booleansetting11 = this.field_1H6Y;
            BooleanSetting booleansetting8;
            boolean flag3;
            if (!this.field_1H6Y.Fuhpk()) {
               BooleanSetting booleansetting6 = booleansetting11;
               flag3 = true;
               booleansetting8 = booleansetting6;
            } else {
               BooleanSetting booleansetting7 = booleansetting11;
               flag3 = false;
               booleansetting8 = booleansetting7;
            }

            booleansetting8.method973(flag3);
         }
      }
   }

   @Override
   public void method391() {
      BooleanSetting booleansetting3 = this.field_1H6Y;
      BooleanSetting booleansetting2;
      boolean flag;
      if (!this.field_1H6Y.getValue()) {
         BooleanSetting booleansetting = booleansetting3;
         flag = true;
         booleansetting2 = booleansetting;
      } else {
         BooleanSetting booleansetting1 = booleansetting3;
         flag = false;
         booleansetting2 = booleansetting1;
      }

      booleansetting2.setValue(flag);
   }

   @Override
   public boolean WJ7R() {
      return this.field_1H6Y.getValue();
   }
}
