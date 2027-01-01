package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;
import java.awt.Color;

public class TotemParticleEvent extends ClientEvent {
   private static final TotemParticleEvent wFk24yba = new TotemParticleEvent();
   public double b6I9vEC5;
   public double wcgqoe;
   public double gC1n0DVa;
   public Color Ywr43RBC;

   private TotemParticleEvent() {
   }

   public static TotemParticleEvent method1371(double var0, double var2, double var4) {
      wFk24yba.b6I9vEC5 = var0;
      wFk24yba.wcgqoe = var2;
      wFk24yba.gC1n0DVa = var4;
      return wFk24yba;
   }
}
