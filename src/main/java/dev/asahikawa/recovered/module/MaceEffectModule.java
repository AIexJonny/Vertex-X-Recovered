package dev.asahikawa.recovered.module;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.asm.accessors.IPlayerInteractEntityC2SPacket;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.other.AttackEntityEvent;
import dev.asahikawa.recovered.other.AttackEvent;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public class MaceEffectModule extends ClientModule {
   public static MaceEffectModule INSTANCE;
   private final ColorSetting color = this.register(new ColorSetting("Color", new Color(255, 0, 255, 200)));
   private final NumberSetting radius = this.register(new NumberSetting("Radius", 3.0, 1.0, 10.0, 0.1));
   private final NumberSetting interval = this.register(new NumberSetting("Interval", 5.0, 1.0, 20.0, 1.0).suffix("/s"));
   private final NumberSetting duration = this.register(new NumberSetting("Duration", 500.0, 100.0, 2000.0, 50.0).suffix("ms"));
   private final NumberSetting lineWidth = this.register(new NumberSetting("LineWidth", 0.5, 0.1, 10.0, 0.1));
   private final NumberSetting segments = this.register(new NumberSetting("Segments", 64.0, 3.0, 64.0, 1.0));
   private final NumberSetting pixelSize = this.register(new NumberSetting("PixelSize", 0.0625, 0.0, 1.0, 0.01));
   private final List<MaceEffectModule.CircleEffect> PeeWhmRA = new ArrayList<>();
   private long oE2n5Fnfx = 0L;

   public MaceEffectModule() {
      super("MaceEffect", ClientModule.Category.Render);
      this.setLocalizedName("重锤效果");
      INSTANCE = this;
   }

   @EventHandler
   public void onAttack(AttackEvent var1) {
      if (!isClientUnavailable()) {
         if (var1.method181()) {
            if (mc.player.getMainHandStack().getItem() == Items.MACE) {
               HitResult hitresult = mc.crosshairTarget;
               if (hitresult != null && hitresult.getType() == Type.ENTITY) {
                  EntityHitResult entityhitresult = (EntityHitResult)hitresult;
                  if (entityhitresult.getEntity() instanceof PlayerEntity) {
                     PlayerEntity playerentity = (PlayerEntity)entityhitresult.getEntity();
                     this.lTCAr(playerentity);
                  }
               }
            }
         }
      }
   }

   @EventHandler
   public void onAttackEntity(AttackEntityEvent var1) {
      if (!isClientUnavailable()) {
         if (var1.method1282() == mc.player) {
            if (mc.player.getMainHandStack().getItem() == Items.MACE) {
               if (var1.method1283() instanceof PlayerEntity) {
                  PlayerEntity playerentity = (PlayerEntity)var1.method1283();
                  this.lTCAr(playerentity);
               }
            }
         }
      }
   }

   @EventHandler
   public void onPacketEventSend(PacketEvent.Send var1) {
      if (!isClientUnavailable()) {
         if (var1.getPacket() instanceof PlayerInteractEntityC2SPacket) {
            int i = ((IPlayerInteractEntityC2SPacket)var1.getPacket()).getEntityId();
            if (i > 0) {
               if (mc.player.getMainHandStack().getItem() == Items.MACE) {
                  Entity entity = mc.world.getEntityById(i);
                  if (entity instanceof PlayerEntity) {
                     this.lTCAr((PlayerEntity)entity);
                  }
               }
            }
         }
      }
   }

   private void lTCAr(PlayerEntity var1) {
      if (var1 != mc.player) {
         long i = System.currentTimeMillis();
         long j = (long)(1000.0 / this.interval.getValue());
         if (i - this.oE2n5Fnfx >= j) {
            this.oE2n5Fnfx = i;
            Vec3d vec3d = var1.getPos();
            this.PeeWhmRA.add(new MaceEffectModule.CircleEffect(vec3d.x, vec3d.y, vec3d.z, i));
         }
      }
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      if (!this.PeeWhmRA.isEmpty()) {
         double d0 = mc.gameRenderer.getCamera().getPos().x;
         double d1 = mc.gameRenderer.getCamera().getPos().y;
         double d2 = mc.gameRenderer.getCamera().getPos().z;
         ArrayList arraylist = new ArrayList();
         long i = System.currentTimeMillis();

         for (MaceEffectModule.CircleEffect maceeffectmodule$circleeffect : this.PeeWhmRA) {
            if (i - maceeffectmodule$circleeffect.F4S9URXD9 >= this.duration.getValue()) {
               arraylist.add(maceeffectmodule$circleeffect);
            }
         }

         this.PeeWhmRA.removeAll(arraylist);
         if (!this.PeeWhmRA.isEmpty()) {
            RenderSystem.enableBlend();
            RenderSystem.disableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.setShader(GameRenderer::getPositionColorProgram);
            Matrix4f matrix4f = var1.peek().getPositionMatrix();
            BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);
            float f = this.color.getValue().getRed() / 255.0F;
            float f1 = this.color.getValue().getGreen() / 255.0F;
            float f2 = this.color.getValue().getBlue() / 255.0F;
            float f3 = this.color.getValue().getAlpha() / 255.0F;
            int j = (int)this.segments.getValue();
            double d3 = this.lineWidth.getValue() / 2.0;
            double d4 = this.pixelSize.getValue();

            for (MaceEffectModule.CircleEffect maceeffectmodule$circleeffect1 : this.PeeWhmRA) {
               long k = i - maceeffectmodule$circleeffect1.F4S9URXD9;
               double d5 = this.duration.getValue();
               double d6 = Math.min(1.0, k / d5);
               double d7 = this.radius.getValue() * d6;
               double d8 = d7 + d3;
               double d9 = Math.max(0.0, d7 - d3);
               double d10 = 1.0;
               double d11 = 0.2;
               if (d6 < d11) {
                  d10 = d6 / d11;
               } else if (d6 > 1.0 - d11) {
                  d10 = (1.0 - d6) / d11;
               }

               double d12 = maceeffectmodule$circleeffect1.b6wI - d0;
               double d13 = maceeffectmodule$circleeffect1.M6UQz - d1;
               double d14 = maceeffectmodule$circleeffect1.ALq5sLw - d2;

               for (int l = 0; l <= j; l++) {
                  double d15 = l * 2 * Math.PI / j;
                  double d16 = Math.cos(d15);
                  double d17 = Math.sin(d15);
                  float f4 = (float)(f3 * d10);
                  float f5 = (float)(d12 + d16 * d8);
                  float f6 = (float)(d14 + d17 * d8);
                  float f7 = (float)(d12 + d16 * d9);
                  float f8 = (float)(d14 + d17 * d9);
                  if (d4 > 0.0) {
                     f5 = (float)(Math.round(f5 / d4) * d4);
                     f6 = (float)(Math.round(f6 / d4) * d4);
                     f7 = (float)(Math.round(f7 / d4) * d4);
                     f8 = (float)(Math.round(f8 / d4) * d4);
                  }

                  bufferbuilder.vertex(matrix4f, f5, (float)d13, f6).color(f, f1, f2, f4);
                  bufferbuilder.vertex(matrix4f, f7, (float)d13, f8).color(f, f1, f2, f4);
               }
            }

            BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.disableBlend();
         }
      }
   }

   @Override
   public void onDisable() {
      this.PeeWhmRA.clear();
      this.oE2n5Fnfx = 0L;
   }

   private static class CircleEffect {
      final double b6wI;
      final double M6UQz;
      final double ALq5sLw;
      final long F4S9URXD9;

      CircleEffect(double var1, double var3, double var5, long var7) {
         this.b6wI = var1;
         this.M6UQz = var3;
         this.ALq5sLw = var5;
         this.F4S9URXD9 = var7;
      }
   }
}
