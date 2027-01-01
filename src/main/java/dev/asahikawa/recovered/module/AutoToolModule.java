package dev.asahikawa.recovered.module;

import dev.asahikawa.asm.accessors.IMinecraftClient;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.PlaySoundEvent;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type020;
import java.awt.event.KeyEvent;
import net.minecraft.block.AirBlock;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.projectile.FishingBobberEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;

public class AutoToolModule extends ClientModule {
   private final BooleanSetting mine = this.register(new BooleanSetting("Mine", true));
   private final BooleanSetting fish = this.register(new BooleanSetting("Fish", true).method1830());
   private final BooleanSetting autoCast = this.register(new BooleanSetting("AutoCast", true, this.fish::Fuhpk));
   private final NumberSetting ticksAutoCast = this.register(new NumberSetting("TicksAutoCast", 10, 0, 60, this.fish::Fuhpk));
   private final NumberSetting ticksCatch = this.register(new NumberSetting("TicksCatch", 6, 0, 60, this.fish::Fuhpk));
   private final NumberSetting ticksThrow = this.register(new NumberSetting("TicksThrow", 14, 0, 60, this.fish::Fuhpk));
   private final BooleanSetting splashDetection = this.register(new BooleanSetting("SplashDetection", false, this.fish::Fuhpk));
   private final NumberSetting detectionRange = this.register(new NumberSetting("DetectionRange", 10, 0, 60, this.fish::Fuhpk));
   private boolean field_0P90X8;
   private int jd59VEp9;
   private int NK0pKIY;
   private int field_2953X7htL;
   private boolean bT2q9QYjB;
   private int t2ILP23xl;

   public AutoToolModule() {
      super("AutoTool", ClientModule.Category.Player);
      this.setLocalizedName("自动工具");
   }

   @EventHandler
   public void method17(Type014 var1) {
      this.method1739();
      this.jmOY();
   }

   public void jmOY() {
      if (this.mine.getValue()) {
         if (mc.crosshairTarget instanceof BlockHitResult blockhitresult) {
            BlockPos blockpos = blockhitresult.getBlockPos();
            if (!mc.world.isAir(blockpos)) {
               int i = method117(blockpos);
               if (i != -1 && mc.options.attackKey.isPressed()) {
                  mc.player.getInventory().selectedSlot = i;
               }
            }
         }
      }
   }

   @Override
   public void onEnable() {
      this.field_0P90X8 = false;
      this.bT2q9QYjB = false;
      this.t2ILP23xl = 0;
   }

   @EventHandler
   private void onPlaySound(PlaySoundEvent var1) {
      if (!isClientUnavailable()) {
         if (this.fish.getValue()) {
            SoundInstance soundinstance = var1.X535E1DMd;
            FishingBobberEntity fishingbobberentity = mc.player.fishHook;
            if (fishingbobberentity != null) {
               if (soundinstance.getId().getPath().equals("entity.fishing_bobber.splash")
                  && (
                     !this.splashDetection.getValue()
                        || Type020.method260(
                              fishingbobberentity.getX(),
                              fishingbobberentity.getY(),
                              fishingbobberentity.getZ(),
                              soundinstance.getX(),
                              soundinstance.getY(),
                              soundinstance.getZ()
                           )
                           <= this.detectionRange.getValue()
                  )) {
                  this.field_0P90X8 = true;
                  this.jd59VEp9 = this.ticksCatch.getInt();
                  this.NK0pKIY = 0;
               }
            }
         }
      }
   }

   public void method1739() {
      if (this.fish.getValue()) {
         if (this.t2ILP23xl <= 0) {
            this.t2ILP23xl = 30;
            if (this.autoCast.getValue()
               && !this.field_0P90X8
               && !this.bT2q9QYjB
               && mc.player.fishHook == null
               && mc.player.getMainHandStack().getItem() == Items.FISHING_ROD) {
               this.field_2953X7htL = 0;
               this.bT2q9QYjB = true;
            }
         } else {
            this.t2ILP23xl--;
         }

         if (this.bT2q9QYjB) {
            this.field_2953X7htL++;
            if (this.field_2953X7htL > this.ticksAutoCast.getValue()) {
               this.bT2q9QYjB = false;
               ((IMinecraftClient)mc).invokeDoItemUse();
            }
         }

         if (this.field_0P90X8 && this.jd59VEp9 <= 0) {
            if (this.NK0pKIY == 0) {
               ((IMinecraftClient)mc).invokeDoItemUse();
               this.jd59VEp9 = this.ticksThrow.getInt();
               this.NK0pKIY = 1;
            } else if (this.NK0pKIY == 1) {
               ((IMinecraftClient)mc).invokeDoItemUse();
               this.field_0P90X8 = false;
            }
         }

         this.jd59VEp9--;
      }
   }

   @EventHandler
   private void method1740(KeyEvent var1) {
      if (mc.options.useKey.isPressed()) {
         this.field_0P90X8 = false;
      }
   }

   public static int method117(BlockPos var0) {
      int i = -1;
      float f = 1.0F;

      for (int j = 0; j < 9; j++) {
         ItemStack itemstack = mc.player.getInventory().getStack(j);
         if (itemstack != ItemStack.EMPTY) {
            float f1 = EnchantmentHelper.getLevel(
               (RegistryEntry)mc.world.getRegistryManager().get(Enchantments.EFFICIENCY.getRegistryRef()).getEntry(Enchantments.EFFICIENCY).get(), itemstack
            );
            float f2 = itemstack.getMiningSpeedMultiplier(mc.world.getBlockState(var0));
            if (mc.world.getBlockState(var0).getBlock() instanceof AirBlock) {
               return -1;
            }

            if (f1 + f2 > f) {
               f = f1 + f2;
               i = j;
            }
         }
      }

      return i;
   }
}
