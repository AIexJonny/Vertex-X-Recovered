package dev.asahikawa.recovered.other;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.recovered.module.ClickGuiModule;
import java.awt.Color;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class Type029 {
   private final String T6p7EZQ1C;
   private final Identifier field_9WNBDI7rH;
   private float eRcMg;
   private float field_4SEH8566;
   private float uv24;
   private float field_1Pcx9;
   private float lrBgsFbxf;
   private float field_9E80hIJB;
   private float field_4yJ8;
   private float IY90;
   private float DX4YX2;
   private boolean MFZII2;
   private boolean zVVkU2;
   private boolean field_95IAT8B;
   private boolean VV0K20xZ;
   private boolean field_3XIw1LzO = true;

   protected Type029(float var1, float var2, float var3, float var4, String var5, Identifier var6) {
      this.method652(var1);
      this.method653(var2);
      this.method655(var3);
      this.method657(var4);
      this.T6p7EZQ1C = var5;
      this.field_9WNBDI7rH = var6;
   }

   protected void method647(DrawContext var1, int var2, int var3) {
      this.IY90 = Type010.method286(this.IY90, this.field_4yJ8, 12.0F);
      Color color = new Color(-983868581, true);
      RenderSystem.enableBlend();
      DrawUtil.method550(var1.getMatrices(), this.eRcMg, this.field_4SEH8566, this.uv24 + 10.0F, this.field_1Pcx9, -1072689136);
      DrawUtil.method551(var1.getMatrices(), this.eRcMg + 0.5F, this.field_4SEH8566, this.uv24 + 9.0F, 16.0F, new Color(1593835520, true));
      Color color1 = ClickGuiModule.method613().method76(((double)this.eRcMg + this.field_4SEH8566) / 20.0);
      DrawUtil.method544(
         var1.getMatrices(),
         this.eRcMg + 2.0F,
         this.field_4SEH8566 + 16.0F,
         this.eRcMg + 2.0F + this.uv24 / 2.0F - 2.0F,
         this.field_4SEH8566 + 16.5F,
         ColorUtil.method519(color1, 0),
         color1
      );
      DrawUtil.method544(
         var1.getMatrices(),
         this.eRcMg + 2.0F + this.uv24 / 2.0F - 2.0F,
         this.field_4SEH8566 + 16.0F,
         this.eRcMg + 2.0F + this.uv24 - 4.0F,
         this.field_4SEH8566 + 16.5F,
         color1,
         ColorUtil.method519(color1, 0)
      );
      if (FontManager.field_18LrfxnG != null) {
         FontManager.field_18LrfxnG.drawString(var1.getMatrices(), this.T6p7EZQ1C, this.eRcMg + 4.0F, this.field_4SEH8566 + 5.5F, -1);
      }

      boolean flag = DrawUtil.method555(var2, var3, this.eRcMg + this.uv24 - 4.0F, this.field_4SEH8566 + 3.0F, 10.0, 10.0);
      MatrixStack matrixstack6 = var1.getMatrices();
      float f26 = this.eRcMg + this.uv24 - 4.0F;
      float f27 = this.field_4SEH8566 + 3.0F;
      MatrixStack matrixstack2;
      float f10;
      float f11;
      float f12;
      float f13;
      Color color2;
      if (flag) {
         float f5 = 10.0F;
         float f4 = 10.0F;
         float f3 = f27;
         float f2 = f26;
         MatrixStack matrixstack = matrixstack6;
         color2 = new Color(-982026377, true);
         f13 = f5;
         f12 = f4;
         f11 = f3;
         f10 = f2;
         matrixstack2 = matrixstack;
      } else {
         float f9 = 10.0F;
         float f8 = 10.0F;
         float f7 = f27;
         float f6 = f26;
         MatrixStack matrixstack1 = matrixstack6;
         color2 = new Color(-984131753, true);
         f13 = f9;
         f12 = f8;
         f11 = f7;
         f10 = f6;
         matrixstack2 = matrixstack1;
      }

      DrawUtil.method549(matrixstack2, f10, f11, f12, f13, color2, color);
      float f = (this.method656() - 35.0F) / this.DX4YX2;
      boolean flag1 = DrawUtil.method555(var2, var3, this.eRcMg + this.uv24, this.field_4SEH8566 + 19.0F, 6.0, this.method656() - 34.0F);
      matrixstack6 = var1.getMatrices();
      f26 = this.eRcMg + this.uv24;
      f27 = this.field_4SEH8566 + 19.0F;
      float f28 = this.method656() - 34.0F;
      MatrixStack matrixstack5;
      float f22;
      float f23;
      float f24;
      float f25;
      Color color3;
      if (flag1) {
         float f17 = f28;
         float f16 = 6.0F;
         float f15 = f27;
         float f14 = f26;
         MatrixStack matrixstack3 = matrixstack6;
         color3 = new Color(1595085587, true);
         f25 = f17;
         f24 = f16;
         f23 = f15;
         f22 = f14;
         matrixstack5 = matrixstack3;
      } else {
         float f21 = f28;
         float f20 = 6.0F;
         float f19 = f27;
         float f18 = f26;
         MatrixStack matrixstack4 = matrixstack6;
         color3 = new Color(1593835520, true);
         f25 = f21;
         f24 = f20;
         f23 = f19;
         f22 = f18;
         matrixstack5 = matrixstack4;
      }

      DrawUtil.method549(matrixstack5, f22, f23, f24, f25, color3, color);
      DrawUtil.method551(
         var1.getMatrices(),
         this.eRcMg + this.uv24,
         Math.max(this.field_4SEH8566 + 19.0F - this.field_4yJ8 * f, this.field_4SEH8566 + 19.0F),
         6.0F,
         Math.min((this.method656() - 34.0F) * f, this.method656() - 34.0F),
         new Color(-1590611663, true)
      );
      DrawUtil.method548(
         var1.getMatrices(), this.eRcMg + this.uv24 - 2.0F, this.field_4SEH8566 + 5.0F, this.eRcMg + this.uv24 + 4.0F, this.field_4SEH8566 + 11.0F, -1
      );
      DrawUtil.method548(
         var1.getMatrices(), this.eRcMg + this.uv24 - 2.0F, this.field_4SEH8566 + 11.0F, this.eRcMg + this.uv24 + 4.0F, this.field_4SEH8566 + 5.0F, -1
      );
      RenderSystem.disableBlend();
      if (this.VV0K20xZ) {
         float f1 = (var3 - this.field_4SEH8566 - 19.0F) / (this.method656() - 34.0F);
         this.field_4yJ8 = -(f1 * this.DX4YX2);
         this.field_4yJ8 = Type020.method475(this.field_4yJ8, -this.DX4YX2 + (this.method656() - 40.0F), 0.0F);
      }

      this.zVVkU2 = DrawUtil.method555(var2, var3, this.D0383(), this.gyPM(), this.method654(), this.method656());
      DrawUtil.method548(
         var1.getMatrices(),
         this.D0383() + this.method654(),
         this.gyPM() + this.method656() - 3.0F,
         this.D0383() + this.method654() + 7.0F,
         this.gyPM() + this.method656() - 10.0F,
         color.getRGB()
      );
      DrawUtil.method548(
         var1.getMatrices(),
         this.D0383() + this.method654() + 5.0F,
         this.gyPM() + this.method656() - 3.0F,
         this.D0383() + this.method654() + 7.0F,
         this.gyPM() + this.method656() - 5.0F,
         color.getRGB()
      );
   }

   protected void method648(double var1, double var3, int var5) {
      if (DrawUtil.method555(var1, var3, this.eRcMg + this.uv24 - 4.0F, this.field_4SEH8566 + 3.0F, 10.0, 10.0)) {
         this.cry2dN3u(false);
      } else if (DrawUtil.method555(var1, var3, this.eRcMg, this.field_4SEH8566, this.uv24, 10.0)) {
         if (Type030.field_6X31 == null) {
            this.MFZII2 = true;
         }

         if (Type030.field_6X31 == null) {
            Type030.field_6X31 = this;
         }

         Type030.Iw4e2906W = this;
         this.lrBgsFbxf = (int)(var1 - this.D0383());
         this.field_9E80hIJB = (int)(var3 - this.gyPM());
      } else if (DrawUtil.method555(var1, var3, this.eRcMg + this.uv24, this.field_4SEH8566 + this.field_1Pcx9 - 10.0F, 10.0, 10.0)) {
         Type030.Iw4e2906W = this;
         this.lrBgsFbxf = (int)(var1 - this.method654());
         this.field_9E80hIJB = (int)(var3 - this.method656());
         this.field_95IAT8B = true;
      } else {
         if (DrawUtil.method555(var1, var3, this.eRcMg + this.uv24, this.field_4SEH8566 + 19.0F, 6.0, this.method656() - 34.0F)) {
            Type030.Iw4e2906W = this;
            this.lrBgsFbxf = (int)(var1 - this.method654());
            this.field_9E80hIJB = (int)(var3 - this.method656());
            this.VV0K20xZ = true;
         }
      }
   }

   protected void method649(int var1, int var2, int var3) {
   }

   protected void method650(char var1, int var2) {
   }

   protected void DyfdmL4(int var1) {
      if (this.zVVkU2) {
         this.field_4yJ8 += var1 * 2;
         this.field_4yJ8 = Type020.method475(this.field_4yJ8, -this.DX4YX2 + (this.method656() - 40.0F), 0.0F);
      }
   }

   public void method651(double var1, double var3, int var5) {
      this.MFZII2 = false;
      this.field_95IAT8B = false;
      this.VV0K20xZ = false;
      Type030.field_6X31 = null;
   }

   protected float D0383() {
      return this.eRcMg;
   }

   protected void method652(float var1) {
      this.eRcMg = var1;
   }

   protected float gyPM() {
      return this.field_4SEH8566;
   }

   protected void method653(float var1) {
      this.field_4SEH8566 = var1;
   }

   protected float method654() {
      return this.uv24;
   }

   protected void method655(float var1) {
      this.uv24 = var1;
   }

   protected float method656() {
      return this.field_1Pcx9;
   }

   protected void method657(float var1) {
      this.field_1Pcx9 = var1;
   }

   protected float Asxg1116() {
      return this.IY90;
   }

   protected void method658() {
      this.IY90 = 0.0F;
      this.field_4yJ8 = 0.0F;
   }

   protected void method659(float var1) {
      this.DX4YX2 = var1;
   }

   public boolean method660() {
      return this.field_3XIw1LzO;
   }

   public void cry2dN3u(boolean var1) {
      this.field_3XIw1LzO = var1;
   }

   public Identifier method661() {
      return this.field_9WNBDI7rH;
   }
}
