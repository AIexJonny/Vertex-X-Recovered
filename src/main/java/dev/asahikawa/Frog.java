package dev.asahikawa;

import dev.asahikawa.recovered.AuroraFrames;
import dev.asahikawa.recovered.AuthChecks;
import dev.asahikawa.recovered.AuthConfig;
import dev.asahikawa.recovered.BlurManager;
import dev.asahikawa.recovered.BreakManager;
import dev.asahikawa.recovered.CleanerManager;
import dev.asahikawa.recovered.CommandManager;
import dev.asahikawa.recovered.ConfigManager;
import dev.asahikawa.recovered.EventBus;
import dev.asahikawa.recovered.FpsManager;
import dev.asahikawa.recovered.FriendManager;
import dev.asahikawa.recovered.HoleManager;
import dev.asahikawa.recovered.ModuleManager;
import dev.asahikawa.recovered.PlayerManager;
import dev.asahikawa.recovered.PopManager;
import dev.asahikawa.recovered.RegistrationChecks;
import dev.asahikawa.recovered.ReleaseChecks;
import dev.asahikawa.recovered.RotationManager;
import dev.asahikawa.recovered.ServerManager;
import dev.asahikawa.recovered.ShaderManager;
import dev.asahikawa.recovered.ThreadManager;
import dev.asahikawa.recovered.TimerManager;
import dev.asahikawa.recovered.TradeManager;
import dev.asahikawa.recovered.XrayManager;
import dev.asahikawa.recovered.module.ClientSettingModule;
import dev.asahikawa.recovered.other.ClientLoadedEvent;
import java.io.File;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.api.ModInitializer;
import net.minecraft.client.MinecraftClient;

public class Frog implements ModInitializer {
   public static final String NAME = "Vertex-X";
   public static final String VERSION = "0.0.1";
   public static final String CONFIG_DIR = "Vertex-fabric";
   public static final EventBus EVENT_BUS = new EventBus();
   public static HoleManager HOLE;
   public static PlayerManager PLAYER;
   public static TradeManager TRADE;
   public static CleanerManager CLEANER;
   public static XrayManager XRAY;
   public static ModuleManager MODULE;
   public static CommandManager COMMAND;
   public static ConfigManager CONFIG;
   public static RotationManager ROTATION;
   public static BreakManager BREAK;
   public static PopManager POP;
   public static FriendManager FRIEND;
   public static TimerManager TIMER;
   public static ShaderManager SHADER;
   public static BlurManager BLUR;
   public static FpsManager FPS;
   public static ServerManager SERVER;
   public static ThreadManager THREAD;
   public static boolean loaded = false;
   public static long initTime;
   public static String token;
   public static String username;
   public static String userId;
   public static Map<String, String> username2ign = new HashMap<>();
   public static Map<String, String> ign2username = new HashMap<>();

   public static String getPrefix() {
      return ClientSettingModule.INSTANCE.prefix.getValue();
   }

   public static void save() {
      CONFIG.save();
      CLEANER.save();
      FRIEND.save();
      XRAY.save();
      TRADE.save();
      System.out.println("[Apex] Saved");
   }

   private void register() {
      EVENT_BUS.registerLambdaFactory((var0, var1) -> (Lookup)var0.invoke(null, var1, MethodHandles.lookup()));
      Runtime.getRuntime().addShutdownHook(new Thread(() -> {
         if (loaded) {
            save();
         }
      }));
   }

   public void onInitialize() {
      if (!ReleaseChecks.method1847()) {
         ReleaseChecks.lTCAr(6);
      }

      if (AuthChecks.method1848()) {
         throw new IllegalStateException("Client startup rejected");
      }

      AuthConfig.method1180();
      if (!AuthChecks.method1849()) {
         AuthChecks.lTCAr(7);
      }

      ReleaseChecks.method1850();
      if (!RegistrationChecks.method1851()) {
         AuthChecks.lTCAr(8);
      }

      String s9 = token;
      String s1 = RegistrationChecks.method1852();
      String s = s9;
      ConfigManager.gZ0H046R = s + s1;
      this.register();
      MODULE = new ModuleManager();
      CONFIG = new ConfigManager();
      HOLE = new HoleManager();
      COMMAND = new CommandManager();
      FRIEND = new FriendManager();
      XRAY = new XrayManager();
      CLEANER = new CleanerManager();
      TRADE = new TradeManager();
      ROTATION = new RotationManager();
      BREAK = new BreakManager();
      PLAYER = new PlayerManager();
      POP = new PopManager();
      TIMER = new TimerManager();
      SHADER = new ShaderManager();
      AuroraFrames.HS084();
      BLUR = new BlurManager();
      FPS = new FpsManager();
      SERVER = new ServerManager();
      CONFIG.readConfig();
      THREAD = new ThreadManager();
      initTime = System.currentTimeMillis();
      loaded = true;
      EVENT_BUS.post(new ClientLoadedEvent());
      String s10 = MinecraftClient.getInstance().runDirectory.getPath();
      String s5 = File.separator;
      String s4 = File.separator;
      String s3 = File.separator;
      String s2 = s10;
      File file1 = new File(s2 + s3 + "Vertex-fabric" + s4 + "presets" + s5 + "all");
      if (!file1.exists()) {
         file1.mkdirs();
      }

      s10 = MinecraftClient.getInstance().runDirectory.getPath();
      String s8 = File.separator;
      String s7 = File.separator;
      String s6 = s10;
      File file2 = new File(s6 + s7 + "Vertex-fabric" + s8 + "autoez");
      if (!file2.exists()) {
         file2.mkdirs();
      }
   }
}
