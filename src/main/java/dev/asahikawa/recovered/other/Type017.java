package dev.asahikawa.recovered.other;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.recovered.Animation;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.CommandManager;
import dev.asahikawa.recovered.Easing;
import dev.asahikawa.recovered.GuiButton;
import dev.asahikawa.recovered.module.ClickGuiModule;
import java.awt.Color;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import java.util.Objects;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.math.MatrixStack;
import org.lwjgl.glfw.GLFW;

public class Type017 extends GuiButton {
   static MatrixStack CW5Er33;
   private final ColorSetting GVQX0F;
   boolean XOv345;
   boolean field_9v1ee;
   boolean field_35h7uF;
   boolean C9tE;
   private final Animation smxaB = new Animation();
   private final Animation VwYWv = new Animation();
   private final Animation field_5fwf9 = new Animation();
   private final Animation field_2xhpn = new Animation();
   private final Animation rz03 = new Animation();
   private final Animation a74f591 = new Animation();
   private final Animation L6GvJ340 = new Animation();
   private boolean field_0qUwd11;
   float[] FzfWI9t4 = new float[]{1.0F, 1.0F, 1.0F, 1.0F};
   private static final int field_9t19w6c = 41;

   public Type017(ColorSetting var1) {
      super(var1.getName());
      this.GVQX0F = var1;
      double d0 = this.WJ7R() ? 1.0 : 0.0;
      this.L6GvJ340.NaS2 = d0;
      this.L6GvJ340.field_8z31PK63 = d0;
   }

   public static boolean method370(int var0, int var1, int var2, int var3, int var4, int var5) {
      boolean flag;
      if (var4 >= var0 && var5 >= var1 && var4 <= var2 && var5 <= var3) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public static Color method371(Color var0, float var1) {
      float f = var0.getRed() / 255.0F;
      float f1 = var0.getGreen() / 255.0F;
      float f2 = var0.getBlue() / 255.0F;
      return new Color(f, f1, f2, var1);
   }

   public static void method372(int var0, int var1, int var2, int var3, float var4, float var5, float var6, float var7) {
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      bufferbuilder.vertex(CW5Er33.peek().getPositionMatrix(), var0, var1, 0.0F).color(1.0F, 1.0F, 1.0F, 1.0F);
      bufferbuilder.vertex(CW5Er33.peek().getPositionMatrix(), var0, var1 + var3, 0.0F).color(1.0F, 1.0F, 1.0F, 1.0F);
      bufferbuilder.vertex(CW5Er33.peek().getPositionMatrix(), var0 + var2, var1 + var3, 0.0F).color(var4, var5, var6, 1.0F);
      bufferbuilder.vertex(CW5Er33.peek().getPositionMatrix(), var0 + var2, var1, 0.0F).color(var4, var5, var6, 1.0F);
      BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
      RenderSystem.disableBlend();
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      bufferbuilder.vertex(CW5Er33.peek().getPositionMatrix(), var0, var1, 0.0F).color(0.0F, 0.0F, 0.0F, 0.0F);
      bufferbuilder.vertex(CW5Er33.peek().getPositionMatrix(), var0, var1 + var3, 0.0F).color(0.0F, 0.0F, 0.0F, 1.0F);
      bufferbuilder.vertex(CW5Er33.peek().getPositionMatrix(), var0 + var2, var1 + var3, 0.0F).color(0.0F, 0.0F, 0.0F, 1.0F);
      bufferbuilder.vertex(CW5Er33.peek().getPositionMatrix(), var0 + var2, var1, 0.0F).color(0.0F, 0.0F, 0.0F, 0.0F);
      BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
      RenderSystem.disableBlend();
   }

   public static void method373(int var0, int var1, int var2, int var3, int var4, int var5) {
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      bufferbuilder.vertex(CW5Er33.peek().getPositionMatrix(), var2, var1, 0.0F)
         .color((var5 >> 24 & 0xFF) / 255.0F, (var5 >> 16 & 0xFF) / 255.0F, (var5 >> 8 & 0xFF) / 255.0F, (var5 >> 24 & 0xFF) / 255.0F);
      bufferbuilder.vertex(CW5Er33.peek().getPositionMatrix(), var0, var1, 0.0F)
         .color((var4 >> 16 & 0xFF) / 255.0F, (var4 >> 8 & 0xFF) / 255.0F, (var4 & 0xFF) / 255.0F, (var4 >> 24 & 0xFF) / 255.0F);
      bufferbuilder.vertex(CW5Er33.peek().getPositionMatrix(), var0, var3, 0.0F)
         .color((var4 >> 16 & 0xFF) / 255.0F, (var4 >> 8 & 0xFF) / 255.0F, (var4 & 0xFF) / 255.0F, (var4 >> 24 & 0xFF) / 255.0F);
      bufferbuilder.vertex(CW5Er33.peek().getPositionMatrix(), var2, var3, 0.0F)
         .color((var5 >> 24 & 0xFF) / 255.0F, (var5 >> 16 & 0xFF) / 255.0F, (var5 >> 8 & 0xFF) / 255.0F, (var5 >> 24 & 0xFF) / 255.0F);
      BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
      RenderSystem.disableBlend();
   }

   public static void method374(int var0, int var1, int var2, int var3, int var4, int var5, boolean var6) {
      float f = (var4 >> 24 & 0xFF) / 255.0F;
      float f1 = (var4 >> 16 & 0xFF) / 255.0F;
      float f2 = (var4 >> 8 & 0xFF) / 255.0F;
      float f3 = (var4 & 0xFF) / 255.0F;
      float f4 = (var5 >> 24 & 0xFF) / 255.0F;
      float f5 = (var5 >> 16 & 0xFF) / 255.0F;
      float f6 = (var5 >> 8 & 0xFF) / 255.0F;
      float f7 = (var5 & 0xFF) / 255.0F;
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      bufferbuilder.vertex(CW5Er33.peek().getPositionMatrix(), var0, var1, 0.0F).color(f1, f2, f3, f);
      bufferbuilder.vertex(CW5Er33.peek().getPositionMatrix(), var0, var3, 0.0F).color(f1, f2, f3, f);
      bufferbuilder.vertex(CW5Er33.peek().getPositionMatrix(), var2, var3, 0.0F).color(f5, f6, f7, f4);
      bufferbuilder.vertex(CW5Er33.peek().getPositionMatrix(), var2, var1, 0.0F).color(f5, f6, f7, f4);
      BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
      RenderSystem.disableBlend();
   }

   public static int method375(int var0, int var1) {
      int i = ((var0 & 0xFF0000) >> 16) * (100 + var1) / 100;
      int j = ((var0 & 0xFF00) >> 8) * (100 + var1) / 100;
      int k = (var0 & 0xFF) * (100 + var1) / 100;
      return new Color(i, j, k).hashCode();
   }

   public static void method376(float var0, float var1, float var2, float var3, int var4, int var5, boolean var6) {
      if (var6) {
         var4 = method375(var4, -20);
         var5 = method375(var5, -20);
      }

      float f = (var4 >> 24 & 0xFF) / 255.0F;
      float f1 = (var4 >> 16 & 0xFF) / 255.0F;
      float f2 = (var4 >> 8 & 0xFF) / 255.0F;
      float f3 = (var4 & 0xFF) / 255.0F;
      float f4 = (var5 >> 24 & 0xFF) / 255.0F;
      float f5 = (var5 >> 16 & 0xFF) / 255.0F;
      float f6 = (var5 >> 8 & 0xFF) / 255.0F;
      float f7 = (var5 & 0xFF) / 255.0F;
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
      bufferbuilder.vertex(CW5Er33.peek().getPositionMatrix(), var2, var1, 0.0F).color(f1, f2, f3, f);
      bufferbuilder.vertex(CW5Er33.peek().getPositionMatrix(), var0, var1, 0.0F).color(f1, f2, f3, f);
      bufferbuilder.vertex(CW5Er33.peek().getPositionMatrix(), var0, var3, 0.0F).color(f5, f6, f7, f4);
      bufferbuilder.vertex(CW5Er33.peek().getPositionMatrix(), var2, var3, 0.0F).color(f5, f6, f7, f4);
      BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
      RenderSystem.disableBlend();
   }

   public static String xgUYAXiuD() {
      try {
         return (String)Toolkit.getDefaultToolkit().getSystemClipboard().getData(DataFlavor.stringFlavor);
      } catch (UnsupportedFlavorException | IOException unsupportedflavorexception) {
         return null;
      }
   }

   public static void method377(double var0, double var2, double var4, double var6, Color var8, float var9) {
      if (var0 < var4) {
         double d0 = var0;
         var0 = var4;
         var4 = d0;
      }

      if (var2 < var6) {
         double d1 = var2;
         var2 = var6;
         var6 = d1;
      }

      float f3 = (var8.getRGB() >> 24 & 0xFF) / 255.0F;
      float f = (var8.getRGB() >> 16 & 0xFF) / 255.0F;
      float f1 = (var8.getRGB() >> 8 & 0xFF) / 255.0F;
      float f2 = (var8.getRGB() & 0xFF) / 255.0F;
      RenderSystem.enableBlend();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
      bufferbuilder.vertex(CW5Er33.peek().getPositionMatrix(), (float)var0, (float)var6, 0.0F).color(f, f1, f2, f3);
      bufferbuilder.vertex(CW5Er33.peek().getPositionMatrix(), (float)var4, (float)var6, 0.0F).color(f, f1, f2, f3);
      bufferbuilder.vertex(CW5Er33.peek().getPositionMatrix(), (float)var4, (float)var2, 0.0F).color(f, f1, f2, f3);
      bufferbuilder.vertex(CW5Er33.peek().getPositionMatrix(), (float)var0, (float)var2, 0.0F).color(f, f1, f2, f3);
      BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
      RenderSystem.disableBlend();
   }

   @Override
   public void method378(DrawContext var1, int var2, int var3, float var4) {
      CW5Er33 = var1.getMatrices();
      boolean flag = this.method1290(var2, var3);
      this.method1287(flag, this.GVQX0F);
      double d0 = this.method692();
      Color color = ClickGuiModule.method613().method76(d0);
      float f = this.FqxwxK7 + this.trZf + 4.5F;
      float f1 = f - 9.0F;
      float f2 = this.h93pkM0Wz + 1.0F;
      float f3 = f2 + 9.0F;
      DrawUtil.method541(CW5Er33, f1, f2, f, f3, ColorUtil.method519(color, 255).getRGB());
      DrawUtil.method541(CW5Er33, f1 + 0.5F, f2 + 0.5F, f - 0.5F, f3 - 0.5F, ColorUtil.method519(this.GVQX0F.getValue(), 255).getRGB());
      float f4 = this.method1038(this.h93pkM0Wz, this.Hp1TqA - 0.5F);
      if (flag && InputUtil.isKeyPressed(mc.getWindow().getHandle(), 340)) {
         this.method717("Reset Default", this.FqxwxK7 + 3.0F, f4, Bdw137Bs6);
      } else {
         this.method717(this.getName(), this.FqxwxK7 + 3.0F, f4, Bdw137Bs6);
      }

      Animation animation2;
      double d2;
      if (this.C9tE) {
         Animation animation = this.smxaB;
         d2 = 1.0;
         animation2 = animation;
      } else {
         Animation animation1 = this.smxaB;
         d2 = 0.0;
         animation2 = animation1;
      }

      double d1 = animation2.method1843(d2, 200L, Easing.CubicInOut);
      if (d1 > 0.01) {
         float f12;
         if (mc.currentScreen instanceof Type050) {
            f12 = (float)ClickGuiModule.method613().u8F3AEz2;
         } else {
            f12 = 1.0F;
         }

         float f5 = f12;
         float f6 = (float)((d1 - 1.0) * 8.0);
         RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, f5 * (float)d1);
         var1.getMatrices().push();
         var1.getMatrices().translate(0.0F, f6, 0.0F);
         int i = (int)this.FqxwxK7 - 1;
         int j = (int)this.h93pkM0Wz - 1;
         int k = (int)(this.FqxwxK7 + this.trZf + 7.0F) + 1;
         int l = (int)Math.round(this.h93pkM0Wz + this.Hp1TqA + (this.method386() + 41) * d1) + 1;
         var1.enableScissor(i, j, k, l);
         int i1 = (int)this.FqxwxK7;
         int j1 = (int)(this.h93pkM0Wz + this.Hp1TqA);
         int k1 = this.V8sxcw();
         int l1 = this.method386();
         int i2 = j1 + l1 + 4;
         int j2 = i2 + 8;
         this.method388(this.GVQX0F, i1, j1, i1, j2, i1, i2, var2, var3);
         float f7 = (float)Math.max(0.0, Math.min(1.0, ((float)d1 - 0.35) / 0.65));
         RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, f5 * f7);
         float f8 = j1 + l1 + 18;
         float f9 = this.method1038(f8, this.method739());
         double d25 = this.FqxwxK7 + 3.0F;
         double d26 = f9;
         Type017 type0172;
         String s2;
         double d7;
         double d8;
         int k2;
         if (this.method382(var2, var3)) {
            double d4 = d26;
            double d3 = d25;
            String s = "copy";
            Type017 type017 = this;
            k2 = O47L0QMcm;
            d8 = d4;
            d7 = d3;
            s2 = s;
            type0172 = type017;
         } else {
            double d6 = d26;
            double d5 = d25;
            String s1 = "copy";
            Type017 type0171 = this;
            k2 = Bdw137Bs6;
            d8 = d6;
            d7 = d5;
            s2 = s1;
            type0172 = type0171;
         }

         type0172.method717(s2, d7, d8, k2);
         d25 = this.FqxwxK7 + this.trZf - 2.3F - this.method1039("paste") + 11.7F - 4.6F;
         d26 = f9;
         Type017 type0175;
         String s5;
         double d13;
         double d14;
         int l2;
         if (this.method384(var2, var3)) {
            double d10 = d26;
            double d9 = d25;
            String s3 = "paste";
            Type017 type0173 = this;
            l2 = O47L0QMcm;
            d14 = d10;
            d13 = d9;
            s5 = s3;
            type0175 = type0173;
         } else {
            double d12 = d26;
            double d11 = d25;
            String s4 = "paste";
            Type017 type0174 = this;
            l2 = Bdw137Bs6;
            d14 = d12;
            d13 = d11;
            s5 = s4;
            type0175 = type0174;
         }

         type0175.method717(s5, d13, d14, l2);
         float f10 = f8 + this.method739();
         float f11 = this.method1038(f10, this.method739());
         d25 = this.FqxwxK7 + 3.0F;
         d26 = f11;
         Type017 type01710;
         String s10;
         double d23;
         double d24;
         int i3;
         if (this.GVQX0F.JD4fEM07) {
            double d16 = d26;
            double d15 = d25;
            String s6 = "rainbow";
            Type017 type0176 = this;
            i3 = ColorUtil.method519(color, 255).getRGB();
            d24 = d16;
            d23 = d15;
            s10 = s6;
            type01710 = type0176;
         } else {
            double d18 = d26;
            double d17 = d25;
            String s7 = "rainbow";
            Type017 type0177 = this;
            if (this.method383(var2, var3)) {
               double d20 = d18;
               double d19 = d17;
               String s8 = s7;
               Type017 type0178 = type0177;
               i3 = O47L0QMcm;
               d24 = d20;
               d23 = d19;
               s10 = s8;
               type01710 = type0178;
            } else {
               double d22 = d18;
               double d21 = d17;
               String s9 = s7;
               Type017 type0179 = type0177;
               i3 = Bdw137Bs6;
               d24 = d22;
               d23 = d21;
               s10 = s9;
               type01710 = type0179;
            }
         }

         type01710.method717(s10, d23, d24, i3);
         var1.disableScissor();
         var1.getMatrices().pop();
         RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, f5);
      }
   }

   @Override
   public void method379(int var1, int var2, int var3) {
      if (var3 == 0 && this.method1290(var1, var2) && InputUtil.isKeyPressed(mc.getWindow().getHandle(), 340)) {
         this.XOv345 = false;
         this.field_9v1ee = false;
         this.field_35h7uF = false;
         this.GVQX0F.setValue(this.GVQX0F.method209());
         this.GVQX0F.JD4fEM07 = this.GVQX0F.method211();
         if (this.GVQX0F.tTz6) {
            this.GVQX0F.g55D5fC = this.GVQX0F.method210();
         }

         method1036();
      } else {
         if (var3 == 0) {
            int i = (int)this.FqxwxK7;
            int j = (int)(this.h93pkM0Wz + this.Hp1TqA);
            int k = this.V8sxcw();
            int l = this.method386();
            int i1 = k + 3;
            byte b0 = 7;
            byte b1 = 7;
            int j1 = j + l + 4;
            int k1 = j1 + b1 + 1;
            if (method370(i, j, i + k, j + l, var1, var2)) {
               this.XOv345 = true;
            }

            if (method370(i, k1, i + i1, k1 + b0, var1, var2)) {
               this.field_9v1ee = true;
            }

            if (method370(i, j1, i + k, j1 + b1, var1, var2)) {
               this.field_35h7uF = true;
            }
         }

         if (this.method1290(var1, var2)) {
            if (var3 == 1) {
               method1036();
               this.C9tE = !this.C9tE;
            } else if (var3 == 0 && this.GVQX0F.tTz6) {
               method1036();
               boolean flag = this.GVQX0F.g55D5fC = !this.GVQX0F.g55D5fC;
            }
         }

         if (var3 == 0 && this.method383(var1, var2) && this.C9tE) {
            boolean flag1 = this.GVQX0F.JD4fEM07 = !this.GVQX0F.JD4fEM07;
         }

         if (var3 == 0 && this.method382(var1, var2) && this.C9tE) {
            method1036();
            String s = String.format(
               "#%02x%02x%02x%02x",
               this.GVQX0F.getValue().getAlpha(),
               this.GVQX0F.getValue().getRed(),
               this.GVQX0F.getValue().getGreen(),
               this.GVQX0F.getValue().getBlue()
            );
            StringSelection stringselection = new StringSelection(s);
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            clipboard.setContents(stringselection, stringselection);
            CommandManager.method1538("Copied the color to your clipboard.");
         }

         if (var3 == 0 && this.method384(var1, var2) && this.C9tE) {
            try {
               if (xgUYAXiuD() != null) {
                  if (Objects.requireNonNull(xgUYAXiuD()).startsWith("#")) {
                     String s1 = Objects.requireNonNull(xgUYAXiuD());
                     int l1 = Integer.valueOf(s1.substring(1, 3), 16);
                     int i2 = Integer.valueOf(s1.substring(3, 5), 16);
                     int j2 = Integer.valueOf(s1.substring(5, 7), 16);
                     int k2 = Integer.valueOf(s1.substring(7, 9), 16);
                     this.GVQX0F.setValue(new Color(i2, j2, k2, l1));
                  } else {
                     String[] astring = xgUYAXiuD().split(",");
                     this.GVQX0F.setValue(new Color(Integer.parseInt(astring[0]), Integer.parseInt(astring[1]), Integer.parseInt(astring[2])));
                  }
               }
            } catch (Exception exception) {
               exception.printStackTrace();
               CommandManager.method1538("§4Bad color format! Use Hex (#FFFFFFFF)");
               this.GVQX0F.method205(-1);
            }
         }
      }
   }

   @Override
   public boolean WJ7R() {
      return this.GVQX0F.g55D5fC;
   }

   @Override
   public void method380() {
      Type017 type0172;
      boolean flag;
      if (!this.GVQX0F.isVisible()) {
         Type017 type017 = this;
         flag = true;
         type0172 = type017;
      } else {
         Type017 type0171 = this;
         flag = false;
         type0172 = type0171;
      }

      type0172.DyfdmL4(flag);
   }

   @Override
   public void method381(int var1, int var2, int var3) {
      this.field_35h7uF = false;
      this.field_9v1ee = false;
      this.XOv345 = false;
   }

   public boolean method382(int var1, int var2) {
      float f = this.h93pkM0Wz + this.Hp1TqA + this.method386() + 18.0F;
      int i = (int)this.method1038(f, this.method739());
      return method370((int)((int)this.FqxwxK7 + 2.3F), i, (int)((int)this.FqxwxK7 + 2.3F) + this.method1039("copy"), i + this.method739(), var1, var2);
   }

   public boolean method383(int var1, int var2) {
      float f = this.h93pkM0Wz + this.Hp1TqA + this.method386() + 18.0F;
      float f1 = f + this.method739();
      int i = (int)this.method1038(f1, this.method739());
      return method370((int)((int)this.FqxwxK7 + 2.3F), i, (int)((int)this.FqxwxK7 + 2.3F) + this.method1039("rainbow"), i + this.method739(), var1, var2);
   }

   public boolean method384(int var1, int var2) {
      float f = this.h93pkM0Wz + this.Hp1TqA + this.method386() + 18.0F;
      int i = (int)this.method1038(f, this.method739());
      int j = (int)(this.FqxwxK7 + this.trZf - 2.3F - this.method1039("paste") + 11.7F - 4.6F);
      return method370(j, i, j + this.method1039("paste"), i + this.method739(), var1, var2);
   }

   @Override
   public int method385() {
      return this.C9tE ? super.method385() + this.method386() + 41 : super.method385();
   }

   private int V8sxcw() {
      return (int)(this.trZf + 7.4F);
   }

   private int method386() {
      return this.V8sxcw();
   }

   private static void method387(long var0, long var2) {
      int l = (int)(var0 >> 32);
      int var1 = (int)var0;
      int j = l;
      l = (int)(var2 >> 32);
      int var3 = (int)var2;
      int k = l;
      int i = new Color(0, 0, 0, 160).getRGB();
      DrawUtil.method541(CW5Er33, j, var1, j + k, var1 + 1, i);
      DrawUtil.method541(CW5Er33, j, var1 + var3 - 1, j + k, var1 + var3, i);
      DrawUtil.method541(CW5Er33, j, var1 + 1, j + 1, var1 + var3 - 1, i);
      DrawUtil.method541(CW5Er33, j + k - 1, var1 + 1, j + k, var1 + var3 - 1, i);
   }

   public void method388(ColorSetting var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      int i = this.V8sxcw();
      int j = this.method386();
      byte b0 = 7;
      byte b1 = 7;
      if (this.XOv345 && (GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), 0) != 1 || !method370(var2, var3, var2 + i, var3 + j, var8, var9))) {
         this.XOv345 = false;
      }

      if (!this.XOv345) {
         this.FzfWI9t4 = Color.RGBtoHSB(var1.getValue().getRed(), var1.getValue().getGreen(), var1.getValue().getBlue(), null);
      }

      float[] afloat = new float[]{this.FzfWI9t4[0], this.FzfWI9t4[1], this.FzfWI9t4[2], var1.getValue().getAlpha() / 255.0F};
      if (this.field_9v1ee && (GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), 0) != 1 || !method370(var4, var5, var4 + i, var5 + b0, var8, var9))) {
         this.field_9v1ee = false;
      }

      if (this.field_35h7uF && (GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), 0) != 1 || !method370(var6, var7, var6 + i, var7 + b1, var8, var9))) {
         this.field_35h7uF = false;
      }

      if (this.field_9v1ee) {
         float f = Math.min(Math.max(var4, var8), var4 + i);
         afloat[0] = (f - var4) / i;
      }

      if (this.field_35h7uF) {
         float f6 = Math.min(Math.max(var6, var8), var6 + i);
         afloat[3] = 1.0F - (f6 - var6) / i;
      }

      if (this.XOv345) {
         float f7 = Math.min(Math.max(var2, var8), var2 + i);
         float f1 = Math.min(Math.max(var3, var9), var3 + j);
         afloat[1] = (f7 - var2) / i;
         afloat[2] = 1.0F - (f1 - var3) / j;
      }

      int j3 = Color.HSBtoRGB(afloat[0], 1.0F, 1.0F);
      float f2 = (j3 >> 16 & 0xFF) / 255.0F;
      float f3 = (j3 >> 8 & 0xFF) / 255.0F;
      float f4 = (j3 & 0xFF) / 255.0F;
      method372(var2, var3, i, j, f2, f3, f4, afloat[3]);
      int i3 = j;
      int l2 = i;
      int k2 = var3;
      int j2 = var2;
      method387((long)j2 << 32 | k2 & 4294967295L, (long)l2 << 32 | i3 & 4294967295L);
      int k = (int)(var2 + afloat[1] * i);
      int l = (int)(var3 + j - afloat[2] * j);
      int i1 = (int)(var4 + i * afloat[0]);
      int j1 = (int)(var6 + i - i * afloat[3]);
      if (!this.field_0qUwd11) {
         this.VwYWv.NaS2 = k;
         this.VwYWv.field_8z31PK63 = k;
         this.field_5fwf9.NaS2 = l;
         this.field_5fwf9.field_8z31PK63 = l;
         this.rz03.NaS2 = i1;
         this.rz03.field_8z31PK63 = i1;
         this.a74f591.NaS2 = j1;
         this.a74f591.field_8z31PK63 = j1;
         this.field_0qUwd11 = true;
      }

      long k1 = this.XOv345 ? 40L : 120L;
      int l1 = (int)Math.round(this.VwYWv.method1843(k, k1, Easing.SineOut));
      int i2 = (int)Math.round(this.field_5fwf9.method1843(l, k1, Easing.SineOut));
      this.method389(var4, var5, i, b0, afloat[0], this.field_9v1ee);
      var1.setValue(method371(new Color(Color.HSBtoRGB(afloat[0], afloat[1], afloat[2])), afloat[3]));
      double d0 = this.field_2xhpn.method1843(this.XOv345 ? 1.0 : 0.0, 120L, Easing.CubicInOut);
      float f5 = (float)(1.0 + 0.8 * d0);
      CW5Er33.push();
      CW5Er33.translate(l1, i2, 0.0);
      CW5Er33.scale(f5, f5, 1.0F);
      CW5Er33.translate(-l1, -i2, 0.0);
      DrawUtil.method542(CW5Er33, l1, i2, var1.getValue());
      CW5Er33.pop();
      this.method390(var6, var7, i - 1, b1, f2, f3, f4, afloat[3], this.field_35h7uF);
   }

   public void method389(int var1, int var2, int var3, int var4, float var5, boolean var6) {
      int i = 0;
      if (var4 > var3) {
         DrawUtil.method541(CW5Er33, var1, var2, var1 + var3, var2 + 4, -65536);
         var2 += 4;

         for (int j = 0; j < 6; j++) {
            int k = Color.HSBtoRGB(i / 6.0F, 1.0F, 1.0F);
            int l = Color.HSBtoRGB((i + 1) / 6.0F, 1.0F, 1.0F);
            method376(var1, var2 + i * (var4 / 6.0F), var1 + var3, var2 + (i + 1) * (var4 / 6.0F), k, l, false);
            i++;
         }

         int j1 = (int)(var2 + var4 * var5) - 4;
         long i2 = var6 ? 40L : 120L;
         int i1 = (int)Math.round(this.rz03.method1843(j1, i2, Easing.SineOut));
         DrawUtil.method541(CW5Er33, var1, i1 - 1, var1 + var3, i1 + 1, -1);
         method377(var1, i1 - 1, var1 + var3, i1 + 1, Color.BLACK, 1.0F);
      } else {
         for (int k1 = 0; k1 < 6; k1++) {
            int j2 = Color.HSBtoRGB(i / 6.0F, 1.0F, 1.0F);
            int l2 = Color.HSBtoRGB((i + 1) / 6.0F, 1.0F, 1.0F);
            method374(var1 + i * (var3 / 6), var2, var1 + (i + 1) * (var3 / 6) + 3, var2 + var4, j2, l2, true);
            i++;
         }

         int l1 = (int)(var1 + var3 * var5);
         long k2 = var6 ? 40L : 120L;
         int i3 = (int)Math.round(this.rz03.method1843(l1, k2, Easing.SineOut));
         DrawUtil.method541(CW5Er33, i3 - 1, var2 - 1.2F, i3 + 1, var2 + var4 + 1.2F, -1);
         method377(i3 - 1.2, var2 - 1.2, i3 + 1.2, var2 + var4 + 1.2, Color.BLACK, 0.1F);
      }
   }

   public void method390(int var1, int var2, int var3, int var4, float var5, float var6, float var7, float var8, boolean var9) {
      boolean flag = true;
      int i = var4 / 2;

      for (int j = -i; j < var3; j += i) {
         if (!flag) {
            DrawUtil.method541(CW5Er33, var1 + j, var2, var1 + j + i, var2 + var4, -1);
            DrawUtil.method541(CW5Er33, var1 + j, var2 + i, var1 + j + i, var2 + var4, -7303024);
            if (j < var3 - i) {
               int k = var1 + j + i;
               int l = Math.min(var1 + var3, var1 + j + i * 2);
               DrawUtil.method541(CW5Er33, k, var2, l, var2 + var4, -7303024);
               DrawUtil.method541(CW5Er33, k, var2 + i, l, var2 + var4, -1);
            }
         }

         boolean flag1;
         if (!flag) {
            flag1 = true;
         } else {
            flag1 = false;
         }

         flag = flag1;
      }

      method373(var1, var2, var1 + var3, var2 + var4, new Color(var5, var6, var7, 1.0F).getRGB(), 0);
      int k1 = (int)(var1 + var3 - var3 * var8);
      long j1;
      if (var9) {
         j1 = 40L;
      } else {
         j1 = 120L;
      }

      long l1 = j1;
      int i1 = (int)Math.round(this.a74f591.method1843(k1, l1, Easing.SineOut));
      DrawUtil.method541(CW5Er33, i1 - 1, var2 - 1.2F, i1 + 1, var2 + var4 + 1.2F, -1);
      method377(i1 - 1.2, var2 - 1.2, i1 + 1.2, var2 + var4 + 1.2, Color.BLACK, 0.1F);
   }
}
