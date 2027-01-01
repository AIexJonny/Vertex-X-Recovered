package dev.asahikawa.recovered.command;

import dev.asahikawa.recovered.ClientCommand;
import java.util.List;

public class GcCommand extends ClientCommand {
   public GcCommand() {
      super("gc", "");
   }

   @Override
   public void execute(String[] var1) {
      System.gc();
   }

   @Override
   public String[] suggest(int var1, List<String> var2) {
      return null;
   }
}
