package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class Event086 extends ClientEvent {
   private static final Event086 field_4G09 = new Event086();
   public LivingEntity SvQpJRu;
   public float bC401o;
   public float OyiQ1FYR1;

   private Event086() {
   }

   public static Event086 method1819(LivingEntity var0, float var1, float var2) {
      field_4G09.SvQpJRu = var0;
      field_4G09.OyiQ1FYR1 = var1;
      field_4G09.bC401o = var2;
      field_4G09.setCancelled(false);
      return field_4G09;
   }

   public final Vec3d method1820() {
      float f = this.bC401o * (float) (Math.PI / 180.0);
      float f1 = -this.OyiQ1FYR1 * (float) (Math.PI / 180.0);
      float f2 = MathHelper.cos(f1);
      float f3 = MathHelper.sin(f1);
      float f4 = MathHelper.cos(f);
      float f5 = MathHelper.sin(f);
      return new Vec3d(f3 * f4, -f5, f2 * f4);
   }
}
