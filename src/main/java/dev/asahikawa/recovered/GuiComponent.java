package dev.asahikawa.recovered;

import dev.asahikawa.recovered.module.ClickGuiModule;
import dev.asahikawa.recovered.module.HoverSoundModule;
import dev.asahikawa.recovered.other.FontManager;
import java.awt.Color;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvents;

public class GuiComponent extends NamedFeature {
   public static DrawContext WN66asquJ;
   public float FqxwxK7;
   public float h93pkM0Wz;
   protected int trZf;
   protected int Hp1TqA;
   private boolean Sggcu;
   private final Animation uG6SQmJ = new Animation();

   public GuiComponent(String var1) {
      super(var1);
   }

   public void method1035(float var1, float var2) {
      this.FqxwxK7 = var1;
      this.h93pkM0Wz = var2;
   }

   public static void method1036() {
      if (ClickGuiModule.method613().sound.getValue()) {
         if (!HoverSoundModule.JXTh()) {
            mc.getSoundManager().play(PositionedSoundInstance.master(SoundEvents.UI_BUTTON_CLICK, ClickGuiModule.method613().soundPitch.getFloat()));
         }
      }
   }

   public void method378(DrawContext var1, int var2, int var3, float var4) {
   }

   public void method379(int var1, int var2, int var3) {
   }

   public void method381(int var1, int var2, int var3) {
   }

   public void method380() {
   }

   public void method693(char var1, int var2) {
   }

   public void method694(int var1) {
   }

   public float D0383() {
      return this.FqxwxK7;
   }

   public float gyPM() {
      return this.h93pkM0Wz;
   }

   public int method703() {
      return this.trZf;
   }

   public void method704(int var1) {
      this.trZf = var1;
   }

   public int method385() {
      return this.Hp1TqA;
   }

   public void method705(int var1) {
      this.Hp1TqA = var1;
   }

   public boolean method706() {
      return this.Sggcu;
   }

   public void DyfdmL4(boolean var1) {
      this.Sggcu = var1;
   }

   public double lTCAr() {
      double d1;
      if (this.Sggcu) {
         d1 = 0.0;
      } else {
         d1 = this.method385();
      }

      double d0 = d1;
      return this.uG6SQmJ.method1843(d0, 200L, Easing.CubicInOut);
   }

   protected double method692() {
      return this.h93pkM0Wz / 10.0;
   }

   protected void method716(String var1, double var2, double var4, Color var6) {
      this.method717(var1, var2, var4, var6.hashCode());
   }

   protected void method717(String var1, double var2, double var4, int var6) {
      this.method1037(var1, var2, var4, var6, FontManager.method183());
   }

   protected void method1037(String var1, double var2, double var4, int var6, boolean var7) {
      if (FontManager.method182() && FontManager.field_18LrfxnG != null) {
         FontManager.field_18LrfxnG.drawString(WN66asquJ.getMatrices(), var1, (int)var2, (int)var4, var6, var7);
      } else {
         WN66asquJ.drawText(mc.textRenderer, var1, (int)var2, (int)var4, var6, var7);
      }
   }

   protected int method739() {
      return FontManager.method182() && FontManager.field_18LrfxnG != null ? (int)FontManager.field_18LrfxnG.getFontHeight() : 9;
   }

   protected float method1038(float var1, float var2) {
      return var1 + (var2 - this.method739()) / 2.0F + ClickGuiModule.method613().textOffset.getInt();
   }

   protected int method1039(String var1) {
      return FontManager.method182() && FontManager.field_18LrfxnG != null ? (int)FontManager.field_18LrfxnG.getWidth(var1) : mc.textRenderer.getWidth(var1);
   }
}
