package dev.asahikawa.recovered;

import dev.asahikawa.Frog;
import java.util.List;
import java.util.Objects;

public abstract class ClientCommand implements ClientAccess {
   protected final String name;
   protected final String usage;

   public ClientCommand(String var1, String var2) {
      this.name = Objects.requireNonNull(var1);
      this.usage = Objects.requireNonNull(var2);
   }

   public String getName() {
      return this.name;
   }

   public String getUsage() {
      return this.usage;
   }

   public abstract void execute(String[] var1);

   public abstract String[] suggest(int var1, List<String> var2);

   public void IJOI2() {
      String s3 = Frog.getPrefix();
      String s2 = this.getUsage();
      String s1 = this.getName();
      String s = s3;
      this.method962("§4Parameter error §r" + s + s1 + " §7" + s2);
   }

   public void method962(String var1) {
      CommandManager.method1538(var1);
   }
}
