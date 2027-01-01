package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientEvent;
import net.minecraft.client.sound.SoundInstance;

public class PlaySoundEvent extends ClientEvent {
   private static final PlaySoundEvent INSTANCE = new PlaySoundEvent();
   public SoundInstance X535E1DMd;

   public static PlaySoundEvent method339(SoundInstance var0) {
      INSTANCE.setCancelled(false);
      INSTANCE.X535E1DMd = var0;
      return INSTANCE;
   }
}
