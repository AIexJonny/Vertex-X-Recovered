package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;

public class ChunkOcclusionEvent extends ClientEvent {
   private static final ChunkOcclusionEvent INSTANCE = new ChunkOcclusionEvent();

   private ChunkOcclusionEvent() {
   }

   public static ChunkOcclusionEvent method305() {
      INSTANCE.setCancelled(false);
      return INSTANCE;
   }
}
