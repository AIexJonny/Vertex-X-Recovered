package dev.asahikawa.recovered.other;

import net.minecraft.entity.player.PlayerEntity;

public class Type019 {
   public final PlayerEntity MF87Z2J;
   public final PlayerEntity O18V813;

   public Type019(PlayerEntity var1, double var2, int var4, int var5, boolean var6, boolean var7, boolean var8, boolean var9) {
      this.MF87Z2J = var1;
      this.O18V813 = var4 > 0 ? new Type079(var1, true, var2, var4, var5, var6, var7, var8, var9) : var1;
   }
}
