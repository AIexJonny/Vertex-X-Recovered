package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.Easing;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.KeybindSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.FadeAnimation;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type071;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.Objects;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;

public class TimerModule extends ClientModule {
   public static TimerModule INSTANCE;
   public final NumberSetting speed = this.register(new NumberSetting("Speed", 1.0, 0.1, 5.0, 0.01));
   public final KeybindSetting holdKey = this.register(new KeybindSetting("HoldKey", -1));
   public final NumberSetting onKey = this.register(new NumberSetting("OnKey", 1.0, 0.1, 10.0, 0.01));
   final DecimalFormat t8e4 = new DecimalFormat("0.0");
   private final BooleanSetting tickShift = this.register(new BooleanSetting("TickShift", true).method1830());
   private final NumberSetting shiftTimer = this.register(new NumberSetting("ShiftTimer", 2.0, 1.0, 10.0, 0.1, this.tickShift::Fuhpk));
   private final NumberSetting charge = this.register(new NumberSetting("Charge", 2000.0, 1.0, 10000.0, 50.0, this.tickShift::Fuhpk).suffix("ms"));
   private final NumberSetting minCharge = this.register(new NumberSetting("MinCharge", 500.0, 1.0, 10000.0, 50.0, this.tickShift::Fuhpk).suffix("ms"));
   private final BooleanSetting smooth = this.register(new BooleanSetting("Smooth", true, this.tickShift::Fuhpk).method1830());
   private final EnumSetting<Easing> ease = this.register(new EnumSetting<>("Ease", Easing.CubicInOut, () -> {
      boolean flag;
      if (this.smooth.Fuhpk() && this.tickShift.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting reset = this.register(new BooleanSetting("Reset", true, this.tickShift::Fuhpk));
   private final BooleanSetting indicator = this.register(new BooleanSetting("Indicator", true, this.tickShift::Fuhpk).method1830());
   private final ColorSetting completed = this.register(new ColorSetting("Completed", new Color(0, 255, 0), () -> {
      boolean flag;
      if (this.indicator.Fuhpk() && this.tickShift.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final ColorSetting charging = this.register(new ColorSetting("Charging", new Color(255, 0, 0), () -> {
      boolean flag;
      if (this.indicator.Fuhpk() && this.tickShift.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting yOffset = this.register(new NumberSetting("YOffset", 0.0, -200.0, 200.0, 1.0, () -> {
      boolean flag;
      if (this.indicator.Fuhpk() && this.tickShift.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final Stopwatch Ql5d73 = new Stopwatch();
   private final Stopwatch field_248VoIyI = new Stopwatch();
   private final FadeAnimation e2QD = new FadeAnimation(500L);
   long field_21e1L = 0L;
   boolean field_702CX46w = false;

   public TimerModule() {
      super("Timer", ClientModule.Category.Player);
      this.setLocalizedName("时间加速");
      INSTANCE = this;
   }

   @Override
   public void onDisable() {
      Frog.TIMER.method313();
   }

   @EventHandler
   public void method17(Type014 var1) {
      Frog.TIMER.method759();
   }

   @Override
   public void onEnable() {
      Frog.TIMER.method313();
   }

   @Override
   public void onRender2D(DrawContext var1, float var2) {
      if (this.tickShift.getValue()) {
         this.Ql5d73.setElapsedMillis(Math.min(Math.max(0L, this.Ql5d73.elapsedMillis()), this.charge.getInt()));
         if (Type071.method1546() && !Type046.method938()) {
            if (!this.field_702CX46w) {
               if (this.Ql5d73.passedMillis(this.minCharge.getValue())) {
                  this.field_248VoIyI.reset();
                  this.field_21e1L = this.Ql5d73.elapsedMillis();
               } else {
                  this.field_21e1L = 0L;
               }

               this.field_702CX46w = true;
            }

            this.Ql5d73.reset();
            if (this.field_248VoIyI.passedMillis(this.field_21e1L)) {
               Frog.TIMER.method313();
            } else if (this.smooth.getValue()) {
               double d0 = Frog.TIMER.yLKh()
                  + (1.0 - this.e2QD.method1475(this.ease.getValue())) * (this.shiftTimer.getFloat() - 1.0F) * (this.field_21e1L / this.charge.getValue());
               Frog.TIMER.fre9((float)Math.max(Frog.TIMER.yLKh(), d0));
            } else {
               Frog.TIMER.fre9(this.shiftTimer.getFloat());
            }
         } else {
            if (this.field_702CX46w) {
               Frog.TIMER.method313();
               if (this.reset.getValue()) {
                  this.Ql5d73.reset();
               } else {
                  this.Ql5d73.setElapsedMillis(Math.max(this.field_21e1L - this.field_248VoIyI.elapsedMillis(), 0L));
               }

               this.field_702CX46w = false;
            }

            this.e2QD.method1331(this.Ql5d73.elapsedMillis());
            this.e2QD.method313();
         }

         if (this.indicator.getValue()) {
            double d2;
            if (this.field_702CX46w) {
               d2 = Math.max(this.field_21e1L - this.field_248VoIyI.elapsedMillis(), 0L);
            } else {
               d2 = this.Ql5d73.elapsedMillis();
            }

            double d3 = d2;
            boolean flag1;
            if ((!this.field_702CX46w || !(d3 > 0.0)) && !(d3 >= this.minCharge.getInt())) {
               flag1 = false;
            } else {
               flag1 = true;
            }

            boolean flag = flag1;
            double d1 = this.charge.getValue();
            String s1 = this.t8e4.format(d3 / d1 * 100.0);
            String s = s1 + "%";
            TextRenderer textrenderer = mc.textRenderer;
            int i = mc.getWindow().getScaledWidth() / 2 - mc.textRenderer.getWidth(s) / 2;
            int j = mc.getWindow().getScaledHeight() / 2;
            Objects.requireNonNull(mc.textRenderer);
            int j2 = j + 9 - this.yOffset.getInt();
            DrawContext drawcontext2;
            TextRenderer textrenderer3;
            String s4;
            int k1;
            int l1;
            int i2;
            if (flag) {
               int l = j2;
               int k = i;
               String s2 = s;
               TextRenderer textrenderer1 = textrenderer;
               DrawContext drawcontext = var1;
               i2 = this.completed.getValue().getRGB();
               l1 = l;
               k1 = k;
               s4 = s2;
               textrenderer3 = textrenderer1;
               drawcontext2 = drawcontext;
            } else {
               int j1 = j2;
               int i1 = i;
               String s3 = s;
               TextRenderer textrenderer2 = textrenderer;
               DrawContext drawcontext1 = var1;
               i2 = this.charging.getValue().getRGB();
               l1 = j1;
               k1 = i1;
               s4 = s3;
               textrenderer3 = textrenderer2;
               drawcontext2 = drawcontext1;
            }

            drawcontext2.drawText(textrenderer3, s4, k1, l1, i2, true);
         }
      }
   }

   @Override
   public String getInfo() {
      if (!this.tickShift.getValue()) {
         return null;
      }

      double d3;
      if (this.field_702CX46w) {
         d3 = Math.max(this.field_21e1L - this.field_248VoIyI.elapsedMillis(), 0L);
      } else {
         d3 = this.Ql5d73.elapsedMillis();
      }

      double d0 = d3;
      double d1 = this.charge.getValue();
      double d2 = Math.min(d0 / d1 * 100.0, 100.0);
      String s = this.t8e4.format(d2);
      return s + "%";
   }

   @EventHandler
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      if (var1.getPacket() instanceof PlayerPositionLookS2CPacket) {
         this.field_21e1L = 0L;
      }
   }
}
