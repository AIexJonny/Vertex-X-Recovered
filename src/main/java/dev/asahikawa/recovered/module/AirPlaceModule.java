package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type059;
import dev.asahikawa.recovered.other.Type083;
import java.awt.Color;
import net.minecraft.block.Blocks;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.BlockItem;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;

public class AirPlaceModule extends ClientModule {
   public static AirPlaceModule INSTANCE;
   public final BooleanSetting module = this.register(new BooleanSetting("Module", true));
   public final BooleanSetting grimBypass = this.register(new BooleanSetting("GrimBypass", false));
   public final BooleanSetting crosshair = this.register(new BooleanSetting("Crosshair", true).method1830());
   private final NumberSetting range = this.register(new NumberSetting("Range", 5.0, 0.0, 6.0, this.crosshair::Fuhpk));
   private final ColorSetting fill = this.register(new ColorSetting("Fill", new Color(255, 0, 0, 50), this.crosshair::Fuhpk).method207(true));
   private final ColorSetting box = this.register(new ColorSetting("Box", new Color(255, 0, 0, 100), this.crosshair::Fuhpk).method207(true));
   private BlockHitResult LssVn;
   private int kFqN59e;

   public AirPlaceModule() {
      super("AirPlace", ClientModule.Category.Player);
      this.setLocalizedName("空气放置");
      INSTANCE = this;
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (this.crosshair.getValue()) {
         if (this.kFqN59e > 0) {
            this.kFqN59e--;
         }

         HitResult hitresult;
         AirPlaceModule airplacemodule2;
         BlockHitResult blockhitresult1;
         if ((hitresult = mc.getCameraEntity().raycast(this.range.getValue(), 0.0F, false)) instanceof BlockHitResult) {
            AirPlaceModule airplacemodule = this;
            BlockHitResult blockhitresult;
            blockhitresult1 = blockhitresult = (BlockHitResult)hitresult;
            airplacemodule2 = airplacemodule;
         } else {
            AirPlaceModule airplacemodule1 = this;
            blockhitresult1 = null;
            airplacemodule2 = airplacemodule1;
         }

         airplacemodule2.LssVn = blockhitresult1;
         if (this.LssVn == null
            || !mc.world.getBlockState(this.LssVn.getBlockPos()).getBlock().equals(Blocks.AIR)
            || !(mc.player.getMainHandStack().getItem() instanceof BlockItem)) {
            return;
         }

         boolean flag = mc.player.getMainHandStack().getItem() instanceof BlockItem;
         if (mc.options.useKey.isPressed() && flag && this.kFqN59e <= 0) {
            Type083.method1759(this.LssVn.getBlockPos(), false);
            this.kFqN59e = 2;
         }
      }
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      if (this.crosshair.getValue()) {
         if (this.LssVn == null
            || !mc.world.getBlockState(this.LssVn.getBlockPos()).getBlock().equals(Blocks.AIR)
            || !(mc.player.getMainHandStack().getItem() instanceof BlockItem)) {
            return;
         }

         Type059.method1433(var1, new Box(this.LssVn.getBlockPos()), this.fill.getValue(), this.box.getValue(), this.box.g55D5fC, this.fill.g55D5fC);
      }
   }
}
