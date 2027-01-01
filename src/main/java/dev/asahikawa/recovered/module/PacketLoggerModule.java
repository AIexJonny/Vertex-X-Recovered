package dev.asahikawa.recovered.module;

import dev.asahikawa.asm.accessors.ICloseHandledScreenC2SPacket;
import dev.asahikawa.asm.accessors.ICommonPongC2SPacket;
import dev.asahikawa.asm.accessors.IHandSwingC2SPacket;
import dev.asahikawa.asm.accessors.IPlayerActionC2SPacket;
import dev.asahikawa.asm.accessors.IPlayerInteractBlockC2SPacket;
import dev.asahikawa.asm.accessors.IPlayerInteractItemC2SPacket;
import dev.asahikawa.asm.accessors.IUpdateSelectedSlotC2SPacket;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.CommandManager;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.other.Event047;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientStatusC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PickFromInventoryC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.TeleportConfirmC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.VehicleMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.LookAndOnGround;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.OnGroundOnly;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.util.hit.BlockHitResult;

public class PacketLoggerModule extends ClientModule {
   public static PacketLoggerModule INSTANCE;
   private final BooleanSetting moveFull = this.register(new BooleanSetting("MoveFull", true));
   private final BooleanSetting movePosition = this.register(new BooleanSetting("MovePosition", true));
   private final BooleanSetting moveLook = this.register(new BooleanSetting("MoveLook", true));
   private final BooleanSetting moveGround = this.register(new BooleanSetting("MoveGround", true));
   private final BooleanSetting vehicleMove = this.register(new BooleanSetting("VehicleMove", true));
   private final BooleanSetting playerAction = this.register(new BooleanSetting("PlayerAction", true));
   private final BooleanSetting updateSlot = this.register(new BooleanSetting("UpdateSlot", true));
   private final BooleanSetting handSwing = this.register(new BooleanSetting("HandSwing", true));
   private final BooleanSetting pong = this.register(new BooleanSetting("Pong", true));
   private final BooleanSetting interactEntity = this.register(new BooleanSetting("InteractEntity", true));
   private final BooleanSetting interactBlock = this.register(new BooleanSetting("InteractBlock", true));
   private final BooleanSetting interactItem = this.register(new BooleanSetting("InteractItem", true));
   private final BooleanSetting closeScreen = this.register(new BooleanSetting("CloseScreen", true));
   private final BooleanSetting clientCommand = this.register(new BooleanSetting("ClientCommand", true));
   private final BooleanSetting clientStatus = this.register(new BooleanSetting("ClientStatus", true));
   private final BooleanSetting clickSlot = this.register(new BooleanSetting("ClickSlot", true));
   private final BooleanSetting pickInventory = this.register(new BooleanSetting("PickInventory", true));
   private final BooleanSetting teleportConfirm = this.register(new BooleanSetting("TeleportConfirm", true));
   private final BooleanSetting s2cVelocity = this.register(new BooleanSetting("S2cVelocity", true));

   public PacketLoggerModule() {
      super("PacketLogger", ClientModule.Category.Misc);
      this.setLocalizedName("数据包记录");
      INSTANCE = this;
   }

   private void method800(String var1, Object... var2) {
      String s = String.format(var1, var2);
      CommandManager.method1538(s);
   }

   @EventHandler(priority = 999999)
   public void method801(Event047 var1) {
      if (this.s2cVelocity.getValue() && var1.method508() == mc.player) {
         this.method800("S2C Velocity, x: %s, y: %s, z: %s, isExplosion: %s", var1.DyfdmL4(), var1.cry2dN3u(), var1.D0383(), var1.method969());
      }
   }

   @EventHandler(priority = -999999)
   public void onPacketEventSend(PacketEvent.Send var1) {
      Packet packet = var1.getPacket();
      if (packet instanceof Full full && this.moveFull.getValue()) {
         StringBuilder stringbuilder = new StringBuilder();
         stringbuilder.append("PlayerMove Full - ");
         if (full.changesPosition()) {
            stringbuilder.append("x: ").append(full.getX(0.0)).append(", y: ").append(full.getY(0.0)).append(", z: ").append(full.getZ(0.0)).append(" ");
         }

         if (full.changesLook()) {
            stringbuilder.append("yaw: ").append(full.getYaw(0.0F)).append(", pitch: ").append(full.getPitch(0.0F)).append(" ");
         }

         stringbuilder.append(" onground: ").append(full.isOnGround());
         this.method800(stringbuilder.toString());
      }

      if (packet instanceof PositionAndOnGround positionandonground && this.movePosition.getValue()) {
         StringBuilder stringbuilder1 = new StringBuilder();
         stringbuilder1.append("PlayerMove PosGround - ");
         if (positionandonground.changesPosition()) {
            stringbuilder1.append("x: ")
               .append(positionandonground.getX(0.0))
               .append(", y: ")
               .append(positionandonground.getY(0.0))
               .append(", z: ")
               .append(positionandonground.getZ(0.0))
               .append(" ");
         }

         stringbuilder1.append(" onground: ").append(positionandonground.isOnGround());
         this.method800(stringbuilder1.toString());
      }

      if (packet instanceof LookAndOnGround lookandonground && this.moveLook.getValue()) {
         StringBuilder stringbuilder2 = new StringBuilder();
         stringbuilder2.append("PlayerMove LookGround - ");
         if (lookandonground.changesLook()) {
            stringbuilder2.append("yaw: ").append(lookandonground.getYaw(0.0F)).append(", pitch: ").append(lookandonground.getPitch(0.0F)).append(" ");
         }

         stringbuilder2.append(" onground: ").append(lookandonground.isOnGround());
         this.method800(stringbuilder2.toString());
      }

      if (packet instanceof OnGroundOnly ongroundonly && this.moveGround.getValue()) {
         boolean flag = ongroundonly.isOnGround();
         this.method800("PlayerMove Ground - onground: " + flag);
      }

      if (packet instanceof VehicleMoveC2SPacket vehiclemovec2spacket && this.vehicleMove.getValue()) {
         this.method800(
            "VehicleMove - x: %s, y: %s, z: %s, yaw: %s, pitch: %s",
            vehiclemovec2spacket.getX(),
            vehiclemovec2spacket.getY(),
            vehiclemovec2spacket.getZ(),
            vehiclemovec2spacket.getYaw(),
            vehiclemovec2spacket.getPitch()
         );
      }

      if (packet instanceof PlayerActionC2SPacket playeractionc2spacket) {
         IPlayerActionC2SPacket iplayeractionc2spacket = (IPlayerActionC2SPacket)playeractionc2spacket;
         if (this.playerAction.getValue() && iplayeractionc2spacket.getDirection() != null) {
            this.method800(
               "PlayerAction - action: %s, direction: %s, pos: %s",
               iplayeractionc2spacket.getAction().name(),
               iplayeractionc2spacket.getDirection().name(),
               iplayeractionc2spacket.getPos().toShortString()
            );
         }
      }

      if (packet instanceof UpdateSelectedSlotC2SPacket updateselectedslotc2spacket && this.updateSlot.getValue()) {
         this.method800("UpdateSlot - slot: %d", ((IUpdateSelectedSlotC2SPacket)updateselectedslotc2spacket).getSelectedSlot());
      }

      if (packet instanceof HandSwingC2SPacket handswingc2spacket && this.handSwing.getValue()) {
         this.method800("HandSwing - hand: %s", ((IHandSwingC2SPacket)handswingc2spacket).getHand().name());
      }

      if (packet instanceof CommonPongC2SPacket commonpongc2spacket && this.pong.getValue()) {
         this.method800("Pong - %d", ((ICommonPongC2SPacket)commonpongc2spacket).getParameter());
      }

      if (packet instanceof PlayerInteractEntityC2SPacket playerinteractentityc2spacket && this.interactEntity.getValue()) {
         this.method800(
            "InteractEntity - Entity: %s, id: %s",
            CriticalsModule.method395(playerinteractentityc2spacket).getName().getString(),
            CriticalsModule.method395(playerinteractentityc2spacket).getId()
         );
      }

      if (packet instanceof PlayerInteractBlockC2SPacket playerinteractblockc2spacket) {
         IPlayerInteractBlockC2SPacket iplayerinteractblockc2spacket = (IPlayerInteractBlockC2SPacket)playerinteractblockc2spacket;
         if (this.interactBlock.getValue()) {
            BlockHitResult blockhitresult = iplayerinteractblockc2spacket.getBlockHitResult();
            this.method800(
               "InteractBlock - pos: %s, dir: %s, hand: %s",
               blockhitresult.getBlockPos().toShortString(),
               blockhitresult.getSide().name(),
               iplayerinteractblockc2spacket.getHand().name()
            );
         }
      }

      if (packet instanceof PlayerInteractItemC2SPacket playerinteractitemc2spacket && this.interactItem.getValue()) {
         this.method800("InteractItem - hand: %s", ((IPlayerInteractItemC2SPacket)playerinteractitemc2spacket).getHand().name());
      }

      if (packet instanceof CloseHandledScreenC2SPacket closehandledscreenc2spacket && this.closeScreen.getValue()) {
         this.method800("CloseScreen - id: %s", ((ICloseHandledScreenC2SPacket)closehandledscreenc2spacket).getSyncId());
      }

      if (packet instanceof ClientCommandC2SPacket clientcommandc2spacket && this.clientCommand.getValue()) {
         this.method800("ClientCommand - mode: %s", clientcommandc2spacket.getMode().name());
      }

      if (packet instanceof ClientStatusC2SPacket clientstatusc2spacket && this.clientStatus.getValue()) {
         this.method800("ClientStatus - mode: %s", clientstatusc2spacket.getMode().name());
      }

      if (packet instanceof ClickSlotC2SPacket clickslotc2spacket && this.clickSlot.getValue()) {
         this.method800(
            "ClickSlot - type: %s, slot: %s, button: %s, id: %s",
            clickslotc2spacket.getActionType().name(),
            clickslotc2spacket.getSlot(),
            clickslotc2spacket.getButton(),
            clickslotc2spacket.getSyncId()
         );
      }

      if (packet instanceof PickFromInventoryC2SPacket pickfrominventoryc2spacket && this.pickInventory.getValue()) {
         this.method800("PickInventory - slot: %s", pickfrominventoryc2spacket.getSlot());
      }

      if (packet instanceof TeleportConfirmC2SPacket teleportconfirmc2spacket && this.teleportConfirm.getValue()) {
         this.method800("TeleportConfirm - id: %s", teleportconfirmc2spacket.getTeleportId());
      }
   }
}
