package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientEvent;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.other.AddParticleEvent;
import dev.asahikawa.recovered.other.Event022;
import dev.asahikawa.recovered.other.Event034;
import net.minecraft.client.particle.CampfireSmokeParticle;
import net.minecraft.client.particle.ElderGuardianAppearanceParticle;
import net.minecraft.client.particle.ExplosionLargeParticle;
import net.minecraft.client.particle.SpellParticle;
import net.minecraft.client.particle.FireworksSparkParticle.FireworkParticle;
import net.minecraft.client.particle.FireworksSparkParticle.Flash;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.thrown.EggEntity;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.entity.projectile.thrown.PotionEntity;
import net.minecraft.network.packet.s2c.play.TitleS2CPacket;

public class NoRenderModule extends ClientModule {
   public static NoRenderModule INSTANCE;
   public final BooleanSetting n2DItem = this.register(new BooleanSetting("2DItem", false).method1830());
   public final BooleanSetting castShadow = this.register(new BooleanSetting("CastShadow", true, this.n2DItem::Fuhpk));
   public final BooleanSetting renderSidesOfItems = this.register(new BooleanSetting("RenderSidesOfItems", false, this.n2DItem::Fuhpk));
   public final BooleanSetting potionsIcon = this.register(new BooleanSetting("PotionsIcon", false));
   public final BooleanSetting weather = this.register(new BooleanSetting("Weather", true));
   public final BooleanSetting invisible = this.register(new BooleanSetting("Invisible", false));
   public final BooleanSetting lightsUpdate = this.register(new BooleanSetting("LightsUpdate", false));
   public final BooleanSetting potions = this.register(new BooleanSetting("Potions", true));
   public final BooleanSetting xP = this.register(new BooleanSetting("XP", true));
   public final BooleanSetting arrows = this.register(new BooleanSetting("Arrows", false));
   public final BooleanSetting eggs = this.register(new BooleanSetting("Eggs", false));
   public final BooleanSetting items = this.register(new BooleanSetting("Items", false));
   public final BooleanSetting armorParts = this.register(new BooleanSetting("ArmorParts", false));
   public final BooleanSetting armorTrim = this.register(new BooleanSetting("ArmorTrim", false));
   public final BooleanSetting armorGlint = this.register(new BooleanSetting("ArmorGlint", false));
   public final BooleanSetting hurtCam = this.register(new BooleanSetting("HurtCam", true));
   public final BooleanSetting fireOverlay = this.register(new BooleanSetting("FireOverlay", true));
   public final BooleanSetting waterOverlay = this.register(new BooleanSetting("WaterOverlay", true));
   public final BooleanSetting blockOverlay = this.register(new BooleanSetting("BlockOverlay", true));
   public final BooleanSetting portal = this.register(new BooleanSetting("Portal", true));
   public final BooleanSetting totem = this.register(new BooleanSetting("Totem", true));
   public final BooleanSetting nausea = this.register(new BooleanSetting("Nausea", true));
   public final BooleanSetting blindness = this.register(new BooleanSetting("Blindness", true));
   public final BooleanSetting fog = this.register(new BooleanSetting("Fog", false));
   public final BooleanSetting darkness = this.register(new BooleanSetting("Darkness", true));
   public final BooleanSetting entityFire = this.register(new BooleanSetting("EntityFire", true));
   public final BooleanSetting title = this.register(new BooleanSetting("Title", false));
   public final BooleanSetting playerCollision = this.register(new BooleanSetting("PlayerCollision", true));
   public final BooleanSetting effect = this.register(new BooleanSetting("Effect", true));
   public final BooleanSetting guardian = this.register(new BooleanSetting("Guardian", false));
   public final BooleanSetting explosions = this.register(new BooleanSetting("Explosions", true));
   public final BooleanSetting campFire = this.register(new BooleanSetting("CampFire", false));
   public final BooleanSetting fireworks = this.register(new BooleanSetting("Fireworks", false));
   public final BooleanSetting guiToast = this.register(new BooleanSetting("GuiToast", false));

   public NoRenderModule() {
      super("NoRender", "Disables all overlays and potion effects.", ClientModule.Category.Render);
      this.setLocalizedName("禁用渲染");
      INSTANCE = this;
   }

   @EventHandler
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      if (var1.getPacket() instanceof TitleS2CPacket && this.title.getValue()) {
         var1.setCancelled(true);
      }
   }

   @EventHandler
   public void method1405(Event034 var1) {
      this.method1407(var1.method508(), var1);
   }

   @EventHandler
   public void method1406(Event022 var1) {
      this.method1407(var1.method508(), var1);
   }

   private void method1407(Entity var1, ClientEvent var2) {
      if (var1 instanceof PotionEntity && this.potions.getValue()) {
         var2.cancel();
      } else if (var1 instanceof ExperienceBottleEntity && this.xP.getValue()) {
         var2.cancel();
      } else if (var1 instanceof ArrowEntity && this.arrows.getValue()) {
         var2.cancel();
      } else if (var1 instanceof EggEntity && this.eggs.getValue()) {
         var2.cancel();
      } else if (var1 instanceof ItemEntity && this.items.getValue()) {
         var2.cancel();
      }
   }

   @EventHandler
   public void onAddParticle(AddParticleEvent var1) {
      if (this.guardian.getValue() && var1.field_36JW instanceof ElderGuardianAppearanceParticle) {
         var1.cancel();
      } else if (this.explosions.getValue() && var1.field_36JW instanceof ExplosionLargeParticle) {
         var1.cancel();
      } else if (this.campFire.getValue() && var1.field_36JW instanceof CampfireSmokeParticle) {
         var1.cancel();
      } else if (!this.fireworks.getValue() || !(var1.field_36JW instanceof FireworkParticle) && !(var1.field_36JW instanceof Flash)) {
         if (this.effect.getValue() && var1.field_36JW instanceof SpellParticle) {
            var1.cancel();
         }
      } else {
         var1.cancel();
      }
   }
}
