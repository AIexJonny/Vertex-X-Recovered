package dev.asahikawa.recovered;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.command.AimCommand;
import dev.asahikawa.recovered.command.BindCommand;
import dev.asahikawa.recovered.command.BindsCommand;
import dev.asahikawa.recovered.command.CleanerCommand;
import dev.asahikawa.recovered.command.ClipCommand;
import dev.asahikawa.recovered.command.FakeplayerCommand;
import dev.asahikawa.recovered.command.FriendCommand;
import dev.asahikawa.recovered.command.GamemodeCommand;
import dev.asahikawa.recovered.command.GcCommand;
import dev.asahikawa.recovered.command.KitCommand;
import dev.asahikawa.recovered.command.LoadCommand;
import dev.asahikawa.recovered.command.PeekCommand;
import dev.asahikawa.recovered.command.PingCommand;
import dev.asahikawa.recovered.command.PrefixCommand;
import dev.asahikawa.recovered.command.RejoinCommand;
import dev.asahikawa.recovered.command.ReloadCommand;
import dev.asahikawa.recovered.command.SaveCommand;
import dev.asahikawa.recovered.command.TCommand;
import dev.asahikawa.recovered.command.ToggleCommand;
import dev.asahikawa.recovered.command.TpCommand;
import dev.asahikawa.recovered.command.TradeCommand;
import dev.asahikawa.recovered.command.WatermarkCommand;
import dev.asahikawa.recovered.command.XrayCommand;
import dev.asahikawa.recovered.module.ClientSettingModule;
import dev.asahikawa.recovered.other.Interface063;
import java.util.HashMap;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.text.Text;

public class CommandManager implements ClientAccess {
   private final HashMap<String, ClientCommand> hynhN5 = new HashMap<>();

   public CommandManager() {
      this.method184();
   }

   public void method184() {
      this.addCommand(new AimCommand());
      this.addCommand(new BindCommand());
      this.addCommand(new BindsCommand());
      this.addCommand(new CleanerCommand());
      this.addCommand(new ClipCommand());
      this.addCommand(new FakeplayerCommand());
      this.addCommand(new FriendCommand());
      this.addCommand(new XrayCommand());
      this.addCommand(new GamemodeCommand());
      this.addCommand(new KitCommand());
      this.addCommand(new LoadCommand());
      this.addCommand(new PingCommand());
      this.addCommand(new PrefixCommand());
      this.addCommand(new RejoinCommand());
      this.addCommand(new ReloadCommand());
      this.addCommand(new SaveCommand());
      this.addCommand(new TpCommand());
      this.addCommand(new TCommand());
      this.addCommand(new ToggleCommand());
      this.addCommand(new TradeCommand());
      this.addCommand(new WatermarkCommand());
      this.addCommand(new PeekCommand());
      this.addCommand(new GcCommand());
   }

   public static void method1538(String var0) {
      mc.execute(() -> {
         if (!ClientModule.isClientUnavailable()) {
            if (ClientSettingModule.INSTANCE.style.getValue() == ClientSettingModule.Style.Earth) {
               mc.inGameHud.getChatHud().addMessage(Text.of(var0));
            } else if (ClientSettingModule.INSTANCE.style.getValue() == ClientSettingModule.Style.Moon) {
               ChatHud chathud = mc.inGameHud.getChatHud();
               String s4 = ClientSettingModule.INSTANCE.notification.getValue();
               String s1 = var0;
               String s = s4;
               chathud.addMessage(Text.of("§f[§b" + s + "§f] " + s1));
            } else {
               Interface063 interface063 = (Interface063)mc.inGameHud.getChatHud();
               String s5 = ClientSettingModule.INSTANCE.notification.getValue();
               String s3 = var0;
               String s2 = s5;
               interface063.frogClient$addMessage(Text.of(s2 + "§f " + s3));
            }
         }
      });
   }

   public static void method1539(String var0, int var1) {
      mc.execute(() -> {
         if (!ClientModule.isClientUnavailable()) {
            if (ClientSettingModule.INSTANCE.style.getValue() == ClientSettingModule.Style.Earth) {
               ((Interface063)mc.inGameHud.getChatHud()).frogClient$addMessage(Text.of(var0), var1);
            } else if (ClientSettingModule.INSTANCE.style.getValue() == ClientSettingModule.Style.Moon) {
               Interface063 interface063 = (Interface063)mc.inGameHud.getChatHud();
               String s4 = ClientSettingModule.INSTANCE.notification.getValue();
               String s1 = var0;
               String s = s4;
               interface063.frogClient$addMessage(Text.of("§f[§b" + s + "§f] " + s1), var1);
            } else {
               Interface063 interface0631 = (Interface063)mc.inGameHud.getChatHud();
               String s5 = ClientSettingModule.INSTANCE.notification.getValue();
               String s3 = var0;
               String s2 = s5;
               interface0631.frogClient$addMessage(Text.of(s2 + "§f " + s3), var1);
            }
         }
      });
   }

   public static void method1540(String var0, int var1) {
      mc.execute(() -> {
         if (!ClientModule.isClientUnavailable()) {
            Interface063 interface063 = (Interface063)mc.inGameHud.getChatHud();
            String s = var0;
            interface063.frogClient$addMessageOutSync(Text.of("§f" + s), var1);
         }
      });
   }

   private void addCommand(ClientCommand var1) {
      this.hynhN5.put(var1.getName(), var1);
   }

   public ClientCommand getCommand(String var1) {
      return this.hynhN5.get(var1);
   }

   public HashMap<String, ClientCommand> method1541() {
      return this.hynhN5;
   }

   public void method1542(String[] var1) {
      ClientCommand clientcommand = this.hynhN5.get(var1[0].substring(Frog.getPrefix().length()).toLowerCase());
      if (clientcommand == null) {
         method1538("§4Invalid Command!");
      } else {
         String[] astring = new String[var1.length - 1];
         System.arraycopy(var1, 1, astring, 0, var1.length - 1);
         if (astring.length == 1 && astring[0].equals("help")) {
            clientcommand.IJOI2();
            return;
         }

         clientcommand.execute(astring);
      }
   }
}
