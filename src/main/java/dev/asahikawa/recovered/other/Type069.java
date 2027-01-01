package dev.asahikawa.recovered.other;

import net.minecraft.entity.player.PlayerEntity;

public class Type069 {
   private static final Type069 INSTANCE = new Type069();
   private PlayerEntity SlX36DtD;

   private Type069() {
   }

   public static Type069 method1535(PlayerEntity var0) {
      INSTANCE.SlX36DtD = var0;
      return INSTANCE;
   }

   public PlayerEntity method1282() {
      return this.SlX36DtD;
   }
}
