package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.Animation;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.Easing;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.StringSetting;
import java.awt.Color;

public class ClientSettingModule extends ClientModule {
   public static final Animation PEd4T = new Animation();
   public static ClientSettingModule INSTANCE;
   public final EnumSetting<ClientSettingModule.Page> page = this.register(new EnumSetting<>("Page", ClientSettingModule.Page.Game));
   public final BooleanSetting n112 = this.register(new BooleanSetting("1.12", false, () -> this.page.is(ClientSettingModule.Page.Game)));
   public final BooleanSetting crawl = this.register(new BooleanSetting("Crawl", true, () -> this.page.is(ClientSettingModule.Page.Game)));
   public final BooleanSetting showRotations = this.register(
      new BooleanSetting("ShowRotations", true, () -> this.page.is(ClientSettingModule.Page.Game)).method1830()
   );
   public final BooleanSetting sync = this.register(new BooleanSetting("Sync", false, () -> {
      boolean flag;
      if (this.page.is(ClientSettingModule.Page.Game) && this.showRotations.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting titleFix = this.register(new BooleanSetting("TitleFix", true, () -> this.page.is(ClientSettingModule.Page.Game)));
   public final BooleanSetting fuckFPSLimit = this.register(new BooleanSetting("FuckFPSLimit", true, () -> this.page.is(ClientSettingModule.Page.Game)));
   private final BooleanSetting blockTickNausea = this.register(new BooleanSetting("BlockTickNausea", true, () -> this.page.is(ClientSettingModule.Page.Game)));
   public final BooleanSetting optimizedCalc = this.register(new BooleanSetting("OptimizedCalc", false, () -> this.page.is(ClientSettingModule.Page.Game)));
   public final BooleanSetting mioCompatible = this.register(new BooleanSetting("MioCompatible", false, () -> this.page.is(ClientSettingModule.Page.Game)));
   public final StringSetting prefix = this.register(new StringSetting("Prefix", ";", () -> this.page.is(ClientSettingModule.Page.Misc)));
   public final BooleanSetting chinese = this.register(new BooleanSetting("Chinese", false, () -> this.page.is(ClientSettingModule.Page.Misc)));
   public final BooleanSetting titleOverride = this.register(
      new BooleanSetting("TitleOverride", true, () -> this.page.is(ClientSettingModule.Page.Misc)).method1830()
   );
   public final StringSetting windowTitle = this.register(new StringSetting("WindowTitle", "Vertex-X", () -> {
      boolean flag;
      if (this.page.is(ClientSettingModule.Page.Misc) && this.titleOverride.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting debugException = this.register(new BooleanSetting("DebugException", true, () -> this.page.is(ClientSettingModule.Page.Misc)));
   public final BooleanSetting caughtException = this.register(
      new BooleanSetting("CaughtException", false, () -> this.page.is(ClientSettingModule.Page.Misc)).method1830()
   );
   public final BooleanSetting log = this.register(new BooleanSetting("Log", true, () -> {
      boolean flag;
      if (this.page.is(ClientSettingModule.Page.Misc) && this.caughtException.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting hotbarAnim = this.register(new BooleanSetting("HotbarAnim", true, () -> this.page.is(ClientSettingModule.Page.Gui)));
   public final NumberSetting hotbarTime = this.register(new NumberSetting("HotbarTime", 100, 0, 1000, () -> this.page.is(ClientSettingModule.Page.Gui)));
   public final EnumSetting<Easing> animEase = this.register(new EnumSetting<>("AnimEase", Easing.CubicInOut, () -> this.page.is(ClientSettingModule.Page.Gui)));
   public final BooleanSetting darkening = this.register(new BooleanSetting("Darkening", true, () -> this.page.is(ClientSettingModule.Page.Gui)));
   public final StringSetting notification = this.register(new StringSetting("Notification", "[Vertex-X]", () -> {
      boolean flag;
      if (this.page.getValue() == ClientSettingModule.Page.Notification) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final ColorSetting color = this.register(new ColorSetting("Color", new Color(245, 244, 109, 255), () -> {
      boolean flag;
      if (this.page.getValue() == ClientSettingModule.Page.Notification) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final EnumSetting<ClientSettingModule.Style> style = this.register(new EnumSetting<>("Style", ClientSettingModule.Style.Mio, () -> {
      boolean flag;
      if (this.page.getValue() == ClientSettingModule.Page.Notification) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting moduleToggle = this.register(new BooleanSetting("ModuleToggle", true, () -> {
      boolean flag;
      if (this.page.getValue() == ClientSettingModule.Page.Notification) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method1830());
   public final BooleanSetting onlyOne = this.register(new BooleanSetting("OnlyOne", false, () -> {
      boolean flag;
      if (this.page.getValue() == ClientSettingModule.Page.Notification && this.moduleToggle.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting toggleBanner = this.register(new BooleanSetting("ToggleBanner", true, () -> {
      boolean flag;
      if (this.page.getValue() == ClientSettingModule.Page.Notification) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method1830());
   public final EnumSetting<ClientSettingModule.BannerStyle> bannerStyle = this.register(
      new EnumSetting<>("BannerStyle", ClientSettingModule.BannerStyle.iOS, () -> {
         boolean flag;
         if (this.page.getValue() == ClientSettingModule.Page.Notification && this.toggleBanner.Fuhpk()) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      })
   );
   public final EnumSetting<ClientSettingModule.StackDir> bannerStack = this.register(
      new EnumSetting<>("BannerStack", ClientSettingModule.StackDir.Down, () -> {
         boolean flag;
         if (this.page.getValue() == ClientSettingModule.Page.Notification && this.toggleBanner.Fuhpk()) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      })
   );
   public final NumberSetting bannerFade = this.register(new NumberSetting("BannerFade", 160, 0, 1000, () -> {
      boolean flag;
      if (this.page.getValue() == ClientSettingModule.Page.Notification && this.toggleBanner.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final NumberSetting bannerHold = this.register(new NumberSetting("BannerHold", 1000, 0, 3000, () -> {
      boolean flag;
      if (this.page.getValue() == ClientSettingModule.Page.Notification && this.toggleBanner.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting bannerSound = this.register(new BooleanSetting("BannerSound", true, () -> {
      boolean flag;
      if (this.page.getValue() == ClientSettingModule.Page.Notification && this.toggleBanner.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method1830());
   public final NumberSetting bannerPitch = this.register(new NumberSetting("BannerPitch", 1.0, 0.5, 2.0, 0.05, () -> {
      boolean flag;
      if (this.page.getValue() == ClientSettingModule.Page.Notification && this.toggleBanner.Fuhpk() && this.bannerSound.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting keepHistory = this.register(new BooleanSetting("KeepHistory", true, () -> {
      boolean flag;
      if (this.page.getValue() == ClientSettingModule.Page.ChatHud) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting infiniteChat = this.register(new BooleanSetting("InfiniteChat", true, () -> {
      boolean flag;
      if (this.page.getValue() == ClientSettingModule.Page.ChatHud) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting hideIndicator = this.register(new BooleanSetting("HideIndicator", true, () -> {
      boolean flag;
      if (this.page.getValue() == ClientSettingModule.Page.ChatHud) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final NumberSetting animationTime = this.register(new NumberSetting("AnimationTime", 300, 0, 1000, () -> {
      boolean flag;
      if (this.page.getValue() == ClientSettingModule.Page.ChatHud) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final EnumSetting<Easing> ease = this.register(new EnumSetting<>("Ease", Easing.CubicInOut, () -> {
      boolean flag;
      if (this.page.getValue() == ClientSettingModule.Page.ChatHud) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final NumberSetting offset = this.register(new NumberSetting("Offset", -40, -200, 100, () -> {
      boolean flag;
      if (this.page.getValue() == ClientSettingModule.Page.ChatHud) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting fade = this.register(new BooleanSetting("Fade", true, () -> {
      boolean flag;
      if (this.page.getValue() == ClientSettingModule.Page.ChatHud) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));

   public ClientSettingModule() {
      super("ClientSetting", ClientModule.Category.Client);
      this.setLocalizedName("客户端设置");
      INSTANCE = this;
   }

   public boolean method1490() {
      boolean flag;
      if (this.isEnabled() && this.blockTickNausea.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public boolean method1491() {
      boolean flag;
      if (this.isEnabled() && this.hotbarAnim.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   @Override
   public void enable() {
      this.enabled = true;
   }

   @Override
   public void disable() {
      this.enabled = true;
   }

   @Override
   public boolean isEnabled() {
      return true;
   }

   public enum BannerStyle {
      iOS,
      Classic;
   }

   public enum Page {
      Game,
      Gui,
      Misc,
      Notification,
      ChatHud;
   }

   public enum StackDir {
      Down,
      Up;
   }

   public enum Style {
      Mio,
      Debug,
      Lowercase,
      Normal,
      Future,
      Earth,
      Moon,
      Melon,
      Chinese,
      None;
   }
}
