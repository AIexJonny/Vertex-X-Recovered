package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.Animation;
import dev.asahikawa.recovered.Easing;
import dev.asahikawa.recovered.GuiButton;
import dev.asahikawa.recovered.KeybindSetting;
import dev.asahikawa.recovered.module.ClickGuiModule;
import java.awt.Color;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.InputUtil;

public class Type037 extends GuiButton {
   private final KeybindSetting field_8b34;
   private final Animation vXgEqC7G = new Animation();
   public boolean field_16qL8u5;

   public Type037(KeybindSetting var1) {
      super(var1.getName());
      this.field_8b34 = var1;
      double d0 = this.WJ7R() ? 1.0 : 0.0;
      this.vXgEqC7G.NaS2 = d0;
      this.vXgEqC7G.field_8z31PK63 = d0;
   }

   @Override
   public void method378(DrawContext var1, int var2, int var3, float var4) {
      boolean flag = this.method1290(var2, var3);
      this.method1287(flag, this.field_8b34);
      double d0 = this.method1284(flag);
      double d1 = this.method692();
      Animation animation3 = this.vXgEqC7G;
      Animation animation2;
      double d3;
      if (this.WJ7R()) {
         Animation animation = animation3;
         d3 = 1.0;
         animation2 = animation;
      } else {
         Animation animation1 = animation3;
         d3 = 0.0;
         animation2 = animation1;
      }

      double d2 = animation2.method1843(d3, 160L, Easing.CubicInOut);
      float f = this.trZf + 7.0F;
      float f1 = this.Hp1TqA - 0.5F;
      int i = this.method1286(d0);
      Color color = this.method1285(d0);
      Color color1 = ColorUtil.method519(ClickGuiModule.method613().method76(d1), i);
      if (ClickGuiModule.method613().colorMode.getValue() == ClickGuiModule.ColorMode.Spectrum) {
         float f2 = f * (float)Math.max(0.0, Math.min(1.0, d2));
         DrawUtil.method541(var1.getMatrices(), this.FqxwxK7, this.h93pkM0Wz, this.FqxwxK7 + f, this.h93pkM0Wz + f1, color.getRGB());
         if (f2 > 0.01F) {
            DrawUtil.method554(
               var1.getMatrices(), this.FqxwxK7, this.h93pkM0Wz, f2, f1, ClickGuiModule.method613().method617(), ClickGuiModule.method613().method618(), i
            );
         }
      } else {
         method1288(var1, this.FqxwxK7, this.h93pkM0Wz, f, f1, (float)d2, color, color1);
      }

      float f3 = this.method1038(this.h93pkM0Wz, this.Hp1TqA - 0.5F);
      if (this.field_16qL8u5) {
         this.method717("Press keyCodec Key...", this.FqxwxK7 + 3.0F, f3, O47L0QMcm);
      } else {
         String s = this.field_8b34.getKeyName();
         if (this.field_16qL8u5 || !this.method1290(var2, var3) || !InputUtil.isKeyPressed(mc.getWindow().getHandle(), 340)) {
            String s3 = this.field_8b34.getName();
            String s2 = s;
            String s1 = s3;
            this.method717(s1 + ": " + s2, this.FqxwxK7 + 3.0F, f3, Bdw137Bs6);
         } else if (this.field_8b34.getName().equals("Key")) {
            if (this.field_8b34.q3q0nmpF7()) {
               this.method717("§7Toggle/§fHold", this.FqxwxK7 + 3.0F, f3, O47L0QMcm);
            } else {
               this.method717("§fToggle§7/Hold", this.FqxwxK7 + 3.0F, f3, O47L0QMcm);
            }
         } else {
            this.method717("Reset Default", this.FqxwxK7 + 3.0F, f3, O47L0QMcm);
         }
      }
   }

   @Override
   public void method380() {
      Type037 type0372;
      boolean flag;
      if (!this.field_8b34.isVisible()) {
         Type037 type037 = this;
         flag = true;
         type0372 = type037;
      } else {
         Type037 type0371 = this;
         flag = false;
         type0372 = type0371;
      }

      type0372.DyfdmL4(flag);
   }

   @Override
   public void method379(int var1, int var2, int var3) {
      if (var3 == 0 && this.method1290(var1, var2)) {
         if (InputUtil.isKeyPressed(mc.getWindow().getHandle(), 340)) {
            if (this.field_8b34.getName().equals("Key")) {
               KeybindSetting keybindsetting3 = this.field_8b34;
               KeybindSetting keybindsetting2;
               boolean flag;
               if (!this.field_8b34.q3q0nmpF7()) {
                  KeybindSetting keybindsetting = keybindsetting3;
                  flag = true;
                  keybindsetting2 = keybindsetting;
               } else {
                  KeybindSetting keybindsetting1 = keybindsetting3;
                  flag = false;
                  keybindsetting2 = keybindsetting1;
               }

               keybindsetting2.method1798(flag);
               method1036();
            } else {
               this.field_8b34.setKey(this.field_8b34.getDefaultKey());
               this.field_8b34.method1798(false);
               this.field_8b34.fre9(false);
               this.field_8b34.field_7FYb = false;
               method1036();
            }
         } else {
            this.method1289();
         }
      } else if (this.field_16qL8u5) {
         this.field_8b34.setKey(-var3 - 2);
         this.method1289();
      }
   }

   @Override
   public void method694(int var1) {
      if (this.field_16qL8u5) {
         this.field_8b34.setKey(var1);
         if (this.field_8b34.getKeyName().equalsIgnoreCase("DELETE")) {
            this.field_8b34.setKey(-1);
         }

         this.method1289();
      }
   }

   @Override
   public void method391() {
      Type037 type0372;
      boolean flag;
      if (!this.field_16qL8u5) {
         Type037 type037 = this;
         flag = true;
         type0372 = type037;
      } else {
         Type037 type0371 = this;
         flag = false;
         type0372 = type0371;
      }

      type0372.field_16qL8u5 = flag;
   }

   @Override
   public boolean WJ7R() {
      boolean flag;
      if (!this.field_16qL8u5) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }
}
