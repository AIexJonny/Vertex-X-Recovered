package dev.asahikawa.recovered.command;

import dev.asahikawa.recovered.ClientCommand;
import dev.asahikawa.recovered.hud.Watermark;
import java.util.Arrays;
import java.util.List;

public class WatermarkCommand extends ClientCommand {
   public WatermarkCommand() {
      super("watermark", "[text]");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length == 0) {
         this.IJOI2();
      } else {
         StringBuilder stringbuilder = new StringBuilder();
         boolean flag = true;

         for (String s : Arrays.stream(var1).toList()) {
            if (flag) {
               stringbuilder.append(s);
               flag = false;
            } else {
               stringbuilder.append(" ").append(s);
            }
         }

         if (Watermark.INSTANCE != null) {
            Watermark.INSTANCE.title.setValue(stringbuilder.toString());
         }
      }
   }

   @Override
   public String[] suggest(int var1, List<String> var2) {
      return null;
   }
}
