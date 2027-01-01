package dev.asahikawa.recovered.other;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.GuiComponent;
import dev.asahikawa.recovered.NamedFeature;
import dev.asahikawa.recovered.module.ClickGuiModule;
import dev.asahikawa.recovered.module.ClientSettingModule;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Random;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;

public class Type050 extends Screen {
   private static Type050 INSTANCE = new Type050();
   private final ArrayList<Type032> WcuR857 = new ArrayList<>();
   private static String field_95ZOa9;
   private static String K7b1PC5z;
   private static float l7E8Iaf;
   private float maE0k5y;
   private float field_42AIqz;
   private float s20k;
   private float field_893R;
   private float field_0Iqk1S5Jp;
   private boolean Att3 = false;
   private final Random SC9o2v9 = new Random();
   private final ArrayList<Type050.Snowflake> dmHK7 = new ArrayList<>();
   private static final String[] Dy6s = new String[]{"左键拖动 右键展开/折叠", "滚轮是上下移动 SHIFT+滚轮是左右移动", "SHIFT+左键 快捷键按 切换功能(按住/松开)触发", "SHIFT+左键 功能按钮 重置设置", "文本设置 右键编辑"};
   private static final String[] field_9fkI7A = new String[]{
      "LMB drag, RMB expand/collapse",
      "Scroll up/down, SHIFT+scroll left/right",
      "SHIFT+LMB: toggle hold/release",
      "SHIFT+LMB: reset this setting",
      "RMB on String setting: edit"
   };

   public Type050() {
      super(Text.literal("Frog"));
      INSTANCE = this;
      this.method1180();
   }

   public static Type050 method1179() {
      if (INSTANCE == null) {
         INSTANCE = new Type050();
      }

      return INSTANCE;
   }

   private void method1180() {
      int i = ClickGuiModule.method613() != null ? ClickGuiModule.method613().categoryWidth.getInt() : 101;
      int j = ClickGuiModule.method613() != null ? ClickGuiModule.method613().moduleButtonWidth.getInt() : 93;
      int k = Math.max(i, j);
      int l = k + 1;
      int i1 = 0;

      for (ClientModule.Category clientmodule$category : ClientModule.Category.values()) {
         if (clientmodule$category != ClientModule.Category.HUD) {
            i1++;
         }
      }

      int l1 = 10;
      int i2 = 4;
      boolean flag = ClickGuiModule.method613() != null && ClickGuiModule.method613().uI.getValue() == ClickGuiModule.Ui.Purple;
      if (flag) {
         l1 = 9;
         i2 = 5;
         this.Att3 = true;
      } else if (ClientAccess.mc != null && ClientAccess.mc.getWindow() != null) {
         int j2 = ClientAccess.mc.getWindow().getScaledWidth();
         int j1 = ClientAccess.mc.getWindow().getScaledHeight();
         int k1 = i1 * k + (i1 - 1);
         l1 = Math.round(((float)j2 - k1) / 2.0F);
         i2 = Math.round(j1 / 6.0F);
         this.Att3 = true;
      }

      int k2 = Math.round(((float)k - j) / 2.0F);
      int l2 = l1 - l;

      for (final ClientModule.Category clientmodule$category1 : ClientModule.Category.values()) {
         if (clientmodule$category1 != ClientModule.Category.HUD) {
            l2 += l;
            if (clientmodule$category1 == ClientModule.Category.Client) {
               this.WcuR857.add(new Type035(clientmodule$category1.toString(), clientmodule$category1, l2 + k2, i2, true));
            } else {
               this.WcuR857.add(new Type032(clientmodule$category1.toString(), clientmodule$category1, l2 + k2, i2, true) {
                  @Override
                  public void method289() {
                     for (ClientModule clientmodule : Frog.MODULE.getModules()) {
                        if (clientmodule.getCategory().equals(clientmodule$category1)) {
                           this.method695(new Type043(clientmodule));
                        }
                     }
                  }
               });
            }
         }
      }

      this.WcuR857.forEach(var0 -> var0.method709().sort(Comparator.comparing(NamedFeature::getName)));
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      field_95ZOa9 = null;
      float f = (float)ClickGuiModule.method613().u8F3AEz2;
      RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, f);
      GuiComponent.WN66asquJ = var1;
      this.renderBackground(var1, var2, var3, var4);
      ClickGuiModule clickguimodule = ClickGuiModule.method613();
      this.method1181(var1, clickguimodule, f);
      if (!this.Att3 && ClientAccess.mc != null && ClientAccess.mc.getWindow() != null && clickguimodule != null) {
         this.method1182(var1, clickguimodule);
      }

      float f1 = f;
      ClickGuiModule clickguimodule1 = clickguimodule;
      int j = var3;
      int i = var2;
      DrawContext drawcontext = var1;
      this.method1183(drawcontext, (long)i << 32 | j & 4294967295L, clickguimodule1, f1);
      float f3 = f;
      ClickGuiModule clickguimodule2 = clickguimodule;
      float f2 = var4;
      int l = var3;
      int k = var2;
      DrawContext drawcontext1 = var1;
      this.method1186(drawcontext1, (long)k << 32 | l & 4294967295L, f2, clickguimodule2, f3);
      RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
   }

   private void method1181(DrawContext var1, ClickGuiModule var2, float var3) {
      if (var2 != null) {
         var2.V8sxcw();
         if (var2.uI.getValue() == ClickGuiModule.Ui.Purple) {
            var1.fill(0, 0, var1.getScaledWindowWidth(), var1.getScaledWindowHeight(), new Color(23, 17, 22, 180).getRGB(), new Color(34, 25, 36, 180).getRGB());
         }
      }

      if (var2 != null && var2.colorMode.getValue() == ClickGuiModule.ColorMode.Spectrum && var3 > 0.0F) {
         var2.method619(var1.getScaledWindowHeight());
      }
   }

   private void method1182(DrawContext var1, ClickGuiModule var2) {
      int i = var2.categoryWidth.getInt();
      int j = var2.moduleButtonWidth.getInt();
      int k = Math.max(i, j);
      int l = k + 1;
      int i1 = this.WcuR857.size();
      if (i1 > 0) {
         int j1 = ClientAccess.mc.getWindow().getScaledWidth();
         int k1 = ClientAccess.mc.getWindow().getScaledHeight();
         int l1;
         int i2;
         if (var2.uI.getValue() == ClickGuiModule.Ui.Purple) {
            l1 = 9;
            i2 = 5;
         } else {
            int j2 = i1 * k + (i1 - 1);
            l1 = Math.round(((float)j1 - j2) / 2.0F);
            i2 = Math.round(k1 / 6.0F);
         }

         int l2 = Math.round(((float)k - j) / 2.0F);
         int k2 = l1 - l;

         for (Type032 type032 : this.WcuR857) {
            k2 += l;
            type032.method698(k2 + l2);
            type032.method701(i2);
         }
      }

      this.Att3 = true;
   }

   private void method1183(DrawContext var1, long var2, ClickGuiModule var4, float var5) {
      int l = (int)(var2 >> 32);
      int var3 = (int)var2;
      int k = l;
      boolean flag = false;

      for (Type032 type032 : this.WcuR857) {
         if (type032.hOoHe6c) {
            flag = true;
            break;
         }
      }

      boolean flag1 = flag;
      float f = var5;
      ClickGuiModule clickguimodule = var4;
      int j = var3;
      int i = k;
      DrawContext drawcontext = var1;
      this.method1184(drawcontext, (long)i << 32 | j & 4294967295L, clickguimodule, f, flag1);
      this.method1185(var4, var5, flag);
      float f1 = this.maE0k5y + this.s20k;
      float f2 = this.field_42AIqz + this.field_893R;
      this.WcuR857.forEach(var2x -> var2x.method710(f1, f2));
   }

   private void method1184(DrawContext var1, long var2, ClickGuiModule var4, float var5, boolean var6) {
      int j = (int)(var2 >> 32);
      int var3 = (int)var2;
      int i = j;
      float f = 0.0F;
      float f1 = 0.0F;
      if (var4 != null && var4.mouseMove.getValue() && !var6) {
         float f2 = var4.mouseMoveStrength.getFloat() * var5;
         float f3 = var1.getScaledWindowWidth() / 2.0F;
         float f4 = var1.getScaledWindowHeight() / 2.0F;
         float f5 = f3 <= 0.0F ? 0.0F : (i - f3) / f3;
         float f6 = f4 <= 0.0F ? 0.0F : (var3 - f4) / f4;
         f5 = Math.max(-1.0F, Math.min(1.0F, f5));
         f6 = Math.max(-1.0F, Math.min(1.0F, f6));
         f = f5 * f2;
         f1 = f6 * f2;
      }

      float f7 = var4 != null ? var4.mouseMoveSmooth.getFloat() : 0.0F;
      if (f7 <= 0.0F) {
         this.maE0k5y = f;
         this.field_42AIqz = f1;
      } else {
         float f8 = Type010.method285() * f7;
         if (f8 < 0.0F) {
            f8 = 0.0F;
         }

         if (f8 > 0.35F) {
            f8 = 0.35F;
         }

         this.maE0k5y = this.maE0k5y + (f - this.maE0k5y) * f8;
         this.field_42AIqz = this.field_42AIqz + (f1 - this.field_42AIqz) * f8;
      }
   }

   private void method1185(ClickGuiModule var1, float var2, boolean var3) {
      float f = 0.0F;
      float f1 = 0.0F;
      float f2 = 0.0F;
      if (var1 != null && var1.walkShake.getValue() && !var3 && ClientAccess.mc.player != null) {
         Vec3d vec3d = ClientAccess.mc.player.getVelocity();
         float f3 = (float)Math.sqrt(vec3d.x * vec3d.x + vec3d.z * vec3d.z);
         float f4 = f3 > 0.003F ? Math.min(1.0F, f3 * 18.0F) : 0.0F;
         if (f4 > 0.0F) {
            float f5 = Type010.method285();
            float f6 = var1.walkShakeSpeed.getFloat();
            this.field_0Iqk1S5Jp += f5 * f6 * (0.4F + 0.6F * f4);
         }

         float f9 = var1.walkShakeStrength.getFloat() * f4 * var2;
         f2 = var1.walkShakeMax.getFloat() * var2;
         f = (float)Math.sin(this.field_0Iqk1S5Jp) * f9;
         f1 = (float)Math.cos(this.field_0Iqk1S5Jp * 2.0F) * f9 * 0.35F;
         f = Math.max(-f2, Math.min(f2, f));
         f1 = Math.max(-f2, Math.min(f2, f1));
      }

      float f7 = var1 != null ? var1.walkShakeSmooth.getFloat() : 0.0F;
      if (f7 <= 0.0F) {
         this.s20k = f;
         this.field_893R = f1;
      } else {
         float f8 = Type010.method285() * f7;
         if (f8 < 0.0F) {
            f8 = 0.0F;
         }

         if (f8 > 0.35F) {
            f8 = 0.35F;
         }

         this.s20k = this.s20k + (f - this.s20k) * f8;
         this.field_893R = this.field_893R + (f1 - this.field_893R) * f8;
      }

      if (f2 > 0.0F) {
         this.s20k = Math.max(-f2, Math.min(f2, this.s20k));
         this.field_893R = Math.max(-f2, Math.min(f2, this.field_893R));
      }
   }

   private void method1186(DrawContext var1, long var2, float var4, ClickGuiModule var5, float var6) {
      int i3 = (int)(var2 >> 32);
      int var3 = (int)var2;
      int k2 = i3;
      int i = Integer.MAX_VALUE;
      int j = Integer.MAX_VALUE;
      int k = Integer.MIN_VALUE;
      int l = Integer.MIN_VALUE;

      for (Type032 type032 : this.WcuR857) {
         i = Math.min(i, type032.method696());
         j = Math.min(j, type032.method699());
         k = Math.max(k, type032.method696() + type032.method703());
         l = Math.max(l, type032.method699() + type032.method385());
      }

      byte b0 = 16;
      int l2 = Math.max(8, i - b0);
      int i1 = Math.max(6, j - b0);
      int j1 = Math.min(var1.getScaledWindowWidth() - l2 - 8, k - i + b0 * 2);
      int k1 = Math.min(var1.getScaledWindowHeight() - i1 - 6, l - j + b0 * 2 + 24);
      boolean flag = k2 >= l2 && k2 <= l2 + j1 && var3 >= i1 && var3 <= i1 + k1;
      int l1 = flag ? 242 : 227;
      if (var5 != null && var5.blur.getValue() && var6 > 0.01F) {
         float f = 1.0F + (var5.radius.getFloat() - 1.0F) * var6;
         Frog.BLUR.method865(f, 0.0F, 0.0F, var1.getScaledWindowWidth(), var1.getScaledWindowHeight(), var5.blurType.getValue().ordinal());
      }

      this.method1192(var1);
      this.WcuR857.forEach(var4x -> var4x.method378(var1, k2, var3, var4));
      int j2 = var3;
      int i2 = k2;
      DrawContext drawcontext = var1;
      this.method1191(drawcontext, (long)i2 << 32 | j2 & 4294967295L);
      if (var5 != null && var5.tips.getValue()) {
         this.method1187(var1, var5, l1);
      }
   }

   private void method1187(DrawContext var1, ClickGuiModule var2, int var3) {
      byte b0 = FontManager.method182() ? (byte)1 : (byte)0;
      byte b1 = FontManager.method183() ? (byte)1 : (byte)0;
      float f3;
      if (b0 != 0 && FontManager.field_18LrfxnG != null) {
         f3 = FontManager.field_18LrfxnG.getFontHeight();
      } else {
         f3 = Type031.method656();
      }

      float f = f3;
      float f1 = 6.0F;
      byte b2 = 5;
      float f2 = var1.getScaledWindowHeight() - f1 - f * b2;
      byte b3 = 6;
      int i = Math.round(f2);
      boolean flag1;
      if (ClientSettingModule.INSTANCE != null && ClientSettingModule.INSTANCE.chinese.getValue()) {
         flag1 = true;
      } else {
         flag1 = false;
      }

      boolean flag = flag1;
      byte b9;
      if (var2.colorMode.getValue() == ClickGuiModule.ColorMode.Spectrum) {
         b9 = 1;
      } else {
         b9 = 0;
      }

      byte b4 = b9;
      String[] astring1;
      if (flag) {
         astring1 = Dy6s;
      } else {
         astring1 = field_9fkI7A;
      }

      String[] astring = astring1;

      for (int j = 0; j < astring.length; j++) {
         int k = (int)(i + f * j);
         String s1 = astring[j];
         byte b8 = b1;
         byte b7 = b0;
         int i1 = var3;
         byte b6 = b4;
         ClickGuiModule clickguimodule = var2;
         int l = k;
         byte b5 = b3;
         String s = s1;
         DrawContext drawcontext = var1;
         this.method1188(drawcontext, s, (long)b5 << 32 | l & 4294967295L, clickguimodule, (long)b6 << 32 | i1 & 4294967295L, (long)b7 << 32 | b8 & 4294967295L);
      }
   }

   private void method1188(DrawContext var1, String var2, long var3, ClickGuiModule var5, long var6, long var8) {
      int i1 = (int)(var3 >> 32);
      int var4 = (int)var3;
      int j = i1;
      i1 = (int)(var6 >> 32);
      int var7 = (int)var6;
      int k = i1;
      i1 = (int)(var8 >> 32);
      int var9 = (int)var8;
      int l = i1;
      double d0 = k != 0 ? var4 * 0.25 : var4 / 10.0;
      Color color = var5.method623(d0);
      int i = ColorUtil.method519(color, var7).getRGB();
      Type031.method687(var1, var2, j, var4, i, l != 0, var9 != 0);
   }

   public boolean mouseClicked(double var1, double var3, int var5) {
      this.WcuR857.forEach(var5x -> var5x.method379((int)var1, (int)var3, var5));
      return super.mouseClicked(var1, var3, var5);
   }

   public boolean mouseReleased(double var1, double var3, int var5) {
      this.WcuR857.forEach(var5x -> var5x.method381((int)var1, (int)var3, var5));
      return super.mouseReleased(var1, var3, var5);
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (InputUtil.isKeyPressed(ClientAccess.mc.getWindow().getHandle(), 340)) {
         if (var7 < 0.0) {
            this.WcuR857.forEach(var0 -> var0.method698(var0.method697() - 15));
         } else if (var7 > 0.0) {
            this.WcuR857.forEach(var0 -> var0.method698(var0.method697() + 15));
         }
      } else if (var7 < 0.0) {
         this.WcuR857.forEach(var0 -> var0.method701(var0.method700() - 15));
      } else if (var7 > 0.0) {
         this.WcuR857.forEach(var0 -> var0.method701(var0.method700() + 15));
      }

      return super.mouseScrolled(var1, var3, var5, var7);
   }

   public boolean keyPressed(int var1, int var2, int var3) {
      this.WcuR857.forEach(var1x -> var1x.method694(var1));
      return super.keyPressed(var1, var2, var3);
   }

   public boolean charTyped(char var1, int var2) {
      this.WcuR857.forEach(var2x -> var2x.method693(var1, var2));
      return super.charTyped(var1, var2);
   }

   public boolean shouldPause() {
      return false;
   }

   public final ArrayList<Type032> method1189() {
      return this.WcuR857;
   }

   public int method1190() {
      return -ClickGuiModule.method613().textOffset.getInt() - 6;
   }

   public static void V8sxcw(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         field_95ZOa9 = var0;
      }
   }

   private void method1191(DrawContext var1, long var2) {
      int l = (int)(var2 >> 32);
      int var3 = (int)var2;
      int k = l;
      if (field_95ZOa9 != null) {
         K7b1PC5z = field_95ZOa9;
      }

      float f = field_95ZOa9 != null ? 1.0F : 0.0F;
      ClickGuiModule clickguimodule = ClickGuiModule.method613();
      float f1 = clickguimodule != null ? clickguimodule.tooltipFade.getFloat() : 14.0F;
      float f2 = Math.max(0.001F, Type010.method285() * f1);
      l7E8Iaf = l7E8Iaf + (f - l7E8Iaf) * Math.min(1.0F, f2);
      if (!(l7E8Iaf <= 0.02F) && K7b1PC5z != null && !K7b1PC5z.isEmpty()) {
         if (ClientAccess.mc.currentScreen instanceof Type050) {
            boolean flag = FontManager.method182() && FontManager.field_18LrfxnG != null;
            float f3 = flag ? FontManager.field_18LrfxnG.getWidth(K7b1PC5z) : Type031.method682(K7b1PC5z);
            float f4 = flag ? FontManager.field_18LrfxnG.getFontHeight() : Type031.method656();
            float f5 = Math.min(k + 12.0F, var1.getScaledWindowWidth() - f3 - 12.0F);
            float f6 = Math.max(2.0F, Math.min(var3 - f4 - 6.0F, var1.getScaledWindowHeight() - f4 - 8.0F));
            int i = new Color(0, 0, 0, Math.round(205.0F * l7E8Iaf)).getRGB();
            DrawUtil.method541(var1.getMatrices(), f5, f6, f5 + f3 + 8.0F, f6 + f4 + 6.0F, i);
            int j = ColorUtil.method520(-1, Math.round(255.0F * l7E8Iaf));
            Type031.method687(var1, K7b1PC5z, f5 + 4.0F, f6 + 3.0F, j, flag, true);
         }
      }
   }

   private void method1192(DrawContext var1) {
      ClickGuiModule clickguimodule = ClickGuiModule.method613();
      if (clickguimodule != null && clickguimodule.snow.getValue()) {
         float f = (float)clickguimodule.u8F3AEz2;
         if (!(f <= 0.01F)) {
            int i = var1.getScaledWindowWidth();
            int j = var1.getScaledWindowHeight();
            int k = Math.max(0, clickguimodule.snowAmount.getInt());

            while (this.dmHK7.size() < k) {
               boolean flag = true;
               int k1 = j;
               int j1 = i;
               this.dmHK7.add(this.method1194((long)j1 << 32 | k1 & 4294967295L, flag));
            }

            while (this.dmHK7.size() > k) {
               this.dmHK7.remove(this.dmHK7.size() - 1);
            }

            float f1 = Type010.method285();
            if (f1 <= 0.0F) {
               f1 = 0.016F;
            }

            float f2 = clickguimodule.snowSpeed.getFloat();
            float f3 = clickguimodule.snowSize.getFloat();
            float f4 = clickguimodule.snowWind.getFloat();
            int l = (int)Math.round((double)clickguimodule.snowAlpha.getInt() * f);
            l = Math.max(0, Math.min(255, l));
            Color color = new Color(255, 255, 255, l);

            for (int i1 = 0; i1 < this.dmHK7.size(); i1++) {
               Type050.Snowflake type050$snowflake = this.dmHK7.get(i1);
               type050$snowflake.field_05cQu6k = type050$snowflake.field_05cQu6k + f2 * type050$snowflake.HV4t5k * f1;
               type050$snowflake.field_4SkoA = type050$snowflake.field_4SkoA
                  + (f4 * f1 + (float)Math.sin(type050$snowflake.field_05cQu6k * 0.02F + type050$snowflake.h35z30) * type050$snowflake.EmIMKzE * f1);
               float f5 = Math.max(0.3F, f3 * type050$snowflake.o48iCN);
               if (type050$snowflake.field_05cQu6k > j + f5 + 2.0F || type050$snowflake.field_4SkoA < -10.0F || type050$snowflake.field_4SkoA > i + 10.0F) {
                  boolean flag1 = false;
                  int i2 = j;
                  int l1 = i;
                  this.dmHK7.set(i1, this.method1194((long)l1 << 32 | i2 & 4294967295L, flag1));
               } else if (clickguimodule.snowShape.getValue() == ClickGuiModule.SnowShape.Circle) {
                  DrawUtil.method557(var1.getMatrices(), type050$snowflake.field_4SkoA, type050$snowflake.field_05cQu6k, f5, color, 16);
               } else {
                  MatrixStack matrixstack1 = var1.getMatrices();
                  float f10 = type050$snowflake.field_4SkoA;
                  float f11 = type050$snowflake.field_05cQu6k;
                  int k2 = color.getRGB();
                  float f9 = type050$snowflake.h35z30 + type050$snowflake.field_05cQu6k * 0.01F;
                  int j2 = k2;
                  float f8 = f5;
                  float f7 = f11;
                  float f6 = f10;
                  MatrixStack matrixstack = matrixstack1;
                  this.method1193(matrixstack, (long)Float.floatToRawIntBits(f6) << 32 | Float.floatToRawIntBits(f7) & 4294967295L, f8, j2, f9);
               }
            }
         }
      } else {
         if (!this.dmHK7.isEmpty()) {
            this.dmHK7.clear();
         }
      }
   }

   private void method1193(MatrixStack var1, long var2, float var4, int var5, float var6) {
      float f7 = Float.intBitsToFloat((int)(var2 >> 32));
      float var3 = Float.intBitsToFloat((int)var2);
      float f6 = f7;
      float f = var4 * 0.45F;
      float f1 = 0.65F;

      for (int i = 0; i < 2; i++) {
         double d0 = var6 + i * Math.PI;
         float f2 = (float)Math.cos(d0) * var4;
         float f3 = (float)Math.sin(d0) * var4;
         DrawUtil.method548(var1, f6 - f2, var3 - f3, f6 + f2, var3 + f3, var5);
         float f4 = f6 + f2 * f1;
         float f5 = var3 + f3 * f1;
         DrawUtil.method548(var1, f4, f5, f4 + (float)Math.cos(d0 + (Math.PI / 6)) * f, f5 + (float)Math.sin(d0 + (Math.PI / 6)) * f, var5);
         DrawUtil.method548(var1, f4, f5, f4 + (float)Math.cos(d0 - (Math.PI / 6)) * f, f5 + (float)Math.sin(d0 - (Math.PI / 6)) * f, var5);
      }
   }

   private Type050.Snowflake method1194(long var1, boolean var3) {
      int j = (int)(var1 >> 32);
      int var2 = (int)var1;
      int i = j;
      float f = this.SC9o2v9.nextInt(Math.max(1, i));
      float f1 = var3 ? this.SC9o2v9.nextInt(Math.max(1, var2)) : -5.0F - this.SC9o2v9.nextFloat() * 20.0F;
      float f2 = this.SC9o2v9.nextFloat() * (float) (Math.PI * 2);
      float f3 = 10.0F + this.SC9o2v9.nextFloat() * 40.0F;
      float f4 = 0.55F + this.SC9o2v9.nextFloat() * 1.05F;
      float f5 = 0.6F + this.SC9o2v9.nextFloat() * 1.2F;
      return new Type050.Snowflake(f, f1, f2, f3, f4, f5);
   }

   private static final class Snowflake {
      private float field_4SkoA;
      private float field_05cQu6k;
      private final float h35z30;
      private final float EmIMKzE;
      private final float HV4t5k;
      private final float o48iCN;

      private Snowflake(float var1, float var2, float var3, float var4, float var5, float var6) {
         this.field_4SkoA = var1;
         this.field_05cQu6k = var2;
         this.h35z30 = var3;
         this.EmIMKzE = var4;
         this.HV4t5k = var5;
         this.o48iCN = var6;
      }
   }
}
