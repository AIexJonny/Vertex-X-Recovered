package dev.asahikawa.recovered.module;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.Type020;
import dev.asahikawa.recovered.other.Type072;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.font.TextRenderer.TextLayerType;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.entity.passive.DonkeyEntity;
import net.minecraft.entity.passive.HorseEntity;
import net.minecraft.entity.passive.MuleEntity;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.opengl.GL11;

public class DonkeyTageModule extends ClientModule {
   public static DonkeyTageModule INSTANCE;
   public final BooleanSetting horses = this.register(new BooleanSetting("Horses", false));
   public final BooleanSetting mules = this.register(new BooleanSetting("Mules", false));
   private final DecimalFormat field_471Q93Ga1 = new DecimalFormat("0.0");
   private final Map<Integer, Float> field_3KjYq = new HashMap<>();
   private boolean SsOcI7LPd = false;
   private static final byte Nbc9977 = 18;

   public DonkeyTageModule() {
      super("DonkeyTage", "Displays breeding cooldown timer above tamed donkeys", ClientModule.Category.Misc);
      this.setLocalizedName("驴子计时");
      INSTANCE = this;
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.field_3KjYq.clear();
      this.SsOcI7LPd = false;
   }

   @EventHandler
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      if (!isClientUnavailable()) {
         if (var1.getPacket() instanceof EntityStatusS2CPacket entitystatuss2cpacket) {
            if (entitystatuss2cpacket.getStatus() == 18) {
               Entity entity = entitystatuss2cpacket.getEntity(mc.world);
               if (entity != null) {
                  if (this.method344(entity)) {
                     this.field_3KjYq.put(entity.getId(), 300.0F);
                  }
               }
            }
         }
      }
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!isClientUnavailable()) {
         this.SsOcI7LPd = false;

         for (Entity entity : Frog.THREAD.method229()) {
            if (this.method344(entity)) {
               this.SsOcI7LPd = true;
               break;
            }
         }

         if (this.SsOcI7LPd) {
            for (Entry entry : this.field_3KjYq.entrySet()) {
               if ((Float)entry.getValue() > 0.0F) {
                  entry.setValue(Math.max(0.0F, (Float)entry.getValue() - 0.05F));
               }
            }
         }

         Iterator iterator = this.field_3KjYq.keySet().iterator();

         while (iterator.hasNext()) {
            if (mc.world.getEntityById((Integer)iterator.next()) == null) {
               iterator.remove();
            }
         }
      }
   }

   @EventHandler
   public void method77(Type072 var1) {
      if (!isClientUnavailable()) {
         if (mc.gameRenderer != null && mc.getCameraEntity() != null) {
            if (this.SsOcI7LPd) {
               Camera camera = mc.gameRenderer.getCamera();
               RenderSystem.enableBlend();
               GL11.glDepthFunc(519);
               MatrixStack matrixstack = new MatrixStack();

               for (Entity entity : Frog.THREAD.method229()) {
                  if (this.method344(entity)) {
                     int i = entity.getId();
                     Float f = this.field_3KjYq.get(i);
                     float f3;
                     if (f != null) {
                        f3 = f;
                     } else {
                        f3 = 0.0F;
                     }

                     float f1 = f3;
                     String s;
                     int j;
                     if (f1 > 0.0F) {
                        String s1 = this.field_471Q93Ga1.format(f1);
                        s = s1 + "s";
                        j = new Color(255, 200, 0).getRGB();
                     } else {
                        s = "Ready";
                        j = new Color(0, 255, 0).getRGB();
                     }

                     Vec3d vec3d = Type020.method487(entity, var1.field_2bqP);
                     double d0 = vec3d.getX();
                     double d1 = vec3d.getY() + entity.getHeight() + 0.5;
                     double d2 = vec3d.getZ();
                     Vec3d vec3d1 = camera.getPos();
                     matrixstack.push();
                     matrixstack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(camera.getPitch()));
                     matrixstack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(camera.getYaw() + 180.0F));
                     matrixstack.translate(d0 - vec3d1.x, d1 - vec3d1.y, d2 - vec3d1.z);
                     matrixstack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-camera.getYaw()));
                     matrixstack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(camera.getPitch()));
                     matrixstack.scale(-0.025F, -0.025F, -1.0F);
                     float f2 = mc.textRenderer.getWidth(s);
                     Immediate immediate = mc.getBufferBuilders().getEntityVertexConsumers();
                     mc.textRenderer
                        .draw(s, -f2 / 2.0F, 0.0F, j, true, matrixstack.peek().getPositionMatrix(), immediate, TextLayerType.SEE_THROUGH, 0, 15728880);
                     immediate.draw();
                     mc.textRenderer
                        .draw(s, -f2 / 2.0F, 0.0F, j, false, matrixstack.peek().getPositionMatrix(), immediate, TextLayerType.SEE_THROUGH, 0, 15728880);
                     immediate.draw();
                     matrixstack.pop();
                  }
               }

               GL11.glDepthFunc(515);
               RenderSystem.disableBlend();
            }
         }
      }
   }

   private boolean method344(Entity var1) {
      if (var1 instanceof AbstractHorseEntity abstracthorseentity) {
         if (!abstracthorseentity.isTame() || abstracthorseentity.isBaby()) {
            return false;
         } else if (var1 instanceof DonkeyEntity) {
            return true;
         } else {
            return this.horses.getValue() && var1 instanceof HorseEntity ? true : this.mules.getValue() && var1 instanceof MuleEntity;
         }
      } else {
         return false;
      }
   }

   @Override
   public void onDisable() {
      this.field_3KjYq.clear();
      this.SsOcI7LPd = false;
   }
}
