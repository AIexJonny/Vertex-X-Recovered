package dev.asahikawa.recovered.other;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.recovered.CleanerManager;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.ConfigFiles;
import dev.asahikawa.recovered.TradeManager;
import dev.asahikawa.recovered.XrayManager;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Objects;
import net.minecraft.block.Block;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.util.StringHelper;

public class Type042 extends Type029 {
   private final ConfigFiles field_6pbfwhk;
   private final ArrayList<Type042.ItemPlate> field_7zCmsi27 = new ArrayList<>();
   private final ArrayList<Type042.ItemPlate> field_0v4U21NE8 = new ArrayList<>();
   private boolean U5Kr = true;
   private boolean v4MfI = false;
   private String pk5M3QOQ = "Search";

   public Type042(ConfigFiles var1) {
      this(ClientAccess.mc.getWindow().getScaledWidth() / 2.0F - 100.0F, ClientAccess.mc.getWindow().getScaledHeight() / 2.0F - 150.0F, 200.0F, 300.0F, var1);
   }

   public Type042(float var1, float var2, float var3, float var4, ConfigFiles var5) {
      super(var1, var2, var3, var4, "Items", null);
      this.field_6pbfwhk = var5;
      this.method879();
      int i = 0;

      for (Block block : Registries.BLOCK) {
         this.field_0v4U21NE8.add(new Type042.ItemPlate(i, i * 20, block.asItem(), block.getTranslationKey()));
         i++;
      }

      for (Item item : Registries.ITEM) {
         this.field_0v4U21NE8.add(new Type042.ItemPlate(i, i * 20, item, item.getTranslationKey()));
         i++;
      }
   }

   @Override
   public void method647(DrawContext var1, int var2, int var3) {
      super.method647(var1, var2, var3);
      boolean flag = DrawUtil.method555(var2, var3, this.D0383() + this.method654() - 90.0F, this.gyPM() + 3.0F, 70.0, 10.0);
      MatrixStack matrixstack6 = var1.getMatrices();
      float f24 = this.D0383() + this.method654() - 90.0F;
      float f25 = this.gyPM() + 3.0F;
      MatrixStack matrixstack2;
      float f8;
      float f9;
      float f10;
      float f11;
      Color color;
      if (flag) {
         float f3 = 10.0F;
         float f2 = 70.0F;
         float f1 = f25;
         float f = f24;
         MatrixStack matrixstack = matrixstack6;
         color = new Color(-981236861, true);
         f11 = f3;
         f10 = f2;
         f9 = f1;
         f8 = f;
         matrixstack2 = matrixstack;
      } else {
         float f7 = 10.0F;
         float f6 = 70.0F;
         float f5 = f25;
         float f4 = f24;
         MatrixStack matrixstack1 = matrixstack6;
         color = new Color(-984131753, true);
         f11 = f7;
         f10 = f6;
         f9 = f5;
         f8 = f4;
         matrixstack2 = matrixstack1;
      }

      DrawUtil.method551(matrixstack2, f8, f9, f10, f11, color);
      FontManager.field_59qr15F
         .drawString(var1.getMatrices(), this.pk5M3QOQ, this.D0383() + this.method654() - 86.0F, this.gyPM() + 7.0F, new Color(14013909).getRGB());
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      int k;
      if (this.U5Kr) {
         k = new Color(14013909).getRGB();
      } else {
         k = Color.GRAY.getRGB();
      }

      int i = k;
      int l;
      if (this.U5Kr) {
         l = Color.GRAY.getRGB();
      } else {
         l = new Color(12434877).getRGB();
      }

      int j = l;
      BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);
      bufferbuilder.vertex(this.D0383() + 1.5F, this.gyPM() + 29.0F, 0.0F).color(Color.DARK_GRAY.getRGB());
      bufferbuilder.vertex(this.D0383() + 8.0F, this.gyPM() + 29.0F, 0.0F).color(i);
      bufferbuilder.vertex(this.D0383() + 8.0F, this.gyPM() + 19.0F, 0.0F).color(i);
      bufferbuilder.vertex(this.D0383() + 48.0F, this.gyPM() + 19.0F, 0.0F).color(i);
      bufferbuilder.vertex(this.D0383() + 54.0F, this.gyPM() + 29.0F, 0.0F).color(i);
      bufferbuilder.vertex(this.D0383() + 52.0F, this.gyPM() + 25.0F, 0.0F).color(j);
      bufferbuilder.vertex(this.D0383() + 52.0F, this.gyPM() + 19.0F, 0.0F).color(j);
      bufferbuilder.vertex(this.D0383() + 92.0F, this.gyPM() + 19.0F, 0.0F).color(j);
      bufferbuilder.vertex(this.D0383() + 100.0F, this.gyPM() + 29.0F, 0.0F).color(Color.GRAY.getRGB());
      bufferbuilder.vertex(this.D0383() + this.method654() - 1.0F, this.gyPM() + 29.0F, 0.0F).color(Color.DARK_GRAY.getRGB());
      BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
      FontManager.field_59qr15F.drawString(var1.getMatrices(), "All", this.D0383() + 25.0F, this.gyPM() + 25.0F, i);
      FontManager.field_59qr15F.drawString(var1.getMatrices(), "Selected", this.D0383() + 60.0F, this.gyPM() + 25.0F, j);
      if (!this.U5Kr && this.field_7zCmsi27.isEmpty()) {
         FontManager.field_18LrfxnG
            .drawCenteredString(
               var1.getMatrices(),
               "It's empty here yet",
               this.D0383() + this.method654() / 2.0F,
               this.gyPM() + this.method656() / 2.0F,
               new Color(12434877).getRGB()
            );
      }

      var1.enableScissor((int)this.D0383(), (int)(this.gyPM() + 30.0F), (int)(this.D0383() + this.method654()), (int)(this.gyPM() + this.method656() - 1.0F));
      ArrayList<Type042.ItemPlate> arraylist;
      if (this.U5Kr) {
         arraylist = this.field_0v4U21NE8;
      } else {
         arraylist = this.field_7zCmsi27;
      }

      for (Type042.ItemPlate type042$itemplate : arraylist) {
         if (!(type042$itemplate.offset + this.gyPM() + 25.0F + this.Asxg1116() > this.gyPM() + this.method656())
            && !(type042$itemplate.offset + this.Asxg1116() + this.gyPM() + 10.0F < this.gyPM())) {
            var1.getMatrices().push();
            var1.getMatrices().translate(this.D0383() + 6.0F, type042$itemplate.offset + this.gyPM() + 32.0F + this.Asxg1116(), 0.0F);
            var1.drawItem(type042$itemplate.item().getDefaultStack(), 0, 0);
            var1.getMatrices().pop();
            FontManager.field_18LrfxnG
               .drawString(
                  var1.getMatrices(),
                  I18n.translate(type042$itemplate.key(), new Object[0]),
                  this.D0383() + 26.0F,
                  type042$itemplate.offset + this.gyPM() + 38.0F + this.Asxg1116(),
                  new Color(12434877).getRGB()
               );
            boolean flag1 = DrawUtil.method555(
               var2, var3, this.D0383() + this.method654() - 20.0F, type042$itemplate.offset + this.gyPM() + 35.0F + this.Asxg1116(), 11.0, 11.0
            );
            matrixstack6 = var1.getMatrices();
            f24 = this.D0383() + this.method654() - 20.0F;
            f25 = type042$itemplate.offset + this.gyPM() + 35.0F + this.Asxg1116();
            MatrixStack matrixstack5;
            float f20;
            float f21;
            float f22;
            float f23;
            Color color1;
            if (flag1) {
               float f15 = 11.0F;
               float f14 = 11.0F;
               float f13 = f25;
               float f12 = f24;
               MatrixStack matrixstack3 = matrixstack6;
               color1 = new Color(-981828998, true);
               f23 = f15;
               f22 = f14;
               f21 = f13;
               f20 = f12;
               matrixstack5 = matrixstack3;
            } else {
               float f19 = 11.0F;
               float f18 = 11.0F;
               float f17 = f25;
               float f16 = f24;
               MatrixStack matrixstack4 = matrixstack6;
               color1 = new Color(-984131753, true);
               f23 = f19;
               f22 = f18;
               f21 = f17;
               f20 = f16;
               matrixstack5 = matrixstack4;
            }

            DrawUtil.method551(matrixstack5, f20, f21, f22, f23, color1);
            boolean flag2 = this.field_7zCmsi27.stream().anyMatch(var1x -> Objects.equals(var1x.key, type042$itemplate.key));
            if (this.U5Kr && !flag2) {
               FontManager.field_18LrfxnG
                  .drawString(
                     var1.getMatrices(), "+", this.D0383() + this.method654() - 17.0F, type042$itemplate.offset + this.gyPM() + 37.0F + this.Asxg1116(), -1
                  );
            } else {
               FontManager.field_18LrfxnG
                  .drawString(
                     var1.getMatrices(), "-", this.D0383() + this.method654() - 16.5, type042$itemplate.offset + this.gyPM() + 37.5 + this.Asxg1116(), -1
                  );
            }
         }
      }

      Type042 type0422;
      ArrayList arraylist1;
      if (this.U5Kr) {
         Type042 type042 = this;
         arraylist1 = this.field_0v4U21NE8;
         type0422 = type042;
      } else {
         Type042 type0421 = this;
         arraylist1 = this.field_7zCmsi27;
         type0422 = type0421;
      }

      type0422.method659(arraylist1.size() * 20);
      var1.disableScissor();
   }

   @Override
   public void method648(double var1, double var3, int var5) {
      super.method648(var1, var3, var5);
      if (DrawUtil.method555(var1, var3, this.D0383() + 8.0F, this.gyPM() + 19.0F, 52.0, 19.0)) {
         this.U5Kr = true;
         this.method658();
      }

      if (DrawUtil.method555(var1, var3, this.D0383() + 54.0F, this.gyPM() + 19.0F, 70.0, 19.0)) {
         this.U5Kr = false;
         this.method658();
      }

      if (DrawUtil.method555(var1, var3, this.D0383() + this.method654() - 90.0F, this.gyPM() + 3.0F, 70.0, 10.0)) {
         this.v4MfI = true;
         this.pk5M3QOQ = "";
      }

      for (Type042.ItemPlate type042$itemplate : Lists.newArrayList(this.U5Kr ? this.field_0v4U21NE8 : this.field_7zCmsi27)) {
         if (!((int)(type042$itemplate.offset + this.gyPM() + 50.0F) + this.Asxg1116() > this.gyPM() + this.method656())) {
            String s = type042$itemplate.key().replace("item.minecraft.", "").replace("block.minecraft.", "");
            if (DrawUtil.method555(
               var1, var3, this.D0383() + this.method654() - 20.0F, type042$itemplate.offset + this.gyPM() + 35.0F + this.Asxg1116(), 10.0, 10.0
            )) {
               boolean flag = this.field_7zCmsi27.stream().anyMatch(var1x -> Objects.equals(var1x.key(), type042$itemplate.key));
               if (this.U5Kr && !flag) {
                  if (this.field_6pbfwhk instanceof TradeManager trademanager1) {
                     if (!trademanager1.method848(s)) {
                        trademanager1.method850(s);
                        this.method879();
                     }
                  } else if (this.field_6pbfwhk instanceof CleanerManager cleanermanager1) {
                     if (!cleanermanager1.method1710(s)) {
                        cleanermanager1.method850(s);
                        this.method879();
                     }
                  } else {
                     ConfigFiles configfiles = this.field_6pbfwhk;
                     XrayManager xraymanager1;
                     if (configfiles instanceof XrayManager && !(xraymanager1 = (XrayManager)configfiles).method848(s)) {
                        xraymanager1.method850(s);
                        this.method879();
                     }
                  }
               } else {
                  if (this.field_6pbfwhk instanceof TradeManager trademanager) {
                     trademanager.method849(s);
                  } else if (this.field_6pbfwhk instanceof CleanerManager cleanermanager) {
                     cleanermanager.method849(s);
                  } else if (this.field_6pbfwhk instanceof XrayManager xraymanager) {
                     xraymanager.method849(s);
                  }

                  this.method879();
               }
            }
         }
      }
   }

   @Override
   public void method649(int var1, int var2, int var3) {
      if (var1 != 70
         || !InputUtil.isKeyPressed(ClientAccess.mc.getWindow().getHandle(), 341) && !InputUtil.isKeyPressed(ClientAccess.mc.getWindow().getHandle(), 345)) {
         if (this.v4MfI) {
            switch (var1) {
               case 32:
                  String s = this.pk5M3QOQ;
                  this.pk5M3QOQ = s + " ";
                  break;
               case 256:
                  this.v4MfI = false;
                  this.pk5M3QOQ = "Search";
                  this.method880();
                  break;
               case 259:
                  this.pk5M3QOQ = Type041.method840(this.pk5M3QOQ);
                  this.method880();
                  if (Objects.equals(this.pk5M3QOQ, "")) {
                     this.v4MfI = false;
                     this.pk5M3QOQ = "Search";
                  }
            }
         }
      } else {
         Type042 type0422;
         boolean flag;
         if (!this.v4MfI) {
            Type042 type042 = this;
            flag = true;
            type0422 = type042;
         } else {
            Type042 type0421 = this;
            flag = false;
            type0422 = type0421;
         }

         type0422.v4MfI = flag;
      }
   }

   @Override
   public void method650(char var1, int var2) {
      if (StringHelper.isValidChar(var1) && this.v4MfI) {
         char c0 = var1;
         String s = this.pk5M3QOQ;
         this.pk5M3QOQ = s + c0;
         this.method880();
      }
   }

   private void method879() {
      this.field_7zCmsi27.clear();
      int i = 0;

      for (Item item : Registries.ITEM) {
         if (this.field_6pbfwhk instanceof TradeManager trademanager) {
            if (trademanager.method848(item.getTranslationKey())) {
               this.field_7zCmsi27.add(new Type042.ItemPlate(i, i * 20, item.asItem(), item.getTranslationKey()));
               i++;
            }
         } else if (this.field_6pbfwhk instanceof CleanerManager cleanermanager) {
            if (cleanermanager.method1710(item.getTranslationKey())) {
               this.field_7zCmsi27.add(new Type042.ItemPlate(i, i * 20, item.asItem(), item.getTranslationKey()));
               i++;
            }
         } else {
            ConfigFiles configfiles = this.field_6pbfwhk;
            XrayManager xraymanager;
            if (configfiles instanceof XrayManager && (xraymanager = (XrayManager)configfiles).method848(item.getTranslationKey())) {
               this.field_7zCmsi27.add(new Type042.ItemPlate(i, i * 20, item.asItem(), item.getTranslationKey()));
               i++;
            }
         }
      }
   }

   private void method880() {
      this.field_0v4U21NE8.clear();
      this.method658();
      int i = 0;

      for (Item item : Registries.ITEM) {
         if (this.pk5M3QOQ.equals("Search")
            || this.pk5M3QOQ.isEmpty()
            || item.getTranslationKey().contains(this.pk5M3QOQ)
            || item.getName().getString().toLowerCase().contains(this.pk5M3QOQ.toLowerCase())) {
            this.field_0v4U21NE8.add(new Type042.ItemPlate(i, i * 20, item, item.getTranslationKey()));
            i++;
         }
      }
   }

   private record ItemPlate(float id, float offset, Item item, String key) {
   }
}
