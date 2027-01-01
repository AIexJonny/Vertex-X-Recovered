package dev.asahikawa.recovered.other;

import net.minecraft.entity.Entity;

public class Type067 {
   private static final Type067 INSTANCE = new Type067();
   private Entity field_4b7s;

   private Type067() {
   }

   public static Type067 method1526(Entity var0) {
      INSTANCE.field_4b7s = var0;
      return INSTANCE;
   }

   public Entity method508() {
      return this.field_4b7s;
   }
}
