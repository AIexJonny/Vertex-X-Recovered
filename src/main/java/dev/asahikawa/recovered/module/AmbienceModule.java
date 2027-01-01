package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.other.HudRenderEvent;
import dev.asahikawa.recovered.other.Type014;
import java.awt.Color;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;

public class AmbienceModule extends ClientModule {
   public static AmbienceModule INSTANCE;
   public final ColorSetting filter = this.register(new ColorSetting("Filter", new Color(255, 255, 255, 20)).method207(false));
   public final ColorSetting worldColor = this.register(new ColorSetting("WorldColor", new Color(-1, true)).method207(true));
   public final BooleanSetting customTime = this.register(new BooleanSetting("CustomTime", false).method1830());
   public final NumberSetting time = this.register(new NumberSetting("Time", 0, 0, 24000, this.customTime::Fuhpk));
   public final ColorSetting fogColor = this.register(new ColorSetting("FogColor", new Color(13401557)).method207(false));
   public final ColorSetting skyColor = this.register(new ColorSetting("SkyColor", new Color(0)).method207(false));
   public final ColorSetting cloudColor = this.register(new ColorSetting("CloudColor", new Color(0)).method207(false));
   public final ColorSetting dimensionColor = this.register(new ColorSetting("DimensionColor", new Color(0)).method207(false));
   public final BooleanSetting fogDistance = this.register(new BooleanSetting("FogDistance", false).method1830());
   public final NumberSetting fogStart = this.register(new NumberSetting("FogStart", 50, 0, 1000, this.fogDistance::Fuhpk));
   public final NumberSetting fogEnd = this.register(new NumberSetting("FogEnd", 100, 0, 1000, this.fogDistance::Fuhpk));
   public final BooleanSetting fullBright = this.register(new BooleanSetting("FullBright", false));
   public final BooleanSetting forceOverworld = this.register(new BooleanSetting("ForceOverworld", false));
   public final BooleanSetting customLuminance = this.register(new BooleanSetting("CustomLuminance", false).method1830().method1833(() -> {
      if (!isClientUnavailable()) {
         mc.worldRenderer.reload();
      }
   }));
   public final NumberSetting luminance = this.register(new NumberSetting("Luminance", 15, 0, 15, this.customLuminance::Fuhpk).method1374(() -> {
      if (!isClientUnavailable() && this.customLuminance.getValue()) {
         mc.worldRenderer.reload();
      }
   }));
   long x0YjBHY;

   public AmbienceModule() {
      super("Ambience", "Custom ambience", ClientModule.Category.Render);
      this.setLocalizedName("自定义环境");
      INSTANCE = this;
   }

   @EventHandler
   public void onHudRender(HudRenderEvent var1) {
      if (this.filter.g55D5fC) {
         var1.wLfwsQPjj.fill(0, 0, mc.getWindow().getScaledWidth(), mc.getWindow().getScaledHeight(), this.filter.getValue().getRGB());
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (this.customTime.getValue()) {
         mc.world.setTimeOfDay((long)this.time.getValue());
      }
   }

   @Override
   public void onEnable() {
      if (!isClientUnavailable()) {
         this.x0YjBHY = mc.world.getTimeOfDay();
         if (this.customTime.getValue()) {
            mc.world.setTimeOfDay((long)this.time.getValue());
         }
      }
   }

   @Override
   public void onDisable() {
      if (!isClientUnavailable()) {
         mc.world.setTimeOfDay(this.x0YjBHY);
      }
   }

   @EventHandler
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      if (var1.getPacket() instanceof WorldTimeUpdateS2CPacket && this.customTime.getValue()) {
         this.x0YjBHY = ((WorldTimeUpdateS2CPacket)var1.getPacket()).getTime();
         var1.cancel();
      }
   }
}
