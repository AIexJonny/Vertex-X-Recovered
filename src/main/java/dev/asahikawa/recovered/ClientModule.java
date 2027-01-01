package dev.asahikawa.recovered;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.module.AntiCheatModule;
import dev.asahikawa.recovered.module.BaritoneModule;
import dev.asahikawa.recovered.module.ClickGuiModule;
import dev.asahikawa.recovered.module.ClientSettingModule;
import dev.asahikawa.recovered.module.ColorsModule;
import dev.asahikawa.recovered.module.HUDModule;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PendingUpdateManager;
import net.minecraft.client.network.SequencedPacketCreator;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.math.MatrixStack;

public abstract class ClientModule extends NamedFeature {
   public final BooleanSetting drawn;
   private final List<Setting> settings = new ArrayList<>();
   private final String description;
   private final ClientModule.Category category;
   private final KeybindSetting keyBind;
   protected boolean enabled;
   private String localizedName;

   public ClientModule(String var1, ClientModule.Category var2) {
      this(var1, "", var2);
   }

   public ClientModule(String var1, String var2, ClientModule.Category var3) {
      super(var1);
      this.category = var3;
      this.description = var2;
      this.keyBind = this.register(new KeybindSetting("Key", this.method1294() ? 344 : -1));
      this.drawn = this.register(new BooleanSetting("Drawn", !this.method1295()));
   }

   private boolean method1294() {
      return this instanceof ClickGuiModule;
   }

   private boolean method1295() {
      boolean flag;
      if (!(this instanceof ColorsModule)
         && !(this instanceof BaritoneModule)
         && !(this instanceof AntiCheatModule)
         && !(this instanceof ClientSettingModule)
         && !(this instanceof HUDModule)) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public void setLocalizedName(String var1) {
      this.localizedName = var1;
   }

   public String getDisplayText() {
      String s1 = this.getFormattedInfo();
      String s = this.getDisplayName();
      return s + s1;
   }

   public String getFormattedInfo() {
      String s1;
      if (this.getInfo() == null) {
         s1 = "";
      } else {
         String s = this.getInfo();
         s1 = " §7[§f" + s + "§7]";
      }

      return s1;
   }

   public String getInfo() {
      return null;
   }

   public String getDisplayName() {
      return ClientSettingModule.INSTANCE.chinese.getValue() && this.localizedName != null ? this.localizedName : this.getName();
   }

   public String method1296() {
      String s = ModuleDescriptions.method1492(this.getName());
      if (s != null && !s.isEmpty()) {
         return s;
      }

      if (this.description != null && !this.description.isEmpty()) {
         return this.description;
      }

      String s1 = this.getName();
      return s1 + " module.";
   }

   public ClientModule.Category getCategory() {
      return this.category;
   }

   public KeybindSetting getBind() {
      return this.keyBind;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public boolean isDisabled() {
      boolean flag;
      if (!this.isEnabled()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public void toggle() {
      if (this.isEnabled()) {
         this.disable();
      } else {
         this.enable();
      }
   }

   public void enable() {
      if (!this.enabled) {
         if (!isClientUnavailable() && this.drawn.getValue() && ClientSettingModule.INSTANCE.moduleToggle.getValue()) {
            int j;
            if (ClientSettingModule.INSTANCE.onlyOne.getValue()) {
               j = -1;
            } else {
               j = this.hashCode();
            }

            int i = j;
            switch ((ClientSettingModule.Style)ClientSettingModule.INSTANCE.style.getValue()) {
               case Mio:
                  String s = this.getDisplayName();
                  CommandManager.method1539("§2[+] §f" + s, i);
                  break;
               case Debug:
                  String s11 = this.getCategory().name().toLowerCase();
                  String s2 = this.getDisplayName().toLowerCase();
                  String s1 = s11;
                  CommandManager.method1539(s1 + "." + s2 + ".§aenable", i);
                  break;
               case Lowercase:
                  String s3 = this.getDisplayName().toLowerCase();
                  CommandManager.method1539(s3 + " §aenabled", i);
                  break;
               case Melon:
                  String s4 = this.getDisplayName();
                  CommandManager.method1539("§b" + s4 + " §aEnabled.", i);
                  break;
               case Normal:
                  String s5 = this.getDisplayName();
                  CommandManager.method1539("§f" + s5 + " §aEnabled", i);
                  break;
               case Future:
                  String s6 = this.getDisplayName();
                  CommandManager.method1539("§7" + s6 + " toggled §aon", i);
                  break;
               case Chinese:
                  String s7 = this.getDisplayName();
                  CommandManager.method1539(s7 + " §a开启", i);
                  break;
               case Moon:
                  String s12 = ClientSettingModule.INSTANCE.notification.getValue();
                  String s9 = this.getDisplayName();
                  String s8 = s12;
                  CommandManager.method1540("§f[§b" + s8 + "§f] [§3" + s9 + "§f] §7toggled §aon", i);
                  break;
               case Earth:
                  String s10 = this.getDisplayName();
                  CommandManager.method1540("§l" + s10 + " §aenabled.", i);
            }
         }

         if (Frog.MODULE != null) {
            Frog.MODULE.method1413(this, true);
         }

         this.enabled = true;
         Frog.EVENT_BUS.subscribe(this);
         this.onToggle();
         this.onEnable();
      }
   }

   public void disable() {
      if (this.enabled) {
         if (!isClientUnavailable() && this.drawn.getValue() && ClientSettingModule.INSTANCE.moduleToggle.getValue()) {
            int j;
            if (ClientSettingModule.INSTANCE.onlyOne.getValue()) {
               j = -1;
            } else {
               j = this.hashCode();
            }

            int i = j;
            switch ((ClientSettingModule.Style)ClientSettingModule.INSTANCE.style.getValue()) {
               case Mio:
                  String s = this.getDisplayName();
                  CommandManager.method1539("§4[-] §f" + s, i);
                  break;
               case Debug:
                  String s11 = this.getCategory().name().toLowerCase();
                  String s2 = this.getDisplayName().toLowerCase();
                  String s1 = s11;
                  CommandManager.method1539(s1 + "." + s2 + ".§cdisable", i);
                  break;
               case Lowercase:
                  String s3 = this.getDisplayName().toLowerCase();
                  CommandManager.method1539(s3 + " §cdisabled", i);
                  break;
               case Melon:
                  String s5 = this.getDisplayName();
                  CommandManager.method1539("§b" + s5 + " §cDisabled.", i);
                  break;
               case Normal:
                  String s4 = this.getDisplayName();
                  CommandManager.method1539("§f" + s4 + " §cDisabled", i);
                  break;
               case Future:
                  String s6 = this.getDisplayName();
                  CommandManager.method1539("§7" + s6 + " toggled §coff", i);
                  break;
               case Chinese:
                  String s8 = this.getDisplayName();
                  CommandManager.method1539(s8 + " §c关闭", i);
                  break;
               case Moon:
                  String s12 = ClientSettingModule.INSTANCE.notification.getValue();
                  String s10 = this.getDisplayName();
                  String s9 = s12;
                  CommandManager.method1540("§f[§b" + s9 + "§f] [§3" + s10 + "§f] §7toggled §coff", i);
                  break;
               case Earth:
                  String s7 = this.getDisplayName();
                  CommandManager.method1540("§l" + s7 + " §cdisabled.", i);
            }
         }

         if (Frog.MODULE != null) {
            Frog.MODULE.method1413(this, false);
         }

         this.enabled = false;
         Frog.EVENT_BUS.unsubscribe(this);
         this.onToggle();
         this.onDisable();
      }
   }

   public void sendMessage(String var1) {
      CommandManager.method1538(var1);
   }

   public void setEnabled(boolean var1) {
      if (this.enabled != var1) {
         if (var1) {
            this.enable();
         } else {
            this.disable();
         }
      }
   }

   public boolean method1297(String var1) {
      if (var1.equalsIgnoreCase("none")) {
         this.keyBind.setKey(-1);
         return true;
      }

      int i;
      try {
         String s = var1.toLowerCase();
         i = InputUtil.fromTranslationKey("key.keyboard." + s).getCode();
      } catch (NumberFormatException numberformatexception) {
         if (!isClientUnavailable()) {
            this.sendMessage("§4Bad bind!");
         }

         return false;
      }

      if (var1.equalsIgnoreCase("none")) {
         i = -1;
      }

      if (i == 0) {
         return false;
      }

      this.keyBind.setKey(i);
      return true;
   }

   public void onDisable() {
   }

   public void onEnable() {
   }

   public void onToggle() {
   }

   public void onUpdate() {
   }

   public void onTick() {
   }

   public void onRender2D(DrawContext var1, float var2) {
   }

   public void onRender3D(MatrixStack var1) {
   }

   public void addSetting(Setting var1) {
      this.settings.add(var1);
   }

   public StringSetting register(StringSetting var1) {
      this.addSetting(var1);
      return var1;
   }

   public ColorSetting register(ColorSetting var1) {
      this.addSetting(var1);
      return var1;
   }

   public NumberSetting register(NumberSetting var1) {
      this.addSetting(var1);
      return var1;
   }

   public BooleanSetting register(BooleanSetting var1) {
      this.addSetting(var1);
      return var1;
   }

   public <T extends Enum<T>> EnumSetting<T> register(EnumSetting<T> var1) {
      this.addSetting(var1);
      return var1;
   }

   public KeybindSetting register(KeybindSetting var1) {
      this.addSetting(var1);
      return var1;
   }

   public List<Setting> getSettings() {
      return this.settings;
   }

   public static boolean isClientUnavailable() {
      boolean flag;
      if (mc.player != null && mc.player.input != null && mc.world != null) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public static void method1298(SequencedPacketCreator var0) {
      if (mc.getNetworkHandler() != null && mc.world != null) {
         PendingUpdateManager pendingupdatemanager = mc.world.getPendingUpdateManager().incrementSequence();

         try {
            int i = pendingupdatemanager.getSequence();
            mc.getNetworkHandler().sendPacket(var0.predict(i));
         } catch (Throwable throwable1) {
            if (pendingupdatemanager != null) {
               try {
                  pendingupdatemanager.close();
               } catch (Throwable throwable) {
                  throwable1.addSuppressed(throwable);
               }
            }

            throw throwable1;
         }

         if (pendingupdatemanager != null) {
            pendingupdatemanager.close();
         }
      }
   }

   public enum Category {
      Combat {
         @Override
         public String getIcon() {
            return "b";
         }
      },
      Misc {
         @Override
         public String getIcon() {
            return "[";
         }
      },
      Render {
         @Override
         public String getIcon() {
            return "a";
         }
      },
      Movement {
         @Override
         public String getIcon() {
            return "8";
         }
      },
      Player {
         @Override
         public String getIcon() {
            return "5";
         }
      },
      Exploit {
         @Override
         public String getIcon() {
            return "6";
         }
      },
      Client {
         @Override
         public String getIcon() {
            return "7";
         }
      },
      HUD {
         @Override
         public String getIcon() {
            return "9";
         }
      };

      public abstract String getIcon();
   }
}
