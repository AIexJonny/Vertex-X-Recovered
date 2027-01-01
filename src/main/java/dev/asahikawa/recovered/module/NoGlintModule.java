package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import net.minecraft.client.render.model.json.ModelTransformationMode;

public final class NoGlintModule extends ClientModule {
   private static NoGlintModule PXes;
   private final BooleanSetting heldItems = this.register(new BooleanSetting("HeldItems", true))
      .method334("Hide glint in both hands, in first and third person.");
   private final BooleanSetting armor = this.register(new BooleanSetting("Armor", true)).method334("Hide glint on worn armor and elytra.");
   private final BooleanSetting inventory = this.register(new BooleanSetting("Inventory", true))
      .method334("Hide glint on item icons in the inventory, containers and hotbar.");
   private final BooleanSetting droppedItems = this.register(new BooleanSetting("DroppedItems", true))
      .method334("Hide glint on dropped items and thrown tridents.");

   public NoGlintModule() {
      super("NoGlint", "Hides the enchantment shimmer on items and equipment.", ClientModule.Category.Render);
      this.setLocalizedName("去除附魔光效");
      PXes = this;
   }

   private static boolean method802() {
      boolean flag;
      if (PXes != null && PXes.isEnabled()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public static boolean method1462(ModelTransformationMode var0) {
      if (!method802()) {
         return false;
      }

      return switch (var0) {
         case FIRST_PERSON_LEFT_HAND, FIRST_PERSON_RIGHT_HAND, THIRD_PERSON_LEFT_HAND, THIRD_PERSON_RIGHT_HAND -> PXes.heldItems.getValue();
         case HEAD -> PXes.armor.getValue();
         case GUI -> PXes.inventory.getValue();
         case GROUND -> PXes.droppedItems.getValue();
         default -> false;
      };
   }

   public static boolean method1463() {
      boolean flag;
      if (method802() && PXes.armor.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public static boolean sqiVJHQ7n() {
      boolean flag;
      if (method802() && PXes.droppedItems.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }
}
