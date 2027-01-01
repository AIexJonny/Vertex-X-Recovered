package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.Type008;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type071;
import net.minecraft.block.Blocks;

public class AntiVoidModule extends ClientModule {
   private final NumberSetting voidHeight = this.register(new NumberSetting("VoidHeight", -64.0, -64.0, 319.0, 1.0));
   private final NumberSetting height = this.register(new NumberSetting("Height", 100.0, -40.0, 256.0, 1.0));

   public AntiVoidModule() {
      super("AntiVoid", "Allows you to fly over void blocks", ClientModule.Category.Movement);
      this.setLocalizedName("反虚空");
   }

   @EventHandler
   public void method17(Type014 var1) {
      boolean flag = true;

      for (int i = (int)mc.player.getY(); i > this.voidHeight.getInt() - 1; i--) {
         if (!mc.world.getBlockState(new Type008(mc.player.getX(), i, mc.player.getZ())).isAir()
            && mc.world.getBlockState(new Type008(mc.player.getX(), i, mc.player.getZ())).getBlock() != Blocks.VOID_AIR) {
            flag = false;
            break;
         }
      }

      if (mc.player.getY() < this.height.getValue() + this.voidHeight.getValue() && flag) {
         Type071.method1555(0.0);
      }
   }
}
