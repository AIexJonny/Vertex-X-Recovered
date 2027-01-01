package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.Enum073;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type069;
import dev.asahikawa.recovered.other.Type082;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.SwordItem;
import net.minecraft.network.packet.c2s.play.PickFromInventoryC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class OffhandModule extends ClientModule {
   private final EnumSetting<OffhandModule.OffhandItem> item = this.register(new EnumSetting<>("Item", OffhandModule.OffhandItem.Totem));
   private final BooleanSetting safe = this.register(new BooleanSetting("Safe", true).method1830());
   private final NumberSetting health = this.register(new NumberSetting("Health", 16.0, 0.0, 36.0, 0.1, this.safe::Fuhpk));
   private final BooleanSetting lethalCrystal = this.register(new BooleanSetting("LethalCrystal", true, this.safe::Fuhpk));
   private final BooleanSetting gapSwitch = this.register(new BooleanSetting("GapSwitch", true).method1830());
   private final BooleanSetting always = this.register(new BooleanSetting("Always", false, this.gapSwitch::Fuhpk));
   private final BooleanSetting gapTotem = this.register(new BooleanSetting("Gap-Totem", false, this.gapSwitch::Fuhpk));
   private final BooleanSetting gapSword = this.register(new BooleanSetting("Gap-Sword", true, this.gapSwitch::Fuhpk));
   private final BooleanSetting gapPickaxe = this.register(new BooleanSetting("Gap-Pickaxe", false, this.gapSwitch::Fuhpk));
   private final BooleanSetting mainHandTotem = this.register(new BooleanSetting("MainHandTotem", false).method1830());
   private final NumberSetting slot = this.register(new NumberSetting("Slot", 1.0, 1.0, 9.0, 1.0, this.mainHandTotem::Fuhpk));
   private final BooleanSetting forceUpdate = this.register(new BooleanSetting("ForceUpdate", false, this.mainHandTotem::Fuhpk));
   private final BooleanSetting withOffhand = this.register(new BooleanSetting("WithOffhand", false, this.mainHandTotem::Fuhpk));
   private final EnumSetting<OffhandModule.SwapMode> swapMode = this.register(new EnumSetting<>("SwapMode", OffhandModule.SwapMode.OffhandSwap));
   private final NumberSetting delay = this.register(new NumberSetting("Delay", 50.0, 0.0, 500.0, 1.0));
   private final EnumSetting<Enum073> timing = this.register(new EnumSetting<>("Timing", Enum073.All));
   private final Stopwatch field_6UO4feD = new Stopwatch();

   public OffhandModule() {
      super("Offhand", ClientModule.Category.Combat);
      this.setLocalizedName("副手物品");
   }

   @EventHandler
   public void method429(Type069 var1) {
      if (var1.method1282() == mc.player) {
         if (mc.player.getMainHandStack().getItem() == Items.TOTEM_OF_UNDYING) {
            mc.player.getInventory().removeStack(0);
         } else if (mc.player.getOffHandStack().getItem() == Items.TOTEM_OF_UNDYING) {
            mc.player.getInventory().offHand.set(0, ItemStack.EMPTY);
         }
      }
   }

   private boolean method430() {
      if (!this.lethalCrystal.getValue()) {
         return false;
      }

      for (Entity entity : Frog.THREAD.method229()) {
         if (entity instanceof EndCrystalEntity && mc.player.distanceTo(entity) <= 12.0F) {
            Vec3d vec3d = new Vec3d(entity.getX(), entity.getY(), entity.getZ());
            if (AutoCrystalModule.INSTANCE.method1157(vec3d, mc.player, mc.player) >= Type046.method941(mc.player)) {
               return true;
            }
         }
      }

      return false;
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!isClientUnavailable()) {
         if ((!this.timing.is(Enum073.Pre) || !var1.method180()) && (!this.timing.is(Enum073.Post) || !var1.method181())) {
            if (this.field_6UO4feD.passedMillis(this.delay.getInt())) {
               if (Type046.IJOI2()) {
                  boolean flag = mc.player.getOffHandStack().getItem() != Items.TOTEM_OF_UNDYING || this.withOffhand.getValue();
                  boolean flag1 = Type046.method941(mc.player) < this.health.getValue() || this.method430();
                  int j;
                  if (this.mainHandTotem.getValue()
                     && (j = Type082.method433(Items.TOTEM_OF_UNDYING)) != -1
                     && mc.player.getInventory().getStack(this.slot.getInt() - 1).getItem() != Items.TOTEM_OF_UNDYING) {
                     switch ((OffhandModule.SwapMode)this.swapMode.getValue()) {
                        case ClickSlot:
                           mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, j, 0, SlotActionType.PICKUP, mc.player);
                           mc.interactionManager
                              .clickSlot(mc.player.currentScreenHandler.syncId, this.slot.getInt() - 1 + 36, 0, SlotActionType.PICKUP, mc.player);
                           mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, j, 0, SlotActionType.PICKUP, mc.player);
                           Type046.method947();
                           break;
                        case OffhandSwap:
                           mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, j, this.slot.getInt() - 1, SlotActionType.SWAP, mc.player);
                           Type046.method947();
                           break;
                        case Pick:
                           int k = mc.player.getInventory().selectedSlot;
                           Type082.fre9(this.slot.getInt() - 1);
                           mc.getNetworkHandler().sendPacket(new PickFromInventoryC2SPacket(j));
                           Type082.fre9(k);
                     }

                     if (flag
                        && (!this.safe.getValue() || flag1)
                        && (this.slot.getInt() - 1 != mc.player.getInventory().selectedSlot || this.forceUpdate.getValue())) {
                        Type082.fre9(this.slot.getInt() - 1);
                     }

                     this.field_6UO4feD.reset();
                  } else {
                     if (!this.safe.getValue()) {
                        int i;
                        if (this.mainHandTotem.getValue()
                           && flag
                           && (i = Type082.method1709(Items.TOTEM_OF_UNDYING)) != -1
                           && (i != mc.player.getInventory().selectedSlot || this.forceUpdate.getValue())) {
                           Type082.fre9(i);
                        }
                     } else if (flag1) {
                        if (!this.mainHandTotem.getValue() || !flag) {
                           this.method431(Items.TOTEM_OF_UNDYING);
                           this.field_6UO4feD.reset();
                           return;
                        }

                        int l = Type082.method1709(Items.TOTEM_OF_UNDYING);
                        if (l != -1 && (l != mc.player.getInventory().selectedSlot || this.forceUpdate.getValue())) {
                           Type082.fre9(l);
                        }
                     }

                     if ((
                           this.gapSword.getValue() && mc.player.getMainHandStack().getItem() instanceof SwordItem
                              || this.always.getValue()
                                 && mc.player.getMainHandStack().getItem() != Items.GOLDEN_APPLE
                                 && mc.player.getMainHandStack().getItem() != Items.ENCHANTED_GOLDEN_APPLE
                              || this.gapPickaxe.getValue() && mc.player.getMainHandStack().getItem() instanceof PickaxeItem
                              || this.gapTotem.getValue() && mc.player.getMainHandStack().getItem() == Items.TOTEM_OF_UNDYING
                        )
                        && mc.options.useKey.isPressed()
                        && this.gapSwitch.getValue()) {
                        this.method431(Items.GOLDEN_APPLE);
                        this.field_6UO4feD.reset();
                     } else {
                        EnumSetting enumsetting = this.item;
                        OffhandModule.OffhandItem offhandmodule$offhanditem = (OffhandModule.OffhandItem)enumsetting.getValue();
                        if (offhandmodule$offhanditem == OffhandModule.OffhandItem.Shield) {
                           this.method431(Items.SHIELD);
                           this.field_6UO4feD.reset();
                        } else if (offhandmodule$offhanditem == OffhandModule.OffhandItem.Chorus) {
                           this.method431(Items.CHORUS_FRUIT);
                           this.field_6UO4feD.reset();
                        } else if (offhandmodule$offhanditem == OffhandModule.OffhandItem.Crystal) {
                           this.method431(Items.END_CRYSTAL);
                           this.field_6UO4feD.reset();
                        } else if (offhandmodule$offhanditem == OffhandModule.OffhandItem.Totem) {
                           this.method431(Items.TOTEM_OF_UNDYING);
                           this.field_6UO4feD.reset();
                        } else {
                           if (offhandmodule$offhanditem == OffhandModule.OffhandItem.Gapple) {
                              this.method431(Items.GOLDEN_APPLE);
                              this.field_6UO4feD.reset();
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void method431(Item var1) {
      int j;
      if (var1 == Items.GOLDEN_APPLE) {
         j = this.method432();
      } else {
         j = this.method433(var1);
      }

      int i = j;
      if (i != -1) {
         switch ((OffhandModule.SwapMode)this.swapMode.getValue()) {
            case ClickSlot:
               mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, i, 0, SlotActionType.PICKUP, mc.player);
               mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, 45, 0, SlotActionType.PICKUP, mc.player);
               mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, i, 0, SlotActionType.PICKUP, mc.player);
               Type046.method947();
               break;
            case OffhandSwap:
               mc.interactionManager.clickSlot(mc.player.currentScreenHandler.syncId, i, 40, SlotActionType.SWAP, mc.player);
               Type046.method947();
               break;
            case Pick:
               mc.getNetworkHandler().sendPacket(new PickFromInventoryC2SPacket(i));
               mc.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(Action.SWAP_ITEM_WITH_OFFHAND, new BlockPos(0, 0, 0), Direction.DOWN, 0));
               mc.getNetworkHandler().sendPacket(new PickFromInventoryC2SPacket(i));
         }
      }
   }

   private int method432() {
      int i;
      if (this.method433(Items.ENCHANTED_GOLDEN_APPLE) != -1) {
         i = this.method433(Items.ENCHANTED_GOLDEN_APPLE);
      } else {
         i = this.method433(Items.GOLDEN_APPLE);
      }

      return i;
   }

   @Override
   public String getInfo() {
      return this.item.getValue().name();
   }

   public int method433(Item var1) {
      if (mc.player.getOffHandStack().getItem() == Items.GOLDEN_APPLE && var1 == Items.GOLDEN_APPLE) {
         return -1;
      }

      if (mc.player.getOffHandStack().getItem() != Items.ENCHANTED_GOLDEN_APPLE || var1 != Items.GOLDEN_APPLE && var1 != Items.ENCHANTED_GOLDEN_APPLE) {
         if (var1 == mc.player.getOffHandStack().getItem()) {
            return -1;
         }

         switch ((OffhandModule.SwapMode)this.swapMode.getValue()) {
            case ClickSlot:
            case OffhandSwap:
               for (int j = 44; j >= 0; j--) {
                  ItemStack itemstack2 = mc.player.getInventory().getStack(j);
                  if (itemstack2.getItem() == var1) {
                     return j < 9 ? j + 36 : j;
                  }
               }
               break;
            case Pick:
               for (int i = 9; i < mc.player.getInventory().size() + 1; i++) {
                  ItemStack itemstack = mc.player.getInventory().getStack(i);
                  if (itemstack.getItem() == var1) {
                     return i;
                  }
               }

               for (int k = 0; k < 9; k++) {
                  ItemStack itemstack1 = mc.player.getInventory().getStack(k);
                  if (itemstack1.getItem() == var1) {
                     return k;
                  }
               }
         }

         return -1;
      } else {
         return -1;
      }
   }

   public enum OffhandItem {
      None,
      Totem,
      Crystal,
      Gapple,
      Shield,
      Chorus;
   }

   public enum SwapMode {
      ClickSlot,
      OffhandSwap,
      Pick;
   }
}
