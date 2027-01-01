package dev.asahikawa.recovered.module;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.Type052;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.Camera;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.Arm;
import org.joml.Matrix4fc;

public class MotionBlurModule extends ClientModule {
   public static MotionBlurModule INSTANCE;
   public final NumberSetting amount = this.register(new NumberSetting("Amount", 50.0, 0.0, 99.0, 1.0).suffix("%"));
   public final BooleanSetting performance = this.register(new BooleanSetting("Performance", false));
   public final BooleanSetting hands = this.register(new BooleanSetting("Hands", false));
   public final NumberSetting handAmount = this.register(new NumberSetting("HandAmount", 50, 0, 99, this.hands::getValue).suffix("%"));
   private final Type052 P0BFXD7x = new Type052();
   private ClientWorld field_84enCWg3;
   private Perspective field_6fY76RAFd;

   public MotionBlurModule() {
      super("MotionBlur", "Adds motion blur to the world and optionally first-person hands.", ClientModule.Category.Render);
      this.setLocalizedName("动态模糊");
      INSTANCE = this;
   }

   @Override
   public void onEnable() {
      this.P0BFXD7x.method1248();
   }

   @Override
   public void onDisable() {
      this.field_84enCWg3 = null;
      this.P0BFXD7x.method528();
   }

   @Override
   public void onTick() {
      this.field_84enCWg3 = null;
      this.P0BFXD7x.method1248();
   }

   public void method1466(Camera var1, Matrix4fc var2, Matrix4fc var3) {
      Perspective perspective = mc.options.getPerspective();
      if (this.field_84enCWg3 != mc.world || this.field_6fY76RAFd != perspective) {
         this.P0BFXD7x.method1248();
         this.field_84enCWg3 = mc.world;
         this.field_6fY76RAFd = perspective;
      }

      this.P0BFXD7x.lTCAr(this.performance.getValue());
      this.P0BFXD7x.method1256(mc.getFramebuffer(), var1.getPos(), var2, var3, this.amount.getFloat() / 100.0F, System.nanoTime());
   }

   public void method1467() {
      if (this.isEnabled()
         && this.hands.getValue()
         && this.handAmount.getValue() > 0.0
         && !mc.options.hudHidden
         && mc.options.getPerspective().isFirstPerson()
         && mc.player != null
         && !mc.player.isSpectator()
         && !mc.player.isSleeping()) {
         this.P0BFXD7x.method1251(mc.getFramebuffer());
      } else {
         this.P0BFXD7x.method1249();
      }
   }

   public void method1468(Arm var1, Matrix4fc var2, Object var3) {
      if (this.P0BFXD7x.method1250()) {
         Type052 type0522;
         boolean flag;
         if (var1 == Arm.LEFT) {
            Type052 type052 = this.P0BFXD7x;
            flag = true;
            type0522 = type052;
         } else {
            Type052 type0521 = this.P0BFXD7x;
            flag = false;
            type0522 = type0521;
         }

         type0522.method1252(flag, RenderSystem.getProjectionMatrix(), RenderSystem.getModelViewMatrix(), var2, var3);
      }
   }

   public void method1469() {
      if (this.P0BFXD7x.method1250()) {
         this.P0BFXD7x.method1253(mc.getFramebuffer(), this.handAmount.getFloat() / 100.0F, System.nanoTime());
      }
   }
}
