package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.other.PlaySoundEvent;
import java.util.ArrayList;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;

public class NoSoundModule extends ClientModule {
   static final ArrayList<SoundEvent> field_6gR1P = new ArrayList<>();
   public static NoSoundModule INSTANCE;
   private final BooleanSetting armorEquip = this.register(new BooleanSetting("ArmorEquip", true));
   private final BooleanSetting explode = this.register(new BooleanSetting("Explode", true));
   private final BooleanSetting attack = this.register(new BooleanSetting("Attack", true));
   private final BooleanSetting teleport = this.register(new BooleanSetting("Teleport", true));
   private final BooleanSetting throwSetting = this.register(new BooleanSetting("Throw", true));
   private final BooleanSetting potion = this.register(new BooleanSetting("Potion", true));
   private final BooleanSetting elytra = this.register(new BooleanSetting("Elytra", true));

   public NoSoundModule() {
      super("NoSound", ClientModule.Category.Misc);
      this.setLocalizedName("去除声音");
      INSTANCE = this;
   }

   @EventHandler
   public void onPlaySound(PlaySoundEvent var1) {
      if (this.armorEquip.getValue()) {
         for (SoundEvent soundevent : field_6gR1P) {
            if (var1.X535E1DMd.getId() == soundevent.getId()) {
               var1.cancel();
               return;
            }
         }
      }

      if (!this.explode.getValue()
         || var1.X535E1DMd.getId() != ((SoundEvent)SoundEvents.ENTITY_GENERIC_EXPLODE.value()).getId()
            && var1.X535E1DMd.getId() != SoundEvents.ENTITY_DRAGON_FIREBALL_EXPLODE.getId()) {
         if (this.attack.getValue()
            && (
               var1.X535E1DMd.getId() == SoundEvents.ENTITY_PLAYER_ATTACK_WEAK.getId()
                  || var1.X535E1DMd.getId() == SoundEvents.ENTITY_PLAYER_ATTACK_KNOCKBACK.getId()
                  || var1.X535E1DMd.getId() == SoundEvents.ENTITY_PLAYER_ATTACK_STRONG.getId()
            )) {
            var1.cancel();
         }

         if (this.teleport.getValue() && var1.X535E1DMd.getId() == SoundEvents.ENTITY_PLAYER_TELEPORT.getId()) {
            var1.cancel();
         }

         if (this.potion.getValue() && var1.X535E1DMd.getId() == SoundEvents.ENTITY_SPLASH_POTION_BREAK.getId()) {
            var1.cancel();
         }

         if (this.elytra.getValue() && var1.X535E1DMd.getId() == SoundEvents.ITEM_ELYTRA_FLYING.getId()) {
            var1.cancel();
         }

         if (this.throwSetting.getValue()
            && (
               var1.X535E1DMd.getId() == SoundEvents.ENTITY_ENDER_PEARL_THROW.getId()
                  || var1.X535E1DMd.getId() == SoundEvents.ENTITY_EGG_THROW.getId()
                  || var1.X535E1DMd.getId() == SoundEvents.ENTITY_EXPERIENCE_BOTTLE_THROW.getId()
                  || var1.X535E1DMd.getId() == SoundEvents.ENTITY_SNOWBALL_THROW.getId()
                  || var1.X535E1DMd.getId() == SoundEvents.ENTITY_SPLASH_POTION_THROW.getId()
            )) {
            var1.cancel();
         }
      } else {
         var1.cancel();
      }
   }

   static {
      field_6gR1P.add((SoundEvent)SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE.value());
      field_6gR1P.add((SoundEvent)SoundEvents.ITEM_ARMOR_EQUIP_TURTLE.value());
      field_6gR1P.add((SoundEvent)SoundEvents.ITEM_ARMOR_EQUIP_CHAIN.value());
      field_6gR1P.add((SoundEvent)SoundEvents.ITEM_ARMOR_EQUIP_ELYTRA.value());
      field_6gR1P.add((SoundEvent)SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND.value());
      field_6gR1P.add((SoundEvent)SoundEvents.ITEM_ARMOR_EQUIP_GOLD.value());
      field_6gR1P.add((SoundEvent)SoundEvents.ITEM_ARMOR_EQUIP_IRON.value());
      field_6gR1P.add((SoundEvent)SoundEvents.ITEM_ARMOR_EQUIP_LEATHER.value());
      field_6gR1P.add((SoundEvent)SoundEvents.ITEM_ARMOR_EQUIP_GENERIC.value());
   }
}
