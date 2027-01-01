package dev.asahikawa.asm.mixins;

import dev.asahikawa.recovered.other.FadeAnimation;
import dev.asahikawa.recovered.other.Interface049;
import net.minecraft.client.gui.hud.ChatHudLine.Visible;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Visible.class)
public class MixinChatHudLineVisible implements Interface049 {
   @Unique
   private int id = 0;
   @Unique
   private boolean sync = false;
   @Unique
   private FadeAnimation fade;

   @Override
   public int frogClient$getMessageId() {
      return this.id;
   }

   @Override
   public void frogClient$setMessageId(int var1) {
      this.id = var1;
   }

   @Override
   public boolean frogClient$getSync() {
      return this.sync;
   }

   @Override
   public void frogClient$setSync(boolean var1) {
      this.sync = var1;
   }

   @Override
   public FadeAnimation frogClient$getFade() {
      return this.fade;
   }

   @Override
   public void frogClient$setFade(FadeAnimation var1) {
      this.fade = var1;
   }
}
