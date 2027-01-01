package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.FpsManager;
import dev.asahikawa.recovered.NumberSetting;
import java.util.Random;

public class FakeFPSModule extends ClientModule {
   public static FakeFPSModule INSTANCE;
   private FpsManager O3H7ihbCc;
   private FpsManager field_8wN46pdle;
   private final Random lQjx8 = new Random();
   private long A7WLa;
   private int gtL5;
   private final NumberSetting minFPS = this.register(new NumberSetting("MinFPS", 60.0, 0.0, 10000.0, 1.0));
   private final NumberSetting maxFPS = this.register(new NumberSetting("MaxFPS", 500.0, 0.0, 10000.0, 1.0));

   public FakeFPSModule() {
      super("FakeFPS", ClientModule.Category.Misc);
      this.setLocalizedName("假FPS");
      INSTANCE = this;
   }

   @Override
   public void onEnable() {
      if (Frog.FPS != null) {
         this.O3H7ihbCc = Frog.FPS;
         this.A7WLa = System.currentTimeMillis();
         this.gtL5 = this.method1107();
         this.field_8wN46pdle = new FpsManager() {
            @Override
            public int method73() {
               long i = System.currentTimeMillis();
               if (i - FakeFPSModule.this.A7WLa >= 100L) {
                  FakeFPSModule.this.A7WLa = i;
                  FakeFPSModule.this.gtL5 = FakeFPSModule.this.method1107();
               }

               return FakeFPSModule.this.gtL5;
            }
         };
         Frog.FPS = this.field_8wN46pdle;
      }
   }

   @Override
   public void onDisable() {
      if (this.O3H7ihbCc != null) {
         Frog.FPS = this.O3H7ihbCc;
         this.O3H7ihbCc = null;
      }
   }

   @Override
   public String getInfo() {
      return String.valueOf(this.gtL5);
   }

   private int method1107() {
      int i = this.minFPS.getInt();
      int j = this.maxFPS.getInt();
      return i >= j ? Math.max(i, 1) : Math.max(this.lQjx8.nextInt(j - i + 1) + i, 1);
   }
}
