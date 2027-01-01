package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.ClientTickEvent;
import net.minecraft.screen.slot.SlotActionType;

public class OneclickDiscardModule extends ClientModule {
   public static OneclickDiscardModule INSTANCE;
   public final NumberSetting interval = this.register(new NumberSetting("Interval", 0.0, 0.0, 1000.0, 1.0));
   private final Stopwatch field_7fhde3Cjz = new Stopwatch();

   public OneclickDiscardModule() {
      super("OneclickDiscard", "One-click discards all items in hotbar and inventory", ClientModule.Category.Player);
      this.setLocalizedName("一键丢弃");
      INSTANCE = this;
   }

   @Override
   public void onEnable() {
      super.onEnable();
      if (isClientUnavailable()) {
         this.disable();
      } else {
         this.field_7fhde3Cjz.reset();
      }
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!isClientUnavailable()) {
         if (this.field_7fhde3Cjz.passedMillis(this.interval.getValue())) {
            int i = this.method159();
            if (i == -1) {
               this.disable();
            } else {
               int k;
               if (i < 9) {
                  k = i + 36;
               } else {
                  k = i;
               }

               int j = k;
               mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, j, 1, SlotActionType.THROW, mc.player);
               this.field_7fhde3Cjz.reset();
            }
         }
      }
   }

   private int method159() {
      for (int i = 0; i <= 35; i++) {
         if (!mc.player.getInventory().getStack(i).isEmpty()) {
            return i;
         }
      }

      return -1;
   }
}
