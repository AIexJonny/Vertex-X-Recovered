package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.other.Type008;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type083;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;

public class AntiCrawlModule extends ClientModule {
   public static AntiCrawlModule INSTANCE;
   final double[] field_7w8T0 = new double[]{0.0, 0.3, -0.3};
   private final EnumSetting<AntiCrawlModule.While> whileSetting = this.register(new EnumSetting<>("While", AntiCrawlModule.While.Crawling));
   private final BooleanSetting web = this.register(new BooleanSetting("Web", true));
   public boolean field_3XxKDTA = false;

   public AntiCrawlModule() {
      super("AntiCrawl", ClientModule.Category.Combat);
      this.setLocalizedName("反趴下");
      INSTANCE = this;
   }

   @EventHandler
   public void method17(Type014 var1) {
      this.field_3XxKDTA = false;
      if (!mc.player.isFallFlying()) {
         if (this.whileSetting.is(AntiCrawlModule.While.Always) && Type083.method54(mc.player.getBlockPos()) != Blocks.BEDROCK
            || mc.player.isCrawling()
            || this.whileSetting.is(AntiCrawlModule.While.Mining) && Frog.BREAK.method1352(mc.player.getBlockPos())) {
            for (double d0 : this.field_7w8T0) {
               for (double d1 : this.field_7w8T0) {
                  Type008 type0081 = new Type008(mc.player.getX() + d0, mc.player.getY() + 1.2, mc.player.getZ() + d1);
                  if (this.method18(type0081)) {
                     PacketMineModule.INSTANCE.cry2dN3u(type0081);
                     this.field_3XxKDTA = true;
                     return;
                  }

                  Type008 type008;
                  if (this.web.getValue()
                     && mc.world.getBlockState(type008 = new Type008(mc.player.getX() + d0, mc.player.getY(), mc.player.getZ() + d1)).getBlock()
                        == Blocks.COBWEB
                     && this.method18(type008)) {
                     PacketMineModule.INSTANCE.cry2dN3u(type008);
                     this.field_3XxKDTA = true;
                     return;
                  }
               }
            }
         }
      }
   }

   private boolean method18(BlockPos var1) {
      boolean flag;
      if ((Type083.method1767(var1) != null || var1.equals(PacketMineModule.method94())) && !PacketMineModule.isMiningRestricted(var1) && !mc.world.isAir(var1)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private enum While {
      Crawling,
      Mining,
      Always;
   }
}
