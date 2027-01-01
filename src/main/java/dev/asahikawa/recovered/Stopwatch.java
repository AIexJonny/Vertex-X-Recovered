package dev.asahikawa.recovered;

public class Stopwatch {
   private long startTime = -1L;

   public Stopwatch() {
      this.reset();
   }

   public void reset() {
      this.startTime = System.currentTimeMillis();
   }

   public long elapsedMillis() {
      return System.currentTimeMillis() - this.startTime;
   }

   public boolean passedSeconds(double var1) {
      return this.passedMillis((long)var1 * 1000L);
   }

   public boolean passedMillis(double var1) {
      return this.passedMillis((long)var1);
   }

   public void setElapsedMillis(long var1) {
      this.startTime = System.currentTimeMillis() - var1;
   }

   public boolean passedMillis(long var1) {
      return System.currentTimeMillis() - this.startTime >= var1;
   }
}
