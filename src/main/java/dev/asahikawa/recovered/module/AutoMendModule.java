package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.Enum054;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type053;
import dev.asahikawa.recovered.other.Type082;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.util.Hand;

public class AutoMendModule extends ClientModule {
   public static AutoMendModule INSTANCE;
   public final BooleanSetting rotation = this.register(new BooleanSetting("Rotation", true).method1830());
   private final BooleanSetting instant = this.register(new BooleanSetting("Instant", false, this.rotation::Fuhpk));
   public final BooleanSetting onlyBroken = this.register(new BooleanSetting("OnlyBroken", true));
   private final NumberSetting delay = this.register(new NumberSetting("Delay", 3, 0, 5));
   private final BooleanSetting inventorySwap = this.register(new BooleanSetting("InventorySwap", true));
   public final EnumSetting<Enum054> interactSwing = this.register(new EnumSetting<>("InteractSwing", Enum054.All));
   private final BooleanSetting usingPause = this.register(new BooleanSetting("UsingPause", true));
   private final BooleanSetting onlyGround = this.register(new BooleanSetting("OnlyGround", true));
   public final BooleanSetting autoDisable = this.register(new BooleanSetting("AutoDisable", true));
   private final Stopwatch field_61pzG = new Stopwatch();
   boolean FV7T = false;
   int me9o2 = 0;
   private boolean LqF1API4 = false;

   public AutoMendModule() {
      super("AutoMend", ClientModule.Category.Combat);
      this.setLocalizedName("自动经验瓶");
      INSTANCE = this;
   }

   @Override
   public void onDisable() {
      this.LqF1API4 = false;
   }

   @EventHandler
   public void method17(Type014 var1) {
      this.LqF1API4 = this.method284();
      if (!this.inventorySwap.getValue() || Type046.IJOI2()) {
         if (this.FV7T
            && this.method280()
            && this.field_61pzG.passedMillis(this.delay.getInt() * 20L)
            && (!this.onlyGround.getValue() || mc.player.isOnGround())) {
            this.me9o2 = Type082.method868(Items.EXPERIENCE_BOTTLE) - 1;
            if (this.rotation.getValue() && this.instant.getValue()) {
               Frog.ROTATION.method1562(Frog.ROTATION.field_81uc, 88.0F);
            }

            this.Fuhpk();
            if (this.rotation.getValue() && this.instant.getValue()) {
               Frog.ROTATION.method1559();
            }
         }

         if (this.autoDisable.getValue() && !this.method280()) {
            this.disable();
         }
      }
   }

   @Override
   public void onEnable() {
      AutoMendModule automendmodule3;
      boolean flag1;
      label23: {
         AutoMendModule automendmodule1;
         if (this.rotation.getValue()) {
            AutoMendModule automendmodule = this;
            if (!this.instant.getValue()) {
               AutoMendModule automendmodule2 = automendmodule;
               flag1 = false;
               automendmodule3 = automendmodule2;
               break label23;
            }

            automendmodule1 = automendmodule;
         } else {
            automendmodule1 = this;
         }

         flag1 = true;
         automendmodule3 = automendmodule1;
      }

      boolean flag = automendmodule3.FV7T = flag1;
      if (isClientUnavailable()) {
         this.disable();
      } else {
         this.me9o2 = Type082.method868(Items.EXPERIENCE_BOTTLE);
      }
   }

   @Override
   public String getInfo() {
      return String.valueOf(this.me9o2);
   }

   public void Fuhpk() {
      int j = mc.player.getInventory().selectedSlot;
      int i;
      if (this.inventorySwap.getValue() && (i = Type082.method1732(Items.EXPERIENCE_BOTTLE)) != -1) {
         Type082.fre9(i, mc.player.getInventory().selectedSlot);
         method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582()));
         Type046.method946(Hand.MAIN_HAND, this.interactSwing.getValue());
         Type082.fre9(i, mc.player.getInventory().selectedSlot);
         Type046.method947();
         this.field_61pzG.reset();
      } else {
         i = Type082.method1709(Items.EXPERIENCE_BOTTLE);
         if (i != -1) {
            Type082.fre9(i);
            method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582()));
            Type046.method946(Hand.MAIN_HAND, this.interactSwing.getValue());
            Type082.fre9(j);
            this.field_61pzG.reset();
         }
      }
   }

   @EventHandler(priority = -200)
   public void method283(Type053 var1) {
      if (this.rotation.getValue() && !this.instant.getValue()) {
         if (this.method280()) {
            var1.method399(88.0F);
            this.FV7T = true;
         }
      }
   }

   public boolean method280() {
      return this.LqF1API4;
   }

   public boolean method284() {
      if (this.isDisabled()) {
         return false;
      }

      if (mc.currentScreen != null) {
         return false;
      }

      if (this.usingPause.getValue() && mc.player.isUsingItem()) {
         return false;
      }

      if (Type082.method1709(Items.EXPERIENCE_BOTTLE) != -1 || this.inventorySwap.getValue() && Type082.method1732(Items.EXPERIENCE_BOTTLE) != -1) {
         if (this.onlyBroken.getValue()) {
            for (ItemStack itemstack : mc.player.getInventory().armor) {
               if (!itemstack.isEmpty() && Type046.method939(itemstack) < 100) {
                  ItemEnchantmentsComponent itemenchantmentscomponent = EnchantmentHelper.getEnchantments(itemstack);
                  return itemenchantmentscomponent.getEnchantments()
                     .contains(mc.world.getRegistryManager().get(Enchantments.MENDING.getRegistryRef()).getEntry(Enchantments.MENDING).get());
               }
            }

            return false;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }
}
