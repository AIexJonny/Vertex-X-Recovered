package dev.asahikawa.recovered.command;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientCommand;
import dev.asahikawa.recovered.ConfigFiles;
import dev.asahikawa.recovered.ConfigManager;
import java.io.File;
import java.util.List;

public class SaveCommand extends ClientCommand {
   public SaveCommand() {
      super("save", "");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length == 1) {
         String s = var1[0];
         this.method962("§fSaving config named " + s);
         String s8 = mc.runDirectory.getPath();
         String s4 = File.separator;
         String s3 = File.separator;
         String s2 = File.separator;
         String s1 = s8;
         File file1 = new File(s1 + s2 + "Vertex-fabric" + s3 + "presets" + s4 + "all");
         if (!file1.exists()) {
            file1.mkdirs();
         }

         String s7 = var1[0];
         String s6 = File.separator;
         String s5 = File.separator;
         ConfigManager.configFile = ConfigFiles.method783("presets" + s5 + "all" + s6 + s7 + ".cfg");
         Frog.save();
         ConfigManager.configFile = ConfigFiles.method783("options.txt");
      } else {
         this.method962("§fSaving..");
      }

      Frog.save();
   }

   @Override
   public String[] suggest(int var1, List<String> var2) {
      return null;
   }
}
