package dev.asahikawa.recovered.command;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientCommand;
import java.util.ArrayList;
import java.util.List;

public class FriendCommand extends ClientCommand {
   public FriendCommand() {
      super("friend", "[name/reset/list] | [add/remove] [name]");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length == 0) {
         this.IJOI2();
      } else {
         switch (var1[0]) {
            case "reset":
               Frog.FRIEND.DIXT.clear();
               this.method962("§fFriends list got reset");
               return;
            case "list":
               if (Frog.FRIEND.DIXT.isEmpty()) {
                  this.method962("§fFriends list is empty");
                  return;
               } else {
                  StringBuilder stringbuilder = new StringBuilder();
                  int i = 0;
                  boolean flag = true;
                  boolean flag1 = true;

                  for (String s : Frog.FRIEND.DIXT) {
                     if (!flag) {
                        stringbuilder.append(", ");
                     }

                     stringbuilder.append(s);
                     flag = false;
                     if (++i > 3) {
                        FriendCommand friendcommand2;
                        String s10;
                        if (flag1) {
                           FriendCommand friendcommand = this;
                           s10 = "§eFriends §a";
                           friendcommand2 = friendcommand;
                        } else {
                           FriendCommand friendcommand1 = this;
                           s10 = "§a";
                           friendcommand2 = friendcommand1;
                        }

                        String s2 = String.valueOf(stringbuilder);
                        String s1 = s10;
                        friendcommand2.method962(s1 + s2);
                        stringbuilder = new StringBuilder();
                        flag1 = false;
                        flag = true;
                        i = 0;
                     }
                  }

                  if (flag) {
                     String s3 = String.valueOf(stringbuilder);
                     this.method962("§a" + s3);
                  }

                  return;
               }
            case "add":
               if (var1.length == 2) {
                  Frog.FRIEND.method850(var1[1]);
                  String s24 = var1[1];
                  FriendCommand friendcommand5;
                  String s13;
                  String s14;
                  if (Frog.FRIEND.method1584(var1[1])) {
                     String s11 = s24;
                     FriendCommand friendcommand3 = this;
                     s14 = " §ahas been friended";
                     s13 = s11;
                     friendcommand5 = friendcommand3;
                  } else {
                     String s12 = s24;
                     FriendCommand friendcommand4 = this;
                     s14 = " §chas been unfriended";
                     s13 = s12;
                     friendcommand5 = friendcommand4;
                  }

                  String s5 = s14;
                  String s4 = s13;
                  friendcommand5.method962("§f" + s4 + s5);
                  return;
               }

               this.IJOI2();
               return;
            case "remove":
            case "del":
               if (var1.length == 2) {
                  Frog.FRIEND.method849(var1[1]);
                  String s23 = var1[1];
                  FriendCommand friendcommand8;
                  String s17;
                  String s18;
                  if (Frog.FRIEND.method1584(var1[1])) {
                     String s15 = s23;
                     FriendCommand friendcommand6 = this;
                     s18 = " §ahas been friended";
                     s17 = s15;
                     friendcommand8 = friendcommand6;
                  } else {
                     String s16 = s23;
                     FriendCommand friendcommand7 = this;
                     s18 = " §chas been unfriended";
                     s17 = s16;
                     friendcommand8 = friendcommand7;
                  }

                  String s7 = s18;
                  String s6 = s17;
                  friendcommand8.method962("§f" + s6 + s7);
                  return;
               }

               this.IJOI2();
               return;
            default:
               if (var1.length == 1) {
                  String s25 = var1[0];
                  FriendCommand friendcommand11;
                  String s21;
                  String s22;
                  if (Frog.FRIEND.method1584(var1[0])) {
                     String s19 = s25;
                     FriendCommand friendcommand9 = this;
                     s22 = " §ais friended";
                     s21 = s19;
                     friendcommand11 = friendcommand9;
                  } else {
                     String s20 = s25;
                     FriendCommand friendcommand10 = this;
                     s22 = " §cisn't friended";
                     s21 = s20;
                     friendcommand11 = friendcommand10;
                  }

                  String s9 = s22;
                  String s8 = s21;
                  friendcommand11.method962("§f" + s8 + s9);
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

      for (String s1 : List.of("add", "remove", "list", "reset")) {
         String s3 = Frog.getPrefix();
         if (s.equalsIgnoreCase(s3 + "friend") || s1.toLowerCase().startsWith(s)) {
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
