package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.module.AutoRegearPlusModule;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;

public final class Type012 implements ClientAccess {
   private final String[] e21v = new String[4];
   private final int[] field_145S = new int[4];
   private final ItemStack[] D0E1 = new ItemStack[36];
   private ScreenHandler MgS0Jb1c;
   private ScreenHandler field_066X0Y2;
   private int o9y4ji9vQ;
   private String field_69lYKqRr2;

   public boolean uawfcv57v() {
      for (String s : this.e21v) {
         if (s != null) {
            return true;
         }
      }

      return false;
   }

   public void method313() {
      this.method326();
      this.field_066X0Y2 = null;
      Arrays.fill(this.e21v, null);
      Arrays.fill(this.field_145S, 0);
   }

   public void method314(int var1, String var2, int var3) {
      if (var3 >= 0 && var3 <= 99) {
         this.e21v[var1] = var2;
         this.field_145S[var1] = var3;
      }
   }

   private static String method315(ItemStack var0) {
      return var0.getItem().getTranslationKey();
   }

   private static ItemStack method316(int var0) {
      return mc.player.playerScreenHandler.getSlot(var0 + 1).getStack();
   }

   private int method317(int var1) {
      int i1 = this.field_145S[var1];
      byte b2;
      int k;
      int l;
      if (method315(method316(var1)).equals(this.e21v[var1])) {
         int i = i1;
         byte b0 = 0;
         l = method316(var1).getCount();
         k = i;
         b2 = b0;
      } else {
         int j = i1;
         byte b1 = 0;
         l = 0;
         k = j;
         b2 = b1;
      }

      return Math.max(b2, k - l);
   }

   private void method318(ScreenHandler var1, long var2) {
      int j = (int)(var2 >> 32);
      int var3 = (int)var2;
      int i = j;
      mc.interactionManager.clickSlot(var1.syncId, i, var3, SlotActionType.PICKUP, mc.player);
   }

   public static int method319(int var0) {
      int i;
      if (var0 < 9) {
         i = 54 + var0;
      } else {
         i = 18 + var0;
      }

      return i;
   }

   public boolean[] method320(ScreenHandler var1, Map<Integer, String> var2, boolean var3) {
      boolean[] aboolean = new boolean[36];
      HashMap<String, Integer> hashmap = new HashMap();

      for (int i = 0; i < 4; i++) {
         if (this.e21v[i] != null && this.method317(i) > 0) {
            hashmap.merge(this.e21v[i], this.method317(i), Integer::sum);
         }
      }

      for (int k3 = 0; k3 < 36 && !hashmap.isEmpty(); k3++) {
         ItemStack itemstack = var1.getSlot(method319(k3)).getStack();
         String s = method315(itemstack);
         if (!itemstack.isEmpty() && hashmap.containsKey(s) && !s.equals(var2.get(k3))) {
            aboolean[k3] = true;
            hashmap.computeIfPresent(s, (var1x, var2x) -> {
               Integer integer;
               if (var2x > itemstack.getCount()) {
                  integer = var2x - itemstack.getCount();
               } else {
                  integer = null;
               }

               return integer;
            });
         }
      }

      if (!var3) {
         return aboolean;
      }

      for (int l3 = 0; l3 < 27 && !hashmap.isEmpty() && var1.getCursorStack().isEmpty(); l3++) {
         ItemStack itemstack1 = var1.getSlot(l3).getStack();
         String s1 = method315(itemstack1);
         if (!itemstack1.isEmpty() && hashmap.containsKey(s1)) {
            int j = -1;

            for (int k = 35; k >= 0; k--) {
               if (!aboolean[k] && var1.getSlot(method319(k)).getStack().isEmpty()) {
                  if (j == -1 || s1.equals(var2.get(j)) && !s1.equals(var2.get(k))) {
                     j = k;
                  }

                  if (Items.AIR.getTranslationKey().equals(var2.get(k))) {
                     j = k;
                     break;
                  }
               }
            }

            if (j < 0) {
               break;
            }

            int i4 = method319(j);
            boolean flag = s1.equals(var2.get(j));
            Type012 type0122;
            ScreenHandler screenhandler3;
            int l2;
            int i3;
            int j3;
            if (flag) {
               int i2 = i4;
               int l1 = l3;
               ScreenHandler screenhandler1 = var1;
               Type012 type012 = this;
               j3 = itemstack1.getCount();
               i3 = i2;
               l2 = l1;
               screenhandler3 = screenhandler1;
               type0122 = type012;
            } else {
               int k2 = i4;
               int j2 = l3;
               ScreenHandler screenhandler2 = var1;
               Type012 type0121 = this;
               j3 = (Integer)hashmap.get(s1);
               i3 = k2;
               l2 = j2;
               screenhandler3 = screenhandler2;
               type0122 = type0121;
            }

            int k1 = j3;
            int j1 = i3;
            int i1 = l2;
            ScreenHandler screenhandler = screenhandler3;
            if (!type0122.method324(screenhandler, (long)i1 << 32 | j1 & 4294967295L, k1)) {
               break;
            }

            if (!flag) {
               int l = var1.getSlot(i4).getStack().getCount();
               aboolean[j] = true;
               hashmap.computeIfPresent(s1, (var1x, var2x) -> {
                  Integer integer;
                  if (var2x > l) {
                     integer = var2x - l;
                  } else {
                     integer = null;
                  }

                  return integer;
               });
            }
         }
      }

      return aboolean;
   }

   private static int method321(int var0) {
      int i;
      if (var0 < 9) {
         i = 36 + var0;
      } else {
         i = var0;
      }

      return i;
   }

   public void gyPM(int var1) {
      PlayerScreenHandler playerscreenhandler = mc.player.playerScreenHandler;
      if (var1 >= 9 && var1 <= 44 && playerscreenhandler == mc.player.currentScreenHandler) {
         ItemStack itemstack = playerscreenhandler.getSlot(var1).getStack();
         if (AutoRegearPlusModule.method996(itemstack)) {
            this.field_066X0Y2 = playerscreenhandler;
            this.o9y4ji9vQ = var1;
            this.field_69lYKqRr2 = method315(itemstack);
         }
      }
   }

   private void method322(ScreenHandler var1, long var2) {
      int j = (int)(var2 >> 32);
      int var3 = (int)var2;
      int i = j;
      mc.interactionManager.clickSlot(var1.syncId, i, var3, SlotActionType.SWAP, mc.player);
   }

   private boolean method323(ScreenHandler var1, long var2) {
      int i3 = (int)(var2 >> 32);
      int var3 = (int)var2;
      int l2 = i3;
      int i = l2 <= 4 ? var3 : l2;
      int j = l2 <= 4 ? l2 : var3;
      if (i >= 36) {
         int i1 = i - 36;
         int l = j;
         ScreenHandler screenhandler = var1;
         this.method322(screenhandler, (long)l << 32 | i1 & 4294967295L);
      } else {
         int k = (mc.player.getInventory().selectedSlot + 1) % 9;
         int k1 = k;
         int j1 = i;
         ScreenHandler screenhandler1 = var1;
         this.method322(screenhandler1, (long)j1 << 32 | k1 & 4294967295L);

         try {
            int i2 = k;
            int l1 = j;
            ScreenHandler screenhandler2 = var1;
            this.method322(screenhandler2, (long)l1 << 32 | i2 & 4294967295L);
         } finally {
            int k2 = k;
            int j2 = i;
            ScreenHandler screenhandler3 = var1;
            this.method322(screenhandler3, (long)j2 << 32 | k2 & 4294967295L);
         }
      }

      return var1.getSlot(l2).getStack().isEmpty() && var1.getSlot(var3).hasStack();
   }

   private boolean method324(ScreenHandler var1, long var2, int var4) {
      int l3 = (int)(var2 >> 32);
      int var3 = (int)var2;
      int k3 = l3;
      if (var4 > 0 && var1 == mc.player.currentScreenHandler && var1.getCursorStack().isEmpty()) {
         ItemStack itemstack = var1.getSlot(k3).getStack();
         ItemStack itemstack1 = var1.getSlot(var3).getStack();
         if (!itemstack.isEmpty() && (itemstack1.isEmpty() || ItemStack.areItemsAndComponentsEqual(itemstack, itemstack1))) {
            int i = itemstack1.getCount();
            var4 = Math.min(var4, Math.min(itemstack.getCount(), itemstack.getMaxCount() - i));
            if (var4 <= 0) {
               return false;
            }

            if (var1 != mc.player.playerScreenHandler || !itemstack1.isEmpty() || var4 != itemstack.getCount() || k3 > 4 && var3 > 4) {
               if (var4 != itemstack.getCount() && var4 != itemstack.getMaxCount() - i) {
                  byte b3 = 0;
                  int j2 = k3;
                  ScreenHandler screenhandler4 = var1;
                  this.method318(screenhandler4, (long)j2 << 32 | b3 & 4294967295L);
                  int j = var1.getCursorStack().getCount();
                  if (j == var4) {
                     byte b4 = 0;
                     int k2 = var3;
                     ScreenHandler screenhandler5 = var1;
                     this.method318(screenhandler5, (long)k2 << 32 | b4 & 4294967295L);
                  } else if (j > var4) {
                     boolean flag = j - var4 < var4;
                     int k = flag ? j - var4 : var4;

                     for (int l = 0; l < k && !var1.getCursorStack().isEmpty(); l++) {
                        int i4 = flag ? k3 : var3;
                        byte b5 = 1;
                        int l2 = i4;
                        ScreenHandler screenhandler6 = var1;
                        this.method318(screenhandler6, (long)l2 << 32 | b5 & 4294967295L);
                     }

                     if (flag && var1.getCursorStack().getCount() == var4) {
                        byte b6 = 0;
                        int i3 = var3;
                        ScreenHandler screenhandler7 = var1;
                        this.method318(screenhandler7, (long)i3 << 32 | b6 & 4294967295L);
                     }
                  }

                  if (!var1.getCursorStack().isEmpty()) {
                     byte b7 = 0;
                     int j3 = k3;
                     ScreenHandler screenhandler8 = var1;
                     this.method318(screenhandler8, (long)j3 << 32 | b7 & 4294967295L);
                  }

                  return var1.getSlot(var3).getStack().getCount() > i;
               } else {
                  byte b0 = 0;
                  int k1 = k3;
                  ScreenHandler screenhandler1 = var1;
                  this.method318(screenhandler1, (long)k1 << 32 | b0 & 4294967295L);
                  if (var1.getCursorStack().isEmpty()) {
                     return false;
                  }

                  byte b1 = 0;
                  int l1 = var3;
                  ScreenHandler screenhandler2 = var1;
                  this.method318(screenhandler2, (long)l1 << 32 | b1 & 4294967295L);
                  if (!var1.getCursorStack().isEmpty()) {
                     byte b2 = 0;
                     int i2 = k3;
                     ScreenHandler screenhandler3 = var1;
                     this.method318(screenhandler3, (long)i2 << 32 | b2 & 4294967295L);
                  }

                  return var1.getSlot(var3).getStack().getCount() > i;
               }
            } else {
               int j1 = var3;
               int i1 = k3;
               ScreenHandler screenhandler = var1;
               return this.method323(screenhandler, (long)i1 << 32 | j1 & 4294967295L);
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public boolean method325() {
      for (int i = 0; i < 4; i++) {
         if (!method316(i).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   public void method326() {
      this.MgS0Jb1c = null;
   }

   private static boolean method327(ItemStack var0, ItemStack var1) {
      boolean flag;
      if (var0.isEmpty()
         || var1.isEmpty()
         || !ItemStack.areItemsAndComponentsEqual(var0, var1) && (!AutoRegearPlusModule.method996(var1) || var0.getItem() != var1.getItem())) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   private void method328(ScreenHandler var1) {
      for (int i = 0; i < 36; i++) {
         ItemStack itemstack = var1.getSlot(method321(i)).getStack();
         if (this.D0E1[i] == null || !ItemStack.areEqual(this.D0E1[i], itemstack)) {
            this.D0E1[i] = itemstack.copy();
         }
      }

      this.MgS0Jb1c = var1;
   }

   private int method329(ScreenHandler var1, ItemStack var2) {
      int i = 0;

      for (int j = 0; j < 36; j++) {
         ItemStack itemstack = var1.getSlot(method321(j)).getStack();
         if (method327(this.D0E1[j], var2)) {
            i += this.D0E1[j].getCount();
         }

         if (method327(itemstack, var2)) {
            i -= itemstack.getCount();
         }
      }

      return i;
   }

   private int method330(ScreenHandler var1, Map<Integer, String> var2, ItemStack var3) {
      String s = method315(var3);
      int i = -1;

      for (int j = 0; j < 36; j++) {
         int k = method321(j);
         ItemStack itemstack = var1.getSlot(k).getStack();
         if (itemstack.isEmpty() || ItemStack.areItemsAndComponentsEqual(itemstack, var3) && itemstack.getCount() < itemstack.getMaxCount()) {
            if (s.equals(var2.get(j))) {
               return k;
            }

            if (i < 0 && method327(this.D0E1[j], var3) && this.D0E1[j].getCount() > itemstack.getCount()) {
               i = k;
            }
         }
      }

      return i;
   }

   public void method331(Map<Integer, String> var1) {
      PlayerScreenHandler playerscreenhandler = mc.player.playerScreenHandler;
      if (mc.player.currentScreenHandler == playerscreenhandler && mc.interactionManager != null && playerscreenhandler.getCursorStack().isEmpty()) {
         if (this.field_066X0Y2 == playerscreenhandler && playerscreenhandler.getSlot(this.o9y4ji9vQ).getStack().isEmpty()) {
            int i = this.o9y4ji9vQ;

            for (int j = 0; j < 36; j++) {
               if (this.field_69lYKqRr2.equals(var1.get(j)) && !playerscreenhandler.getSlot(method321(j)).hasStack()) {
                  i = method321(j);
                  break;
               }
            }

            for (int j2 = 0; j2 < 4; j2++) {
               if (this.field_69lYKqRr2.equals(method315(method316(j2)))) {
                  int l2 = j2 + 1;
                  byte b0 = 1;
                  int i1 = i;
                  int l = l2;
                  PlayerScreenHandler playerscreenhandler1 = playerscreenhandler;
                  this.method324(playerscreenhandler1, (long)l << 32 | i1 & 4294967295L, b0);
                  break;
               }
            }
         }

         this.field_066X0Y2 = null;
         if (this.MgS0Jb1c == playerscreenhandler) {
            for (int i2 = 0; i2 < 4 && playerscreenhandler.getCursorStack().isEmpty(); i2++) {
               ItemStack itemstack = method316(i2);
               if (!itemstack.isEmpty() && this.method329(playerscreenhandler, itemstack) > 0) {
                  int k = this.method330(playerscreenhandler, var1, itemstack);
                  if (k >= 0) {
                     int k2 = i2 + 1;
                     int l1 = itemstack.getCount();
                     int k1 = k;
                     int j1 = k2;
                     PlayerScreenHandler playerscreenhandler2 = playerscreenhandler;
                     this.method324(playerscreenhandler2, (long)j1 << 32 | k1 & 4294967295L, l1);
                  }
               }
            }
         }

         this.method328(playerscreenhandler);
      } else {
         this.method326();
      }
   }

   public void method171(Map<Integer, String> var1) {
      this.method326();
      PlayerScreenHandler playerscreenhandler = mc.player.playerScreenHandler;
      if (mc.player.currentScreenHandler == playerscreenhandler && playerscreenhandler.getCursorStack().isEmpty() && mc.interactionManager != null) {
         for (int i = 0; i < 4; i++) {
            if (this.e21v[i] != null && !method316(i).isEmpty()) {
               int j = this.e21v[i].equals(method315(method316(i))) ? this.field_145S[i] : 0;

               for (int k = 35; k >= 0 && method316(i).getCount() > j; k--) {
                  int j3 = i + 1;
                  int k3 = method321(k);
                  int j1 = method316(i).getCount() - j;
                  int i1 = k3;
                  int l = j3;
                  PlayerScreenHandler playerscreenhandler1 = playerscreenhandler;
                  this.method324(playerscreenhandler1, (long)l << 32 | i1 & 4294967295L, j1);
               }
            }
         }

         for (int j2 = 0; j2 < 4; j2++) {
            if (this.e21v[j2] != null && this.field_145S[j2] != 0) {
               for (int k2 = 35; k2 >= 0 && this.method317(j2) > 0; k2--) {
                  ItemStack itemstack = playerscreenhandler.getSlot(method321(k2)).getStack();
                  if (!itemstack.isEmpty() && this.e21v[j2].equals(method315(itemstack)) && !this.e21v[j2].equals(var1.get(k2))) {
                     int l2 = method321(k2);
                     int i3 = j2 + 1;
                     int i2 = this.method317(j2);
                     int l1 = i3;
                     int k1 = l2;
                     PlayerScreenHandler playerscreenhandler2 = playerscreenhandler;
                     this.method324(playerscreenhandler2, (long)k1 << 32 | l1 & 4294967295L, i2);
                  }
               }
            }
         }
      }
   }
}
