package dev.asahikawa.recovered.command;

import dev.asahikawa.recovered.ClientCommand;
import dev.asahikawa.recovered.module.ShulkerViewerModule;
import java.util.List;
import net.minecraft.item.ItemStack;

public class PeekCommand extends ClientCommand {
   private static final ItemStack[] Ed2b = new ItemStack[27];

   public PeekCommand() {
      super("peek", "");
   }

   @Override
   public void execute(String[] var1) {
      ShulkerViewerModule.method1680(mc.player.getMainHandStack(), Ed2b, true);
   }

   @Override
   public String[] suggest(int var1, List<String> var2) {
      return null;
   }
}
