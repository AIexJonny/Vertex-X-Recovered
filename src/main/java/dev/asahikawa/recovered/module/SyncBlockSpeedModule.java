package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.MoveEvent;
import dev.asahikawa.recovered.other.RenderTickEvent;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type071;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CobwebBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;

public class SyncBlockSpeedModule extends ClientModule {
   public static SyncBlockSpeedModule INSTANCE;
   public final NumberSetting speed = this.register(new NumberSetting("Speed", 10.0, 0.0, 20.0, 1.0).suffix("%"));
   public final NumberSetting anchorSpeed = this.register(new NumberSetting("AnchorSpeed", 3.0, 0.0, 20.0, 1.0).suffix("%"));
   public final EnumSetting<SyncBlockSpeedModule.Mode> mode = this.register(new EnumSetting<>("Mode", SyncBlockSpeedModule.Mode.Vanilla));
   public final BooleanSetting onlySneak = this.register(new BooleanSetting("OnlySneak", true));
   public final BooleanSetting grim = this.register(new BooleanSetting("Grim", false).method1830());
   public final BooleanSetting abortPacket = this.register(new BooleanSetting("AbortPacket", true, this.grim::Fuhpk));
   public final NumberSetting xZSpeed = this.register(new NumberSetting("XZSpeed", 25.0, 0.0, 100.0, 0.1, () -> {
      boolean flag;
      if (this.mode.getValue() == SyncBlockSpeedModule.Mode.Custom) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).suffix("%"));
   public final NumberSetting ySpeed = this.register(new NumberSetting("YSpeed", 100.0, 0.0, 100.0, 0.1, () -> {
      boolean flag;
      if (this.mode.getValue() == SyncBlockSpeedModule.Mode.Custom) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).suffix("%"));
   private final NumberSetting fallSpeed = this.register(new NumberSetting("FallSpeed", 3.0, 0.0, 8.0, () -> {
      boolean flag;
      if (this.mode.getValue() != SyncBlockSpeedModule.Mode.Vanilla && this.mode.getValue() != SyncBlockSpeedModule.Mode.Strict) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }));
   private boolean field_8K3TsH = false;

   public SyncBlockSpeedModule() {
      super("SyncBlockSpeed", "Same speed in blocks and cobwebs.", ClientModule.Category.Movement);
      this.setLocalizedName("同步方块内移动速度");
      INSTANCE = this;
   }

   @Override
   public String getInfo() {
      return this.mode.getValue().name();
   }

   @Override
   public void onDisable() {
      this.field_8K3TsH = false;
   }

   @EventHandler
   public void onMove(MoveEvent var1) {
      if (!isClientUnavailable()) {
         boolean flag = Type046.method938();
         boolean flag1 = this.method62(mc.player);
         if (flag || flag1) {
            double d5;
            if (AutoAnchorModule.INSTANCE.Z3a1l == null) {
               d5 = this.speed.getValue();
            } else {
               d5 = this.anchorSpeed.getValue();
            }

            double d0 = d5;
            if (this.mode.is(SyncBlockSpeedModule.Mode.Custom)) {
               d0 *= this.xZSpeed.getValue() / 100.0;
            }

            double d1 = 0.002873 * d0;
            double d2 = mc.player.input.movementForward;
            double d3 = mc.player.input.movementSideways;
            double d4 = mc.player.getYaw();
            if (d2 == 0.0 && d3 == 0.0) {
               var1.method412(0.0);
               var1.method414(0.0);
            } else {
               if (d2 != 0.0 && d3 != 0.0) {
                  d2 *= Math.sin(Math.PI / 4);
                  d3 *= Math.cos(Math.PI / 4);
               }

               var1.method412(d2 * d1 * -Math.sin(Math.toRadians(d4)) + d3 * d1 * Math.cos(Math.toRadians(d4)));
               var1.method414(d2 * d1 * Math.cos(Math.toRadians(d4)) - d3 * d1 * -Math.sin(Math.toRadians(d4)));
            }
         }
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (!isClientUnavailable()) {
         boolean flag1;
         if (!mc.options.sneakKey.isPressed() && this.onlySneak.getValue()) {
            flag1 = false;
         } else {
            flag1 = true;
         }

         boolean flag;
         SyncBlockSpeedModule syncblockspeedmodule4;
         boolean flag2;
         label69: {
            flag = flag1;
            SyncBlockSpeedModule syncblockspeedmodule3;
            if (!mc.player.isOnGround()) {
               SyncBlockSpeedModule syncblockspeedmodule = this;
               if (flag) {
                  SyncBlockSpeedModule syncblockspeedmodule1 = syncblockspeedmodule;
                  if (this.method62(mc.player)) {
                     SyncBlockSpeedModule syncblockspeedmodule2 = syncblockspeedmodule1;
                     flag2 = true;
                     syncblockspeedmodule4 = syncblockspeedmodule2;
                     break label69;
                  }

                  syncblockspeedmodule3 = syncblockspeedmodule1;
               } else {
                  syncblockspeedmodule3 = syncblockspeedmodule;
               }
            } else {
               syncblockspeedmodule3 = this;
            }

            flag2 = false;
            syncblockspeedmodule4 = syncblockspeedmodule3;
         }

         syncblockspeedmodule4.field_8K3TsH = flag2;
         if (this.field_8K3TsH && this.mode.is(SyncBlockSpeedModule.Mode.Vanilla)) {
            Type071.method1555(-this.fallSpeed.getValue());
         }

         if (this.grim.getValue() && flag) {
            for (BlockPos blockpos : this.method63()) {
               if (this.abortPacket.getValue()) {
                  mc.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(Action.ABORT_DESTROY_BLOCK, blockpos, Direction.DOWN));
               }

               mc.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(Action.STOP_DESTROY_BLOCK, blockpos, Direction.DOWN));
            }
         }
      }
   }

   @EventHandler(priority = -100)
   public void onRenderTick(RenderTickEvent var1) {
      if (this.field_8K3TsH && this.mode.getValue() == SyncBlockSpeedModule.Mode.Strict) {
         var1.fre9(this.fallSpeed.getFloat());
      }
   }

   public boolean method62(PlayerEntity var1) {
      if (var1 != null && mc.world != null) {
         Box box = var1.getBoundingBox();
         int i = MathHelper.floor(box.minX);
         int j = MathHelper.floor(box.maxX);
         int k = MathHelper.floor(box.minY);
         int l = MathHelper.floor(box.maxY);
         int i1 = MathHelper.floor(box.minZ);
         int j1 = MathHelper.floor(box.maxZ);

         for (int k1 = i; k1 <= j; k1++) {
            for (int l1 = k; l1 <= l; l1++) {
               for (int i2 = i1; i2 <= j1; i2++) {
                  BlockPos blockpos = new BlockPos(k1, l1, i2);
                  if (mc.world.getBlockState(blockpos).isOf(Blocks.COBWEB) && box.intersects(new Box(blockpos))) {
                     return true;
                  }
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public List<BlockPos> method63() {
      byte b0 = 2;
      ArrayList arraylist = new ArrayList();

      for (int i = b0; i > -b0; i--) {
         for (int j = b0; j > -b0; j--) {
            for (int k = b0; k > -b0; k--) {
               BlockPos blockpos = BlockPos.ofFloored(mc.player.getX() + i, mc.player.getY() + j, mc.player.getZ() + k);
               BlockState blockstate = mc.world.getBlockState(blockpos);
               if ((!(mc.player.getPos().distanceTo(blockpos.toCenterPos()) > 1.0) || !(mc.player.getEyePos().distanceTo(blockpos.toCenterPos()) > 1.0))
                  && blockstate.getBlock() instanceof CobwebBlock) {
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
