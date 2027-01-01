package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.KeybindSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.other.MoveEvent;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type059;
import java.awt.Color;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.OnGroundOnly;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class ChorusControlModule extends ClientModule {
   final KeybindSetting confirm = this.register(new KeybindSetting("Confirm", -1));
   private final ColorSetting color = this.register(new ColorSetting("Color", new Color(255, 255, 255, 100)));
   Vec3d bGK4 = null;
   PlayerPositionLookS2CPacket awH30U1UH = null;
   boolean field_4YjE3YJZ = false;
   int wlz42AS = 0;

   public ChorusControlModule() {
      super("ChorusControl", ClientModule.Category.Exploit);
      this.setLocalizedName("紫颂果控制");
   }

   @Override
   public void onDisable() {
      if (this.awH30U1UH != null) {
         this.awH30U1UH.apply(mc.getNetworkHandler());
         this.method313();
      }
   }

   private void method313() {
      this.awH30U1UH = null;
      this.bGK4 = null;
   }

   @EventHandler(priority = -200)
   public void onMove(MoveEvent var1) {
      if (this.awH30U1UH != null) {
         var1.method412(0.0);
         var1.method413(0.0);
         var1.method414(0.0);
      }
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      if (this.bGK4 != null) {
         Type059.method1429(
            var1,
            new Box(
               this.bGK4.getX() - 0.3, this.bGK4.getY(), this.awH30U1UH.getZ() - 0.3, this.bGK4.getX() + 0.3, this.bGK4.getY() + 1.85, this.bGK4.getZ() + 0.3
            ),
            this.color.getValue()
         );
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (mc.player.getActiveItem() != null) {
         if (mc.player.getActiveItem().getItem() == Items.CHORUS_FRUIT) {
            this.field_4YjE3YJZ = true;
         } else if (this.field_4YjE3YJZ) {
            this.wlz42AS++;
            if (this.wlz42AS > 5) {
               this.field_4YjE3YJZ = false;
               this.wlz42AS = 0;
            }
         }

         if (this.confirm.method1797() && this.awH30U1UH != null) {
            this.awH30U1UH.apply(mc.getNetworkHandler());
            this.method313();
         }
      }
   }

   @EventHandler
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      if (var1.getPacket() instanceof PlayerPositionLookS2CPacket playerpositionlooks2cpacket && (this.field_4YjE3YJZ || this.bGK4 != null)) {
         this.awH30U1UH = playerpositionlooks2cpacket;
         this.bGK4 = new Vec3d(this.awH30U1UH.getX(), this.awH30U1UH.getY(), this.awH30U1UH.getZ());
         var1.cancel();
      }
   }

   @EventHandler
   public void onPacketEventSend(PacketEvent.Send var1) {
      if (this.awH30U1UH != null
         && (
            var1.getPacket() instanceof PlayerMoveC2SPacket
               || var1.getPacket() instanceof Full
               || var1.getPacket() instanceof LookAndOnGround
               || var1.getPacket() instanceof OnGroundOnly
               || var1.getPacket() instanceof PositionAndOnGround
         )) {
         var1.cancel();
      }
   }
}
