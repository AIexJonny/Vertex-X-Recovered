package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.other.Type014;
import java.util.Random;
import net.minecraft.entity.player.PlayerModelPart;

public class SkinFlickerModule extends ClientModule {
   private final EnumSetting<SkinFlickerModule.Mode> mode = this.register(new EnumSetting<>("Mode", SkinFlickerModule.Mode.Random));
   private final BooleanSetting cAPE = this.register(new BooleanSetting("CAPE", true));
   private final BooleanSetting jACKET = this.register(new BooleanSetting("JACKET", true));
   private final BooleanSetting lEFTSLEEVE = this.register(new BooleanSetting("LEFT_SLEEVE", true));
   private final BooleanSetting rIGHTSLEEVE = this.register(new BooleanSetting("RIGHT_SLEEVE", true));
   private final BooleanSetting lEFTPANTSLEG = this.register(new BooleanSetting("LEFT_PANTS_LEG", true));
   private final BooleanSetting rIGHTPANTSLEG = this.register(new BooleanSetting("RIGHT_PANTS_LEG", true));
   private final BooleanSetting hAT = this.register(new BooleanSetting("HAT", true));
   final Random Ipft97jJ = new Random();
   boolean field_9fkohdl = false;

   public SkinFlickerModule() {
      super("SkinFlicker", ClientModule.Category.Exploit);
      this.setLocalizedName("皮肤闪烁");
   }

   @EventHandler
   public void method17(Type014 var1) {
      SkinFlickerModule skinflickermodule2;
      boolean flag1;
      if (!this.field_9fkohdl) {
         SkinFlickerModule skinflickermodule = this;
         flag1 = true;
         skinflickermodule2 = skinflickermodule;
      } else {
         SkinFlickerModule skinflickermodule1 = this;
         flag1 = false;
         skinflickermodule2 = skinflickermodule1;
      }

      skinflickermodule2.field_9fkohdl = flag1;

      for (PlayerModelPart playermodelpart : PlayerModelPart.values()) {
         switch (playermodelpart.getId()) {
            case 0:
               if (!this.cAPE.getValue()) {
                  continue;
               }
               break;
            case 1:
               if (!this.jACKET.getValue()) {
                  continue;
               }
               break;
            case 2:
               if (!this.lEFTSLEEVE.getValue()) {
                  continue;
               }
               break;
            case 3:
               if (!this.rIGHTSLEEVE.getValue()) {
                  continue;
               }
               break;
            case 4:
               if (!this.lEFTPANTSLEG.getValue()) {
                  continue;
               }
               break;
            case 5:
               if (!this.rIGHTPANTSLEG.getValue()) {
                  continue;
               }
               break;
            case 6:
               if (!this.hAT.getValue()) {
                  continue;
               }
         }

         boolean flag = true;
         switch ((SkinFlickerModule.Mode)this.mode.getValue()) {
            case Random:
               flag = this.Ipft97jJ.nextBoolean();
               break;
            case Switch:
               boolean flag2;
               if (!mc.options.isPlayerModelPartEnabled(playermodelpart)) {
                  flag2 = true;
               } else {
                  flag2 = false;
               }

               flag = flag2;
               break;
            case Sync:
               flag = this.field_9fkohdl;
         }

         mc.options.togglePlayerModelPart(playermodelpart, flag);
      }
   }

   private enum Mode {
      Random,
      Switch,
      Sync;
   }
}
