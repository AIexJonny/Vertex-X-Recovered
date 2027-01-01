package dev.asahikawa.recovered;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class AutoEzSetting extends Setting {
   private final String ISNWJ;
   private final List<String> o5Myl814 = new ArrayList<>();
   private final List<String> VQyL5cd07 = new ArrayList<>();
   private String jwyJ;
   private int field_695Z862sW;

   public AutoEzSetting(String var1) {
      this(var1, "autoez");
   }

   public AutoEzSetting(String var1, String var2) {
      super(var1);
      this.ISNWJ = var2;
      this.method425();
   }

   public List<String> method423() {
      return this.o5Myl814;
   }

   public String wiNR() {
      return this.jwyJ;
   }

   public File method424() {
      File file1 = new File(ConfigFiles.method424(), this.ISNWJ);
      if (!file1.exists()) {
         file1.mkdirs();
      }

      return file1;
   }

   public void method425() {
      this.o5Myl814.clear();
      File[] afile = this.method424().listFiles();
      if (afile != null) {
         ArrayList arraylist = new ArrayList();

         for (File file1 : afile) {
            String s = file1.getName();
            if (file1.isFile() && s.toLowerCase().endsWith(".txt")) {
               arraylist.add(s);
            }
         }

         arraylist.sort(String.CASE_INSENSITIVE_ORDER);
         this.o5Myl814.addAll(arraylist);
         if (this.jwyJ != null && !this.o5Myl814.contains(this.jwyJ)) {
            this.P5BRdkx();
         }
      }
   }

   public void gyPM(String var1) {
      if (var1 != null && this.o5Myl814.contains(var1)) {
         this.D0383(var1);
      }
   }

   public void D0383(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         this.jwyJ = var1;
         this.field_695Z862sW = 0;
         this.method427();
      } else {
         this.P5BRdkx();
      }
   }

   public void P5BRdkx() {
      this.jwyJ = null;
      this.field_695Z862sW = 0;
      this.VQyL5cd07.clear();
   }

   public String method426() {
      if (this.jwyJ == null) {
         return null;
      }

      if (this.VQyL5cd07.isEmpty()) {
         this.method427();
      }

      if (this.VQyL5cd07.isEmpty()) {
         return null;
      }

      if (this.field_695Z862sW < 0 || this.field_695Z862sW >= this.VQyL5cd07.size()) {
         this.field_695Z862sW = 0;
      }

      String s = this.VQyL5cd07.get(this.field_695Z862sW);
      this.field_695Z862sW = (this.field_695Z862sW + 1) % this.VQyL5cd07.size();
      return s;
   }

   private void method427() {
      this.VQyL5cd07.clear();
      this.field_695Z862sW = 0;
      if (this.jwyJ != null) {
         File file1 = new File(this.method424(), this.jwyJ);
         if (file1.isFile()) {
            try {
               for (String s : Files.readAllLines(file1.toPath(), StandardCharsets.UTF_8)) {
                  String s1 = s.replace("\ufeff", "").trim();
                  if (!s1.isEmpty()) {
                     this.VQyL5cd07.add(s1);
                  }
               }
            } catch (Exception exception) {
               String s2 = this.jwyJ;
               System.out.println("[Frog Client] Failed to read autoez preset: " + s2);
            }
         }
      }
   }
}
