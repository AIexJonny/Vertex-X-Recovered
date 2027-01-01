package dev.asahikawa.recovered;

import dev.asahikawa.recovered.module.HUDModule;
import dev.asahikawa.recovered.other.Type031;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;

public abstract class HudModule extends ClientModule {
   public static final List<HudModule> TW38n9 = new ArrayList<>();
   public final NumberSetting x = this.register(new NumberSetting("X", -1.0, -1.0, 4000.0, 1.0, () -> false));
   public final NumberSetting y = this.register(new NumberSetting("Y", -1.0, -1.0, 4000.0, 1.0, () -> false));
   public final NumberSetting scale = this.register(new NumberSetting("Scale", 1.0, 0.5, 2.5, 0.05, () -> false));
   private final HUDModule.Element zfPgE;
   private final boolean A9rJ10J;

   protected HudModule(String var1, HUDModule.Element var2, boolean var3) {
      this(var1, "", var2, var3);
   }

   protected HudModule(String var1, String var2, HUDModule.Element var3, boolean var4) {
      super(var1, var2, ClientModule.Category.HUD);
      this.zfPgE = var3;
      this.A9rJ10J = var4;
      this.drawn.setValue(false);
      if (var4) {
         this.enabled = true;
      }

      TW38n9.add(this);
   }

   public boolean method1834() {
      return this.A9rJ10J;
   }

   public HUDModule.Element method1835() {
      return this.zfPgE;
   }

   public abstract void renderHud(DrawContext var1);

   public void method216() {
   }

   public void method1836() {
      if (this.zfPgE != null) {
         HUDModule.INSTANCE.method1356(this.zfPgE, 0.0F, 0.0F, 0.0F, 0.0F);
      }
   }

   protected void method1837(float var1, float var2, float var3, float var4) {
      if (this.zfPgE != null) {
         HUDModule.INSTANCE.method1356(this.zfPgE, var1, var2, var3, var4);
      }
   }

   protected void method1838(float[] var1) {
      this.method1837(var1[0], var1[1], var1[2], var1[3]);
   }

   public float method79() {
      return this.scale.getFloat();
   }

   public void method80(float var1, float var2, float var3, float var4) {
      this.method1839(var1, var2);
   }

   public void method1839(float var1, float var2) {
      this.x.setValue(var1);
      this.y.setValue(var2);
   }

   public void method81() {
      this.x.setValue(-1.0);
      this.y.setValue(-1.0);
      this.scale.setValue(1.0);
   }

   public void method82(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      float f1;
      if (var3 > 1.0F) {
         f1 = Math.max(1.0F, var5) / var3;
      } else {
         f1 = 1.0F;
      }

      float f = f1;
      this.scale.setValue(Math.max(0.5F, Math.min(2.5F, var7 * f)));
   }

   protected float method1840(float var1) {
      float f;
      if (this.x.getFloat() >= 0.0F) {
         f = this.x.getFloat();
      } else {
         f = var1;
      }

      return f;
   }

   protected float method1841(float var1) {
      float f;
      if (this.y.getFloat() >= 0.0F) {
         f = this.y.getFloat();
      } else {
         f = var1;
      }

      return f;
   }

   protected float[] method1842(DrawContext var1, List<String> var2, float var3, float var4, float var5) {
      if (var2.isEmpty()) {
         return new float[]{0.0F, 0.0F, 0.0F, 0.0F};
      }

      HUDModule hudmodule = HUDModule.INSTANCE;
      float f = hudmodule.method385();
      float f1 = (f + 1.0F) * var5;
      float f2 = 0.0F;

      for (String s : var2) {
         f2 = Math.max(f2, hudmodule.method1039(s));
      }

      MatrixStack matrixstack = var1.getMatrices();
      matrixstack.push();
      matrixstack.scale(var5, var5, 1.0F);

      for (int i = 0; i < var2.size(); i++) {
         String s1 = hudmodule.lowerCase.getValue() ? ((String)var2.get(i)).toLowerCase(Locale.ROOT) : (String)var2.get(i);
         Type031.method687(
            var1, s1, var3 / var5, (var4 + i * f1) / var5, hudmodule.method1363(20.0 + i * 10.0), hudmodule.font.getValue(), hudmodule.shadow.getValue()
         );
      }

      matrixstack.pop();
      return new float[]{var3, var4, f2 * var5, f1 * var2.size()};
   }
}
