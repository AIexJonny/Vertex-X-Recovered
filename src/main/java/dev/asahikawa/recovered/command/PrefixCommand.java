package dev.asahikawa.recovered.command;

import dev.asahikawa.recovered.ClientCommand;
import dev.asahikawa.recovered.module.ClientSettingModule;
import java.util.List;

public class PrefixCommand extends ClientCommand {
   public PrefixCommand() {
      super("prefix", "[prefix]");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length == 0) {
         this.IJOI2();
      } else if (var1[0].startsWith("/")) {
         this.method962("§fPlease specify keyCodec valid §bprefix.");
      } else {
         ClientSettingModule.INSTANCE.prefix.setValue(var1[0]);
         String s = var1[0];
         this.method962("§bPrefix §fset to §e" + s);
      }
   }

   @Override
   public String[] suggest(int var1, List<String> var2) {
      return null;
   }
}
