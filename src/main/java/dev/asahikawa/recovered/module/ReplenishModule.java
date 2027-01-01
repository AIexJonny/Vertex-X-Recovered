package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.Type014;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.SlotActionType;

public class ReplenishModule extends ClientModule {
   private final EnumSetting<ReplenishModule.Mode> mode = this.register(new EnumSetting<>("Mode", ReplenishModule.Mode.QuickMove));
   private final NumberSetting delay = this.register(new NumberSetting("Delay", 2.0, 0.0, 5.0, 0.01).suffix("s"));
   private final NumberSetting min = this.register(new NumberSetting("Min", 50, 1, 100)).suffix("%");
   private final NumberSetting forceDelay = this.register(new NumberSetting("ForceDelay", 0.2, 0.0, 4.0, 0.01).suffix("s"));
   private final NumberSetting forceMin = this.register(new NumberSetting("ForceMin", 16, 1, 100)).suffix("%");
   private final Stopwatch FDhqjt4V = new Stopwatch();

   public ReplenishModule() {
      super("Replenish", ClientModule.Category.Player);
      this.setLocalizedName("物品栏补充");
   }

   @EventHandler
   public void method17(Type014 var1) {
      for (int i = 0; i < 9; i++) {
         if (this.method830(i)) {
            this.FDhqjt4V.reset();
            return;
         }
      }
   }

   private boolean method830(int var1) {
      ItemStack itemstack = mc.player.getInventory().getStack(var1);
      if (itemstack.isEmpty()) {
         return false;
      }

      if (!itemstack.isStackable()) {
         return false;
      }

      int i = (int)((double)itemstack.getCount() / itemstack.getMaxCount() * 100.0);
      if (i > this.min.getValue()) {
         return false;
      }

      for (int j = 9; j < 36; j++) {
         ItemStack itemstack1 = mc.player.getInventory().getStack(j);
         if (!itemstack1.isEmpty() && SorterModule.method875(itemstack, itemstack1)) {
            if (i > this.forceMin.getFloat() ? this.FDhqjt4V.passedSeconds(this.delay.getValue()) : this.FDhqjt4V.passedSeconds(this.forceDelay.getValue())) {
               switch ((ReplenishModule.Mode)this.mode.getValue()) {
                  case QuickMove:
                     mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, j, 0, SlotActionType.QUICK_MOVE, mc.player);
                     break;
                  case ClickSlot:
                     mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, j, 0, SlotActionType.PICKUP, mc.player);
                     mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, var1 + 36, 0, SlotActionType.PICKUP, mc.player);
                     mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, j, 0, SlotActionType.PICKUP, mc.player);
               }

               return true;
            }

            return false;
         }
      }

      return false;
   }

   public enum Mode {
      QuickMove,
      ClickSlot;
   }
}
