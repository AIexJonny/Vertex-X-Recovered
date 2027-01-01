package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.other.Type059;
import dev.asahikawa.recovered.other.Type083;
import java.awt.Color;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.EnderChestBlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;

public class TracersModule extends ClientModule {
   private final ColorSetting item = this.register(new ColorSetting("Item", new Color(255, 255, 255, 100)).method207(true));
   private final ColorSetting player = this.register(new ColorSetting("Player", new Color(255, 255, 255, 100)).method207(true));
   private final ColorSetting chest = this.register(new ColorSetting("Chest", new Color(255, 255, 255, 100)).method207(false));
   private final ColorSetting enderChest = this.register(new ColorSetting("EnderChest", new Color(255, 100, 255, 100)).method207(false));
   private final ColorSetting shulkerBox = this.register(new ColorSetting("ShulkerBox", new Color(15, 255, 255, 100)).method207(false));

   public TracersModule() {
      super("Tracers", ClientModule.Category.Render);
      this.setLocalizedName("追踪者");
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      mc.options.getBobView().setValue(false);
      if (this.item.g55D5fC || this.player.g55D5fC) {
         for (Entity entity : Frog.THREAD.method229()) {
            if (entity instanceof ItemEntity && this.item.g55D5fC) {
               this.method1303(entity.getPos(), this.item.getValue());
            } else if (entity instanceof PlayerEntity && this.player.g55D5fC && entity != mc.player) {
               this.method1303(entity.getPos(), this.player.getValue());
            }
         }
      }

      for (BlockEntity blockentity : Type083.method1774()) {
         if (blockentity instanceof ChestBlockEntity && this.chest.g55D5fC) {
            this.method1303(blockentity.getPos().toCenterPos(), this.chest.getValue());
         } else if (blockentity instanceof EnderChestBlockEntity && this.enderChest.g55D5fC) {
            this.method1303(blockentity.getPos().toCenterPos(), this.enderChest.getValue());
         } else if (blockentity instanceof ShulkerBoxBlockEntity && this.shulkerBox.g55D5fC) {
            this.method1303(blockentity.getPos().toCenterPos(), this.shulkerBox.getValue());
         }
      }
   }

   private void method1303(Vec3d var1, Color var2) {
      Type059.method1436(
         var1,
         mc.gameRenderer
            .getCamera()
            .getPos()
            .add(
               Vec3d.fromPolar(mc.player.getPitch(mc.getRenderTickCounter().getTickDelta(true)), mc.player.getYaw(mc.getRenderTickCounter().getTickDelta(true)))
                  .multiply(0.2)
            ),
         var2
      );
   }
}
