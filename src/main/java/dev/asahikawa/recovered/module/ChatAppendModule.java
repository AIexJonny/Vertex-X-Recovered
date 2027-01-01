package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.StringSetting;
import dev.asahikawa.recovered.other.Event045;

public class ChatAppendModule extends ClientModule {
   public static ChatAppendModule INSTANCE;
   private final StringSetting text = this.register(new StringSetting("Text", "Frog"));

   public ChatAppendModule() {
      super("ChatAppend", ClientModule.Category.Misc);
      this.setLocalizedName("消息后缀");
      INSTANCE = this;
   }

   @EventHandler
   public void method852(Event045 var1) {
      if (!isClientUnavailable() && !var1.isCancelled() && !AutoReconnectModule.W7V2V99CU) {
         String s = var1.fuZKsZ;
         if (!s.startsWith("/") && !s.startsWith("!") && !s.startsWith("$") && !s.startsWith("#") && !s.endsWith(this.text.getValue())) {
            String s1 = this.text.getValue();
            String s4 = s;
            String s3 = s1;
            String s2 = s4;
            var1.fuZKsZ = s2 + " " + s3;
         }
      }
   }
}
