package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.StringSetting;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type069;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;
import net.minecraft.entity.player.PlayerEntity;

public class POPEZModule extends ClientModule {
   public static POPEZModule INSTANCE;
   private final NumberSetting randomChars = this.register(new NumberSetting("RandomChars", 3.0, 0.0, 20.0, 1.0));
   public final BooleanSetting slowSend = this.register(new BooleanSetting("SlowSend", false));
   public final NumberSetting slowSendDelay = this.register(new NumberSetting("SlowSendDelay", 3.2, 3.0, 10.0, 0.1).suffix("s"));
   public final BooleanSetting enableCustomMsg = this.register(new BooleanSetting("EnableCustomMsg", true));
   public final StringSetting customMsgFormat = this.register(new StringSetting("CustomMsgFormat", "{player}爆了{count}个图腾"));
   private final Random field_0868A3gZN = new Random();
   private final Stopwatch wYcHO = new Stopwatch();
   private static final String i6p8 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
   private final Map<Integer, Integer> lk4AMg0Ml = new HashMap<>();

   public POPEZModule() {
      super("POPEZ", ClientModule.Category.Misc);
      this.setLocalizedName("爆图腾检测");
      INSTANCE = this;
   }

   @EventHandler
   public void method1301(Type069 var1) {
      PlayerEntity playerentity = var1.method1282();
      if (playerentity != null && !playerentity.equals(mc.player) && !Frog.FRIEND.method1585(playerentity)) {
         int i = 1;
         String s = playerentity.getGameProfile().getName();
         if (Frog.POP.L4g5q.containsKey(s)) {
            i = Frog.POP.L4g5q.get(s);
         }

         if (this.slowSend.getValue()) {
            this.lk4AMg0Ml.put(playerentity.getId(), i);
         } else {
            String s1 = this.method1545(playerentity, i);
            this.method962(s1);
         }
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (this.slowSend.getValue() && !this.lk4AMg0Ml.isEmpty() && this.wYcHO.passedSeconds(this.slowSendDelay.getValue())) {
         this.wYcHO.reset();
         Entry entry = this.lk4AMg0Ml.entrySet().iterator().next();
         int i = (Integer)entry.getKey();
         int j = (Integer)entry.getValue();
         PlayerEntity playerentity = null;

         for (PlayerEntity playerentity1 : mc.world.getPlayers()) {
            if (playerentity1.getId() == i) {
               playerentity = playerentity1;
               break;
            }
         }

         if (playerentity != null) {
            String s = this.method1545(playerentity, j);
            this.method962(s);
         }

         this.lk4AMg0Ml.remove(i);
      }
   }

   private String method1545(PlayerEntity var1, int var2) {
      if (this.enableCustomMsg.getValue()) {
         String s = this.customMsgFormat.getValue();
         return s.replace("{player}", var1.getGameProfile().getName()).replace("{count}", String.valueOf(var2));
      }

      String s7 = var1.getGameProfile().getName();
      String s5;
      int l;
      String s6;
      if (var2 == 1) {
         int j = var2;
         String s3 = s7;
         s6 = "";
         l = j;
         s5 = s3;
      } else {
         int k = var2;
         String s4 = s7;
         s6 = "s";
         l = k;
         s5 = s4;
      }

      String s2 = s6;
      int i = l;
      String s1 = s5;
      return s1 + " has popped " + i + " totem" + s2 + ".";
   }

   private void method962(String var1) {
      if (mc.player != null && mc.player.networkHandler != null) {
         String s = this.method204(this.randomChars.getInt());
         if (!s.isEmpty()) {
            String s2 = s;
            String s1 = var1;
            var1 = s1 + " " + s2;
         }

         mc.player.networkHandler.sendChatMessage(var1);
      }
   }

   private String method204(int var1) {
      if (var1 <= 0) {
         return "";
      }

      StringBuilder stringbuilder = new StringBuilder(var1);

      for (int i = 0; i < var1; i++) {
         int j = this.field_0868A3gZN.nextInt("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".length());
         stringbuilder.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".charAt(j));
      }

      return stringbuilder.toString();
   }

   @Override
   public void onDisable() {
      this.lk4AMg0Ml.clear();
   }
}
