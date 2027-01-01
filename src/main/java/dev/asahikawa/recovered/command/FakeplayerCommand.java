package dev.asahikawa.recovered.command;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientCommand;
import dev.asahikawa.recovered.module.FakePlayerModule;
import java.util.ArrayList;
import java.util.List;

public class FakeplayerCommand extends ClientCommand {
   public FakeplayerCommand() {
      super("fakeplayer", "[record/play]");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length == 0) {
         FakePlayerModule.INSTANCE.toggle();
      } else {
         String s = var1[0];
         switch (s) {
            case "record":
               BooleanSetting booleansetting6 = FakePlayerModule.INSTANCE.record;
               BooleanSetting booleansetting2;
               boolean flag;
               if (!FakePlayerModule.INSTANCE.record.getValue()) {
                  BooleanSetting booleansetting = booleansetting6;
                  flag = true;
                  booleansetting2 = booleansetting;
               } else {
                  BooleanSetting booleansetting1 = booleansetting6;
                  flag = false;
                  booleansetting2 = booleansetting1;
               }

               booleansetting2.setValue(flag);
               break;
            case "play":
               BooleanSetting booleansetting7 = FakePlayerModule.INSTANCE.play;
               BooleanSetting booleansetting5;
               boolean flag1;
               if (!FakePlayerModule.INSTANCE.play.getValue()) {
                  BooleanSetting booleansetting3 = booleansetting7;
                  flag1 = true;
                  booleansetting5 = booleansetting3;
               } else {
                  BooleanSetting booleansetting4 = booleansetting7;
                  flag1 = false;
                  booleansetting5 = booleansetting4;
               }

               booleansetting5.setValue(flag1);
               break;
            default:
               this.IJOI2();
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

      for (String s1 : List.of("record", "play")) {
         String s3 = Frog.getPrefix();
         if (s.equalsIgnoreCase(s3 + "fakeplayer") || s1.toLowerCase().startsWith(s)) {
            arraylist.add(s1);
         }
      }

      int j = arraylist.size();
      String[] astring = new String[j];
      int i = 0;

      for (String s2 : arraylist) {
         astring[i++] = s2;
      }

      return astring;
   }
}
