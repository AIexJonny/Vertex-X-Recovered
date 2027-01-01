package dev.asahikawa.asm.mixins;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientEvent;
import dev.asahikawa.recovered.CommandManager;
import dev.asahikawa.recovered.ShaderManager;
import dev.asahikawa.recovered.module.ClientSettingModule;
import dev.asahikawa.recovered.module.InteractTweaksModule;
import dev.asahikawa.recovered.other.AttackEvent;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.DisconnectEvent;
import dev.asahikawa.recovered.other.DrawUtil;
import dev.asahikawa.recovered.other.FontManager;
import dev.asahikawa.recovered.other.Record055;
import dev.asahikawa.recovered.other.ScreenChangeEvent;
import java.awt.Color;
import net.minecraft.SharedConstants;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.RunArgs;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.screen.DownloadingTerrainScreen;
import net.minecraft.client.gui.screen.ProgressScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.thread.ReentrantThreadExecutor;
import org.ladysnake.satin.api.managed.ManagedShaderEffect;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
public abstract class MixinMinecraftClient extends ReentrantThreadExecutor<Runnable> {
   @Shadow
   @Final
   public InGameHud inGameHud;
   @Shadow
   public int attackCooldown;
   @Shadow
   public ClientPlayerEntity player;
   @Shadow
   public HitResult crosshairTarget;
   @Shadow
   public ClientPlayerInteractionManager interactionManager;
   @Final
   @Shadow
   public ParticleManager particleManager;
   @Shadow
   public ClientWorld world;
   @Shadow
   private IntegratedServer server;
   @Shadow
   public Screen currentScreen;
   @Shadow
   @Final
   private Window window;
   @Unique
   private static long FrogStartTs = 0L;
   @Unique
   private boolean frogVsyncOverridden;

   public MixinMinecraftClient(String var1) {
      super(var1);
   }

   @Inject(method = "onResolutionChanged", at = @At("TAIL"))
   private void captureResize(CallbackInfo var1) {
      Frog.EVENT_BUS.post(new Record055(this.window));
   }

   @Inject(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/util/Window;swapBuffers()V"))
   private void frogUpdateVsync(CallbackInfo var1) {
      MinecraftClient minecraftclient = (MinecraftClient)(Object)this;
      boolean flag = (Boolean)minecraftclient.options.getEnableVsync().getValue();
      boolean flag1 = flag
         && this.world != null
         && this.player != null
         && minecraftclient.isWindowFocused()
         && ClientSettingModule.INSTANCE != null
         && ClientSettingModule.INSTANCE.fuckFPSLimit.getValue();
      if (flag1 != this.frogVsyncOverridden) {
         this.window.setVsync(flag && !flag1);
         this.frogVsyncOverridden = flag1;
      }
   }

   @Redirect(method = "render", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderSystem;limitDisplayFPS(I)V"), require = 0)
   public void fpsHook(int var1) {
      if (ClientSettingModule.INSTANCE == null || !ClientSettingModule.INSTANCE.fuckFPSLimit.getValue()) {
         RenderSystem.limitDisplayFPS(var1);
      }
   }

   @Inject(method = "<init>", at = @At("TAIL"))
   void postWindowInit(RunArgs var1, CallbackInfo var2) {
      FontManager.method184();
      FrogStartTs = System.currentTimeMillis();
   }

   @Inject(method = "setScreen", at = @At("HEAD"), cancellable = true)
   private void onSetScreen(Screen var1, CallbackInfo var2) {
      if (Frog.EVENT_BUS != null) {
         ScreenChangeEvent screenchangeevent = ScreenChangeEvent.method1685(var1);
         Frog.EVENT_BUS.post(screenchangeevent);
         if (screenchangeevent.isCancelled()) {
            var2.cancel();
         }
      }
   }

   @Inject(method = "render", at = @At("TAIL"))
   private void frogMagentaOverlay(CallbackInfo var1) {
      Screen screen = this.currentScreen;
      if (screen != null) {
         boolean flag1 = screen instanceof TitleScreen;
         boolean flag = screen instanceof ProgressScreen || screen instanceof DownloadingTerrainScreen || screen instanceof ConnectScreen;
         if (flag1 || flag) {
            if (!Frog.SHADER.method1102()) {
               float f4 = this.window.getScaledWidth();
               float f5 = this.window.getScaledHeight();
               float f6 = (float)(System.currentTimeMillis() % 100000L) / 1000.0F;
               ManagedShaderEffect managedshadereffect = Frog.SHADER.method1073(ShaderManager.Shader.Gradient);
               managedshadereffect.setUniformValue("alpha2", 0.85F);
               managedshadereffect.setUniformValue("rgb", 0.78F, 0.05F, 0.59F);
               managedshadereffect.setUniformValue("rgb1", 0.56F, 0.06F, 0.68F);
               managedshadereffect.setUniformValue("rgb2", 0.93F, 0.12F, 0.63F);
               managedshadereffect.setUniformValue("rgb3", 0.64F, 0.0F, 0.64F);
               managedshadereffect.setUniformValue("step", 180.0F);
               managedshadereffect.setUniformValue("radius", 2.0F);
               managedshadereffect.setUniformValue("quality", 1.0F);
               managedshadereffect.setUniformValue("divider", 150.0F);
               managedshadereffect.setUniformValue("maxSample", 10.0F);
               managedshadereffect.setUniformValue("resolution", f4, f5);
               managedshadereffect.setUniformValue("time", f6 * 300.0F);
               managedshadereffect.render(((MinecraftClient)(Object)this).getRenderTickCounter().getTickDelta(true));
               MatrixStack matrixstack = new MatrixStack();
               f4 = this.window.getScaledWidth();
               f5 = this.window.getScaledHeight();
               long i = System.currentTimeMillis();
               long j = i - FrogStartTs;
               if (j < 2400L) {
                  float f17 = Math.max(0.0F, Math.min(1.0F, (float)j / 2400.0F));
                  int j1 = (int)(180.0 * Math.sin(f17 * Math.PI));
                  Color color = new Color(28, 60, 110, j1);
                  Color color1 = new Color(190, 50, 160, j1);
                  DrawUtil.method546(matrixstack, 0.0F, 0.0F, f4, f5, color, color1);
                  float f18 = Math.min(f4, f5) * (0.12F + 0.18F * f17);
                  DrawUtil.method557(matrixstack, f4 / 2.0F, f5 / 2.0F, f18, new Color(255, 255, 255, (int)(70.0F * f17)), 80);
                  DrawUtil.method557(matrixstack, f4 / 2.0F, f5 / 2.0F, f18 * 1.2F, new Color(120, 220, 255, (int)(50.0F * f17)), 80);
               } else {
                  float f7 = (float)(i % 6000L) / 6000.0F;
                  float f8 = 0.523599F;
                  float f9 = (float)Math.tan(f8) * f5;
                  float f10 = -f5;
                  float f11 = 28.0F;
                  float f12 = f7 * f11 * 5.2F;
                  int k = new Color(230, 60, 170, 64).getRGB();
                  int l = new Color(160, 40, 130, 48).getRGB();
                  int i1 = new Color(255, 255, 255, 42).getRGB();

                  for (float f3 = f10; f3 < f4; f3 += f11) {
                     float f2 = f3 + f12;
                     DrawUtil.method548(matrixstack, f2, 0.0F, f2 + f9, f5, k);
                     float f1 = f2 + f9 * 0.25F;
                     float f = f5 * 0.25F;
                     DrawUtil.method557(matrixstack, f1, f, 2.5F, new Color(i1, true), 32);
                  }

                  for (float f16 = f10 + f11 / 2.0F; f16 < f4; f16 += f11) {
                     float f15 = f16 + f12 * 0.85F;
                     DrawUtil.method548(matrixstack, f15, 0.0F, f15 + f9, f5, l);
                     float f14 = f15 + f9 * 0.65F;
                     float f13 = f5 * 0.6F;
                     DrawUtil.method557(matrixstack, f14, f13, 2.0F, new Color(i1, true), 28);
                  }
               }
            }
         }
      }
   }

   @Inject(
      method = "doAttack",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/hit/HitResult;getType()Lnet/minecraft/util/hit/HitResult$Type;", shift = Shift.BEFORE)
   )
   public void onAttack(CallbackInfoReturnable<Boolean> var1) {
      Frog.EVENT_BUS.post(AttackEvent.method173());
   }

   @Inject(
      method = "doAttack",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;swingHand(Lnet/minecraft/util/Hand;)V", shift = Shift.AFTER)
   )
   public void onAttackPost(CallbackInfoReturnable<Boolean> var1) {
      if (Frog.EVENT_BUS != null) {
         Frog.EVENT_BUS.post(AttackEvent.method174());
      }
   }

   @Inject(method = "doAttack", at = @At("HEAD"), cancellable = true)
   public void doAttackHook(CallbackInfoReturnable<Boolean> var1) {
      if (Frog.EVENT_BUS != null) {
         AttackEvent attackevent = new AttackEvent();
         Frog.EVENT_BUS.post(attackevent);
         if (attackevent.isCancelled()) {
            var1.setReturnValue(false);
         }
      }
   }

   @Inject(method = "disconnect(Lnet/minecraft/client/gui/screen/Screen;)V", at = @At("HEAD"))
   private void onDisconnect(Screen var1, CallbackInfo var2) {
      if (Frog.EVENT_BUS != null) {
         Frog.EVENT_BUS.post(DisconnectEvent.INSTANCE);
      }

      if (Frog.MODULE != null) {
         Frog.MODULE.onTick();
      }

      if (Frog.loaded) {
         Frog.save();
      }
   }

   @Inject(method = "disconnect(Lnet/minecraft/client/gui/screen/Screen;)V", at = @At("HEAD"))
   private void clearTitleMixin(Screen var1, CallbackInfo var2) {
      if (ClientSettingModule.INSTANCE.titleFix.getValue()) {
         this.inGameHud.clearTitle();
         this.inGameHud.setDefaultTitleFade();
      }
   }

   @Inject(method = "handleBlockBreaking", at = @At("HEAD"), cancellable = true)
   private void handleBlockBreaking(boolean var1, CallbackInfo var2) {
      if (this.attackCooldown <= 0 && this.player.isUsingItem() && InteractTweaksModule.INSTANCE.cod4MYvz2()) {
         if (var1 && this.crosshairTarget != null && this.crosshairTarget.getType() == Type.BLOCK) {
            BlockHitResult blockhitresult = (BlockHitResult)this.crosshairTarget;
            BlockPos blockpos = blockhitresult.getBlockPos();
            Direction direction;
            if (!this.world.getBlockState(blockpos).isAir()
               && this.interactionManager.updateBlockBreakingProgress(blockpos, direction = blockhitresult.getSide())) {
               this.particleManager.addBlockBreakingParticles(blockpos, direction);
               this.player.swingHand(Hand.MAIN_HAND);
            }
         } else {
            this.interactionManager.cancelBlockBreaking();
         }

         var2.cancel();
      }
   }

   @Inject(at = @At("HEAD"), method = "tick()V")
   public void tickHead(CallbackInfo var1) {
      try {
         if (Frog.EVENT_BUS != null) {
            Frog.EVENT_BUS.post(ClientTickEvent.method1016(ClientEvent.Stage.Pre));
         }
      } catch (Exception exception) {
         exception.printStackTrace();
         if (ClientSettingModule.INSTANCE.debugException.getValue()) {
            CommandManager.method1538("§4An error has occurred (MinecraftClient.tick() [HEAD]) Message: [" + exception.getMessage() + "]");
         }
      }
   }

   @Inject(at = @At("TAIL"), method = "tick()V")
   public void tickTail(CallbackInfo var1) {
      try {
         if (Frog.EVENT_BUS != null) {
            Frog.EVENT_BUS.post(ClientTickEvent.method1016(ClientEvent.Stage.Post));
         }
      } catch (Exception exception) {
         exception.printStackTrace();
         if (ClientSettingModule.INSTANCE.debugException.getValue()) {
            CommandManager.method1538("§4An error has occurred (MinecraftClient.tick() [TAIL]) Message: [" + exception.getMessage() + "]");
         }
      }
   }

   @Inject(method = "stop", at = @At("HEAD"))
   private void onStop(CallbackInfo var1) {
      if (Frog.loaded) {
         Frog.save();
      }
   }

   @Overwrite
   private String getWindowTitle() {
      if (ClientSettingModule.INSTANCE == null) {
         return "Vertex-X: Loading..";
      }

      if (ClientSettingModule.INSTANCE.titleOverride.getValue()) {
         return ClientSettingModule.INSTANCE.windowTitle.getValue();
      }

      StringBuilder stringbuilder = new StringBuilder("Vertex-X");
      stringbuilder.append(" ");
      stringbuilder.append(SharedConstants.getGameVersion().getName());
      ClientPlayNetworkHandler clientplaynetworkhandler = this.getNetworkHandler();
      if (clientplaynetworkhandler != null && clientplaynetworkhandler.getConnection().isOpen()) {
         stringbuilder.append(" - ");
         ServerInfo serverinfo = this.getCurrentServerEntry();
         if (this.server != null && !this.server.isRemote()) {
            stringbuilder.append(I18n.translate("title.singleplayer", new Object[0]));
         } else if (serverinfo != null && serverinfo.isRealm()) {
            stringbuilder.append(I18n.translate("title.multiplayer.realms", new Object[0]));
         } else if (this.server != null || serverinfo != null && serverinfo.isLocal()) {
            stringbuilder.append(I18n.translate("title.multiplayer.lan", new Object[0]));
         } else {
            stringbuilder.append(I18n.translate("title.multiplayer.other", new Object[0]));
         }
      }

      return stringbuilder.toString();
   }

   @Shadow
   public ClientPlayNetworkHandler getNetworkHandler() {
      return null;
   }

   @Shadow
   public ServerInfo getCurrentServerEntry() {
      return null;
   }
}
