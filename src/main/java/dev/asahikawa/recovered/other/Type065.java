package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.Animation;
import dev.asahikawa.recovered.Easing;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.GuiButton;
import dev.asahikawa.recovered.module.ClickGuiModule;
import java.awt.Color;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.InputUtil;

public class Type065 extends GuiButton {
   public final EnumSetting<?> k1j1;
   private boolean nM20lZ;
   private final Animation RggYwST9C = new Animation();
   private String NI6791v;

   public Type065(EnumSetting<?> var1) {
      super(var1.getName());
      this.k1j1 = var1;
      this.NI6791v = var1.getValue().name();
      this.RggYwST9C.NaS2 = 1.0;
      this.RggYwST9C.field_8z31PK63 = 1.0;
   }

   @Override
   public void method378(DrawContext var1, int var2, int var3, float var4) {
      boolean flag = this.method1290(var2, var3);
      this.method1287(flag, this.k1j1);
      double d0 = this.method1284(flag);
      double d1 = this.method692();
      String s = this.k1j1.getValue().name();
      if (!s.equals(this.NI6791v)) {
         this.NI6791v = s;
         this.RggYwST9C.NaS2 = 0.0;
         this.RggYwST9C.field_8z31PK63 = 0.0;
      }

      double d2 = this.RggYwST9C.method1843(1.0, 160L, Easing.CubicInOut);
      float f = this.trZf + 7.0F;
      float f1 = this.Hp1TqA - 0.5F;
      float f2 = f * (float)Math.max(0.0, Math.min(1.0, d2));
      Color color = this.method1285(d0);
      int i = this.method1286(d0);
      if (ClickGuiModule.method613().colorMode.getValue() == ClickGuiModule.ColorMode.Spectrum) {
         DrawUtil.method541(var1.getMatrices(), this.FqxwxK7, this.h93pkM0Wz, this.FqxwxK7 + f, this.h93pkM0Wz + f1, color.getRGB());
         if (f2 > 0.01F) {
            DrawUtil.method554(
               var1.getMatrices(), this.FqxwxK7, this.h93pkM0Wz, f2, f1, ClickGuiModule.method613().method617(), ClickGuiModule.method613().method618(), i
            );
         }
      } else {
         Color color1 = ColorUtil.method519(ClickGuiModule.method613().method76(d1), i);
         method1288(var1, this.FqxwxK7, this.h93pkM0Wz, f, f1, (float)d2, color, color1);
      }

      float f4 = this.method1038(this.h93pkM0Wz, this.Hp1TqA - 0.5F);
      if (this.method1290(var2, var3) && InputUtil.isKeyPressed(mc.getWindow().getHandle(), 340)) {
         this.method717(this.k1j1.getName().equalsIgnoreCase("Page") ? "Reset Page" : "Reset Default", this.FqxwxK7 + 3.0F, f4, Bdw137Bs6);
      } else {
         String s3 = this.k1j1.getValue().name();
         String s2 = this.k1j1.getName();
         this.method717(s2 + ": " + s3, this.FqxwxK7 + 3.0F, f4, Bdw137Bs6);
      }

      if (this.nM20lZ) {
         int j = (int)this.h93pkM0Wz;

         for (Enum oenum : (Enum[])this.k1j1.getValue().getDeclaringClass().getEnumConstants()) {
            String s1 = oenum.name();
            float f3 = this.method1038((float)j + this.Hp1TqA + 1.0F, 11.0F);
            this.method717(s1, this.trZf / 2.0F - this.method1039(s1) / 2.0F + 2.0F + this.FqxwxK7, f3, Bdw137Bs6);
            j += 11;
         }
      }
   }

   @Override
   public void method380() {
      Type065 type0652;
      boolean flag;
      if (!this.k1j1.isVisible()) {
         Type065 type065 = this;
         flag = true;
         type0652 = type065;
      } else {
         Type065 type0651 = this;
         flag = false;
         type0652 = type0651;
      }

      type0652.DyfdmL4(flag);
   }

   @Override
   public void method379(int var1, int var2, int var3) {
      if (var3 == 0 && this.method1290(var1, var2) && InputUtil.isKeyPressed(mc.getWindow().getHandle(), 340)) {
         if (!this.k1j1.getName().equalsIgnoreCase("Page")) {
            Enum oenum1 = this.k1j1.getDefaultValue();
            this.k1j1.cry2dN3u(oenum1.name());
            method1036();
         } else {
            boolean flag = false;

            for (Type032 type032 : Type050.method1179().method1189()) {
               for (Type043 type043 : type032.method709()) {
                  if (type043.method899().getSettings().contains(this.k1j1)) {
                     type043.method894(this.k1j1);
                     flag = true;
                     break;
                  }
               }

               if (flag) {
                  break;
               }
            }

            method1036();
         }
      } else if (var3 == 1 && this.method1290(var1, var2)) {
         this.nM20lZ = !this.nM20lZ;
         method1036();
      } else if (var3 == 0) {
         if (this.nM20lZ) {
            int i = (int)this.h93pkM0Wz;

            for (Enum oenum : (Enum[])this.k1j1.getValue().getDeclaringClass().getEnumConstants()) {
               if (var1 > this.FqxwxK7 && var1 < this.FqxwxK7 + this.trZf && var2 >= i + this.Hp1TqA + 1 && var2 < i + this.Hp1TqA + 11 + 1) {
                  this.k1j1.cry2dN3u(String.valueOf(oenum));
                  method1036();
                  return;
               }

               i += 11;
            }
         }

         if (this.method1290(var1, var2)) {
            this.k1j1.method60();
            method1036();
         }
      }
   }

   @Override
   public int method385() {
      int i1 = super.method385();
      int k;
      int l;
      if (this.nM20lZ) {
         int i = i1;
         l = 11 * ((Enum[])this.k1j1.getValue().getDeclaringClass().getEnumConstants()).length;
         k = i;
      } else {
         int j = i1;
         l = 0;
         k = j;
      }

      return k + l;
   }

   @Override
   public void method391() {
      this.k1j1.method60();
   }

   @Override
   public boolean WJ7R() {
      return true;
   }
}
