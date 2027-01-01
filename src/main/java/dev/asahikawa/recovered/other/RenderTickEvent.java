package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;

public class RenderTickEvent extends ClientEvent {
   private static final RenderTickEvent Ll9am = new RenderTickEvent();
   private float x3kwYM;
   private boolean P30z6;

   private RenderTickEvent() {
   }

   public static RenderTickEvent method1318() {
      Ll9am.x3kwYM = 1.0F;
      Ll9am.P30z6 = false;
      Ll9am.setCancelled(false);
      return Ll9am;
   }

   public float method760() {
      return this.x3kwYM;
   }

   public void fre9(float var1) {
      this.P30z6 = true;
      this.x3kwYM = var1;
   }

   public boolean method1268() {
      return this.P30z6;
   }
}
