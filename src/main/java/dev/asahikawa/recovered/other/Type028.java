package dev.asahikawa.recovered.other;

import net.minecraft.entity.Entity;
import net.minecraft.entity.Entity.RemovalReason;

public class Type028 {
   public static final Type028 field_8ZrOrOJW = new Type028();
   private Entity L2GF027b;
   private RemovalReason cXjf5L;

   private Type028() {
   }

   public static Type028 method637(Entity var0, RemovalReason var1) {
      field_8ZrOrOJW.L2GF027b = var0;
      field_8ZrOrOJW.cXjf5L = var1;
      return field_8ZrOrOJW;
   }

   public Entity method508() {
      return this.L2GF027b;
   }

   public RemovalReason method638() {
      return this.cXjf5L;
   }
}
