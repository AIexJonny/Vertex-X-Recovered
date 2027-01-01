package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.KeybindSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type053;
import dev.asahikawa.recovered.other.Type082;
import net.minecraft.item.BowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public class QuiverModule extends ClientModule {
   private final BooleanSetting instantRotate = this.register(new BooleanSetting("InstantRotate", true));
   private final NumberSetting time = this.register(new NumberSetting("Time", 0.11F, 0.0, 1.0, 0.01));
   private final BooleanSetting onlyPress = this.register(new BooleanSetting("OnlyPress", false));
   private final KeybindSetting activeKey = this.register(new KeybindSetting("ActiveKey", -1));
   boolean BBbPeC3pO = false;
   boolean uuLNe = false;
   boolean LU4v = false;
   int Z4G0U;

   public QuiverModule() {
      super("Quiver", ClientModule.Category.Combat);
      this.setLocalizedName("头顶射箭");
   }

   @Override
   public void onEnable() {
      this.BBbPeC3pO = false;
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (this.activeKey.method1797()) {
         int i;
         if (!this.uuLNe && !this.LU4v && (i = Type082.method1709(Items.BOW)) != -1) {
            this.Z4G0U = mc.player.getInventory().selectedSlot;
            Type082.fre9(i);
            mc.options.useKey.setPressed(true);
            this.LU4v = true;
            this.uuLNe = true;
         }
      } else {
         this.uuLNe = false;
      }

      if (this.LU4v && (!mc.options.useKey.isPressed() || mc.player.isUsingItem() && mc.player.getActiveItem().getItem() != Items.BOW)) {
         Type082.fre9(this.Z4G0U);
         this.LU4v = false;
      }

      label85: {
         if (mc.player.isUsingItem()) {
            ItemStack itemstack;
            if (mc.player.getActiveHand() == Hand.MAIN_HAND) {
               itemstack = mc.player.getMainHandStack();
            } else {
               itemstack = mc.player.getOffHandStack();
            }

            if (itemstack.getItem() instanceof BowItem) {
               boolean flag1 = true;
               break label85;
            }
         }

         boolean flag = this.BBbPeC3pO = false;
      }

      if (this.BBbPeC3pO && (!this.onlyPress.getValue() || this.LU4v) && BowItem.getPullProgress(mc.player.getItemUseTime()) >= this.time.getValue()) {
         if (this.instantRotate.getValue()) {
            Frog.ROTATION.method1562(Frog.ROTATION.field_81uc, -90.0F);
         }

         mc.options.useKey.setPressed(false);
         mc.interactionManager.stopUsingItem(mc.player);
         if (this.instantRotate.getValue()) {
            Frog.ROTATION.method1559();
         }
      }
   }

   @EventHandler
   public void method359(Type053 var1) {
      if (this.BBbPeC3pO && !this.instantRotate.getValue()) {
         var1.method399(-90.0F);
      }
   }
}
