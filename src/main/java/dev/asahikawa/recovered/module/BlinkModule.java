package dev.asahikawa.recovered.module;

import com.mojang.authlib.GameProfile;
import dev.asahikawa.asm.accessors.IExplosionS2CPacket;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.KeybindSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.other.Type014;
import java.awt.Color;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.KeepAliveC2SPacket;
import net.minecraft.network.packet.c2s.play.AdvancementTabC2SPacket;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientStatusC2SPacket;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.RequestCommandCompletionsC2SPacket;
import net.minecraft.network.packet.c2s.play.TeleportConfirmC2SPacket;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.Vec3d;

public class BlinkModule extends ClientModule {
   public static BlinkModule INSTANCE;
   public static OtherClientPlayerEntity OtCa;
   final CopyOnWriteArrayList<Packet<?>> field_2y2gM0 = new CopyOnWriteArrayList<>();
   public final BooleanSetting render = this.register(new BooleanSetting("Render", true));
   public final BooleanSetting pauseModule = this.register(new BooleanSetting("PauseModule", true));
   public final BooleanSetting lagbackCheck = this.register(new BooleanSetting("LagbackCheck", true));
   private final BooleanSetting onlyMove = this.register(new BooleanSetting("OnlyMove", true));
   private final BooleanSetting velocity = this.register(new BooleanSetting("Velocity", false));
   private final BooleanSetting limitPackets = this.register(new BooleanSetting("LimitPackets", false));
   private final NumberSetting maxPackets = this.register(new NumberSetting("MaxPackets", 60.0, 0.0, 200.0, this.limitPackets::getValue));
   private final BooleanSetting pulse = this.register(new BooleanSetting("Pulse", false));
   private final NumberSetting factor = this.register(new NumberSetting("Factor", 1.0, 0.0, 10.0, this.pulse::getValue));
   public final BooleanSetting indicator = this.register(new BooleanSetting("Indicator", true).method1830());
   private final ColorSetting color = this.register(new ColorSetting("Color", new Color(255, 255, 255, 255), this.indicator::Fuhpk));
   private final NumberSetting yOffset = this.register(new NumberSetting("YOffset", 0, -200, 200, this.indicator::Fuhpk));
   final KeybindSetting cancel = this.register(new KeybindSetting("Cancel", -1));
   private boolean field_0S8Q1ZasE;
   private Vec3d CL0YSZ;
   private float QOA1I0r46;
   private float Y23B1oezz;

   public BlinkModule() {
      super("Blink", ClientModule.Category.Exploit);
      this.setLocalizedName("瞬移");
      INSTANCE = this;
   }

   @Override
   public void onRender2D(DrawContext var1, float var2) {
      if (this.indicator.getValue()) {
         int k = this.field_2y2gM0.size();
         String s = "Blinking.. (" + k + ")";
         TextRenderer textrenderer = mc.textRenderer;
         int i = mc.getWindow().getScaledWidth() / 2 - mc.textRenderer.getWidth(s) / 2;
         int j = mc.getWindow().getScaledHeight() / 2;
         Objects.requireNonNull(mc.textRenderer);
         var1.drawText(textrenderer, s, i, j + 9 - this.yOffset.getInt(), this.color.getValue().getRGB(), true);
      }
   }

   @EventHandler
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      if (!isClientUnavailable() && this.velocity.getValue()) {
         if (var1.getPacket() instanceof ExplosionS2CPacket explosions2cpacket) {
            IExplosionS2CPacket iexplosions2cpacket = (IExplosionS2CPacket)explosions2cpacket;
            iexplosions2cpacket.setVelocityX(0.0F);
            iexplosions2cpacket.setVelocityY(0.0F);
            iexplosions2cpacket.setVelocityZ(0.0F);
         } else {
            Packet packet = var1.getPacket();
            EntityVelocityUpdateS2CPacket entityvelocityupdates2cpacket;
            if (packet instanceof EntityVelocityUpdateS2CPacket
               && (entityvelocityupdates2cpacket = (EntityVelocityUpdateS2CPacket)packet).getEntityId() == mc.player.getId()) {
               var1.cancel();
            }
         }
      }
   }

   @Override
   public void onEnable() {
      this.field_2y2gM0.clear();
      if (isClientUnavailable()) {
         this.disable();
      } else {
         this.CL0YSZ = mc.player.getPos();
         this.QOA1I0r46 = mc.player.getYaw();
         this.Y23B1oezz = mc.player.getPitch();
         if (this.render.getValue()) {
            OtCa = new OtherClientPlayerEntity(
               mc.world, new GameProfile(UUID.fromString("11451466-6666-6666-6666-666666666601"), mc.player.getName().getString())
            );
            OtCa.copyPositionAndRotation(mc.player);
            OtCa.bodyYaw = mc.player.bodyYaw;
            OtCa.headYaw = mc.player.headYaw;
            OtCa.getInventory().clone(mc.player.getInventory());
            mc.world.addEntity(OtCa);
         }
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (mc.player.isDead()) {
         this.field_2y2gM0.clear();
         this.disable();
      } else if (this.cancel.method1797()) {
         this.P5BRdkx();
      } else if (this.limitPackets.getValue() && this.field_2y2gM0.size() > this.maxPackets.getValue()) {
         this.P5BRdkx();
      } else {
         if (this.pulse.getValue() && this.field_2y2gM0.size() > this.factor.getValue() * 10.0) {
            this.field_0S8Q1ZasE = true;

            for (Packet packet : this.field_2y2gM0) {
               mc.getNetworkHandler().sendPacket(packet);
            }

            this.field_2y2gM0.clear();
            if (OtCa != null) {
               OtCa.copyPositionAndRotation(mc.player);
               OtCa.setHeadYaw(mc.player.headYaw);
               OtCa.setBodyYaw(mc.player.bodyYaw);
            }

            this.field_0S8Q1ZasE = false;
         }
      }
   }

   @Override
   public void onUpdate() {
      if (this.isEnabled()) {
         this.field_2y2gM0.clear();
         this.disable();
      }
   }

   @EventHandler
   public void onPacketEventSend(PacketEvent.Send var1) {
      if (!this.field_0S8Q1ZasE) {
         Packet packet = var1.getPacket();
         if (!(packet instanceof ChatMessageC2SPacket)) {
            if (!(packet instanceof RequestCommandCompletionsC2SPacket)) {
               if (!(packet instanceof CommandExecutionC2SPacket)) {
                  if (!(packet instanceof TeleportConfirmC2SPacket)) {
                     if (!(packet instanceof KeepAliveC2SPacket)) {
                        if (!(packet instanceof AdvancementTabC2SPacket)) {
                           if (!(packet instanceof ClientStatusC2SPacket)) {
                              if (!(packet instanceof ClickSlotC2SPacket)) {
                                 if (!this.onlyMove.getValue()
                                       && (
                                          var1.getPacket() instanceof PlayerActionC2SPacket
                                             || var1.getPacket() instanceof ClientCommandC2SPacket
                                             || var1.getPacket() instanceof HandSwingC2SPacket
                                             || var1.getPacket() instanceof PlayerInteractEntityC2SPacket
                                             || var1.getPacket() instanceof PlayerInteractBlockC2SPacket
                                             || var1.getPacket() instanceof PlayerInteractItemC2SPacket
                                       )
                                    || var1.getPacket() instanceof PlayerMoveC2SPacket) {
                                    var1.cancel();
                                    this.field_2y2gM0.add(var1.getPacket());
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @EventHandler
   public void onPacketEventReceive2(PacketEvent.Receive var1) {
      if (this.lagbackCheck.getValue() && var1.getPacket() instanceof PlayerPositionLookS2CPacket) {
         this.P5BRdkx();
      }
   }

   private void P5BRdkx() {
      mc.player.setPosition(this.CL0YSZ);
      mc.player.setYaw(this.QOA1I0r46);
      mc.player.setPitch(this.Y23B1oezz);
      this.field_2y2gM0.clear();
      this.disable();
   }

   @Override
   public void onDisable() {
      if (isClientUnavailable()) {
         this.field_2y2gM0.clear();
         this.disable();
      } else {
         if (OtCa != null) {
            OtCa.kill();
            OtCa.setRemoved(RemovalReason.KILLED);
            OtCa.onRemoved();
            OtCa = null;
         }

         for (Packet packet : this.field_2y2gM0) {
            mc.getNetworkHandler().sendPacket(packet);
         }
      }
   }

   @Override
   public String getInfo() {
      return String.valueOf(this.field_2y2gM0.size());
   }
}
