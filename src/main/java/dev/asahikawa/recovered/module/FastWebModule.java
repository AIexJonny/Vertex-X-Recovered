package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.RenderTickEvent;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type071;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.CobwebBlock;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class FastWebModule extends ClientModule {
   public static FastWebModule INSTANCE;
   public final EnumSetting<FastWebModule.Mode> mode = this.register(new EnumSetting<>("Mode", FastWebModule.Mode.Vanilla));
   public final BooleanSetting onlySneak = this.register(new BooleanSetting("OnlySneak", true));
   public final BooleanSetting grim = this.register(new BooleanSetting("Grim", false).method1830());
   public final BooleanSetting abortPacket = this.register(new BooleanSetting("AbortPacket", true, this.grim::Fuhpk));
   public final NumberSetting xZSpeed = this.register(new NumberSetting("XZSpeed", 25.0, 0.0, 100.0, 0.1, () -> {
      boolean flag;
      if (this.mode.getValue() == FastWebModule.Mode.Custom) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).suffix("%"));
   public final NumberSetting ySpeed = this.register(new NumberSetting("YSpeed", 100.0, 0.0, 100.0, 0.1, () -> {
      boolean flag;
      if (this.mode.getValue() == FastWebModule.Mode.Custom) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).suffix("%"));
   private final NumberSetting speed = this.register(new NumberSetting("Speed", 3.0, 0.0, 8.0, () -> {
      boolean flag;
      if (this.mode.getValue() != FastWebModule.Mode.Vanilla && this.mode.getValue() != FastWebModule.Mode.Strict) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }));
   private boolean J3I3E = false;

   public FastWebModule() {
      super("FastWeb", "So you don't need to keep timer on keybind", ClientModule.Category.Movement);
      this.setLocalizedName("蜘蛛网加速");
      INSTANCE = this;
   }

   @Override
   public String getInfo() {
      return this.mode.getValue().name();
   }

   @EventHandler
   public void method17(Type014 var1) {
      FastWebModule fastwebmodule5;
      boolean flag1;
      label69: {
         FastWebModule fastwebmodule4;
         label68:
         if (!mc.player.isOnGround()) {
            FastWebModule fastwebmodule = this;
            FastWebModule fastwebmodule2;
            if (!mc.options.sneakKey.isPressed()) {
               FastWebModule fastwebmodule1 = fastwebmodule;
               if (this.onlySneak.getValue()) {
                  fastwebmodule4 = fastwebmodule1;
                  break label68;
               }

               fastwebmodule2 = fastwebmodule1;
            } else {
               fastwebmodule2 = fastwebmodule;
            }

            if (Frog.PLAYER.method62(mc.player)) {
               FastWebModule fastwebmodule3 = fastwebmodule2;
               flag1 = true;
               fastwebmodule5 = fastwebmodule3;
               break label69;
            }

            fastwebmodule4 = fastwebmodule2;
         } else {
            fastwebmodule4 = this;
         }

         flag1 = false;
         fastwebmodule5 = fastwebmodule4;
      }

      boolean flag = fastwebmodule5.J3I3E = flag1;
      if (this.J3I3E && this.mode.is(FastWebModule.Mode.Vanilla)) {
         Type071.method1555(-this.speed.getValue());
      }

      if (this.grim.getValue() && (mc.options.sneakKey.isPressed() || !this.onlySneak.getValue())) {
         for (BlockPos blockpos : this.method63()) {
            if (this.abortPacket.getValue()) {
               mc.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(Action.ABORT_DESTROY_BLOCK, blockpos, Direction.DOWN));
            }

            mc.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(Action.STOP_DESTROY_BLOCK, blockpos, Direction.DOWN));
         }
      }
   }

   @EventHandler(priority = -100)
   public void onRenderTick(RenderTickEvent var1) {
      if (this.J3I3E && this.mode.getValue() == FastWebModule.Mode.Strict) {
         var1.fre9(this.speed.getFloat());
      }
   }

   public List<BlockPos> method63() {
      byte b0 = 2;
      ArrayList arraylist = new ArrayList();

      for (int i = b0; i > -b0; i--) {
         for (int j = b0; j > -b0; j--) {
            for (int k = b0; k > -b0; k--) {
               BlockPos blockpos = BlockPos.ofFloored(mc.player.getX() + i, mc.player.getY() + j, mc.player.getZ() + k);
               if ((!(mc.player.getPos().distanceTo(blockpos.toCenterPos()) > 1.0) || !(mc.player.getEyePos().distanceTo(blockpos.toCenterPos()) > 1.0))
                  && mc.world.getBlockState(blockpos).getBlock() instanceof CobwebBlock) {
                  arraylist.add(blockpos);
               }
            }
         }
      }

      return arraylist;
   }

   public enum Mode {
      Vanilla,
      Strict,
      Custom,
      Ignore;
   }
}
