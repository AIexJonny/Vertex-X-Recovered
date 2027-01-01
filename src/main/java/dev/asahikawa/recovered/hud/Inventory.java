package dev.asahikawa.recovered.hud;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.HudModule;
import dev.asahikawa.recovered.module.HUDModule;
import dev.asahikawa.recovered.other.DrawUtil;
import java.awt.Color;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.collection.DefaultedList;

public class Inventory extends HudModule {
   public static Inventory INSTANCE;
   public final BooleanSetting hideEmpty = this.register(new BooleanSetting("HideEmpty", true));

   public Inventory() {
      super("Inventory", "Shows your inventory.", HUDModule.Element.Inventory, false);
      INSTANCE = this;
   }

   @Override
   public void renderHud(DrawContext var1) {
      if (mc.player == null) {
         this.method1836();
      } else {
         DefaultedList defaultedlist = mc.player.getInventory().main;
         boolean flag = true;

         for (int i = 9; i < defaultedlist.size(); i++) {
            if (!((ItemStack)defaultedlist.get(i)).isEmpty()) {
               flag = false;
               break;
            }
         }

         if (flag && this.hideEmpty.getValue()) {
            this.method1836();
         } else {
            float f2 = this.method79();
            float f = this.method1840(100.0F);
            float f1 = this.method1841(100.0F);
            MatrixStack matrixstack = var1.getMatrices();
            matrixstack.push();
            matrixstack.translate(f, f1, 0.0F);
            matrixstack.scale(f2, f2, 1.0F);
            DrawUtil.method541(matrixstack, 0.0F, 0.0F, 162.0F, 54.0F, new Color(10, 10, 10, 50).getRGB());

            for (int j = 0; j < 27; j++) {
               ItemStack itemstack = (ItemStack)defaultedlist.get(j + 9);
               int k = j % 9 * 18;
               int l = j / 9 * 18;
               var1.drawItem(itemstack, k, l);
               var1.drawItemInSlot(mc.textRenderer, itemstack, k, l);
            }

            DrawUtil.method541(matrixstack, 0.0F, 0.0F, 162.0F, 1.0F, new Color(10, 10, 10, 100).getRGB());
            DrawUtil.method541(matrixstack, 0.0F, 53.0F, 162.0F, 54.0F, new Color(10, 10, 10, 100).getRGB());
            DrawUtil.method541(matrixstack, 0.0F, 0.0F, 1.0F, 54.0F, new Color(10, 10, 10, 100).getRGB());
            DrawUtil.method541(matrixstack, 161.0F, 0.0F, 162.0F, 54.0F, new Color(10, 10, 10, 100).getRGB());
            matrixstack.pop();
            this.method1837(f, f1, 162.0F * f2, 54.0F * f2);
         }
      }
   }
}
