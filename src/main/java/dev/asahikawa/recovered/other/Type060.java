package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientAccess;
import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

final class Type060 implements ClientAccess {
   private ScreenHandler jk21BNjiS;
   private ItemStack[] uV840B4;
   private ItemStack[] aw3u0;
   private long JNQ7;
   private int Y8Hjw692;
   private int field_5i6TV2h5;
   private int field_18Q5;
   private int field_8Q209T;
   private boolean field_1O78F;
   private boolean OL82;
   private boolean w0t87c;

   boolean method1442() {
      boolean flag;
      if (this.jk21BNjiS != null) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   void method313() {
      this.jk21BNjiS = null;
      this.uV840B4 = this.aw3u0 = null;
      this.field_1O78F = this.w0t87c = false;
      this.field_5i6TV2h5 = this.field_18Q5 = this.field_8Q209T = 0;
   }

   boolean method1443() {
      boolean flag;
      if (this.field_8Q209T < 10 && !this.w0t87c) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   void method1444(ScreenHandler var1, int var2, int var3, SlotActionType var4) {
      if (!this.method1442() && mc.player.currentScreenHandler == var1) {
         if (this.uV840B4 == null) {
            this.uV840B4 = new ItemStack[var1.slots.size()];

            for (int i = 0; i < this.uV840B4.length; i++) {
               this.uV840B4[i] = var1.getSlot(i).getStack().copy();
            }
         }

         Type060 type0602;
         boolean flag2;
         boolean flag3;
         if (var4 == SlotActionType.THROW) {
            boolean flag = this.w0t87c;
            Type060 type060 = this;
            flag3 = true;
            flag2 = flag;
            type0602 = type060;
         } else {
            boolean flag1 = this.w0t87c;
            Type060 type0601 = this;
            flag3 = false;
            flag2 = flag1;
            type0602 = type0601;
         }

         type0602.w0t87c = flag2 | flag3;
         this.field_8Q209T++;
         mc.interactionManager.clickSlot(var1.syncId, var2, var3, var4, mc.player);
      }
   }

   boolean method1445(ScreenHandler var1) {
      if (this.uV840B4 == null) {
         return this.method1442();
      }

      if (mc.player.currentScreenHandler != var1) {
         this.method313();
         return false;
      }

      this.aw3u0 = new ItemStack[this.uV840B4.length];
      boolean flag = false;

      for (int i = 0; i < this.uV840B4.length; i++) {
         Slot slot = var1.getSlot(i);
         if (!ItemStack.areEqual(this.uV840B4[i], slot.getStack())) {
            this.aw3u0[i] = slot.getStack().copy();
            flag = true;
            slot.setStackNoCallbacks(this.uV840B4[i]);
         }
      }

      this.uV840B4 = null;
      if (!flag && !this.w0t87c && var1.getCursorStack().isEmpty()) {
         this.method313();
         return false;
      } else {
         this.method1446(var1);
         return true;
      }
   }

   void method1446(ScreenHandler var1) {
      this.jk21BNjiS = var1;
      this.field_5i6TV2h5 = 0;
      this.method1447();
   }

   private void method1447() {
      this.field_1O78F = false;
      this.JNQ7 = System.nanoTime();
      mc.getNetworkHandler()
         .sendPacket(
            new ClickSlotC2SPacket(this.jk21BNjiS.syncId, -1, -1, 0, SlotActionType.PICKUP, this.jk21BNjiS.getCursorStack().copy(), new Int2ObjectArrayMap())
         );
   }

   void method1448(ScreenHandler var1, InventoryS2CPacket var2) {
      if (var1 == this.jk21BNjiS && var2.getSyncId() == var1.syncId && var2.getContents().size() == var1.slots.size()) {
         this.field_1O78F = true;
         this.Y8Hjw692 = var2.getRevision();
         this.OL82 = var2.getCursorStack().isEmpty();
         if (this.aw3u0 != null) {
            for (int i = 0; i < this.aw3u0.length; i++) {
               if (this.aw3u0[i] != null && !ItemStack.areEqual(this.aw3u0[i], (ItemStack)var2.getContents().get(i))) {
                  this.OL82 = false;
                  break;
               }
            }
         }
      }
   }

   Type060.Result method1449(ScreenHandler var1) {
      if (this.jk21BNjiS == null) {
         return Type060.Result.IDLE;
      }

      if (this.jk21BNjiS != var1) {
         this.method313();
         return Type060.Result.CHANGED;
      }

      if (!this.field_1O78F || !this.OL82 || !var1.getCursorStack().isEmpty() || var1.getRevision() != this.Y8Hjw692 && !this.method1450(var1)) {
         if (!this.field_1O78F && System.nanoTime() - this.JNQ7 < 2500000000L) {
            return Type060.Result.WAITING;
         }

         if (this.field_5i6TV2h5++ == 0) {
            this.method1447();
            return Type060.Result.WAITING;
         }

         boolean flag1;
         if (this.field_1O78F && var1.getRevision() == this.Y8Hjw692 && !this.w0t87c && var1.getCursorStack().isEmpty() && this.field_18Q5 == 0) {
            flag1 = true;
         } else {
            flag1 = false;
         }

         boolean flag = flag1;
         this.method313();
         if (!flag) {
            return Type060.Result.FAILED;
         }

         this.field_18Q5 = 1;
         return Type060.Result.CORRECTED;
      } else {
         this.method313();
         return Type060.Result.CONFIRMED;
      }
   }

   private boolean method1450(ScreenHandler var1) {
      if (this.aw3u0 == null) {
         return false;
      }

      for (int i = 0; i < this.aw3u0.length; i++) {
         if (this.aw3u0[i] != null && !ItemStack.areEqual(var1.getSlot(i).getStack(), this.aw3u0[i])) {
            return false;
         }
      }

      return true;
   }

   enum Result {
      IDLE,
      WAITING,
      CONFIRMED,
      CORRECTED,
      FAILED,
      CHANGED;
   }
}
