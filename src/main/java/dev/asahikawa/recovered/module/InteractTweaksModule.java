package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type082;
import net.minecraft.block.AnvilBlock;
import net.minecraft.block.Block;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.EnderChestBlock;
import net.minecraft.client.gui.screen.DeathScreen;
import net.minecraft.item.Items;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.SwordItem;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;

public class InteractTweaksModule extends ClientModule {
   public static InteractTweaksModule INSTANCE;
   public final BooleanSetting noEntityTrace = this.register(new BooleanSetting("NoEntityTrace", true).method1830());
   public final BooleanSetting onlyPickaxe = this.register(new BooleanSetting("OnlyPickaxe", true, this.noEntityTrace::Fuhpk));
   public final BooleanSetting multiTask = this.register(new BooleanSetting("MultiTask", true));
   public final BooleanSetting respawn = this.register(new BooleanSetting("Respawn", true));
   public final BooleanSetting ignoreBedrock = this.register(new BooleanSetting("IgnoreBedrock", false));
   private final BooleanSetting noMineAbort = this.register(new BooleanSetting("NoMineAbort", false));
   private final BooleanSetting noMineReset = this.register(new BooleanSetting("NoMineReset", false));
   private final BooleanSetting noMineDelay = this.register(new BooleanSetting("NoMineDelay", false));
   private final BooleanSetting noInteract = this.register(new BooleanSetting("NoInteract", false));
   private final BooleanSetting switchEat = this.register(new BooleanSetting("SwitchEat", false).method1830());
   private final BooleanSetting sword = this.register(new BooleanSetting("Sword", true, this.switchEat::Fuhpk));
   private final BooleanSetting pickaxe = this.register(new BooleanSetting("Pickaxe", true, this.switchEat::Fuhpk));
   private final BooleanSetting reach = this.register(new BooleanSetting("Reach", false));
   public final NumberSetting blockRange = this.register(new NumberSetting("BlockRange", 5.0, 0.0, 15.0, 0.1, this.reach::getValue));
   public final NumberSetting entityRange = this.register(new NumberSetting("EntityRange", 5.0, 0.0, 15.0, 0.1, this.reach::getValue));
   private final NumberSetting useDelay = this.register(new NumberSetting("UseDelay", 4.0, 0.0, 4.0, 1.0));
   public boolean L1QX1AZ;
   boolean qbpZ2j = false;
   int field_4i801qb = 0;

   public InteractTweaksModule() {
      super("InteractTweaks", ClientModule.Category.Player);
      this.setLocalizedName("交互调整");
      INSTANCE = this;
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (this.respawn.getValue() && mc.currentScreen instanceof DeathScreen) {
         mc.player.requestRespawn();
         mc.setScreen(null);
      }

      if (mc.itemUseCooldown <= 4 - this.useDelay.getInt()) {
         mc.itemUseCooldown = 0;
      }

      if (this.switchEat.getValue()) {
         if ((!(mc.player.getMainHandStack().getItem() instanceof PickaxeItem) || !this.pickaxe.getValue())
            && (!(mc.player.getMainHandStack().getItem() instanceof SwordItem) || !this.sword.getValue())
            && mc.player.getMainHandStack().getItem() != Items.ENCHANTED_GOLDEN_APPLE
            && mc.player.getMainHandStack().getItem() != Items.GOLDEN_APPLE) {
            this.qbpZ2j = false;
            return;
         }

         int i = Type082.method1709(Items.ENCHANTED_GOLDEN_APPLE);
         if (i == -1) {
            i = Type082.method1709(Items.GOLDEN_APPLE);
         }

         if (i == -1) {
            if (this.qbpZ2j) {
               Type082.fre9(this.field_4i801qb);
               this.qbpZ2j = false;
            }

            return;
         }

         if (mc.options.useKey.isPressed()) {
            if ((
                  mc.player.getMainHandStack().getItem() instanceof PickaxeItem && this.pickaxe.getValue()
                     || mc.player.getMainHandStack().getItem() instanceof SwordItem && this.sword.getValue()
               )
               && mc.player.getOffHandStack().getItem() != Items.ENCHANTED_GOLDEN_APPLE
               && mc.player.getMainHandStack().getItem() != Items.GOLDEN_APPLE) {
               this.field_4i801qb = mc.player.getInventory().selectedSlot;
               Type082.fre9(i);
               this.qbpZ2j = true;
            }
         } else if (this.qbpZ2j) {
            Type082.fre9(this.field_4i801qb);
            this.qbpZ2j = false;
         }
      }
   }

   @EventHandler
   public void onPacketEventSend(PacketEvent.Send var1) {
      Packet packet;
      if (!isClientUnavailable() && this.noInteract.getValue() && (packet = var1.getPacket()) instanceof PlayerInteractBlockC2SPacket) {
         PlayerInteractBlockC2SPacket playerinteractblockc2spacket = (PlayerInteractBlockC2SPacket)packet;
         Block block = mc.world.getBlockState(playerinteractblockc2spacket.getBlockHitResult().getBlockPos()).getBlock();
         if (!mc.player.isSneaking() && (block instanceof ChestBlock || block instanceof EnderChestBlock || block instanceof AnvilBlock)) {
            var1.cancel();
         }
      }
   }

   @Override
   public void onDisable() {
      this.L1QX1AZ = false;
   }

   public boolean method345() {
      boolean flag;
      if (this.isEnabled() && this.reach.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public boolean method346() {
      boolean flag;
      if (this.isEnabled() && this.noMineAbort.getValue() && !mc.options.useKey.isPressed()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public boolean method347() {
      boolean flag;
      if (this.isEnabled() && this.noMineReset.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public boolean method348() {
      boolean flag;
      if (this.isEnabled() && this.noMineDelay.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public boolean cod4MYvz2() {
      boolean flag;
      if (this.isEnabled() && this.multiTask.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public boolean method349() {
      if (this.isDisabled() || !this.noEntityTrace.getValue()) {
         return false;
      }

      if (!this.onlyPickaxe.getValue()) {
         return true;
      }

      boolean flag;
      if (!(mc.player.getMainHandStack().getItem() instanceof PickaxeItem)
         && (!mc.player.isUsingItem() || mc.player.getMainHandStack().getItem() instanceof SwordItem)) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public boolean method350() {
      boolean flag;
      if (this.isEnabled() && this.ignoreBedrock.getValue() && !mc.options.useKey.isPressed() && !mc.options.sneakKey.isPressed()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }
}
