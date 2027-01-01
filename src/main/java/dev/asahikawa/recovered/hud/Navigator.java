package dev.asahikawa.recovered.hud;

import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.HudModule;
import dev.asahikawa.recovered.module.AutoNavigateModule;
import dev.asahikawa.recovered.module.HUDModule;
import dev.asahikawa.recovered.other.Type031;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;

public class Navigator extends HudModule {
   public static Navigator INSTANCE;
   private final ColorSetting color = this.register(new ColorSetting("Color", new Color(189, 153, 255, 255)));
   private static final double I658 = 30.0;
   private static final String[] field_02rL = new String[]{
      " §7", "Nav §f", ", ", "Dist §f%.1fm §7| §fETA %s", "§7= §f%.0fm §7%s", "Nav §f1000, 1000", "Dist §f123.4m §7| §fETA 1:23"
   };

   public Navigator() {
      super("Navigator", "Shows distance and ETA to your target.", HUDModule.Element.Navigator, true);
      INSTANCE = this;
   }

   @Override
   public void renderHud(DrawContext var1) {
      HUDModule hudmodule = HUDModule.INSTANCE;
      AutoNavigateModule autonavigatemodule = AutoNavigateModule.INSTANCE;
      boolean flag1;
      if (autonavigatemodule != null && autonavigatemodule.isEnabled() && autonavigatemodule.method1322()) {
         flag1 = true;
      } else {
         flag1 = false;
      }

      boolean flag = flag1;
      if (!flag && !hudmodule.hudEditor.getValue()) {
         this.method1836();
      } else {
         List list = this.method1042(autonavigatemodule, flag);
         float f = this.method79();
         float f1 = this.method1840(2.0F);
         float f2 = this.method1841(24.0F);
         float f3 = (hudmodule.method385() + 1) * f;
         int i = this.color.getValue().getRGB();
         int j = i;
         float f8 = f3;
         float f7 = f2;
         float f6 = f1;
         float f5 = f;
         List list1 = list;
         HUDModule hudmodule1 = hudmodule;
         DrawContext drawcontext = var1;
         float f4 = this.method1043(
            drawcontext,
            hudmodule1,
            list1,
            (long)Float.floatToRawIntBits(f5) << 32 | Float.floatToRawIntBits(f6) & 4294967295L,
            (long)Float.floatToRawIntBits(f7) << 32 | Float.floatToRawIntBits(f8) & 4294967295L,
            j
         );
         this.method1837(f1, f2, f4 * f, f3 * list.size());
      }
   }

   private List<String> method1042(AutoNavigateModule var1, boolean var2) {
      ArrayList arraylist = new ArrayList();
      if (var2) {
         String s6;
         if (var1.jmOY()) {
            String s7 = field_02rL[0];
            String s2 = var1.method1319();
            String s1 = s7;
            s6 = s1 + s2;
         } else {
            s6 = "";
         }

         String s = s6;
         String s8 = field_02rL[1];
         int k = var1.method697();
         String s9 = field_02rL[2];
         int l = var1.method1321();
         String s5 = s;
         int j = l;
         String s4 = s9;
         int i = k;
         String s3 = s8;
         arraylist.add(s3 + i + s4 + j + s5);
         arraylist.add(String.format(Locale.ROOT, field_02rL[3], var1.A3b5mhqG(), method1048(var1.jzlPi0())));
         if (var1.jmOY()) {
            arraylist.add(String.format(Locale.ROOT, field_02rL[4], var1.V8sxcw(), var1.method1319()));
         }

         this.method1044(arraylist, var1);
      } else {
         arraylist.add(field_02rL[5]);
         arraylist.add(field_02rL[6]);
      }

      return arraylist;
   }

   private float method1043(DrawContext var1, HUDModule var2, List var3, long var4, long var6, int var8) {
      float f3 = Float.intBitsToFloat((int)(var4 >> 32));
      float var5 = Float.intBitsToFloat((int)var4);
      float f1 = f3;
      f3 = Float.intBitsToFloat((int)(var6 >> 32));
      float var7 = Float.intBitsToFloat((int)var6);
      float f2 = f3;
      MatrixStack matrixstack = var1.getMatrices();
      matrixstack.push();
      matrixstack.scale(f1, f1, 1.0F);
      float f = 0.0F;

      for (int i = 0; i < var3.size(); i++) {
         String s = var2.lowerCase.getValue() ? ((String)var3.get(i)).toLowerCase(Locale.ROOT) : (String)var3.get(i);
         Type031.method687(var1, s, var5 / f1, (f2 + i * var7) / f1, var8, var2.font.getValue(), var2.shadow.getValue());
         f = Math.max(f, var2.method1039(s));
      }

      matrixstack.pop();
      return f;
   }

   private void method1044(List<String> var1, AutoNavigateModule var2) {
      AutoNavigateModule.ElytraInfo autonavigatemodule$elytrainfo = var2.method1323();
      if (autonavigatemodule$elytrainfo != null) {
         if (!autonavigatemodule$elytrainfo.P6dqYVf) {
            var1.add("Elytra §cnot found");
            var1.add("§7Bring an elytra and a spare");
         } else {
            this.method1045(var1, autonavigatemodule$elytrainfo);
            this.method1046(var1, var2, autonavigatemodule$elytrainfo);
         }
      }
   }

   private void method1045(List<String> var1, AutoNavigateModule.ElytraInfo var2) {
      String s5;
      if (var2.field_3VCB5 > 1) {
         int i = var2.field_3VCB5;
         s5 = " §7x" + i;
      } else {
         s5 = "";
      }

      String s = s5;
      String s6;
      if (var2.WgU6 <= 20) {
         s6 = "§c";
      } else {
         s6 = "§f";
      }

      String s1 = s6;
      int l = var2.WgU6;
      int k = var2.J6lg9oEr;
      int j = var2.field_3NGmti58;
      String s4 = s1;
      String s3 = var2.kfK3g1uPY;
      String s2 = s;
      var1.add("Elytra" + s2 + " §f" + s3 + " §7[" + s4 + j + "/" + k + " " + l + "%§7]");
   }

   private void method1046(List<String> var1, AutoNavigateModule var2, AutoNavigateModule.ElytraInfo var3) {
      double d0 = Math.max(var2.method1320(), 30.0);
      double d1 = Math.max(0.0, var2.A3b5mhqG() - 3.0) / d0;
      int i = (int)Math.ceil(d1 / (var3.d13i3tWm + 1));
      int j = 1;
      if (i > var3.field_3NGmti58) {
         j = 1 + (int)Math.ceil((double)(i - var3.field_3NGmti58) / var3.J6lg9oEr);
         String s2;
         if (j > var3.field_3VCB5) {
            s2 = "§c";
         } else {
            s2 = "§f";
         }

         String s = s2;
         int l = j;
         String s1 = s;
         int k = i;
         var1.add("Wear §f~" + k + " §7| " + s1 + "need " + l + " elytras");
      } else {
         int j1 = var3.field_3NGmti58 - i;
         int i1 = i;
         var1.add("Wear §f~" + i1 + " §7| §fleft " + j1);
      }

      this.method1047(var1, var3, j);
   }

   private void method1047(List<String> var1, AutoNavigateModule.ElytraInfo var2, int var3) {
      if (var3 > var2.field_3VCB5) {
         int i = var3 - var2.field_3VCB5;
         List list2;
         int i1;
         String s1;
         if (i > 1) {
            int k = i;
            List list = var1;
            s1 = "s";
            i1 = k;
            list2 = list;
         } else {
            int l = i;
            List list1 = var1;
            s1 = "";
            i1 = l;
            list2 = list1;
         }

         String s = s1;
         int j = i1;
         list2.add("§cBring " + j + " more elytra" + s);
      } else if (var2.field_3VCB5 < 2) {
         var1.add("§7Bring a spare elytra");
      }
   }

   private static String method1048(double var0) {
      if (!(var0 < 0.0) && !Double.isNaN(var0) && !Double.isInfinite(var0)) {
         int i = (int)Math.ceil(var0);
         return String.format(Locale.ROOT, "%d:%02d", i / 60, i % 60);
      } else {
         return "--:--";
      }
   }
}
