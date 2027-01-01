package dev.asahikawa.asm.mixins;

import com.llamalad7.mixinextras.sugar.Local;
import dev.asahikawa.asm.accessors.IChatHud;
import dev.asahikawa.recovered.hud.ChatBlur;
import dev.asahikawa.recovered.module.ClientSettingModule;
import dev.asahikawa.recovered.module.HUDModule;
import dev.asahikawa.recovered.other.ColorUtil;
import dev.asahikawa.recovered.other.FadeAnimation;
import dev.asahikawa.recovered.other.Interface049;
import dev.asahikawa.recovered.other.Interface063;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.ChatHudLine;
import net.minecraft.client.gui.hud.MessageIndicator;
import net.minecraft.client.gui.hud.ChatHudLine.Visible;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatHud.class)
public abstract class MixinChatHud implements Interface063 {
   @Unique
   private int nextMessageId = 0;
   @Unique
   private boolean nextSync;
   @Unique
   private int chatLineIndex;
   @Final
   @Shadow
   private List<Visible> visibleMessages;
   @Shadow
   @Final
   private List<ChatHudLine> messages;

   @Inject(method = "<init>", at = @At("TAIL"))
   public void onInit(MinecraftClient var1, CallbackInfo var2) {
      ((IChatHud)this).setMessages(new CopyOnWriteArrayList<>());
      ((IChatHud)this).setVisibleMessages(new CopyOnWriteArrayList<>());
   }

   @Override
   public void frogClient$addMessage(Text var1, int var2) {
      this.nextMessageId = var2;
      this.nextSync = true;
      this.addMessage(var1);
      this.nextSync = false;
      this.nextMessageId = 0;
   }

   @Override
   public void frogClient$addMessage(Text var1) {
      this.nextSync = true;
      this.addMessage(var1);
      this.nextSync = false;
   }

   @Override
   public void frogClient$addMessageOutSync(Text var1, int var2) {
      this.nextMessageId = var2;
      this.addMessage(var1);
      this.nextMessageId = 0;
   }

   @Inject(method = "addVisibleMessage", at = @At(value = "INVOKE", target = "Ljava/util/List;add(ILjava/lang/Object;)V", ordinal = 0, shift = Shift.AFTER))
   private void onAddMessageAfterNewChatHudLineVisible(ChatHudLine var1, CallbackInfo var2) {
      Interface049 interface049 = (Interface049)(Object)this.visibleMessages.getFirst();
      if (interface049 != null) {
         interface049.frogClient$setMessageId(this.nextMessageId);
         interface049.frogClient$setSync(this.nextSync);
         interface049.frogClient$setFade(new FadeAnimation(ClientSettingModule.INSTANCE.animationTime.getInt()));
      }
   }

   @Inject(
      method = "addMessage(Lnet/minecraft/client/gui/hud/ChatHudLine;)V",
      at = @At(value = "INVOKE", target = "Ljava/util/List;add(ILjava/lang/Object;)V", ordinal = 0, shift = Shift.AFTER)
   )
   private void onAddMessageAfterNewChatHudLine(ChatHudLine var1, CallbackInfo var2) {
      Interface049 interface049 = (Interface049)(Object)this.messages.getFirst();
      if (interface049 != null) {
         interface049.frogClient$setMessageId(this.nextMessageId);
         interface049.frogClient$setSync(this.nextSync);
         interface049.frogClient$setFade(new FadeAnimation(ClientSettingModule.INSTANCE.animationTime.getInt()));
      }
   }

   @Inject(
      at = @At("HEAD"),
      method = "addMessage(Lnet/minecraft/text/Text;Lnet/minecraft/network/message/MessageSignatureData;Lnet/minecraft/client/gui/hud/MessageIndicator;)V"
   )
   private void onAddMessage(Text var1, MessageSignatureData var2, MessageIndicator var3, CallbackInfo var4) {
      if (this.nextMessageId != 0) {
         this.visibleMessages.removeIf(var1x -> ((Interface049)(Object)var1x).frogClient$getMessageId() == this.nextMessageId);
         this.messages.removeIf(var1x -> ((Interface049)(Object)var1x).frogClient$getMessageId() == this.nextMessageId);
      }
   }

   @Redirect(method = "addVisibleMessage", at = @At(value = "INVOKE", target = "Ljava/util/List;size()I", ordinal = 2, remap = false), require = 0)
   public int chatLinesSize(List<Visible> var1) {
      return ClientSettingModule.INSTANCE.isEnabled() && ClientSettingModule.INSTANCE.infiniteChat.getValue() ? -2147483647 : var1.size();
   }

   @Redirect(
      method = "render",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/DrawContext;drawTextWithShadow(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/OrderedText;III)I"
      ),
      require = 0
   )
   private int drawStringWithShadow(DrawContext var1, TextRenderer var2, OrderedText var3, int var4, int var5, int var6) {
      Interface049 interface049 = (Interface049)(Object)this.visibleMessages.get(this.chatLineIndex);
      if (interface049 != null) {
         FadeAnimation fadeanimation = interface049.frogClient$getFade();
         double d0 = fadeanimation == null ? 0.0 : fadeanimation.method1475(ClientSettingModule.INSTANCE.ease.getValue());
         double d1 = 1.0 - d0;
         var4 += (int)(d1 * ClientSettingModule.INSTANCE.offset.getValue());
         double d2 = Math.max(10.0, (var6 >> 24 & 0xFF) * d0);
         return interface049.frogClient$getSync()
            ? var1.drawTextWithShadow(
               var2,
               var3,
               var4,
               var5,
               ColorUtil.method519(ClientSettingModule.INSTANCE.color.getValue(), ClientSettingModule.INSTANCE.fade.getValue() ? (int)d2 : var6 >> 24 & 0xFF)
                  .getRGB()
            )
            : var1.drawTextWithShadow(
               var2, var3, var4, var5, ColorUtil.method520(var6, ClientSettingModule.INSTANCE.fade.getValue() ? (int)d2 : var6 >> 24 & 0xFF)
            );
      } else {
         return var1.drawTextWithShadow(var2, var3, var4, var5, var6);
      }
   }

   @Inject(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/hud/ChatHudLine$Visible;addedTime()I"))
   public void getChatLineIndex(CallbackInfo var1, @Local(ordinal = 13) int var2) {
      this.chatLineIndex = var2;
   }

   @Redirect(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;fill(IIIII)V", ordinal = 0), require = 0)
   private void frogClient$skipChatBackground(DrawContext var1, int var2, int var3, int var4, int var5, int var6) {
      HUDModule hudmodule = HUDModule.INSTANCE;
      if (hudmodule == null || !hudmodule.isEnabled() || ChatBlur.INSTANCE == null || !ChatBlur.INSTANCE.isEnabled()) {
         var1.fill(var2, var3, var4, var5, var6);
      }
   }

   @Inject(method = "render", at = @At("HEAD"))
   private void frogClient$chatContent(DrawContext var1, int var2, int var3, int var4, boolean var5, CallbackInfo var6) {
      HUDModule hudmodule = HUDModule.INSTANCE;
      if (hudmodule != null) {
         hudmodule.method83(!this.visibleMessages.isEmpty());
      }
   }

   @Inject(method = "render", at = @At("RETURN"))
   private void frogClient$chatBlurLast(DrawContext var1, int var2, int var3, int var4, boolean var5, CallbackInfo var6) {
      HUDModule hudmodule = HUDModule.INSTANCE;
      if (hudmodule != null) {
         hudmodule.method1368(var1);
      }
   }

   @ModifyVariable(method = "render", at = @At("STORE"))
   private MessageIndicator removeMessageIndicator(MessageIndicator var1) {
      return ClientSettingModule.INSTANCE.hideIndicator.getValue() ? null : var1;
   }

   @Shadow
   public abstract void addMessage(Text var1);
}
