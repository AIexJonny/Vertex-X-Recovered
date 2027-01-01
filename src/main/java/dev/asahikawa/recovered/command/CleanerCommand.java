package dev.asahikawa.recovered.command;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientCommand;
import dev.asahikawa.recovered.PlayerManager;
import dev.asahikawa.recovered.other.Type030;
import dev.asahikawa.recovered.other.Type042;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.Items;

public class CleanerCommand extends ClientCommand {
   public CleanerCommand() {
      super("cleaner", "[\"\"/name/reset/clear/list] | [add/remove] [name]");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length == 0) {
         PlayerManager.oF1D5M = new Type030(new Type042(Frog.CLEANER));
      } else {
         switch (var1[0]) {
            case "reset":
               Frog.CLEANER.method847();
               Frog.CLEANER.method850(Items.NETHERITE_SWORD.getTranslationKey());
               Frog.CLEANER.method850(Items.NETHERITE_PICKAXE.getTranslationKey());
               Frog.CLEANER.method850(Items.NETHERITE_HELMET.getTranslationKey());
               Frog.CLEANER.method850(Items.NETHERITE_CHESTPLATE.getTranslationKey());
               Frog.CLEANER.method850(Items.NETHERITE_LEGGINGS.getTranslationKey());
               Frog.CLEANER.method850(Items.NETHERITE_BOOTS.getTranslationKey());
               Frog.CLEANER.method850(Items.OBSIDIAN.getTranslationKey());
               Frog.CLEANER.method850(Items.ENDER_CHEST.getTranslationKey());
               Frog.CLEANER.method850(Items.ENDER_PEARL.getTranslationKey());
               Frog.CLEANER.method850(Items.ENCHANTED_GOLDEN_APPLE.getTranslationKey());
               Frog.CLEANER.method850(Items.EXPERIENCE_BOTTLE.getTranslationKey());
               Frog.CLEANER.method850(Items.COBWEB.getTranslationKey());
               Frog.CLEANER.method850(Items.POTION.getTranslationKey());
               Frog.CLEANER.method850(Items.SPLASH_POTION.getTranslationKey());
               Frog.CLEANER.method850(Items.TOTEM_OF_UNDYING.getTranslationKey());
               Frog.CLEANER.method850(Items.END_CRYSTAL.getTranslationKey());
               Frog.CLEANER.method850(Items.ELYTRA.getTranslationKey());
               Frog.CLEANER.method850(Items.FLINT_AND_STEEL.getTranslationKey());
               Frog.CLEANER.method850(Items.PISTON.getTranslationKey());
               Frog.CLEANER.method850(Items.STICKY_PISTON.getTranslationKey());
               Frog.CLEANER.method850(Items.REDSTONE_BLOCK.getTranslationKey());
               Frog.CLEANER.method850(Items.GLOWSTONE.getTranslationKey());
               Frog.CLEANER.method850(Items.RESPAWN_ANCHOR.getTranslationKey());
               Frog.CLEANER.method850(Items.ANVIL.getTranslationKey());
               this.method962("§fItems list got reset");
               return;
            case "clear":
               Frog.CLEANER.method846().clear();
               this.method962("§fItems list got clear");
               return;
            case "list":
               if (Frog.CLEANER.method846().isEmpty()) {
                  this.method962("§fItems list is empty");
                  return;
               }

               for (String s : Frog.CLEANER.method846()) {
                  String s1 = s;
                  this.method962("§a" + s1);
               }

               return;
            case "add":
               if (var1.length == 2) {
                  Frog.CLEANER.method850(var1[1]);
                  String s21 = var1[1];
                  CleanerCommand cleanercommand2;
                  String s10;
                  String s11;
                  if (Frog.CLEANER.method1710(var1[1])) {
                     String s8 = s21;
                     CleanerCommand cleanercommand = this;
                     s11 = " §ahas been added";
                     s10 = s8;
                     cleanercommand2 = cleanercommand;
                  } else {
                     String s9 = s21;
                     CleanerCommand cleanercommand1 = this;
                     s11 = " §chas been removed";
                     s10 = s9;
                     cleanercommand2 = cleanercommand1;
                  }

                  String s3 = s11;
                  String s2 = s10;
                  cleanercommand2.method962("§f" + s2 + s3);
                  return;
               }

               this.IJOI2();
               return;
            case "remove":
               if (var1.length == 2) {
                  Frog.CLEANER.method849(var1[1]);
                  String s20 = var1[1];
                  CleanerCommand cleanercommand5;
                  String s14;
                  String s15;
                  if (Frog.CLEANER.method1710(var1[1])) {
                     String s12 = s20;
                     CleanerCommand cleanercommand3 = this;
                     s15 = " §ahas been added";
                     s14 = s12;
                     cleanercommand5 = cleanercommand3;
                  } else {
                     String s13 = s20;
                     CleanerCommand cleanercommand4 = this;
                     s15 = " §chas been removed";
                     s14 = s13;
                     cleanercommand5 = cleanercommand4;
                  }

                  String s5 = s15;
                  String s4 = s14;
                  cleanercommand5.method962("§f" + s4 + s5);
                  return;
               }

               this.IJOI2();
               return;
            default:
               if (var1.length == 1) {
                  String s22 = var1[0];
                  CleanerCommand cleanercommand8;
                  String s18;
                  String s19;
                  if (Frog.CLEANER.method1710(var1[0])) {
                     String s16 = s22;
                     CleanerCommand cleanercommand6 = this;
                     s19 = " §ais in whitelist";
                     s18 = s16;
                     cleanercommand8 = cleanercommand6;
                  } else {
                     String s17 = s22;
                     CleanerCommand cleanercommand7 = this;
                     s19 = " §cisn't in whitelist";
                     s18 = s17;
                     cleanercommand8 = cleanercommand7;
                  }

                  String s7 = s19;
                  String s6 = s18;
                  cleanercommand8.method962("§f" + s6 + s7);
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
         if (s.equalsIgnoreCase(s3 + "cleaner") || s1.toLowerCase().startsWith(s)) {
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
