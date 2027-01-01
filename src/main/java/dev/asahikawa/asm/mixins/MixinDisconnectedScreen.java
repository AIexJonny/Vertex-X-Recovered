package dev.asahikawa.asm.mixins;

import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.module.AutoReconnectModule;
import it.unimi.dsi.fastutil.Pair;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.DirectionalLayoutWidget;
import net.minecraft.client.gui.widget.ButtonWidget.Builder;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DisconnectedScreen.class)
public abstract class MixinDisconnectedScreen extends Screen {
   @Shadow
   @Final
   private DirectionalLayoutWidget grid;
   @Unique
   private ButtonWidget reconnectBtn;
   @Unique
   private double time = AutoReconnectModule.INSTANCE.delay.getValue() * 20.0;

   protected MixinDisconnectedScreen(Text var1) {
      super(var1);
   }

   @Inject(
      method = "init",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/widget/DirectionalLayoutWidget;refreshPositions()V", shift = Shift.BEFORE)
   )
   private void addButtons(CallbackInfo var1) {
      if (AutoReconnectModule.INSTANCE.Jl2pY != null) {
         this.reconnectBtn = new Builder(Text.literal(this.getText()), var1x -> this.tryConnecting()).build();
         this.grid.add(this.reconnectBtn);
      }
   }

   public void tick() {
      if (AutoReconnectModule.INSTANCE.O77EE3U() && AutoReconnectModule.INSTANCE.Jl2pY != null) {
         if (this.time <= 0.0) {
            this.tryConnecting();
         } else {
            this.time--;
            if (this.reconnectBtn != null) {
               this.reconnectBtn.setMessage(Text.literal(this.getText()));
            }
         }
      }
   }

   @Unique
   private String getText() {
      String s = "Reconnect";
      if (AutoReconnectModule.INSTANCE.O77EE3U()) {
         s = s + " " + String.format("(%.1f)", this.time / 20.0);
      }

      return s;
   }

   @Unique
   private void tryConnecting() {
      Pair pair = AutoReconnectModule.INSTANCE.Jl2pY;
      ConnectScreen.connect(new TitleScreen(), ClientAccess.mc, (ServerAddress)pair.left(), (ServerInfo)pair.right(), false, null);
   }
}
