package dev.asahikawa.recovered.other;

import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.chars.Char2ObjectArrayMap;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.WritableRaster;
import java.util.ArrayList;
import java.util.Objects;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.NativeImage.Format;
import net.minecraft.util.Identifier;

class GlyphAtlas {
   final char V4mX8;
   final char field_4Jn7cpzq;
   final Font field_1vEKVpT;
   Font PNVPT8N2n;
   final Identifier field_6xua3i;
   final int vT3s6;
   private final Char2ObjectArrayMap<Glyph> lW6Xs5P1 = new Char2ObjectArrayMap();
   int field_4a5Y;
   int SNv99KUcK;
   boolean Y76z9ZI3 = false;

   public GlyphAtlas(char var1, char var2, Font var3, Identifier var4, int var5) {
      this.V4mX8 = var1;
      this.field_4Jn7cpzq = var2;
      this.field_1vEKVpT = var3;
      this.field_6xua3i = var4;
      this.vT3s6 = var5;
   }

   public GlyphAtlas(char var1, char var2, Font var3, Font var4, Identifier var5, int var6) {
      this(var1, var2, var3, var5, var6);
      this.PNVPT8N2n = var4;
   }

   public static void method1603(Identifier var0, BufferedImage var1) {
      try {
         int i = var1.getWidth();
         int j = var1.getHeight();
         NativeImage nativeimage = new NativeImage(Format.RGBA, i, j, false);
         WritableRaster writableraster = var1.getRaster();
         ColorModel colormodel = var1.getColorModel();
         int k = writableraster.getNumBands();
         int l = writableraster.getDataBuffer().getDataType();

         Object object = switch (l) {
            case 0 -> new byte[k];
            case 1 -> new short[k];
            default -> {
               int l2 = l;
               throw new IllegalArgumentException("Unknown data buffer type: " + l2);
            }
            case 3 -> new int[k];
            case 4 -> new float[k];
            case 5 -> new double[k];
         };

         for (int i1 = 0; i1 < j; i1++) {
            for (int j1 = 0; j1 < i; j1++) {
               writableraster.getDataElements(j1, i1, object);
               int k1 = colormodel.getAlpha(object);
               int l1 = colormodel.getRed(object);
               int i2 = colormodel.getGreen(object);
               int j2 = colormodel.getBlue(object);
               int k2 = k1 << 24 | j2 << 16 | i2 << 8 | l1;
               nativeimage.setColor(j1, i1, k2);
            }
         }

         NativeImageBackedTexture nativeimagebackedtexture = new NativeImageBackedTexture(nativeimage);
         if (RenderSystem.isOnRenderThread()) {
            nativeimagebackedtexture.upload();
            MinecraftClient.getInstance().getTextureManager().registerTexture(var0, nativeimagebackedtexture);
         } else {
            RenderSystem.recordRenderCall(() -> {
               nativeimagebackedtexture.upload();
               MinecraftClient.getInstance().getTextureManager().registerTexture(var0, nativeimagebackedtexture);
            });
         }
      } catch (Throwable throwable) {
         throwable.printStackTrace();
      }
   }

   public Glyph method1604(char var1) {
      if (!this.Y76z9ZI3) {
         this.method1608();
      }

      return (Glyph)this.lW6Xs5P1.get(var1);
   }

   public void method1605() {
      MinecraftClient.getInstance().getTextureManager().destroyTexture(this.field_6xua3i);
      this.lW6Xs5P1.clear();
      this.field_4a5Y = -1;
      this.SNv99KUcK = -1;
      this.Y76z9ZI3 = false;
   }

   public boolean method1606(char var1) {
      boolean flag;
      if (var1 >= this.V4mX8 && var1 < this.field_4Jn7cpzq) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private Font method1607(char var1) {
      return this.field_1vEKVpT.canDisplay(var1) ? this.field_1vEKVpT : Objects.requireNonNullElse(this.PNVPT8N2n, this.field_1vEKVpT);
   }

   public void method1608() {
      if (!this.Y76z9ZI3) {
         int i = this.field_4Jn7cpzq - this.V4mX8 - 1;
         int j = (int)(Math.ceil(Math.sqrt(i)) * 1.5);
         this.lW6Xs5P1.clear();
         int k = 0;
         int l = 0;
         int i1 = 0;
         int j1 = 0;
         int k1 = 0;
         int l1 = 0;
         int i2 = 0;
         ArrayList<Glyph> arraylist = new ArrayList();
         AffineTransform affinetransform = new AffineTransform();
         FontRenderContext fontrendercontext = new FontRenderContext(affinetransform, true, false);

         while (k <= i) {
            char c0 = (char)(this.V4mX8 + k);
            Font font = this.method1607(c0);
            Rectangle2D rectangle2d = font.getStringBounds(String.valueOf(c0), fontrendercontext);
            int j2 = (int)Math.ceil(rectangle2d.getWidth());
            int k2 = (int)Math.ceil(rectangle2d.getHeight());
            k++;
            i1 = Math.max(i1, k1 + j2);
            j1 = Math.max(j1, l1 + k2);
            if (l >= j) {
               k1 = 0;
               l1 += i2 + this.vT3s6;
               l = 0;
               i2 = 0;
            }

            i2 = Math.max(i2, k2);
            arraylist.add(new Glyph(k1, l1, j2, k2, c0, this));
            k1 += j2 + this.vT3s6;
            l++;
         }

         BufferedImage bufferedimage = new BufferedImage(Math.max(i1 + this.vT3s6, 1), Math.max(j1 + this.vT3s6, 1), 2);
         this.field_4a5Y = bufferedimage.getWidth();
         this.SNv99KUcK = bufferedimage.getHeight();
         Graphics2D graphics2d = bufferedimage.createGraphics();
         graphics2d.setColor(new Color(255, 255, 255, 0));
         graphics2d.fillRect(0, 0, this.field_4a5Y, this.SNv99KUcK);
         graphics2d.setColor(Color.WHITE);
         graphics2d.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_OFF);
         graphics2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
         graphics2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

         for (Glyph glyph : arraylist) {
            graphics2d.setFont(this.method1607(glyph.value()));
            FontMetrics fontmetrics = graphics2d.getFontMetrics();
            graphics2d.drawString(String.valueOf(glyph.value()), glyph.u(), glyph.v() + fontmetrics.getAscent());
            this.lW6Xs5P1.put(glyph.value(), glyph);
         }

         method1603(this.field_6xua3i, bufferedimage);
         this.Y76z9ZI3 = true;
      }
   }
}
