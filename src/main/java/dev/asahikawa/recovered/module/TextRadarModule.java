package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.FontManager;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Comparator;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Formatting;

public class TextRadarModule extends ClientModule {
   public static TextRadarModule INSTANCE;
   private final DecimalFormat field_5xznr3n9 = new DecimalFormat("0.0");
   private final BooleanSetting font = this.register(new BooleanSetting("Font", true));
   private final BooleanSetting shadow = this.register(new BooleanSetting("Shadow", true));
   private final NumberSetting x = this.register(new NumberSetting("X", 0, 0, 1500));
   private final NumberSetting y = this.register(new NumberSetting("Y", 100, 0, 1000));
   private final ColorSetting color = this.register(new ColorSetting("Color", new Color(255, 255, 255)));
   private final ColorSetting friend = this.register(new ColorSetting("Friend").method207(true));
   private final BooleanSetting doubleSetting = this.register(new BooleanSetting("Double", false));
   private final BooleanSetting health = this.register(new BooleanSetting("Health", true));
   private final BooleanSetting pops = this.register(new BooleanSetting("Pops", true));
   public final BooleanSetting red = this.register(new BooleanSetting("Red", false));
   private final BooleanSetting distance = this.register(new BooleanSetting("Distance", true));
   private final BooleanSetting effects = this.register(new BooleanSetting("Effects", true));

   public TextRadarModule() {
      super("TextRadar", ClientModule.Category.Client);
      this.setLocalizedName("文字雷达");
      INSTANCE = this;
   }

   @Override
   public void onRender2D(DrawContext var1, float var2) {
      int i = this.y.getInt();
      ArrayList<PlayerEntity> arraylist = new ArrayList(mc.world.getPlayers());
      arraylist.sort(Comparator.comparingDouble(var0 -> mc.player.distanceTo(var0)));

      for (PlayerEntity playerentity : arraylist) {
         if (playerentity != mc.player) {
            StringBuilder stringbuilder = new StringBuilder();
            String s1;
            if (this.doubleSetting.getValue()) {
               s1 = "  ";
            } else {
               s1 = " ";
            }

            String s = s1;
            if (this.health.getValue()) {
               stringbuilder.append(method213(playerentity));
               stringbuilder.append(this.field_5xznr3n9.format(playerentity.getHealth() + playerentity.getAbsorptionAmount()));
               stringbuilder.append(s);
            }

            stringbuilder.append(Formatting.RESET);
            stringbuilder.append(playerentity.getName().getString());
            if (this.distance.getValue()) {
               stringbuilder.append(s);
               stringbuilder.append(Formatting.WHITE);
               stringbuilder.append(this.field_5xznr3n9.format(mc.player.distanceTo(playerentity)));
               stringbuilder.append("m");
            }

            if (this.effects.getValue()) {
               if (playerentity.hasStatusEffect(StatusEffects.SLOWNESS)) {
                  stringbuilder.append(s);
                  stringbuilder.append(Formatting.GRAY);
                  stringbuilder.append("Lv.");
                  stringbuilder.append(playerentity.getStatusEffect(StatusEffects.SLOWNESS).getAmplifier() + 1);
                  stringbuilder.append(s);
                  stringbuilder.append(playerentity.getStatusEffect(StatusEffects.SLOWNESS).getDuration() / 20 + 1);
                  stringbuilder.append("s");
               }

               if (playerentity.hasStatusEffect(StatusEffects.SPEED)) {
                  stringbuilder.append(s);
                  stringbuilder.append(Formatting.AQUA);
                  stringbuilder.append("Lv.");
                  stringbuilder.append(playerentity.getStatusEffect(StatusEffects.SPEED).getAmplifier() + 1);
                  stringbuilder.append(s);
                  stringbuilder.append(playerentity.getStatusEffect(StatusEffects.SPEED).getDuration() / 20 + 1);
                  stringbuilder.append("s");
               }

               if (playerentity.hasStatusEffect(StatusEffects.STRENGTH)) {
                  stringbuilder.append(s);
                  stringbuilder.append(Formatting.DARK_RED);
                  stringbuilder.append("Lv.");
                  stringbuilder.append(playerentity.getStatusEffect(StatusEffects.STRENGTH).getAmplifier() + 1);
                  stringbuilder.append(s);
                  stringbuilder.append(playerentity.getStatusEffect(StatusEffects.STRENGTH).getDuration() / 20 + 1);
                  stringbuilder.append("s");
               }

               if (playerentity.hasStatusEffect(StatusEffects.RESISTANCE)) {
                  stringbuilder.append(s);
                  stringbuilder.append(Formatting.BLUE);
                  stringbuilder.append("Lv.");
                  stringbuilder.append(playerentity.getStatusEffect(StatusEffects.RESISTANCE).getAmplifier() + 1);
                  stringbuilder.append(s);
                  stringbuilder.append(playerentity.getStatusEffect(StatusEffects.RESISTANCE).getDuration() / 20 + 1);
                  stringbuilder.append("s");
               }
            }

            int l;
            if (this.pops.getValue() && (l = Frog.POP.method902(playerentity)) > 0) {
               stringbuilder.append(s);
               stringbuilder.append(method214(l));
               stringbuilder.append("-");
               stringbuilder.append(l);
            }

            boolean flag;
            if (!(flag = Frog.FRIEND.method1585(playerentity)) || this.friend.g55D5fC) {
               int i1;
               if (flag) {
                  i1 = this.friend.getValue().getRGB();
               } else {
                  i1 = this.color.getValue().getRGB();
               }

               int k = i1;
               if (this.font.getValue() && FontManager.field_18LrfxnG != null) {
                  FontManager.field_18LrfxnG.drawString(var1.getMatrices(), stringbuilder.toString(), this.x.getInt(), i, k, this.shadow.getValue());
               } else {
                  var1.drawText(mc.textRenderer, stringbuilder.toString(), this.x.getInt(), i, k, this.shadow.getValue());
               }

               int j;
               if (this.font.getValue() && FontManager.field_18LrfxnG != null) {
                  j = (int)FontManager.field_18LrfxnG.getFontHeight();
               } else {
                  j = 9;
               }

               i += j;
            }
         }
      }
   }

   public static Formatting method213(PlayerEntity var0) {
      double d0 = var0.getHealth() + var0.getAbsorptionAmount();
      if (d0 > 18.0) {
         return Formatting.GREEN;
      } else if (d0 > 16.0) {
         return Formatting.DARK_GREEN;
      } else if (d0 > 12.0) {
         return Formatting.YELLOW;
      } else if (d0 > 8.0) {
         return Formatting.GOLD;
      } else {
         return d0 > 4.0 ? Formatting.RED : Formatting.DARK_RED;
      }
   }

   public static Formatting method214(int var0) {
      if (INSTANCE.red.getValue()) {
         return Formatting.RED;
      } else if (var0 > 10) {
         return Formatting.DARK_RED;
      } else if (var0 > 8) {
         return Formatting.RED;
      } else if (var0 > 6) {
         return Formatting.GOLD;
      } else if (var0 > 4) {
         return Formatting.YELLOW;
      } else {
         return var0 > 2 ? Formatting.DARK_GREEN : Formatting.GREEN;
      }
   }
}
