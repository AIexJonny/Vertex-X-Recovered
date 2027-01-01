package dev.asahikawa.recovered;

public interface Cancellable {
   default void cancel() {
      this.setCancelled(true);
   }

   boolean isCancelled();

   void setCancelled(boolean var1);
}
