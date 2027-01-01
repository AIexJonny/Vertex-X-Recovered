package dev.asahikawa.recovered;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.hud.Armor;
import dev.asahikawa.recovered.hud.ChatBlur;
import dev.asahikawa.recovered.hud.Coords;
import dev.asahikawa.recovered.hud.Direction;
import dev.asahikawa.recovered.hud.EntityList;
import dev.asahikawa.recovered.hud.InfoList;
import dev.asahikawa.recovered.hud.Inventory;
import dev.asahikawa.recovered.hud.Items;
import dev.asahikawa.recovered.hud.ModuleList;
import dev.asahikawa.recovered.hud.Navigator;
import dev.asahikawa.recovered.hud.RegearBox;
import dev.asahikawa.recovered.hud.TextRadarHud;
import dev.asahikawa.recovered.hud.Totems;
import dev.asahikawa.recovered.hud.Watermark;
import dev.asahikawa.recovered.hud.Welcomer;
import dev.asahikawa.recovered.module.AirPlaceModule;
import dev.asahikawa.recovered.module.AmbienceModule;
import dev.asahikawa.recovered.module.AntiCheatModule;
import dev.asahikawa.recovered.module.AntiCobwebModule;
import dev.asahikawa.recovered.module.AntiCrawlModule;
import dev.asahikawa.recovered.module.AntiEffectsModule;
import dev.asahikawa.recovered.module.AntiHungerModule;
import dev.asahikawa.recovered.module.AntiPhaseModule;
import dev.asahikawa.recovered.module.AntiRegearModule;
import dev.asahikawa.recovered.module.AntiRegearPlusModule;
import dev.asahikawa.recovered.module.AntiSlowFallingModule;
import dev.asahikawa.recovered.module.AntiVoidModule;
import dev.asahikawa.recovered.module.AntiWeakModule;
import dev.asahikawa.recovered.module.AspectRatioModule;
import dev.asahikawa.recovered.module.AuraModule;
import dev.asahikawa.recovered.module.AutoAnchorModule;
import dev.asahikawa.recovered.module.AutoArmorModule;
import dev.asahikawa.recovered.module.AutoCrystalModule;
import dev.asahikawa.recovered.module.AutoEZModule;
import dev.asahikawa.recovered.module.AutoGoingModule;
import dev.asahikawa.recovered.module.AutoKitModule;
import dev.asahikawa.recovered.module.AutoLevitationModule;
import dev.asahikawa.recovered.module.AutoLogModule;
import dev.asahikawa.recovered.module.AutoMendModule;
import dev.asahikawa.recovered.module.AutoNavigateModule;
import dev.asahikawa.recovered.module.AutoPearlModule;
import dev.asahikawa.recovered.module.AutoPotModule;
import dev.asahikawa.recovered.module.AutoPushModule;
import dev.asahikawa.recovered.module.AutoReconnectModule;
import dev.asahikawa.recovered.module.AutoRegearPlusModule;
import dev.asahikawa.recovered.module.AutoRotateModule;
import dev.asahikawa.recovered.module.AutoStringModule;
import dev.asahikawa.recovered.module.AutoToolModule;
import dev.asahikawa.recovered.module.AutoTrapDoorModule;
import dev.asahikawa.recovered.module.AutoTrapModule;
import dev.asahikawa.recovered.module.AutoWalkModule;
import dev.asahikawa.recovered.module.AutoWebModule;
import dev.asahikawa.recovered.module.BaritoneModule;
import dev.asahikawa.recovered.module.BedCrafterModule;
import dev.asahikawa.recovered.module.BlinkModule;
import dev.asahikawa.recovered.module.BlockStrafeModule;
import dev.asahikawa.recovered.module.BlockerModule;
import dev.asahikawa.recovered.module.BreakESPModule;
import dev.asahikawa.recovered.module.BreakerModule;
import dev.asahikawa.recovered.module.BurrowModule;
import dev.asahikawa.recovered.module.CameraClipModule;
import dev.asahikawa.recovered.module.CevBreakerModule;
import dev.asahikawa.recovered.module.ChamsModule;
import dev.asahikawa.recovered.module.ChatAppendModule;
import dev.asahikawa.recovered.module.ChorusControlModule;
import dev.asahikawa.recovered.module.ChunkESPModule;
import dev.asahikawa.recovered.module.ClickGuiModule;
import dev.asahikawa.recovered.module.ClientSettingModule;
import dev.asahikawa.recovered.module.ClipModule;
import dev.asahikawa.recovered.module.CriticalsModule;
import dev.asahikawa.recovered.module.CrosshairModule;
import dev.asahikawa.recovered.module.DonkeyTageModule;
import dev.asahikawa.recovered.module.ESPModule;
import dev.asahikawa.recovered.module.ElytraFlyMinusModule;
import dev.asahikawa.recovered.module.ElytraFlyModule;
import dev.asahikawa.recovered.module.ElytraFlyPlusModule;
import dev.asahikawa.recovered.module.EntityControlModule;
import dev.asahikawa.recovered.module.ExtraTabModule;
import dev.asahikawa.recovered.module.FakeFPSModule;
import dev.asahikawa.recovered.module.FakePlayerModule;
import dev.asahikawa.recovered.module.FastEatModule;
import dev.asahikawa.recovered.module.FastFallModule;
import dev.asahikawa.recovered.module.FastSwimModule;
import dev.asahikawa.recovered.module.FastWebModule;
import dev.asahikawa.recovered.module.FlattenModule;
import dev.asahikawa.recovered.module.FlyModule;
import dev.asahikawa.recovered.module.FollowerModule;
import dev.asahikawa.recovered.module.FontsModule;
import dev.asahikawa.recovered.module.FovModule;
import dev.asahikawa.recovered.module.FreeLookModule;
import dev.asahikawa.recovered.module.FreecamModule;
import dev.asahikawa.recovered.module.FriendModule;
import dev.asahikawa.recovered.module.FriendReplyModule;
import dev.asahikawa.recovered.module.HUDModule;
import dev.asahikawa.recovered.module.HighJumpPlusModule;
import dev.asahikawa.recovered.module.HighLightModule;
import dev.asahikawa.recovered.module.HoleESPModule;
import dev.asahikawa.recovered.module.HoleFillerModule;
import dev.asahikawa.recovered.module.HoleSnapModule;
import dev.asahikawa.recovered.module.HoverSoundModule;
import dev.asahikawa.recovered.module.IMBlockerModule;
import dev.asahikawa.recovered.module.IQBoostModule;
import dev.asahikawa.recovered.module.InteractTweaksModule;
import dev.asahikawa.recovered.module.KillEffectModule;
import dev.asahikawa.recovered.module.LavaFillerModule;
import dev.asahikawa.recovered.module.LiquidGlassModule;
import dev.asahikawa.recovered.module.LogoutSpotsModule;
import dev.asahikawa.recovered.module.LongJumpPlusModule;
import dev.asahikawa.recovered.module.LowInputLatencyModule;
import dev.asahikawa.recovered.module.MaceAuraModule;
import dev.asahikawa.recovered.module.MaceEffectModule;
import dev.asahikawa.recovered.module.MainOffhandModule;
import dev.asahikawa.recovered.module.MotionBlurModule;
import dev.asahikawa.recovered.module.MotionCameraModule;
import dev.asahikawa.recovered.module.MovementSyncModule;
import dev.asahikawa.recovered.module.NameTagsModule;
import dev.asahikawa.recovered.module.NoFallModule;
import dev.asahikawa.recovered.module.NoGlintModule;
import dev.asahikawa.recovered.module.NoJumpDelayModule;
import dev.asahikawa.recovered.module.NoRenderModule;
import dev.asahikawa.recovered.module.NoResourcePackModule;
import dev.asahikawa.recovered.module.NoSlowModule;
import dev.asahikawa.recovered.module.NoSoundModule;
import dev.asahikawa.recovered.module.NoTerrainScreenModule;
import dev.asahikawa.recovered.module.NukerModule;
import dev.asahikawa.recovered.module.OffhandModule;
import dev.asahikawa.recovered.module.OneclickDiscardModule;
import dev.asahikawa.recovered.module.POPEZModule;
import dev.asahikawa.recovered.module.PacketEatModule;
import dev.asahikawa.recovered.module.PacketLoggerModule;
import dev.asahikawa.recovered.module.PacketMineModule;
import dev.asahikawa.recovered.module.PanicModule;
import dev.asahikawa.recovered.module.PearlPredictModule;
import dev.asahikawa.recovered.module.PhaseESPModule;
import dev.asahikawa.recovered.module.PhaseModule;
import dev.asahikawa.recovered.module.PistonCrystalModule;
import dev.asahikawa.recovered.module.PlaceRenderModule;
import dev.asahikawa.recovered.module.PopChamsModule;
import dev.asahikawa.recovered.module.ProjectionModule;
import dev.asahikawa.recovered.module.PunctuationModule;
import dev.asahikawa.recovered.module.QuiverModule;
import dev.asahikawa.recovered.module.ReplenishModule;
import dev.asahikawa.recovered.module.RocketExtendModule;
import dev.asahikawa.recovered.module.SafeWalkModule;
import dev.asahikawa.recovered.module.ScaffoldModule;
import dev.asahikawa.recovered.module.SelfTrapModule;
import dev.asahikawa.recovered.module.ShaderModule;
import dev.asahikawa.recovered.module.ShulkerViewerModule;
import dev.asahikawa.recovered.module.SkinFlickerModule;
import dev.asahikawa.recovered.module.SkyboxModule;
import dev.asahikawa.recovered.module.SorterModule;
import dev.asahikawa.recovered.module.SpeedModule;
import dev.asahikawa.recovered.module.SprintModule;
import dev.asahikawa.recovered.module.StepModule;
import dev.asahikawa.recovered.module.StrafeModule;
import dev.asahikawa.recovered.module.SurroundModule;
import dev.asahikawa.recovered.module.SyncBlockSpeedModule;
import dev.asahikawa.recovered.module.TPLowerBedrockModule;
import dev.asahikawa.recovered.module.TargetESPModule;
import dev.asahikawa.recovered.module.TargetFollowModule;
import dev.asahikawa.recovered.module.TeleportLoggerModule;
import dev.asahikawa.recovered.module.TextRadarModule;
import dev.asahikawa.recovered.module.TimerModule;
import dev.asahikawa.recovered.module.TipsModule;
import dev.asahikawa.recovered.module.TotemParticleModule;
import dev.asahikawa.recovered.module.TracersModule;
import dev.asahikawa.recovered.module.TrajectoriesModule;
import dev.asahikawa.recovered.module.TwoDESPModule;
import dev.asahikawa.recovered.module.VClipModule;
import dev.asahikawa.recovered.module.VelocityModule;
import dev.asahikawa.recovered.module.ViewModelModule;
import dev.asahikawa.recovered.module.WindChargeMaceModule;
import dev.asahikawa.recovered.module.XCarryModule;
import dev.asahikawa.recovered.module.XrayModule;
import dev.asahikawa.recovered.module.YawModule;
import dev.asahikawa.recovered.module.ZoomModule;
import dev.asahikawa.recovered.other.DrawUtil;
import dev.asahikawa.recovered.other.FontManager;
import dev.asahikawa.recovered.other.Type031;
import dev.asahikawa.recovered.other.Type072;
import dev.asahikawa.recovered.other.Type080;
import java.awt.Color;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import org.lwjgl.opengl.GL11;

public class ModuleManager implements ClientAccess {
   private final ArrayList<ClientModule> modules = new ArrayList<>();
   private final ArrayList<ClientModule> field_2Pm0bNm3 = new ArrayList<>();
   private final ArrayList<ClientModule> UfTZdRA = new ArrayList<>();
   private final ArrayList<ModuleManager.ToggleBanner> field_7y98Ycl80 = new ArrayList<>();
   private boolean Zph4GE3U = false;
   private boolean field_3JJVoUKV = false;

   public ArrayList<ClientModule> getModules() {
      return this.modules;
   }

   public ModuleManager() {
      this.initializeModules();
   }

   public void initializeModules() {
      if (PathingHelper.field_2UzO) {
         this.addModule(new BaritoneModule());
      }

      this.addModule(new PanicModule());
      this.addModule(new AutoKitModule());
      this.addModule(new FontsModule());
      this.addModule(new HoverSoundModule());
      this.addModule(new NoTerrainScreenModule());
      this.addModule(new AutoCrystalModule());
      this.addModule(new AmbienceModule());
      this.addModule(new AntiHungerModule());
      this.addModule(new AntiSlowFallingModule());
      this.addModule(new AntiVoidModule());
      this.addModule(new AutoWalkModule());
      this.addModule(new AutoGoingModule());
      this.addModule(new AutoNavigateModule());
      this.addModule(new TPLowerBedrockModule());
      this.addModule(new VClipModule());
      this.addModule(new ExtraTabModule());
      this.addModule(new AntiWeakModule());
      this.addModule(new BedCrafterModule());
      this.addModule(new FriendModule());
      this.addModule(new FriendReplyModule());
      this.addModule(new AspectRatioModule());
      this.addModule(new ChunkESPModule());
      this.addModule(new AuraModule());
      this.addModule(new PistonCrystalModule());
      this.addModule(new AutoAnchorModule());
      this.addModule(new PhaseESPModule());
      this.addModule(new AutoArmorModule());
      if (!RegistrationChecks.method1844(ConfigManager.gZ0H046R, Frog.token) || !ReleaseChecks.method1845(Frog.token)) {
         PrintStream printstream3 = System.err;
         boolean flag8 = RegistrationChecks.method1844(ConfigManager.gZ0H046R, Frog.token);
         boolean flag9 = ReleaseChecks.method1845(Frog.token);
         PrintStream printstream2;
         boolean flag6;
         boolean flag7;
         int j;
         if (Frog.token == null) {
            boolean flag3 = flag9;
            boolean flag2 = flag8;
            PrintStream printstream = printstream3;
            j = -1;
            flag7 = flag3;
            flag6 = flag2;
            printstream2 = printstream;
         } else {
            boolean flag5 = flag9;
            boolean flag4 = flag8;
            PrintStream printstream1 = printstream3;
            j = Frog.token.length();
            flag7 = flag5;
            flag6 = flag4;
            printstream2 = printstream1;
         }

         int i = j;
         boolean flag1 = flag7;
         boolean flag = flag6;
         printstream2.println("[Vertex-Auth] module-table reject seal=" + flag + " sig=" + flag1 + " tokenLen=" + i);
         System.err.flush();
         throw new IllegalStateException("Module table verification failed");
      }

      if (!AuthChecks.method1846()) {
         System.err.println("[Vertex-Auth] not-authenticated at module table");
         System.err.flush();
         throw new IllegalStateException("Authentication failed");
      }

      this.addModule(new BreakerModule());
      this.addModule(new AutoLogModule());
      this.addModule(new AutoEZModule());
      this.addModule(new POPEZModule());
      this.addModule(new DonkeyTageModule());
      this.addModule(new SelfTrapModule());
      this.addModule(new SorterModule());
      this.addModule(new AutoMendModule());
      this.addModule(new AutoPotModule());
      this.addModule(new AutoPushModule());
      this.addModule(new OffhandModule());
      this.addModule(new NukerModule());
      this.addModule(new AutoTrapModule());
      this.addModule(new AutoTrapDoorModule());
      this.addModule(new AutoStringModule());
      this.addModule(new AutoWebModule());
      this.addModule(new MaceAuraModule());
      this.addModule(new BlinkModule());
      this.addModule(new ChorusControlModule());
      this.addModule(new BlockStrafeModule());
      this.addModule(new FastSwimModule());
      this.addModule(new BlockerModule());
      this.addModule(new QuiverModule());
      this.addModule(new BreakESPModule());
      this.addModule(new BurrowModule());
      this.addModule(new PunctuationModule());
      this.addModule(new WindChargeMaceModule());
      this.addModule(new CameraClipModule());
      this.addModule(new ChatAppendModule());
      this.addModule(new ClickGuiModule());
      this.addModule(new AutoRegearPlusModule());
      this.addModule(new LavaFillerModule());
      this.addModule(new AntiPhaseModule());
      this.addModule(new ClipModule());
      this.addModule(new AntiCheatModule());
      this.addModule(new LowInputLatencyModule());
      this.addModule(new IMBlockerModule());
      this.addModule(new FovModule());
      this.addModule(new CriticalsModule());
      this.addModule(new CevBreakerModule());
      this.addModule(new CrosshairModule());
      this.addModule(new ChamsModule());
      this.addModule(new LiquidGlassModule());
      this.addModule(new AutoReconnectModule());
      this.addModule(new ESPModule());
      this.addModule(new HoleESPModule());
      this.addModule(new TracersModule());
      this.addModule(new MovementSyncModule());
      this.addModule(new ElytraFlyModule());
      this.addModule(new ElytraFlyMinusModule());
      this.addModule(new ElytraFlyPlusModule());
      this.addModule(new AutoLevitationModule());
      this.addModule(new TargetFollowModule());
      this.addModule(new PacketLoggerModule());
      this.addModule(new TeleportLoggerModule());
      this.addModule(new SkinFlickerModule());
      this.addModule(new EntityControlModule());
      this.addModule(new NameTagsModule());
      this.addModule(new ShulkerViewerModule());
      this.addModule(new FakePlayerModule());
      this.addModule(new FakeFPSModule());
      this.addModule(new MotionCameraModule());
      this.addModule(new MotionBlurModule());
      this.addModule(new HighLightModule());
      this.addModule(new FastFallModule());
      this.addModule(new FastWebModule());
      this.addModule(new SyncBlockSpeedModule());
      this.addModule(new FlattenModule());
      this.addModule(new FlyModule());
      this.addModule(new HighJumpPlusModule());
      this.addModule(new LongJumpPlusModule());
      this.addModule(new YawModule());
      this.addModule(new FreecamModule());
      this.addModule(new FreeLookModule());
      this.addModule(new AutoRotateModule());
      this.addModule(new TimerModule());
      this.addModule(new TipsModule());
      this.addModule(new ClientSettingModule());
      this.addModule(new TextRadarModule());
      this.addModule(new HUDModule());
      this.addModule(new Armor());
      this.addModule(new Watermark());
      this.addModule(new InfoList());
      this.addModule(new ModuleList());
      this.addModule(new Coords());
      this.addModule(new Items());
      this.addModule(new Totems());
      this.addModule(new Direction());
      this.addModule(new Welcomer());
      this.addModule(new Inventory());
      this.addModule(new EntityList());
      this.addModule(new TextRadarHud());
      this.addModule(new Navigator());
      this.addModule(new RegearBox());
      this.addModule(new ChatBlur());
      this.addModule(new NoResourcePackModule());
      this.addModule(new RocketExtendModule());
      this.addModule(new HoleFillerModule());
      this.addModule(new FollowerModule());
      this.addModule(new IQBoostModule());
      this.addModule(new HoleSnapModule());
      this.addModule(new LogoutSpotsModule());
      this.addModule(new AutoToolModule());
      this.addModule(new TrajectoriesModule());
      this.addModule(new PearlPredictModule());
      this.addModule(new KillEffectModule());
      this.addModule(new AutoPearlModule());
      this.addModule(new AntiEffectsModule());
      this.addModule(new NoFallModule());
      this.addModule(new OneclickDiscardModule());
      this.addModule(new NoGlintModule());
      this.addModule(new NoRenderModule());
      this.addModule(new NoSlowModule());
      this.addModule(new NoSoundModule());
      this.addModule(new AirPlaceModule());
      this.addModule(new XrayModule());
      this.addModule(new PacketEatModule());
      this.addModule(new PacketMineModule());
      this.addModule(new PhaseModule());
      this.addModule(new PlaceRenderModule());
      this.addModule(new ProjectionModule());
      this.addModule(new FastEatModule());
      this.addModule(new InteractTweaksModule());
      this.addModule(new MainOffhandModule());
      this.addModule(new PopChamsModule());
      this.addModule(new ReplenishModule());
      this.addModule(new ScaffoldModule());
      this.addModule(new ShaderModule());
      this.addModule(new SkyboxModule());
      this.addModule(new AntiCrawlModule());
      this.addModule(new AntiCobwebModule());
      this.addModule(new AntiRegearModule());
      this.addModule(new AntiRegearPlusModule());
      this.addModule(new SafeWalkModule());
      this.addModule(new NoJumpDelayModule());
      this.addModule(new SpeedModule());
      this.addModule(new SprintModule());
      this.addModule(new StrafeModule());
      this.addModule(new StepModule());
      this.addModule(new SurroundModule());
      this.addModule(new TotemParticleModule());
      this.addModule(new MaceEffectModule());
      this.addModule(new VelocityModule());
      this.addModule(new ViewModelModule());
      this.addModule(new XCarryModule());
      this.addModule(new ZoomModule());
      this.addModule(new TwoDESPModule());
      this.addModule(new TargetESPModule());
      this.modules.sort(Comparator.comparing(NamedFeature::getName));
      this.field_2Pm0bNm3.sort(Comparator.comparing(NamedFeature::getName));
      this.UfTZdRA.sort(Comparator.comparing(NamedFeature::getName));
   }

   public void method1408(int var1) {
      if (var1 != -1 && var1 != 0) {
         byte b0 = 0;
         int i = var1;
         this.method1331((long)i << 32 | b0 & 4294967295L);
      }
   }

   public void method694(int var1) {
      if (var1 != -1 && var1 != 0) {
         byte b0 = 1;
         int i = var1;
         this.method1331((long)i << 32 | b0 & 4294967295L);
      }
   }

   private void method1331(long var1) {
      int j = (int)(var1 >> 32);
      int var2 = (int)var1;
      int i = j;

      for (ClientModule clientmodule : this.modules) {
         KeybindSetting keybindsetting = clientmodule.getBind();
         if (keybindsetting.getKey() == i) {
            if (var2 != 0 && mc.currentScreen == null) {
               clientmodule.toggle();
               keybindsetting.field_7FYb = true;
            } else if (var2 == 0 && keybindsetting.q3q0nmpF7() && keybindsetting.field_7FYb) {
               clientmodule.toggle();
               keybindsetting.field_7FYb = false;
            }
         }

         for (Setting setting : clientmodule.getSettings()) {
            KeybindSetting keybindsetting1;
            if (setting instanceof KeybindSetting && (keybindsetting1 = (KeybindSetting)setting).getKey() == i) {
               keybindsetting1.fre9(var2 != 0);
            }
         }
      }
   }

   public void onUpdate() {
      for (ClientModule clientmodule : this.modules) {
         if (clientmodule.isEnabled()) {
            clientmodule.onUpdate();
         }
      }
   }

   public void onTick() {
      for (ClientModule clientmodule : this.modules) {
         if (clientmodule.isEnabled()) {
            clientmodule.onTick();
         }
      }
   }

   public void render2D(DrawContext var1) {
      this.method1409(var1);
      if (this.method1410(var1)) {
         this.method1414(var1);
      }
   }

   private void method1409(DrawContext var1) {
      float f = mc.getRenderTickCounter().getTickDelta(true);

      for (ClientModule clientmodule : this.field_2Pm0bNm3) {
         if (clientmodule.isEnabled()) {
            try {
               clientmodule.onRender2D(var1, f);
            } catch (Exception exception) {
               exception.printStackTrace();
               if (ClientSettingModule.INSTANCE.debugException.getValue()) {
                  String s2 = clientmodule.getName();
                  String s1 = exception.getMessage();
                  String s = s2;
                  CommandManager.method1538("§4An error has occurred (" + s + " [onRender2D]) Message: [" + s1 + "]");
               }
            }
         }
      }
   }

   private boolean method1410(DrawContext var1) {
      try {
         Frog.EVENT_BUS.post(Type080.method1716(var1, mc.getRenderTickCounter().getTickDelta(true)));
         return true;
      } catch (Exception exception) {
         exception.printStackTrace();
         if (!ClientSettingModule.INSTANCE.debugException.getValue()) {
            return false;
         }

         String s = exception.getMessage();
         CommandManager.method1538("§4An error has occurred (Render3DEvent) Message: [" + s + "]");
         return true;
      }
   }

   public void render3D(MatrixStack var1) {
      boolean flag = this.method1411(var1);
      if (!flag) {
         List list = Frog.EVENT_BUS.csevQuG7.get(Type072.class);
         if (list == null || list.isEmpty()) {
            return;
         }

         GL11.glEnable(2848);
      }

      this.method1412(var1);
      GL11.glDisable(2848);
   }

   private boolean method1411(MatrixStack var1) {
      boolean flag = false;

      for (ClientModule clientmodule : this.UfTZdRA) {
         if (clientmodule.isEnabled()) {
            if (!flag) {
               GL11.glEnable(2848);
               flag = true;
            }

            try {
               clientmodule.onRender3D(var1);
            } catch (Exception exception) {
               exception.printStackTrace();
               if (ClientSettingModule.INSTANCE.debugException.getValue()) {
                  String s2 = clientmodule.getName();
                  String s1 = exception.getMessage();
                  String s = s2;
                  CommandManager.method1538("§4An error has occurred (" + s + " [onRender3D]) Message: [" + s1 + "]");
               }
            }
         }
      }

      return flag;
   }

   private void method1412(MatrixStack var1) {
      try {
         Frog.EVENT_BUS.post(Type072.method1610(var1, mc.getRenderTickCounter().getTickDelta(true)));
      } catch (Exception exception) {
         exception.printStackTrace();
         if (!ClientSettingModule.INSTANCE.debugException.getValue()) {
            return;
         }

         String s = exception.getMessage();
         CommandManager.method1538("§4An error has occurred (Render3DEvent) Message: [" + s + "]");
      }
   }

   public void method1413(ClientModule var1, boolean var2) {
   }

   private void method1414(DrawContext var1) {
      this.field_7y98Ycl80.clear();
   }

   private void method1415(DrawContext var1) {
      if (mc.player != null) {
         byte b0 = 14;
         int i = b0 + 2;
         int j = b0 + 92;
         byte b1 = 14;
         byte b2 = 6;
         int k = 0;

         for (StatusEffectInstance statuseffectinstance : mc.player.getStatusEffects()) {
            String s = ((StatusEffect)statuseffectinstance.getEffectType().value()).getName().getString();
            int l = statuseffectinstance.getDuration();
            int i1 = Math.max(0, l / 20);
            int j1 = i1 / 60;
            int k1 = i1 % 60;
            String s1 = String.format("%d:%02d", j1, k1);
            String s4 = s1;
            String s3 = s;
            String s2 = s3 + " " + s4;
            boolean flag = FontManager.method182();
            int i3;
            if (flag) {
               i3 = (int)FontManager.field_18LrfxnG.getWidth(s2);
            } else {
               i3 = (int)Type031.method682(s2);
            }

            int l1 = i3;
            int i2 = l1 + b2 * 2;
            int j2 = i;
            int k2 = j + k * (b1 + 4);
            short short1 = 180;
            DrawUtil.method561(var1.getMatrices(), j2, k2, i2, b1, 4.0F, new Color(255, 255, 255, short1));
            DrawUtil.method559(var1.getMatrices(), j2, k2, i2, b1, 4.0F, new Color(220, 224, 230, 160), 48);
            int l2 = j2 + b2;
            double d4 = k2;
            float f4 = b1;
            double d3;
            float f2;
            float f3;
            if (flag) {
               float f = f4;
               double d1 = d4;
               f3 = FontManager.field_18LrfxnG.getFontHeight();
               f2 = f;
               d3 = d1;
            } else {
               float f1 = f4;
               double d2 = d4;
               f3 = Type031.method656();
               f2 = f1;
               d3 = d2;
            }

            double d0 = d3 + (f2 - f3) / 2.0;
            Type031.method686(var1, s2, l2, d0, new Color(30, 30, 30).getRGB(), flag);
            if (++k >= 5) {
               break;
            }
         }
      }
   }

   private void method1416(DrawContext var1) {
   }

   private String method1417(int var1) {
      int i = Math.max(0, var1 / 20);
      int j = i / 60;
      int k = i % 60;
      return String.format("%d:%02d", j, k);
   }

   private ClientModule method1418(String var1) {
      for (ClientModule clientmodule : this.modules) {
         if (clientmodule.getDisplayName().equalsIgnoreCase(var1) || clientmodule.getName().equalsIgnoreCase(var1)) {
            return clientmodule;
         }
      }

      return null;
   }

   public void addModule(ClientModule var1) {
      this.modules.add(var1);
      if (method1419(var1, "onRender2D", DrawContext.class, float.class)) {
         this.field_2Pm0bNm3.add(var1);
      }

      if (method1419(var1, "onRender3D", MatrixStack.class)) {
         this.UfTZdRA.add(var1);
      }
   }

   private static boolean method1419(ClientModule var0, String var1, Class<?>... var2) {
      try {
         return var0.getClass().getMethod(var1, var2).getDeclaringClass() != ClientModule.class;
      } catch (NoSuchMethodException | SecurityException nosuchmethodexception) {
         return true;
      }
   }

   public ClientModule getModule(String var1) {
      for (ClientModule clientmodule : this.modules) {
         if (clientmodule.getName().equalsIgnoreCase(var1)) {
            return clientmodule;
         }
      }

      return null;
   }

   private static class ToggleBanner {
      public final String AIlPFfD1;
      public final boolean rd92li4;
      public final long yKkF0B7;

      public ToggleBanner(String var1, boolean var2, long var3) {
         this.AIlPFfD1 = var1;
         this.rd92li4 = var2;
         this.yKkF0B7 = var3;
      }
   }
}
