package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ConfigFiles;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.KeybindSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.StringSetting;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.ScreenChangeEvent;
import dev.asahikawa.recovered.other.Type012;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.BedBlock;
import net.minecraft.block.Blocks;
import net.minecraft.block.PistonBlock;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.screen.ingame.ShulkerBoxScreen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ShulkerBoxScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.TranslatableTextContent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;

public class AutoRegearPlusModule extends ClientModule {
   public static AutoRegearPlusModule INSTANCE;
   public final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", true));
   public final Stopwatch dR4Yi = new Stopwatch();
   final int[] field_2k1dCSum0 = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
   private final BooleanSetting autoDisable = this.register(new BooleanSetting("AutoDisable", true));
   private final NumberSetting disableTime = this.register(new NumberSetting("DisableTime", 500, 0, 1000));
   private final NumberSetting takeDelay = this.register(new NumberSetting("TakeDelay", 150, 0, 500));
   private final BooleanSetting place = this.register(new BooleanSetting("Place", true));
   private final NumberSetting placeDelay = this.register(new NumberSetting("PlaceDelay", 0, 0, 1000));
   private final BooleanSetting packetPlace = this.register(new BooleanSetting("PacketPlace", false));
   private final BooleanSetting inventorySwap = this.register(new BooleanSetting("InventorySwap", true));
   private final BooleanSetting perferOpen = this.register(new BooleanSetting("PerferOpen", true));
   private final BooleanSetting autoOpen = this.register(new BooleanSetting("AutoOpen", false));
   private final KeybindSetting autoOpenKey = this.register(new KeybindSetting("AutoOpenKey", -1));
   private final KeybindSetting enderChestKey = this.register(new KeybindSetting("EnderChestKey", -1));
   public final BooleanSetting miniView = this.register(new BooleanSetting("MiniView", false));
   private final BooleanSetting open = this.register(new BooleanSetting("Open", true));
   private final NumberSetting maxRange = this.register(new NumberSetting("MaxRange", 4.0, 0.0, 6.0, 0.1));
   private final NumberSetting minRange = this.register(new NumberSetting("MinRange", 1.0, 0.0, 3.0, 0.1));
   private final BooleanSetting mine = this.register(new BooleanSetting("Mine", true));
   private final BooleanSetting take = this.register(new BooleanSetting("Take", true));
   private final BooleanSetting smart = this.register(new BooleanSetting("Smart", true, this.take::getValue).method1830());
   private final BooleanSetting kit = this.register(new BooleanSetting("Kit", false, this.take::getValue).method1830().method1833(this::method990));
   private final StringSetting kitName = this.register(new StringSetting("KitName", "kit1", () -> {
      boolean flag;
      if (this.take.getValue() && this.kit.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting field_8CYEp = this.register(new BooleanSetting("合成栏", false).method1827("Crafting Grid"));
   private final BooleanSetting silent = this.register(new BooleanSetting("Silent", false, () -> {
      boolean flag;
      if (this.take.getValue() && this.kit.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting forceQuickMove = this.register(new BooleanSetting("ForceQuickMove", true, () -> {
      boolean flag;
      if (this.take.getValue() && this.smart.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting crystal = this.register(new NumberSetting("Crystal", 256, 0, 512, () -> {
      boolean flag;
      if (this.take.getValue() && this.smart.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting exp = this.register(new NumberSetting("Exp", 256, 0, 512, () -> {
      boolean flag;
      if (this.take.getValue() && this.smart.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting totem = this.register(new NumberSetting("Totem", 6, 0, 36, () -> {
      boolean flag;
      if (this.take.getValue() && this.smart.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting gapple = this.register(new NumberSetting("Gapple", 128, 0, 512, () -> {
      boolean flag;
      if (this.take.getValue() && this.smart.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting obsidian = this.register(new NumberSetting("Obsidian", 64, 0, 512, () -> {
      boolean flag;
      if (this.take.getValue() && this.smart.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting web = this.register(new NumberSetting("Web", 64, 0, 512, () -> {
      boolean flag;
      if (this.take.getValue() && this.smart.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting glowstone = this.register(new NumberSetting("Glowstone", 128, 0, 512, () -> {
      boolean flag;
      if (this.take.getValue() && this.smart.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting anchor = this.register(new NumberSetting("Anchor", 128, 0, 512, () -> {
      boolean flag;
      if (this.take.getValue() && this.smart.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting pearl = this.register(new NumberSetting("Pearl", 16, 0, 64, () -> {
      boolean flag;
      if (this.take.getValue() && this.smart.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting piston = this.register(new NumberSetting("Piston", 64, 0, 512, () -> {
      boolean flag;
      if (this.take.getValue() && this.smart.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting redStone = this.register(new NumberSetting("RedStone", 64, 0, 512, () -> {
      boolean flag;
      if (this.take.getValue() && this.smart.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting bed = this.register(new NumberSetting("Bed", 256, 0, 512, () -> {
      boolean flag;
      if (this.take.getValue() && this.smart.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting speed = this.register(new NumberSetting("Speed", 1, 0, 8, () -> {
      boolean flag;
      if (this.take.getValue() && this.smart.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting resistance = this.register(new NumberSetting("Resistance", 1, 0, 8, () -> {
      boolean flag;
      if (this.take.getValue() && this.smart.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting strength = this.register(new NumberSetting("Strength", 1, 0, 8, () -> {
      boolean flag;
      if (this.take.getValue() && this.smart.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final KeybindSetting placeKey = this.register(new KeybindSetting("PlaceKey", -1));
   private final Stopwatch H6X0IwblM = new Stopwatch();
   private final Stopwatch field_6VDZy = new Stopwatch();
   private final Stopwatch field_64iDl = new Stopwatch();
   private final List<BlockPos> OroTku45X = new ArrayList<>();
   private final Map<Integer, String> JElM = new HashMap<>();
   private String KE1Zh8 = "";
   private boolean field_4A494k03O = false;
   private String field_5e3P95vEt = "";
   private final Type012 field_4O2A = new Type012();
   private final Stopwatch bG1Loci8 = new Stopwatch();
   private BlockPos wJ74a6p;
   private ScreenHandler M643;
   private long field_1iA28l;
   private boolean OiO3C23J5;
   private boolean vwGUc4;
   private boolean ks14J969j;
   private boolean AbV7E7;
   private boolean n5SUr025;
   private boolean field_3Q2S2Dt;
   public BlockPos field_4bT1C = null;
   private BlockPos field_78opFMd;
   private boolean z49nC05g = false;
   private boolean field_0AUGR525 = false;
   private boolean T2ux4o6D5 = false;
   private boolean field_2d33k = false;
   private boolean field_0tvx8J46l = false;

   public AutoRegearPlusModule() {
      super("AutoRegearPlus", ClientModule.Category.Combat);
      this.setLocalizedName("自动补给+");
      INSTANCE = this;
      Frog.EVENT_BUS.subscribe(new AutoRegearPlusModule.AutoOpenTick());
   }

   public int method987() {
      return this.inventorySwap.getValue() ? Type082.method1729(ShulkerBoxBlock.class) : Type082.method1234(ShulkerBoxBlock.class);
   }

   @Override
   public void onEnable() {
      this.field_4O2A.method326();
      this.n5SUr025 = false;
      this.xgUYAXiuD();
      this.z49nC05g = false;
      this.field_78opFMd = null;
      this.OroTku45X.clear();
      this.dR4Yi.reset();
      this.field_4bT1C = null;
      this.H6X0IwblM.reset();
      if (!isClientUnavailable()) {
         if (this.kit.getValue()) {
            this.method990();
            if (this.field_4A494k03O && this.field_8CYEp.getValue() && this.take.getValue()) {
               this.field_3Q2S2Dt = true;
               this.method988();
            }
         }
      }
   }

   private void method988() {
      if (this.field_3Q2S2Dt
         && mc.player != null
         && mc.player.currentScreenHandler == mc.player.playerScreenHandler
         && mc.player.playerScreenHandler.getCursorStack().isEmpty()) {
         this.field_3Q2S2Dt = false;
         if (this.field_4A494k03O && this.kit.getValue() && this.field_8CYEp.getValue() && this.take.getValue()) {
            this.field_4O2A.method171(this.JElM);
         }
      }
   }

   private void LAxlce6() {
      int i = mc.player.getInventory().selectedSlot;
      double d0 = 100.0;
      BlockPos blockpos = null;

      for (BlockPos blockpos1 : Type083.method1776((float)this.maxRange.getValue())) {
         if (this.perferOpen.getValue() && mc.world.getBlockState(blockpos1).getBlock() instanceof ShulkerBoxBlock) {
            if (!this.OroTku45X.contains(blockpos1) && this.xgUYAXiuD(blockpos1)) {
               if (this.open.getValue()) {
                  this.field_78opFMd = blockpos1;
                  this.method992(blockpos1);
                  this.dR4Yi.reset();
               }

               return;
            }
         } else if (!(MathHelper.sqrt((float)mc.player.squaredDistanceTo(blockpos1.toCenterPos())) < this.minRange.getValue())) {
            Direction direction = Type083.method1765(blockpos1, this.maxRange.getValue());
            if (Type083.method1745(blockpos1, false)
               && direction != null
               && this.method1007(blockpos1, direction)
               && (blockpos == null || MathHelper.sqrt((float)mc.player.squaredDistanceTo(blockpos1.toCenterPos())) < d0)) {
               d0 = MathHelper.sqrt((float)mc.player.squaredDistanceTo(blockpos1.toCenterPos()));
               blockpos = blockpos1;
            }
         }
      }

      if (blockpos != null) {
         int j = this.method987();
         if (j == -1) {
            this.method997(false);
            return;
         }

         if (this.field_8CYEp.getValue()) {
            this.field_4O2A.gyPM(this.inventorySwap.getValue() ? j : 36 + j);
         }

         if (this.inventorySwap.getValue()) {
            Type082.fre9(j, i);
            this.method53(blockpos);
            this.field_4bT1C = blockpos;
            Type082.fre9(j, i);
         } else {
            Type082.fre9(j);
            this.method53(blockpos);
            this.field_4bT1C = blockpos;
            Type082.fre9(i);
         }

         this.H6X0IwblM.reset();
         this.dR4Yi.reset();
      }
   }

   private void method380() {
      this.field_2k1dCSum0[0] = (int)(this.crystal.getValue() - Type082.method868(Items.END_CRYSTAL));
      this.field_2k1dCSum0[1] = (int)(this.exp.getValue() - Type082.method868(Items.EXPERIENCE_BOTTLE));
      this.field_2k1dCSum0[2] = (int)(this.totem.getValue() - Type082.method868(Items.TOTEM_OF_UNDYING));
      this.field_2k1dCSum0[3] = (int)(this.gapple.getValue() - Type082.method868(Items.ENCHANTED_GOLDEN_APPLE));
      this.field_2k1dCSum0[4] = (int)(this.obsidian.getValue() - Type082.method868(Blocks.OBSIDIAN.asItem()));
      this.field_2k1dCSum0[5] = (int)(this.web.getValue() - Type082.method868(Blocks.COBWEB.asItem()));
      this.field_2k1dCSum0[6] = (int)(this.glowstone.getValue() - Type082.method868(Blocks.GLOWSTONE.asItem()));
      this.field_2k1dCSum0[7] = (int)(this.anchor.getValue() - Type082.method868(Blocks.RESPAWN_ANCHOR.asItem()));
      this.field_2k1dCSum0[8] = (int)(this.pearl.getValue() - Type082.method868(Items.ENDER_PEARL));
      this.field_2k1dCSum0[9] = (int)(this.piston.getValue() - Type082.method868(Blocks.PISTON.asItem()) - Type082.method868(Blocks.STICKY_PISTON.asItem()));
      this.field_2k1dCSum0[10] = (int)(this.redStone.getValue() - Type082.method868(Blocks.REDSTONE_BLOCK.asItem()));
      this.field_2k1dCSum0[11] = (int)(this.bed.getValue() - Type082.method869(BedBlock.class));
      this.field_2k1dCSum0[12] = (int)(this.speed.getValue() - Type082.method1728((StatusEffect)StatusEffects.SPEED.value()));
      this.field_2k1dCSum0[13] = (int)(this.resistance.getValue() - Type082.method1728((StatusEffect)StatusEffects.RESISTANCE.value()));
      this.field_2k1dCSum0[14] = (int)(this.strength.getValue() - Type082.method1728((StatusEffect)StatusEffects.STRENGTH.value()));
   }

   @Override
   public void onDisable() {
      this.z49nC05g = false;
      if (this.field_0AUGR525 && mc.player != null && this.M643 != null && mc.player.currentScreenHandler == this.M643 && this.M643.getCursorStack().isEmpty()) {
         mc.player.closeHandledScreen();
      }

      this.field_0AUGR525 = false;
      this.Asxg1116();
      if ((this.field_78opFMd != null || this.field_3Q2S2Dt) && mc.player != null && mc.player.currentScreenHandler instanceof ShulkerBoxScreenHandler) {
         mc.player.closeHandledScreen();
      }

      this.method988();
      if (this.mine.getValue() && this.field_4bT1C != null && !isClientUnavailable()) {
         PacketMineModule.INSTANCE.cry2dN3u(this.field_4bT1C);
      }

      this.field_78opFMd = null;
      this.field_4bT1C = null;
      this.OroTku45X.clear();
   }

   @EventHandler
   public void onScreenChange(ScreenChangeEvent var1) {
      if (this.fjozeD8l()) {
         if (var1.DMVui1 instanceof ShulkerBoxScreen) {
            var1.cancel();
         }
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (!isClientUnavailable() && this.wJ74a6p == null) {
         if (this.kit.getValue()) {
            this.method990();
         } else if (this.smart.getValue()) {
            this.method380();
         }

         this.method988();
         if (this.field_4bT1C != null
            && !this.z49nC05g
            && mc.world.getBlockState(this.field_4bT1C).getBlock() instanceof ShulkerBoxBlock
            && !this.xgUYAXiuD(this.field_4bT1C)) {
            if (this.mine.getValue()) {
               PacketMineModule.INSTANCE.cry2dN3u(this.field_4bT1C);
            }

            this.field_4bT1C = null;
            this.field_78opFMd = null;
            this.H6X0IwblM.reset();
         }

         if (this.field_4bT1C != null
            && !this.z49nC05g
            && this.H6X0IwblM.passedMillis(750L)
            && !(mc.world.getBlockState(this.field_4bT1C).getBlock() instanceof ShulkerBoxBlock)) {
            this.field_4bT1C = null;
         }

         if (mc.player.currentScreenHandler == mc.player.playerScreenHandler || this.plgiOR8Ag()) {
            if (!this.plgiOR8Ag() && this.placeKey.method1797() && mc.currentScreen == null) {
               if (!this.T2ux4o6D5) {
                  this.z49nC05g = false;
                  this.field_78opFMd = null;
                  this.dR4Yi.reset();
                  this.field_4bT1C = null;
                  this.LAxlce6();
               }

               this.T2ux4o6D5 = true;
               if (!this.field_0AUGR525
                  && this.field_4bT1C == null
                  && this.field_78opFMd == null
                  && !this.z49nC05g
                  && this.H6X0IwblM.passedMillis(this.placeDelay.getInt())) {
                  this.LAxlce6();
               }
            } else {
               this.T2ux4o6D5 = false;
            }

            this.OroTku45X.removeIf(var0 -> {
               boolean flag3;
               if (!(mc.world.getBlockState(var0).getBlock() instanceof ShulkerBoxBlock)) {
                  flag3 = true;
               } else {
                  flag3 = false;
               }

               return flag3;
            });
            if (!this.field_0AUGR525
               && !this.plgiOR8Ag()
               && this.place.getValue()
               && this.field_4bT1C == null
               && !this.z49nC05g
               && this.H6X0IwblM.passedMillis(this.placeDelay.getInt())) {
               this.LAxlce6();
            }

            if (this.wJ74a6p == null) {
               boolean flag = this.plgiOR8Ag();
               if (flag) {
                  this.z49nC05g = true;
                  if (this.field_78opFMd != null && !this.OroTku45X.contains(this.field_78opFMd)) {
                     this.OroTku45X.add(this.field_78opFMd);
                  }

                  if (!this.take.getValue()) {
                     if (this.autoDisable.getValue()) {
                        this.method1011();
                     }
                  } else if (this.field_64iDl.passedMillis(this.takeDelay.getInt())) {
                     this.field_64iDl.reset();
                     boolean flag2 = this.method989();
                     if (flag2) {
                        this.dR4Yi.reset();
                     } else if ((this.silent.getValue() || this.miniView.getValue())
                        && this.kit.getValue()
                        && mc.player.currentScreenHandler instanceof ShulkerBoxScreenHandler) {
                        mc.player.closeHandledScreen();
                     } else {
                        if (this.autoDisable.getValue()) {
                           this.method1011();
                        }
                     }
                  }
               } else if (this.z49nC05g) {
                  this.z49nC05g = false;
                  if (this.mine.getValue() && this.field_78opFMd != null) {
                     if (mc.world.getBlockState(this.field_78opFMd).getBlock() instanceof ShulkerBoxBlock) {
                        PacketMineModule.INSTANCE.cry2dN3u(this.field_78opFMd);
                     }

                     if (this.field_78opFMd.equals(this.field_4bT1C)) {
                        this.field_4bT1C = null;
                     }

                     this.field_78opFMd = null;
                  }

                  if (this.autoDisable.getValue()) {
                     this.disable();
                  }
               } else {
                  if (this.open.getValue()) {
                     if (this.field_4bT1C == null
                        || !(MathHelper.sqrt((float)mc.player.squaredDistanceTo(this.field_4bT1C.toCenterPos())) <= this.maxRange.getValue())
                        || this.H6X0IwblM.passedMillis(500L) && !(mc.world.getBlockState(this.field_4bT1C).getBlock() instanceof ShulkerBoxBlock)) {
                        boolean flag1 = false;

                        for (BlockPos blockpos : Type083.method1776((float)this.maxRange.getValue())) {
                           if (!this.OroTku45X.contains(blockpos)
                              && mc.world.getBlockState(blockpos).getBlock() instanceof ShulkerBoxBlock
                              && this.xgUYAXiuD(blockpos)) {
                              this.field_78opFMd = blockpos;
                              this.method992(blockpos);
                              this.dR4Yi.reset();
                              flag1 = true;
                              break;
                           }
                        }

                        if (!flag1) {
                           if (this.place.getValue() && this.method987() != -1) {
                              this.dR4Yi.reset();
                           } else if (this.autoDisable.getValue()) {
                              this.method1011();
                           }
                        }
                     } else if (mc.world.getBlockState(this.field_4bT1C).getBlock() instanceof ShulkerBoxBlock && this.xgUYAXiuD(this.field_4bT1C)) {
                        this.field_78opFMd = this.field_4bT1C;
                        this.method992(this.field_4bT1C);
                        this.dR4Yi.reset();
                     }
                  } else if (!this.take.getValue() && this.autoDisable.getValue()) {
                     this.method1011();
                  }
               }
            }
         }
      }
   }

   private boolean method989() {
      boolean flag = false;
      ScreenHandler screenhandler = mc.player.currentScreenHandler;
      if (screenhandler instanceof ShulkerBoxScreenHandler) {
         if (!screenhandler.getCursorStack().isEmpty()) {
            return true;
         }

         ShulkerBoxScreenHandler shulkerboxscreenhandler = (ShulkerBoxScreenHandler)screenhandler;
         if (this.kit.getValue()) {
            this.ZeiID();
            return this.method1006(shulkerboxscreenhandler);
         }

         for (Slot slot : shulkerboxscreenhandler.slots) {
            if (slot.id < 27 && !slot.getStack().isEmpty() && (!this.smart.getValue() || this.method1012(slot.getStack()))) {
               mc.interactionManager.clickSlot(shulkerboxscreenhandler.syncId, slot.id, 0, SlotActionType.QUICK_MOVE, mc.player);
               if (slot.getStack().isEmpty()) {
                  flag = true;
               }
            }
         }
      }

      return flag;
   }

   private void method990() {
      if (this.kit.getValue() && !isClientUnavailable()) {
         if (this.smart.getValue()) {
            this.smart.setSilently(false);
         }

         this.ZeiID();
      }
   }

   private long method991() {
      ClientPlayNetworkHandler clientplaynetworkhandler = mc.getNetworkHandler();
      PlayerListEntry playerlistentry1;
      if (clientplaynetworkhandler == null) {
         playerlistentry1 = null;
      } else {
         playerlistentry1 = clientplaynetworkhandler.getPlayerListEntry(mc.player.getUuid());
      }

      PlayerListEntry playerlistentry = playerlistentry1;
      long j;
      if (playerlistentry == null) {
         j = 100L;
      } else {
         j = Math.max(0, playerlistentry.getLatency());
      }

      long i = j;
      return Math.max(this.takeDelay.getInt(), i + 50L);
   }

   private void method992(BlockPos var1) {
      if (this.wJ74a6p == null) {
         if (this.field_0AUGR525 || this.take.getValue()) {
            this.wJ74a6p = var1.toImmutable();
            this.OiO3C23J5 = false;
            this.vwGUc4 = false;
            this.M643 = null;
            this.ks14J969j = false;
            this.bG1Loci8.reset();
         }

         Type083.method1757(var1, Type083.method1766(var1), this.rotate.getValue(), this.packetPlace.getValue());
      }
   }

   private void Asxg1116() {
      this.wJ74a6p = null;
      this.M643 = null;
      this.vwGUc4 = this.OiO3C23J5 = false;
   }

   private void method993(ScreenHandler var1) {
      if (this.wJ74a6p != null && !this.vwGUc4 && this.M643 == null) {
         this.M643 = var1;
         this.bG1Loci8.reset();
         AutoRegearPlusModule autoregearplusmodule2;
         long i;
         if (this.OiO3C23J5) {
            AutoRegearPlusModule autoregearplusmodule = this;
            i = this.method991();
            autoregearplusmodule2 = autoregearplusmodule;
         } else {
            AutoRegearPlusModule autoregearplusmodule1 = this;
            i = Math.max(50, this.takeDelay.getInt());
            autoregearplusmodule2 = autoregearplusmodule1;
         }

         autoregearplusmodule2.field_1iA28l = i;
         if (!this.field_0AUGR525 && !this.OroTku45X.contains(this.wJ74a6p)) {
            this.OroTku45X.add(this.wJ74a6p);
         }
      }
   }

   private void method994() {
      if (!this.field_0AUGR525) {
         this.field_78opFMd = this.field_4bT1C = null;
         this.z49nC05g = false;
      }

      this.Asxg1116();
      this.field_0AUGR525 = false;
      this.H6X0IwblM.reset();
   }

   private void method995() {
      ScreenHandler screenhandler = mc.player.currentScreenHandler;
      if (!this.field_0AUGR525 && !this.isEnabled() && !this.autoOpen.getValue()) {
         this.method994();
      } else if (this.vwGUc4) {
         if (this.bG1Loci8.passedMillis(50L)) {
            boolean flag;
            if (this.field_0AUGR525) {
               flag = mc.world.getBlockState(this.wJ74a6p).isOf(Blocks.ENDER_CHEST);
            } else {
               flag = this.xgUYAXiuD(this.wJ74a6p);
            }

            boolean flag5 = flag;
            if (flag5
               && screenhandler == mc.player.playerScreenHandler
               && mc.currentScreen == null
               && screenhandler.getCursorStack().isEmpty()
               && !(mc.player.squaredDistanceTo(this.wJ74a6p.toCenterPos()) > this.maxRange.getValue() * this.maxRange.getValue())) {
               this.vwGUc4 = false;
               this.bG1Loci8.reset();
               Type083.method1757(this.wJ74a6p, Type083.method1766(this.wJ74a6p), this.rotate.getValue(), this.packetPlace.getValue());
            } else {
               this.method994();
            }
         }
      } else if (this.M643 == null) {
         if (!this.field_0AUGR525 && screenhandler instanceof ShulkerBoxScreenHandler) {
            this.method993(screenhandler);
         } else if (screenhandler != mc.player.playerScreenHandler || this.bG1Loci8.passedMillis(2500L + this.method991())) {
            this.method994();
         }
      } else if (screenhandler != this.M643) {
         this.method994();
      } else {
         if (this.OiO3C23J5) {
            this.field_1iA28l = Math.max(this.field_1iA28l, this.method991());
         }

         if (this.bG1Loci8.passedMillis(this.field_1iA28l) && screenhandler.getCursorStack().isEmpty()) {
            if (this.field_0AUGR525) {
               if (this.kit.getValue()) {
                  this.method1006(screenhandler);
               } else {
                  for (int i = 0; i < 27 && this.method998(); i++) {
                     Slot slot = screenhandler.getSlot(i);
                     if (method996(slot.getStack())) {
                        mc.interactionManager.clickSlot(screenhandler.syncId, i, 0, SlotActionType.QUICK_MOVE, mc.player);
                        boolean flag6 = this.ks14J969j;
                        AutoRegearPlusModule autoregearplusmodule2;
                        boolean flag3;
                        boolean flag4;
                        if (!slot.hasStack()) {
                           boolean flag1 = flag6;
                           AutoRegearPlusModule autoregearplusmodule = this;
                           flag4 = true;
                           flag3 = flag1;
                           autoregearplusmodule2 = autoregearplusmodule;
                        } else {
                           boolean flag2 = flag6;
                           AutoRegearPlusModule autoregearplusmodule1 = this;
                           flag4 = false;
                           flag3 = flag2;
                           autoregearplusmodule2 = autoregearplusmodule1;
                        }

                        autoregearplusmodule2.ks14J969j = flag3 | flag4;
                     }
                  }
               }
            } else if (this.take.getValue()) {
               if (!this.kit.getValue() && this.smart.getValue()) {
                  this.method380();
               }

               this.method989();
            }

            if (mc.player.currentScreenHandler == screenhandler && screenhandler.getCursorStack().isEmpty()) {
               mc.player.closeHandledScreen();
               this.M643 = null;
               this.method988();
               this.dR4Yi.reset();
               if (!this.OiO3C23J5) {
                  this.OiO3C23J5 = this.vwGUc4 = true;
                  this.bG1Loci8.reset();
               } else {
                  this.Asxg1116();
                  if (this.field_0AUGR525) {
                     this.field_0AUGR525 = false;
                     if (!this.kit.getValue() && this.AbV7E7 && !this.ks14J969j) {
                        this.sendMessage("§e[AutoRegearPlus] 末影箱没有可取的潜影盒，或背包已满");
                     }
                  } else {
                     if (this.field_78opFMd != null && this.field_78opFMd.equals(this.field_4bT1C)) {
                        this.field_4bT1C = null;
                     }

                     this.z49nC05g = true;
                  }
               }
            }
         }
      }
   }

   public void xgUYAXiuD() {
      this.field_4A494k03O = false;
      this.field_3Q2S2Dt = false;
      this.JElM.clear();
      this.field_4O2A.method313();
      this.field_5e3P95vEt = "";
      this.field_6VDZy.setElapsedMillis(2000L);
   }

   private void ZeiID() {
      String s = this.kitName.getValue() == null ? "" : this.kitName.getValue().trim();
      if (!s.equals(this.KE1Zh8)) {
         this.KE1Zh8 = s;
         this.xgUYAXiuD();
      }

      if (!this.field_4A494k03O && (this.field_5e3P95vEt.isEmpty() || this.field_6VDZy.passedMillis(2000L))) {
         this.field_6VDZy.reset();
         String s3 = s;
         File file1 = ConfigFiles.method783(s3 + ".kit");
         if (!file1.isFile()) {
            String s4 = s;
            file1 = new File(mc.runDirectory, "kit/" + s4 + ".kit");
         }

         if (file1.isFile()) {
            try {
               for (String s1 : Files.readAllLines(file1.toPath(), StandardCharsets.UTF_8)) {
                  String[] astring = s1.trim().split(":", 3);
                  if (astring.length >= 2) {
                     try {
                        int i = Integer.parseInt(astring[0].trim());
                        String s2 = lTCAr(astring[1]);
                        if (!s2.isEmpty()) {
                           if (i >= 0 && i < 36) {
                              this.JElM.put(i, s2);
                           } else if (i >= 36 && i < 40 && astring.length == 3) {
                              this.field_4O2A.method314(i - 36, s2, Integer.parseInt(astring[2].trim()));
                           }
                        }
                     } catch (NumberFormatException numberformatexception) {
                     }
                  }
               }

               this.field_4A494k03O = !this.JElM.isEmpty();
            } catch (IOException ioexception) {
               this.JElM.clear();
               this.field_4O2A.method313();
            }
         }

         if (!this.field_4A494k03O) {
            this.field_4O2A.method313();
         }

         String s10 = this.field_4A494k03O ? "ok:" : "missing:";
         String s6 = s;
         String s5 = s10;
         String s9 = s5 + s6;
         if (!s9.equals(this.field_5e3P95vEt)) {
            this.field_5e3P95vEt = s9;
            String s11;
            if (this.field_4A494k03O) {
               String s7 = s;
               s11 = "§a[AutoRegearPlus] kit 已加载: " + s7;
            } else {
               String s8 = s;
               s11 = "§c[AutoRegearPlus] 未找到有效 kit: " + s8;
            }

            this.sendMessage(s11);
         }
      }
   }

   private static String lTCAr(String var0) {
      var0 = var0.trim();
      if (var0.startsWith("item.") && !var0.startsWith("item.minecraft.")) {
         String s = var0.substring("item.".length());
         var0 = "item.minecraft." + s;
      } else if (var0.startsWith("block.") && !var0.startsWith("block.minecraft.")) {
         String s1 = var0.substring("block.".length());
         var0 = "block.minecraft." + s1;
      } else if (var0.startsWith("effect.") && !var0.startsWith("effect.minecraft.")) {
         String s2 = var0.substring("effect.".length());
         var0 = "effect.minecraft." + s2;
      }

      return var0;
   }

   private boolean plgiOR8Ag() {
      if (mc.player == null) {
         return false;
      } else {
         return !this.miniView.getValue() && (!this.silent.getValue() || !this.kit.getValue())
            ? mc.currentScreen instanceof ShulkerBoxScreen
            : mc.player.currentScreenHandler instanceof ShulkerBoxScreenHandler;
      }
   }

   private boolean fjozeD8l() {
      if (!this.silent.getValue() && !this.miniView.getValue()) {
         return false;
      }

      if (!this.kit.getValue() && !this.miniView.getValue()) {
         return false;
      }

      boolean flag;
      if (!this.z49nC05g && this.field_4bT1C == null && this.field_78opFMd == null && !this.field_0AUGR525) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public static boolean method996(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         Item item = var0.getItem();
         boolean flag;
         if (item instanceof BlockItem && ((BlockItem)item).getBlock() instanceof ShulkerBoxBlock) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      } else {
         return false;
      }
   }

   private boolean method997(boolean var1) {
      if (this.wJ74a6p == null
         && (var1 || !this.n5SUr025 && this.kit.getValue())
         && mc.player.currentScreenHandler == mc.player.playerScreenHandler
         && mc.player.currentScreenHandler.getCursorStack().isEmpty()) {
         if (this.kit.getValue()) {
            this.ZeiID();
            if (!this.field_4A494k03O) {
               return false;
            }
         } else if (!this.method998()) {
            return false;
         }

         for (BlockPos blockpos : Type083.method1776((float)this.maxRange.getValue())) {
            if (mc.world.getBlockState(blockpos).getBlock() == Blocks.ENDER_CHEST) {
               this.field_0AUGR525 = true;
               this.AbV7E7 = var1;
               this.n5SUr025 = true;
               this.dR4Yi.reset();
               this.method992(blockpos);
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean method998() {
      for (int i = 0; i < 36; i++) {
         if (mc.player.getInventory().getStack(i).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   private static String method999(ItemStack var0) {
      return var0.getItem().getTranslationKey();
   }

   private void method1000(ScreenHandler var1, int var2) {
      mc.interactionManager.clickSlot(var1.syncId, var2, 0, SlotActionType.PICKUP, mc.player);
   }

   private int method1001(ScreenHandler var1, ItemStack var2) {
      if (var2.isEmpty()) {
         return -1;
      }

      String s = method999(var2);
      int i = -1;

      for (int j = 0; j < 36; j++) {
         if (s.equals(this.JElM.get(j))) {
            int k = Type012.method319(j);
            Slot slot = var1.getSlot(k);
            if (slot.canInsert(var2)) {
               if (!slot.hasStack()) {
                  return k;
               }

               if (!s.equals(method999(slot.getStack())) && slot.canTakeItems(mc.player)) {
                  i = k;
               }
            }
         }
      }

      return i;
   }

   private boolean method1002(ScreenHandler var1, boolean[] var2) {
      boolean flag = false;

      for (int i = 0; i < 36 && var1.getCursorStack().isEmpty(); i++) {
         int j = Type012.method319(i);
         Slot slot = var1.getSlot(j);
         if (slot.hasStack() && this.JElM.containsKey(i) && !method999(slot.getStack()).equals(this.JElM.get(i)) && slot.canTakeItems(mc.player)) {
            int k = this.method1001(var1, slot.getStack());
            if (k >= 0) {
               this.method1000(var1, j);

               while (!var1.getCursorStack().isEmpty() && k >= 0) {
                  String s = method999(var1.getCursorStack());
                  this.method1000(var1, k);
                  if (!s.equals(method999(var1.getSlot(k).getStack()))) {
                     break;
                  }

                  flag = true;
                  k = this.method1001(var1, var1.getCursorStack());
               }

               if (!var1.getCursorStack().isEmpty()) {
                  boolean[] aboolean2;
                  int j1;
                  boolean flag1;
                  if (k < 0) {
                     int l = i;
                     boolean[] aboolean = var2;
                     flag1 = true;
                     j1 = l;
                     aboolean2 = aboolean;
                  } else {
                     int i1 = i;
                     boolean[] aboolean1 = var2;
                     flag1 = false;
                     j1 = i1;
                     aboolean2 = aboolean1;
                  }

                  aboolean2[j1] = flag1;
                  this.method1000(var1, j);
               }
            }
         }
      }

      return flag;
   }

   private int method1003(ScreenHandler var1, String var2) {
      for (int i = 0; i < 27; i++) {
         Slot slot = var1.getSlot(i);
         if (slot.hasStack() && var2.equals(method999(slot.getStack())) && slot.canTakeItems(mc.player)) {
            return i;
         }
      }

      return -1;
   }

   private static int method1004(ScreenHandler var0, int var1, ItemStack var2) {
      if (var1 >= 0 && var0.getSlot(var1).canInsert(var2) && var0.getSlot(var1).getMaxItemCount(var2) >= var2.getCount()) {
         return var1;
      }

      for (int i = 0; i < 27; i++) {
         Slot slot = var0.getSlot(i);
         if (slot.canInsert(var2) && (i == var1 || !slot.hasStack() || ItemStack.areItemsAndComponentsEqual(var2, slot.getStack()))) {
            int k;
            if (i == var1) {
               k = 0;
            } else {
               k = slot.getStack().getCount();
            }

            int j = k;
            if (j + var2.getCount() <= slot.getMaxItemCount(var2)) {
               return i;
            }
         }
      }

      return -1;
   }

   private boolean method1005(ScreenHandler var1, int var2) {
      Slot slot = var1.getSlot(var2);
      if (this.JElM.size() == 36
         && var1 == mc.player.currentScreenHandler
         && var1.getCursorStack().isEmpty()
         && slot.hasStack()
         && slot.canTakeItems(mc.player)
         && this.method1001(var1, slot.getStack()) < 0) {
         mc.interactionManager.clickSlot(var1.syncId, var2, 1, SlotActionType.THROW, mc.player);
         boolean flag;
         if (!slot.hasStack()) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      } else {
         return false;
      }
   }

   private boolean method1006(ScreenHandler var1) {
      if (this.field_4A494k03O && var1 == mc.player.currentScreenHandler && mc.interactionManager != null && var1.getCursorStack().isEmpty()) {
         boolean[] aboolean = new boolean[36];
         boolean flag = this.method1002(var1, aboolean);
         if (!var1.getCursorStack().isEmpty()) {
            return flag;
         }

         boolean flag1 = this.field_8CYEp.getValue() && this.field_4O2A.uawfcv57v();
         if (flag1) {
            this.field_3Q2S2Dt = true;
         }

         boolean[] aboolean1 = flag1 ? this.field_4O2A.method320(var1, this.JElM, false) : new boolean[36];
         String s = Items.AIR.getTranslationKey();

         for (int i = 0; i < 36; i++) {
            if (!aboolean1[i]) {
               String s1 = this.JElM.get(i);
               boolean flag2 = var1 instanceof ShulkerBoxScreenHandler && s.equals(s1);
               if (flag2 || aboolean[i] && this.method1003(var1, s1) < 0) {
                  int j = Type012.method319(i);
                  Slot slot = var1.getSlot(j);
                  if (slot.hasStack() && !method999(slot.getStack()).equals(s1) && slot.canTakeItems(mc.player)) {
                     int k = method1004(var1, -1, slot.getStack());
                     if (k < 0) {
                        if (aboolean[i]) {
                           this.method1005(var1, j);
                        }
                     } else {
                        this.method1000(var1, j);
                        this.method1000(var1, k);
                        if (!var1.getCursorStack().isEmpty()) {
                           return flag;
                        }

                        flag |= !slot.hasStack();
                     }
                  }
               }
            }
         }

         if (flag1) {
            aboolean1 = this.field_4O2A.method320(var1, this.JElM, true);
         }

         for (int i1 = 0; i1 < 36 && var1.getCursorStack().isEmpty(); i1++) {
            String s2 = this.JElM.get(i1);
            int j1 = Type012.method319(i1);
            Slot slot1 = var1.getSlot(j1);
            ItemStack itemstack = slot1.getStack();
            if (s2 != null && !s2.equals(s) && !s2.equals(method999(itemstack))) {
               int k1 = this.method1003(var1, s2);
               if (k1 >= 0 && slot1.canInsert(var1.getSlot(k1).getStack()) && !aboolean1[i1]) {
                  int l = -1;
                  if (!itemstack.isEmpty()) {
                     if (!slot1.canTakeItems(mc.player) || this.method1001(var1, itemstack) >= 0) {
                        continue;
                     }

                     l = method1004(var1, k1, itemstack);
                     if (l < 0 && !this.method1005(var1, j1)) {
                        continue;
                     }
                  }

                  this.method1000(var1, k1);
                  if (!s2.equals(method999(var1.getCursorStack()))) {
                     break;
                  }

                  this.method1000(var1, j1);
                  if (!var1.getCursorStack().isEmpty()) {
                     this.method1000(var1, l >= 0 ? l : k1);
                  }

                  flag |= s2.equals(method999(slot1.getStack()));
               }
            }
         }

         return flag;
      } else {
         return false;
      }
   }

   private boolean method1007(BlockPos var1, Direction var2) {
      Direction direction1;
      if (Type083.method1783()) {
         direction1 = Type083.method1766(var1);
      } else {
         direction1 = var2.getOpposite();
      }

      Direction direction = direction1;
      BlockPos blockpos = var1.offset(direction);
      return mc.world.getBlockState(blockpos).getCollisionShape(mc.world, blockpos).isEmpty();
   }

   private boolean xgUYAXiuD(BlockPos var1) {
      if (!(mc.world.getBlockState(var1).getBlock() instanceof ShulkerBoxBlock)) {
         return false;
      }

      Direction direction = (Direction)mc.world.getBlockState(var1).get(ShulkerBoxBlock.FACING);
      BlockPos blockpos = var1.offset(direction);
      return mc.world.getBlockState(blockpos).getCollisionShape(mc.world, blockpos).isEmpty();
   }

   private void method1008() {
      if (mc.currentScreen == null) {
         if (this.field_78opFMd != null && this.H6X0IwblM.passedMillis(1000L)) {
            this.field_78opFMd = null;
         }

         if (this.field_78opFMd == null) {
            for (BlockPos blockpos : Type083.method1776((float)this.maxRange.getValue())) {
               if (!this.OroTku45X.contains(blockpos) && mc.world.getBlockState(blockpos).getBlock() instanceof ShulkerBoxBlock && this.xgUYAXiuD(blockpos)) {
                  this.field_78opFMd = blockpos;
                  this.method992(blockpos);
                  this.H6X0IwblM.reset();
                  return;
               }
            }
         }
      }
   }

   private void method1009() {
      if (!isClientUnavailable()) {
         if (this.kit.getValue()) {
            this.method990();
         } else if (this.smart.getValue()) {
            this.method380();
         }

         this.OroTku45X.removeIf(var0 -> {
            boolean flag1;
            if (!(mc.world.getBlockState(var0).getBlock() instanceof ShulkerBoxBlock)) {
               flag1 = true;
            } else {
               flag1 = false;
            }

            return flag1;
         });
         if (!this.plgiOR8Ag()) {
            if (this.z49nC05g) {
               this.z49nC05g = false;
               if (this.mine.getValue() && this.field_78opFMd != null) {
                  if (mc.world.getBlockState(this.field_78opFMd).getBlock() instanceof ShulkerBoxBlock) {
                     PacketMineModule.INSTANCE.cry2dN3u(this.field_78opFMd);
                  }

                  this.field_78opFMd = null;
               }
            } else {
               this.method1008();
            }
         } else if (this.field_78opFMd != null) {
            this.z49nC05g = true;
            if (this.field_78opFMd != null && !this.OroTku45X.contains(this.field_78opFMd)) {
               this.OroTku45X.add(this.field_78opFMd);
            }

            if (this.take.getValue()) {
               if (this.field_64iDl.passedMillis(this.takeDelay.getInt())) {
                  this.field_64iDl.reset();
                  boolean flag = this.method989();
                  if (!flag && this.H6X0IwblM.passedMillis(300L)) {
                     if (this.mine.getValue() && this.field_78opFMd != null && mc.world.getBlockState(this.field_78opFMd).getBlock() instanceof ShulkerBoxBlock
                        )
                      {
                        PacketMineModule.INSTANCE.cry2dN3u(this.field_78opFMd);
                     }

                     mc.player.closeHandledScreen();
                     this.z49nC05g = false;
                     this.field_78opFMd = null;
                  }
               }
            }
         }
      }
   }

   private void jfQSmAs() {
      boolean flag = this.autoOpenKey.method1797();
      if (flag && !this.field_2d33k) {
         BooleanSetting booleansetting3 = this.autoOpen;
         BooleanSetting booleansetting2;
         boolean flag1;
         if (!this.autoOpen.getValue()) {
            BooleanSetting booleansetting = booleansetting3;
            flag1 = true;
            booleansetting2 = booleansetting;
         } else {
            BooleanSetting booleansetting1 = booleansetting3;
            flag1 = false;
            booleansetting2 = booleansetting1;
         }

         booleansetting2.setValue(flag1);
      }

      this.field_2d33k = flag;
   }

   private void method1010() {
      boolean flag = this.enderChestKey.method1797();
      if (flag && !this.field_0tvx8J46l && !this.field_0AUGR525 && mc.currentScreen == null) {
         if (this.kit.getValue()) {
            this.xgUYAXiuD();
         }

         if (this.method997(true)) {
            this.dR4Yi.reset();
         } else if (!this.kit.getValue() || this.field_4A494k03O) {
            this.sendMessage("§c[AutoRegearPlus] 未找到可用的末影箱 (附近无末影箱或背包已满)");
         }
      }

      this.field_0tvx8J46l = flag;
   }

   private void method1011() {
      if (this.dR4Yi.passedMillis(this.disableTime.getInt())) {
         this.disable();
      }
   }

   private boolean method1012(ItemStack var1) {
      if (var1.getItem().equals(Items.END_CRYSTAL) && this.field_2k1dCSum0[0] > 0) {
         this.field_2k1dCSum0[0] = this.field_2k1dCSum0[0] - var1.getCount();
         return true;
      }

      if (var1.getItem().equals(Items.EXPERIENCE_BOTTLE) && this.field_2k1dCSum0[1] > 0) {
         this.field_2k1dCSum0[1] = this.field_2k1dCSum0[1] - var1.getCount();
         return true;
      }

      if (var1.getItem().equals(Items.TOTEM_OF_UNDYING) && this.field_2k1dCSum0[2] > 0) {
         this.field_2k1dCSum0[2] = this.field_2k1dCSum0[2] - var1.getCount();
         return true;
      }

      if (var1.getItem().equals(Items.ENCHANTED_GOLDEN_APPLE) && this.field_2k1dCSum0[3] > 0) {
         this.field_2k1dCSum0[3] = this.field_2k1dCSum0[3] - var1.getCount();
         return true;
      }

      if (var1.getItem().equals(Blocks.OBSIDIAN.asItem()) && this.field_2k1dCSum0[4] > 0) {
         this.field_2k1dCSum0[4] = this.field_2k1dCSum0[4] - var1.getCount();
         return true;
      }

      if (var1.getItem().equals(Blocks.COBWEB.asItem()) && this.field_2k1dCSum0[5] > 0) {
         this.field_2k1dCSum0[5] = this.field_2k1dCSum0[5] - var1.getCount();
         return true;
      }

      if (var1.getItem().equals(Blocks.GLOWSTONE.asItem()) && this.field_2k1dCSum0[6] > 0) {
         this.field_2k1dCSum0[6] = this.field_2k1dCSum0[6] - var1.getCount();
         return true;
      }

      if (var1.getItem().equals(Blocks.RESPAWN_ANCHOR.asItem()) && this.field_2k1dCSum0[7] > 0) {
         this.field_2k1dCSum0[7] = this.field_2k1dCSum0[7] - var1.getCount();
         return true;
      }

      if (var1.getItem().equals(Items.ENDER_PEARL) && this.field_2k1dCSum0[8] > 0) {
         this.field_2k1dCSum0[8] = this.field_2k1dCSum0[8] - var1.getCount();
         return true;
      }

      if (var1.getItem() instanceof BlockItem && ((BlockItem)var1.getItem()).getBlock() instanceof PistonBlock && this.field_2k1dCSum0[9] > 0) {
         this.field_2k1dCSum0[9] = this.field_2k1dCSum0[9] - var1.getCount();
         return true;
      }

      if (var1.getItem().equals(Blocks.REDSTONE_BLOCK.asItem()) && this.field_2k1dCSum0[10] > 0) {
         this.field_2k1dCSum0[10] = this.field_2k1dCSum0[10] - var1.getCount();
         return true;
      }

      if (var1.getItem() instanceof BlockItem && ((BlockItem)var1.getItem()).getBlock() instanceof BedBlock && this.field_2k1dCSum0[11] > 0) {
         this.field_2k1dCSum0[11] = this.field_2k1dCSum0[11] - var1.getCount();
         return true;
      }

      if (var1.getItem() == Items.SPLASH_POTION) {
         PotionContentsComponent potioncontentscomponent = (PotionContentsComponent)var1.getOrDefault(
            DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT
         );

         for (StatusEffectInstance statuseffectinstance : potioncontentscomponent.getEffects()) {
            if (statuseffectinstance.getEffectType() == StatusEffects.SPEED) {
               if (this.field_2k1dCSum0[12] > 0) {
                  this.field_2k1dCSum0[12] = this.field_2k1dCSum0[12] - var1.getCount();
                  return true;
               }
            } else if (statuseffectinstance.getEffectType() == StatusEffects.RESISTANCE) {
               if (this.field_2k1dCSum0[13] > 0) {
                  this.field_2k1dCSum0[13] = this.field_2k1dCSum0[13] - var1.getCount();
                  return true;
               }
            } else if (statuseffectinstance.getEffectType() == StatusEffects.STRENGTH && this.field_2k1dCSum0[14] > 0) {
               this.field_2k1dCSum0[14] = this.field_2k1dCSum0[14] - var1.getCount();
               return true;
            }
         }
      }

      return false;
   }

   private void method53(BlockPos var1) {
      Type083.method1754(var1, this.rotate.getValue(), this.packetPlace.getValue());
   }

   public class AutoOpenTick {
      @EventHandler
      public void onClientTick(ClientTickEvent var1) {
         if (!var1.method180()) {
            if (ClientModule.isClientUnavailable()) {
               AutoRegearPlusModule.this.Asxg1116();
               AutoRegearPlusModule.this.field_4O2A.method326();
               AutoRegearPlusModule.this.field_0AUGR525 = AutoRegearPlusModule.this.field_3Q2S2Dt = false;
            } else if (AutoRegearPlusModule.this.wJ74a6p != null) {
               AutoRegearPlusModule.this.field_4O2A.method326();
               AutoRegearPlusModule.this.method995();
            } else {
               AutoRegearPlusModule.this.method988();
               AutoRegearPlusModule.this.method1010();
               AutoRegearPlusModule.this.jfQSmAs();
               if (AutoRegearPlusModule.this.field_8CYEp.getValue()
                  && !AutoRegearPlusModule.this.field_0AUGR525
                  && !AutoRegearPlusModule.this.field_3Q2S2Dt
                  && ClientAccess.mc.currentScreen == null
                  && ClientAccess.mc.player.currentScreenHandler == ClientAccess.mc.player.playerScreenHandler
                  && (
                     !AutoRegearPlusModule.this.isEnabled() && !AutoRegearPlusModule.this.autoOpen.getValue()
                        || !AutoRegearPlusModule.this.z49nC05g
                           && AutoRegearPlusModule.this.field_78opFMd == null
                           && AutoRegearPlusModule.this.field_4bT1C == null
                  )) {
                  if (AutoRegearPlusModule.this.field_4O2A.method325()) {
                     if (AutoRegearPlusModule.this.kit.getValue()) {
                        AutoRegearPlusModule.this.ZeiID();
                     }

                     Type012 type0123;
                     Map map;
                     label90: {
                        Type012 type0124 = AutoRegearPlusModule.this.field_4O2A;
                        Type012 type0122;
                        if (AutoRegearPlusModule.this.kit.getValue()) {
                           Type012 type012 = type0124;
                           if (AutoRegearPlusModule.this.field_4A494k03O) {
                              Type012 type0121 = type012;
                              map = AutoRegearPlusModule.this.JElM;
                              type0123 = type0121;
                              break label90;
                           }

                           type0122 = type012;
                        } else {
                           type0122 = type0124;
                        }

                        map = Map.of();
                        type0123 = type0122;
                     }

                     type0123.method331(map);
                  } else {
                     AutoRegearPlusModule.this.field_4O2A.method326();
                  }
               } else {
                  AutoRegearPlusModule.this.field_4O2A.method326();
               }

               if (!AutoRegearPlusModule.this.isEnabled()) {
                  if (AutoRegearPlusModule.this.wJ74a6p == null) {
                     if (AutoRegearPlusModule.this.autoOpen.getValue()) {
                        AutoRegearPlusModule.this.method1009();
                     }
                  }
               }
            }
         }
      }

      @EventHandler
      public void onPacketEventSend(PacketEvent.Send var1) {
         if (AutoRegearPlusModule.this.field_8CYEp.getValue()
            && var1.getPacket() instanceof CloseHandledScreenC2SPacket closehandledscreenc2spacket
            && closehandledscreenc2spacket.getSyncId() == 0
            && ClientAccess.mc.currentScreen instanceof InventoryScreen
            && ClientAccess.mc.player != null
            && ClientAccess.mc.player.currentScreenHandler == ClientAccess.mc.player.playerScreenHandler) {
            for (int i = 1; i <= 4; i++) {
               if (ClientAccess.mc.player.playerScreenHandler.getSlot(i).hasStack()) {
                  var1.cancel();
                  return;
               }
            }
         }
      }

      @EventHandler
      public void onScreenChange(ScreenChangeEvent var1) {
         if (var1.DMVui1 instanceof ShulkerBoxScreen shulkerboxscreen) {
            if (!AutoRegearPlusModule.this.field_0AUGR525) {
               AutoRegearPlusModule.this.method993(shulkerboxscreen.getScreenHandler());
            }

            if (AutoRegearPlusModule.this.isDisabled() && AutoRegearPlusModule.this.autoOpen.getValue() && AutoRegearPlusModule.this.fjozeD8l()) {
               var1.cancel();
            }
         }

         if (AutoRegearPlusModule.this.field_0AUGR525 && var1.DMVui1 instanceof GenericContainerScreen genericcontainerscreen) {
            GenericContainerScreenHandler genericcontainerscreenhandler = (GenericContainerScreenHandler)genericcontainerscreen.getScreenHandler();
            if (genericcontainerscreenhandler.getRows() == 3
               && (AutoRegearPlusModule.this.M643 == null || AutoRegearPlusModule.this.M643 == genericcontainerscreenhandler)
               && !(
                  genericcontainerscreen.getTitle().getContent() instanceof TranslatableTextContent translatabletextcontent
                     && !translatabletextcontent.getKey().equals("container.enderchest")
                     && !translatabletextcontent.getKey().equals("block.minecraft.ender_chest")
               )) {
               AutoRegearPlusModule.this.method993(genericcontainerscreenhandler);
               if (AutoRegearPlusModule.this.fjozeD8l()) {
                  var1.cancel();
               }
            } else {
               AutoRegearPlusModule.this.method994();
            }
         }
      }
   }
}
