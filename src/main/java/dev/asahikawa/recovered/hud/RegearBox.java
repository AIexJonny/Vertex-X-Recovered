package dev.asahikawa.recovered.hud;

import dev.asahikawa.recovered.HudModule;
import dev.asahikawa.recovered.module.AutoRegearPlusModule;
import dev.asahikawa.recovered.module.HUDModule;
import dev.asahikawa.recovered.other.DrawUtil;
import java.awt.Color;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ShulkerBoxScreenHandler;
import net.minecraft.screen.slot.Slot;

public class RegearBox extends HudModule {
   public static RegearBox INSTANCE;
   private static final float z8N2J1 = 162.0F;
   private static final float yWB7qv3g = 54.0F;

   public RegearBox() {
      super("RegearBox", "AutoRegearPlus shulker preview.", HUDModule.Element.RegearBox, true);
      this.setLocalizedName("补给预览");
      this.scale.setValue(0.6);
      INSTANCE = this;
   }

   @Override
   public void renderHud(DrawContext var1) {
      boolean flag3;
      if (HUDModule.INSTANCE != null && HUDModule.INSTANCE.hudEditor.getValue()) {
         flag3 = true;
      } else {
         flag3 = false;
      }

      boolean flag = flag3;
      ScreenHandler screenhandler1;
      if (mc.player == null) {
         screenhandler1 = null;
      } else {
         screenhandler1 = mc.player.currentScreenHandler;
      }

      ScreenHandler screenhandler = screenhandler1;
      boolean flag4;
      if (!(screenhandler instanceof ShulkerBoxScreenHandler) && !(screenhandler instanceof GenericContainerScreenHandler)) {
         flag4 = false;
      } else {
         flag4 = true;
      }

      boolean flag1 = flag4;
      boolean flag5;
      if (flag1 && mc.currentScreen == null && AutoRegearPlusModule.INSTANCE != null && AutoRegearPlusModule.INSTANCE.miniView.getValue()) {
         flag5 = true;
      } else {
         flag5 = false;
      }

      boolean flag2 = flag5;
      if (!flag2) {
         if (!flag) {
            this.method1836();
            return;
         }

         screenhandler = null;
      }

      float f = this.method79();
      float f1 = (var1.getScaledWindowWidth() - 162.0F * f) / 2.0F;
      float f2 = this.method1840(f1);
      float f3 = this.method1841(4.0F);
      MatrixStack matrixstack = var1.getMatrices();
      matrixstack.push();
      matrixstack.translate(f2, f3, 0.0F);
      matrixstack.scale(f, f, 1.0F);
      DrawUtil.method541(matrixstack, -3.0F, -3.0F, 165.0F, 57.0F, new Color(8, 8, 12, 160).getRGB());
      DrawUtil.method541(matrixstack, -3.0F, -3.0F, 165.0F, -2.0F, new Color(255, 255, 255, 70).getRGB());

      for (int i = 0; i < 27; i++) {
         ItemStack itemstack = ItemStack.EMPTY;
         if (screenhandler != null && i < screenhandler.slots.size()) {
            itemstack = ((Slot)screenhandler.slots.get(i)).getStack();
         }

         int j = i % 9 * 18;
         int k = i / 9 * 18;
         if (!itemstack.isEmpty()) {
            var1.drawItem(itemstack, j, k);
            var1.drawItemInSlot(mc.textRenderer, itemstack, j, k);
         } else if (flag) {
            DrawUtil.method541(matrixstack, j + 1.0F, k + 1.0F, j + 17.0F, k + 17.0F, new Color(255, 255, 255, 24).getRGB());
         }
      }

      matrixstack.pop();
      this.method1837(f2, f3, 162.0F * f, 54.0F * f);
   }
}
