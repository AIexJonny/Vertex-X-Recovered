package dev.asahikawa.recovered.hud;

import dev.asahikawa.recovered.HudModule;
import dev.asahikawa.recovered.module.HUDModule;
import dev.asahikawa.recovered.other.Type082;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;

public class Totems extends HudModule {
   public static Totems INSTANCE;
   private final ItemStack field_904K = new ItemStack(net.minecraft.item.Items.TOTEM_OF_UNDYING);

   public Totems() {
      super("Totems", "Shows your totem count.", HUDModule.Element.Totems, false);
      INSTANCE = this;
   }

   @Override
   public void renderHud(DrawContext var1) {
      int i = Type082.method868(net.minecraft.item.Items.TOTEM_OF_UNDYING);
      if (i <= 0) {
         this.method1836();
      } else {
         float f = this.method79();
         float f1 = this.method1840(2.0F);
         float f2 = this.method1841(34.0F);
         this.field_904K.setCount(i);
         MatrixStack matrixstack = var1.getMatrices();
         matrixstack.push();
         matrixstack.translate(f1, f2, 0.0F);
         matrixstack.scale(f, f, 1.0F);
         var1.drawItem(this.field_904K, 0, 0);
         var1.drawItemInSlot(mc.textRenderer, this.field_904K, 0, 0);
         matrixstack.pop();
         this.method1837(f1, f2, 16.0F * f, 16.0F * f);
      }
   }
}
