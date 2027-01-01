package dev.asahikawa.recovered;

import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;

public class FpsManager {
   private final LongArrayFIFOQueue field_3kkh6T = new LongArrayFIFOQueue();

   public synchronized void method72() {
      long i = System.nanoTime();
      this.method74(i);
      this.field_3kkh6T.enqueue(i);
   }

   public synchronized int method73() {
      this.method74(System.nanoTime());
      return this.field_3kkh6T.size();
   }

   private void method74(long var1) {
      while (!this.field_3kkh6T.isEmpty() && var1 - this.field_3kkh6T.firstLong() > 1000000000L) {
         this.field_3kkh6T.dequeueLong();
      }
   }
}
