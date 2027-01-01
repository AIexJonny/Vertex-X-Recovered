package dev.asahikawa.recovered.command;

import dev.asahikawa.recovered.ClientCommand;
import java.util.List;
import net.minecraft.world.GameMode;

public class GamemodeCommand extends ClientCommand {
   public GamemodeCommand() {
      super("gamemode", "[gamemode]");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length == 0) {
         this.IJOI2();
      } else {
         String s = var1[0];
         if (s.equalsIgnoreCase("survival")) {
            mc.interactionManager.setGameMode(GameMode.SURVIVAL);
         } else if (s.equalsIgnoreCase("creative")) {
            mc.interactionManager.setGameMode(GameMode.CREATIVE);
         } else if (s.equalsIgnoreCase("adventure")) {
            mc.interactionManager.setGameMode(GameMode.ADVENTURE);
         } else if (s.equalsIgnoreCase("spectator")) {
            mc.interactionManager.setGameMode(GameMode.SPECTATOR);
         }
      }
   }

   @Override
   public String[] suggest(int var1, List<String> var2) {
      return var1 == 1 ? new String[]{"survival", "creative", "adventure", "spectator"} : null;
   }
}
