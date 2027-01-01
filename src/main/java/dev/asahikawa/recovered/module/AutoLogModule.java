package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.CommandManager;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type069;
import dev.asahikawa.recovered.other.Type082;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.text.Text;

public class AutoLogModule extends ClientModule {
   public static boolean MZeL916 = false;
   private final BooleanSetting logOnEnable = this.register(new BooleanSetting("LogOnEnable", false));
   private final BooleanSetting onPop = this.register(new BooleanSetting("OnPop", true));
   private final BooleanSetting lowArmor = this.register(new BooleanSetting("LowArmor", true));
   private final BooleanSetting totemLess = this.register(new BooleanSetting("TotemLess", true).method1830());
   private final NumberSetting totems = this.register(new NumberSetting("Totems", 2.0, 0.0, 20.0, 1.0, this.totemLess::Fuhpk));
   private final BooleanSetting autoDisable = this.register(new BooleanSetting("AutoDisable", true));
   private final BooleanSetting showReason = this.register(new BooleanSetting("ShowReason", false));

   public AutoLogModule() {
      super("AutoLog", ClientModule.Category.Misc);
      this.setLocalizedName("自动下线");
   }

   @Override
   public void onEnable() {
      if (this.logOnEnable.getValue()) {
         this.method632("Enabled");
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      int i;
      if (this.totemLess.getValue() && (i = Type082.method868(Items.TOTEM_OF_UNDYING)) <= this.totems.getValue()) {
         int j = i;
         this.method632("You have too few totems (" + j + ").");
      } else {
         if (this.lowArmor.getValue()) {
            for (ItemStack itemstack : mc.player.getInventory().armor) {
               if (!itemstack.isEmpty() && Type046.method939(itemstack) < 5) {
                  this.method632("Your armor has keyCodec durability of less than 5%.");
                  return;
               }
            }
         }
      }
   }

   @EventHandler
   public void method631(Type069 var1) {
      if (this.onPop.getValue() && var1.method1282() == mc.player) {
         this.method632("You poped 1 totem!");
      }
   }

   @Override
   public void onTick() {
      if (this.autoDisable.getValue()) {
         this.disable();
      }
   }

   private void method632(String var1) {
      MZeL916 = true;
      String s = var1;
      CommandManager.method1538("§4[AutoLog] " + s);
      mc.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(114514));
      if (this.showReason.getValue()) {
         String s1 = var1;
         mc.player.networkHandler.onDisconnect(new DisconnectS2CPacket(Text.literal("[AutoLog]" + s1)));
      }
   }
}
