package dev.asahikawa.recovered.command;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientCommand;
import dev.asahikawa.recovered.PlayerManager;
import dev.asahikawa.recovered.other.Type030;
import dev.asahikawa.recovered.other.Type042;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.Items;

public class TradeCommand extends ClientCommand {
   public TradeCommand() {
      super("trade", "[\"\"/name/reset/clear/list] | [add/remove] [name]");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length == 0) {
         PlayerManager.oF1D5M = new Type030(new Type042(Frog.TRADE));
      } else {
         switch (var1[0]) {
            case "reset":
               Frog.TRADE.method847();
               Frog.TRADE.method850(Items.ENCHANTED_BOOK.getTranslationKey());
               Frog.TRADE.method850(Items.DIAMOND_BLOCK.getTranslationKey());
               this.method962("§fItems list got reset");
               return;
            case "clear":
               Frog.TRADE.method847();
               this.method962("§fItems list got clear");
               return;
            case "list":
               if (Frog.TRADE.method846().isEmpty()) {
                  this.method962("§fItems list is empty");
                  return;
               }

               for (String s : Frog.TRADE.method846()) {
                  String s1 = s;
                  this.method962("§a" + s1);
               }

               return;
            case "add":
               if (var1.length == 2) {
                  Frog.TRADE.method850(var1[1]);
                  String s21 = var1[1];
                  TradeCommand tradecommand2;
                  String s10;
                  String s11;
                  if (Frog.TRADE.method848(var1[1])) {
                     String s8 = s21;
                     TradeCommand tradecommand = this;
                     s11 = " §ahas been added";
                     s10 = s8;
                     tradecommand2 = tradecommand;
                  } else {
                     String s9 = s21;
                     TradeCommand tradecommand1 = this;
                     s11 = " §chas been removed";
                     s10 = s9;
                     tradecommand2 = tradecommand1;
                  }

                  String s3 = s11;
                  String s2 = s10;
                  tradecommand2.method962("§f" + s2 + s3);
                  return;
               }

               this.IJOI2();
               return;
            case "remove":
               if (var1.length == 2) {
                  Frog.TRADE.method849(var1[1]);
                  String s20 = var1[1];
                  TradeCommand tradecommand5;
                  String s14;
                  String s15;
                  if (Frog.TRADE.method848(var1[1])) {
                     String s12 = s20;
                     TradeCommand tradecommand3 = this;
                     s15 = " §ahas been added";
                     s14 = s12;
                     tradecommand5 = tradecommand3;
                  } else {
                     String s13 = s20;
                     TradeCommand tradecommand4 = this;
                     s15 = " §chas been removed";
                     s14 = s13;
                     tradecommand5 = tradecommand4;
                  }

                  String s5 = s15;
                  String s4 = s14;
                  tradecommand5.method962("§f" + s4 + s5);
                  return;
               }

               this.IJOI2();
               return;
            default:
               if (var1.length == 1) {
                  String s22 = var1[0];
                  TradeCommand tradecommand8;
                  String s18;
                  String s19;
                  if (Frog.TRADE.method848(var1[0])) {
                     String s16 = s22;
                     TradeCommand tradecommand6 = this;
                     s19 = " §ais in whitelist";
                     s18 = s16;
                     tradecommand8 = tradecommand6;
                  } else {
                     String s17 = s22;
                     TradeCommand tradecommand7 = this;
                     s19 = " §cisn't in whitelist";
                     s18 = s17;
                     tradecommand8 = tradecommand7;
                  }

                  String s7 = s19;
                  String s6 = s18;
                  tradecommand8.method962("§f" + s6 + s7);
               } else {
                  this.IJOI2();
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

      for (String s1 : List.of("add", "remove", "list", "reset", "clear")) {
         String s3 = Frog.getPrefix();
         if (s.equalsIgnoreCase(s3 + "trade") || s1.toLowerCase().startsWith(s)) {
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
