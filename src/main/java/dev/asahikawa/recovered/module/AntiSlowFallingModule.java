package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type071;
import java.util.Iterator;
import net.minecraft.block.Blocks;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;

public class AntiSlowFallingModule extends ClientModule {
   public static AntiSlowFallingModule INSTANCE;
   private final BooleanSetting slowFallingCheck = this.register(new BooleanSetting("SlowFallingCheck", false));
   private final NumberSetting yMove = this.register(new NumberSetting("YMove", 0.01, 0.0, 1.0, 0.01, () -> this.slowFallingCheck.getValue()));
   private final NumberSetting jumpTick = this.register(new NumberSetting("JumpTick", 0.0, 0.0, 500.0, 1.0, () -> this.slowFallingCheck.getValue()));
   private final BooleanSetting excludeWater = this.register(new BooleanSetting("ExcludeWater", true, () -> this.slowFallingCheck.getValue()));
   private final BooleanSetting noFallFlying = this.register(new BooleanSetting("NoFallFlying", true, () -> this.slowFallingCheck.getValue()));
   private final BooleanSetting noWeb = this.register(new BooleanSetting("NoWeb", true, () -> this.slowFallingCheck.getValue()));
   private final BooleanSetting springBack = this.register(new BooleanSetting("SpringBack", false, () -> this.slowFallingCheck.getValue()));
   private final NumberSetting backDelay = this.register(new NumberSetting("BackDelay", 1.0, 1.0, 20.0, 1.0, () -> {
      boolean flag;
      if (this.slowFallingCheck.getValue() && this.springBack.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting sBThreshold = this.register(new NumberSetting("SBThreshold", 2.0, 1.0, 10.0, 1.0, () -> {
      boolean flag;
      if (this.slowFallingCheck.getValue() && this.springBack.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting sBWindow = this.register(new NumberSetting("SBWindow", 1.0, 0.5, 5.0, 0.1, () -> {
      boolean flag;
      if (this.slowFallingCheck.getValue() && this.springBack.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final Stopwatch hfh0Wzs = new Stopwatch();
   private final Stopwatch f6OV = new Stopwatch();
   private final Stopwatch field_18gS3iB17 = new Stopwatch();
   private int g1693e = 0;
   private boolean JQJj = false;
   private boolean field_3aDok = false;
   private AntiSlowFallingModule.SpringBackState S1WxIu = AntiSlowFallingModule.SpringBackState.IDLE;
   private int xgd2amOCa = 0;

   public AntiSlowFallingModule() {
      super("AntiSlowFalling", ClientModule.Category.Movement);
      this.setLocalizedName("反缓降");
      INSTANCE = this;
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (!isClientUnavailable() && this.slowFallingCheck.getValue()) {
         this.method1826();
         if (this.hfh0Wzs.passedMillis((double)((long)this.jumpTick.getValue()))) {
            if (mc.player.hasStatusEffect(StatusEffects.SLOW_FALLING)) {
               if (!mc.player.isSpectator()) {
                  if (Type046.method938()) {
                     if (!this.excludeWater.getValue() || !mc.player.isTouchingWater()) {
                        if (this.noFallFlying.getValue()) {
                           boolean flag = false;
                           Iterator iterator = mc.player.getArmorItems().iterator();

                           while (true) {
                              if (iterator.hasNext()) {
                                 ItemStack itemstack = (ItemStack)iterator.next();
                                 if (itemstack.getItem() != Items.ELYTRA) {
                                    continue;
                                 }

                                 flag = true;
                              }

                              if (mc.player.isFallFlying() || flag) {
                                 return;
                              }
                              break;
                           }
                        }

                        if (this.noWeb.getValue()) {
                           boolean flag1;
                           if (!Frog.PLAYER.method62(mc.player) && mc.world.getBlockState(Type046.method943(true)).getBlock() != Blocks.COBWEB) {
                              flag1 = false;
                           } else {
                              flag1 = true;
                           }

                           boolean flag2 = flag1;
                           if (flag2) {
                              return;
                           }
                        }

                        if (mc.player.isOnGround() && mc.player.fallDistance <= 0.0F) {
                           Type071.method1555(this.yMove.getValue());
                           this.hfh0Wzs.reset();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @EventHandler
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      if (this.slowFallingCheck.getValue() && this.springBack.getValue()) {
         if (var1.getPacket() instanceof PlayerPositionLookS2CPacket) {
            this.c1gbd7Qj();
         }
      }
   }

   private void c1gbd7Qj() {
      if (mc.player != null && mc.world != null) {
         if (!Type046.method938() || !mc.player.hasStatusEffect(StatusEffects.SLOW_FALLING)) {
            this.g1693e = 0;
         } else if (!this.excludeWater.getValue() || !mc.player.isTouchingWater()) {
            if (!this.noFallFlying.getValue() || !mc.player.isFallFlying()) {
               if (this.noWeb.getValue()) {
                  boolean flag1;
                  if (!Frog.PLAYER.method62(mc.player) && mc.world.getBlockState(Type046.method943(true)).getBlock() != Blocks.COBWEB) {
                     flag1 = false;
                  } else {
                     flag1 = true;
                  }

                  boolean flag = flag1;
                  if (flag) {
                     return;
                  }
               }

               if (this.g1693e == 0) {
                  this.f6OV.reset();
               }

               this.g1693e++;
               if (this.g1693e >= this.sBThreshold.getInt() && !this.f6OV.passedMillis((double)((long)(this.sBWindow.getValue() * 1000.0)))) {
                  this.field_3aDok = true;
                  this.g1693e = 0;
               }
            }
         }
      }
   }

   private void method1826() {
      if (!this.slowFallingCheck.getValue() || !this.springBack.getValue()) {
         this.ZxNsPpo();
      } else if (mc.player == null) {
         this.ZxNsPpo();
      } else {
         switch (this.S1WxIu) {
            case IDLE:
               if (this.field_3aDok) {
                  mc.options.sneakKey.setPressed(true);
                  this.JQJj = true;
                  this.xgd2amOCa = mc.player.age;
                  this.field_18gS3iB17.reset();
                  this.S1WxIu = AntiSlowFallingModule.SpringBackState.SNEAKING;
                  this.field_3aDok = false;
               }
               break;
            case SNEAKING:
               int i = mc.player.age;
               int j = i - this.xgd2amOCa;
               if (j >= this.backDelay.getValue()) {
                  mc.options.sneakKey.setPressed(false);
                  this.JQJj = false;
                  this.S1WxIu = AntiSlowFallingModule.SpringBackState.RELEASING;
                  this.field_18gS3iB17.reset();
               }
               break;
            case RELEASING:
               if (this.field_18gS3iB17.passedMillis(100.0)) {
                  this.S1WxIu = AntiSlowFallingModule.SpringBackState.IDLE;
               }
         }

         if (this.g1693e > 0 && this.f6OV.passedMillis((double)((long)(this.sBWindow.getValue() * 1000.0)))) {
            this.g1693e = 0;
         }
      }
   }

   private void ZxNsPpo() {
      if (this.JQJj) {
         mc.options.sneakKey.setPressed(false);
      }

      this.S1WxIu = AntiSlowFallingModule.SpringBackState.IDLE;
      this.JQJj = false;
      this.field_3aDok = false;
      this.g1693e = 0;
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.ZxNsPpo();
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.ZxNsPpo();
   }

   private enum SpringBackState {
      IDLE,
      SNEAKING,
      RELEASING;
   }
}
