package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.Enum054;
import dev.asahikawa.recovered.other.Enum073;
import dev.asahikawa.recovered.other.PlayerTickEvent;
import dev.asahikawa.recovered.other.Type002;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type082;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.util.Hand;

public class AutoPearlModule extends ClientModule {
   public static AutoPearlModule INSTANCE;
   public static boolean G74tP5O5E = false;
   public final BooleanSetting inventorySwap = this.register(new BooleanSetting("InventorySwap", true));
   private final EnumSetting<Enum073> timing = this.register(new EnumSetting<>("Timing", Enum073.All));
   public final EnumSetting<Enum054> swing = this.register(new EnumSetting<>("Swing", Enum054.All));
   private final BooleanSetting rotation = this.register(new BooleanSetting("Rotation", true));
   private final BooleanSetting yawStep = this.register(new BooleanSetting("YawStep", false).method1830());
   private final BooleanSetting fallFlying = this.register(new BooleanSetting("FallFlying", true, this.yawStep::Fuhpk));
   private final NumberSetting steps = this.register(new NumberSetting("Steps", 0.05, 0.0, 1.0, 0.01, this.yawStep::Fuhpk));
   private final NumberSetting fov = this.register(new NumberSetting("Fov", 20.0, 0.0, 360.0, 0.1, this.yawStep::Fuhpk));
   private final NumberSetting priority = this.register(new NumberSetting("Priority", 100, 0, 100, this.yawStep::Fuhpk));
   private final BooleanSetting sync = this.register(new BooleanSetting("Sync", true, this.yawStep::Fuhpk));

   public AutoPearlModule() {
      super("AutoPearl", ClientModule.Category.Player);
      this.setLocalizedName("扔珍珠");
      INSTANCE = this;
   }

   @Override
   public void onEnable() {
      if (isClientUnavailable()) {
         this.disable();
      } else {
         if (INSTANCE.inventorySwap.getValue()) {
            if (Type082.method1732(Items.ENDER_PEARL) == -1) {
               this.disable();
               return;
            }
         } else if (Type082.method1709(Items.ENDER_PEARL) == -1) {
            this.disable();
            return;
         }

         if (!this.method27()) {
            if (!this.inventorySwap.getValue() || Type046.IJOI2()) {
               if (!BlinkModule.INSTANCE.isEnabled() || !BlinkModule.INSTANCE.pauseModule.getValue()) {
                  this.method193(mc.player.getYaw(), mc.player.getPitch());
                  this.disable();
               }
            }
         }
      }
   }

   @EventHandler
   public void onPlayerTick(PlayerTickEvent var1) {
      if (!isClientUnavailable()) {
         if ((!this.timing.is(Enum073.Pre) || !var1.method180()) && (!this.timing.is(Enum073.Post) || !var1.method181())) {
            if (!BlinkModule.INSTANCE.isEnabled() || !BlinkModule.INSTANCE.pauseModule.getValue()) {
               if (!this.method27()) {
                  this.method193(mc.player.getYaw(), mc.player.getPitch());
                  this.disable();
               } else if (Frog.ROTATION.method1566(mc.player.getYaw(), mc.player.getPitch(), this.fov.getFloat())) {
                  if (this.sync.getValue()) {
                     this.method193(mc.player.getYaw(), mc.player.getPitch());
                  } else {
                     G74tP5O5E = true;
                     if (mc.player.getMainHandStack().getItem() == Items.ENDER_PEARL) {
                        method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582()));
                        Type046.method946(Hand.MAIN_HAND, this.swing.getValue());
                     } else {
                        int i;
                        if (this.inventorySwap.getValue() && (i = Type082.method1732(Items.ENDER_PEARL)) != -1) {
                           Type082.fre9(i, mc.player.getInventory().selectedSlot);
                           method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582()));
                           Type046.method946(Hand.MAIN_HAND, this.swing.getValue());
                           Type082.fre9(i, mc.player.getInventory().selectedSlot);
                           Type046.method947();
                        } else {
                           i = Type082.method1709(Items.ENDER_PEARL);
                           if (i != -1) {
                              int j = mc.player.getInventory().selectedSlot;
                              Type082.fre9(i);
                              method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582()));
                              Type046.method946(Hand.MAIN_HAND, this.swing.getValue());
                              Type082.fre9(j);
                           }
                        }
                     }

                     G74tP5O5E = false;
                  }

                  this.disable();
               }
            }
         }
      }
   }

   @EventHandler
   public void method22(Type002 var1) {
      if (this.method27()) {
         var1.method8(mc.player.getYaw(), mc.player.getPitch(), this.steps.getFloat(), this.priority.getFloat());
      }
   }

   private boolean method27() {
      if (this.fallFlying.getValue() || !mc.player.isFallFlying() && (!ElytraFlyModule.INSTANCE.isEnabled() || !ElytraFlyModule.INSTANCE.method1518())) {
         boolean flag;
         if (this.yawStep.getValue() && !VelocityModule.INSTANCE.c1gbd7Qj()) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      } else {
         return false;
      }
   }

   public void method193(float var1, float var2) {
      G74tP5O5E = true;
      if (mc.player.getMainHandStack().getItem() == Items.ENDER_PEARL) {
         if (this.rotation.getValue()) {
            Frog.ROTATION.method1562(var1, var2);
         }

         method1298(var2x -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var2x, var1, var2));
         Type046.method946(Hand.MAIN_HAND, this.swing.getValue());
         if (this.rotation.getValue()) {
            Frog.ROTATION.method1559();
         }
      } else {
         int i;
         if (this.inventorySwap.getValue() && (i = Type082.method1732(Items.ENDER_PEARL)) != -1) {
            Type082.fre9(i, mc.player.getInventory().selectedSlot);
            if (this.rotation.getValue()) {
               Frog.ROTATION.method1562(var1, var2);
            }

            method1298(var2x -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var2x, var1, var2));
            Type046.method946(Hand.MAIN_HAND, this.swing.getValue());
            Type082.fre9(i, mc.player.getInventory().selectedSlot);
            Type046.method947();
            if (this.rotation.getValue()) {
               Frog.ROTATION.method1559();
            }
         } else {
            i = Type082.method1709(Items.ENDER_PEARL);
            if (i != -1) {
               int j = mc.player.getInventory().selectedSlot;
               Type082.fre9(i);
               if (this.rotation.getValue()) {
                  Frog.ROTATION.method1562(var1, var2);
               }

               method1298(var2x -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var2x, var1, var2));
               Type046.method946(Hand.MAIN_HAND, this.swing.getValue());
               Type082.fre9(j);
               if (this.rotation.getValue()) {
                  Frog.ROTATION.method1559();
               }
            }
         }
      }

      G74tP5O5E = false;
   }
}
