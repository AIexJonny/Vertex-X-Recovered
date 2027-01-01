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
import dev.asahikawa.recovered.other.Type008;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type082;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.util.Hand;

public class AutoPotModule extends ClientModule {
   public static AutoPotModule INSTANCE;
   private final NumberSetting delay = this.register(new NumberSetting("Delay", 5.0, 0.0, 10.0, 0.1).suffix("s"));
   private final BooleanSetting speed = this.register(new BooleanSetting("Speed", false));
   private final BooleanSetting resistance = this.register(new BooleanSetting("Resistance", false));
   private final BooleanSetting strength = this.register(new BooleanSetting("Strength", false));
   private final BooleanSetting slowFalling = this.register(new BooleanSetting("SlowFalling", false));
   private final BooleanSetting usingPause = this.register(new BooleanSetting("UsingPause", true));
   private final BooleanSetting onlyGround = this.register(new BooleanSetting("OnlyGround", false));
   private final BooleanSetting inventorySwap = this.register(new BooleanSetting("InventorySwap", true));
   private final KeybindSetting speedKey = this.register(new KeybindSetting("SpeedKey", -1));
   private final KeybindSetting strengthKey = this.register(new KeybindSetting("StrengthKey", -1));
   private final KeybindSetting resistanceKey = this.register(new KeybindSetting("ResistanceKey", -1));
   private final Stopwatch g9aNbS = new Stopwatch();
   private boolean MrE1f = false;
   private boolean a5iwb;
   private boolean field_7wv2ioi5;
   private boolean A9pDXhx2;

   public AutoPotModule() {
      super("AutoPot", ClientModule.Category.Player);
      this.setLocalizedName("自动药水");
      INSTANCE = this;
      Frog.EVENT_BUS.subscribe(new AutoPotModule.AutoPotTick());
   }

   public static int method277(StatusEffect var0) {
      for (int i = 35; i >= 0; i--) {
         ItemStack itemstack = mc.player.getInventory().getStack(i);
         if (Item.getRawId(itemstack.getItem()) == Item.getRawId(Items.SPLASH_POTION)) {
            PotionContentsComponent potioncontentscomponent = (PotionContentsComponent)itemstack.getOrDefault(
               DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT
            );

            for (StatusEffectInstance statuseffectinstance : potioncontentscomponent.getEffects()) {
               if (statuseffectinstance.getEffectType().value() == var0) {
                  int j;
                  if (i < 9) {
                     j = i + 36;
                  } else {
                     j = i;
                  }

                  return j;
               }
            }
         }
      }

      return -1;
   }

   public static int method278(StatusEffect var0) {
      for (int i = 0; i < 9; i++) {
         ItemStack itemstack = mc.player.getInventory().getStack(i);
         if (Item.getRawId(itemstack.getItem()) == Item.getRawId(Items.SPLASH_POTION)) {
            PotionContentsComponent potioncontentscomponent = (PotionContentsComponent)itemstack.getOrDefault(
               DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT
            );

            for (StatusEffectInstance statuseffectinstance : potioncontentscomponent.getEffects()) {
               if (statuseffectinstance.getEffectType().value() == var0) {
                  return i;
               }
            }
         }
      }

      return -1;
   }

   @Override
   public void onDisable() {
      this.MrE1f = false;
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (!this.inventorySwap.getValue() || Type046.IJOI2()) {
         if (this.g9aNbS.passedMillis(this.delay.getValue() * 1000.0)) {
            if (!this.onlyGround.getValue()
               || (mc.player.isOnGround() || Frog.PLAYER.method62(mc.player)) && !mc.world.isAir(new Type008(mc.player.getPos().add(0.0, -1.0, 0.0)))) {
               if (this.resistance.getValue()
                  && (!mc.player.hasStatusEffect(StatusEffects.RESISTANCE) || mc.player.getStatusEffect(StatusEffects.RESISTANCE).getAmplifier() < 2)) {
                  this.MrE1f = this.method281((StatusEffect)StatusEffects.RESISTANCE.value());
                  if (this.method280()) {
                     this.method279((StatusEffect)StatusEffects.RESISTANCE.value());
                     return;
                  }
               }

               if (this.speed.getValue() && !mc.player.hasStatusEffect(StatusEffects.SPEED)) {
                  this.MrE1f = this.method281((StatusEffect)StatusEffects.SPEED.value());
                  if (this.method280()) {
                     this.method279((StatusEffect)StatusEffects.SPEED.value());
                     return;
                  }
               }

               if (this.strength.getValue() && !mc.player.hasStatusEffect(StatusEffects.STRENGTH)) {
                  this.MrE1f = this.method281((StatusEffect)StatusEffects.STRENGTH.value());
                  if (this.method280()) {
                     this.method279((StatusEffect)StatusEffects.STRENGTH.value());
                     return;
                  }
               }

               if (this.slowFalling.getValue() && !mc.player.hasStatusEffect(StatusEffects.SLOW_FALLING)) {
                  this.MrE1f = this.method281((StatusEffect)StatusEffects.SLOW_FALLING.value());
                  if (this.method280()) {
                     this.method279((StatusEffect)StatusEffects.SLOW_FALLING.value());
                  }
               }
            }
         }
      }
   }

   public void method279(StatusEffect var1) {
      int j = mc.player.getInventory().selectedSlot;
      int i;
      if (this.inventorySwap.getValue() && (i = method277(var1)) != -1) {
         Frog.ROTATION.method1562(Frog.ROTATION.field_81uc, 90.0F);
         Type082.fre9(i, mc.player.getInventory().selectedSlot);
         method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582()));
         Type082.fre9(i, mc.player.getInventory().selectedSlot);
         Type046.method947();
         Frog.ROTATION.method1559();
         this.g9aNbS.reset();
      } else {
         i = method278(var1);
         if (i != -1) {
            Frog.ROTATION.method1562(Frog.ROTATION.field_81uc, 90.0F);
            Type082.fre9(i);
            method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582()));
            Type082.fre9(j);
            Frog.ROTATION.method1559();
            this.g9aNbS.reset();
         }
      }
   }

   public boolean method280() {
      return this.MrE1f;
   }

   public boolean method281(StatusEffect var1) {
      if (!Type046.IJOI2()) {
         return false;
      }

      if (this.usingPause.getValue() && mc.player.isUsingItem()) {
         return false;
      }

      boolean flag;
      if (method278(var1) == -1 && (!this.inventorySwap.getValue() || method277(var1) == -1)) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public class AutoPotTick {
      @EventHandler
      public void onClientTick(ClientTickEvent var1) {
         if (!ClientModule.isClientUnavailable() && !var1.method180()) {
            if (!AutoPotModule.this.inventorySwap.getValue() || Type046.IJOI2()) {
               if (ClientAccess.mc.currentScreen == null) {
                  if (AutoPotModule.this.resistanceKey.method1797()) {
                     if (!AutoPotModule.this.a5iwb && AutoPotModule.this.method281((StatusEffect)StatusEffects.RESISTANCE.value())) {
                        AutoPotModule.this.method279((StatusEffect)StatusEffects.RESISTANCE.value());
                        AutoPotModule.this.a5iwb = true;
                        return;
                     }
                  } else {
                     AutoPotModule.this.a5iwb = false;
                  }

                  if (AutoPotModule.this.strengthKey.method1797()) {
                     if (!AutoPotModule.this.A9pDXhx2 && AutoPotModule.this.method281((StatusEffect)StatusEffects.STRENGTH.value())) {
                        AutoPotModule.this.method279((StatusEffect)StatusEffects.STRENGTH.value());
                        AutoPotModule.this.A9pDXhx2 = true;
                        return;
                     }
                  } else {
                     AutoPotModule.this.A9pDXhx2 = false;
                  }

                  if (AutoPotModule.this.speedKey.method1797()) {
                     if (!AutoPotModule.this.field_7wv2ioi5 && AutoPotModule.this.method281((StatusEffect)StatusEffects.SPEED.value())) {
                        AutoPotModule.this.method279((StatusEffect)StatusEffects.SPEED.value());
                        AutoPotModule.this.field_7wv2ioi5 = true;
                     }
                  } else {
                     AutoPotModule.this.field_7wv2ioi5 = false;
                  }
               } else {
                  AutoPotModule.this.field_7wv2ioi5 = false;
                  AutoPotModule.this.a5iwb = false;
                  AutoPotModule.this.A9pDXhx2 = false;
               }
            }
         }
      }
   }
}
