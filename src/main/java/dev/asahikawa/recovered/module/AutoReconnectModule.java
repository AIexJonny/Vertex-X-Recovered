package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type058;
import dev.asahikawa.recovered.other.Type082;
import it.unimi.dsi.fastutil.Pair;
import it.unimi.dsi.fastutil.objects.ObjectObjectImmutablePair;
import java.util.HashMap;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;

public class AutoReconnectModule extends ClientModule {
   public static AutoReconnectModule INSTANCE;
   public final BooleanSetting rejoin = this.register(new BooleanSetting("Rejoin", true));
   public final NumberSetting delay = this.register(new NumberSetting("Delay", 5.0, 0.0, 20.0, 0.1).suffix("s"));
   public final BooleanSetting autoQueue = this.register(new BooleanSetting("AutoQueue", true));
   public final NumberSetting joinQueueDelay = this.register(new NumberSetting("JoinQueueDelay", 3.0, 0.0, 10.0, 0.1).suffix("s"));
   public final BooleanSetting autoAnswer = this.register(new BooleanSetting("AutoAnswer", true));
   public static boolean W7V2V99CU;
   private boolean Ec469ERs8;
   private final Stopwatch zyE9eRUQ = new Stopwatch();
   private final Stopwatch K0VW9gZqY = new Stopwatch();
   public Pair<ServerAddress, ServerInfo> Jl2pY;
   final String[] field_21uvZ = new String[]{"A", "B", "C"};
   public static final HashMap<String, String> DM6KD = new HashMap<String, String>() {
      {
         this.put("红石火把", "15");
         this.put("猪被闪电", "僵尸猪人");
         this.put("小箱子能", "27");
         this.put("开服年份", "2020");
         this.put("定位末地遗迹", "0");
         this.put("爬行者被闪电", "高压爬行者");
         this.put("大箱子能", "54");
         this.put("羊驼会主动", "不会");
         this.put("无限水", "3");
         this.put("挖掘速度最快", "金镐");
         this.put("凋灵死后", "下界之星");
         this.put("苦力怕的官方", "爬行者");
         this.put("南瓜的生长", "不需要");
         this.put("定位末地", "0");
      }
   };

   public AutoReconnectModule() {
      super("AutoReconnect", ClientModule.Category.Misc);
      this.setLocalizedName("自动重连");
      INSTANCE = this;
      Frog.EVENT_BUS.subscribe(new AutoReconnectModule.StaticListener());
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (this.autoQueue.getValue()
         && !this.Ec469ERs8
         && Type082.method1709(Items.COMPASS) != -1
         && this.zyE9eRUQ.passedSeconds(this.joinQueueDelay.getValue())) {
         Type082.fre9(Type082.method1709(Items.COMPASS));
         method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582()));
         this.zyE9eRUQ.reset();
      }

      if (isClientUnavailable()) {
         W7V2V99CU = false;
         this.Ec469ERs8 = false;
      } else {
         if (this.autoQueue.getValue()
            && !this.Ec469ERs8
            && mc.currentScreen instanceof GenericContainerScreen
            && this.K0VW9gZqY.passedSeconds(this.joinQueueDelay.getValue())) {
            GenericContainerScreenHandler genericcontainerscreenhandler = (GenericContainerScreenHandler)((GenericContainerScreen)mc.currentScreen)
               .getScreenHandler();
            if (genericcontainerscreenhandler != null && mc.player.currentScreenHandler.getCursorStack().isEmpty()) {
               int i = genericcontainerscreenhandler.getInventory().size();
               byte b1;
               if (i == 9) {
                  b1 = 4;
               } else if (i == 5) {
                  b1 = 2;
               } else {
                  b1 = -1;
               }

               byte b0 = b1;
               if (b0 != -1) {
                  ItemStack itemstack = genericcontainerscreenhandler.getInventory().getStack(b0);
                  if (itemstack != null && itemstack.getItem() == Items.COMPASS) {
                     mc.interactionManager.clickSlot(genericcontainerscreenhandler.syncId, b0, 0, SlotActionType.PICKUP, mc.player);
                     this.K0VW9gZqY.reset();
                  }
               }
            }
         }

         boolean flag;
         if (Type082.method1709(Items.COMPASS) != -1) {
            flag = true;
         } else {
            flag = false;
         }

         W7V2V99CU = flag;
      }
   }

   public boolean O77EE3U() {
      boolean flag;
      if (this.isEnabled() && this.rejoin.getValue() && !AutoLogModule.MZeL916) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   @Override
   public void onTick() {
      W7V2V99CU = false;
      this.Ec469ERs8 = false;
   }

   @Override
   public void onDisable() {
      W7V2V99CU = false;
      this.Ec469ERs8 = false;
   }

   @EventHandler
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      if (!isClientUnavailable()) {
         Packet packet = var1.getPacket();
         String s = null;
         if (packet instanceof GameMessageS2CPacket gamemessages2cpacket) {
            s = gamemessages2cpacket.content().getString();
            if (s.toLowerCase().contains("position in queue")) {
               this.Ec469ERs8 = true;
            }
         }

         if (this.autoAnswer.getValue()) {
            if (W7V2V99CU) {
               if (s != null) {
                  for (String s1 : DM6KD.keySet()) {
                     if (s.contains(s1)) {
                        for (String s2 : this.field_21uvZ) {
                           String s4 = DM6KD.get(s1);
                           String s3 = s2;
                           if (s.contains(s3 + "." + s4)) {
                              mc.getNetworkHandler().sendChatMessage(s2.toLowerCase());
                              return;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private class StaticListener {
      @EventHandler
      private void method725(Type058 var1) {
         AutoReconnectModule.this.Jl2pY = new ObjectObjectImmutablePair(var1.q9W8, var1.field_69fxv);
      }
   }
}
