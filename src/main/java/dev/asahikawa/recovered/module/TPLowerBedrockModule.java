package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;

public class TPLowerBedrockModule extends ClientModule {
   public TPLowerBedrockModule() {
      super("TPLowerBedrock", "Teleports you to lower bedrock", ClientModule.Category.Movement);
      this.setLocalizedName("TP基岩下层");
   }

   @Override
   public void onEnable() {
      if (isClientUnavailable()) {
         this.disable();
      } else {
         mc.getNetworkHandler().sendChatMessage(";tp ~ -70 ~");
         this.disable();
      }
   }
}
