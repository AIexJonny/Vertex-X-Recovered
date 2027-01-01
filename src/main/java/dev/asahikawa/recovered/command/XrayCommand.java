package dev.asahikawa.recovered.command;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientCommand;
import dev.asahikawa.recovered.PlayerManager;
import dev.asahikawa.recovered.other.Type030;
import dev.asahikawa.recovered.other.Type042;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Blocks;

public class XrayCommand extends ClientCommand {
   public XrayCommand() {
      super("xray", "[\"\"/name/reset/clear/list] | [add/remove] [name]");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length == 0) {
         PlayerManager.oF1D5M = new Type030(new Type042(Frog.XRAY));
      } else {
         switch (var1[0]) {
            case "reset":
               Frog.XRAY.method847();
               Frog.XRAY.method850(Blocks.DIAMOND_ORE.getTranslationKey());
               Frog.XRAY.method850(Blocks.DEEPSLATE_DIAMOND_ORE.getTranslationKey());
               Frog.XRAY.method850(Blocks.GOLD_ORE.getTranslationKey());
               Frog.XRAY.method850(Blocks.NETHER_GOLD_ORE.getTranslationKey());
               Frog.XRAY.method850(Blocks.IRON_ORE.getTranslationKey());
               Frog.XRAY.method850(Blocks.DEEPSLATE_IRON_ORE.getTranslationKey());
               Frog.XRAY.method850(Blocks.REDSTONE_ORE.getTranslationKey());
               Frog.XRAY.method850(Blocks.EMERALD_ORE.getTranslationKey());
               Frog.XRAY.method850(Blocks.DEEPSLATE_EMERALD_ORE.getTranslationKey());
               Frog.XRAY.method850(Blocks.DEEPSLATE_REDSTONE_ORE.getTranslationKey());
               Frog.XRAY.method850(Blocks.COAL_ORE.getTranslationKey());
               Frog.XRAY.method850(Blocks.DEEPSLATE_COAL_ORE.getTranslationKey());
               Frog.XRAY.method850(Blocks.ANCIENT_DEBRIS.getTranslationKey());
               Frog.XRAY.method850(Blocks.NETHER_QUARTZ_ORE.getTranslationKey());
               Frog.XRAY.method850(Blocks.LAPIS_ORE.getTranslationKey());
               Frog.XRAY.method850(Blocks.DEEPSLATE_LAPIS_ORE.getTranslationKey());
               this.method962("§fBlocks list got reset");
               return;
            case "clear":
               Frog.XRAY.method847();
               this.method962("§fBlocks list got clear");
               return;
            case "list":
               if (Frog.XRAY.method846().isEmpty()) {
                  this.method962("§fBlocks list is empty");
                  return;
               }

               for (String s : Frog.XRAY.method846()) {
                  String s1 = s;
                  this.method962("§a" + s1);
               }

               return;
            case "add":
               if (var1.length == 2) {
                  Frog.XRAY.method850(var1[1]);
                  String s21 = var1[1];
                  XrayCommand xraycommand2;
                  String s10;
                  String s11;
                  if (Frog.XRAY.method848(var1[1])) {
                     String s8 = s21;
                     XrayCommand xraycommand = this;
                     s11 = " §ahas been added";
                     s10 = s8;
                     xraycommand2 = xraycommand;
                  } else {
                     String s9 = s21;
                     XrayCommand xraycommand1 = this;
                     s11 = " §chas been removed";
                     s10 = s9;
                     xraycommand2 = xraycommand1;
                  }

                  String s3 = s11;
                  String s2 = s10;
                  xraycommand2.method962("§f" + s2 + s3);
                  return;
               }

               this.IJOI2();
               return;
            case "remove":
               if (var1.length == 2) {
                  Frog.XRAY.method849(var1[1]);
                  String s20 = var1[1];
                  XrayCommand xraycommand5;
                  String s14;
                  String s15;
                  if (Frog.XRAY.method848(var1[1])) {
                     String s12 = s20;
                     XrayCommand xraycommand3 = this;
                     s15 = " §ahas been added";
                     s14 = s12;
                     xraycommand5 = xraycommand3;
                  } else {
                     String s13 = s20;
                     XrayCommand xraycommand4 = this;
                     s15 = " §chas been removed";
                     s14 = s13;
                     xraycommand5 = xraycommand4;
                  }

                  String s5 = s15;
                  String s4 = s14;
                  xraycommand5.method962("§f" + s4 + s5);
                  return;
               }

               this.IJOI2();
               return;
            default:
               if (var1.length == 1) {
                  String s22 = var1[0];
                  XrayCommand xraycommand8;
                  String s18;
                  String s19;
                  if (Frog.XRAY.method848(var1[0])) {
                     String s16 = s22;
                     XrayCommand xraycommand6 = this;
                     s19 = " §ais in whitelist";
                     s18 = s16;
                     xraycommand8 = xraycommand6;
                  } else {
                     String s17 = s22;
                     XrayCommand xraycommand7 = this;
                     s19 = " §cisn't in whitelist";
                     s18 = s17;
                     xraycommand8 = xraycommand7;
                  }

                  String s7 = s19;
                  String s6 = s18;
                  xraycommand8.method962("§f" + s6 + s7);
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
         if (s.equalsIgnoreCase(s3 + "xray") || s1.toLowerCase().startsWith(s)) {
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
