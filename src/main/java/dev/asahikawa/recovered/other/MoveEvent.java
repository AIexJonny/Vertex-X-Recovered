package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;

public class MoveEvent extends ClientEvent {
   private static final MoveEvent field_2ch931QU = new MoveEvent();
   public boolean c7jxAG;
   private double d8qWD;
   private double field_0499;
   private double t05Rpj0f;

   private MoveEvent() {
   }

   public static MoveEvent method411(double var0, double var2, double var4) {
      field_2ch931QU.c7jxAG = false;
      field_2ch931QU.d8qWD = var0;
      field_2ch931QU.field_0499 = var2;
      field_2ch931QU.t05Rpj0f = var4;
      field_2ch931QU.setCancelled(false);
      return field_2ch931QU;
   }

   public double DyfdmL4() {
      return this.d8qWD;
   }

   public void method412(double var1) {
      this.c7jxAG = true;
      this.d8qWD = var1;
   }

   public double cry2dN3u() {
      return this.field_0499;
   }

   public void method413(double var1) {
      this.c7jxAG = true;
      this.field_0499 = var1;
   }

   public double D0383() {
      return this.t05Rpj0f;
   }

   public void method414(double var1) {
      this.c7jxAG = true;
      this.t05Rpj0f = var1;
   }
}
