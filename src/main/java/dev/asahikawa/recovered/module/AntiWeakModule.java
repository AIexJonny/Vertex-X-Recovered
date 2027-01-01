package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type082;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.SwordItem;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket.InteractType;

public class AntiWeakModule extends ClientModule {
   private final EnumSetting<AntiWeakModule.SwapMode> swapMode = this.register(new EnumSetting<>("SwapMode", AntiWeakModule.SwapMode.Inventory));
   private final NumberSetting delay = this.register(new NumberSetting("Delay", 100, 0, 500).suffix("ms"));
   private final BooleanSetting onlyCrystal = this.register(new BooleanSetting("OnlyCrystal", true));
   private final Stopwatch OYHJ7z = new Stopwatch();
   boolean BWa1HGx = false;
   private PlayerInteractEntityC2SPacket field_732YY86h = null;

   public AntiWeakModule() {
      super("AntiWeak", ClientModule.Category.Combat);
      this.setLocalizedName("反虚弱");
   }

   @Override
   public String getInfo() {
      return this.swapMode.getValue().name();
   }

   @EventHandler(priority = 200)
   public void onPacketEventSend(PacketEvent.Send var1) {
      if (!isClientUnavailable()) {
         if (!var1.isCancelled()) {
            if (!this.BWa1HGx) {
               if (mc.player.getStatusEffect(StatusEffects.WEAKNESS) != null) {
                  if (!(mc.player.getMainHandStack().getItem() instanceof SwordItem)) {
                     if (this.OYHJ7z.passedMillis(this.delay.getValue())) {
                        Packet packet = var1.getPacket();
                        PlayerInteractEntityC2SPacket playerinteractentityc2spacket;
                        if (packet instanceof PlayerInteractEntityC2SPacket
                           && CriticalsModule.method396(playerinteractentityc2spacket = (PlayerInteractEntityC2SPacket)packet) == InteractType.ATTACK) {
                           if (this.onlyCrystal.getValue() && !(CriticalsModule.method395(playerinteractentityc2spacket) instanceof EndCrystalEntity)) {
                              return;
                           }

                           this.field_732YY86h = playerinteractentityc2spacket;
                           this.OYHJ7z.reset();
                           this.BWa1HGx = true;
                           this.method1741();
                           this.BWa1HGx = false;
                           var1.cancel();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void method1741() {
      if (this.field_732YY86h != null) {
         int k;
         if (this.swapMode.getValue() != AntiWeakModule.SwapMode.Inventory) {
            k = Type082.method1234(SwordItem.class);
         } else {
            k = Type082.method1729(SwordItem.class);
         }

         int i = k;
         if (i != -1) {
            int j = mc.player.getInventory().selectedSlot;
            if (this.swapMode.getValue() != AntiWeakModule.SwapMode.Inventory) {
               Type082.fre9(i);
            } else {
               Type082.fre9(i, mc.player.getInventory().selectedSlot);
            }

            mc.getNetworkHandler().sendPacket(this.field_732YY86h);
            if (this.swapMode.getValue() != AntiWeakModule.SwapMode.Inventory) {
               if (this.swapMode.getValue() != AntiWeakModule.SwapMode.Normal) {
                  Type082.fre9(j);
               }
            } else {
               Type082.fre9(i, mc.player.getInventory().selectedSlot);
               Type046.method947();
            }
         }
      }
   }

   public enum SwapMode {
      Normal,
      Silent,
      Inventory;
   }
}
