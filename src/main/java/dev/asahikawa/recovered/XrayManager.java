package dev.asahikawa.recovered;

import dev.asahikawa.recovered.module.XrayModule;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import net.minecraft.block.Blocks;
import org.apache.commons.io.IOUtils;

public class XrayManager extends ConfigFiles {
   private final ArrayList<String> xiVg3 = new ArrayList<>();

   public XrayManager() {
      this.load();
   }

   public ArrayList<String> method846() {
      return this.xiVg3;
   }

   public boolean method848(String var1) {
      boolean flag;
      if (!this.xiVg3.contains(var1) && !this.xiVg3.contains(var1.replace("block.minecraft.", "").replace("item.minecraft.", ""))) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public void method847() {
      this.xiVg3.clear();
   }

   public void method849(String var1) {
      if (this.xiVg3.remove(var1.replace("block.minecraft.", "").replace("item.minecraft.", ""))
         && !ClientModule.isClientUnavailable()
         && XrayModule.INSTANCE.isEnabled()) {
         mc.worldRenderer.reload();
      }
   }

   public void method850(String var1) {
      if (!this.xiVg3.contains(var1 = var1.replace("block.minecraft.", "").replace("item.minecraft.", ""))) {
         this.xiVg3.add(var1);
         if (!ClientModule.isClientUnavailable() && XrayModule.INSTANCE.isEnabled()) {
            mc.worldRenderer.reload();
         }
      }
   }

   public void load() {
      try {
         File file1 = method783("xrays.txt");
         if (!file1.exists()) {
            this.method850(Blocks.DIAMOND_ORE.getTranslationKey());
            this.method850(Blocks.DEEPSLATE_DIAMOND_ORE.getTranslationKey());
            this.method850(Blocks.GOLD_ORE.getTranslationKey());
            this.method850(Blocks.NETHER_GOLD_ORE.getTranslationKey());
            this.method850(Blocks.IRON_ORE.getTranslationKey());
            this.method850(Blocks.DEEPSLATE_IRON_ORE.getTranslationKey());
            this.method850(Blocks.REDSTONE_ORE.getTranslationKey());
            this.method850(Blocks.EMERALD_ORE.getTranslationKey());
            this.method850(Blocks.DEEPSLATE_EMERALD_ORE.getTranslationKey());
            this.method850(Blocks.DEEPSLATE_REDSTONE_ORE.getTranslationKey());
            this.method850(Blocks.COAL_ORE.getTranslationKey());
            this.method850(Blocks.DEEPSLATE_COAL_ORE.getTranslationKey());
            this.method850(Blocks.ANCIENT_DEBRIS.getTranslationKey());
            this.method850(Blocks.NETHER_QUARTZ_ORE.getTranslationKey());
            this.method850(Blocks.LAPIS_ORE.getTranslationKey());
            this.method850(Blocks.DEEPSLATE_LAPIS_ORE.getTranslationKey());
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
         File file1 = method783("xrays.txt");
         PrintWriter printwriter = new PrintWriter(new OutputStreamWriter(new FileOutputStream(file1), StandardCharsets.UTF_8));

         for (String s : this.xiVg3) {
            printwriter.println(s);
         }

         printwriter.close();
      } catch (Exception exception) {
         System.out.println("[Frog Client] Failed to save xrays");
      }
   }
}
