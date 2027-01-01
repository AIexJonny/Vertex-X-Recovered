package dev.asahikawa.recovered;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.module.AntiCheatModule;
import dev.asahikawa.recovered.module.AutoLogModule;
import dev.asahikawa.recovered.module.CriticalsModule;
import dev.asahikawa.recovered.module.FontsModule;
import dev.asahikawa.recovered.other.DisconnectEvent;
import dev.asahikawa.recovered.other.Type020;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket.InteractType;
import net.minecraft.network.packet.s2c.play.ChatMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;

public class ServerManager implements ClientAccess {
   public final Stopwatch Wz2n = new Stopwatch();
   public int field_9108v9Ph2 = -1;
   private final ArrayDeque<Float> field_68MB6 = new ArrayDeque<>(20);
   boolean OF41I = true;
   private long field_6C7Vw394;
   private long field_44Kbb0m;
   private float L3nyWDi9;
   int field_53r2RM62k;

   public ServerManager() {
      Frog.EVENT_BUS.subscribe(this);
   }

   public static float method306(double var0) {
      BigDecimal bigdecimal = new BigDecimal(var0);
      bigdecimal = bigdecimal.setScale(2, RoundingMode.HALF_UP);
      return bigdecimal.floatValue();
   }

   @EventHandler(priority = -200)
   public void onPacketEventSend(PacketEvent.Send var1) {
      if (AntiCheatModule.INSTANCE.trueAttackCD.getValue()) {
         if (var1.isCancelled()) {
            return;
         }

         Packet packet = var1.getPacket();
         if (!(packet instanceof HandSwingC2SPacket)
            && (!(packet instanceof PlayerInteractEntityC2SPacket) || CriticalsModule.method396((PlayerInteractEntityC2SPacket)packet) != InteractType.ATTACK)) {
            UpdateSelectedSlotC2SPacket updateselectedslotc2spacket;
            if (packet instanceof UpdateSelectedSlotC2SPacket
               && this.field_53r2RM62k != (updateselectedslotc2spacket = (UpdateSelectedSlotC2SPacket)packet).getSelectedSlot()) {
               this.field_53r2RM62k = updateselectedslotc2spacket.getSelectedSlot();
               mc.player.resetLastAttackedTicks();
            }
         } else {
            mc.player.resetLastAttackedTicks();
         }
      }
   }

   @EventHandler
   public void onDisconnect(DisconnectEvent var1) {
      this.field_9108v9Ph2 = -1;
   }

   @EventHandler
   public void onPacketEventSend2(PacketEvent.Send var1) {
      if (var1.getPacket() instanceof UpdateSelectedSlotC2SPacket updateselectedslotc2spacket) {
         int i = updateselectedslotc2spacket.getSelectedSlot();
         if (AntiCheatModule.INSTANCE.noBadSlot.getValue() && i == this.field_9108v9Ph2) {
            var1.cancel();
            return;
         }

         this.field_9108v9Ph2 = i;
      }
   }

   public float method1464() {
      return method306(this.L3nyWDi9);
   }

   public float jfQSmAs() {
      return method306(20.0F * ((float)this.field_44Kbb0m / 1000.0F));
   }

   public float method1465() {
      return this.method1464() / 20.0F;
   }

   @EventHandler(priority = 999)
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      if (var1.getPacket() instanceof WorldTimeUpdateS2CPacket) {
         if (this.field_6C7Vw394 != 0L) {
            this.field_44Kbb0m = System.currentTimeMillis() - this.field_6C7Vw394;
            if (this.field_68MB6.size() > 20) {
               this.field_68MB6.poll();
            }

            this.field_68MB6.add(20.0F * (1000.0F / (float)this.field_44Kbb0m));
            float f = 0.0F;

            for (Float f1 : this.field_68MB6) {
               f += Type020.method475(f1, 0.0F, 20.0F);
            }

            this.L3nyWDi9 = f / this.field_68MB6.size();
         }

         this.field_6C7Vw394 = System.currentTimeMillis();
      }
   }

   @EventHandler
   private void onPacketEventReceive2(PacketEvent.Receive var1) {
      if (mc.player != null && mc.world != null) {
         String s = null;
         if (var1.getPacket() instanceof GameMessageS2CPacket gamemessages2cpacket) {
            if (gamemessages2cpacket.content() != null) {
               s = gamemessages2cpacket.content().getString();
            }
         } else if (var1.getPacket() instanceof ChatMessageS2CPacket chatmessages2cpacket) {
            s = chatmessages2cpacket.unsignedContent() != null ? chatmessages2cpacket.unsignedContent().getString() : chatmessages2cpacket.body().content();
         }

         if (s != null) {
         }
      }
   }

   public void q3q0nmpF7() {
      if (mc.player == null) {
         this.Wz2n.reset();
      }

      if (this.OF41I && mc.world != null) {
         FontsModule.INSTANCE.method425();
         AutoLogModule.MZeL916 = false;
         Frog.MODULE.onUpdate();
         this.OF41I = false;
      } else if (!this.OF41I && mc.world == null) {
         Frog.save();
         Frog.MODULE.onTick();
         this.OF41I = true;
      }
   }
}
