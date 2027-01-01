package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;

public class AttackEntityEvent extends ClientEvent {
   private final PlayerEntity vtSuV60n1;
   private final Entity zm2E7eP5T;

   public AttackEntityEvent(PlayerEntity var1, Entity var2) {
      this.vtSuV60n1 = var1;
      this.zm2E7eP5T = var2;
   }

   public PlayerEntity method1282() {
      return this.vtSuV60n1;
   }

   public Entity method1283() {
      return this.zm2E7eP5T;
   }
}
