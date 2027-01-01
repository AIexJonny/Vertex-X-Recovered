package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;

public class SprintEvent extends ClientEvent {
   private static final SprintEvent field_7z6oks = new SprintEvent();
   private boolean field_5T7FZmdBK;

   private SprintEvent() {
   }

   public static SprintEvent method634() {
      field_7z6oks.field_5T7FZmdBK = false;
      field_7z6oks.setCancelled(false);
      return field_7z6oks;
   }

   public boolean method635() {
      return this.field_5T7FZmdBK;
   }

   public void method636(boolean var1) {
      this.field_5T7FZmdBK = var1;
   }
}
