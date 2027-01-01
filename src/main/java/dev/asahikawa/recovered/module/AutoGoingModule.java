package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.PathingHelper;
import dev.asahikawa.recovered.StringSetting;
import dev.asahikawa.recovered.other.Type014;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.World;

public class AutoGoingModule extends ClientModule {
   private static final int zfWi = 32;
   private static final int HgZB = 12;
   private static final int e245 = 40;
   private final StringSetting x = this.register(new StringSetting("X", "0"));
   private final StringSetting y = this.register(new StringSetting("Y", ""));
   private final StringSetting z = this.register(new StringSetting("Z", "0"));
   private final EnumSetting<AutoGoingModule.TargetDimension> dimension = this.register(
      new EnumSetting<>("Dimension", AutoGoingModule.TargetDimension.Overworld).method61(this::method1032)
   );
   private AutoGoingModule.TargetDimension field_60NxZE = AutoGoingModule.TargetDimension.Overworld;
   private AutoGoingModule.TargetDimension kdCqz;
   private BlockPos ZdY5;
   private boolean field_43gR4U;
   private boolean field_270i;
   private int j7Kb;
   private int m9J5;
   private BlockPos PEYz36W;
   private int field_73525Sm;
   private int field_85S9;
   private int d37xX;
   private int field_9y4N3k;
   private Vec3d UH109;
   private boolean vKzpJ;
   private boolean QK22tMYy;
   private boolean P3Gj98F1E;

   public AutoGoingModule() {
      super("AutoGoing", ClientModule.Category.Movement);
      this.setLocalizedName("自动前往");
   }

   @Override
   public void onEnable() {
      this.method1030();
      this.method1029();
      this.ZdY5 = null;
      this.kdCqz = null;
      this.j7Kb = 0;
      this.m9J5 = 0;
      this.PEYz36W = null;
      this.field_73525Sm = 0;
      this.field_85S9 = 0;
      this.d37xX = 0;
      this.field_9y4N3k = 0;
      this.UH109 = null;
      this.P3Gj98F1E = false;
      this.field_60NxZE = this.dimension.getValue();
      this.apyxdm8();
   }

   @Override
   public void onDisable() {
      this.method1028();
   }

   @Override
   public void onTick() {
      this.disable();
   }

   @Override
   public String getInfo() {
      AutoGoingModule.Coord autogoingmodule$coord = this.method1033();
      if (autogoingmodule$coord == null) {
         return null;
      }

      String s3;
      if (autogoingmodule$coord.field_1Y10w9Fja) {
         s3 = String.valueOf(autogoingmodule$coord.AAdDAfRR);
      } else {
         s3 = "-";
      }

      String s = s3;
      int j = autogoingmodule$coord.YlFy3mmL;
      String s2 = s;
      int i = autogoingmodule$coord.LWKf0eZg;
      String s1 = this.dimension.getValue().CN2D;
      return s1 + " " + i + "," + s2 + "," + j;
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (!isClientUnavailable()) {
         AutoGoingModule.TargetDimension autogoingmodule$targetdimension = this.method1031();
         if (this.kdCqz == null) {
            this.kdCqz = autogoingmodule$targetdimension;
         } else if (this.kdCqz != autogoingmodule$targetdimension) {
            this.kdCqz = autogoingmodule$targetdimension;
            this.method1030();
            this.method1029();
            this.ZdY5 = null;
            this.PEYz36W = null;
            this.field_73525Sm = 0;
            this.field_85S9 = 0;
            this.d37xX = 0;
            this.field_9y4N3k = 0;
            this.UH109 = null;
            String s = autogoingmodule$targetdimension.name();
            this.sendMessage("§7AutoGoing: §fnow in §b" + s + "§7.");
         }

         AutoGoingModule.Coord autogoingmodule$coord = this.method1033();
         if (autogoingmodule$coord == null) {
            if (!this.P3Gj98F1E) {
               this.P3Gj98F1E = true;
               this.sendMessage("§cAutoGoing: §fX and Z must be numbers (Y can be empty).");
            }

            this.method1028();
         } else {
            this.P3Gj98F1E = false;
            AutoGoingModule.TargetDimension autogoingmodule$targetdimension1 = this.dimension.getValue();
            if (autogoingmodule$targetdimension != autogoingmodule$targetdimension1) {
               if (autogoingmodule$targetdimension != AutoGoingModule.TargetDimension.End
                  && autogoingmodule$targetdimension1 != AutoGoingModule.TargetDimension.End) {
                  this.method1020();
               } else {
                  this.sendMessage("§cAutoGoing: §fEnd dimension travel has to be done manually.");
                  this.disable();
               }
            } else if (this.method1026(autogoingmodule$coord)) {
               this.sendMessage("§aAutoGoing: §freached destination.");
               this.disable();
            } else {
               BlockPos blockpos = new BlockPos(
                  autogoingmodule$coord.LWKf0eZg,
                  autogoingmodule$coord.field_1Y10w9Fja ? autogoingmodule$coord.AAdDAfRR : mc.player.getBlockY(),
                  autogoingmodule$coord.YlFy3mmL
               );
               this.method1023(blockpos, !autogoingmodule$coord.field_1Y10w9Fja);
            }
         }
      }
   }

   private void method1020() {
      if (this.method1027()) {
         this.method1028();
      } else {
         BlockPos blockpos = this.method1021();
         if (blockpos == null) {
            this.method1028();
         } else {
            double d0 = mc.player.squaredDistanceTo(blockpos.getX() + 0.5, blockpos.getY() + 0.5, blockpos.getZ() + 0.5);
            if (PathingHelper.field_2UzO && d0 > 25.0) {
               this.method1023(blockpos, false);
            } else {
               this.method1029();
               this.method1025(blockpos, false);
            }
         }
      }
   }

   private BlockPos method1021() {
      if (this.PEYz36W != null) {
         if (mc.world.getBlockState(this.PEYz36W).isOf(Blocks.NETHER_PORTAL)) {
            return this.PEYz36W;
         }

         this.PEYz36W = null;
      }

      if (this.field_73525Sm > 0) {
         this.field_73525Sm--;
         return null;
      }

      this.field_73525Sm = 40;
      this.PEYz36W = this.method1022();
      if (this.PEYz36W != null) {
         this.field_85S9 = 0;
         return this.PEYz36W;
      }

      if (++this.field_85S9 >= 5) {
         this.sendMessage("§cAutoGoing: §fno nether portal nearby, stopping.");
         this.disable();
      }

      return null;
   }

   private BlockPos method1022() {
      BlockPos blockpos = mc.player.getBlockPos();
      Mutable mutable = new Mutable();
      BlockPos blockpos1 = null;
      double d0 = Double.MAX_VALUE;

      for (int i = -32; i <= 32; i++) {
         for (int j = -32; j <= 32; j++) {
            for (int k = -12; k <= 12; k++) {
               mutable.set(blockpos.getX() + i, blockpos.getY() + k, blockpos.getZ() + j);
               if (mc.world.getBlockState(mutable).isOf(Blocks.NETHER_PORTAL)) {
                  double d1 = blockpos.getSquaredDistance(mutable);
                  if (d1 < d0) {
                     d0 = d1;
                     blockpos1 = mutable.toImmutable();
                  }
               }
            }
         }
      }

      return blockpos1;
   }

   private void method1023(BlockPos var1, boolean var2) {
      if (!PathingHelper.field_2UzO) {
         this.method1025(var1, var2);
      } else if (this.field_270i && var1.equals(this.ZdY5) && var2 == this.field_43gR4U) {
         this.method1024();
      } else {
         PathingHelper.method294();
         if (var2) {
            PathingHelper.method290(var1.getX(), var1.getZ());
         } else {
            PathingHelper.D0383(var1);
         }

         this.ZdY5 = var1.toImmutable();
         this.field_43gR4U = var2;
         this.field_270i = true;
         this.j7Kb = 0;
         this.m9J5 = 0;
         this.d37xX = 0;
         this.UH109 = null;
         this.method1030();
      }
   }

   private void method1024() {
      if (++this.j7Kb >= 100) {
         this.j7Kb = 0;
         if (!PathingHelper.method295() && !PathingHelper.method293()) {
            if (++this.m9J5 > 1) {
               this.sendMessage("§cAutoGoing: §fcouldn't find a path, stopping.");
               this.disable();
            } else {
               this.field_270i = false;
            }
         }
      }
   }

   private void method1025(BlockPos var1, boolean var2) {
      double d0 = var1.getX() + 0.5 - mc.player.getX();
      double d1 = var1.getZ() + 0.5 - mc.player.getZ();
      double d2 = d0 * d0 + d1 * d1;
      if (!var2 && d2 < 4.0 && Math.abs(var1.getY() - mc.player.getY()) > 1.5) {
         if (++this.field_9y4N3k > 100) {
            this.sendMessage("§cAutoGoing: §fcan't reach that Y level, stopping.");
            this.disable();
            return;
         }
      } else {
         this.field_9y4N3k = 0;
      }

      if (d2 < 0.25) {
         this.method1030();
      } else {
         double d3 = var1.getX() + 0.5;
         double d4 = var1.getZ() + 0.5;
         float f = (float)Math.toDegrees(Math.atan2(-(d3 - mc.player.getX()), d4 - mc.player.getZ()));
         mc.player.setYaw(f);
         if (!mc.player.isSprinting()) {
            mc.player.setSprinting(true);
         }

         mc.options.forwardKey.setPressed(true);
         this.vKzpJ = true;
         boolean flag1;
         if (!var2 && var1.getY() > mc.player.getY() + 0.6) {
            flag1 = true;
         } else {
            flag1 = false;
         }

         boolean flag = flag1;
         if (!mc.player.isOnGround() || !mc.player.horizontalCollision && !flag) {
            if (this.QK22tMYy) {
               mc.options.jumpKey.setPressed(false);
               this.QK22tMYy = false;
            }
         } else {
            mc.options.jumpKey.setPressed(true);
            this.QK22tMYy = true;
         }

         Vec3d vec3d = mc.player.getPos();
         if (this.UH109 == null || vec3d.squaredDistanceTo(this.UH109) > 0.01) {
            this.UH109 = vec3d;
            this.d37xX = 0;
         } else if (++this.d37xX > 100) {
            this.sendMessage("§cAutoGoing: §fstuck while walking, stopping.");
            this.disable();
         }
      }
   }

   private boolean method1026(AutoGoingModule.Coord var1) {
      boolean flag;
      if (Math.abs(mc.player.getBlockX() - var1.LWKf0eZg) > 1
         || Math.abs(mc.player.getBlockZ() - var1.YlFy3mmL) > 1
         || var1.field_1Y10w9Fja && Math.abs(mc.player.getBlockY() - var1.AAdDAfRR) > 1) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   private boolean method1027() {
      BlockPos blockpos = mc.player.getBlockPos();
      boolean flag;
      if (!mc.world.getBlockState(blockpos).isOf(Blocks.NETHER_PORTAL) && !mc.world.getBlockState(blockpos.up()).isOf(Blocks.NETHER_PORTAL)) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   private void method1028() {
      this.method1030();
      this.method1029();
   }

   private void method1029() {
      if (this.field_270i) {
         PathingHelper.method294();
      }

      this.field_270i = false;
      this.ZdY5 = null;
   }

   private void method1030() {
      if (this.vKzpJ) {
         mc.options.forwardKey.setPressed(false);
         this.vKzpJ = false;
      }

      if (this.QK22tMYy) {
         mc.options.jumpKey.setPressed(false);
         this.QK22tMYy = false;
      }
   }

   private AutoGoingModule.TargetDimension method1031() {
      if (mc.world == null) {
         return AutoGoingModule.TargetDimension.Overworld;
      } else if (mc.world.getRegistryKey().equals(World.NETHER)) {
         return AutoGoingModule.TargetDimension.Nether;
      } else {
         return mc.world.getRegistryKey().equals(World.END) ? AutoGoingModule.TargetDimension.End : AutoGoingModule.TargetDimension.Overworld;
      }
   }

   private void method1032() {
      AutoGoingModule.TargetDimension autogoingmodule$targetdimension = this.dimension.getValue();
      if (this.field_60NxZE != autogoingmodule$targetdimension
         && this.field_60NxZE != AutoGoingModule.TargetDimension.End
         && autogoingmodule$targetdimension != AutoGoingModule.TargetDimension.End) {
         boolean flag1;
         if (autogoingmodule$targetdimension == AutoGoingModule.TargetDimension.Nether) {
            flag1 = true;
         } else {
            flag1 = false;
         }

         boolean flag = flag1;
         Integer integer = method1034(this.x.getValue());
         Integer integer1 = method1034(this.z.getValue());
         if (integer != null) {
            StringSetting stringsetting2;
            int i;
            if (flag) {
               StringSetting stringsetting = this.x;
               i = integer / 8;
               stringsetting2 = stringsetting;
            } else {
               StringSetting stringsetting1 = this.x;
               i = integer * 8;
               stringsetting2 = stringsetting1;
            }

            stringsetting2.setValue(String.valueOf(i));
         }

         if (integer1 != null) {
            StringSetting stringsetting5;
            int j;
            if (flag) {
               StringSetting stringsetting3 = this.z;
               j = integer1 / 8;
               stringsetting5 = stringsetting3;
            } else {
               StringSetting stringsetting4 = this.z;
               j = integer1 * 8;
               stringsetting5 = stringsetting4;
            }

            stringsetting5.setValue(String.valueOf(j));
         }

         if (integer != null && integer1 != null) {
            String s3 = autogoingmodule$targetdimension.name();
            String s4 = this.x.getValue();
            String s2 = this.z.getValue();
            String s1 = s4;
            String s = s3;
            this.sendMessage("§7AutoGoing: §fconverted to §b" + s + " §f" + s1 + ", " + s2 + "§7.");
         }

         this.ZdY5 = null;
         this.method1029();
      }

      this.field_60NxZE = autogoingmodule$targetdimension;
   }

   private void apyxdm8() {
      AutoGoingModule.Coord autogoingmodule$coord = this.method1033();
      if (autogoingmodule$coord != null) {
         AutoGoingModule.TargetDimension autogoingmodule$targetdimension = this.dimension.getValue();
         String s7;
         if (autogoingmodule$coord.field_1Y10w9Fja) {
            s7 = String.valueOf(autogoingmodule$coord.AAdDAfRR);
         } else {
            s7 = "-";
         }

         String s = s7;
         String s8 = autogoingmodule$targetdimension.name();
         int j = autogoingmodule$coord.YlFy3mmL;
         String s3 = s;
         int i = autogoingmodule$coord.LWKf0eZg;
         String s2 = s8;
         String s1 = "§7AutoGoing: §ftarget §b" + s2 + " §f" + i + ", " + s3 + ", " + j;
         if (autogoingmodule$targetdimension == AutoGoingModule.TargetDimension.Nether) {
            int l1 = autogoingmodule$coord.LWKf0eZg * 8;
            int l = autogoingmodule$coord.YlFy3mmL * 8;
            int k = l1;
            String s4 = s1;
            s1 = s4 + " §7(Overworld " + k + ", " + l + ")";
         } else if (autogoingmodule$targetdimension == AutoGoingModule.TargetDimension.Overworld) {
            int k1 = autogoingmodule$coord.LWKf0eZg / 8;
            int j1 = autogoingmodule$coord.YlFy3mmL / 8;
            int i1 = k1;
            String s5 = s1;
            s1 = s5 + " §7(Nether " + i1 + ", " + j1 + ")";
         }

         String s6 = s1;
         this.sendMessage(s6 + "§7.");
      }
   }

   private AutoGoingModule.Coord method1033() {
      Integer integer = method1034(this.x.getValue());
      Integer integer1 = method1034(this.z.getValue());
      if (integer != null && integer1 != null) {
         String s1;
         if (this.y.getValue() == null) {
            s1 = "";
         } else {
            s1 = this.y.getValue().trim();
         }

         String s = s1;
         if (s.isEmpty()) {
            return new AutoGoingModule.Coord(integer, 0, integer1, false);
         }

         Integer integer2 = method1034(s);
         return integer2 == null ? null : new AutoGoingModule.Coord(integer, integer2, integer1, true);
      } else {
         return null;
      }
   }

   private static Integer method1034(String var0) {
      if (var0 == null) {
         return null;
      }

      try {
         double d0 = Double.parseDouble(var0.trim());
         return !Double.isFinite(d0) ? null : (int)Math.floor(d0);
      } catch (NumberFormatException numberformatexception) {
         return null;
      }
   }

   private static final class Coord {
      private final int LWKf0eZg;
      private final int AAdDAfRR;
      private final int YlFy3mmL;
      private final boolean field_1Y10w9Fja;

      private Coord(int var1, int var2, int var3, boolean var4) {
         this.LWKf0eZg = var1;
         this.AAdDAfRR = var2;
         this.YlFy3mmL = var3;
         this.field_1Y10w9Fja = var4;
      }
   }

   public enum TargetDimension {
      Overworld("OW"),
      Nether("N"),
      End("END");

      private final String CN2D;

      TargetDimension(String var3) {
         this.CN2D = var3;
      }
   }
}
