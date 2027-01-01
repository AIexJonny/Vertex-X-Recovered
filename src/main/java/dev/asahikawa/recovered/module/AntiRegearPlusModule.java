package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.Type083;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.screen.ShulkerBoxScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class AntiRegearPlusModule extends ClientModule {
   public static AntiRegearPlusModule INSTANCE;
   public final NumberSetting speed = this.register(new NumberSetting("Speed", 0.0, 0.0, 1000.0, 1.0));
   private final Stopwatch Dfq06M4N = new Stopwatch();
   private final Stopwatch field_6HI1 = new Stopwatch();
   private final Stopwatch field_8oVH9U = new Stopwatch();
   private final Set<BlockPos> field_3E0Xhhb = new HashSet<>();
   private ShulkerBoxBlockEntity ZXw2 = null;

   public AntiRegearPlusModule() {
      super("AntiRegear+", "Automatically discards all items from nearby shulker boxes", ClientModule.Category.Combat);
      this.setLocalizedName("反补给+");
      INSTANCE = this;
   }

   @Override
   public void onEnable() {
      super.onEnable();
      if (isClientUnavailable()) {
         this.disable();
      } else {
         this.ZXw2 = null;
         this.field_3E0Xhhb.clear();
         this.Dfq06M4N.reset();
         this.field_6HI1.setElapsedMillis(100L);
         this.field_8oVH9U.reset();
      }
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!isClientUnavailable()) {
         if (mc.player.currentScreenHandler instanceof ShulkerBoxScreenHandler shulkerboxscreenhandler) {
            if (mc.currentScreen != null) {
               mc.currentScreen = null;
            }

            if (this.ZXw2 != null) {
               this.field_3E0Xhhb.add(this.ZXw2.getPos());
               this.ZXw2 = null;
            }

            if (this.Dfq06M4N.passedMillis(this.speed.getValue())) {
               int i = this.method89(shulkerboxscreenhandler);
               if (i == -1) {
                  mc.player.closeHandledScreen();
                  this.Dfq06M4N.reset();
                  this.field_6HI1.setElapsedMillis(100L);
               } else {
                  mc.interactionManager.clickSlot(shulkerboxscreenhandler.syncId, i, 1, SlotActionType.THROW, mc.player);
                  this.Dfq06M4N.reset();
               }
            }
         } else if (this.ZXw2 != null && this.field_8oVH9U.passedMillis(3000.0)) {
            this.field_3E0Xhhb.add(this.ZXw2.getPos());
            this.ZXw2 = null;
            this.field_6HI1.setElapsedMillis(100L);
         } else if (this.field_6HI1.passedMillis(100.0)) {
            ShulkerBoxBlockEntity shulkerboxblockentity = this.method90();
            if (shulkerboxblockentity == null) {
               if (this.ZXw2 == null) {
                  this.disable();
               }

               this.field_6HI1.reset();
            } else {
               Vec3d vec3d = shulkerboxblockentity.getPos().toCenterPos();
               BlockHitResult blockhitresult = new BlockHitResult(
                  new Vec3d(vec3d.x, shulkerboxblockentity.getPos().getY() + 1.0, vec3d.z), Direction.UP, shulkerboxblockentity.getPos(), false
               );
               mc.getNetworkHandler().sendPacket(new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, blockhitresult, 0));
               this.ZXw2 = shulkerboxblockentity;
               this.field_8oVH9U.reset();
               this.field_6HI1.reset();
            }
         }
      }
   }

   private int method89(ShulkerBoxScreenHandler var1) {
      for (int i = 0; i < 27; i++) {
         if (!var1.getSlot(i).getStack().isEmpty()) {
            return i;
         }
      }

      return -1;
   }

   private ShulkerBoxBlockEntity method90() {
      for (BlockEntity blockentity : Type083.method1774()) {
         if (blockentity instanceof ShulkerBoxBlockEntity shulkerboxblockentity && !this.field_3E0Xhhb.contains(shulkerboxblockentity.getPos())) {
            return shulkerboxblockentity;
         }
      }

      return null;
   }
}
