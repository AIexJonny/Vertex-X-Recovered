package dev.asahikawa.recovered.hud;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.HudModule;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.module.ClickGuiModule;
import dev.asahikawa.recovered.module.HUDModule;
import dev.asahikawa.recovered.other.DrawUtil;
import java.awt.Color;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.ChatHud;

public class ChatBlur extends HudModule {
   public static ChatBlur INSTANCE;
   public final EnumSetting<ClickGuiModule.BlurType> type = this.register(new EnumSetting<>("Type", ClickGuiModule.BlurType.Radial));
   public final NumberSetting radius = this.register(new NumberSetting("Radius", 8.0, 0.0, 60.0, 0.5));
   public final NumberSetting padding = this.register(new NumberSetting("Padding", 6.0, 0.0, 12.0, 0.5));
   public final ColorSetting color = this.register(new ColorSetting("Color", new Color(0, 0, 0, 0)).method207(true));
   private final NumberSetting width = this.register(new NumberSetting("Width", -1.0, -1.0, 4000.0, 1.0, () -> false));
   private final NumberSetting height = this.register(new NumberSetting("Height", -1.0, -1.0, 4000.0, 1.0, () -> false));
   private boolean bx4xWIz;

   public ChatBlur() {
      super("ChatBlur", "Blurs the chat area.", HUDModule.Element.ChatBlur, false);
      INSTANCE = this;
   }

   @Override
   public void renderHud(DrawContext var1) {
   }

   @Override
   public float method79() {
      return 1.0F;
   }

   @Override
   public void method80(float var1, float var2, float var3, float var4) {
      this.method1839(var1, var2);
      if (this.width.getFloat() < 0.0F) {
         this.width.setValue(var3);
      }

      if (this.height.getFloat() < 0.0F) {
         this.height.setValue(var4);
      }
   }

   @Override
   public void method81() {
      this.x.setValue(-1.0);
      this.y.setValue(-1.0);
      this.width.setValue(-1.0);
      this.height.setValue(-1.0);
      this.scale.setValue(1.0);
   }

   @Override
   public void method82(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.x.setValue(var1);
      this.y.setValue(var2);
      this.width.setValue(Math.max(1.0F, var5));
      this.height.setValue(Math.max(1.0F, var6));
   }

   public void method83(boolean var1) {
      this.bx4xWIz = var1;
   }

   public void method84(DrawContext var1) {
      int[] aint = this.method86();
      if (aint == null) {
         this.method1836();
      } else {
         Color colorx = this.color.getValue();
         if (this.color.g55D5fC && colorx.getAlpha() > 0) {
            DrawUtil.method551(var1.getMatrices(), aint[0], aint[1], aint[2], aint[3], colorx);
         }

         this.method1837(aint[0], aint[1], aint[2], aint[3]);
      }
   }

   public void method85(DrawContext var1) {
      int[] aint = this.method86();
      if (aint != null) {
         if (!(this.radius.getFloat() <= 0.05F) && Frog.BLUR != null) {
            var1.draw();
            Frog.BLUR.method866(this.radius.getFloat(), aint[0], aint[1], aint[2], aint[3], this.type.getValue().ordinal(), 0.5F);
            this.method1837(aint[0], aint[1], aint[2], aint[3]);
         }
      }
   }

   private boolean Yuoh7q() {
      boolean flag;
      if (this.x.getFloat() >= 0.0F && this.y.getFloat() >= 0.0F && this.width.getFloat() >= 0.0F && this.height.getFloat() >= 0.0F) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private int[] method86() {
      if (!this.isEnabled() || mc.options.hudHidden) {
         return null;
      }

      if (this.Yuoh7q()) {
         return new int[]{
            Math.round(this.x.getFloat()),
            Math.round(this.y.getFloat()),
            Math.max(1, Math.round(this.width.getFloat())),
            Math.max(1, Math.round(this.height.getFloat()))
         };
      }

      if (!this.bx4xWIz) {
         return null;
      }

      ChatHud chathud = mc.inGameHud.getChatHud();
      if (chathud == null) {
         return null;
      }

      int i = Math.round(this.padding.getFloat());
      double d0 = chathud.getChatScale();
      int j = Math.max(1, chathud.getVisibleLineCount());
      int k = Math.max(1, (int)Math.round(chathud.getWidth() * d0) + i * 2);
      int l = Math.max(1, (int)Math.round(j * 9.0 * d0) + i * 2);
      int i1 = Math.max(0, mc.getWindow().getScaledHeight() - 40 + i - l);
      return new int[]{0, i1, k, l};
   }

   public void method87() {
      int i = Math.round(this.padding.getFloat());
      int j;
      int k;
      int l;
      int i1;
      if (this.Yuoh7q()) {
         j = Math.round(this.x.getFloat());
         k = Math.round(this.y.getFloat());
         l = Math.max(1, Math.round(this.width.getFloat()));
         i1 = Math.max(1, Math.round(this.height.getFloat()));
      } else {
         ChatHud chathud = mc.inGameHud.getChatHud();
         int l1;
         if (chathud != null) {
            l1 = chathud.getWidth();
         } else {
            l1 = 320;
         }

         int j1 = l1;
         double d1;
         if (chathud != null) {
            d1 = chathud.getChatScale();
         } else {
            d1 = 1.0;
         }

         double d0 = d1;
         int i2;
         if (chathud != null) {
            i2 = Math.max(1, chathud.getVisibleLineCount());
         } else {
            i2 = 10;
         }

         int k1 = i2;
         l = Math.max(1, (int)Math.round(j1 * d0) + i * 2);
         i1 = Math.max(1, (int)Math.round(k1 * 9.0 * d0) + i * 2);
         j = 0;
         k = Math.max(0, mc.getWindow().getScaledHeight() - 40 + i - i1);
      }

      this.method1837(j, k, l, i1);
   }
}
