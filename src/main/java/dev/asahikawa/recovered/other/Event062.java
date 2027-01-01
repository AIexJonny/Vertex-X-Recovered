package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;
import net.minecraft.entity.Entity;

public class Event062 extends ClientEvent {
   private static final Event062 field_9nD48 = new Event062();
   private Entity rlCvG72KY;
   private double field_57h2Xi4OQ;
   private double field_692K7nWnc;

   private Event062() {
   }

   public static Event062 method1476(Entity var0, double var1, double var3) {
      field_9nD48.rlCvG72KY = var0;
      field_9nD48.field_57h2Xi4OQ = var1;
      field_9nD48.field_692K7nWnc = var3;
      field_9nD48.setCancelled(false);
      return field_9nD48;
   }

   public Entity method508() {
      return this.rlCvG72KY;
   }

   public double method1477() {
      return this.field_57h2Xi4OQ;
   }

   public double jfQSmAs() {
      return this.field_692K7nWnc;
   }
}
