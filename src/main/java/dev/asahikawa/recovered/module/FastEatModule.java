package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.asm.accessors.ILivingEntity;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.Type014;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;

public class FastEatModule extends ClientModule {
   public static FastEatModule INSTANCE;
   private final NumberSetting speed = this.register(new NumberSetting("Speed", 5.0, 1.0, 20.0, 1.0));
   private final BooleanSetting packet = this.register(new BooleanSetting("Packet", true));
   private final BooleanSetting onlyGapple = this.register(new BooleanSetting("OnlyGapple", false));
   private final BooleanSetting noCooldown = this.register(new BooleanSetting("NoCooldown", true));

   public FastEatModule() {
      super("FastEat", "加速进食(NCP绕过)", ClientModule.Category.Player);
      this.setLocalizedName("快速进食");
      INSTANCE = this;
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (!isClientUnavailable() && mc.player.isUsingItem()) {
         if (mc.player.getActiveItem().getItem().getComponents().contains(DataComponentTypes.FOOD)) {
            if (!this.onlyGapple.getValue()
               || mc.player.getActiveItem().getItem() == Items.GOLDEN_APPLE
               || mc.player.getActiveItem().getItem() == Items.ENCHANTED_GOLDEN_APPLE) {
               if (this.noCooldown.getValue()) {
                  mc.itemUseCooldown = 0;
               }

               int i = this.speed.getInt();
               ILivingEntity ilivingentity = (ILivingEntity)mc.player;
               int j = mc.player.getItemUseTimeLeft();
               if (j > i) {
                  ilivingentity.setItemUseTimeLeft(j - i + 1);
               }

               if (this.packet.getValue()) {
                  for (int k = 0; k < i; k++) {
                     ClientModule.method1298(
                        var0 -> new PlayerInteractItemC2SPacket(mc.player.getActiveHand(), var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582())
                     );
                  }
               }
            }
         }
      }
   }
}
