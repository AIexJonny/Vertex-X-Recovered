package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.Type082;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.util.Hand;

public class PlaceMaceModule extends ClientModule {
   public static PlaceMaceModule INSTANCE;
   private final Stopwatch eb9c021 = new Stopwatch();
   private final NumberSetting upwardVelocity = this.register(new NumberSetting("UpwardVelocity", 1.5, 0.1, 4.0, 0.1));
   private final NumberSetting delay = this.register(new NumberSetting("Delay", 1.0, 0.1, 5.0, 0.1));

   public PlaceMaceModule() {
      super("PlaceMace", ClientModule.Category.Combat);
      this.setLocalizedName("原地重锤");
      INSTANCE = this;
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!isClientUnavailable()) {
         if (this.eb9c021.passedSeconds(this.delay.getValue())) {
            int i = Type082.method1709(Items.WIND_CHARGE);
            if (i != -1) {
               int j = mc.player.getInventory().selectedSlot;
               Type082.fre9(i);
               method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, mc.player.getYaw(), mc.player.getPitch()));
               mc.player.addVelocity(0.0, this.upwardVelocity.getValue(), 0.0);
               Type082.fre9(j);
               this.eb9c021.reset();
            }
         }
      }
   }

   @Override
   public String getInfo() {
      int i = 0;

      for (int j = 0; j < 9; j++) {
         if (mc.player.getInventory().getStack(j).getItem() == Items.WIND_CHARGE) {
            i += mc.player.getInventory().getStack(j).getCount();
         }
      }

      String s;
      if (i > 0) {
         s = String.valueOf(i);
      } else {
         s = null;
      }

      return s;
   }
}
