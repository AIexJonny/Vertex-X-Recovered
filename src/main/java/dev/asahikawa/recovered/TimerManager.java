package dev.asahikawa.recovered;

import dev.asahikawa.recovered.module.TimerModule;

public class TimerManager {
   public float Pzp3iU3 = 1.0F;
   public float MZheYS;

   public void fre9(float var1) {
      if (var1 < 0.1F) {
         var1 = 0.1F;
      }

      this.Pzp3iU3 = var1;
   }

   public void method313() {
      this.MZheYS = this.Pzp3iU3 = this.yLKh();
   }

   public void method759() {
      if (this.MZheYS != this.yLKh()) {
         this.method313();
      }
   }

   public float method760() {
      return this.Pzp3iU3;
   }

   public float yLKh() {
      float f;
      if (TimerModule.INSTANCE.isEnabled()) {
         if (TimerModule.INSTANCE.holdKey.method1797()) {
            f = TimerModule.INSTANCE.onKey.getFloat();
         } else {
            f = TimerModule.INSTANCE.speed.getFloat();
         }
      } else {
         f = 1.0F;
      }

      return f;
   }
}
