package dev.asahikawa.recovered;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import net.minecraft.item.Items;
import org.apache.commons.io.IOUtils;

public class TradeManager extends ConfigFiles {
   private final ArrayList<String> P2oO = new ArrayList<>();

   public TradeManager() {
      this.load();
   }

   public ArrayList<String> method846() {
      return this.P2oO;
   }

   public void method847() {
      this.P2oO.clear();
   }

   public boolean method848(String var1) {
      boolean flag;
      if (!this.P2oO.contains(var1) && !this.P2oO.contains(var1.replace("block.minecraft.", "").replace("item.minecraft.", ""))) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public void method849(String var1) {
      var1 = var1.replace("block.minecraft.", "").replace("item.minecraft.", "");
      this.P2oO.remove(var1);
   }

   public void method850(String var1) {
      if (!this.P2oO.contains(var1 = var1.replace("block.minecraft.", "").replace("item.minecraft.", ""))) {
         this.P2oO.add(var1);
      }
   }

   public void load() {
      try {
         File file1 = method783("trades.txt");
         if (!file1.exists()) {
            this.method850(Items.ENCHANTED_BOOK.getTranslationKey());
            this.method850(Items.DIAMOND_BLOCK.getTranslationKey());
            return;
         }

         for (String s : IOUtils.readLines(new FileInputStream(file1), StandardCharsets.UTF_8)) {
            this.method850(s);
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public void save() {
      try {
         File file1 = method783("trades.txt");
         PrintWriter printwriter = new PrintWriter(new OutputStreamWriter(new FileOutputStream(file1), StandardCharsets.UTF_8));

         for (String s : this.P2oO) {
            printwriter.println(s);
         }

         printwriter.close();
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }
}
