package dev.asahikawa.recovered.command;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientCommand;
import dev.asahikawa.recovered.ClientModule;
import java.util.ArrayList;
import java.util.List;

public class BindCommand extends ClientCommand {
   public BindCommand() {
      super("bind", "[module] [key]");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length == 0) {
         this.IJOI2();
      } else {
         String s = var1[0];
         ClientModule clientmodule = Frog.MODULE.getModule(s);
         if (clientmodule == null) {
            this.method962("§4Unknown module!");
         } else if (var1.length == 1) {
            this.method962("§fPlease specify keyCodec §bkey§f.");
         } else {
            String s1 = var1[1];
            if (s1 == null) {
               this.method962("§4Unknown Error");
            } else {
               if (clientmodule.method1297(s1.toUpperCase())) {
                  String s4 = clientmodule.getName();
                  String s3 = s1.toUpperCase();
                  String s2 = s4;
                  this.method962("§fBind for §r" + s2 + "§f set to §r" + s3);
               }
            }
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
         if (s.equalsIgnoreCase(s2 + "bind") || clientmodule.getName().toLowerCase().startsWith(s)) {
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
