package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.asm.accessors.IFireworkRocketEntity;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.Event086;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type053;
import dev.asahikawa.recovered.other.Type082;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.item.ElytraItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;

public class AutoLevitationModule extends ClientModule {
   public static AutoLevitationModule INSTANCE;
   private final NumberSetting delay = this.register(new NumberSetting("Delay", 1000.0, 100.0, 5000.0, 50.0));
   private final BooleanSetting autoStart = this.register(new BooleanSetting("AutoStart", true));
   private final BooleanSetting ghostHand = this.register(new BooleanSetting("GhostHand", true));
   private final BooleanSetting onlyOne = this.register(new BooleanSetting("OnlyOne", true));
   private final Stopwatch E4Ak = new Stopwatch();
   private boolean ly8P9tM = false;

   public AutoLevitationModule() {
      super("AutoLevitation", ClientModule.Category.Movement);
      this.setLocalizedName("自动上升");
      INSTANCE = this;
   }

   @Override
   public void onEnable() {
      if (!isClientUnavailable()) {
         this.ly8P9tM = false;
      }
   }

   @Override
   public void onDisable() {
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (!isClientUnavailable()) {
         this.ly8P9tM = false;
         ItemStack itemstack = mc.player.getEquippedStack(EquipmentSlot.CHEST);
         if (itemstack.isOf(Items.ELYTRA) && ElytraItem.isUsable(itemstack)) {
            this.ly8P9tM = true;
         }

         if (this.ly8P9tM) {
            if (mc.player.isFallFlying()) {
               if (this.E4Ak.passedMillis(this.delay.getInt())) {
                  this.method1514();
                  this.E4Ak.reset();
               }
            } else if (this.autoStart.getValue() && !mc.player.isOnGround() && mc.player.getVelocity().getY() < 0.0) {
               mc.getNetworkHandler().sendPacket(new ClientCommandC2SPacket(mc.player, Mode.START_FALL_FLYING));
            }
         }
      }
   }

   @EventHandler(priority = -9999)
   public void method1266(Type053 var1) {
      if (!isClientUnavailable() && this.ly8P9tM && mc.player.isFallFlying()) {
         var1.method399(-90.0F);
      }
   }

   @EventHandler(priority = 999)
   public void method1633(Event086 var1) {
      if (!isClientUnavailable() && this.ly8P9tM && mc.player.isFallFlying()) {
         if (var1.SvQpJRu == mc.player) {
            var1.OyiQ1FYR1 = mc.player.getYaw();
            var1.bC401o = -90.0F;
            var1.cancel();
         }
      }
   }

   private void method1514() {
      if (this.onlyOne.getValue()) {
         for (Entity entity : Frog.THREAD.method229()) {
            if (entity instanceof FireworkRocketEntity && ((IFireworkRocketEntity)entity).getShooter() == mc.player) {
               return;
            }
         }
      }

      this.E4Ak.reset();
      if (mc.player.getMainHandStack().getItem() == Items.FIREWORK_ROCKET) {
         method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, mc.player.getYaw(), -90.0F));
      } else if (this.ghostHand.getValue()) {
         int j = Type082.method433(Items.FIREWORK_ROCKET);
         if (j != -1) {
            mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, j, mc.player.getInventory().selectedSlot, SlotActionType.SWAP, mc.player);
            method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, mc.player.getYaw(), -90.0F));
            mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, j, mc.player.getInventory().selectedSlot, SlotActionType.SWAP, mc.player);
         } else {
            int k = Type082.method1709(Items.FIREWORK_ROCKET);
            if (k != -1) {
               int i = mc.player.getInventory().selectedSlot;
               Type082.fre9(k);
               method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, mc.player.getYaw(), -90.0F));
               Type082.fre9(i);
            }
         }
      }
   }
}
