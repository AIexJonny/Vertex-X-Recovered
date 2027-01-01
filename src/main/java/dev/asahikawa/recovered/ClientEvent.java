package dev.asahikawa.recovered;

public class ClientEvent {
   public ClientEvent.Stage stage;
   private boolean cancelled = false;

   public ClientEvent() {
      this(ClientEvent.Stage.Pre);
   }

   public ClientEvent(ClientEvent.Stage var1) {
      this.stage = var1;
   }

   public void cancel() {
      this.setCancelled(true);
   }

   public boolean isCancelled() {
      return this.cancelled;
   }

   public void setCancelled(boolean var1) {
      this.cancelled = var1;
   }

   public boolean method180() {
      boolean flag;
      if (this.stage == ClientEvent.Stage.Post) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public boolean method181() {
      boolean flag;
      if (this.stage == ClientEvent.Stage.Pre) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public enum Stage {
      Pre,
      Post;
   }
}
