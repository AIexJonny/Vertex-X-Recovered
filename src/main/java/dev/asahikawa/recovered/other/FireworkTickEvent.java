package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;
import net.minecraft.entity.projectile.FireworkRocketEntity;

public class FireworkTickEvent extends ClientEvent {
   public static final FireworkTickEvent Ty41f7EY = new FireworkTickEvent();
   private FireworkRocketEntity field_37eapliH;

   private FireworkTickEvent() {
   }

   public static FireworkTickEvent method1817(FireworkRocketEntity var0) {
      Ty41f7EY.field_37eapliH = var0;
      Ty41f7EY.setCancelled(false);
      return Ty41f7EY;
   }

   public FireworkRocketEntity method1818() {
      return this.field_37eapliH;
   }
}
