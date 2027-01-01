package dev.asahikawa.recovered;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import net.minecraft.entity.player.PlayerEntity;
import org.apache.commons.io.IOUtils;

public class FriendManager extends ConfigFiles {
   public final ArrayList<String> DIXT = new ArrayList<>();

   public FriendManager() {
      this.load();
   }

   public boolean method1584(String var1) {
      boolean flag;
      if (!var1.equals("KizuatoResult") && !var1.equals("8AI") && !this.DIXT.contains(var1)) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public boolean method1585(PlayerEntity var1) {
      return this.method1584(var1.getGameProfile().getName());
   }

   public void method849(String var1) {
      this.DIXT.remove(var1);
   }

   public void method850(String var1) {
      if (!this.DIXT.contains(var1)) {
         this.DIXT.add(var1);
      }
   }

   public void method1586(PlayerEntity var1) {
      this.method1587(var1.getGameProfile().getName());
   }

   public void method1587(String var1) {
      if (this.DIXT.contains(var1)) {
         this.DIXT.remove(var1);
      } else {
         this.DIXT.add(var1);
      }
   }

   public void load() {
      try {
         File file1 = method783("friends.txt");
         if (!file1.exists()) {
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
         File file1 = method783("friends.txt");
         PrintWriter printwriter = new PrintWriter(new OutputStreamWriter(new FileOutputStream(file1), StandardCharsets.UTF_8));

         for (String s : this.DIXT) {
            printwriter.println(s);
         }

         printwriter.close();
      } catch (Exception exception) {
         exception.printStackTrace();
         System.out.println("[Frog Client] Failed to save friends");
      }
   }
}
