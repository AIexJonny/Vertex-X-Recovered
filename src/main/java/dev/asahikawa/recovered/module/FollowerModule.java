package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.Animation;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.Easing;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.ColorUtil;
import dev.asahikawa.recovered.other.Type020;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type053;
import dev.asahikawa.recovered.other.Type059;
import dev.asahikawa.recovered.other.Type077;
import java.awt.Color;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class FollowerModule extends ClientModule {
   public static FollowerModule INSTANCE;
   private Entity field_4v15o0TG2;
   private final EnumSetting<FollowerModule.Mode> mode = this.register(new EnumSetting<>("Mode", FollowerModule.Mode.LowestDistance));
   private final NumberSetting range = this.register(new NumberSetting("Range", 50.0, 5.0, 100.0));
   private final BooleanSetting onlyElytraFly = this.register(new BooleanSetting("OnlyElytraFly", true));
   private final EnumSetting<FollowerModule.TargetESP> renderMode = this.register(new EnumSetting<>("RenderMode", FollowerModule.TargetESP.Fill));
   private final NumberSetting animationTime = this.register(new NumberSetting("AnimationTime", 200.0, 0.0, 2000.0, 1.0));
   private final EnumSetting<Easing> ease = this.register(new EnumSetting<>("Ease", Easing.CubicInOut));
   private final ColorSetting color = this.register(new ColorSetting("Color", new Color(160, 0, 225, 50)));
   private final ColorSetting outlineColor = this.register(new ColorSetting("OutlineColor", new Color(255, 255, 255, 100)));
   private final ColorSetting hitColor = this.register(new ColorSetting("HitColor", new Color(255, 255, 255, 150)));
   private final ColorSetting hitOutlineColor = this.register(new ColorSetting("HitOutlineColor", new Color(255, 255, 255, 150)));
   private final Animation t44l = new Animation();
   private final BooleanSetting render = this.register(new BooleanSetting("Render", true));
   private final NumberSetting rotationSpeed = this.register(new NumberSetting("RotationSpeed", 180.0, 10.0, 360.0));
   private final NumberSetting priority = this.register(new NumberSetting("Priority", 5.0, 0.0, 10.0));

   public FollowerModule() {
      super("Follower", ClientModule.Category.Combat);
      this.setLocalizedName("自动追踪");
      INSTANCE = this;
   }

   @Override
   public String getInfo() {
      String s;
      if (this.field_4v15o0TG2 == null) {
         s = null;
      } else {
         s = this.field_4v15o0TG2.getName().getString();
      }

      return s;
   }

   @Override
   public void onDisable() {
      this.field_4v15o0TG2 = null;
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!var1.method180()) {
         if (!isClientUnavailable()) {
            if (this.onlyElytraFly.getValue() && !ElytraFlyModule.INSTANCE.isEnabled()) {
               this.field_4v15o0TG2 = null;
               return;
            }

            this.field_4v15o0TG2 = this.method410();
         }
      }
   }

   @EventHandler
   public void method359(Type053 var1) {
      if (!isClientUnavailable() && this.field_4v15o0TG2 != null && (!this.onlyElytraFly.getValue() || ElytraFlyModule.INSTANCE.isEnabled())) {
         Vec3d vec3d = this.method854(this.field_4v15o0TG2);
         float[] afloat = this.method855(vec3d);
         var1.method398(afloat[0]);
         var1.method399(afloat[1]);
      }
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      if (this.field_4v15o0TG2 != null && this.render.getValue()) {
         float f = mc.getRenderTickCounter().getTickDelta(true);
         this.method853(var1, f, this.field_4v15o0TG2);
      }
   }

   private void method853(MatrixStack var1, float var2, Entity var3) {
      Box box = var3.getBoundingBox();
      Vec3d vec3d = new Vec3d(
         Type020.method482(var3.prevX, var3.getX(), var2), Type020.method482(var3.prevY, var3.getY(), var2), Type020.method482(var3.prevZ, var3.getZ(), var2)
      );
      Box box1 = box.offset(vec3d.subtract(var3.getPos()));
      box1 = box1.expand(0.0, 0.1, 0.0);
      switch ((FollowerModule.TargetESP)this.renderMode.getValue()) {
         case Fill:
            Type059.method1433(
               var1,
               box1,
               ColorUtil.method514(
                  this.color.getValue(), this.hitColor.getValue(), this.t44l.method1843(0.0, this.animationTime.getInt(), this.ease.getValue())
               ),
               ColorUtil.method514(
                  this.outlineColor.getValue(), this.hitOutlineColor.getValue(), this.t44l.method1843(0.0, this.animationTime.getInt(), this.ease.getValue())
               ),
               false,
               true
            );
            break;
         case Box:
            Type059.method1433(
               var1,
               box1,
               ColorUtil.method514(
                  this.color.getValue(), this.hitColor.getValue(), this.t44l.method1843(0.0, this.animationTime.getInt(), this.ease.getValue())
               ),
               ColorUtil.method514(
                  this.outlineColor.getValue(), this.hitOutlineColor.getValue(), this.t44l.method1843(0.0, this.animationTime.getInt(), this.ease.getValue())
               ),
               true,
               true
            );
            break;
         case Jello:
            Type077.method1638(var1, var3, this.color.getValue());
            break;
         case ThunderHack:
            Type059.method1440(var1, this.field_4v15o0TG2, this.color.getValue());
      }
   }

   private Entity method410() {
      Entity entity = null;

      for (Entity entity1 : Frog.THREAD.method229()) {
         if (this.method344(entity1)) {
            if (entity == null) {
               entity = entity1;
            } else {
               double d0 = mc.player.getEyePos().distanceTo(entity1.getPos());
               float f = Type046.method941(entity1);
               switch ((FollowerModule.Mode)this.mode.getValue()) {
                  case LowestDistance:
                     double d1 = mc.player.getEyePos().distanceTo(entity.getPos());
                     if (d0 < d1) {
                        entity = entity1;
                     }
                     break;
                  case LowestHealth:
                     float f1 = Type046.method941(entity);
                     if (f < f1) {
                        entity = entity1;
                     } else if (f == f1) {
                        double d2 = mc.player.getEyePos().distanceTo(entity.getPos());
                        if (d0 < d2) {
                           entity = entity1;
                        }
                     }
               }
            }
         }
      }

      return entity;
   }

   private boolean method344(Entity var1) {
      if (!(var1 instanceof PlayerEntity playerentity)) {
         return false;
      } else {
         if (playerentity == mc.player) {
            return false;
         }

         if (Frog.FRIEND.method1585(playerentity)) {
            return false;
         }

         if (!var1.isAlive()) {
            return false;
         }

         double d0 = mc.player.getEyePos().distanceTo(var1.getPos());
         boolean flag;
         if (!(d0 > this.range.getValue())) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      }
   }

   private Vec3d method854(Entity var1) {
      Vec3d vec3d = mc.player.getEyePos();
      Box box = var1.getBoundingBox();
      double d0 = (box.minX + box.maxX) / 2.0;
      double d1 = (box.minZ + box.maxZ) / 2.0;
      double d2 = mc.player.getEyeHeight(mc.player.getPose());
      double d3 = d2 * 0.5;
      if (var1 instanceof PlayerEntity) {
         d3 = var1.getHeight() * 0.5;
      }

      double d4 = box.minY + d3;
      double d5 = Math.max(box.minX, Math.min(vec3d.x, box.maxX));
      double d6 = Math.max(box.minZ, Math.min(vec3d.z, box.maxZ));
      return new Vec3d(d5, d4, d6);
   }

   private float[] method855(Vec3d var1) {
      Vec3d vec3d = mc.player.getEyePos();
      double d0 = var1.x - vec3d.x;
      double d1 = var1.y - vec3d.y;
      double d2 = var1.z - vec3d.z;
      double d3 = Math.sqrt(d0 * d0 + d2 * d2);
      float f = (float)Math.toDegrees(Math.atan2(d2, d0)) - 90.0F;
      float f1 = (float)(-Math.toDegrees(Math.atan2(d1, d3)));
      return new float[]{f, f1};
   }

   public enum Mode {
      LowestDistance,
      LowestHealth;
   }

   public enum TargetESP {
      Fill,
      Box,
      Jello,
      ThunderHack;
   }
}
