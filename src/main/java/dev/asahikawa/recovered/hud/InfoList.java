package dev.asahikawa.recovered.hud;

import dev.asahikawa.Frog;
import dev.asahikawa.asm.accessors.ISimpleRegistry;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.HudModule;
import dev.asahikawa.recovered.module.HUDModule;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;

public class InfoList extends HudModule {
   public static InfoList INSTANCE;
   public final BooleanSetting fPS = this.register(new BooleanSetting("FPS", true));
   public final BooleanSetting ping = this.register(new BooleanSetting("Ping", true));
   public final BooleanSetting tPS = this.register(new BooleanSetting("TPS", true));
   public final BooleanSetting iP = this.register(new BooleanSetting("IP", false));
   public final BooleanSetting time = this.register(new BooleanSetting("Time", false));
   public final BooleanSetting speed = this.register(new BooleanSetting("Speed", true));
   public final BooleanSetting brand = this.register(new BooleanSetting("Brand", false));
   public final BooleanSetting potions = this.register(new BooleanSetting("Potions", true));
   public final BooleanSetting sort = this.register(new BooleanSetting("Sort", false));
   private final DecimalFormat t2DF6U90 = new DecimalFormat("0.0");
   private final List<HUDModule.Info> XSLxnOc = new ArrayList<>();

   public InfoList() {
      super("InfoList", "Shows client info.", HUDModule.Element.InfoList, true);
      INSTANCE = this;

      for (StatusEffect statuseffect : Registries.STATUS_EFFECT) {
         try {
            RegistryEntry registryentry = (RegistryEntry)((ISimpleRegistry)Registries.STATUS_EFFECT).getValueToEntry().get(statuseffect);
            this.XSLxnOc.add(new HUDModule.Info(() -> {
               StatusEffectInstance statuseffectinstance = mc.player.getStatusEffect(registryentry);
               if (statuseffectinstance != null) {
                  String s5 = statuseffect.getName().getString();
                  int i = statuseffectinstance.getAmplifier() + 1;
                  String s2 = s5;
                  String s = s2 + " " + i;
                  String s1 = HUDModule.method1354(statuseffectinstance);
                  String s4 = s1;
                  String s3 = s;
                  return s3 + " §f" + s4;
               } else {
                  return "";
               }
            }, () -> {
               boolean flag;
               if (mc.player.hasStatusEffect(registryentry) && this.potions.getValue()) {
                  flag = true;
               } else {
                  flag = false;
               }

               return flag;
            }));
         } catch (Exception exception) {
         }
      }

      this.XSLxnOc.add(new HUDModule.Info(() -> {
         String s1;
         if (mc.isInSingleplayer()) {
            s1 = "Vanilla";
         } else {
            s1 = mc.getNetworkHandler().getBrand().replaceAll("\\(.*?\\)", "");
         }

         String s = s1;
         return "ServerBrand §f" + s;
      }, this.brand::getValue));
      this.XSLxnOc.add(new HUDModule.Info(() -> {
         String s1;
         if (mc.isInSingleplayer()) {
            s1 = "SinglePlayer";
         } else {
            s1 = mc.getCurrentServerEntry().address;
         }

         String s = s1;
         return "Server §f" + s;
      }, this.iP::getValue));
      this.XSLxnOc.add(new HUDModule.Info(() -> {
         float f1 = Frog.SERVER.jfQSmAs();
         float f = Frog.SERVER.method1464();
         return "TPS §f" + f + " [" + f1 + "]";
      }, this.tPS::getValue));
      this.XSLxnOc.add(new HUDModule.Info(() -> {
         double d0 = mc.player.getX() - mc.player.prevX;
         double d1 = mc.player.getZ() - mc.player.prevZ;
         double d2 = Math.sqrt(d0 * d0 + d1 * d1) / 1000.0;
         double d3 = 1.388888888888889E-5;
         float f = Frog.TIMER.method760();
         double d4 = d2 / d3 * f;
         return String.format("Speed §f%skm/h", this.t2DF6U90.format(d4));
      }, this.speed::getValue));
      this.XSLxnOc.add(new HUDModule.Info(() -> {
         String s = new SimpleDateFormat("h:mm keyCodec", Locale.ENGLISH).format(new Date());
         return "Time §f" + s;
      }, this.time::getValue));
      this.XSLxnOc.add(new HUDModule.Info(() -> {
         PlayerListEntry playerlistentry = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
         String s2;
         if (playerlistentry == null) {
            s2 = "Unknown";
         } else {
            int i = playerlistentry.getLatency();
            s2 = i + "ms";
         }

         String s = s2;
         String s1 = String.valueOf(s);
         return "Ping §f" + s1;
      }, this.ping::getValue));
      this.XSLxnOc.add(new HUDModule.Info(() -> {
         int i = Frog.FPS.method73();
         return "FPS §f" + i;
      }, this.fPS::getValue));
   }

   @Override
   public void method80(float var1, float var2, float var3, float var4) {
      this.method1839(var1 + var3, var2);
   }

   @Override
   public void method216() {
      HUDModule.Info.method1822(this.XSLxnOc, this.sort.getValue());
   }

   @Override
   public void renderHud(DrawContext var1) {
      HUDModule hudmodule = HUDModule.INSTANCE;
      boolean flag1;
      if (this.x.getFloat() >= 0.0F && this.y.getFloat() >= 0.0F) {
         flag1 = true;
      } else {
         flag1 = false;
      }

      boolean flag = flag1;
      float f1;
      if (flag) {
         f1 = this.x.getFloat();
      } else {
         f1 = mc.getWindow().getScaledWidth() - hudmodule.xOffset.getFloat();
      }

      float f = f1;
      this.method1838(HUDModule.Info.method1821(var1, this.XSLxnOc, hudmodule.renderingUp.getValue(), flag, f, this.y.getFloat(), this.method79()));
   }
}
