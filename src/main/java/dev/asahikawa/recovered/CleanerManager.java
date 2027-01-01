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

public class CleanerManager extends ConfigFiles {
   private final ArrayList<String> field_0Jbb0195 = new ArrayList<>();

   public CleanerManager() {
      this.load();
   }

   public ArrayList<String> method846() {
      return this.field_0Jbb0195;
   }

   public boolean method1710(String var1) {
      boolean flag;
      if (!this.field_0Jbb0195.contains(var1) && !this.field_0Jbb0195.contains(var1.replace("block.minecraft.", "").replace("item.minecraft.", ""))) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public void method847() {
      this.field_0Jbb0195.clear();
   }

   public void method849(String var1) {
      var1 = var1.replace("block.minecraft.", "").replace("item.minecraft.", "");
      this.field_0Jbb0195.remove(var1);
   }

   public void method850(String var1) {
      if (!this.field_0Jbb0195.contains(var1 = var1.replace("block.minecraft.", "").replace("item.minecraft.", ""))) {
         this.field_0Jbb0195.add(var1);
      }
   }

   public void load() {
      try {
         File file1 = method783("cleaner.txt");
         if (!file1.exists()) {
            this.method850(Items.NETHERITE_SWORD.getTranslationKey());
            this.method850(Items.NETHERITE_PICKAXE.getTranslationKey());
            this.method850(Items.NETHERITE_HELMET.getTranslationKey());
            this.method850(Items.NETHERITE_CHESTPLATE.getTranslationKey());
            this.method850(Items.NETHERITE_LEGGINGS.getTranslationKey());
            this.method850(Items.NETHERITE_BOOTS.getTranslationKey());
            this.method850(Items.OBSIDIAN.getTranslationKey());
            this.method850(Items.ENDER_CHEST.getTranslationKey());
            this.method850(Items.ENDER_PEARL.getTranslationKey());
            this.method850(Items.ENCHANTED_GOLDEN_APPLE.getTranslationKey());
            this.method850(Items.EXPERIENCE_BOTTLE.getTranslationKey());
            this.method850(Items.COBWEB.getTranslationKey());
            this.method850(Items.POTION.getTranslationKey());
            this.method850(Items.SPLASH_POTION.getTranslationKey());
            this.method850(Items.TOTEM_OF_UNDYING.getTranslationKey());
            this.method850(Items.END_CRYSTAL.getTranslationKey());
            this.method850(Items.ELYTRA.getTranslationKey());
            this.method850(Items.FLINT_AND_STEEL.getTranslationKey());
            this.method850(Items.PISTON.getTranslationKey());
            this.method850(Items.STICKY_PISTON.getTranslationKey());
            this.method850(Items.REDSTONE_BLOCK.getTranslationKey());
            this.method850(Items.GLOWSTONE.getTranslationKey());
            this.method850(Items.RESPAWN_ANCHOR.getTranslationKey());
            this.method850(Items.ANVIL.getTranslationKey());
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
         File file1 = method783("cleaner.txt");
         PrintWriter printwriter = new PrintWriter(new OutputStreamWriter(new FileOutputStream(file1), StandardCharsets.UTF_8));

         for (String s : this.field_0Jbb0195) {
            printwriter.println(s);
         }

         printwriter.close();
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }
}
