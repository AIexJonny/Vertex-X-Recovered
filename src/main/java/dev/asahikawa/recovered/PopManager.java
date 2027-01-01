package dev.asahikawa.recovered;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.module.ClickGuiModule;
import dev.asahikawa.recovered.module.FakePlayerModule;
import dev.asahikawa.recovered.other.Type069;
import dev.asahikawa.recovered.other.Type075;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;

public class PopManager implements ClientAccess {
   public final HashMap<String, Integer> L4g5q = new HashMap<>();
   private final Set<PlayerEntity> lOR3wZ9 = new HashSet<>();

   public PopManager() {
      this.method184();
   }

   public void method184() {
      Frog.EVENT_BUS.subscribe(this);
      ClickGuiModule.initializationMarker = "GOUTOURENNIMASILECAONIMA";
   }

   public int method901(String var1) {
      return this.L4g5q.getOrDefault(var1, 0);
   }

   public int method902(PlayerEntity var1) {
      return this.method901(var1.getName().getString());
   }

   public void q3q0nmpF7() {
      if (!ClientModule.isClientUnavailable()) {
         for (AbstractClientPlayerEntity abstractclientplayerentity : Frog.THREAD.method230()) {
            if (abstractclientplayerentity instanceof FakePlayerModule.FakePlayerEntity && abstractclientplayerentity.isRemoved()) {
               this.lOR3wZ9.remove(abstractclientplayerentity);
            } else if (abstractclientplayerentity != null && abstractclientplayerentity.isDead()) {
               if (!this.lOR3wZ9.contains(abstractclientplayerentity)) {
                  Frog.EVENT_BUS.post(Type075.method1622(abstractclientplayerentity));
                  this.method903(abstractclientplayerentity);
                  this.lOR3wZ9.add(abstractclientplayerentity);
               }
            } else if (!this.lOR3wZ9.isEmpty()) {
               this.lOR3wZ9.remove(abstractclientplayerentity);
            }
         }
      }
   }

   @EventHandler
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      if (!ClientModule.isClientUnavailable()) {
         Packet packet = var1.getPacket();
         Entity entity;
         EntityStatusS2CPacket entitystatuss2cpacket;
         if (packet instanceof EntityStatusS2CPacket
            && (entitystatuss2cpacket = (EntityStatusS2CPacket)packet).getStatus() == 35
            && (entity = entitystatuss2cpacket.getEntity(mc.world)) instanceof PlayerEntity) {
            PlayerEntity playerentity = (PlayerEntity)entity;
            this.method904(playerentity);
         }
      }
   }

   public void method903(PlayerEntity var1) {
      this.L4g5q.remove(var1.getName().getString());
   }

   public void method904(PlayerEntity var1) {
      int i = 1;
      if (this.L4g5q.containsKey(var1.getName().getString())) {
         i = this.L4g5q.get(var1.getName().getString());
         this.L4g5q.put(var1.getName().getString(), ++i);
      } else {
         this.L4g5q.put(var1.getName().getString(), i);
      }

      Frog.EVENT_BUS.post(Type069.method1535(var1));
   }
}
