package dev.asahikawa.recovered.other;

import net.minecraft.entity.player.PlayerEntity;

public class Type075 {
   private static final Type075 INSTANCE = new Type075();
   private PlayerEntity kVv0;

   private Type075() {
   }

   public static Type075 method1622(PlayerEntity var0) {
      INSTANCE.kVv0 = var0;
      return INSTANCE;
   }

   public PlayerEntity method1282() {
      return this.kVv0;
   }
}
