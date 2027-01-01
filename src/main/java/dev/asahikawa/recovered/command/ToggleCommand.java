package dev.asahikawa.recovered.command;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientCommand;
import dev.asahikawa.recovered.ClientModule;
import java.util.ArrayList;
import java.util.List;

public class ToggleCommand extends ClientCommand {
   public ToggleCommand() {
      super("toggle", "[module]");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length == 0) {
         this.IJOI2();
      } else {
         String s = var1[0];
         ClientModule clientmodule = Frog.MODULE.getModule(s);
         if (clientmodule == null) {
            this.method962("§cUnknown module");
         } else {
            clientmodule.toggle();
         }
      }
   }

   @Override
   public String[] suggest(int var1, List<String> var2) {
      if (var1 != 1) {
         return null;
      }

      String s = ((String)var2.getLast()).toLowerCase();
      ArrayList<String> arraylist = new ArrayList();

      for (ClientModule clientmodule : Frog.MODULE.getModules()) {
         String s2 = Frog.getPrefix();
         if (s.equalsIgnoreCase(s2 + "toggle") || clientmodule.getName().toLowerCase().startsWith(s)) {
            arraylist.add(clientmodule.getName());
         }
      }

      int j = arraylist.size();
      String[] astring = new String[j];
      int i = 0;

      for (String s1 : arraylist) {
         astring[i++] = s1;
      }

      return astring;
   }
}
