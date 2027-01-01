package dev.asahikawa.recovered.command;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientCommand;
import dev.asahikawa.recovered.ConfigManager;
import java.util.List;

public class ReloadCommand extends ClientCommand {
   public ReloadCommand() {
      super("reload", "");
   }

   @Override
   public void execute(String[] var1) {
      this.method962("§fReloading..");
      Frog.CONFIG = new ConfigManager();
      Frog.CONFIG.readConfig();
      Frog.CLEANER.load();
      Frog.XRAY.load();
      Frog.TRADE.load();
      Frog.FRIEND.load();
   }

   @Override
   public String[] suggest(int var1, List<String> var2) {
      return null;
   }
}
