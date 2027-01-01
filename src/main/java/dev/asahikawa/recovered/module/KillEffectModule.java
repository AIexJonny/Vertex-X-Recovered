package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.other.ParticleRenderer;
import dev.asahikawa.recovered.other.Type020;
import dev.asahikawa.recovered.other.Type021;
import dev.asahikawa.recovered.other.Type028;
import dev.asahikawa.recovered.other.Type075;
import java.awt.Color;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import net.minecraft.block.Blocks;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket.InteractType;
import net.minecraft.network.packet.s2c.play.EntityDamageS2CPacket;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public class KillEffectModule extends ClientModule {
   public static KillEffectModule INSTANCE;
   private static final SoundEvent field_4mZbe = SoundEvent.of(Identifier.of("frog", "kill_03"));
   private static final SoundEvent XxcrH = SoundEvent.of(Identifier.of("frog", "pop_01"));
   private final Type021 field_95Uf7v = new Type021();
   private final ParticleRenderer field_49xh61uV9 = new ParticleRenderer();
   private boolean aRRW0;
   private final ArrayDeque<KillEffectModule.Blast> Y85ZIf2kq = new ArrayDeque<>();
   private final NumberSetting radius = this.register(new NumberSetting("Radius", 12, 1, 64).suffix("m"))
      .method334("Maximum distance at death or totem activation.");
   private final BooleanSetting pop = this.register(new BooleanSetting("Pop", false)).method334("Also play effects when a player you damaged uses a totem.");
   private final BooleanSetting screenGlow = this.register(new BooleanSetting("ScreenGlow", true).method1830());
   private final EnumSetting<Type021.Style> glowStyle = this.register(new EnumSetting<>("GlowStyle", Type021.Style.Impact, this.screenGlow::Fuhpk));
   private final ColorSetting glowColor = this.register(new ColorSetting("GlowColor", new Color(171, 130, 255, 200), this.screenGlow::Fuhpk));
   private final NumberSetting duration = this.register(new NumberSetting("Duration", 600.0, 150.0, 1200.0, 25.0, this.screenGlow::Fuhpk).suffix("ms"));
   private final NumberSetting glowWidth = this.register(new NumberSetting("GlowWidth", 18, 5, 35, this.screenGlow::Fuhpk).suffix("%"));
   private final Set<PlayerEntity> e193t7 = Collections.newSetFromMap(new IdentityHashMap<>());
   private PlayerEntity field_7xp8dEd4;
   private long field_5d1cUMnNo;
   private final BooleanSetting ray = this.register(new BooleanSetting("Ray", false).method1830());
   private final ColorSetting rayColor = this.register(new ColorSetting("RayColor", new Color(146, 90, 255), this.ray::Fuhpk));
   private final BooleanSetting drift = this.register(new BooleanSetting("Drift", false).method1830());
   private final ColorSetting driftColor = this.register(new ColorSetting("DriftColor", new Color(145, 79, 255), this.drift::Fuhpk));
   private final BooleanSetting lightning = this.register(new BooleanSetting("Lightning", true));
   private final NumberSetting killVolume = this.register(new NumberSetting("KillVolume", 65.0, 0.0, 100.0, 1.0).suffix("%"));
   private final NumberSetting popVolume = this.register(new NumberSetting("PopVolume", 55.0, 0.0, 100.0, 1.0).suffix("%"));
   private final BooleanSetting levelUp = this.register(new BooleanSetting("LevelUp", false).method1830());
   private final NumberSetting lMaxPitch = this.register(new NumberSetting("LMaxPitch", 1.0, 0.0, 2.0, 0.1, this.levelUp::Fuhpk));
   private final NumberSetting lMinPitch = this.register(new NumberSetting("LMinPitch", 1.0, 0.0, 2.0, 0.1, this.levelUp::Fuhpk));
   private final BooleanSetting trident = this.register(new BooleanSetting("Trident", false).method1830());
   private final NumberSetting tMaxPitch = this.register(new NumberSetting("TMaxPitch", 1.0, 0.0, 2.0, 0.1, this.trident::Fuhpk));
   private final NumberSetting tMinPitch = this.register(new NumberSetting("TMinPitch", 1.0, 0.0, 2.0, 0.1, this.trident::Fuhpk));
   private final NumberSetting factor = this.register(new NumberSetting("Factor", 1.0, 1.0, 10.0, 1.0));

   public KillEffectModule() {
      super("KillEffect", ClientModule.Category.Misc);
      INSTANCE = this;
      this.setLocalizedName("击杀效果");
   }

   @EventHandler
   public void onPacketEventSent(PacketEvent.Sent var1) {
      if (mc.world != null && mc.player != null && mc.isOnThread()) {
         Vec3d vec3d;
         if (var1.getPacket() instanceof PlayerInteractEntityC2SPacket playerinteractentityc2spacket
            && CriticalsModule.method396(playerinteractentityc2spacket) == InteractType.ATTACK
            && CriticalsModule.method395(playerinteractentityc2spacket) instanceof EndCrystalEntity endcrystalentity) {
            vec3d = endcrystalentity.getPos();
         } else {
            if (!(var1.getPacket() instanceof PlayerInteractBlockC2SPacket playerinteractblockc2spacket)) {
               return;
            }

            BlockPos blockpos = playerinteractblockc2spacket.getBlockHitResult().getBlockPos();
            if (!mc.world.getBlockState(blockpos).isOf(Blocks.RESPAWN_ANCHOR)
               || mc.player.getStackInHand(playerinteractblockc2spacket.getHand()).isOf(Items.GLOWSTONE)) {
               return;
            }

            vec3d = blockpos.toCenterPos();
         }

         if (this.Y85ZIf2kq.size() >= 16) {
            this.Y85ZIf2kq.removeFirst();
         }

         this.Y85ZIf2kq.addLast(new KillEffectModule.Blast(vec3d, System.nanoTime()));
      }
   }

   boolean method601(Vec3d var1) {
      if (var1 == null) {
         return false;
      }

      long i = System.nanoTime();

      while (!this.Y85ZIf2kq.isEmpty() && i - this.Y85ZIf2kq.peekFirst().time() > 1000000000L) {
         this.Y85ZIf2kq.removeFirst();
      }

      for (KillEffectModule.Blast killeffectmodule$blast : this.Y85ZIf2kq) {
         if (killeffectmodule$blast.center().squaredDistanceTo(var1) <= 0.25) {
            return true;
         }
      }

      return false;
   }

   public void method602(ClientWorld var1, EntityDamageS2CPacket var2) {
      if (mc.player != null && var1 != null && var1 == mc.world) {
         if (var1.getEntityById(var2.entityId()) instanceof PlayerEntity playerentity && playerentity != mc.player) {
            DamageSource damagesource = var2.createDamageSource(var1);
            if (damagesource.getAttacker() == mc.player
               || damagesource.getSource() == mc.player
               || var2.sourceCauseId() < 0 && damagesource.isIn(DamageTypeTags.IS_EXPLOSION) && this.method601(damagesource.getPosition())) {
               this.method603(playerentity);
            }
         }
      }
   }

   void method603(PlayerEntity var1) {
      if (this.isEnabled() && mc.player != null && var1 != mc.player && var1.getWorld() == mc.world) {
         if (this.field_7xp8dEd4 != mc.player) {
            this.e193t7.clear();
            this.field_7xp8dEd4 = mc.player;
         }

         this.e193t7.add(var1);
      }
   }

   public void method604(PlayerEntity var1, boolean var2) {
      if (this.isEnabled() && var1 != null && var1 != mc.player) {
         if (var2) {
            if (this.pop.getValue() && this.e193t7.contains(var1)) {
               this.method608(var1, true);
            }
         } else {
            this.method607(var1);
         }
      }
   }

   @EventHandler
   public void method605(Type028 var1) {
      if (var1.method508() instanceof PlayerEntity playerentity) {
         if (playerentity == this.field_7xp8dEd4) {
            this.method609();
         } else if (playerentity.isDead()) {
            this.method607(playerentity);
         } else {
            this.e193t7.remove(playerentity);
         }
      }
   }

   @EventHandler
   public void method606(Type075 var1) {
      this.method607(var1.method1282());
   }

   private void method607(PlayerEntity var1) {
      if (this.e193t7.remove(var1)) {
         this.method608(var1, false);
      }
   }

   private void method608(PlayerEntity var1, boolean var2) {
      if (mc.player != null && mc.player == this.field_7xp8dEd4 && var1 != mc.player && var1.getWorld() == mc.world) {
         double d0 = this.radius.getValue();
         if (!(mc.player.squaredDistanceTo(var1) > d0 * d0)) {
            NumberSetting numbersetting;
            if (var2) {
               numbersetting = this.popVolume;
            } else {
               numbersetting = this.killVolume;
            }

            float f = numbersetting.getFloat() * 0.01F;
            if (f > 0.0F) {
               SoundManager soundmanager3 = mc.getSoundManager();
               SoundManager soundmanager2;
               SoundEvent soundevent;
               if (var2) {
                  SoundManager soundmanager = soundmanager3;
                  soundevent = XxcrH;
                  soundmanager2 = soundmanager;
               } else {
                  SoundManager soundmanager1 = soundmanager3;
                  soundevent = field_4mZbe;
                  soundmanager2 = soundmanager1;
               }

               soundmanager2.play(PositionedSoundInstance.master(soundevent, 1.0F, f));
            }

            if (this.screenGlow.getValue()) {
               this.aRRW0 = true;
            }

            if (this.ray.getValue() || this.drift.getValue()) {
               this.field_49xh61uV9.method923(var1.getPos(), this.ray.getValue(), this.drift.getValue());
            }

            for (int i = 0; i < this.factor.getValue(); i++) {
               this.method610(var1);
            }
         }
      }
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      if (!this.field_49xh61uV9.method924()) {
         if (mc.player == this.field_7xp8dEd4 && mc.world != null && (this.ray.getValue() || this.drift.getValue())) {
            ParticleRenderer particlerenderer6 = this.field_49xh61uV9;
            Camera camera6 = mc.gameRenderer.getCamera();
            ParticleRenderer particlerenderer2;
            MatrixStack matrixstack2;
            Camera camera2;
            int i;
            if (this.ray.getValue()) {
               Camera camera = camera6;
               MatrixStack matrixstack = var1;
               ParticleRenderer particlerenderer = particlerenderer6;
               i = this.rayColor.getValue().getRGB();
               camera2 = camera;
               matrixstack2 = matrixstack;
               particlerenderer2 = particlerenderer;
            } else {
               Camera camera1 = camera6;
               MatrixStack matrixstack1 = var1;
               ParticleRenderer particlerenderer1 = particlerenderer6;
               i = 0;
               camera2 = camera1;
               matrixstack2 = matrixstack1;
               particlerenderer2 = particlerenderer1;
            }

            ParticleRenderer particlerenderer5;
            MatrixStack matrixstack5;
            Camera camera5;
            int l;
            int i1;
            if (this.drift.getValue()) {
               int j = i;
               Camera camera3 = camera2;
               MatrixStack matrixstack3 = matrixstack2;
               ParticleRenderer particlerenderer3 = particlerenderer2;
               i1 = this.driftColor.getValue().getRGB();
               l = j;
               camera5 = camera3;
               matrixstack5 = matrixstack3;
               particlerenderer5 = particlerenderer3;
            } else {
               int k = i;
               Camera camera4 = camera2;
               MatrixStack matrixstack4 = matrixstack2;
               ParticleRenderer particlerenderer4 = particlerenderer2;
               i1 = 0;
               l = k;
               camera5 = camera4;
               matrixstack5 = matrixstack4;
               particlerenderer5 = particlerenderer4;
            }

            particlerenderer5.method925(matrixstack5, camera5, l, i1);
         } else {
            this.field_49xh61uV9.method847();
         }
      }
   }

   public void fre9(DrawContext var1) {
      if (this.aRRW0 || this.field_5d1cUMnNo != 0L) {
         if (this.screenGlow.getValue() && mc.player == this.field_7xp8dEd4 && mc.world != null && !mc.options.hudHidden) {
            long i = System.nanoTime();
            if (this.aRRW0) {
               this.field_5d1cUMnNo = i;
               this.aRRW0 = false;
            }

            float f = (float)(i - this.field_5d1cUMnNo) / (this.duration.getFloat() * 1000000.0F);
            if (f >= 1.0F) {
               this.field_5d1cUMnNo = 0L;
            } else {
               int j = var1.getScaledWindowWidth();
               int k = var1.getScaledWindowHeight();
               Type021.Style type021$style = this.glowStyle.getValue();
               float f1 = this.glowWidth.getFloat() * 0.01F;
               int l = this.glowColor.getValue().getRGB();
               this.field_95Uf7v.method496(type021$style, f, f1, l, j, k);
               var1.draw();
               VertexConsumer vertexconsumer = var1.getVertexConsumers().getBuffer(RenderLayer.getGui());
               Matrix4f matrix4f = var1.getMatrices().peek().getPositionMatrix();

               for (int i1 = 0; i1 < 32; i1++) {
                  float f2 = k * this.field_95Uf7v.ee3FrMs[i1];
                  float f3 = k * this.field_95Uf7v.ee3FrMs[i1 + 1];

                  for (int j1 = 0; j1 < 48; j1++) {
                     int k1 = i1 * 49 + j1;
                     int l1 = k1 + 48 + 1;
                     int[] aint = this.field_95Uf7v.Cam5v04;
                     if ((aint[k1] | aint[l1] | aint[l1 + 1] | aint[k1 + 1]) >>> 24 != 0) {
                        float f4 = j * this.field_95Uf7v.JZfU7P96[j1];
                        float f5 = j * this.field_95Uf7v.JZfU7P96[j1 + 1];
                        vertexconsumer.vertex(matrix4f, f4, f2, 0.0F).color(aint[k1]);
                        vertexconsumer.vertex(matrix4f, f4, f3, 0.0F).color(aint[l1]);
                        vertexconsumer.vertex(matrix4f, f5, f3, 0.0F).color(aint[l1 + 1]);
                        vertexconsumer.vertex(matrix4f, f5, f2, 0.0F).color(aint[k1 + 1]);
                     }
                  }
               }

               if (type021$style == Type021.Style.Rush || type021$style == Type021.Style.Stardust || type021$style == Type021.Style.PixelBloom) {
                  this.field_95Uf7v
                     .method497(type021$style, f, f1, l, j, k, (var2x, var3, var4x) -> vertexconsumer.vertex(matrix4f, var2x, var3, 0.0F).color(var4x));
               }

               var1.draw();
            }
         } else {
            this.aRRW0 = false;
            this.field_5d1cUMnNo = 0L;
         }
      }
   }

   private void method609() {
      this.field_49xh61uV9.method847();
      this.Y85ZIf2kq.clear();
      this.aRRW0 = false;
      this.e193t7.clear();
      this.field_7xp8dEd4 = null;
      this.field_5d1cUMnNo = 0L;
   }

   @Override
   public void onDisable() {
      this.method609();
   }

   @Override
   public void onTick() {
      this.method609();
   }

   private void method610(PlayerEntity var1) {
      double d0 = var1.getX();
      double d1 = var1.getY();
      double d2 = var1.getZ();
      if (this.lightning.getValue()) {
         LightningEntity lightningentity = new LightningEntity(EntityType.LIGHTNING_BOLT, mc.world);
         lightningentity.updatePosition(d0, d1, d2);
         lightningentity.refreshPositionAfterTeleport(d0, d1, d2);
         mc.world.addEntity(lightningentity);
      }

      if (this.levelUp.getValue()) {
         mc.world
            .playSound(
               mc.player,
               d0,
               d1,
               d2,
               SoundEvents.ENTITY_PLAYER_LEVELUP,
               SoundCategory.PLAYERS,
               100.0F,
               Type020.method479(this.lMinPitch.getFloat(), this.lMaxPitch.getFloat())
            );
      }

      if (this.trident.getValue()) {
         mc.world
            .playSound(
               mc.player,
               d0,
               d1,
               d2,
               SoundEvents.ITEM_TRIDENT_THUNDER,
               SoundCategory.MASTER,
               999.0F,
               Type020.method479(this.tMinPitch.getFloat(), this.tMaxPitch.getFloat())
            );
      }
   }

   private record Blast(Vec3d center, long time) {
   }
}
