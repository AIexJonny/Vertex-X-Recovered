package dev.asahikawa.recovered;

import com.google.common.base.Splitter;
import dev.asahikawa.Frog;
import dev.asahikawa.recovered.module.HUDModule;
import dev.asahikawa.recovered.module.HoverSoundModule;
import dev.asahikawa.recovered.other.Type032;
import dev.asahikawa.recovered.other.Type050;
import java.awt.Color;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Objects;
import java.util.regex.Pattern;
import org.apache.commons.io.IOUtils;

public class ConfigManager extends ConfigFiles {
   public static File configFile = method783("options.txt");
   public static String gZ0H046R = "";
   private final Hashtable<String, String> values = new Hashtable<>();

   public void readConfig() {
      this.values.clear();
      Splitter splitter = Splitter.on(':');

      try {
         if (configFile.exists()) {
            for (String s : IOUtils.readLines(new FileInputStream(configFile), StandardCharsets.UTF_8)) {
               try {
                  Iterator iterator = splitter.limit(2).split(s).iterator();
                  this.values.put((String)iterator.next(), (String)iterator.next());
               } catch (Exception exception) {
                  String s1 = s;
                  System.out.println("Skipping bad option: " + s1);
               }
            }
         }
      } catch (Exception exception2) {
         exception2.printStackTrace();
         System.out.println("[Frog Client] Failed to load settings");
      }

      try {
         Type050 type050 = Type050.method1179();
         if (type050 != null && type050.method1189() != null) {
            for (Type032 type032 : type050.method1189()) {
               String s12 = type032.getName();
               String s2 = s12;
               int i = this.method64("component_" + s2 + "_x", type032.method697());
               String s3 = s12;
               int j = this.method64("component_" + s3 + "_y", type032.method700());
               type032.method698(i);
               type032.method701(j);
               type032.method702(i, j);
            }
         }
      } catch (Exception exception1) {
         System.out.println("[Frog Client] Failed to load ClickGUI positions");
      }

      for (ClientModule clientmodule : Frog.MODULE.getModules()) {
         for (Setting setting : clientmodule.getSettings()) {
            String s14 = clientmodule.getName();
            String s5 = setting.getName();
            String s4 = s14;
            String s13 = s4 + "_" + s5;
            Objects.requireNonNull(setting);
            if (setting instanceof BooleanSetting booleansetting) {
               booleansetting.setSilently(Frog.CONFIG.method67(s13, booleansetting.getDefaultValue()));
            } else if (setting instanceof NumberSetting numbersetting) {
               numbersetting.setValue(Frog.CONFIG.method65(s13, (float)numbersetting.getDefaultValue()));
            } else if (setting instanceof KeybindSetting keybindsetting) {
               keybindsetting.setKey(Frog.CONFIG.method64(s13, keybindsetting.getDefaultKey()));
               String s6 = s13;
               keybindsetting.method1798(Frog.CONFIG.method66(s6 + "_hold"));
            } else if (setting instanceof EnumSetting enumsetting) {
               enumsetting.DyfdmL4(Frog.CONFIG.method68(s13));
            } else if (setting instanceof ColorSetting colorsetting) {
               colorsetting.setValue(new Color(Frog.CONFIG.method64(s13, colorsetting.method209().getRGB()), true));
               String s7 = s13;
               boolean flag;
               if (Frog.CONFIG.method68(s7 + "Rainbow") != null) {
                  String s8 = s13;
                  flag = Frog.CONFIG.method67(s8 + "Rainbow", colorsetting.method211());
               } else {
                  String s9 = s13;
                  flag = Frog.CONFIG.method67(s9 + "Sync", colorsetting.method211());
               }

               colorsetting.D0383(flag);
               if (colorsetting.tTz6) {
                  String s10 = s13;
                  colorsetting.g55D5fC = Frog.CONFIG.method67(s10 + "Boolean", colorsetting.method210());
               }
            } else if (setting instanceof StringSetting stringsetting) {
               stringsetting.setValue(Frog.CONFIG.method69(s13, stringsetting.getDefaultValue()));
            } else if (setting instanceof AutoEzSetting autoezsetting) {
               autoezsetting.D0383(Frog.CONFIG.method68(s13));
            }
         }

         boolean flag1 = clientmodule instanceof HUDModule
            || clientmodule instanceof HoverSoundModule
            || clientmodule instanceof HudModule && ((HudModule)clientmodule).method1834();
         ConfigManager configmanager = Frog.CONFIG;
         String s11 = clientmodule.getName();
         clientmodule.setEnabled(configmanager.method67(s11 + "_state", flag1));
      }
   }

   public void load() {
      this.readConfig();
   }

   public void save() {
      PrintWriter printwriter = null;

      try {
         printwriter = new PrintWriter(new OutputStreamWriter(new FileOutputStream(configFile), StandardCharsets.UTF_8), true);

         for (ClientModule clientmodule : Frog.MODULE.getModules()) {
            for (Setting setting : clientmodule.getSettings()) {
               String s19 = clientmodule.getName();
               String s2 = setting.getName();
               String s1 = s19;
               String s = s1 + "_" + s2;
               Objects.requireNonNull(setting);
               if (setting instanceof BooleanSetting booleansetting) {
                  boolean flag = booleansetting.getValue();
                  String s3 = s;
                  printwriter.println(s3 + ":" + flag);
               } else if (setting instanceof NumberSetting numbersetting) {
                  double d0 = numbersetting.getValue();
                  String s4 = s;
                  printwriter.println(s4 + ":" + d0);
               } else if (setting instanceof KeybindSetting keybindsetting) {
                  int i = keybindsetting.getKey();
                  String s5 = s;
                  printwriter.println(s5 + ":" + i);
                  boolean flag1 = keybindsetting.q3q0nmpF7();
                  String s6 = s;
                  printwriter.println(s6 + "_hold:" + flag1);
               } else if (setting instanceof EnumSetting enumsetting) {
                  String s8 = enumsetting.getValue().name();
                  String s7 = s;
                  printwriter.println(s7 + ":" + s8);
               } else if (setting instanceof ColorSetting colorsetting) {
                  int j = colorsetting.getValue().getRGB();
                  String s9 = s;
                  printwriter.println(s9 + ":" + j);
                  boolean flag2 = colorsetting.JD4fEM07;
                  String s10 = s;
                  printwriter.println(s10 + "Rainbow:" + flag2);
                  if (colorsetting.tTz6) {
                     boolean flag3 = colorsetting.g55D5fC;
                     String s11 = s;
                     printwriter.println(s11 + "Boolean:" + flag3);
                  }
               } else if (setting instanceof StringSetting stringsetting) {
                  String s13 = stringsetting.getValue();
                  String s12 = s;
                  printwriter.println(s12 + ":" + s13);
               } else if (setting instanceof AutoEzSetting autoezsetting) {
                  String s15 = autoezsetting.wiNR() == null ? "" : autoezsetting.wiNR();
                  String s14 = s;
                  printwriter.println(s14 + ":" + s15);
               }
            }

            boolean flag4 = clientmodule.isEnabled();
            String s16 = clientmodule.getName();
            printwriter.println(s16 + "_state:" + flag4);
         }

         try {
            Type050 type050 = Type050.method1179();
            if (type050 != null && type050.method1189() != null) {
               for (Type032 type032 : type050.method1189()) {
                  int k = type032.method697();
                  String s17 = type032.getName();
                  printwriter.println("component_" + s17 + "_x:" + k);
                  int l = type032.method700();
                  String s18 = type032.getName();
                  printwriter.println("component_" + s18 + "_y:" + l);
               }
            }
         } catch (Exception exception) {
            System.out.println("[Frog Client] Failed to save ClickGUI positions");
         }

         IOUtils.closeQuietly(printwriter);
      } catch (Exception exception1) {
         exception1.printStackTrace();
         System.out.println("[Frog Client] Failed to save settings");
      } finally {
         IOUtils.closeQuietly(printwriter);
      }
   }

   public int method64(String var1, int var2) {
      String s = this.values.get(var1);
      return s != null && this.method70(s) ? Integer.parseInt(s) : var2;
   }

   public float method65(String var1, float var2) {
      String s = this.values.get(var1);
      return s != null && this.method71(s) ? Float.parseFloat(s) : var2;
   }

   public boolean method66(String var1) {
      String s = this.values.get(var1);
      return Boolean.parseBoolean(s);
   }

   public boolean method67(String var1, boolean var2) {
      if (this.values.get(var1) != null) {
         String s = this.values.get(var1);
         return Boolean.parseBoolean(s);
      } else {
         return var2;
      }
   }

   public String method68(String var1) {
      return this.values.get(var1);
   }

   public String method69(String var1, String var2) {
      return this.values.get(var1) == null ? var2 : this.values.get(var1);
   }

   public boolean method70(String var1) {
      Pattern pattern = Pattern.compile("^[-+]?[\\d]*$");
      return pattern.matcher(var1).matches();
   }

   public boolean method71(String var1) {
      String s = "^[-+]?[0-9]*\\.?[0-9]+([eE][-+]?[0-9]+)?$";
      return var1.matches(s);
   }
}
