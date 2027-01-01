package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.CommandManager;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.Event081;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type028;
import dev.asahikawa.recovered.other.Type069;
import dev.asahikawa.recovered.other.Type075;
import dev.asahikawa.recovered.other.Type082;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.Objects;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Formatting;

public class TipsModule extends ClientModule {
   public static TipsModule INSTANCE;
   public final BooleanSetting visualRange = this.register(new BooleanSetting("VisualRange", false).method1830());
   public final BooleanSetting friends = this.register(new BooleanSetting("Friends", false, this.visualRange::Fuhpk));
   public final BooleanSetting popCounter = this.register(new BooleanSetting("PopCounter", true));
   public final BooleanSetting deathCoords = this.register(new BooleanSetting("DeathCoords", true));
   public final BooleanSetting serverLag = this.register(new BooleanSetting("ServerLag", true));
   public final BooleanSetting lagBack = this.register(new BooleanSetting("LagBack", true));
   public final BooleanSetting potion = this.register(new BooleanSetting("Potion", true).method1830());
   public final BooleanSetting resistanceLevelCheck = this.register(new BooleanSetting("ResistanceLevelCheck", true, this.potion::Fuhpk));
   private final NumberSetting yOffset = this.register(new NumberSetting("YOffset", 0, -200, 200, this.potion::Fuhpk));
   final DecimalFormat g8mp8Eg = new DecimalFormat("0.0");
   final int cIqs13 = new Color(190, 0, 0).getRGB();
   private final Stopwatch P2cbrV = new Stopwatch();
   private final Stopwatch T77972F = new Stopwatch();
   int BNQQhxI = 0;

   public TipsModule() {
      super("Tips", ClientModule.Category.Misc);
      this.setLocalizedName("提示");
      INSTANCE = this;
   }

   @EventHandler
   public void method1299(Event081 var1) {
      if (this.visualRange.getValue() && var1.method508() instanceof PlayerEntity && var1.method508().getDisplayName() != null) {
         String s = var1.method508().getDisplayName().getString();
         boolean flag = Frog.FRIEND.method1584(s);
         if ((!flag || this.friends.getValue()) && var1.method508() != mc.player) {
            String s6;
            if (flag) {
               String s8 = String.valueOf(Formatting.AQUA);
               String s2 = s;
               String s1 = s8;
               s6 = s1 + s2;
            } else {
               String s7 = String.valueOf(Formatting.WHITE);
               String s4 = s;
               String s3 = s7;
               s6 = s3 + s4;
            }

            String s5 = s6;
            CommandManager.method1539(s5 + "§f entered your visual range.", var1.method508().getId() + 777);
            mc.world.playSound(mc.player, mc.player.getBlockPos(), SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, SoundCategory.PLAYERS, 100.0F, 1.9F);
         }
      }
   }

   @EventHandler
   public void method1300(Type028 var1) {
      if (this.visualRange.getValue() && var1.method508() instanceof PlayerEntity && var1.method508().getDisplayName() != null) {
         String s = var1.method508().getDisplayName().getString();
         boolean flag = Frog.FRIEND.method1584(s);
         if ((!flag || this.friends.getValue()) && var1.method508() != mc.player) {
            String s6;
            if (flag) {
               String s8 = String.valueOf(Formatting.AQUA);
               String s2 = s;
               String s1 = s8;
               s6 = s1 + s2;
            } else {
               String s7 = String.valueOf(Formatting.WHITE);
               String s4 = s;
               String s3 = s7;
               s6 = s3 + s4;
            }

            String s5 = s6;
            CommandManager.method1539(s5 + "§f left your visual range.", var1.method508().getId() + 777);
            mc.world.playSound(mc.player, mc.player.getBlockPos(), SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, SoundCategory.PLAYERS, 100.0F, 1.9F);
         }
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (this.potion.getValue()) {
         this.BNQQhxI = Type082.method1728((StatusEffect)StatusEffects.RESISTANCE.value());
      }
   }

   @EventHandler
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      this.P2cbrV.reset();
      if (var1.getPacket() instanceof PlayerPositionLookS2CPacket) {
         this.T77972F.reset();
      }
   }

   @Override
   public void onRender2D(DrawContext var1, float var2) {
      if (this.serverLag.getValue() && this.P2cbrV.passedSeconds(1.4)) {
         String s2 = this.g8mp8Eg.format(this.P2cbrV.elapsedMillis() / 1000.0);
         String s = "Server not responding (" + s2 + "s)";
         TextRenderer textrenderer = mc.textRenderer;
         int i = mc.getWindow().getScaledWidth() / 2 - mc.textRenderer.getWidth(s) / 2;
         Objects.requireNonNull(mc.textRenderer);
         var1.drawText(textrenderer, s, i, 19, this.cIqs13, true);
      }

      if (this.lagBack.getValue() && !this.T77972F.passedSeconds(1.5)) {
         String s3 = this.g8mp8Eg.format((1500L - this.T77972F.elapsedMillis()) / 1000.0);
         String s4 = "Lagback (" + s3 + "s)";
         TextRenderer textrenderer1 = mc.textRenderer;
         int l = mc.getWindow().getScaledWidth() / 2 - mc.textRenderer.getWidth(s4) / 2;
         Objects.requireNonNull(mc.textRenderer);
         var1.drawText(textrenderer1, s4, l, 28, this.cIqs13, true);
      }

      if (this.potion.getValue()) {
         StringBuilder stringbuilder = new StringBuilder();
         if (this.BNQQhxI > 0) {
            stringbuilder.append("§e").append(this.BNQQhxI);
         }

         if (mc.player.hasStatusEffect(StatusEffects.RESISTANCE)
            && (!this.resistanceLevelCheck.getValue() || mc.player.getStatusEffect(StatusEffects.RESISTANCE).getAmplifier() > 0)) {
            if (!stringbuilder.isEmpty()) {
               stringbuilder.append(" ");
            }

            stringbuilder.append("§9").append(mc.player.getStatusEffect(StatusEffects.RESISTANCE).getDuration() / 20 + 1);
         }

         if (mc.player.hasStatusEffect(StatusEffects.STRENGTH)) {
            if (!stringbuilder.isEmpty()) {
               stringbuilder.append(" ");
            }

            stringbuilder.append("§4").append(mc.player.getStatusEffect(StatusEffects.STRENGTH).getDuration() / 20 + 1);
         }

         if (mc.player.hasStatusEffect(StatusEffects.SPEED)) {
            if (!stringbuilder.isEmpty()) {
               stringbuilder.append(" ");
            }

            stringbuilder.append("§b").append(mc.player.getStatusEffect(StatusEffects.SPEED).getDuration() / 20 + 1);
         }

         TextRenderer textrenderer2 = mc.textRenderer;
         String s1 = stringbuilder.toString();
         int j = mc.getWindow().getScaledWidth() / 2 - mc.textRenderer.getWidth(stringbuilder.toString()) / 2;
         int k = mc.getWindow().getScaledHeight() / 2;
         Objects.requireNonNull(mc.textRenderer);
         var1.drawText(textrenderer2, s1, j, k + 9 - this.yOffset.getInt(), -1, true);
      }
   }

   @EventHandler
   public void method606(Type075 var1) {
      PlayerEntity playerentity = var1.method1282();
      if (this.popCounter.getValue()) {
         if (Frog.POP.L4g5q.containsKey(playerentity.getName().getString())) {
            int i = Frog.POP.L4g5q.get(playerentity.getName().getString());
            if (i == 1) {
               if (playerentity.equals(mc.player)) {
                  int j = i;
                  this.method1302("§fYou§r died after popping §f" + j + "§r totem.", playerentity.getId());
               } else {
                  String s4 = playerentity.getName().getString();
                  int k = i;
                  String s = s4;
                  this.method1302("§f" + s + "§r died after popping §f" + k + "§r totem.", playerentity.getId());
               }
            } else if (playerentity.equals(mc.player)) {
               int l = i;
               this.method1302("§fYou§r died after popping §f" + l + "§r totems.", playerentity.getId());
            } else {
               String s3 = playerentity.getName().getString();
               int i1 = i;
               String s1 = s3;
               this.method1302("§f" + s1 + "§r died after popping §f" + i1 + "§r totems.", playerentity.getId());
            }
         } else if (playerentity.equals(mc.player)) {
            this.method1302("§fYou§r died.", playerentity.getId());
         } else {
            String s2 = playerentity.getName().getString();
            this.method1302("§f" + s2 + "§r died.", playerentity.getId());
         }
      }

      if (this.deathCoords.getValue() && playerentity == mc.player) {
         int i2 = playerentity.getBlockX();
         int l1 = playerentity.getBlockZ();
         int k1 = playerentity.getBlockY();
         int j1 = i2;
         this.sendMessage("§4You died at " + j1 + ", " + k1 + ", " + l1);
      }
   }

   @EventHandler
   public void method1301(Type069 var1) {
      if (this.popCounter.getValue()) {
         PlayerEntity playerentity = var1.method1282();
         int i = 1;
         if (Frog.POP.L4g5q.containsKey(playerentity.getName().getString())) {
            i = Frog.POP.L4g5q.get(playerentity.getName().getString());
         }

         if (i == 1) {
            if (playerentity.equals(mc.player)) {
               int j = i;
               this.method1302("§fYou§r popped §f" + j + "§r totem.", playerentity.getId());
            } else {
               String s3 = playerentity.getName().getString();
               int k = i;
               String s = s3;
               this.method1302("§f" + s + " §rpopped §f" + k + "§r totems.", playerentity.getId());
            }
         } else if (playerentity.equals(mc.player)) {
            int l = i;
            this.method1302("§fYou§r popped §f" + l + "§r totem.", playerentity.getId());
         } else {
            String s2 = playerentity.getName().getString();
            int i1 = i;
            String s1 = s2;
            this.method1302("§f" + s1 + " §rhas popped §f" + i1 + "§r totems.", playerentity.getId());
         }
      }
   }

   public void method1302(String var1, int var2) {
      if (!isClientUnavailable()) {
         if (ClientSettingModule.INSTANCE.style.getValue() == ClientSettingModule.Style.Moon) {
            String s2 = this.getName();
            String s1 = var1;
            String s = s2;
            CommandManager.method1539("§f[§3" + s + "§f] " + s1, var2);
            return;
         }

         CommandManager.method1539(var1, var2);
      }
   }
}
