package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.NumberSetting;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

public class HoverSoundModule extends ClientModule {
   public static HoverSoundModule INSTANCE;
   public static final SoundEvent pZG5U4l2 = method1315("mio");
   public static final SoundEvent hVL37u = method1315("mio2");
   public static final SoundEvent Qh7Vr = method1315("mio3");
   public final EnumSetting<HoverSoundModule.Tone> sound = this.register(new EnumSetting<>("Sound", HoverSoundModule.Tone.Mio));
   private final NumberSetting pitch = this.register(new NumberSetting("Pitch", 1.0, 0.5, 2.0, 0.1));
   private final NumberSetting volume = this.register(new NumberSetting("Volume", 0.25, 0.0, 1.0, 0.05));
   public final BooleanSetting expandSound = this.register(new BooleanSetting("ExpandSound", true));
   public final EnumSetting<HoverSoundModule.Tone> expandTone = this.register(new EnumSetting<>("ExpandTone", HoverSoundModule.Tone.Mio2));
   private final NumberSetting expandPitch = this.register(new NumberSetting("ExpandPitch", 1.0, 0.5, 2.0, 0.1));
   private final NumberSetting expandVolume = this.register(new NumberSetting("ExpandVolume", 0.3, 0.0, 1.0, 0.05));
   public final BooleanSetting toggleSound = this.register(new BooleanSetting("ToggleSound", true));
   public final EnumSetting<HoverSoundModule.Tone> toggleTone = this.register(new EnumSetting<>("ToggleTone", HoverSoundModule.Tone.Mio3));
   private final NumberSetting togglePitch = this.register(new NumberSetting("TogglePitch", 1.0, 0.5, 2.0, 0.1));
   private final NumberSetting toggleVolume = this.register(new NumberSetting("ToggleVolume", 0.3, 0.0, 1.0, 0.05));

   public HoverSoundModule() {
      super("HoverSound", ClientModule.Category.Client);
      this.setLocalizedName("界面音效");
      INSTANCE = this;
   }

   public static void sqiVJHQ7n() {
      HoverSoundModule hoversoundmodule = INSTANCE;
      if (hoversoundmodule != null && hoversoundmodule.isEnabled()) {
         hoversoundmodule.method1316(hoversoundmodule.sound.getValue(), hoversoundmodule.pitch, hoversoundmodule.volume);
      }
   }

   public static boolean method1314() {
      HoverSoundModule hoversoundmodule = INSTANCE;
      if (hoversoundmodule != null && hoversoundmodule.isEnabled() && hoversoundmodule.expandSound.getValue()) {
         hoversoundmodule.method1316(hoversoundmodule.expandTone.getValue(), hoversoundmodule.expandPitch, hoversoundmodule.expandVolume);
         return true;
      } else {
         return false;
      }
   }

   private static SoundEvent method1315(String var0) {
      Identifier identifier = Identifier.of("frog", var0);
      return (SoundEvent)Registry.register(Registries.SOUND_EVENT, identifier, SoundEvent.of(identifier));
   }

   public static boolean JXTh() {
      HoverSoundModule hoversoundmodule = INSTANCE;
      if (hoversoundmodule != null && hoversoundmodule.isEnabled() && hoversoundmodule.toggleSound.getValue()) {
         hoversoundmodule.method1316(hoversoundmodule.toggleTone.getValue(), hoversoundmodule.togglePitch, hoversoundmodule.toggleVolume);
         return true;
      } else {
         return false;
      }
   }

   private void method1316(HoverSoundModule.Tone var1, NumberSetting var2, NumberSetting var3) {
      if (mc.getSoundManager() != null && var1 != null) {
         float f = var3.getFloat();
         if (!(f <= 0.0F)) {
            mc.getSoundManager().play(PositionedSoundInstance.master(var1.event(), var2.getFloat(), f));
         }
      }
   }

   public enum Tone {
      Mio(HoverSoundModule.pZG5U4l2),
      Mio2(HoverSoundModule.hVL37u),
      Mio3(HoverSoundModule.Qh7Vr),
      Click(SoundEvents.UI_BUTTON_CLICK),
      Wood(SoundEvents.BLOCK_WOODEN_BUTTON_CLICK_ON),
      Stone(SoundEvents.BLOCK_STONE_BUTTON_CLICK_ON),
      Lever(SoundEvents.BLOCK_LEVER_CLICK),
      Tripwire(SoundEvents.BLOCK_TRIPWIRE_CLICK_ON),
      Chest(SoundEvents.BLOCK_CHEST_OPEN),
      Pickup(SoundEvents.ENTITY_ITEM_PICKUP),
      Xp(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP),
      LevelUp(SoundEvents.ENTITY_PLAYER_LEVELUP),
      Page(SoundEvents.ITEM_BOOK_PAGE_TURN),
      Toast(SoundEvents.UI_TOAST_IN),
      Note(SoundEvents.BLOCK_NOTE_BLOCK_HAT),
      Bell(SoundEvents.BLOCK_NOTE_BLOCK_BELL),
      Pling(SoundEvents.BLOCK_NOTE_BLOCK_PLING),
      Chime(SoundEvents.BLOCK_NOTE_BLOCK_CHIME),
      Bass(SoundEvents.BLOCK_NOTE_BLOCK_BASS),
      Snare(SoundEvents.BLOCK_NOTE_BLOCK_SNARE),
      Bit(SoundEvents.BLOCK_NOTE_BLOCK_BIT),
      Amethyst(SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME),
      Resonate(SoundEvents.BLOCK_AMETHYST_BLOCK_RESONATE);

      private final SoundEvent field_009i6G;

      Tone(RegistryEntry<SoundEvent> var3) {
         this.field_009i6G = (SoundEvent)var3.value();
      }

      Tone(SoundEvent var3) {
         this.field_009i6G = var3;
      }

      public SoundEvent event() {
         return this.field_009i6G;
      }
   }
}
