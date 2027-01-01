package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.CommandManager;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.KeybindSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.StringSetting;
import dev.asahikawa.recovered.other.Type008;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type020;
import dev.asahikawa.recovered.other.Type031;
import dev.asahikawa.recovered.other.Type059;
import java.awt.Color;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.ChatMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class PunctuationModule extends ClientModule {
   private final BooleanSetting sound = this.register(new BooleanSetting("Sound", true));
   private final NumberSetting clearTime = this.register(new NumberSetting("ClearTime", 10.0, 0.0, 100.0, 0.1).suffix("s"));
   private final ColorSetting color = this.register(new ColorSetting("Color", new Color(255, 255, 255, 100)));
   private final KeybindSetting enemySpot = this.register(new KeybindSetting("EnemySpot", -1));
   private final BooleanSetting shareMarkers = this.register(new BooleanSetting("ShareMarkers", false));
   private final StringSetting encryptKey = this.register(new StringSetting("EncryptKey", ""));
   private final ConcurrentHashMap<String, PunctuationModule.Spot> j2V9 = new ConcurrentHashMap<>();
   private boolean sl1hfq = false;

   public PunctuationModule() {
      super("Punctuation", ClientModule.Category.Misc);
      this.setLocalizedName("标点");
   }

   public static SecretKeySpec method1799(String var0) {
      try {
         byte[] abyte = var0.getBytes(StandardCharsets.UTF_8);
         MessageDigest messagedigest = MessageDigest.getInstance("SHA-256");
         abyte = messagedigest.digest(abyte);
         abyte = Arrays.copyOf(abyte, 16);
         return new SecretKeySpec(abyte, "AES");
      } catch (Exception exception) {
         return null;
      }
   }

   @Override
   public void onDisable() {
      this.j2V9.clear();
   }

   @EventHandler
   public void method17(Type014 var1) {
      this.j2V9.values().removeIf(var1x -> var1x.timer.passedSeconds(this.clearTime.getValue()));
      if (this.enemySpot.method1797() && mc.currentScreen == null) {
         HitResult hitresult;
         if (!this.sl1hfq && (hitresult = mc.getCameraEntity().raycast(256.0, 0.0F, false)) instanceof BlockHitResult) {
            BlockHitResult blockhitresult = (BlockHitResult)hitresult;
            BlockPos blockpos = blockhitresult.getBlockPos();
            this.j2V9
               .put(
                  "Local",
                  new PunctuationModule.Spot("Local", new Type008(blockpos.getX(), blockpos.getY(), blockpos.getZ()), this.color.getValue(), new Stopwatch())
               );
            int l = blockpos.getX();
            int k = blockpos.getZ();
            int j = blockpos.getY();
            int i = l;
            CommandManager.method1538("Marked locally at §r(" + i + ", " + j + ", " + k + ")");
            if (this.shareMarkers.getValue() && !this.encryptKey.getValue().isBlank()) {
               this.A3b5mhqG(blockpos);
            }
         }

         this.sl1hfq = true;
      } else {
         this.sl1hfq = false;
      }
   }

   private void A3b5mhqG(BlockPos var1) {
      if (!isClientUnavailable() && mc.player.networkHandler != null) {
         int l = var1.getX();
         int k = var1.getZ();
         int j = var1.getY();
         int i = l;
         String s = this.method1802("EnemyHere{" + i + "," + j + "," + k + "}");
         if (s != null) {
            mc.player.networkHandler.sendChatMessage(s);
         }
      }
   }

   @Override
   public void onRender2D(DrawContext var1, float var2) {
      for (PunctuationModule.Spot punctuationmodule$spot : this.j2V9.values()) {
         Vec3d vec3d = Type031.method690(punctuationmodule$spot.pos.toCenterPos().add(0.0, 1.0, 0.0));
         String s2 = punctuationmodule$spot.name;
         int i1 = punctuationmodule$spot.pos.getX();
         int l = punctuationmodule$spot.pos.getZ();
         int k = punctuationmodule$spot.pos.getY();
         int j = i1;
         String s1 = s2;
         String s = "§a" + s1 + " §f(" + j + ", " + k + ", " + l + ")";
         if (vec3d.z > 0.0 && vec3d.z < 1.0) {
            double d0 = vec3d.x;
            double d1 = vec3d.y;
            double d2 = Math.max(vec3d.x, vec3d.z);
            float f = (float)(d2 - d0) / 2.0F;
            float f1 = mc.textRenderer.getWidth(s);
            float f2 = (float)((d0 + f - f1 / 4.0F) * 1.0);
            var1.getMatrices().push();
            var1.getMatrices().scale(0.5F, 0.5F, 1.0F);
            TextRenderer textrenderer = mc.textRenderer;
            int i = (int)f2 * 2;
            Objects.requireNonNull(mc.textRenderer);
            var1.drawText(textrenderer, s, i, (int)(d1 - 11.0 + 10.799999999999999) * 2, -1, true);
            var1.getMatrices().pop();
         }
      }
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      for (PunctuationModule.Spot punctuationmodule$spot : this.j2V9.values()) {
         Type059.method1429(
            var1,
            new Box(
               punctuationmodule$spot.pos.getX() + 0.25,
               -60.0,
               punctuationmodule$spot.pos.getZ() + 0.25,
               punctuationmodule$spot.pos.getX() + 0.75,
               320.0,
               punctuationmodule$spot.pos.getZ() + 0.75
            ),
            punctuationmodule$spot.color
         );
      }
   }

   @EventHandler
   private void onPacketEventReceive(PacketEvent.Receive var1) {
      if (!this.shareMarkers.getValue() || this.encryptKey.getValue().isBlank()) return;
      if (!isClientUnavailable()) {
         Packet packet = var1.getPacket();
         GameMessageS2CPacket gamemessages2cpacket;
         if (packet instanceof GameMessageS2CPacket && (gamemessages2cpacket = (GameMessageS2CPacket)packet).content() != null) {
            mc.execute(() -> this.method1800(gamemessages2cpacket.content().getString()));
         }

         if ((packet = var1.getPacket()) instanceof ChatMessageS2CPacket) {
            ChatMessageS2CPacket chatmessages2cpacket = (ChatMessageS2CPacket)packet;
            if (chatmessages2cpacket.unsignedContent() != null) {
               mc.execute(() -> this.method1800(chatmessages2cpacket.unsignedContent().getString()));
            } else {
               mc.execute(() -> this.method1800(chatmessages2cpacket.body().content()));
            }
         }
      }
   }

   private void method1800(String var1) {
      try {
         if (var1 == null) {
            return;
         }

         String s = this.method1801(var1.replaceAll("§[0-9a-fk-or]", "").replaceAll("<[^>]*> ", ""));
         if (s == null) {
            return;
         }

         Matcher matcher;
         if (s.contains("EnemyHere") && (matcher = Pattern.compile("\\{(.*?)}").matcher(s)).find()) {
            String s1 = matcher.group(1);
            String[] astring = s1.split(",");
            if (astring.length == 3) {
               if (this.sound.getValue()) {
                  mc.world.playSound(mc.player, mc.player.getBlockPos(), SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, SoundCategory.PLAYERS, 100.0F, 1.9F);
               }

               String s2 = astring[0];
               String s3 = astring[1];
               String s4 = astring[2];
               Pattern pattern = Pattern.compile("<(.*?)>");
               matcher = pattern.matcher(var1);
               if (!this.method589(s2)) {
                  return;
               }

               double d0 = Double.parseDouble(s2);
               if (!this.method589(s3)) {
                  return;
               }

               double d2 = Double.parseDouble(s3);
               if (!this.method589(s4)) {
                  return;
               }

               double d4 = Double.parseDouble(s4);
               if (matcher.find()) {
                  String s5 = matcher.group(1);
                  this.j2V9.put(s5, new PunctuationModule.Spot(s5, new Type008(d0, d2, d4), this.color.getValue(), new Stopwatch()));
                  String s10 = s4;
                  String s9 = s3;
                  String s8 = s2;
                  String s7 = s5;
                  CommandManager.method1538(s7 + " marked at §r(" + s8 + ", " + s9 + ", " + s10 + ")");
               } else {
                  ConcurrentHashMap concurrenthashmap1 = this.j2V9;
                  float f = Type020.method479(0.0F, 1.0E9F);
                  concurrenthashmap1.put("" + f, new PunctuationModule.Spot("Unknown", new Type008(d0, d2, d4), this.color.getValue(), new Stopwatch()));
                  String s13 = s4;
                  String s12 = s3;
                  String s11 = s2;
                  CommandManager.method1538("Unknown marked at §r(" + s11 + ", " + s12 + ", " + s13 + ")");
               }
            } else if (astring.length == 4) {
               if (this.sound.getValue()) {
                  mc.world.playSound(mc.player, mc.player.getBlockPos(), SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, SoundCategory.PLAYERS, 100.0F, 1.9F);
               }

               String s21 = astring[0];
               String s22 = astring[1];
               String s23 = astring[2];
               String s24 = astring[3];
               Pattern pattern1 = Pattern.compile("<(.*?)>");
               matcher = pattern1.matcher(var1);
               if (!this.method589(s21)) {
                  return;
               }

               double d1 = Double.parseDouble(s21);
               if (!this.method589(s22)) {
                  return;
               }

               double d3 = Double.parseDouble(s22);
               if (!this.method589(s23)) {
                  return;
               }

               double d5 = Double.parseDouble(s23);
               if (!this.method589(s24)) {
                  return;
               }

               double d6 = Double.parseDouble(s24);
               if (matcher.find()) {
                  String s6 = matcher.group(1);
                  this.j2V9.put(s6, new PunctuationModule.Spot(s6, new Type008(d1, d3, d5), new Color((int)d6, true), new Stopwatch()));
                  String s17 = s23;
                  String s16 = s22;
                  String s15 = s21;
                  String s14 = s6;
                  CommandManager.method1538(s14 + " marked at §r(" + s15 + ", " + s16 + ", " + s17 + ")");
               } else {
                  ConcurrentHashMap concurrenthashmap = this.j2V9;
                  float f1 = Type020.method479(0.0F, 1.0E9F);
                  concurrenthashmap.put("" + f1, new PunctuationModule.Spot("Unknown", new Type008(d1, d3, d5), new Color((int)d6, true), new Stopwatch()));
                  String s20 = s23;
                  String s19 = s22;
                  String s18 = s21;
                  CommandManager.method1538("Unknown marked at §r(" + s18 + ", " + s19 + ", " + s20 + ")");
               }
            }
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   private boolean method589(String var1) {
      return var1.matches("-?\\d+(\\.\\d+)?");
   }

   public String method1801(String var1) {
      try {
         Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
         SecretKeySpec secretkeyspec = method1799(this.encryptKey.getValue());
         byte[] abyte = new byte[16];
         IvParameterSpec ivparameterspec = new IvParameterSpec(abyte);
         cipher.init(2, secretkeyspec, ivparameterspec);
         byte[] abyte1 = cipher.doFinal(Base64.getDecoder().decode(var1));
         return new String(abyte1, StandardCharsets.UTF_8);
      } catch (Exception exception) {
         return null;
      }
   }

   public String method1802(String var1) {
      try {
         Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
         SecretKeySpec secretkeyspec = method1799(this.encryptKey.getValue());
         byte[] abyte = new byte[16];
         IvParameterSpec ivparameterspec = new IvParameterSpec(abyte);
         cipher.init(1, secretkeyspec, ivparameterspec);
         return Base64.getEncoder().encodeToString(cipher.doFinal(var1.getBytes(StandardCharsets.UTF_8)));
      } catch (Exception exception) {
         return null;
      }
   }

   private record Spot(String name, BlockPos pos, Color color, Stopwatch timer) {
   }
}
