package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.KeybindSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type082;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ElytraItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.util.Hand;

public class ElytraFlyMinusModule extends ClientModule {
   public static ElytraFlyMinusModule INSTANCE;
   private final NumberSetting fireworkInterval = this.register(new NumberSetting("FireworkInterval", 1.0, 0.1, 5.0, 0.1));
   private final BooleanSetting autoFirework = this.register(new BooleanSetting("AutoFirework", true).method1830());
   private final NumberSetting minBoostTime = this.register(new NumberSetting("MinBoostTime", 0.5, 0.1, 2.0, 0.1, this.autoFirework::Fuhpk));
   private final BooleanSetting inventorySwap = this.register(new BooleanSetting("InventorySwap", true));
   public final KeybindSetting fireworkBind = this.register(new KeybindSetting("FireworkBind", -1));
   private final Stopwatch field_5u24w6v = new Stopwatch();
   private double gd0wdl = 0.0;
   private boolean DLMe5g = false;

   public ElytraFlyMinusModule() {
      super("ElytraFly-", "Auto use fireworks when elytra boost expires", ClientModule.Category.Movement);
      this.setLocalizedName("鞘翅飞行-");
      INSTANCE = this;
      Frog.EVENT_BUS.subscribe(new ElytraFlyMinusModule.FireWorkTweak());
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.gd0wdl = 0.0;
      this.DLMe5g = false;
   }

   private boolean method1651() {
      ItemStack itemstack = mc.player.getEquippedStack(EquipmentSlot.CHEST);
      boolean flag;
      if (itemstack.isOf(Items.ELYTRA) && ElytraItem.isUsable(itemstack)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private boolean method1518() {
      return mc.player.isFallFlying();
   }

   private boolean method1652() {
      return Type082.method1709(Items.FIREWORK_ROCKET) != -1 ? true : this.inventorySwap.getValue() && Type082.method433(Items.FIREWORK_ROCKET) != -1;
   }

   private void method1653() {
      int i = Type082.method1709(Items.FIREWORK_ROCKET);
      if (i != -1) {
         int j = mc.player.getInventory().selectedSlot;
         Type082.fre9(i);
         method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582()));
         Type082.fre9(j);
      } else {
         if (this.inventorySwap.getValue()) {
            i = Type082.method433(Items.FIREWORK_ROCKET);
            if (i != -1) {
               Type082.fre9(i, mc.player.getInventory().selectedSlot);
               method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582()));
               Type082.fre9(i, mc.player.getInventory().selectedSlot);
               mc.player.getInventory().updateItems();
            }
         }
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (!isClientUnavailable()) {
         if (this.method1651() && this.method1518() && this.method1652()) {
            double d0 = mc.player.getVelocity().y;
            if (this.autoFirework.getValue()) {
               if (!this.DLMe5g) {
                  this.method1653();
                  this.DLMe5g = true;
                  this.field_5u24w6v.reset();
               } else {
                  boolean flag1;
                  if (this.gd0wdl > 0.0 && d0 <= 0.0) {
                     flag1 = true;
                  } else {
                     flag1 = false;
                  }

                  boolean flag = flag1;
                  if (flag
                     && this.field_5u24w6v.passedSeconds(this.fireworkInterval.getValue())
                     && this.field_5u24w6v.passedSeconds(this.minBoostTime.getValue())) {
                     this.method1653();
                     this.field_5u24w6v.reset();
                  }
               }
            }

            this.gd0wdl = d0;
         } else {
            this.field_5u24w6v.reset();
            this.DLMe5g = false;
            this.gd0wdl = mc.player.getVelocity().y;
         }
      }
   }

   public class FireWorkTweak {
      private boolean hqFRM = false;

      @EventHandler
      public void onClientTick(ClientTickEvent var1) {
         if (!ClientModule.isClientUnavailable() && !var1.method180()) {
            if (ClientAccess.mc.currentScreen != null) {
               this.hqFRM = false;
            } else {
               if (ElytraFlyMinusModule.this.fireworkBind.method1797()) {
                  if (!this.hqFRM && ElytraFlyMinusModule.this.method1518() && ElytraFlyMinusModule.this.method1652()) {
                     ElytraFlyMinusModule.this.method1653();
                     ElytraFlyMinusModule.this.field_5u24w6v.reset();
                     ElytraFlyMinusModule.this.DLMe5g = true;
                  }

                  this.hqFRM = true;
               } else {
                  this.hqFRM = false;
               }
            }
         }
      }
   }
}
