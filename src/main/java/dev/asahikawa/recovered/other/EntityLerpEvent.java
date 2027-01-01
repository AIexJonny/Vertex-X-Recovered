package dev.asahikawa.recovered.other;

import net.minecraft.entity.LivingEntity;

public class EntityLerpEvent {
   private static final EntityLerpEvent ta83G550 = new EntityLerpEvent();
   private LivingEntity field_59lf8;
   private double qE41Elz;
   private double I3ibuAMCD;
   private double field_77WZpWWhd;
   private float no8LUT;
   private float P5t4aVNWO;
   private long P14c;

   private EntityLerpEvent() {
   }

   public static EntityLerpEvent method641(LivingEntity var0, double var1, double var3, double var5, float var7, float var8, long var9) {
      ta83G550.field_59lf8 = var0;
      ta83G550.qE41Elz = var1;
      ta83G550.I3ibuAMCD = var3;
      ta83G550.field_77WZpWWhd = var5;
      ta83G550.no8LUT = var7;
      ta83G550.P5t4aVNWO = var8;
      ta83G550.P14c = var9;
      return ta83G550;
   }

   public double DyfdmL4() {
      return this.qE41Elz;
   }

   public double cry2dN3u() {
      return this.I3ibuAMCD;
   }

   public double D0383() {
      return this.field_77WZpWWhd;
   }

   public LivingEntity method642() {
      return this.field_59lf8;
   }

   public float method643() {
      return this.no8LUT;
   }

   public float method644() {
      return this.P5t4aVNWO;
   }

   public long method645() {
      return this.P14c;
   }
}
