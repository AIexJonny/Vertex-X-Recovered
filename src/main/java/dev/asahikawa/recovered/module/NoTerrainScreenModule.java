package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.other.ClientTickEvent;
import net.minecraft.client.gui.screen.DownloadingTerrainScreen;
import net.minecraft.client.gui.screen.ProgressScreen;

public class NoTerrainScreenModule extends ClientModule {
   public NoTerrainScreenModule() {
      super("NoTerrainScreen", ClientModule.Category.Misc);
      this.setLocalizedName("没有加载界面");
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!isClientUnavailable()) {
         if (mc.currentScreen instanceof DownloadingTerrainScreen || mc.currentScreen instanceof ProgressScreen) {
            mc.currentScreen = null;
         }
      }
   }
}
