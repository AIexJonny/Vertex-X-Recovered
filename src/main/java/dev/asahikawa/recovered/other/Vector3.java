package dev.asahikawa.recovered.other;

import net.minecraft.util.math.Vec3d;

public record Vector3(double x, double y, double z) {
   public Vector3 addVector(double var1, double var3, double var5) {
      return new Vector3(this.x + var1, this.y + var3, this.z + var5);
   }

   public Vector3 floor() {
      return new Vector3(Math.floor(this.x), Math.floor(this.y), Math.floor(this.z));
   }

   public double squareDistanceTo(Vector3 var1) {
      return Math.pow(var1.x - this.x, 2.0) + Math.pow(var1.y - this.y, 2.0) + Math.pow(var1.z - this.z, 2.0);
   }

   public Vector3 add(Vector3 var1) {
      return this.addVector(var1.x(), var1.y(), var1.z());
   }

   public Vec3d mc() {
      return new Vec3d(this.x, this.y, this.z);
   }

   @Override
   public String toString() {
      double d2 = this.z;
      double d1 = this.y;
      double d0 = this.x;
      return "[" + d0 + ";" + d1 + ";" + d2 + "]";
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof Vector3 vector3)) {
         return false;
      } else {
         double d0;
         try {
            d0 = vector3.x();
         } catch (Throwable throwable) {
            throw new MatchException(throwable.toString(), throwable);
         }

         double d1 = vector3.y();
         double d2 = vector3.z();
         if (this.x != d0) {
            return false;
         } else {
            return this.y != d1 ? false : this.z == d2;
         }
      }
   }
}
