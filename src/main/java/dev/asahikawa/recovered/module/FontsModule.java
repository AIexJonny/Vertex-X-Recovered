package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.StringSetting;
import dev.asahikawa.recovered.other.FontManager;
import java.util.Locale;

public class FontsModule extends ClientModule {
   public static FontsModule INSTANCE;
   public final StringSetting font = this.register(new StringSetting("Font", "default").method667(this::method425));
   public final StringSetting alternate = this.register(new StringSetting("Alternate", "msyh").method667(this::method425));
   public final EnumSetting<FontsModule.Style> style = this.register(new EnumSetting<>("Style", FontsModule.Style.PLAIN).method61(this::method425));
   public final NumberSetting size = this.register(new NumberSetting("Size", 8.0, 1.0, 15.0, 1.0).method1374(this::method425));
   public final NumberSetting shift = this.register(new NumberSetting("Shift", 0.0, -10.0, 10.0, 1.0).method1374(this::method425));
   public final NumberSetting translate = this.register(new NumberSetting("Translate", 0.0, -10.0, 10.0, 1.0).method1374(this::method425));
   public final BooleanSetting shadow = this.register(new BooleanSetting("Shadow", true));

   public FontsModule() {
      super("Fonts", ClientModule.Category.Client);
      this.setLocalizedName("字体");
      INSTANCE = this;
   }

   @Override
   public void onEnable() {
      this.method425();
   }

   @Override
   public void onDisable() {
      FontManager.method184();
   }

   public void method425() {
      if (this.isEnabled()) {
         try {
            int i = this.style.getValue().get();
            String s = this.font.getValue().trim().toLowerCase(Locale.ROOT).replace(" ", "");
            if (s.contains("semibold")) {
               i = 1;
            }

            String s1 = FontManager.method185(this.font.getValue());
            boolean flag = !this.alternate.getValue().equals("null");
            if (s1 != null) {
               FontManager.field_18LrfxnG = flag
                  ? FontManager.method187(this.size.getInt(), s1, i, this.alternate.getValue())
                  : FontManager.method189(this.size.getInt(), s1, i);
               FontManager.field_59qr15F = flag ? FontManager.method187(6.0F, s1, i, this.alternate.getValue()) : FontManager.method189(6.0F, s1, i);
            } else if (flag) {
               FontManager.field_18LrfxnG = FontManager.method190(this.size.getInt(), this.font.getValue(), i, this.alternate.getValue());
               FontManager.field_59qr15F = FontManager.method190(6, this.font.getValue(), i, this.alternate.getValue());
            } else {
               FontManager.field_18LrfxnG = FontManager.method191(this.size.getInt(), this.font.getValue(), i);
               FontManager.field_59qr15F = FontManager.method191(6, this.font.getValue(), i);
            }
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }

   public enum Style {
      PLAIN {
         @Override
         public int get() {
            return 0;
         }
      },
      BOLD {
         @Override
         public int get() {
            return 1;
         }
      },
      ITALIC {
         @Override
         public int get() {
            return 2;
         }
      };

      public abstract int get();
   }
}
