package dev.asahikawa.recovered.other;

import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;

public class HeldItemRenderEvent {
   private static final HeldItemRenderEvent INSTANCE = new HeldItemRenderEvent();
   private Hand hand;
   private ItemStack stack;
   private float field_7Ube;
   private MatrixStack matrices;

   private HeldItemRenderEvent() {
   }

   public static HeldItemRenderEvent method1711(Hand var0, ItemStack var1, float var2, MatrixStack var3) {
      INSTANCE.hand = var0;
      INSTANCE.stack = var1;
      INSTANCE.field_7Ube = var2;
      INSTANCE.matrices = var3;
      return INSTANCE;
   }

   public Hand method1712() {
      return this.hand;
   }

   public ItemStack method1713() {
      return this.stack;
   }

   public float method1714() {
      return this.field_7Ube;
   }

   public MatrixStack method1715() {
      return this.matrices;
   }
}
