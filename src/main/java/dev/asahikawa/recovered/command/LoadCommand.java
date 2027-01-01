package dev.asahikawa.recovered.command;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientCommand;
import dev.asahikawa.recovered.ConfigFiles;
import dev.asahikawa.recovered.ConfigManager;
import dev.asahikawa.recovered.module.FontsModule;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class LoadCommand extends ClientCommand {
   public LoadCommand() {
      super("load", "[config]");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length == 0) {
         this.IJOI2();
      } else {
         this.method962("§fLoading..");
         String s2 = var1[0];
         String s1 = File.separator;
         String s = File.separator;
         ConfigManager.configFile = ConfigFiles.method783("presets" + s + "all" + s1 + s2 + ".cfg");
         Frog.CONFIG = new ConfigManager();
         Frog.CONFIG.readConfig();
         ConfigManager.configFile = ConfigFiles.method783("options.txt");
         Frog.save();
         FontsModule.INSTANCE.method425();
      }
   }

   @Override
   public String[] suggest(int var1, List<String> var2) {
      if (var1 != 1) {
         return null;
      }

      String s1 = File.separator;
      File file1 = ConfigFiles.method783("presets" + s1 + "all");
      String[] astring = file1.list((var0, var1x) -> var1x.toLowerCase(Locale.ROOT).endsWith(".cfg"));
      if (astring != null && astring.length != 0) {
         String s2;
         if (var2.size() > 1) {
            s2 = ((String)var2.get(1)).toLowerCase(Locale.ROOT);
         } else {
            s2 = "";
         }

         String s = s2;
         return Arrays.stream(astring)
            .map(var0 -> var0.substring(0, var0.length() - 4))
            .filter(var1x -> var1x.toLowerCase(Locale.ROOT).startsWith(s))
            .sorted(String.CASE_INSENSITIVE_ORDER)
            .toArray(String[]::new);
      } else {
         return null;
      }
   }
}
