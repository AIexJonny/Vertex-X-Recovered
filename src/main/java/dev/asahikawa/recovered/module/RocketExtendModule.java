package dev.asahikawa.recovered.module;

import dev.asahikawa.asm.accessors.IFireworkRocketEntity;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.FireworkTickEvent;
import it.unimi.dsi.fastutil.ints.IntListIterator;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.s2c.play.EntitiesDestroyS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;

public class RocketExtendModule extends ClientModule {
   final List<CommonPongC2SPacket> dSE5SL0 = new ArrayList<>();
   private final Stopwatch w6hJ421 = new Stopwatch();
   private final NumberSetting time = this.register(new NumberSetting("Time", 10.0, 0.0, 50.0, 0.1));
   private boolean b3jjlUX4;
   private FireworkRocketEntity field_6KZ10;

   public RocketExtendModule() {
      super("RocketExtend", ClientModule.Category.Exploit);
      this.setLocalizedName("烟花延长");
   }

   @Override
   public void onDisable() {
      if (this.field_6KZ10 != null) {
         ((IFireworkRocketEntity)this.field_6KZ10).hookExplodeAndRemove();
      }

      this.field_6KZ10 = null;
      this.b3jjlUX4 = false;

      for (CommonPongC2SPacket commonpongc2spacket : this.dSE5SL0) {
         mc.getNetworkHandler().sendPacket(commonpongc2spacket);
      }

      this.dSE5SL0.clear();
   }

   @EventHandler
   public void onFireworkTick(FireworkTickEvent var1) {
      if (mc.player != null) {
         if (mc.player.isFallFlying()
            && this.field_6KZ10 != var1.method1818()
            && ((IFireworkRocketEntity)var1.method1818()).hookWasShotByEntity()
            && ((IFireworkRocketEntity)var1.method1818()).getShooter() == mc.player) {
            this.b3jjlUX4 = true;
            var1.cancel();
            this.field_6KZ10 = var1.method1818();
            this.w6hJ421.reset();
         }
      }
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!isClientUnavailable()) {
         if (this.b3jjlUX4) {
            if (!mc.player.isFallFlying() || mc.player.isOnGround() || this.w6hJ421.passedSeconds(this.time.getValue())) {
               this.b3jjlUX4 = false;
               if (this.field_6KZ10 != null) {
                  ((IFireworkRocketEntity)this.field_6KZ10).hookExplodeAndRemove();
                  this.field_6KZ10 = null;
               }

               for (CommonPongC2SPacket commonpongc2spacket : this.dSE5SL0) {
                  mc.getNetworkHandler().sendPacket(commonpongc2spacket);
               }

               this.dSE5SL0.clear();
            }
         }
      }
   }

   @EventHandler
   public void onPacketEventSend(PacketEvent.Send var1) {
      if (mc.player != null && mc.world != null) {
         if (var1.getPacket() instanceof CommonPongC2SPacket commonpongc2spacket && this.b3jjlUX4 && mc.player.isFallFlying()) {
            var1.cancel();
            this.dSE5SL0.add(commonpongc2spacket);
         }
      }
   }

   @EventHandler
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      if (!isClientUnavailable() && mc.player.isFallFlying() && this.b3jjlUX4) {
         if (var1.getPacket() instanceof EntitiesDestroyS2CPacket entitiesdestroys2cpacket && this.field_6KZ10 != null) {
            IntListIterator intlistiterator = entitiesdestroys2cpacket.getEntityIds().iterator();

            while (intlistiterator.hasNext()) {
               int i = intlistiterator.next();
               if (i == this.field_6KZ10.getId()) {
                  var1.cancel();
                  return;
               }
            }
         }

         if (var1.getPacket() instanceof PlayerPositionLookS2CPacket) {
            this.b3jjlUX4 = false;
            if (this.field_6KZ10 != null) {
               ((IFireworkRocketEntity)this.field_6KZ10).hookExplodeAndRemove();
               this.field_6KZ10 = null;
            }

            for (CommonPongC2SPacket commonpongc2spacket : this.dSE5SL0) {
               mc.getNetworkHandler().sendPacket(commonpongc2spacket);
            }

            this.dSE5SL0.clear();
         }
      }
   }
}
