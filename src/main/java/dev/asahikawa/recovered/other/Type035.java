package dev.asahikawa.recovered.other;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.GuiButton;
import dev.asahikawa.recovered.GuiComponent;
import dev.asahikawa.recovered.NamedFeature;
import dev.asahikawa.recovered.module.ClickGuiModule;
import dev.asahikawa.recovered.module.ClientSettingModule;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.SelectionManager;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.StringHelper;

public class Type035 extends Type032 {
   private static final int CLke = 13;
   private static final int r6cwA37 = 3;
   private final Map<ClientModule, Type043> I3g4fFlz = new HashMap<>();
   private String cvLjIITA = "";
   private boolean j4IPA8;

   public Type035(String var1, ClientModule.Category var2, int var3, int var4, boolean var5) {
      super(var1, var2, var3, var4, var5);
      this.method731();
   }

   @Override
   protected float method715() {
      return 16.0F;
   }

   private void A3b5mhqG(String var1) {
      this.cvLjIITA = var1;
      this.method731();
   }

   private void method731() {
      ArrayList<ClientModule> arraylist = new ArrayList();
      if (Frog.MODULE != null) {
         String s = this.cvLjIITA.trim();
         if (s.isEmpty()) {
            for (ClientModule clientmodule : Frog.MODULE.getModules()) {
               if (clientmodule.getCategory() == ClientModule.Category.Client) {
                  arraylist.add(clientmodule);
               }
            }

            arraylist.sort(Comparator.comparing(NamedFeature::getName));
         } else {
            HashMap<ClientModule, Integer> hashmap = new HashMap();

            for (ClientModule clientmodule1 : Frog.MODULE.getModules()) {
               if (clientmodule1.getCategory() != ClientModule.Category.HUD) {
                  int i = method732(s, clientmodule1);
                  if (i < Integer.MAX_VALUE) {
                     arraylist.add(clientmodule1);
                     hashmap.put(clientmodule1, i);
                  }
               }
            }

            Comparator comparator = Comparator.<ClientModule>comparingInt(var1x -> hashmap.getOrDefault(var1x, Integer.MAX_VALUE))
               .thenComparing(NamedFeature::getName);
            arraylist.sort(comparator);
         }
      }

      this.method709().clear();
      ClickGuiModule clickguimodule = ClickGuiModule.method613();
      int j = clickguimodule != null ? clickguimodule.moduleButtonHeight.getInt() : 15;

      for (ClientModule clientmodule2 : arraylist) {
         Type043 type043 = this.I3g4fFlz.get(clientmodule2);
         if (type043 == null) {
            type043 = new Type043(clientmodule2);
            this.I3g4fFlz.put(clientmodule2, type043);
         }

         type043.method705(j);
         this.method709().add(type043);
      }
   }

   private static int method732(String var0, ClientModule var1) {
      int i = method733(var0, var1.getName());
      String s = var1.getDisplayName();
      if (s != null && !s.equalsIgnoreCase(var1.getName())) {
         i = Math.min(i, method733(var0, s));
      }

      return i;
   }

   private static int method733(String var0, String var1) {
      if (var1 != null && !var1.isEmpty()) {
         String s = method734(var0);
         String s1 = method734(var1);
         if (s.isEmpty()) {
            return Integer.MAX_VALUE;
         }

         if (s1.equals(s)) {
            return 0;
         }

         if (s1.startsWith(s)) {
            return 1;
         }

         if (s1.contains(s)) {
            return 2;
         }

         if (s.length() >= 2 && method735(s, s1)) {
            return 10 + (s1.length() - s.length());
         }

         if (s.length() >= 3) {
            byte b1;
            if (s.length() <= 5) {
               b1 = 1;
            } else {
               b1 = 2;
            }

            byte b0 = b1;
            int i = method736(s, s1);
            if (i <= b0) {
               return 20 + i;
            }
         }

         return Integer.MAX_VALUE;
      } else {
         return Integer.MAX_VALUE;
      }
   }

   private static String method734(String var0) {
      return var0.toLowerCase(Locale.ROOT).replace(" ", "").replace("_", "").replace("-", "");
   }

   private static boolean method735(String var0, String var1) {
      int i = 0;

      for (int j = 0; j < var1.length() && i < var0.length(); j++) {
         if (var1.charAt(j) == var0.charAt(i)) {
            i++;
         }
      }

      boolean flag;
      if (i == var0.length()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private static int method736(String var0, String var1) {
      int[] aint = new int[var1.length() + 1];
      int[] aint1 = new int[var1.length() + 1];
      int i = 0;

      while (i <= var1.length()) {
         aint[i] = i++;
      }

      for (int l = 1; l <= var0.length(); l++) {
         aint1[0] = l;

         for (int j = 1; j <= var1.length(); j++) {
            int k = var0.charAt(l - 1) == var1.charAt(j - 1) ? 0 : 1;
            aint1[j] = Math.min(Math.min(aint1[j - 1] + 1, aint[j] + 1), aint[j - 1] + k);
         }

         int[] aint2 = aint;
         aint = aint1;
         aint1 = aint2;
      }

      return aint[var1.length()];
   }

   @Override
   public void method378(DrawContext var1, int var2, int var3, float var4) {
      super.method378(var1, var2, var3, var4);
      this.field_3HPS8 = var1;
      ClickGuiModule clickguimodule = ClickGuiModule.method613();
      if (clickguimodule != null && !(this.xgUYAXiuD() <= 0.01)) {
         float f = (float)Math.max(0.0, Math.min(1.0, this.xgUYAXiuD()));
         float f1 = this.DyfdmL4();
         float f2 = this.cry2dN3u();
         float f3 = this.lTCAr();
         float f4 = 13.0F;
         int l = var3;
         int k = var2;
         boolean flag = this.method738((long)k << 32 | l & 4294967295L);
         Color color2;
         if (this.j4IPA8) {
            color2 = clickguimodule.activeColor.getValue();
         } else if (flag) {
            color2 = clickguimodule.hoverColor.getValue();
         } else {
            color2 = clickguimodule.defaultColor.getValue();
         }

         Color color = color2;
         DrawUtil.method541(var1.getMatrices(), f1, f2, f1 + f3, f2 + f4, ColorUtil.method519(color, Math.round(color.getAlpha() * f)).getRGB());
         Color color1 = clickguimodule.method622();
         MatrixStack matrixstack3 = var1.getMatrices();
         float f19 = f2 + f4 - 1.0F;
         float f20 = f1 + f3;
         float f21 = f2 + f4;
         MatrixStack matrixstack2;
         float f14;
         float f15;
         float f16;
         float f17;
         Color color5;
         float f18;
         if (this.j4IPA8) {
            Color color3 = color1;
            float f9 = f21;
            float f8 = f20;
            float f7 = f19;
            float f6 = f1;
            MatrixStack matrixstack = matrixstack3;
            f18 = 200.0F;
            color5 = color3;
            f17 = f9;
            f16 = f8;
            f15 = f7;
            f14 = f6;
            matrixstack2 = matrixstack;
         } else {
            Color color4 = color1;
            float f13 = f21;
            float f12 = f20;
            float f11 = f19;
            float f10 = f1;
            MatrixStack matrixstack1 = matrixstack3;
            f18 = 110.0F;
            color5 = color4;
            f17 = f13;
            f16 = f12;
            f15 = f11;
            f14 = f10;
            matrixstack2 = matrixstack1;
         }

         DrawUtil.method541(matrixstack2, f14, f15, f16, f17, ColorUtil.method519(color5, Math.round(f18 * f)).getRGB());
         String s;
         int i;
         if (this.j4IPA8) {
            String s8 = this.cvLjIITA;
            String s5;
            String s6;
            if (System.currentTimeMillis() % 1000L < 500L) {
               String s3 = s8;
               s6 = "_";
               s5 = s3;
            } else {
               String s4 = s8;
               s6 = "";
               s5 = s4;
            }

            String s2 = s6;
            String s1 = s5;
            s = s1 + s2;
            i = GuiButton.O47L0QMcm;
         } else if (!this.cvLjIITA.isEmpty()) {
            s = this.cvLjIITA;
            i = GuiButton.Bdw137Bs6;
         } else {
            boolean flag2;
            if (ClientSettingModule.INSTANCE != null && ClientSettingModule.INSTANCE.chinese.getValue()) {
               flag2 = true;
            } else {
               flag2 = false;
            }

            boolean flag1 = flag2;
            String s7;
            if (flag1) {
               s7 = "搜索模块...";
            } else {
               s7 = "Search modules...";
            }

            s = s7;
            i = ColorUtil.method520(GuiButton.Bdw137Bs6, 130);
         }

         int i1 = i >>> 24 & 0xFF;
         int j = ColorUtil.method520(i, Math.round(i1 * f));
         float f5 = f2 + (f4 - this.method739()) / 2.0F + clickguimodule.textOffset.getInt();
         var1.enableScissor((int)f1 + 1, (int)f2, (int)(f1 + f3) - 1, (int)(f2 + f4));
         this.method717(s, f1 + 3.0F, f5, j);
         var1.disableScissor();
      }
   }

   @Override
   public void method379(int var1, int var2, int var3) {
      int j = var2;
      int i = var1;
      if (this.method738((long)i << 32 | j & 4294967295L)) {
         if (var3 == 0) {
            this.j4IPA8 = true;
            GuiComponent.method1036();
         } else if (var3 == 1 && !this.cvLjIITA.isEmpty()) {
            this.j4IPA8 = false;
            this.A3b5mhqG("");
            GuiComponent.method1036();
         }
      } else {
         if (this.j4IPA8) {
            this.j4IPA8 = false;
         }

         super.method379(var1, var2, var3);
         if (!this.Fuhpk()) {
            this.j4IPA8 = false;
         }
      }
   }

   @Override
   public void method693(char var1, int var2) {
      if (this.j4IPA8 && this.Fuhpk()) {
         if (StringHelper.isValidChar(var1)) {
            char c0 = var1;
            String s = this.cvLjIITA;
            this.A3b5mhqG(s + c0);
         }
      } else {
         super.method693(var1, var2);
      }
   }

   @Override
   public void method694(int var1) {
      if (this.j4IPA8 && this.Fuhpk()) {
         switch (var1) {
            case 86:
               if (InputUtil.isKeyPressed(mc.getWindow().getHandle(), 341) || InputUtil.isKeyPressed(mc.getWindow().getHandle(), 345)) {
                  String s = SelectionManager.getClipboard(mc);
                  if (s != null && !s.isEmpty()) {
                     String s2 = s;
                     String s1 = this.cvLjIITA;
                     this.A3b5mhqG(s1 + s2);
                  }
               }
               break;
            case 256:
            case 257:
            case 335:
               this.j4IPA8 = false;
               break;
            case 259:
               if (!this.cvLjIITA.isEmpty()) {
                  this.A3b5mhqG(this.cvLjIITA.substring(0, this.cvLjIITA.length() - 1));
               }
         }
      } else {
         super.method694(var1);
      }
   }

   private int method737() {
      ClickGuiModule clickguimodule = ClickGuiModule.method613();
      int i;
      if (clickguimodule != null) {
         i = clickguimodule.categoryWidth.getInt();
      } else {
         i = this.method703();
      }

      return i;
   }

   private float DyfdmL4() {
      return this.method696() + ((float)this.method703() - this.method737()) / 2.0F + 1.0F;
   }

   private float cry2dN3u() {
      return (float)this.method699() + this.method385() - 3.0F;
   }

   private float lTCAr() {
      return this.method737() - 2.0F;
   }

   private boolean method738(long var1) {
      int j = (int)(var1 >> 32);
      int var2 = (int)var1;
      int i = j;
      if (this.Fuhpk() && !(this.xgUYAXiuD() <= 0.05)) {
         float f = this.DyfdmL4();
         float f1 = this.cry2dN3u();
         return i >= f && i <= f + this.lTCAr() && var2 >= f1 && var2 <= f1 + 13.0F;
      } else {
         return false;
      }
   }

   private int method739() {
      return FontManager.method182() && FontManager.field_18LrfxnG != null ? (int)FontManager.field_18LrfxnG.getFontHeight() : 9;
   }
}
