package dev.asahikawa.recovered.module;

import com.mojang.authlib.GameProfile;
import dev.asahikawa.Frog;
import dev.asahikawa.asm.accessors.ILivingEntity;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.StringSetting;
import dev.asahikawa.recovered.other.Type008;
import dev.asahikawa.recovered.other.Type009;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type083;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket.InteractType;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;

public class FakePlayerModule extends ClientModule {
   public static FakePlayerModule INSTANCE;
   public static FakePlayerModule.FakePlayerEntity TZNl2COh;
   final StringSetting name = this.register(new StringSetting("Name", "bot"));
   private final BooleanSetting damage = this.register(new BooleanSetting("Damage", true));
   private final BooleanSetting death = this.register(new BooleanSetting("Death", false).method1833(this::JXTh))
      .method334("Empty both hands and respawn at the death position with full health.");
   private final BooleanSetting autoTotem = this.register(new BooleanSetting("AutoTotem", true, () -> {
      boolean flag;
      if (!this.death.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting record = this.register(new BooleanSetting("Record", false));
   public final BooleanSetting play = this.register(new BooleanSetting("Play", false));
   final List<FakePlayerModule.PlayerState> wC74 = new ArrayList<>();
   int dT296xXp5;
   boolean field_1QJ7 = false;

   public FakePlayerModule() {
      super("FakePlayer", ClientModule.Category.Misc);
      this.setLocalizedName("假人");
      INSTANCE = this;
   }

   @Override
   public String getInfo() {
      return this.name.getValue();
   }

   @Override
   public void onEnable() {
      if (isClientUnavailable()) {
         this.disable();
      } else {
         TZNl2COh = new FakePlayerModule.FakePlayerEntity(mc.player, this.name.getValue());
         this.JXTh();
         mc.world.addEntity(TZNl2COh);
      }
   }

   private void JXTh() {
      if (TZNl2COh != null) {
         if (this.death.getValue()) {
            if (!TZNl2COh.getMainHandStack().isEmpty()) {
               TZNl2COh.setStackInHand(Hand.MAIN_HAND, ItemStack.EMPTY);
            }

            if (!TZNl2COh.getOffHandStack().isEmpty()) {
               TZNl2COh.setStackInHand(Hand.OFF_HAND, ItemStack.EMPTY);
            }
         } else if (this.autoTotem.getValue()) {
            if (!TZNl2COh.getMainHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
               TZNl2COh.setStackInHand(Hand.MAIN_HAND, new ItemStack(Items.TOTEM_OF_UNDYING));
            }

            if (!TZNl2COh.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
               TZNl2COh.setStackInHand(Hand.OFF_HAND, new ItemStack(Items.TOTEM_OF_UNDYING));
            }
         }
      }
   }

   private void method1614(FakePlayerModule.FakePlayerEntity var1) {
      if (var1 == TZNl2COh && var1.clientWorld == mc.world && this.isEnabled()) {
         FakePlayerModule.FakePlayerEntity fakeplayermodule$fakeplayerentity = new FakePlayerModule.FakePlayerEntity(var1, this.name.getValue());
         fakeplayermodule$fakeplayerentity.setHealth(fakeplayermodule$fakeplayerentity.getMaxHealth());
         fakeplayermodule$fakeplayerentity.setAbsorptionAmount(0.0F);
         fakeplayermodule$fakeplayerentity.prevX = fakeplayermodule$fakeplayerentity.getX();
         fakeplayermodule$fakeplayerentity.prevY = fakeplayermodule$fakeplayerentity.getY();
         fakeplayermodule$fakeplayerentity.prevZ = fakeplayermodule$fakeplayerentity.getZ();
         fakeplayermodule$fakeplayerentity.updateTrackedPosition(
            fakeplayermodule$fakeplayerentity.prevX, fakeplayermodule$fakeplayerentity.prevY, fakeplayermodule$fakeplayerentity.prevZ
         );
         Frog.POP.method903(var1);
         mc.world.removeEntity(var1.getId(), RemovalReason.KILLED);
         if (TZNl2COh == var1 && this.isEnabled() && var1.clientWorld == mc.world) {
            TZNl2COh = fakeplayermodule$fakeplayerentity;
            this.JXTh();
            mc.world.addEntity(fakeplayermodule$fakeplayerentity);
         }
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (TZNl2COh == null || TZNl2COh.clientWorld != mc.world) {
         this.disable();
      } else if (this.death.getValue() && TZNl2COh.isDead()) {
         this.method1614(TZNl2COh);
      } else {
         this.JXTh();
         if (this.record.getValue() != this.field_1QJ7 && this.record.getValue()) {
            this.wC74.clear();
         }

         this.field_1QJ7 = this.record.getValue();
         if (this.record.getValue()) {
            this.wC74.add(new FakePlayerModule.PlayerState(mc.player.getX(), mc.player.getY(), mc.player.getZ(), mc.player.getYaw(), mc.player.getPitch()));
         }

         if (this.play.getValue() && !this.wC74.isEmpty()) {
            this.dT296xXp5++;
            if (this.dT296xXp5 >= this.wC74.size()) {
               this.dT296xXp5 = 0;
            }

            FakePlayerModule.PlayerState fakeplayermodule$playerstate = this.wC74.get(this.dT296xXp5);
            TZNl2COh.setYaw(fakeplayermodule$playerstate.yaw);
            TZNl2COh.setPitch(fakeplayermodule$playerstate.pitch);
            TZNl2COh.setHeadYaw(fakeplayermodule$playerstate.yaw);
            TZNl2COh.updateTrackedPosition(fakeplayermodule$playerstate.x, fakeplayermodule$playerstate.y, fakeplayermodule$playerstate.z);
            TZNl2COh.updateTrackedPositionAndAngles(
               fakeplayermodule$playerstate.x,
               fakeplayermodule$playerstate.y,
               fakeplayermodule$playerstate.z,
               fakeplayermodule$playerstate.yaw,
               fakeplayermodule$playerstate.pitch,
               3
            );
         }
      }
   }

   @Override
   public void onDisable() {
      if (TZNl2COh != null) {
         TZNl2COh.clientWorld.removeEntity(TZNl2COh.getId(), RemovalReason.DISCARDED);
         TZNl2COh = null;
      }
   }

   @EventHandler
   public void onPacketEventSend(PacketEvent.Send var1) {
      if (TZNl2COh != null && TZNl2COh.clientWorld == mc.world && mc.player != null) {
         Packet packet = var1.getPacket();
         PlayerInteractEntityC2SPacket playerinteractentityc2spacket;
         if (packet instanceof PlayerInteractEntityC2SPacket
            && CriticalsModule.method396(playerinteractentityc2spacket = (PlayerInteractEntityC2SPacket)packet) == InteractType.ATTACK
            && CriticalsModule.method395(playerinteractentityc2spacket) == TZNl2COh) {
            mc.world.playSound(mc.player, TZNl2COh.getX(), TZNl2COh.getY(), TZNl2COh.getZ(), SoundEvents.ENTITY_PLAYER_HURT, SoundCategory.PLAYERS, 1.0F, 1.0F);
            float f = Type009.method242(mc.player, TZNl2COh);
            if ((
                  mc.player.fallDistance > 0.0F
                     || CriticalsModule.INSTANCE.isEnabled()
                        && !CriticalsModule.INSTANCE.mode.is(CriticalsModule.Mode.Ground)
                        && (mc.player.isOnGround() || !CriticalsModule.INSTANCE.onlyGround.getValue())
               )
               && (!mc.player.isOnGround() || CriticalsModule.INSTANCE.isEnabled() && !CriticalsModule.INSTANCE.mode.is(CriticalsModule.Mode.Ground))
               && !mc.player.isClimbing()
               && !mc.player.isTouchingWater()
               && !mc.player.hasStatusEffect(StatusEffects.BLINDNESS)
               && !mc.player.hasVehicle()) {
               mc.world
                  .playSound(
                     mc.player, TZNl2COh.getX(), TZNl2COh.getY(), TZNl2COh.getZ(), SoundEvents.ENTITY_PLAYER_ATTACK_CRIT, SoundCategory.PLAYERS, 1.0F, 1.0F
                  );
               mc.player.addCritParticles(TZNl2COh);
            }

            this.method1615(TZNl2COh, f, true);
         }
      }
   }

   @EventHandler
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      if (var1.getPacket() instanceof ExplosionS2CPacket explosions2cpacket) {
         FakePlayerModule.FakePlayerEntity fakeplayermodule$fakeplayerentity = TZNl2COh;
         if (fakeplayermodule$fakeplayerentity != null) {
            mc.execute(
               () -> {
                  if (this.isEnabled()
                     && this.damage.getValue()
                     && fakeplayermodule$fakeplayerentity == TZNl2COh
                     && fakeplayermodule$fakeplayerentity.clientWorld == mc.world
                     && fakeplayermodule$fakeplayerentity.hurtTime <= 0
                     && mc.player != null) {
                     Vec3d vec3d = new Vec3d(explosions2cpacket.getX(), explosions2cpacket.getY(), explosions2cpacket.getZ());
                     if (!(vec3d.squaredDistanceTo(fakeplayermodule$fakeplayerentity.getPos()) > 100.0)) {
                        Type008 type008 = new Type008(vec3d);
                        float f1;
                        if (Type083.method54(type008) == Blocks.RESPAWN_ANCHOR) {
                           f1 = (float)AutoAnchorModule.INSTANCE.method1810(type008, fakeplayermodule$fakeplayerentity, fakeplayermodule$fakeplayerentity);
                        } else {
                           f1 = AutoCrystalModule.INSTANCE.method1157(vec3d, fakeplayermodule$fakeplayerentity, fakeplayermodule$fakeplayerentity);
                        }

                        FakePlayerModule fakeplayermodule4;
                        FakePlayerModule.FakePlayerEntity fakeplayermodule$fakeplayerentity5;
                        float f6;
                        boolean flag;
                        label50: {
                           float f = f1;
                           KillEffectModule killeffectmodule = KillEffectModule.INSTANCE;
                           FakePlayerModule fakeplayermodule3;
                           FakePlayerModule.FakePlayerEntity fakeplayermodule$fakeplayerentity4;
                           float f5;
                           if (killeffectmodule != null) {
                              float f2 = f;
                              FakePlayerModule.FakePlayerEntity fakeplayermodule$fakeplayerentity1 = fakeplayermodule$fakeplayerentity;
                              FakePlayerModule fakeplayermodule = this;
                              if (killeffectmodule.isEnabled()) {
                                 float f3 = f2;
                                 FakePlayerModule.FakePlayerEntity fakeplayermodule$fakeplayerentity2 = fakeplayermodule$fakeplayerentity1;
                                 FakePlayerModule fakeplayermodule1 = fakeplayermodule;
                                 if (killeffectmodule.method601(vec3d)) {
                                    float f4 = f3;
                                    FakePlayerModule.FakePlayerEntity fakeplayermodule$fakeplayerentity3 = fakeplayermodule$fakeplayerentity2;
                                    FakePlayerModule fakeplayermodule2 = fakeplayermodule1;
                                    flag = true;
                                    f6 = f4;
                                    fakeplayermodule$fakeplayerentity5 = fakeplayermodule$fakeplayerentity3;
                                    fakeplayermodule4 = fakeplayermodule2;
                                    break label50;
                                 }

                                 f5 = f3;
                                 fakeplayermodule$fakeplayerentity4 = fakeplayermodule$fakeplayerentity2;
                                 fakeplayermodule3 = fakeplayermodule1;
                              } else {
                                 f5 = f2;
                                 fakeplayermodule$fakeplayerentity4 = fakeplayermodule$fakeplayerentity1;
                                 fakeplayermodule3 = fakeplayermodule;
                              }
                           } else {
                              f5 = f;
                              fakeplayermodule$fakeplayerentity4 = fakeplayermodule$fakeplayerentity;
                              fakeplayermodule3 = this;
                           }

                           flag = false;
                           f6 = f5;
                           fakeplayermodule$fakeplayerentity5 = fakeplayermodule$fakeplayerentity4;
                           fakeplayermodule4 = fakeplayermodule3;
                        }

                        fakeplayermodule4.method1615(fakeplayermodule$fakeplayerentity5, f6, flag);
                     }
                  }
               }
            );
         }
      }
   }

   private void method1615(FakePlayerModule.FakePlayerEntity var1, float var2, boolean var3) {
      if (var1 == TZNl2COh && var1.hurtTime <= 0 && !var1.isDead() && var2 > 0.0F) {
         if (var3 && KillEffectModule.INSTANCE != null) {
            KillEffectModule.INSTANCE.method603(var1);
         }

         DamageSource damagesource = mc.world.getDamageSources().generic();
         var1.onDamaged(damagesource);
         float f = Math.min(var1.getAbsorptionAmount(), var2);
         var1.setAbsorptionAmount(var1.getAbsorptionAmount() - f);
         var1.setHealth(var1.getHealth() - (var2 - f));
         if (var1.isDead()) {
            if (this.death.getValue()) {
               if (KillEffectModule.INSTANCE != null) {
                  KillEffectModule.INSTANCE.method604(var1, false);
               }

               this.method1614(var1);
            } else if (var1.tryUseTotem(damagesource)) {
               var1.setHealth(10.0F);
               Frog.POP.method904(var1);
               new EntityStatusS2CPacket(var1, (byte)35).apply(mc.getNetworkHandler());
            }
         }
      }
   }

   public static class FakePlayerEntity extends OtherClientPlayerEntity {
      private final boolean rgl9U2;

      public FakePlayerEntity(PlayerEntity var1, String var2) {
         super(ClientAccess.mc.world, new GameProfile(UUID.fromString("66666666-6666-6666-6666-666666666666"), var2));
         this.copyPositionAndRotation(var1);
         this.prevX = var1.prevX;
         this.prevZ = var1.prevZ;
         this.prevY = var1.prevY;
         this.bodyYaw = var1.bodyYaw;
         this.headYaw = var1.headYaw;
         this.handSwingProgress = var1.handSwingProgress;
         this.handSwingTicks = var1.handSwingTicks;
         this.limbAnimator.setSpeed(var1.limbAnimator.getSpeed());
         this.limbAnimator.pos = var1.limbAnimator.getPos();
         ((ILivingEntity)this).setLeaningPitch(((ILivingEntity)var1).getLeaningPitch());
         ((ILivingEntity)this).setLastLeaningPitch(((ILivingEntity)var1).getLeaningPitch());
         this.touchingWater = var1.isTouchingWater();
         this.setSneaking(var1.isSneaking());
         this.setPose(var1.getPose());
         this.setFlag(7, var1.isFallFlying());
         this.rgl9U2 = var1.isOnGround();
         this.setOnGround(this.rgl9U2);
         this.getInventory().selectedSlot = var1.getInventory().selectedSlot;

         for (int i = 0; i < var1.getInventory().size(); i++) {
            this.getInventory().setStack(i, var1.getInventory().getStack(i).copy());
         }

         this.setAbsorptionAmountUnclamped(var1.getAbsorptionAmount());
         this.setHealth(var1.getHealth());
         this.setBoundingBox(var1.getBoundingBox());
      }

      public boolean isOnGround() {
         return this.rgl9U2;
      }

      public boolean isSpectator() {
         return false;
      }

      public boolean isCreative() {
         return false;
      }
   }

   private record PlayerState(double x, double y, double z, float yaw, float pitch) {
   }
}
