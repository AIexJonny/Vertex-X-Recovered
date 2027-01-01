package dev.asahikawa.recovered.command;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientCommand;
import dev.asahikawa.recovered.ClientModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BindsCommand extends ClientCommand {
   public BindsCommand() {
      super("binds", "");
   }

   @Override
   public void execute(String[] var1) {
      ArrayList arraylist = new ArrayList();

      for (ClientModule clientmodule : Frog.MODULE.getModules()) {
         if (clientmodule.getBind().getKey() != -1) {
            String s1 = clientmodule.getBind().getKeyName();
            String s = clientmodule.getDisplayName();
            arraylist.add("§f" + s + " §7- §r" + s1);
         }
      }

      Iterator iterator = arraylist.iterator();
      int i = 0;
      StringBuilder stringbuilder = new StringBuilder();

      while (iterator.hasNext()) {
         if (i == 0) {
            stringbuilder = new StringBuilder((String)iterator.next());
         } else {
            stringbuilder.append("§7, ").append((String)iterator.next());
         }

         if (++i >= 3 || !iterator.hasNext()) {
            this.method962(stringbuilder.toString());
            i = 0;
         }
      }
   }

   @Override
   public String[] suggest(int var1, List<String> var2) {
      return null;
   }
}
