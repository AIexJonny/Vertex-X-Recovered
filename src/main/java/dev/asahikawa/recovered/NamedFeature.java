package dev.asahikawa.recovered;

public class NamedFeature implements ClientAccess {
   private final String name;

   public NamedFeature(String var1) {
      this.name = var1;
   }

   public String getName() {
      return this.name;
   }
}
