package dev.asahikawa.recovered.module;

import com.google.common.collect.Maps;
import dev.asahikawa.Frog;
import dev.asahikawa.asm.accessors.IEntity;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type051;
import dev.asahikawa.recovered.other.Type059;
import java.awt.Color;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRemoveS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket.Action;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket.Entry;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameMode;

public class LogoutSpotsModule extends ClientModule {
   private final ColorSetting box = this.register(new ColorSetting("Box", new Color(255, 255, 255, 100)).method207(true));
   private final ColorSetting fill = this.register(new ColorSetting("Fill", new Color(255, 255, 255, 100)).method207(true));
   private final ColorSetting text = this.register(new ColorSetting("Text", new Color(255, 255, 255, 255)).method207(true));
   private final ColorSetting chamsFill = this.register(new ColorSetting("ChamsFill", new Color(255, 255, 255, 100)).method207(true));
   private final ColorSetting chamsLine = this.register(new ColorSetting("ChamsLine", new Color(255, 255, 255, 100)).method207(true));
   final Map<UUID, PlayerEntity> Vgl3q = Maps.newConcurrentMap();
   final Map<UUID, Type051> QDlvXc9 = Maps.newConcurrentMap();
   private final BooleanSetting health = this.register(new BooleanSetting("Health", true));
   private final BooleanSetting totem = this.register(new BooleanSetting("Totem", true));
   private final BooleanSetting message = this.register(new BooleanSetting("Message", true));

   public LogoutSpotsModule() {
      super("LogoutSpots", ClientModule.Category.Render);
      this.setLocalizedName("退出记录");
   }

   @EventHandler
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      if (!isClientUnavailable()) {
         if (var1.getPacket() instanceof PlayerListS2CPacket playerlists2cpacket) {
            if (playerlists2cpacket.getActions().contains(Action.ADD_PLAYER)) {
               for (Entry entry : playerlists2cpacket.getPlayerAdditionEntries()) {
                  if (entry.gameMode() != GameMode.SPECTATOR) {
                     for (UUID uuid : this.QDlvXc9.keySet()) {
                        if (uuid.equals(entry.profile().getId())) {
                           PlayerEntity playerentity = this.QDlvXc9.get(uuid).field_642g;
                           if (this.message.getValue()) {
                              mc.execute(() -> {
                                 String s1 = playerentity.getName().getString();
                                 int l = playerentity.getBlockX();
                                 int k = playerentity.getBlockZ();
                                 int j = playerentity.getBlockY();
                                 int i = l;
                                 String s = s1;
                                 this.sendMessage("§f" + s + " §rLogged back at §f" + i + ", " + j + ", " + k);
                              });
                           }

                           this.QDlvXc9.remove(uuid);
                        }
                     }
                  }
               }
            }
         } else if (var1.getPacket() instanceof PlayerRemoveS2CPacket playerremoves2cpacket) {
            List<UUID> list;
            try {
               list = playerremoves2cpacket.profileIds();
            } catch (Throwable throwable) {
               throw new MatchException(throwable.toString(), throwable);
            }

            for (UUID uuid1 : list) {
               for (UUID uuid2 : this.Vgl3q.keySet()) {
                  if (uuid2.equals(uuid1)) {
                     PlayerEntity playerentity1 = this.Vgl3q.get(uuid2);
                     if (!this.QDlvXc9.containsKey(uuid2) && playerentity1 != null) {
                        Type051 type051 = new Type051(playerentity1);
                        if (this.message.getValue()) {
                           mc.execute(() -> {
                              String s1 = playerentity1.getName().getString();
                              int l = playerentity1.getBlockX();
                              int k = playerentity1.getBlockZ();
                              int j = playerentity1.getBlockY();
                              int i = l;
                              String s = s1;
                              this.sendMessage("§f" + s + " §rLogged out at §f" + i + ", " + j + ", " + k);
                           });
                        }

                        this.QDlvXc9.put(uuid2, type051);
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void onDisable() {
      this.Vgl3q.clear();
      this.QDlvXc9.clear();
   }

   @EventHandler
   public void method17(Type014 var1) {
      this.Vgl3q.clear();

      for (AbstractClientPlayerEntity abstractclientplayerentity : Frog.THREAD.method230()) {
         if (abstractclientplayerentity != null && !abstractclientplayerentity.equals(mc.player)) {
            this.Vgl3q.put(abstractclientplayerentity.getGameProfile().getId(), abstractclientplayerentity);
         }
      }
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      for (Type051 type051 : this.QDlvXc9.values()) {
         PlayerEntity playerentity = type051.field_642g;
         Box boxx = ((IEntity)playerentity).getDimensions().getBoxAt(playerentity.getPos());
         if (this.box.g55D5fC) {
            Type059.method1430(var1, boxx, this.box.getValue());
         }

         if (this.fill.g55D5fC) {
            Type059.method1429(var1, boxx, this.fill.getValue());
         }

         if (this.chamsFill.g55D5fC || this.chamsLine.g55D5fC) {
            type051.method1240(var1, this.chamsFill, this.chamsLine);
         }

         if (this.text.g55D5fC) {
            String s18 = playerentity.getName().getString();
            String s7;
            String s8;
            if (this.health.getValue()) {
               String s5 = s18;
               String s19 = String.valueOf(TextRadarModule.method213(playerentity));
               float f = method306(playerentity.getHealth() + playerentity.getAbsorptionAmount());
               String s = s19;
               s8 = s + " " + f;
               s7 = s5;
            } else {
               String s6 = s18;
               s8 = "";
               s7 = s6;
            }

            String s15;
            String s16;
            String s17;
            label55: {
               String s13;
               String s14;
               if (this.totem.getValue()) {
                  String s10 = s8;
                  String s9 = s7;
                  if (Frog.POP.method902(playerentity) > 0) {
                     String s12 = s10;
                     String s11 = s9;
                     String s20 = String.valueOf(TextRadarModule.method214(Frog.POP.method902(playerentity)));
                     int i = Frog.POP.method902(playerentity);
                     String s1 = s20;
                     s17 = s1 + " -" + i;
                     s16 = s12;
                     s15 = s11;
                     break label55;
                  }

                  s14 = s10;
                  s13 = s9;
               } else {
                  s14 = s8;
                  s13 = s7;
               }

               s17 = "";
               s16 = s14;
               s15 = s13;
            }

            String s4 = s17;
            String s3 = s16;
            String s2 = s15;
            Type059.method1425(
               s2 + s3 + s4,
               new Vec3d(playerentity.getX(), ((IEntity)playerentity).getDimensions().getBoxAt(playerentity.getPos()).maxY + 0.5, playerentity.getZ()),
               this.text.getValue()
            );
         }
      }
   }

   public static float method306(double var0) {
      BigDecimal bigdecimal = new BigDecimal(var0);
      bigdecimal = bigdecimal.setScale(1, RoundingMode.HALF_UP);
      return bigdecimal.floatValue();
   }
}
