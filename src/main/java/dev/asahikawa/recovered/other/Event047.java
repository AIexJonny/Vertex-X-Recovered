package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;
import net.minecraft.entity.Entity;

public class Event047 extends ClientEvent {
   private static final Event047 INSTANCE = new Event047();
   private Entity hYIQDiWj;
   private double qS4EG6;
   private double field_2GU8q;
   private double q3I7;
   private boolean field_1fEwa1Dk;

   private Event047() {
   }

   public static Event047 method967(Entity var0, double var1, double var3, double var5, boolean var7) {
      INSTANCE.hYIQDiWj = var0;
      INSTANCE.qS4EG6 = var1;
      INSTANCE.field_2GU8q = var3;
      INSTANCE.q3I7 = var5;
      INSTANCE.field_1fEwa1Dk = var7;
      INSTANCE.setCancelled(false);
      return INSTANCE;
   }

   public double DyfdmL4() {
      return this.qS4EG6;
   }

   public double cry2dN3u() {
      return this.field_2GU8q;
   }

   public double D0383() {
      return this.q3I7;
   }

   public void method412(double var1) {
      this.qS4EG6 = var1;
   }

   public void method413(double var1) {
      this.field_2GU8q = var1;
   }

   public void method414(double var1) {
      this.q3I7 = var1;
   }

   public Entity method508() {
      return this.hYIQDiWj;
   }

   public void method968(Entity var1) {
      this.hYIQDiWj = var1;
   }

   public boolean method969() {
      return this.field_1fEwa1Dk;
   }
}
