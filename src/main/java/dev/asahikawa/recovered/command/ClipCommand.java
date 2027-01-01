package dev.asahikawa.recovered.command;

import dev.asahikawa.recovered.ClientCommand;
import java.text.DecimalFormat;
import java.util.List;

public class ClipCommand extends ClientCommand {
   public ClipCommand() {
      super("clip", "[x] [y] [z]");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length != 3) {
         this.IJOI2();
      } else if (!this.method589(var1[0])) {
         this.IJOI2();
      } else {
         double d0 = mc.player.getX() + Double.parseDouble(var1[0]);
         if (!this.method589(var1[1])) {
            this.IJOI2();
         } else {
            double d1 = mc.player.getY() + Double.parseDouble(var1[1]);
            if (!this.method589(var1[2])) {
               this.IJOI2();
            } else {
               double d2 = mc.player.getZ() + Double.parseDouble(var1[2]);
               mc.player.setPosition(d0, d1, d2);
               DecimalFormat decimalformat = new DecimalFormat("0.0");
               String s3 = decimalformat.format(d0);
               String s4 = decimalformat.format(d1);
               String s2 = decimalformat.format(d2);
               String s1 = s4;
               String s = s3;
               this.method962("§fTeleported to §e" + s + ", " + s1 + ", " + s2);
            }
         }
      }
   }

   private boolean method589(String var1) {
      return var1.matches("-?\\d+(\\.\\d+)?");
   }

   @Override
   public String[] suggest(int var1, List<String> var2) {
      return new String[]{"0 "};
   }
}
