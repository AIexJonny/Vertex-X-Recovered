package dev.asahikawa.recovered.module;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type072;
import java.awt.Color;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.passive.WanderingTraderEntity;
import net.minecraft.entity.player.PlayerEntity;

public class ChamsModule extends ClientModule {
   public static ChamsModule INSTANCE;
   public final BooleanSetting crystal = this.register(new BooleanSetting("Crystal", true).method1830());
   public final BooleanSetting custom = this.register(new BooleanSetting("Custom", false, this.crystal::Fuhpk).method1830());
   public final BooleanSetting depth = this.register(new BooleanSetting("Depth", false, () -> {
      boolean flag;
      if (this.crystal.Fuhpk() && this.custom.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting chamsTexture = this.register(new BooleanSetting("ChamsTexture", true, () -> {
      boolean flag;
      if (this.crystal.Fuhpk() && this.custom.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final ColorSetting fill = this.register(new ColorSetting("Fill", new Color(255, 255, 255, 100), () -> {
      boolean flag;
      if (this.crystal.Fuhpk() && this.custom.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method207(false));
   public final ColorSetting line = this.register(new ColorSetting("Line", new Color(255, 255, 255, 100), () -> {
      boolean flag;
      if (this.crystal.Fuhpk() && this.custom.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method207(false));
   public final ColorSetting core = this.register(new ColorSetting("Core", new Color(255, 255, 255, 255), this.crystal::Fuhpk).method207(true));
   public final ColorSetting outerFrame = this.register(new ColorSetting("OuterFrame", new Color(255, 255, 255, 255), this.crystal::Fuhpk).method207(true));
   public final ColorSetting innerFrame = this.register(new ColorSetting("InnerFrame", new Color(255, 255, 255, 255), this.crystal::Fuhpk).method207(true));
   public final BooleanSetting glint = this.register(new BooleanSetting("Glint", true, this.crystal::Fuhpk));
   public final BooleanSetting texture = this.register(new BooleanSetting("Texture", true, this.crystal::Fuhpk));
   public final BooleanSetting spinSync = this.register(new BooleanSetting("SpinSync", false, this.crystal::Fuhpk));
   public final NumberSetting scale = this.register(new NumberSetting("Scale", 1.0, 0.0, 3.0, 0.01, this.crystal::Fuhpk));
   public final NumberSetting spinSpeed = this.register(new NumberSetting("SpinSpeed", 1.0, 0.0, 3.0, 0.01, this.crystal::Fuhpk));
   public final NumberSetting bounceHeight = this.register(new NumberSetting("BounceHeight", 1.0, 0.0, 3.0, 0.01, this.crystal::Fuhpk));
   public final NumberSetting bounceSpeed = this.register(new NumberSetting("BounceSpeed", 1.0, 0.0, 3.0, 0.01, this.crystal::Fuhpk));
   public final NumberSetting yOffset = this.register(new NumberSetting("YOffset", 0.0, -1.0, 1.0, 0.01, this.crystal::Fuhpk));
   public final BooleanSetting throughWall = this.register(new BooleanSetting("ThroughWall", false).method1830());
   private final BooleanSetting crystals = this.register(new BooleanSetting("Crystals", true, this.throughWall::Fuhpk));
   private final BooleanSetting players = this.register(new BooleanSetting("Players", true, this.throughWall::Fuhpk));
   private final BooleanSetting mobs = this.register(new BooleanSetting("Mobs", true, this.throughWall::Fuhpk));
   private final BooleanSetting animals = this.register(new BooleanSetting("Animals", true, this.throughWall::Fuhpk));
   private final BooleanSetting villagers = this.register(new BooleanSetting("Villagers", true, this.throughWall::Fuhpk));
   private final BooleanSetting slimes = this.register(new BooleanSetting("Slimes", true, this.throughWall::Fuhpk));
   public final ColorSetting hand = this.register(new ColorSetting("Hand", -1).method207(true));
   public int IXHTl2yW;

   public ChamsModule() {
      super("Chams", ClientModule.Category.Render);
      this.setLocalizedName("模型上色");
      INSTANCE = this;
   }

   public boolean method948() {
      boolean flag;
      if (this.isEnabled() && this.crystal.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   @EventHandler
   public void method17(Type014 var1) {
      this.IXHTl2yW++;
   }

   @EventHandler(priority = Integer.MIN_VALUE)
   public void method77(Type072 var1) {
      if (this.hand.g55D5fC) {
         Color color = this.hand.getValue();
         RenderSystem.setShaderColor(color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F, color.getAlpha() / 255.0F);
      }
   }

   public boolean method949(Entity var1) {
      if (var1 instanceof EndCrystalEntity) {
         return this.crystals.getValue();
      } else if (var1 instanceof SlimeEntity) {
         return this.slimes.getValue();
      } else if (var1 instanceof PlayerEntity) {
         return this.players.getValue();
      } else if (var1 instanceof VillagerEntity || var1 instanceof WanderingTraderEntity) {
         return this.villagers.getValue();
      } else if (var1 instanceof AnimalEntity) {
         return this.animals.getValue();
      } else {
         return var1 instanceof MobEntity ? this.mobs.getValue() : false;
      }
   }
}
