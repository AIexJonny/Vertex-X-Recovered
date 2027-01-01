package dev.asahikawa.recovered.module;

import dev.asahikawa.asm.accessors.IPlayerInteractEntityC2SPacket;
import dev.asahikawa.asm.accessors.IPlayerMoveC2SPacket;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type071;
import dev.asahikawa.recovered.other.Type083;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket.Handler;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket.InteractType;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class CriticalsModule extends ClientModule {
   public static CriticalsModule INSTANCE;
   public final EnumSetting<CriticalsModule.Mode> mode = this.register(new EnumSetting<>("Mode", CriticalsModule.Mode.OldNCP));
   public final BooleanSetting onlyGround = this.register(new BooleanSetting("OnlyGround", true, () -> {
      boolean flag;
      if (!this.mode.is(CriticalsModule.Mode.Ground)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting setNoGround = this.register(new BooleanSetting("SetNoGround", false, () -> this.mode.is(CriticalsModule.Mode.Ground)));
   private final BooleanSetting blockCheck = this.register(new BooleanSetting("BlockCheck", true, () -> this.mode.is(CriticalsModule.Mode.Ground)));
   private final BooleanSetting autoJump = this.register(new BooleanSetting("AutoJump", true, () -> this.mode.is(CriticalsModule.Mode.Ground)).method1830());
   private final BooleanSetting mini = this.register(new BooleanSetting("Mini", true, () -> {
      boolean flag;
      if (this.mode.is(CriticalsModule.Mode.Ground) && this.autoJump.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting motionY = this.register(new NumberSetting("MotionY", 0.05, 0.0, 1.0, 1.0E-10, () -> {
      boolean flag;
      if (this.mode.is(CriticalsModule.Mode.Ground) && this.autoJump.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting autoDisable = this.register(new BooleanSetting("AutoDisable", true, () -> this.mode.is(CriticalsModule.Mode.Ground)));
   private final BooleanSetting crawlingDisable = this.register(new BooleanSetting("CrawlingDisable", true, () -> this.mode.is(CriticalsModule.Mode.Ground)));
   private final BooleanSetting flight = this.register(new BooleanSetting("Flight", false, () -> this.mode.is(CriticalsModule.Mode.Ground)));
   boolean kjb1tLRpu = false;

   public CriticalsModule() {
      super("Criticals", ClientModule.Category.Combat);
      this.setLocalizedName("刀刀暴击");
      INSTANCE = this;
   }

   @Override
   public String getInfo() {
      return this.mode.getValue().name();
   }

   @EventHandler
   public void onPacketEventSend(PacketEvent.Send var1) {
      if (!var1.isCancelled()) {
         if (!BlinkModule.INSTANCE.isEnabled() || !BlinkModule.INSTANCE.pauseModule.getValue()) {
            if (this.mode.is(CriticalsModule.Mode.Ground)) {
               {
                  if (!AutoPearlModule.G74tP5O5E && !PhaseModule.INSTANCE.isEnabled()) {
                     if (this.setNoGround.getValue()) {
                        if (var1.getPacket() instanceof PlayerMoveC2SPacket) {
                           ((IPlayerMoveC2SPacket)var1.getPacket()).setOnGround(false);
                        }
                     }
                  }
               }
            } else {
               Packet packet = var1.getPacket();
               Entity entity;
               PlayerInteractEntityC2SPacket playerinteractentityc2spacket;
               if (packet instanceof PlayerInteractEntityC2SPacket
                  && method396(playerinteractentityc2spacket = (PlayerInteractEntityC2SPacket)packet) == InteractType.ATTACK
                  && !((entity = method395(playerinteractentityc2spacket)) instanceof EndCrystalEntity)
                  && (!this.onlyGround.getValue() || mc.player.isOnGround() || mc.player.getAbilities().flying)
                  && !mc.player.isInLava()
                  && !mc.player.isTouchingWater()
                  && entity != null) {
                  this.method394(entity);
               }
            }
         }
      }
   }

   @Override
   public void onTick() {
      if (this.mode.is(CriticalsModule.Mode.Ground) && this.autoDisable.getValue()) {
         this.disable();
      }
   }

   @Override
   public void onEnable() {
      if (!BlinkModule.INSTANCE.isEnabled() || !BlinkModule.INSTANCE.pauseModule.getValue()) {
         this.kjb1tLRpu = true;
         if (this.mode.is(CriticalsModule.Mode.Ground)) {
            if (isClientUnavailable()) {
               if (this.autoDisable.getValue()) {
                  this.disable();
               }
            } else if (Type071.method1546() && this.autoDisable.getValue()) {
               this.disable();
            } else if (this.crawlingDisable.getValue() && mc.player.isCrawling()) {
               this.disable();
            } else if (mc.player.isOnGround()
               && this.autoJump.getValue()
               && (!this.blockCheck.getValue() || Type083.method1782(mc.player, new Box(Type046.method943(true).up(2))))) {
               this.method393();
            }
         }
      }
   }

   public void method393() {
      if (this.mini.getValue()) {
         Type071.method1555(this.motionY.getValue());
      } else {
         mc.player.jump();
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (!BlinkModule.INSTANCE.isEnabled() || !BlinkModule.INSTANCE.pauseModule.getValue()) {
         if (this.mode.is(CriticalsModule.Mode.Ground)) {
            if (this.crawlingDisable.getValue() && mc.player.isCrawling()) {
               this.disable();
            } else if (Type071.method1546() && this.autoDisable.getValue()) {
               this.disable();
            } else if (this.flight.getValue() && mc.player.fallDistance > 0.0F) {
               Type071.method1555(0.0);
               Type071.method1553(0.0);
               Type071.method1556(0.0);
               this.kjb1tLRpu = false;
            } else if (this.blockCheck.getValue() && !Type083.method1782(mc.player, new Box(Type046.method943(true).up(2)))) {
               this.kjb1tLRpu = true;
            } else if (mc.player.isOnGround() && this.autoJump.getValue() && (this.flight.getValue() || this.kjb1tLRpu)) {
               this.method393();
               this.kjb1tLRpu = false;
            }
         }
      }
   }

   public void method394(Entity var1) {
      switch ((CriticalsModule.Mode)this.mode.getValue()) {
         case UpdatedNCP:
            mc.player.addCritParticles(var1);
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 2.71875E-7, mc.player.getZ(), false));
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY(), mc.player.getZ(), false));
            break;
         case Strict:
            mc.player.addCritParticles(var1);
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 0.062600301692775, mc.player.getZ(), false));
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 0.07260029960661, mc.player.getZ(), false));
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY(), mc.player.getZ(), false));
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY(), mc.player.getZ(), false));
            break;
         case NCP:
            mc.player.addCritParticles(var1);
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 0.0625, mc.player.getZ(), false));
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY(), mc.player.getZ(), false));
            break;
         case OldNCP:
            mc.player.addCritParticles(var1);
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 1.058293536E-5, mc.player.getZ(), false));
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 9.16580235E-6, mc.player.getZ(), false));
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 1.0371854E-7, mc.player.getZ(), false));
            break;
         case Hypixel2K22:
            mc.player.addCritParticles(var1);
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 0.0045, mc.player.getZ(), true));
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 1.52121E-4, mc.player.getZ(), false));
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 0.3, mc.player.getZ(), false));
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 0.025, mc.player.getZ(), false));
            break;
         case Packet:
            mc.player.addCritParticles(var1);
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 5.0E-4, mc.player.getZ(), false));
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 1.0E-4, mc.player.getZ(), false));
         case Ground:
         default:
            break;
         case BBTT:
            if (Type071.method1546() || !Type071.method358()) {
               return;
            }

            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY(), mc.player.getZ(), true));
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 0.0625, mc.player.getZ(), false));
            mc.getNetworkHandler().sendPacket(new PositionAndOnGround(mc.player.getX(), mc.player.getY() + 0.045, mc.player.getZ(), false));
      }
   }

   public static Entity method395(PlayerInteractEntityC2SPacket var0) {
      Entity entity;
      if (mc.world == null) {
         entity = null;
      } else {
         entity = mc.world.getEntityById(((IPlayerInteractEntityC2SPacket)var0).getEntityId());
      }

      return entity;
   }

   public static InteractType method396(PlayerInteractEntityC2SPacket var0) {
      final InteractType[] ainteracttype = new InteractType[1];
      var0.handle(new Handler() {
         public void interact(Hand var1) {
            ainteracttype[0] = InteractType.INTERACT;
         }

         public void interactAt(Hand var1, Vec3d var2) {
            ainteracttype[0] = InteractType.INTERACT_AT;
         }

         public void attack() {
            ainteracttype[0] = InteractType.ATTACK;
         }
      });
      return ainteracttype[0];
   }

   public enum Mode {
      UpdatedNCP,
      Strict,
      NCP,
      OldNCP,
      Hypixel2K22,
      Packet,
      Ground,
      BBTT;
   }
}
