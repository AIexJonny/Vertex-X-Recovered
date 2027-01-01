package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.ColorUtil;
import dev.asahikawa.recovered.other.MoveEvent;
import dev.asahikawa.recovered.other.Type002;
import dev.asahikawa.recovered.other.Type010;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type020;
import dev.asahikawa.recovered.other.Type059;
import dev.asahikawa.recovered.other.Type071;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import java.awt.Color;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.opengl.GL11;

public class ScaffoldModule extends ClientModule {
   private static Vec3d field_4cawU;
   public final NumberSetting keepRotate = this.register(new NumberSetting("KeepRotate", 1000.0, 0.0, 3000.0, 10.0));
   private final BooleanSetting tower = this.register(new BooleanSetting("Tower", true));
   private final BooleanSetting packetPlace = this.register(new BooleanSetting("PacketPlace", false));
   private final BooleanSetting safeWalk = this.register(new BooleanSetting("SafeWalk", false));
   private final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", true).method1830());
   private final BooleanSetting yawStep = this.register(new BooleanSetting("YawStep", false, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.rotate.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method1830());
   private final BooleanSetting fallFlying = this.register(new BooleanSetting("FallFlying", true, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.yawStep.Fuhpk() && this.rotate.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting steps = this.register(new NumberSetting("Steps", 0.05, 0.0, 1.0, 0.01, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting onlyLooking = this.register(new BooleanSetting("OnlyLooking", true, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method1830());
   private final NumberSetting fov = this.register(new NumberSetting("Fov", 20.0, 0.0, 360.0, 0.1, () -> {
      boolean flag;
      if (this.onlyLooking.Fuhpk() && this.rotate.Fuhpk() && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting priority = this.register(new NumberSetting("Priority", 10, 0, 100, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting render = this.register(new BooleanSetting("Render", true).method1830());
   public final ColorSetting color = this.register(new ColorSetting("Color", new Color(255, 255, 255, 100), this.render::Fuhpk));
   public final ColorSetting outlineColor = this.register(new ColorSetting("OutlineColor", new Color(255, 255, 255, 100), this.render::Fuhpk));
   public final NumberSetting sliderSpeed = this.register(new NumberSetting("SliderSpeed", 0.2, 0.01, 1.0, 0.01, this.render::Fuhpk));
   private final BooleanSetting eSP = this.register(new BooleanSetting("ESP", true, this.render::Fuhpk));
   private final BooleanSetting fill = this.register(new BooleanSetting("Fill", true, this.render::Fuhpk));
   private final BooleanSetting box = this.register(new BooleanSetting("Box", true, this.render::Fuhpk));
   private final Stopwatch o36Ti7 = new Stopwatch();
   private final Stopwatch IO5ZJ3o9G = new Stopwatch();
   private Vec3d field_93mcN4erQ;
   private BlockPos yKOYovU;

   public ScaffoldModule() {
      super("Scaffold", ClientModule.Category.Movement);
      this.setLocalizedName("自动搭路");
   }

   @EventHandler(priority = -100)
   public void onMove(MoveEvent var1) {
      if (this.safeWalk.getValue()) {
         SafeWalkModule.INSTANCE.onMove(var1);
      }
   }

   @EventHandler
   public void method1478(Type002 var1) {
      if (this.rotate.getValue() && !this.o36Ti7.passedMillis(this.keepRotate.getInt()) && this.field_93mcN4erQ != null) {
         var1.method7(this.field_93mcN4erQ, this.steps.getFloat(), this.priority.getFloat());
      }
   }

   @Override
   public void onEnable() {
      field_4cawU = null;
      this.yKOYovU = null;
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      if (this.render.getValue()) {
         if (this.eSP.getValue()) {
            GL11.glEnable(3042);
            double d0 = 0.01;

            for (double d1 = 0.0; d1 < 0.8; d1 += d0) {
               HoleSnapModule.method1050(
                  var1,
                  ColorUtil.method519(this.color.getValue(), (int)Math.min(this.color.getValue().getAlpha() * 2 / (0.8 / d0), 255.0)),
                  d1,
                  new Vec3d(
                     Type020.method482(mc.player.lastRenderX, mc.player.getX(), mc.getRenderTickCounter().getTickDelta(true)),
                     Type020.method482(mc.player.lastRenderY, mc.player.getY(), mc.getRenderTickCounter().getTickDelta(true)),
                     Type020.method482(mc.player.lastRenderZ, mc.player.getZ(), mc.getRenderTickCounter().getTickDelta(true))
                  ),
                  5
               );
            }

            GL11.glDisable(3042);
         }

         if (this.yKOYovU != null) {
            Vec3d vec3d = this.yKOYovU.toCenterPos();
            field_4cawU = field_4cawU == null
               ? vec3d
               : new Vec3d(
                  Type010.method287(field_4cawU.getX(), vec3d.x, this.sliderSpeed.getValue()),
                  Type010.method287(field_4cawU.getY(), vec3d.y, this.sliderSpeed.getValue()),
                  Type010.method287(field_4cawU.getZ(), vec3d.z, this.sliderSpeed.getValue())
               );
            Type059.method1433(
               var1,
               new Box(field_4cawU.add(0.5, 0.5, 0.5), field_4cawU.add(-0.5, -0.5, -0.5)),
               ColorUtil.method519(this.color.getValue(), this.color.getValue().getAlpha()),
               ColorUtil.method519(this.outlineColor.getValue(), this.outlineColor.getValue().getAlpha()),
               this.box.getValue(),
               this.fill.getValue()
            );
         }
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      int i = Type082.method1730();
      if (i != -1) {
         BlockPos blockpos = mc.player.getBlockPos().down();
         if (Type083.method1745(blockpos, false)) {
            int j = mc.player.getInventory().selectedSlot;
            if (Type083.method1763(blockpos) == null) {
               double d0 = 1000.0;
               BlockPos blockpos1 = null;

               for (Direction direction : Direction.values()) {
                  if (direction != Direction.UP
                     && Type083.method298(blockpos.offset(direction))
                     && (blockpos1 == null || mc.player.squaredDistanceTo(blockpos.offset(direction).toCenterPos()) < d0)) {
                     blockpos1 = blockpos.offset(direction);
                     d0 = mc.player.squaredDistanceTo(blockpos.offset(direction).toCenterPos());
                  }
               }

               if (blockpos1 == null) {
                  return;
               }

               blockpos = blockpos1;
            }

            if (this.rotate.getValue()) {
               Direction direction1 = Type083.method1763(blockpos);
               this.field_93mcN4erQ = blockpos.offset(direction1)
                  .toCenterPos()
                  .add(
                     direction1.getOpposite().getVector().getX() * 0.5,
                     direction1.getOpposite().getVector().getY() * 0.5,
                     direction1.getOpposite().getVector().getZ() * 0.5
                  );
               this.o36Ti7.reset();
               if (!this.method28(this.field_93mcN4erQ)) {
                  return;
               }
            }

            Type082.fre9(i);
            Type083.method1754(blockpos, false, this.packetPlace.getValue());
            Type082.fre9(j);
            if (this.rotate.getValue()) {
               Frog.ROTATION.method1559();
            }

            this.yKOYovU = blockpos;
            if (this.tower.getValue() && mc.options.jumpKey.isPressed() && !Type071.method1546()) {
               Type071.method1555(0.42);
               Type071.method1553(0.0);
               Type071.method1556(0.0);
               if (this.IO5ZJ3o9G.passedMillis(1500L)) {
                  Type071.method1555(-0.28);
                  this.IO5ZJ3o9G.reset();
               }
            } else {
               this.IO5ZJ3o9G.reset();
            }
         }
      }
   }

   private boolean method27() {
      if (this.fallFlying.getValue() || !mc.player.isFallFlying() && (!ElytraFlyModule.INSTANCE.isEnabled() || !ElytraFlyModule.INSTANCE.method1518())) {
         boolean flag;
         if (this.yawStep.getValue() && !VelocityModule.INSTANCE.c1gbd7Qj()) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      } else {
         return false;
      }
   }

   private boolean method28(Vec3d var1) {
      if (!this.method27()) {
         Frog.ROTATION.method1560(var1);
         return true;
      }

      if (Frog.ROTATION.method1565(var1, this.fov.getFloat())) {
         return true;
      }

      boolean flag;
      if (!this.onlyLooking.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }
}
