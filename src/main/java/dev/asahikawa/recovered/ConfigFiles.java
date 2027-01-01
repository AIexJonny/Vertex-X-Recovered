package dev.asahikawa.recovered;

import java.io.File;
import net.minecraft.client.MinecraftClient;

public class ConfigFiles {
   public static final MinecraftClient mc = MinecraftClient.getInstance();

   public static File method783(String var0) {
      File file1 = method424();
      return new File(file1, var0);
   }

   public static File method424() {
      String s2 = mc.runDirectory.getPath();
      String s1 = File.separator;
      String s = s2;
      File file1 = new File(s + s1 + "Vertex-fabric");
      if (!file1.exists()) {
         file1.mkdirs();
      }

      return file1;
   }
}
