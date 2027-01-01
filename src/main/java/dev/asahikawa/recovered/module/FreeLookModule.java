package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.other.Event062;
import dev.asahikawa.recovered.other.Type020;
import net.minecraft.client.util.math.MatrixStack;

public class FreeLookModule extends ClientModule {
   public static FreeLookModule INSTANCE;
   private float field_4R040R;
   private float field_00j2H67H;
   private float field_9Ce6v1I;
   private float HF1Mbf7J;

   public FreeLookModule() {
      super("FreeLook", ClientModule.Category.Player);
      this.setLocalizedName("自由视角");
      INSTANCE = this;
   }

   @Override
   public void onEnable() {
      if (isClientUnavailable()) {
         this.disable();
      } else {
         this.field_00j2H67H = mc.player.getPitch();
         this.field_4R040R = mc.player.getYaw();
         this.HF1Mbf7J = this.field_00j2H67H;
         this.field_9Ce6v1I = this.field_4R040R;
      }
   }

   @EventHandler
   public void method369(Event062 var1) {
      this.field_4R040R = this.field_4R040R + (float)var1.method1477() * 0.15F;
      this.field_00j2H67H = this.field_00j2H67H + (float)var1.jfQSmAs() * 0.15F;
      var1.cancel();
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      this.field_9Ce6v1I = this.field_4R040R;
      this.HF1Mbf7J = this.field_00j2H67H;
   }

   public float ZeiID() {
      return Type020.method483(this.field_9Ce6v1I, this.field_4R040R, mc.getRenderTickCounter().getTickDelta(true));
   }

   public float LAxlce6() {
      return Type020.method483(this.HF1Mbf7J, this.field_00j2H67H, mc.getRenderTickCounter().getTickDelta(true));
   }
}
