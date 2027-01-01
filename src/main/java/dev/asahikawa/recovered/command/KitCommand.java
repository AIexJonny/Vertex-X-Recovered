package dev.asahikawa.recovered.command;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientCommand;
import dev.asahikawa.recovered.ConfigFiles;
import dev.asahikawa.recovered.module.AutoRegearPlusModule;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;

public class KitCommand extends ClientCommand {
   public KitCommand() {
      super("kit", "[list] | [create/delete] [name]");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length == 0) {
         this.IJOI2();
      } else {
         switch (var1[0]) {
            case "list":
               if (var1.length == 1) {
                  try {
                     for (File file3 : ConfigFiles.method424().listFiles()) {
                        if (file3.getName().endsWith(".kit")) {
                           String s8 = file3.getName();
                           String s = s8.substring(0, s8.length() - 4);
                           this.method962("Kit: [" + s + "]");
                        }
                     }
                  } catch (Exception exception2) {
                     exception2.printStackTrace();
                  }

                  return;
               } else {
                  this.IJOI2();
                  return;
               }
            case "create":
               if (var1.length != 2) {
                  this.IJOI2();
                  return;
               } else if (mc.player == null) {
                  return;
               } else {
                  try {
                     String s1 = var1[1];
                     File file2 = ConfigFiles.method783(s1 + ".kit");
                     AutoRegearPlusModule autoregearplusmodule = AutoRegearPlusModule.INSTANCE;
                     PrintWriter printwriter = new PrintWriter(file2, StandardCharsets.UTF_8);

                     try {
                        for (int i = 0; i < 36; i++) {
                           String s2 = mc.player.getInventory().getStack(i).getItem().getTranslationKey();
                           int j = i;
                           printwriter.println(j + ":" + s2);
                        }

                        if (autoregearplusmodule != null && autoregearplusmodule.field_8CYEp.getValue()) {
                           for (int i1 = 0; i1 < 4; i1++) {
                              ItemStack itemstack = mc.player.playerScreenHandler.getSlot(i1 + 1).getStack();
                              int j1 = 36 + i1;
                              String s9 = itemstack.getItem().getTranslationKey();
                              int l = itemstack.getCount();
                              String s3 = s9;
                              int k = j1;
                              printwriter.println(k + ":" + s3 + ":" + l);
                           }
                        }

                        if (printwriter.checkError()) {
                           throw new IOException("Kit write failed");
                        }
                     } catch (Throwable throwable1) {
                        try {
                           printwriter.close();
                        } catch (Throwable throwable) {
                           throwable1.addSuppressed(throwable);
                        }

                        throw throwable1;
                     }

                     printwriter.close();
                     if (autoregearplusmodule != null) {
                        autoregearplusmodule.xgUYAXiuD();
                     }

                     String s4 = var1[1];
                     this.method962("§fKit [" + s4 + "] created");
                  } catch (Exception exception1) {
                     String s5 = var1[1];
                     this.method962("§fKit [" + s5 + "] create failed");
                     exception1.printStackTrace();
                  }

                  return;
               }
            case "delete":
               if (var1.length == 2) {
                  try {
                     String s6 = var1[1];
                     File file1 = ConfigFiles.method783(s6 + ".kit");
                     if (file1.exists() && file1.delete() && AutoRegearPlusModule.INSTANCE != null) {
                        AutoRegearPlusModule.INSTANCE.xgUYAXiuD();
                     }

                     String s7 = var1[1];
                     this.method962("§fKit [" + s7 + "] removed");
                  } catch (Exception exception) {
                     exception.printStackTrace();
                  }

                  return;
               }

               this.IJOI2();
               return;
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

      for (String s1 : List.of("list", "create", "delete")) {
         String s3 = Frog.getPrefix();
         if (s.equalsIgnoreCase(s3 + "kit") || s1.toLowerCase().startsWith(s)) {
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
