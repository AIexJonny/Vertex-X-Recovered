package dev.asahikawa.recovered.hud;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.HudModule;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.module.HUDModule;
import dev.asahikawa.recovered.other.ColorUtil;
import dev.asahikawa.recovered.other.FontManager;
import dev.asahikawa.recovered.other.Type031;
import dev.asahikawa.recovered.other.Type046;
import java.awt.Color;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.collection.DefaultedList;

public class Armor extends HudModule {
   public static Armor INSTANCE;
   private static final Color SX7jte = new Color(196, 0, 0);
   private static final Color I46KKI = new Color(0, 227, 0);
   public final NumberSetting armorOffset = this.register(new NumberSetting("ArmorOffset", 1.0, 0.0, 100.0, -1.0));
   public final BooleanSetting durability = this.register(new BooleanSetting("Durability", true));

   public Armor() {
      super("Armor", "Shows armor durability.", HUDModule.Element.Armor, true);
      INSTANCE = this;
   }

   @Override
   public void renderHud(DrawContext var1) {
      if (mc.player != null && mc.interactionManager != null) {
         DefaultedList defaultedlist = mc.player.getInventory().armor;
         int i = -1;
         int j = -1;

         for (int k = 0; k < defaultedlist.size() && k < 4; k++) {
            if (!((ItemStack)defaultedlist.get(k)).isEmpty()) {
               if (i < 0) {
                  i = k;
               }

               j = k;
            }
         }

         if (i < 0) {
            this.method1836();
         } else {
            float f4 = this.method79();
            float f = var1.getScaledWindowWidth() / 2 + 91 - 80;
            float f1 = var1.getScaledWindowHeight() - 28 - this.armorOffset.getInt();
            if (mc.interactionManager.hasStatusBars()) {
               f1 -= 16.0F;
            }

            float f2 = this.method1840(f);
            float f3 = this.method1841(f1);
            MatrixStack matrixstack = var1.getMatrices();
            matrixstack.push();
            matrixstack.translate(f2, f3, 0.0F);
            matrixstack.scale(f4, f4, 1.0F);

            for (int l = 0; l < defaultedlist.size() && l < 4; l++) {
               ItemStack itemstack = (ItemStack)defaultedlist.get(l);
               if (!itemstack.isEmpty()) {
                  int i1 = (3 - l) * 20;
                  var1.drawItem(itemstack, i1, 0);
                  var1.drawItemInSlot(mc.textRenderer, itemstack, i1, 0);
                  if (this.durability.getValue()) {
                     int j1 = Type046.method939(itemstack);
                     int k1 = ColorUtil.method514(SX7jte, I46KKI, j1 / 100.0F).getRGB();
                     if (HUDModule.INSTANCE.font.getValue() && FontManager.field_59qr15F != null) {
                        int l1 = j1;
                        FontManager.field_59qr15F
                           .drawString(
                              matrixstack, l1 + "%", i1 + 1, -FontManager.field_59qr15F.getFontHeight() / 2.0F, k1, HUDModule.INSTANCE.shadow.getValue()
                           );
                     } else {
                        int i2 = j1;
                        Type031.method684(var1, i2 + "%", i1 + 2, -2.25F, k1, 0.5F, HUDModule.INSTANCE.shadow.getValue());
                     }
                  }
               }
            }

            matrixstack.pop();
            float f5 = f2 + (3 - j) * 20 * f4;
            float f6 = ((j - i) * 20 + 16) * f4;
            this.method1837(f5, f3, f6, 16.0F * f4);
         }
      } else {
         this.method1836();
      }
   }
}
