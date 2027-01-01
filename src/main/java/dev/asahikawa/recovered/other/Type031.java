package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientAccess;
import java.awt.Color;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;

public class Type031 implements ClientAccess {
   public static final Matrix4f field_6Zc3OK3 = new Matrix4f();
   public static final Matrix4f DL33GB2 = new Matrix4f();
   public static final Matrix4f L6MsMlRU = new Matrix4f();

   public static float method682(String var0) {
      return mc.textRenderer.getWidth(var0);
   }

   public static float method656() {
      return 9.0F;
   }

   public static void method683(DrawContext var0, String var1, float var2, float var3, int var4, float var5) {
      MatrixStack matrixstack = var0.getMatrices();
      if (var5 != 1.0F) {
         matrixstack.push();
         matrixstack.scale(var5, var5, 1.0F);
         if (var5 > 1.0F) {
            matrixstack.translate(-var2 / var5, -var3 / var5, 0.0F);
         } else {
            matrixstack.translate(var2 / var5 / 2.0F, var3 / var5 / 2.0F, 0.0F);
         }
      }

      method685(var0, var1, var2, var3, var4);
      matrixstack.pop();
   }

   public static void method684(DrawContext var0, String var1, float var2, float var3, int var4, float var5, boolean var6) {
      MatrixStack matrixstack = var0.getMatrices();
      if (var5 != 1.0F) {
         matrixstack.push();
         matrixstack.scale(var5, var5, 1.0F);
         if (var5 > 1.0F) {
            matrixstack.translate(-var2 / var5, -var3 / var5, 0.0F);
         } else {
            matrixstack.translate(var2 / var5 / 2.0F, var3 / var5 / 2.0F, 0.0F);
         }
      }

      var0.drawText(mc.textRenderer, var1, (int)var2, (int)var3, var4, var6);
      matrixstack.pop();
   }

   public static void method685(DrawContext var0, String var1, double var2, double var4, int var6) {
      method686(var0, var1, var2, var4, var6, false);
   }

   public static void method686(DrawContext var0, String var1, double var2, double var4, int var6, boolean var7) {
      method687(var0, var1, var2, var4, var6, var7, true);
   }

   public static void method687(DrawContext var0, String var1, double var2, double var4, int var6, boolean var7, boolean var8) {
      if (var7 && FontManager.field_18LrfxnG != null) {
         FontManager.field_18LrfxnG.drawString(var0.getMatrices(), var1, (int)var2, (int)var4, var6, var8);
      } else {
         var0.drawText(mc.textRenderer, var1, (int)var2, (int)var4, var6, var8);
      }
   }

   public static void method688(DrawContext var0, String var1, double var2, double var4, Color var6, Color var7, double var8, int var10, boolean var11) {
      char[] achar = var1.toCharArray();
      int i = 0;
      boolean flag = false;
      String s = null;

      for (char c0 : achar) {
         if (c0 == 167) {
            flag = true;
         } else if (flag) {
            String s2;
            if (c0 == 'r') {
               s2 = null;
            } else {
               char c1 = c0;
               s2 = "§" + c1;
            }

            s = s2;
            flag = false;
         } else {
            i++;
            if (s != null) {
               char c2 = c0;
               String s1 = s;
               method686(var0, s1 + c2, var2, var4, var6.getRGB(), var11);
            } else {
               method686(var0, String.valueOf(c0), var2, var4, ColorUtil.method521(var6, var7, i, var10, var8).getRGB(), var11);
            }

            var2 += var11 && FontManager.field_18LrfxnG != null
               ? FontManager.field_18LrfxnG.getWidth(String.valueOf(c0))
               : mc.textRenderer.getWidth(String.valueOf(c0));
         }
      }
   }

   public static void method689(
      DrawContext var0, String var1, double var2, double var4, Color var6, Color var7, double var8, int var10, boolean var11, boolean var12
   ) {
      char[] achar = var1.toCharArray();
      int i = 0;
      boolean flag = false;
      String s = null;

      for (char c0 : achar) {
         if (c0 == 167) {
            flag = true;
         } else if (flag) {
            String s2;
            if (c0 == 'r') {
               s2 = null;
            } else {
               char c1 = c0;
               s2 = "§" + c1;
            }

            s = s2;
            flag = false;
         } else {
            i++;
            if (s != null) {
               char c2 = c0;
               String s1 = s;
               method687(var0, s1 + c2, var2, var4, var6.getRGB(), var11, var12);
            } else {
               method687(var0, String.valueOf(c0), var2, var4, ColorUtil.method521(var6, var7, i, var10, var8).getRGB(), var11, var12);
            }

            var2 += var11 && FontManager.field_18LrfxnG != null
               ? FontManager.field_18LrfxnG.getWidth(String.valueOf(c0))
               : mc.textRenderer.getWidth(String.valueOf(c0));
         }
      }
   }

   public static Vec3d method690(Vec3d var0) {
      Camera camera = mc.getEntityRenderDispatcher().camera;
      int i = mc.getWindow().getHeight();
      int[] aint = new int[4];
      GL11.glGetIntegerv(2978, aint);
      Vector3f vector3f = new Vector3f();
      double d0 = var0.x - camera.getPos().x;
      double d1 = var0.y - camera.getPos().y;
      double d2 = var0.z - camera.getPos().z;
      Vector4f vector4f = new Vector4f((float)d0, (float)d1, (float)d2, 1.0F).mul(L6MsMlRU);
      Matrix4f matrix4f = new Matrix4f(field_6Zc3OK3);
      Matrix4f matrix4f1 = new Matrix4f(DL33GB2);
      matrix4f.mul(matrix4f1).project(vector4f.x(), vector4f.y(), vector4f.z(), aint, vector3f);
      return new Vec3d(vector3f.x / mc.getWindow().getScaleFactor(), (i - vector3f.y) / mc.getWindow().getScaleFactor(), vector3f.z);
   }
}
