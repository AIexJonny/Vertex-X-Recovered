package dev.asahikawa.recovered.module;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.other.ColorUtil;
import dev.asahikawa.recovered.other.KeyboardInputEvent;
import dev.asahikawa.recovered.other.MoveEvent;
import dev.asahikawa.recovered.other.RenderTickEvent;
import dev.asahikawa.recovered.other.Type002;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type071;
import java.awt.Color;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

public class HoleSnapModule extends ClientModule {
   public static HoleSnapModule INSTANCE;
   public final BooleanSetting anyHole = this.register(new BooleanSetting("AnyHole", true));
   public final NumberSetting timer = this.register(new NumberSetting("Timer", 1.0, 0.1, 8.0, 0.1));
   public final BooleanSetting up = this.register(new BooleanSetting("Up", true));
   public final BooleanSetting grim = this.register(new BooleanSetting("Grim", false));
   public final ColorSetting color = this.register(new ColorSetting("Color", new Color(255, 255, 255, 100)));
   public final NumberSetting circleSize = this.register(new NumberSetting("CircleSize", 1.0, 0.1F, 2.5));
   public final BooleanSetting fade = this.register(new BooleanSetting("Fade", true));
   public final NumberSetting segments = this.register(new NumberSetting("Segments", 180, 0, 360));
   private final NumberSetting range = this.register(new NumberSetting("Range", 5, 1, 50));
   private final NumberSetting timeOut = this.register(new NumberSetting("TimeOut", 40, 0, 100));
   private final NumberSetting steps = this.register(new NumberSetting("Steps", 0.8, 0.0, 1.0, 0.01, this.grim::getValue));
   private final NumberSetting priority = this.register(new NumberSetting("Priority", 10, 0, 100, this.grim::getValue));
   boolean f287c2 = false;
   boolean xnA1y1T = false;
   Vec3d s2sOl2;
   private BlockPos tAiA;
   private int UOnD;
   private int field_09nkD;

   public HoleSnapModule() {
      super("HoleSnap", "HoleSnap", ClientModule.Category.Movement);
      this.setLocalizedName("拉坑");
      INSTANCE = this;
   }

   public static Vec2f method909(Vec3d var0, Vec3d var1) {
      Vec3d vec3d = var1.subtract(var0);
      return method910(vec3d);
   }

   public static void method1050(MatrixStack var0, Color var1, double var2, Vec3d var4, int var5) {
      Vec3d vec3d = mc.getBlockEntityRenderDispatcher().camera.getPos();
      RenderSystem.disableDepthTest();
      Matrix4f matrix4f = var0.peek().getPositionMatrix();
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);
      float f = var1.getAlpha() / 255.0F;
      float f1 = var1.getRed() / 255.0F;
      float f2 = var1.getGreen() / 255.0F;
      float f3 = var1.getBlue() / 255.0F;
      BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.TRIANGLE_FAN, VertexFormats.POSITION_COLOR);
      double d0 = 0.0;

      while (d0 < 360.0) {
         double d1 = Math.sin(Math.toRadians(d0)) * var2;
         double d2 = Math.cos(Math.toRadians(d0)) * var2;
         Vec3d vec3d1 = new Vec3d(var4.x + d1, var4.y, var4.z + d2).add(-vec3d.x, -vec3d.y, -vec3d.z);
         bufferbuilder.vertex(matrix4f, (float)vec3d1.x, (float)vec3d1.y, (float)vec3d1.z).color(f1, f2, f3, f);
         d0 += 360.0 / var5;
      }

      BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
      RenderSystem.enableDepthTest();
   }

   private static Vec2f method910(Vec3d var0) {
      double d0 = var0.x;
      double d1 = var0.z;
      double d2 = Math.hypot(d0, d1);
      d1 = var0.z;
      double d3 = var0.x;
      double d4 = method911(Math.toDegrees(Math.atan2(d1, d3)) - 90.0);
      double d5 = method911(Math.toDegrees(-Math.atan2(var0.y, d2)));
      return new Vec2f((float)d4, (float)d5);
   }

   private static double method911(double var0) {
      double d0 = var0;
      d0 %= 360.0;
      if (d0 >= 180.0) {
         d0 -= 360.0;
      }

      if (d0 < -180.0) {
         d0 += 360.0;
      }

      return d0;
   }

   @EventHandler(priority = -99)
   public void onRenderTick(RenderTickEvent var1) {
      if (this.xnA1y1T) {
         var1.fre9(this.timer.getFloat());
      }
   }

   @Override
   public void onEnable() {
      this.xnA1y1T = false;
      if (isClientUnavailable()) {
         this.disable();
      } else {
         this.f287c2 = false;
         this.tAiA = Frog.HOLE.method1529((float)this.range.getValue(), true, this.anyHole.getValue(), this.up.getValue());
      }
   }

   @Override
   public void onDisable() {
      this.tAiA = null;
      this.UOnD = 0;
      this.field_09nkD = 0;
      if (!isClientUnavailable()) {
         if (this.f287c2 && !this.grim.getValue()) {
            Type071.method1553(0.0);
            Type071.method1556(0.0);
         }
      }
   }

   @EventHandler
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      if (var1.getPacket() instanceof PlayerPositionLookS2CPacket) {
         this.disable();
      }
   }

   @EventHandler(priority = -999)
   public void onKeyboardInput(KeyboardInputEvent var1) {
      if (this.grim.getValue()) {
         if (!AntiCheatModule.INSTANCE.method1496()) {
            this.sendMessage("§4HoleSnap require MovementSync.");
            this.disable();
         } else if (!mc.player.isRiding() && !FreecamModule.INSTANCE.isEnabled()) {
            mc.player.input.movementSideways = 0.0F;
            mc.player.input.movementForward = 1.0F;
         }
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      this.tAiA = Frog.HOLE.method1529((float)this.range.getValue(), true, this.anyHole.getValue(), this.up.getValue());
      if (this.tAiA == null) {
         this.disable();
      } else {
         this.field_09nkD++;
         if (this.field_09nkD > this.timeOut.getValue() - 1.0) {
            this.disable();
         } else {
            this.xnA1y1T = true;
            if (this.grim.getValue()) {
               if (!mc.player.isAlive() || mc.player.isFallFlying()) {
                  this.disable();
               } else if (this.UOnD > 8) {
                  this.disable();
               } else if (this.tAiA == null) {
                  this.disable();
               } else {
                  Vec3d vec3d = mc.player.getPos();
                  this.s2sOl2 = new Vec3d(this.tAiA.getX() + 0.5, mc.player.getY(), this.tAiA.getZ() + 0.5);
                  Direction direction;
                  if (Frog.HOLE.method1530(this.tAiA) && (direction = Frog.HOLE.method1531(this.tAiA)) != null) {
                     this.s2sOl2 = this.s2sOl2
                        .add(new Vec3d(direction.getVector().getX() * 0.5, direction.getVector().getY() * 0.5, direction.getVector().getZ() * 0.5));
                  }

                  this.xnA1y1T = true;
                  this.f287c2 = true;
                  float f = method909(vec3d, this.s2sOl2).x;
                  float f1 = f / 180.0F * (float) Math.PI;
                  double d0 = vec3d.distanceTo(this.s2sOl2);
                  double d1 = Math.min(0.2873, d0);
                  double d2 = -((float)Math.sin(f1)) * d1;
                  double d3 = (float)Math.cos(f1) * d1;
                  if (Math.abs(d2) < 0.25 && Math.abs(d3) < 0.25 && vec3d.y <= this.tAiA.getY() + 0.8) {
                     this.disable();
                  } else {
                     HoleSnapModule holesnapmodule2;
                     int i;
                     if (mc.player.horizontalCollision) {
                        HoleSnapModule holesnapmodule = this;
                        i = ++this.UOnD;
                        holesnapmodule2 = holesnapmodule;
                     } else {
                        HoleSnapModule holesnapmodule1 = this;
                        i = 0;
                        holesnapmodule2 = holesnapmodule1;
                     }

                     holesnapmodule2.UOnD = i;
                  }
               }
            }
         }
      }
   }

   @EventHandler
   public void method22(Type002 var1) {
      if (this.grim.getValue() && this.tAiA != null) {
         this.s2sOl2 = new Vec3d(this.tAiA.getX() + 0.5, mc.player.getY(), this.tAiA.getZ() + 0.5);
         Direction direction;
         if (Frog.HOLE.method1530(this.tAiA) && (direction = Frog.HOLE.method1531(this.tAiA)) != null) {
            this.s2sOl2 = this.s2sOl2
               .add(new Vec3d(direction.getVector().getX() * 0.5, direction.getVector().getY() * 0.5, direction.getVector().getZ() * 0.5));
         }

         var1.method7(this.s2sOl2, this.steps.getFloat(), this.priority.getFloat());
      }
   }

   @EventHandler
   public void onMove(MoveEvent var1) {
      if (!this.grim.getValue()) {
         if (!mc.player.isAlive() || mc.player.isFallFlying()) {
            this.disable();
         } else if (this.UOnD > 8) {
            this.disable();
         } else if (this.tAiA == null) {
            this.disable();
         } else {
            Vec3d vec3d = mc.player.getPos();
            this.s2sOl2 = new Vec3d(this.tAiA.getX() + 0.5, mc.player.getY(), this.tAiA.getZ() + 0.5);
            Direction direction;
            if (Frog.HOLE.method1530(this.tAiA) && (direction = Frog.HOLE.method1531(this.tAiA)) != null) {
               this.s2sOl2 = this.s2sOl2
                  .add(new Vec3d(direction.getVector().getX() * 0.5, direction.getVector().getY() * 0.5, direction.getVector().getZ() * 0.5));
            }

            this.xnA1y1T = true;
            this.f287c2 = true;
            float f = method909(vec3d, this.s2sOl2).x;
            float f1 = f / 180.0F * (float) Math.PI;
            double d0 = vec3d.distanceTo(this.s2sOl2);
            double d1 = Math.min(0.2873, d0);
            double d2 = -((float)Math.sin(f1)) * d1;
            double d3 = (float)Math.cos(f1) * d1;
            var1.method412(d2);
            var1.method414(d3);
            if (Math.abs(d2) < 0.1 && Math.abs(d3) < 0.1 && vec3d.y <= this.tAiA.getY() + 0.5) {
               this.disable();
            }

            HoleSnapModule holesnapmodule2;
            int i;
            if (mc.player.horizontalCollision) {
               HoleSnapModule holesnapmodule = this;
               i = ++this.UOnD;
               holesnapmodule2 = holesnapmodule;
            } else {
               HoleSnapModule holesnapmodule1 = this;
               i = 0;
               holesnapmodule2 = holesnapmodule1;
            }

            holesnapmodule2.UOnD = i;
         }
      }
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      if (this.s2sOl2 != null && this.tAiA != null) {
         GL11.glEnable(3042);
         Color colorx = this.color.getValue();
         Vec3d vec3d = new Vec3d(this.s2sOl2.x, this.tAiA.getY(), this.s2sOl2.getZ());
         if (this.fade.getValue()) {
            double d0 = 0.01;

            for (double d1 = 0.0; d1 < this.circleSize.getValue(); d1 += d0) {
               method1050(
                  var1,
                  ColorUtil.method519(colorx, (int)Math.min(colorx.getAlpha() * 2 / (this.circleSize.getValue() / d0), 255.0)),
                  d1,
                  vec3d,
                  this.segments.getInt()
               );
            }
         } else {
            method1050(var1, colorx, this.circleSize.getValue(), vec3d, this.segments.getInt());
         }

         GL11.glDisable(3042);
      }
   }
}
