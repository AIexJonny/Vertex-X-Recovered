package dev.asahikawa.recovered.other;

import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;

public class Type058 {
   private static final Type058 INSTANCE = new Type058();
   public ServerAddress q9W8;
   public ServerInfo field_69fxv;

   public static Type058 method1420(ServerAddress var0, ServerInfo var1) {
      INSTANCE.q9W8 = var0;
      INSTANCE.field_69fxv = var1;
      return INSTANCE;
   }
}
