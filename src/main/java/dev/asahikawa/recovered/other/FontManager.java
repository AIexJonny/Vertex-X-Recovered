package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.module.FontsModule;
import java.awt.Font;
import java.io.File;
import java.io.InputStream;
import java.util.Locale;
import net.minecraft.client.util.math.MatrixStack;

public class FontManager {
   public static FontRenderer field_18LrfxnG;
   public static FontRenderer field_59qr15F;
   public static FontRenderer m12h1pRj;

   public static boolean method182() {
      boolean flag;
      if (FontsModule.INSTANCE != null && FontsModule.INSTANCE.isEnabled()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public static boolean method183() {
      boolean flag;
      if (FontsModule.INSTANCE != null && !FontsModule.INSTANCE.shadow.getValue()) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public static void method184() {
      field_18LrfxnG = method189(8.0F, "default", 0);
      field_59qr15F = method189(6.0F, "default", 0);
      m12h1pRj = method188(8.0F, "icon", 0);
   }

   public static String method185(String var0) {
      if (var0 == null) {
         return null;
      } else {
         String s = var0.trim().toLowerCase(Locale.ROOT).replace(" ", "").replace("-", "").replace("_", "");
         if (s.equals("default")) {
            return "default";
         } else {
            return !s.equals("misans") && !s.equals("misanssemibold") ? null : "misans";
         }
      }
   }

   private static Font method186(InputStream var0, int var1, float var2) {
      try {
         if (var0 != null) {
            return Font.createFont(0, var0).deriveFont(var1, var2);
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }

      return new Font(null, var1, (int)var2);
   }

   public static FontRenderer method187(float var0, String var1, int var2, String var3) {
      ClassLoader classloader = FontManager.class.getClassLoader();
      String s1 = var1;
      InputStream inputstream = classloader.getResourceAsStream("assets/frogclient/font/" + s1 + ".ttf");
      InputStream inputstream1 = classloader.getResourceAsStream("assets/minecraft/font/font.ttf");
      InputStream inputstream3;
      if (inputstream != null) {
         inputstream3 = inputstream;
      } else {
         inputstream3 = inputstream1;
      }

      InputStream inputstream2 = inputstream3;
      Font font = method186(inputstream2, var2, var0);
      int j = (int)var0;
      int i = var2;
      String s = var3;
      return new FontRenderer(font, method192(s, (long)i << 32 | j & 4294967295L), var0) {
         @Override
         public void drawString(MatrixStack var1, String var2x, float var3x, float var4, float var5, float var6, float var7, float var8, boolean var9) {
            float f = 0.0F;
            float f1 = 0.0F;
            if (FontManager.method182()) {
               f = FontsModule.INSTANCE.translate.getInt();
               f1 = FontsModule.INSTANCE.shift.getInt();
            }

            super.drawString(var1, var2x, var3x + f, var4 + f1, var5, var6, var7, var8, var9);
         }
      };
   }

   public static FontRenderer method188(float var0, String var1, int var2) {
      ClassLoader classloader = FontManager.class.getClassLoader();
      String s = var1;
      InputStream inputstream = classloader.getResourceAsStream("assets/frog/icon/" + s + ".ttf");
      InputStream inputstream1 = classloader.getResourceAsStream("assets/minecraft/font/font.ttf");
      InputStream inputstream3;
      if (inputstream != null) {
         inputstream3 = inputstream;
      } else {
         inputstream3 = inputstream1;
      }

      InputStream inputstream2 = inputstream3;
      Font font = method186(inputstream2, var2, var0);
      return new FontRenderer(font, var0);
   }

   public static FontRenderer method189(float var0, String var1, int var2) {
      ClassLoader classloader = FontManager.class.getClassLoader();
      String s = var1;
      InputStream inputstream = classloader.getResourceAsStream("assets/frogclient/font/" + s + ".ttf");
      InputStream inputstream1 = classloader.getResourceAsStream("assets/minecraft/font/font.ttf");
      InputStream inputstream3;
      if (inputstream != null) {
         inputstream3 = inputstream;
      } else {
         inputstream3 = inputstream1;
      }

      InputStream inputstream2 = inputstream3;
      Font font = method186(inputstream2, var2, var0);
      return new FontRenderer(font, var0) {
         @Override
         public void drawString(MatrixStack var1, String var2x, float var3, float var4, float var5, float var6, float var7, float var8, boolean var9) {
            float f = 0.0F;
            float f1 = 0.0F;
            if (FontManager.method182()) {
               f = FontsModule.INSTANCE.translate.getInt();
               f1 = FontsModule.INSTANCE.shift.getInt();
            }

            super.drawString(var1, var2x, var3 + f, var4 + f1, var5, var6, var7, var8, var9);
         }
      };
   }

   public static FontRenderer method190(int var0, String var1, int var2, String var3) {
      int j = var0;
      int i = var2;
      String s = var1;
      Font font = method192(s, (long)i << 32 | j & 4294967295L);
      int l = var0;
      int k = var2;
      String s1 = var3;
      return new FontRenderer(font, method192(s1, (long)k << 32 | l & 4294967295L), var0) {
         @Override
         public void drawString(MatrixStack var1, String var2x, float var3x, float var4, float var5, float var6, float var7, float var8, boolean var9) {
            float f = 0.0F;
            float f1 = 0.0F;
            if (FontManager.method182()) {
               f = FontsModule.INSTANCE.translate.getInt();
               f1 = FontsModule.INSTANCE.shift.getInt();
            }

            super.drawString(var1, var2x, var3x + f, var4 + f1, var5, var6, var7, var8, var9);
         }
      };
   }

   public static FontRenderer method191(int var0, String var1, int var2) {
      int j = var0;
      int i = var2;
      String s = var1;
      return new FontRenderer(method192(s, (long)i << 32 | j & 4294967295L), var0) {
         @Override
         public void drawString(MatrixStack var1, String var2x, float var3, float var4, float var5, float var6, float var7, float var8, boolean var9) {
            float f = 0.0F;
            float f1 = 0.0F;
            if (FontManager.method182()) {
               f = FontsModule.INSTANCE.translate.getInt();
               f1 = FontsModule.INSTANCE.shift.getInt();
            }

            super.drawString(var1, var2x, var3 + f, var4 + f1, var5, var6, var7, var8, var9);
         }
      };
   }

   private static Font method192(String var0, long var1) {
      int j = (int)(var1 >> 32);
      int var2 = (int)var1;
      int i = j;
      File file1 = new File("C:\\Windows\\Fonts");

      try {
         for (File file2 : file1.listFiles()) {
            if (file2.getName().replace(".ttf", "").replace(".ttc", "").replace(".otf", "").equalsIgnoreCase(var0)) {
               try {
                  return Font.createFont(0, file2).deriveFont(i, var2);
               } catch (Exception exception) {
                  exception.printStackTrace();
               }
            }
         }

         for (File file3 : file1.listFiles()) {
            if (file3.getName().startsWith(var0)) {
               try {
                  return Font.createFont(0, file3).deriveFont(i, var2);
               } catch (Exception exception1) {
                  exception1.printStackTrace();
               }
            }
         }
      } catch (Exception exception2) {
      }

      return new Font(null, i, var2);
   }
}
