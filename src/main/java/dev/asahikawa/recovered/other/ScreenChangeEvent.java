package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;
import net.minecraft.client.gui.screen.Screen;

public class ScreenChangeEvent extends ClientEvent {
   private static final ScreenChangeEvent INSTANCE = new ScreenChangeEvent();
   public Screen DMVui1;

   private ScreenChangeEvent() {
   }

   public static ScreenChangeEvent method1685(Screen var0) {
      INSTANCE.DMVui1 = var0;
      INSTANCE.setCancelled(false);
      return INSTANCE;
   }
}
