package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.AutoEzSetting;
import dev.asahikawa.recovered.GuiButton;
import dev.asahikawa.recovered.module.ClickGuiModule;
import java.awt.Color;
import java.util.List;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Formatting;

public class Type023 extends GuiButton {
   private static final int Zd3DLN8oz = 11;
   private static final long field_8UPn2Ip4z = 1000L;
   private final AutoEzSetting TAlU5;
   private long field_8WZ750ANQ = 0L;

   public Type023(AutoEzSetting var1) {
      super(var1.getName());
      this.TAlU5 = var1;
   }

   @Override
   public void method380() {
      Type023 type0232;
      boolean flag;
      if (!this.TAlU5.isVisible()) {
         Type023 type023 = this;
         flag = true;
         type0232 = type023;
      } else {
         Type023 type0231 = this;
         flag = false;
         type0232 = type0231;
      }

      type0232.DyfdmL4(flag);
      long i = System.currentTimeMillis();
      if (i - this.field_8WZ750ANQ >= 1000L) {
         this.field_8WZ750ANQ = i;
         this.TAlU5.method425();
      }
   }

   @Override
   public void method378(DrawContext var1, int var2, int var3, float var4) {
      boolean flag = this.method1290(var2, var3);
      this.method1287(flag, this.TAlU5);
      double d0 = this.method1284(flag);
      double d1 = this.method692();
      float f = this.trZf + 7.0F;
      float f1 = this.Hp1TqA - 0.5F;
      int i = this.method1286(d0);
      Color color = this.method1285(d0);
      DrawUtil.method541(var1.getMatrices(), this.FqxwxK7, this.h93pkM0Wz, this.FqxwxK7 + f, this.h93pkM0Wz + f1, color.getRGB());
      float f2 = this.method1038(this.h93pkM0Wz, this.Hp1TqA - 0.5F);
      String s = this.TAlU5.wiNR() == null ? "none" : this.TAlU5.wiNR();
      String s8 = this.TAlU5.getName();
      String s9 = String.valueOf(Formatting.GRAY);
      String s4 = s;
      String s3 = s9;
      String s2 = s8;
      this.method717(s2 + ": " + s3 + s4, this.FqxwxK7 + 2.3F, f2, this.TAlU5.wiNR() != null ? O47L0QMcm : Bdw137Bs6);
      List list = this.TAlU5.method423();
      float f3 = this.h93pkM0Wz + this.Hp1TqA;
      float f4 = 10.0F;
      if (list.isEmpty()) {
         float f5 = this.method1038(f3, 11.0F);
         String s5 = String.valueOf(Formatting.DARK_GRAY);
         this.method717(s5 + "(no .txt files)", this.FqxwxK7 + 4.3F, f5, Bdw137Bs6);
      } else {
         int j1 = var3;
         int i1 = var2;
         int j = this.method512((long)i1 << 32 | j1 & 4294967295L);

         for (int k = 0; k < list.size(); k++) {
            String s1 = (String)list.get(k);
            boolean flag1 = s1.equals(this.TAlU5.wiNR());
            int l;
            if (flag1) {
               Color color1 = ColorUtil.method519(ClickGuiModule.method613().method76(d1 + k), Math.max(90, i));
               l = color1.getRGB();
            } else if (k == j) {
               l = XiLYIAJ;
            } else {
               l = field_8B9g7KFl;
            }

            DrawUtil.method541(var1.getMatrices(), this.FqxwxK7, f3, this.FqxwxK7 + f, f3 + f4, l);
            float f6 = this.method1038(f3, 11.0F);
            s8 = flag1 ? "> " : "  ";
            String s7 = s1;
            String s6 = s8;
            this.method717(s6 + s7, this.FqxwxK7 + 2.3F, f6, flag1 ? O47L0QMcm : Bdw137Bs6);
            f3 += 11.0F;
         }
      }
   }

   @Override
   public void method379(int var1, int var2, int var3) {
      int k = var2;
      int j = var1;
      int i = this.method512((long)j << 32 | k & 4294967295L);
      if (i >= 0) {
         String s = this.TAlU5.method423().get(i);
         if (var3 == 0) {
            this.TAlU5.gyPM(s);
            method1036();
         } else if (var3 == 1 && s.equals(this.TAlU5.wiNR())) {
            this.TAlU5.P5BRdkx();
            method1036();
         }
      }
   }

   @Override
   public int method385() {
      return super.method385() + 11 * Math.max(1, this.TAlU5.method423().size());
   }

   private int method512(long var1) {
      int k = (int)(var1 >> 32);
      int var2 = (int)var1;
      int j = k;
      if (this.method513()) {
         return -1;
      }

      if (!(j < this.FqxwxK7) && !(j > this.FqxwxK7 + this.trZf + 7.0F)) {
         float f = this.h93pkM0Wz + this.Hp1TqA;
         if (var2 < f) {
            return -1;
         } else {
            List list = this.TAlU5.method423();
            if (list.isEmpty()) {
               return -1;
            } else {
               int i = (int)((var2 - f) / 11.0F);
               if (i >= 0 && i < list.size()) {
                  float f1 = f + i * 11.0F;
                  return var2 > f1 + 11.0F - 1.0F ? -1 : i;
               } else {
                  return -1;
               }
            }
         }
      } else {
         return -1;
      }
   }

   private boolean method513() {
      for (Type032 type032 : Type050.method1179().method1189()) {
         if (type032.hOoHe6c) {
            return true;
         }
      }

      return false;
   }
}
