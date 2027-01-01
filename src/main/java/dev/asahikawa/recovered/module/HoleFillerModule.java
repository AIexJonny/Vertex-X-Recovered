package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.Type007;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type036;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;

public class HoleFillerModule extends ClientModule {
   public static HoleFillerModule INSTANCE;
   public final NumberSetting placeDelay = this.register(new NumberSetting("PlaceDelay", 50, 0, 500).suffix("ms"));
   public final BooleanSetting inAirPause = this.register(new BooleanSetting("InAirPause", true));
   private final Stopwatch b49IV6C4v = new Stopwatch();
   private final NumberSetting blocksPer = this.register(new NumberSetting("BlocksPer", 1, 1, 8));
   private final NumberSetting placeRange = this.register(new NumberSetting("PlaceRange", 5.0, 0.0, 8.0).suffix("m"));
   private final NumberSetting enemyRange = this.register(new NumberSetting("EnemyRange", 6.0, 0.0, 8.0).suffix("m"));
   private final NumberSetting holeRange = this.register(new NumberSetting("HoleRange", 2.0, 0.0, 8.0).suffix("m"));
   private final NumberSetting selfRange = this.register(new NumberSetting("SelfRange", 2.0, 0.0, 8.0).suffix("m"));
   private final NumberSetting predict = this.register(new NumberSetting("Predict", 1, 1, 8).suffix("tick"));
   private final BooleanSetting detectMining = this.register(new BooleanSetting("DetectMining", false));
   private final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", true));
   private final BooleanSetting packetPlace = this.register(new BooleanSetting("PacketPlace", true));
   private final BooleanSetting breakSetting = this.register(new BooleanSetting("Break", true).method1830());
   private final BooleanSetting eatingPause = this.register(new BooleanSetting("EatingPause", true, this.breakSetting::Fuhpk));
   private final BooleanSetting usingPause = this.register(new BooleanSetting("UsingPause", true));
   private final BooleanSetting inventorySwap = this.register(new BooleanSetting("InventorySwap", true));
   private final BooleanSetting web = this.register(new BooleanSetting("Web", true));
   int p4z93dCU = 0;

   public HoleFillerModule() {
      super("HoleFiller", ClientModule.Category.Combat);
      this.setLocalizedName("自动填坑");
      INSTANCE = this;
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (this.b49IV6C4v.passedMillis((long)this.placeDelay.getValue())) {
         if (!this.inventorySwap.getValue() || Type046.IJOI2()) {
            this.p4z93dCU = 0;
            if (this.method52() != -1) {
               if (!BlinkModule.INSTANCE.isEnabled() || !BlinkModule.INSTANCE.pauseModule.getValue()) {
                  if (!this.usingPause.getValue() || !mc.player.isUsingItem()) {
                     if (!this.inAirPause.getValue() || mc.player.isOnGround()) {
                        Type036.method761(this.enemyRange.getValue())
                           .stream()
                           .flatMap(var1x -> Type083.method1779(this.holeRange.getFloat(), Type007.method166(var1x, this.predict.getInt())).stream())
                           .filter(
                              var1x -> {
                                 boolean flag;
                                 if (!(var1x.toCenterPos().distanceTo(mc.player.getPos()) > this.selfRange.getValue())
                                    || !Frog.HOLE.method1528(var1x, true, true, false) && !Frog.HOLE.method1530(var1x)) {
                                    flag = false;
                                 } else {
                                    flag = true;
                                 }

                                 return flag;
                              }
                           )
                           .distinct()
                           .forEach(this::method906);
                     }
                  }
               }
            }
         }
      }
   }

   private void method906(BlockPos var1) {
      if (var1 != null) {
         if (!this.detectMining.getValue() || !Frog.BREAK.method1352(var1)) {
            if (this.p4z93dCU < this.blocksPer.getValue()) {
               int i = this.method52();
               if (i != -1) {
                  if (Type083.method1744(var1, this.placeRange.getValue(), true)) {
                     if (this.breakSetting.getValue()) {
                        Type036.method762(var1, this.rotate.getValue(), this.eatingPause.getValue());
                     } else if (Type083.method1748(var1, false)) {
                        return;
                     }

                     int j = mc.player.getInventory().selectedSlot;
                     this.cry2dN3u(i);
                     Type083.method1754(var1, this.rotate.getValue(), this.packetPlace.getValue());
                     if (this.inventorySwap.getValue()) {
                        this.cry2dN3u(i);
                        Type046.method947();
                     } else {
                        this.cry2dN3u(j);
                     }

                     this.p4z93dCU++;
                     this.b49IV6C4v.reset();
                  }
               }
            }
         }
      }
   }

   private void cry2dN3u(int var1) {
      if (this.inventorySwap.getValue()) {
         Type082.fre9(var1, mc.player.getInventory().selectedSlot);
      } else {
         Type082.fre9(var1);
      }
   }

   private int method52() {
      if (this.inventorySwap.getValue()) {
         return this.web.getValue() && Type082.method1731(Blocks.COBWEB) != -1 ? Type082.method1731(Blocks.COBWEB) : Type082.method1731(Blocks.OBSIDIAN);
      } else {
         return this.web.getValue() && Type082.method108(Blocks.COBWEB) != -1 ? Type082.method108(Blocks.COBWEB) : Type082.method108(Blocks.OBSIDIAN);
      }
   }
}
