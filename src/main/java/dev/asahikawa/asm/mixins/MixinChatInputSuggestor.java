package dev.asahikawa.asm.mixins;

import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientCommand;
import dev.asahikawa.recovered.module.ClientSettingModule;
import dev.asahikawa.recovered.other.DrawUtil;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatInputSuggestor;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import org.apache.commons.lang3.StringUtils;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatInputSuggestor.class)
public abstract class MixinChatInputSuggestor {
   @Final
   @Shadow
   TextFieldWidget textField;
   @Shadow
   private CompletableFuture<Suggestions> pendingSuggestions;
   @Final
   @Shadow
   private List<OrderedText> messages;
   @Unique
   private boolean showOutline = false;

   @Shadow
   public abstract void show(boolean var1);

   @Inject(at = @At("HEAD"), method = "render")
   private void onRender(DrawContext var1, int var2, int var3, CallbackInfo var4) {
      if (this.showOutline) {
         int i = this.textField.getX() - 3;
         int j = this.textField.getY() - 3;
         DrawUtil.method550(var1.getMatrices(), i, j, this.textField.getWidth() + 1, 1.0F, ClientSettingModule.INSTANCE.color.getValue().getRGB());
         DrawUtil.method550(
            var1.getMatrices(),
            i,
            j + this.textField.getHeight() + 1,
            this.textField.getWidth() + 1,
            1.0F,
            ClientSettingModule.INSTANCE.color.getValue().getRGB()
         );
         DrawUtil.method550(var1.getMatrices(), i, j, 1.0F, this.textField.getHeight() + 1, ClientSettingModule.INSTANCE.color.getValue().getRGB());
         DrawUtil.method550(
            var1.getMatrices(),
            i + this.textField.getWidth() + 1,
            j,
            1.0F,
            this.textField.getHeight() + 2,
            ClientSettingModule.INSTANCE.color.getValue().getRGB()
         );
      }
   }

   @Inject(at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/widget/TextFieldWidget;getCursor()I", ordinal = 0), method = "refresh()V")
   private void onRefresh(CallbackInfo var1) {
      String s1 = Frog.getPrefix();
      String s2 = this.textField.getText();
      this.showOutline = s2.startsWith(s1);
      String s;
      if (!s2.isEmpty() && (s1.startsWith(s = s2.substring(0, this.textField.getCursor())) || s.startsWith(s1))) {
         int i = 0;
         Matcher matcher = Pattern.compile("(\\s+)").matcher(s);

         while (matcher.find()) {
            i = matcher.end();
         }

         SuggestionsBuilder suggestionsbuilder = new SuggestionsBuilder(s, i);
         if (s.length() < s1.length()) {
            if (!s1.startsWith(s)) {
               return;
            }

            suggestionsbuilder.suggest(s1);
         } else {
            if (!s.startsWith(s1)) {
               return;
            }

            int j = StringUtils.countMatches(s, " ");
            List list = Arrays.asList(s.split(" "));
            if (j == 0) {
               for (Object object : Frog.COMMAND.method1541().keySet().toArray()) {
                  String s3 = (String)object;
                  suggestionsbuilder.suggest(Frog.getPrefix() + s3 + " ");
               }
            } else {
               if (list.isEmpty()) {
                  return;
               }

               ClientCommand clientcommand = Frog.COMMAND.getCommand(((String)list.getFirst()).substring(s1.length()));
               if (clientcommand == null) {
                  this.messages.add(Text.of(" §4no commands found: §f" + ((String)list.getFirst()).substring(s1.length())).asOrderedText());
                  return;
               }

               String[] astring = clientcommand.suggest(j, list);
               if (astring == null || astring.length == 0) {
                  return;
               }

               for (String s4 : astring) {
                  suggestionsbuilder.suggest(s4 + " ");
               }
            }
         }

         this.pendingSuggestions = suggestionsbuilder.buildFuture();
         this.show(false);
      }
   }
}
