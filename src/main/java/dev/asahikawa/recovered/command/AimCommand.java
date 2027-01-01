package dev.asahikawa.recovered.command;

import dev.asahikawa.recovered.ClientCommand;
import dev.asahikawa.recovered.RotationManager;
import java.text.DecimalFormat;
import java.util.List;
import net.minecraft.util.math.Vec3d;

public class AimCommand extends ClientCommand {
   public AimCommand() {
      super("aim", "[x] [y] [z]");
   }

   @Override
   public void execute(String[] var1) {
      if (var1.length != 3) {
         this.IJOI2();
      } else {
         double d2;
         if (this.method589(var1[0])) {
            d2 = Double.parseDouble(var1[0]);
         } else {
            if (!var1[0].startsWith("~")) {
               this.IJOI2();
               return;
            }

            if (this.method589(var1[0].replace("~", ""))) {
               d2 = mc.player.getX() + Double.parseDouble(var1[0].replace("~", ""));
            } else {
               if (!var1[0].replace("~", "").isEmpty()) {
                  this.IJOI2();
                  return;
               }

               d2 = mc.player.getX();
            }
         }

         double d1;
         if (this.method589(var1[1])) {
            d1 = Double.parseDouble(var1[1]);
         } else {
            if (!var1[1].startsWith("~")) {
               this.IJOI2();
               return;
            }

            if (this.method589(var1[1].replace("~", ""))) {
               d1 = mc.player.getY() + Double.parseDouble(var1[1].replace("~", ""));
            } else {
               if (!var1[1].replace("~", "").isEmpty()) {
                  this.IJOI2();
                  return;
               }

               d1 = mc.player.getY();
            }
         }

         double d0;
         if (this.method589(var1[2])) {
            d0 = Double.parseDouble(var1[2]);
         } else {
            if (!var1[2].startsWith("~")) {
               this.IJOI2();
               return;
            }

            if (this.method589(var1[2].replace("~", ""))) {
               d0 = mc.player.getZ() + Double.parseDouble(var1[2].replace("~", ""));
            } else {
               if (!var1[2].replace("~", "").isEmpty()) {
                  this.IJOI2();
                  return;
               }

               d0 = mc.player.getZ();
            }
         }

         float[] afloat = RotationManager.method1573(new Vec3d(d2, d1, d0));
         mc.player.setYaw(afloat[0]);
         mc.player.setPitch(afloat[1]);
         DecimalFormat decimalformat = new DecimalFormat("0.0");
         String s3 = decimalformat.format(d2);
         String s4 = decimalformat.format(d1);
         String s2 = decimalformat.format(d0);
         String s1 = s4;
         String s = s3;
         this.method962("§fAim to §eX:" + s + " Y:" + s1 + " Z:" + s2);
      }
   }

   private boolean method589(String var1) {
      return var1.matches("-?\\d+(\\.\\d+)?");
   }

   @Override
   public String[] suggest(int var1, List<String> var2) {
      return new String[]{"~ "};
   }
}
