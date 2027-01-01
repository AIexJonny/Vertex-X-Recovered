package dev.asahikawa.recovered;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.other.DisconnectEvent;
import dev.asahikawa.recovered.other.ScreenChangeEvent;
import dev.asahikawa.recovered.other.Type024;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.block.Blocks;
import net.minecraft.block.EnderChestBlock;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.BlockPos.Mutable;

public class PlayerManager implements ClientAccess {
   public static Screen oF1D5M;
   public final DefaultedList<ItemStack> field_7Z9TC4 = DefaultedList.ofSize(27, ItemStack.EMPTY);
   public final Map<PlayerEntity, PlayerManager.EntityAttribute> VQoE1tI9O = new ConcurrentHashMap<>();
   public final CopyOnWriteArrayList<PlayerEntity> SS8n = new CopyOnWriteArrayList<>();
   public boolean zLI5l16j = false;
   private int OO59mNOSE;

   public PlayerManager() {
      Frog.EVENT_BUS.subscribe(this);
   }

   @EventHandler
   public void onDisconnect(DisconnectEvent var1) {
      this.SS8n.clear();
      this.VQoE1tI9O.clear();
      this.field_7Z9TC4.clear();
      this.zLI5l16j = false;
   }

   @EventHandler
   private void method1206(Type024 var1) {
      if (var1.G36NT.getBlock() instanceof EnderChestBlock && this.OO59mNOSE == 0) {
         this.OO59mNOSE = 1;
      }
   }

   @EventHandler
   private void onScreenChange(ScreenChangeEvent var1) {
      if (this.OO59mNOSE == 1 && var1.DMVui1 instanceof GenericContainerScreen) {
         this.OO59mNOSE = 2;
      } else if (this.OO59mNOSE != 0) {
         if (mc.currentScreen instanceof GenericContainerScreen) {
            GenericContainerScreenHandler genericcontainerscreenhandler = (GenericContainerScreenHandler)((GenericContainerScreen)mc.currentScreen)
               .getScreenHandler();
            if (genericcontainerscreenhandler != null) {
               Inventory inventory = genericcontainerscreenhandler.getInventory();

               for (int i = 0; i < 27; i++) {
                  this.field_7Z9TC4.set(i, inventory.getStack(i));
               }

               this.zLI5l16j = true;
               this.OO59mNOSE = 0;
            }
         }
      }
   }

   public void q3q0nmpF7() {
      if (!ClientModule.isClientUnavailable()) {
         if (oF1D5M != null && mc.currentScreen == null) {
            mc.setScreen(oF1D5M);
            oF1D5M = null;
         }

         this.SS8n.clear();

         for (PlayerEntity playerentity : Frog.THREAD.method230()) {
            this.VQoE1tI9O
               .put(
                  playerentity,
                  new PlayerManager.EntityAttribute(playerentity.getArmor(), playerentity.getAttributeValue(EntityAttributes.GENERIC_ARMOR_TOUGHNESS))
               );
            this.method1207(playerentity);
         }
      }
   }

   public boolean method62(PlayerEntity var1) {
      return this.SS8n.contains(var1);
   }

   private void method1207(PlayerEntity var1) {
      int i = MathHelper.floor(var1.getX() - 0.3F);
      int j = MathHelper.floor(var1.getX() + 0.3F);
      int k = MathHelper.floor(var1.getZ() - 0.3F);
      int l = MathHelper.floor(var1.getZ() + 0.3F);
      int i1 = MathHelper.floor(var1.getY());
      Box box = var1.getBoundingBox();
      Mutable mutable = new Mutable();

      for (int j1 = i; j1 <= j; j1++) {
         for (int k1 = k; k1 <= l; k1++) {
            for (int l1 = i1 - 1; l1 <= i1 + 2; l1++) {
               if (box.intersects(j1, l1, k1, j1 + 1.0, l1 + 1.0, k1 + 1.0) && mc.world.getBlockState(mutable.set(j1, l1, k1)).isOf(Blocks.COBWEB)) {
                  this.SS8n.add(var1);
                  return;
               }
            }
         }
      }
   }

   public record EntityAttribute(int armor, double toughness) {
   }
}
