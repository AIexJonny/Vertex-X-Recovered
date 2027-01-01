package dev.asahikawa.recovered.other;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.module.ClickGuiModule;
import it.unimi.dsi.fastutil.chars.Char2IntArrayMap;
import it.unimi.dsi.fastutil.chars.Char2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.awt.Color;
import java.awt.Font;
import java.io.Closeable;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

public class FontRenderer implements Closeable {
   private static final Char2IntArrayMap field_7HcLDl = new Char2IntArrayMap() {
      {
         this.put('0', 0);
         this.put('1', 170);
         this.put('2', 43520);
         this.put('3', 43690);
         this.put('4', 11141120);
         this.put('5', 11141290);
         this.put('6', 16755200);
         this.put('7', 11184810);
         this.put('8', 5592405);
         this.put('9', 5592575);
         this.put('A', 5635925);
         this.put('B', 5636095);
         this.put('C', 16733525);
         this.put('D', 16733695);
         this.put('E', 16777045);
         this.put('F', 16777215);
      }
   };
   private static final ExecutorService bkwaV = Executors.newCachedThreadPool();
   private final Object2ObjectMap<Identifier, ObjectList<FontRenderer.DrawEntry>> field_34M7663R = new Object2ObjectOpenHashMap();
   private final float field_3kLl;
   private final ObjectList<GlyphAtlas> field_8ryd26uwi = new ObjectArrayList();
   private final Char2ObjectArrayMap<Glyph> eC69J1Dp8 = new Char2ObjectArrayMap();
   private final int wWV8;
   private final int iX79cc;
   private final String z0A88Z5B;
   private int jFWg1kF6 = 0;
   private Font o8M7;
   private Font xQ5emm3y;
   private int field_5y0175R = -1;
   private Future<Void> QISCX7VV6;
   private boolean field_6zA123J;

   public FontRenderer(Font var1, float var2, int var3, int var4, @Nullable String var5) {
      this.field_3kLl = var2;
      this.wWV8 = var3;
      this.iX79cc = var4;
      this.z0A88Z5B = var5;
      this.method748(var1, var2);
   }

   public FontRenderer(Font var1, Font var2, float var3, int var4, int var5, @Nullable String var6) {
      this(var1, var3, var4, var5, var6);
      this.xQ5emm3y = var2.deriveFont(var3 * this.jFWg1kF6);
   }

   public FontRenderer(Font var1, float var2) {
      this(var1, var2, 256, 5, null);
   }

   public FontRenderer(Font var1, Font var2, float var3) {
      this(var1, var2, var3, 256, 5, null);
   }

   private static int method741(long var0) {
      int j = (int)(var0 >> 32);
      int var1 = (int)var0;
      int i = j;
      return var1 * (int)Math.floor((double)i / var1);
   }

   public static String method742(String var0) {
      char[] achar = var0.toCharArray();
      StringBuilder stringbuilder = new StringBuilder();

      for (int i = 0; i < achar.length; i++) {
         char c0 = achar[i];
         if (c0 == 167) {
            i++;
         } else {
            stringbuilder.append(c0);
         }
      }

      return stringbuilder.toString();
   }

   @Contract(value = "-> new", pure = true)
   @NotNull
   public static Identifier method743() {
      String s = method744();
      return Identifier.of("frogclient", "temp/" + s);
   }

   private static String method744() {
      return IntStream.range(0, 32).mapToObj(var0 -> String.valueOf((char)new Random().nextInt(97, 123))).collect(Collectors.joining());
   }

   @Contract(value = "_ -> new", pure = true)
   public static int @NotNull [] method745(int var0) {
      int i = var0 >> 16 & 0xFF;
      int j = var0 >> 8 & 0xFF;
      int k = var0 & 0xFF;
      return new int[]{i, j, k};
   }

   public static double method746(double var0, int var2) {
      if (var2 == 0) {
         return Math.floor(var0);
      }

      double d0 = Math.pow(10.0, var2);
      return Math.round(var0 * d0) / d0;
   }

   private void method747() {
      int i = (int)ClientAccess.mc.getWindow().getScaleFactor();
      if (i != this.field_5y0175R) {
         this.close();
         this.method748(this.o8M7, this.field_3kLl);
         if (this.xQ5emm3y != null) {
            this.xQ5emm3y = this.xQ5emm3y.deriveFont(this.field_3kLl * this.jFWg1kF6);
         }
      }
   }

   private void method748(Font var1, float var2) {
      if (this.field_6zA123J) {
         throw new IllegalStateException("Double call to init()");
      }

      this.field_6zA123J = true;
      this.jFWg1kF6 = this.field_5y0175R = (int)ClientAccess.mc.getWindow().getScaleFactor();
      this.o8M7 = var1.deriveFont(var2 * this.jFWg1kF6);
      if (this.z0A88Z5B != null && !this.z0A88Z5B.isEmpty()) {
         this.QISCX7VV6 = this.method749();
      }
   }

   private Future<Void> method749() {
      return bkwaV.submit(() -> {
         for (char c0 : this.z0A88Z5B.toCharArray()) {
            if (Thread.interrupted()) {
               break;
            }

            this.method752(c0);
         }

         return null;
      });
   }

   private GlyphAtlas method750(long var1) {
      int j = (int)(var1 >> 32);
      int var2 = (int)var1;
      int i = j;
      GlyphAtlas glyphatlas = this.xQ5emm3y != null
         ? new GlyphAtlas((char)i, (char)var2, this.o8M7, this.xQ5emm3y, method743(), this.iX79cc)
         : new GlyphAtlas((char)i, (char)var2, this.o8M7, method743(), this.iX79cc);
      this.field_8ryd26uwi.add(glyphatlas);
      return glyphatlas;
   }

   private Glyph method751(char var1) {
      ObjectListIterator objectlistiterator = this.field_8ryd26uwi.iterator();

      while (objectlistiterator.hasNext()) {
         GlyphAtlas glyphatlas = (GlyphAtlas)objectlistiterator.next();
         if (glyphatlas.method1606(var1)) {
            return glyphatlas.method1604(var1);
         }
      }

      int i = this.wWV8;
      char c0 = var1;
      int j = method741((long)c0 << 32 | i & 4294967295L);
      char c3 = (char)j;
      char c2 = (char)(j + this.wWV8);
      char c1 = c3;
      GlyphAtlas glyphatlas1 = this.method750((long)c1 << 32 | c2 & 4294967295L);
      return glyphatlas1.method1604(var1);
   }

   @Nullable
   private Glyph method752(char var1) {
      return (Glyph)this.eC69J1Dp8.computeIfAbsent(var1, this::method751);
   }

   public void drawString(MatrixStack var1, String var2, double var3, double var5, int var7) {
      float f = (var7 >> 16 & 0xFF) / 255.0F;
      float f1 = (var7 >> 8 & 0xFF) / 255.0F;
      float f2 = (var7 & 0xFF) / 255.0F;
      float f3 = (var7 >> 24 & 0xFF) / 255.0F;
      this.drawString(var1, var2, (float)var3, (float)var5, f, f1, f2, f3);
   }

   public void drawString(MatrixStack var1, String var2, double var3, double var5, Color var7) {
      this.drawString(var1, var2, (float)var3, (float)var5, var7.getRed() / 255.0F, var7.getGreen() / 255.0F, var7.getBlue() / 255.0F, var7.getAlpha());
   }

   public void drawString(MatrixStack var1, String var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.drawString(var1, var2, var3, var4, var5, var6, var7, var8, false);
   }

   public void drawString(MatrixStack var1, String var2, double var3, double var5, int var7, boolean var8) {
      float f = (var7 >> 16 & 0xFF) / 255.0F;
      float f1 = (var7 >> 8 & 0xFF) / 255.0F;
      float f2 = (var7 & 0xFF) / 255.0F;
      float f3 = (var7 >> 24 & 0xFF) / 255.0F;
      this.drawString(var1, var2, (float)var3, (float)var5, f, f1, f2, f3, var8);
   }

   public void drawString(MatrixStack var1, String var2, double var3, double var5, Color var7, boolean var8) {
      this.drawString(var1, var2, (float)var3, (float)var5, var7.getRed() / 255.0F, var7.getGreen() / 255.0F, var7.getBlue() / 255.0F, var7.getAlpha(), var8);
   }

   public void drawStringWithShadow(MatrixStack var1, String var2, double var3, double var5, int var7) {
      float f = (var7 >> 16 & 0xFF) / 255.0F;
      float f1 = (var7 >> 8 & 0xFF) / 255.0F;
      float f2 = (var7 & 0xFF) / 255.0F;
      float f3 = (var7 >> 24 & 0xFF) / 255.0F;
      this.drawStringWithShadow(var1, var2, (float)var3, (float)var5, f, f1, f2, f3);
   }

   public void drawStringWithShadow(MatrixStack var1, String var2, double var3, double var5, Color var7) {
      this.drawStringWithShadow(
         var1, var2, (float)var3, (float)var5, var7.getRed() / 255.0F, var7.getGreen() / 255.0F, var7.getBlue() / 255.0F, var7.getAlpha()
      );
   }

   public void drawStringWithShadow(MatrixStack var1, String var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.drawString(var1, var2, var3, var4, var5, var6, var7, var8, true);
   }

   public void drawString(MatrixStack var1, String var2, float var3, float var4, float var5, float var6, float var7, float var8, boolean var9) {
      if (this.QISCX7VV6 != null && !this.QISCX7VV6.isDone()) {
         try {
            this.QISCX7VV6.get();
         } catch (InterruptedException | ExecutionException interruptedexception) {
         }
      }

      this.method747();
      float f = var5;
      float f1 = var6;
      float f2 = var7;
      float f3 = var5;
      float f4 = var6;
      float f5 = var7;
      boolean flag = this.method753();
      if (flag) {
         Color color = ClickGuiModule.method613().method623(var4 / 10.0);
         f = color.getRed() / 255.0F;
         f1 = color.getGreen() / 255.0F;
         f2 = color.getBlue() / 255.0F;
         f3 = f;
         f4 = f1;
         f5 = f2;
      }

      var1.push();
      var1.translate(method746(var3, 1), method746(var4, 1), 0.0);
      var1.scale(1.0F / this.jFWg1kF6, 1.0F / this.jFWg1kF6, 1.0F);
      RenderSystem.enableBlend();
      RenderSystem.disableCull();
      GL11.glTexParameteri(3553, 10241, 9729);
      RenderSystem.setShader(GameRenderer::getPositionTexColorProgram);
      Matrix4f matrix4f = var1.peek().getPositionMatrix();
      char[] achar = var2.toCharArray();
      float f6 = 0.0F;
      float f7 = 0.0F;
      boolean flag1 = false;
      int i = 0;
      synchronized (this.field_34M7663R) {
         for (int j = 0; j < achar.length; j++) {
            char c0 = achar[j];
            if (flag1) {
               flag1 = false;
               char c1 = Character.toUpperCase(c0);
               if (field_7HcLDl.containsKey(c1)) {
                  int k = field_7HcLDl.get(c1);
                  int[] aint = method745(k);
                  f3 = aint[0] / 255.0F;
                  f4 = aint[1] / 255.0F;
                  f5 = aint[2] / 255.0F;
               } else if (c1 == 'R') {
                  f3 = f;
                  f4 = f1;
                  f5 = f2;
               }
            } else if (c0 == 167) {
               flag1 = true;
            } else if (c0 == '\n') {
               f7 += this.getStringHeight(var2.substring(i, j)) * this.jFWg1kF6;
               f6 = 0.0F;
               i = j + 1;
               if (flag) {
                  Color color1 = ClickGuiModule.method613().method623((var4 + f7) / 10.0);
                  f = color1.getRed() / 255.0F;
                  f1 = color1.getGreen() / 255.0F;
                  f2 = color1.getBlue() / 255.0F;
                  f3 = f;
                  f4 = f1;
                  f5 = f2;
               }
            } else {
               Glyph glyph1 = this.method752(c0);
               if (glyph1 != null) {
                  if (glyph1.value() != ' ') {
                     Identifier identifier1 = glyph1.owner().field_6xua3i;
                     if (var9) {
                        FontRenderer.DrawEntry fontrenderer$drawentry1 = new FontRenderer.DrawEntry(f6 + 1.0F, f7 + 1.0F, 0.0F, 0.0F, 0.0F, glyph1);
                        ((ObjectList)this.field_34M7663R.computeIfAbsent(identifier1, var0 -> new ObjectArrayList())).add(fontrenderer$drawentry1);
                     }

                     FontRenderer.DrawEntry fontrenderer$drawentry2 = new FontRenderer.DrawEntry(f6, f7, f3, f4, f5, glyph1);
                     ((ObjectList)this.field_34M7663R.computeIfAbsent(identifier1, var0 -> new ObjectArrayList())).add(fontrenderer$drawentry2);
                  }

                  f6 += glyph1.width();
               }
            }
         }

         ObjectIterator objectiterator = this.field_34M7663R.keySet().iterator();

         while (objectiterator.hasNext()) {
            Identifier identifier = (Identifier)objectiterator.next();
            RenderSystem.setShaderTexture(0, identifier);
            List<FontRenderer.DrawEntry> list = (List)this.field_34M7663R.get(identifier);
            BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

            for (FontRenderer.DrawEntry fontrenderer$drawentry : list) {
               float f8 = fontrenderer$drawentry.atX;
               float f9 = fontrenderer$drawentry.atY;
               float f10 = fontrenderer$drawentry.r;
               float f11 = fontrenderer$drawentry.g;
               float f12 = fontrenderer$drawentry.elementCodec;
               Glyph glyph = fontrenderer$drawentry.toDraw;
               GlyphAtlas glyphatlas = glyph.owner();
               float f13 = glyph.width();
               float f14 = glyph.height();
               float f15 = (float)glyph.u() / glyphatlas.field_4a5Y;
               float f16 = (float)glyph.v() / glyphatlas.SNv99KUcK;
               float f17 = (float)(glyph.u() + glyph.width()) / glyphatlas.field_4a5Y;
               float f18 = (float)(glyph.v() + glyph.height()) / glyphatlas.SNv99KUcK;
               bufferbuilder.vertex(matrix4f, f8 + 0.0F, f9 + f14, 0.0F).texture(f15, f18).color(f10, f11, f12, var8);
               bufferbuilder.vertex(matrix4f, f8 + f13, f9 + f14, 0.0F).texture(f17, f18).color(f10, f11, f12, var8);
               bufferbuilder.vertex(matrix4f, f8 + f13, f9 + 0.0F, 0.0F).texture(f17, f16).color(f10, f11, f12, var8);
               bufferbuilder.vertex(matrix4f, f8 + 0.0F, f9 + 0.0F, 0.0F).texture(f15, f16).color(f10, f11, f12, var8);
            }

            Type059.method1423(bufferbuilder);
         }

         this.field_34M7663R.clear();
      }

      var1.pop();
   }

   public void drawCenteredString(MatrixStack var1, String var2, double var3, double var5, int var7) {
      float f = (var7 >> 16 & 0xFF) / 255.0F;
      float f1 = (var7 >> 8 & 0xFF) / 255.0F;
      float f2 = (var7 & 0xFF) / 255.0F;
      float f3 = (var7 >> 24 & 0xFF) / 255.0F;
      this.drawStringWithShadow(var1, var2, (float)(var3 - this.getWidth(var2) / 2.0F), (float)var5, f, f1, f2, f3);
   }

   public void drawCenteredString(MatrixStack var1, String var2, double var3, double var5, Color var7) {
      this.drawStringWithShadow(
         var1,
         var2,
         (float)(var3 - this.getWidth(var2) / 2.0F),
         (float)var5,
         var7.getRed() / 255.0F,
         var7.getGreen() / 255.0F,
         var7.getBlue() / 255.0F,
         var7.getAlpha() / 255.0F
      );
   }

   public void drawCenteredString(MatrixStack var1, String var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.drawStringWithShadow(var1, var2, var3 - this.getWidth(var2) / 2.0F, var4, var5, var6, var7, var8);
   }

   public float getWidth(String var1) {
      char[] achar = method742(var1).toCharArray();
      float f = 0.0F;
      float f1 = 0.0F;

      for (char c0 : achar) {
         if (c0 == '\n') {
            f1 = Math.max(f, f1);
            f = 0.0F;
         } else {
            Glyph glyph = this.method752(c0);
            float f4;
            float f5;
            if (glyph == null) {
               float f2 = f;
               f5 = 0.0F;
               f4 = f2;
            } else {
               float f3 = f;
               f5 = (float)glyph.width() / this.jFWg1kF6;
               f4 = f3;
            }

            f = f4 + f5;
         }
      }

      return Math.max(f, f1);
   }

   public float getStringHeight(String var1) {
      char[] achar = method742(var1).toCharArray();
      if (achar.length == 0) {
         achar = new char[]{' '};
      }

      float f = 0.0F;
      float f1 = 0.0F;

      for (char c0 : achar) {
         if (c0 == '\n') {
            if (f == 0.0F) {
               float f2;
               if (this.method752(' ') == null) {
                  f2 = 0.0F;
               } else {
                  f2 = (float)Objects.requireNonNull(this.method752(' ')).height() / this.jFWg1kF6;
               }

               f = f2;
            }

            f1 += f;
            f = 0.0F;
         } else {
            Glyph glyph = this.method752(c0);
            float f3;
            if (glyph == null) {
               f3 = 0.0F;
            } else {
               f3 = (float)glyph.height() / this.jFWg1kF6;
            }

            f = Math.max(f3, f);
         }
      }

      return f + f1;
   }

   @Override
   public void close() {
      try {
         if (this.QISCX7VV6 != null && !this.QISCX7VV6.isDone() && !this.QISCX7VV6.isCancelled()) {
            this.QISCX7VV6.cancel(true);
            this.QISCX7VV6.get();
            this.QISCX7VV6 = null;
         }

         ObjectListIterator objectlistiterator = this.field_8ryd26uwi.iterator();

         while (objectlistiterator.hasNext()) {
            GlyphAtlas glyphatlas = (GlyphAtlas)objectlistiterator.next();
            glyphatlas.method1605();
         }

         this.field_8ryd26uwi.clear();
         this.eC69J1Dp8.clear();
         this.field_6zA123J = false;
      } catch (Exception exception) {
      }
   }

   public float getFontHeight(String var1) {
      return this.getStringHeight(var1);
   }

   public float getFontHeight() {
      return this.getStringHeight("A");
   }

   public void drawGradientString(MatrixStack var1, String var2, float var3, float var4) {
      this.drawString(var1, var2, var3, var4, 255.0F, 255.0F, 255.0F, 255.0F);
   }

   public void drawGradientCenteredString(MatrixStack var1, String var2, float var3, float var4) {
      this.drawGradientString(var1, var2, var3 - this.getWidth(var2) / 2.0F, var4);
   }

   private boolean method753() {
      if (ClientAccess.mc == null || ClientAccess.mc.currentScreen == null) {
         return false;
      }

      if (!(ClientAccess.mc.currentScreen instanceof Type050)) {
         return false;
      }

      ClickGuiModule clickguimodule = ClickGuiModule.method613();
      if (clickguimodule == null) {
         return false;
      }

      boolean flag;
      if (clickguimodule.style.getValue() != ClickGuiModule.Style.RainbowDelay
         && clickguimodule.colors.getValue()
         && clickguimodule.colorMode.getValue() == ClickGuiModule.ColorMode.Rainbow) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   record DrawEntry(float atX, float atY, float r, float g, float elementCodec, Glyph toDraw) {
   }
}
