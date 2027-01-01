package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.other.InteractItemEvent;
import dev.asahikawa.recovered.other.KeyboardInputEvent;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type071;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class NoSlowModule extends ClientModule {
   public static NoSlowModule INSTANCE;
   final Queue<ClickSlotC2SPacket> juqG = new LinkedList<>();
   final AtomicBoolean N833O24k6 = new AtomicBoolean();
   private final EnumSetting<NoSlowModule.Mode> mode = this.register(new EnumSetting<>("Mode", NoSlowModule.Mode.Vanilla));
   private final BooleanSetting soulSand = this.register(new BooleanSetting("SoulSand", true));
   private final BooleanSetting sneak = this.register(new BooleanSetting("Sneak", false));
   private final BooleanSetting climb = this.register(new BooleanSetting("Climb", false));
   private final BooleanSetting gui = this.register(new BooleanSetting("Gui", true));
   private final BooleanSetting allowSneak = this.register(new BooleanSetting("AllowSneak", false, this.gui::getValue));
   private final EnumSetting<NoSlowModule.Bypass> guiMoveBypass = this.register(new EnumSetting<>("GuiMoveBypass", NoSlowModule.Bypass.None));
   boolean BR6f8 = false;
   int B9t2P = 0;

   public NoSlowModule() {
      super("NoSlow", ClientModule.Category.Movement);
      this.setLocalizedName("无减速");
      INSTANCE = this;
   }

   private static float method1734(long var0) {
      int j = (int)(var0 >> 32);
      int var1 = (int)var0;
      int i = j;
      if (i == var1) {
         return 0.0F;
      } else {
         return i != 0 ? 1.0F : -1.0F;
      }
   }

   @Override
   public String getInfo() {
      return this.mode.getValue().name();
   }

   @EventHandler
   public void method17(Type014 var1) {
      this.BR6f8 = mc.player.isUsingItem();
      this.B9t2P--;
      if (this.BR6f8) {
         this.B9t2P = 2;
      }

      if (this.BR6f8 && !mc.player.isRiding() && !mc.player.isFallFlying()) {
         switch ((NoSlowModule.Mode)this.mode.getValue()) {
            case NCP:
               mc.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(mc.player.getInventory().selectedSlot));
               break;
            case Grim:
               if (mc.player.getActiveHand() == Hand.OFF_HAND) {
                  method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582()));
               } else {
                  method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.OFF_HAND, var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582()));
               }
               break;
            case GrimPacket:
               mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, 1, 0, SlotActionType.PICKUP, mc.player);
               if (mc.player.getActiveHand() == Hand.OFF_HAND) {
                  method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582()));
               } else {
                  method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.OFF_HAND, var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582()));
               }
         }
      }

      if (this.gui.getValue() && !(mc.currentScreen instanceof ChatScreen)) {
         for (KeyBinding keybinding : new KeyBinding[]{mc.options.backKey, mc.options.leftKey, mc.options.rightKey}) {
            keybinding.setPressed(
               InputUtil.isKeyPressed(mc.getWindow().getHandle(), InputUtil.fromTranslationKey(keybinding.getBoundKeyTranslationKey()).getCode())
            );
         }

         KeyBinding keybinding6;
         boolean flag;
         label115: {
            KeyBinding keybinding4;
            label131: {
               KeyBinding keybinding18 = mc.options.jumpKey;
               KeyBinding keybinding3;
               if (ElytraFlyModule.INSTANCE.isEnabled()) {
                  KeyBinding keybinding1 = keybinding18;
                  if (ElytraFlyModule.INSTANCE.mode.is(ElytraFlyModule.Mode.Bounce)) {
                     KeyBinding keybinding2 = keybinding1;
                     if (ElytraFlyModule.INSTANCE.autoJump.getValue()) {
                        keybinding4 = keybinding2;
                        break label131;
                     }

                     keybinding3 = keybinding2;
                  } else {
                     keybinding3 = keybinding1;
                  }
               } else {
                  keybinding3 = keybinding18;
               }

               if (!InputUtil.isKeyPressed(mc.getWindow().getHandle(), InputUtil.fromTranslationKey(mc.options.jumpKey.getBoundKeyTranslationKey()).getCode())) {
                  KeyBinding keybinding5 = keybinding3;
                  flag = false;
                  keybinding6 = keybinding5;
                  break label115;
               }

               keybinding4 = keybinding3;
            }

            flag = true;
            keybinding6 = keybinding4;
         }

         KeyBinding keybinding10;
         boolean flag1;
         label104: {
            keybinding6.setPressed(flag);
            KeyBinding keybinding16 = mc.options.forwardKey;
            KeyBinding keybinding8;
            if (!AutoWalkModule.INSTANCE.method78()) {
               KeyBinding keybinding7 = keybinding16;
               if (!InputUtil.isKeyPressed(
                  mc.getWindow().getHandle(), InputUtil.fromTranslationKey(mc.options.forwardKey.getBoundKeyTranslationKey()).getCode()
               )) {
                  KeyBinding keybinding9 = keybinding7;
                  flag1 = false;
                  keybinding10 = keybinding9;
                  break label104;
               }

               keybinding8 = keybinding7;
            } else {
               keybinding8 = keybinding16;
            }

            flag1 = true;
            keybinding10 = keybinding8;
         }

         KeyBinding keybinding15;
         boolean flag2;
         label98: {
            KeyBinding keybinding13;
            label132: {
               keybinding10.setPressed(flag1);
               KeyBinding keybinding17 = mc.options.sprintKey;
               KeyBinding keybinding12;
               if (SprintModule.INSTANCE.isEnabled()) {
                  KeyBinding keybinding11 = keybinding17;
                  if (!SprintModule.INSTANCE.method919()) {
                     keybinding13 = keybinding11;
                     break label132;
                  }

                  keybinding12 = keybinding11;
               } else {
                  keybinding12 = keybinding17;
               }

               if (!InputUtil.isKeyPressed(mc.getWindow().getHandle(), InputUtil.fromTranslationKey(mc.options.sprintKey.getBoundKeyTranslationKey()).getCode())
                  )
                {
                  KeyBinding keybinding14 = keybinding12;
                  flag2 = false;
                  keybinding15 = keybinding14;
                  break label98;
               }

               keybinding13 = keybinding12;
            }

            flag2 = true;
            keybinding15 = keybinding13;
         }

         keybinding15.setPressed(flag2);
         if (this.allowSneak.getValue()) {
            mc.options
               .sneakKey
               .setPressed(
                  InputUtil.isKeyPressed(mc.getWindow().getHandle(), InputUtil.fromTranslationKey(mc.options.sneakKey.getBoundKeyTranslationKey()).getCode())
               );
         }
      }
   }

   @EventHandler(priority = 100)
   public void onKeyboardInput(KeyboardInputEvent var1) {
      if (this.sneak.getValue()) {
         var1.cancel();
      }

      if (this.gui.getValue() && !(mc.currentScreen instanceof ChatScreen)) {
         for (KeyBinding keybinding : new KeyBinding[]{mc.options.backKey, mc.options.leftKey, mc.options.rightKey}) {
            keybinding.setPressed(
               InputUtil.isKeyPressed(mc.getWindow().getHandle(), InputUtil.fromTranslationKey(keybinding.getBoundKeyTranslationKey()).getCode())
            );
         }

         KeyBinding keybinding6;
         boolean flag;
         label86: {
            KeyBinding keybinding4;
            label100: {
               KeyBinding keybinding18 = mc.options.jumpKey;
               KeyBinding keybinding3;
               if (ElytraFlyModule.INSTANCE.isEnabled()) {
                  KeyBinding keybinding1 = keybinding18;
                  if (ElytraFlyModule.INSTANCE.mode.is(ElytraFlyModule.Mode.Bounce)) {
                     KeyBinding keybinding2 = keybinding1;
                     if (ElytraFlyModule.INSTANCE.autoJump.getValue()) {
                        keybinding4 = keybinding2;
                        break label100;
                     }

                     keybinding3 = keybinding2;
                  } else {
                     keybinding3 = keybinding1;
                  }
               } else {
                  keybinding3 = keybinding18;
               }

               if (!InputUtil.isKeyPressed(mc.getWindow().getHandle(), InputUtil.fromTranslationKey(mc.options.jumpKey.getBoundKeyTranslationKey()).getCode())) {
                  KeyBinding keybinding5 = keybinding3;
                  flag = false;
                  keybinding6 = keybinding5;
                  break label86;
               }

               keybinding4 = keybinding3;
            }

            flag = true;
            keybinding6 = keybinding4;
         }

         KeyBinding keybinding10;
         boolean flag1;
         label75: {
            keybinding6.setPressed(flag);
            KeyBinding keybinding16 = mc.options.forwardKey;
            KeyBinding keybinding8;
            if (!AutoWalkModule.INSTANCE.method78()) {
               KeyBinding keybinding7 = keybinding16;
               if (!InputUtil.isKeyPressed(
                  mc.getWindow().getHandle(), InputUtil.fromTranslationKey(mc.options.forwardKey.getBoundKeyTranslationKey()).getCode()
               )) {
                  KeyBinding keybinding9 = keybinding7;
                  flag1 = false;
                  keybinding10 = keybinding9;
                  break label75;
               }

               keybinding8 = keybinding7;
            } else {
               keybinding8 = keybinding16;
            }

            flag1 = true;
            keybinding10 = keybinding8;
         }

         KeyBinding keybinding15;
         boolean flag2;
         label69: {
            KeyBinding keybinding13;
            label101: {
               keybinding10.setPressed(flag1);
               KeyBinding keybinding17 = mc.options.sprintKey;
               KeyBinding keybinding12;
               if (SprintModule.INSTANCE.isEnabled()) {
                  KeyBinding keybinding11 = keybinding17;
                  if (!SprintModule.INSTANCE.method919()) {
                     keybinding13 = keybinding11;
                     break label101;
                  }

                  keybinding12 = keybinding11;
               } else {
                  keybinding12 = keybinding17;
               }

               if (!InputUtil.isKeyPressed(mc.getWindow().getHandle(), InputUtil.fromTranslationKey(mc.options.sprintKey.getBoundKeyTranslationKey()).getCode())
                  )
                {
                  KeyBinding keybinding14 = keybinding12;
                  flag2 = false;
                  keybinding15 = keybinding14;
                  break label69;
               }

               keybinding13 = keybinding12;
            }

            flag2 = true;
            keybinding15 = keybinding13;
         }

         keybinding15.setPressed(flag2);
         if (this.allowSneak.getValue()) {
            mc.options
               .sneakKey
               .setPressed(
                  InputUtil.isKeyPressed(mc.getWindow().getHandle(), InputUtil.fromTranslationKey(mc.options.sneakKey.getBoundKeyTranslationKey()).getCode())
               );
         }

         mc.player.input.pressingForward = mc.options.forwardKey.isPressed();
         mc.player.input.pressingBack = mc.options.backKey.isPressed();
         mc.player.input.pressingLeft = mc.options.leftKey.isPressed();
         mc.player.input.pressingRight = mc.options.rightKey.isPressed();
         byte b1 = mc.player.input.pressingBack ? (byte)1 : (byte)0;
         byte b0 = mc.player.input.pressingForward ? (byte)1 : (byte)0;
         mc.player.input.movementForward = method1734((long)b0 << 32 | b1 & 4294967295L);
         byte b3 = mc.player.input.pressingRight ? (byte)1 : (byte)0;
         byte b2 = mc.player.input.pressingLeft ? (byte)1 : (byte)0;
         mc.player.input.movementSideways = method1734((long)b2 << 32 | b3 & 4294967295L);
         mc.player.input.jumping = mc.options.jumpKey.isPressed();
         mc.player.input.sneaking = mc.options.sneakKey.isPressed();
      }
   }

   @EventHandler
   public void onInteractItem(InteractItemEvent var1) {
      if (var1.method181()) {
         if (this.B9t2P > 0) {
            mc.itemUseCooldown = 0;
            var1.cancel();
         } else if (this.mode.is(NoSlowModule.Mode.GrimPacket)
            && mc.player != null
            && mc.player.getStackInHand(var1.d5mjOH284).getItem().getComponents().contains(DataComponentTypes.FOOD)) {
            mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, 1, 0, SlotActionType.PICKUP, mc.player);
         }
      }
   }

   @EventHandler
   public void onPacketEventSend(PacketEvent.Send var1) {
      if (!isClientUnavailable()) {
         PlayerInteractItemC2SPacket playerinteractitemc2spacket;
         Packet packet;
         if (this.mode.is(NoSlowModule.Mode.Drop)
            && (packet = var1.getPacket()) instanceof PlayerInteractItemC2SPacket
            && (playerinteractitemc2spacket = (PlayerInteractItemC2SPacket)packet).getHand() == Hand.MAIN_HAND
            && mc.player.getMainHandStack().getItem().getComponents().contains(DataComponentTypes.FOOD)) {
            mc.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(Action.DROP_ITEM, BlockPos.ORIGIN, Direction.DOWN));
         } else if (Type071.method1546() && !this.N833O24k6.get()) {
            if (var1.getPacket() instanceof ClickSlotC2SPacket clickslotc2spacket) {
               switch ((NoSlowModule.Bypass)this.guiMoveBypass.getValue()) {
                  case NCP:
                     if (mc.player.isOnGround()
                        && !mc.world.getBlockCollisions(mc.player, mc.player.getBoundingBox().offset(0.0, 0.0656, 0.0)).iterator().hasNext()) {
                        if (mc.player.isSprinting()) {
                           mc.getNetworkHandler()
                              .sendPacket(
                                 new ClientCommandC2SPacket(mc.player, net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode.STOP_SPRINTING)
                              );
                        }

                        mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 0.0656, mc.player.getZ(), false));
                     }
                     break;
                  case NCP2:
                     if (mc.player.isOnGround()
                        && !mc.world.getBlockCollisions(mc.player, mc.player.getBoundingBox().offset(0.0, 2.71875E-7, 0.0)).iterator().hasNext()) {
                        if (mc.player.isSprinting()) {
                           mc.getNetworkHandler()
                              .sendPacket(
                                 new ClientCommandC2SPacket(mc.player, net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode.STOP_SPRINTING)
                              );
                        }

                        mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 2.71875E-7, mc.player.getZ(), false));
                     }
                     break;
                  case Grim:
                     if (clickslotc2spacket.getActionType() != SlotActionType.PICKUP && clickslotc2spacket.getActionType() != SlotActionType.PICKUP_ALL) {
                        mc.getNetworkHandler().sendPacket(new CloseHandledScreenC2SPacket(0));
                     }
                     break;
                  case Delay:
                     this.juqG.add(clickslotc2spacket);
                     var1.cancel();
               }
            }

            if (var1.getPacket() instanceof CloseHandledScreenC2SPacket && this.guiMoveBypass.is(NoSlowModule.Bypass.Delay)) {
               this.N833O24k6.set(true);

               while (!this.juqG.isEmpty()) {
                  mc.getNetworkHandler().sendPacket((Packet)this.juqG.poll());
               }

               this.N833O24k6.set(false);
            }
         }
      }
   }

   @EventHandler
   public void onPacketEventSent(PacketEvent.Sent var1) {
      if (var1.getPacket() instanceof ClickSlotC2SPacket && mc.player.isSprinting() && this.guiMoveBypass.is(NoSlowModule.Bypass.NCP)) {
         mc.getNetworkHandler()
            .sendPacket(new ClientCommandC2SPacket(mc.player, net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode.START_SPRINTING));
      }
   }

   public boolean method1735() {
      boolean flag;
      if (!this.isEnabled()
         || this.mode.getValue() == NoSlowModule.Mode.None
         || (this.mode.getValue() == NoSlowModule.Mode.Drop || this.mode.getValue() == NoSlowModule.Mode.GrimPacket) && !this.BR6f8) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public boolean method1736() {
      boolean flag;
      if (this.isEnabled() && this.soulSand.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public boolean method1737() {
      boolean flag;
      if (this.isEnabled() && this.climb.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private enum Bypass {
      None,
      NCP,
      NCP2,
      Grim,
      Delay;
   }

   public enum Mode {
      Vanilla,
      NCP,
      Grim,
      GrimPacket,
      Drop,
      None;
   }
}
