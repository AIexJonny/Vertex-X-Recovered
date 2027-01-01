package dev.asahikawa.recovered.module;

import com.sun.jna.Library;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.other.ClientTickEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import org.lwjgl.glfw.GLFWNativeWin32;

public class IMBlockerModule extends ClientModule {
   public static IMBlockerModule INSTANCE;
   private final BooleanSetting onlyChat = this.register(new BooleanSetting("OnlyChat", false));
   private final BooleanSetting restore = this.register(new BooleanSetting("Restore", true));
   private boolean field_7Qe0G2;

   public IMBlockerModule() {
      super("IMBlocker", ClientModule.Category.Client);
      this.setLocalizedName("输入法修复");
      INSTANCE = this;
   }

   @Override
   public void onDisable() {
      if (this.field_7Qe0G2) {
         IMBlockerModule.WindowsIme.method973(true);
         this.field_7Qe0G2 = false;
      }
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (var1.method180() && this.isEnabled()) {
         MinecraftClient minecraftclient = MinecraftClient.getInstance();
         if (minecraftclient.player != null
            && (minecraftclient.currentScreen == null || !minecraftclient.currentScreen.shouldPause() || minecraftclient.isWindowFocused())) {
            if (minecraftclient.isWindowFocused()) {
               boolean flag = this.method599(minecraftclient);
               if (flag) {
                  if (this.field_7Qe0G2 && this.restore.getValue()) {
                     IMBlockerModule.WindowsIme.method973(true);
                     this.field_7Qe0G2 = false;
                  }
               } else if (IMBlockerModule.WindowsIme.Fuhpk()) {
                  IMBlockerModule.WindowsIme.method973(false);
                  this.field_7Qe0G2 = true;
               }
            }
         }
      }
   }

   private boolean method599(MinecraftClient var1) {
      Screen screen = var1.currentScreen;
      if (screen == null) {
         return false;
      }

      if (screen instanceof ChatScreen) {
         return true;
      }

      if (this.onlyChat.getValue()) {
         return false;
      }

      for (Element element : screen.children()) {
         if (element instanceof TextFieldWidget textfieldwidget && textfieldwidget.isFocused()) {
            return true;
         }
      }

      return false;
   }

   private static final class WindowsIme {
      private static final boolean y38fQPBfk = System.getProperty("os.name", "").toLowerCase().contains("win");
      private static IMBlockerModule.WindowsIme.Imm32 kq43AVo0;
      private static boolean huT6;

      private static IMBlockerModule.WindowsIme.Imm32 method971() {
         if (kq43AVo0 == null && !huT6) {
            try {
               kq43AVo0 = (IMBlockerModule.WindowsIme.Imm32)Native.load("imm32", IMBlockerModule.WindowsIme.Imm32.class);
            } catch (Throwable throwable) {
               huT6 = true;
            }
         }

         return kq43AVo0;
      }

      private static Pointer method972() {
         try {
            MinecraftClient minecraftclient = MinecraftClient.getInstance();
            if (minecraftclient.getWindow() == null) {
               return null;
            }

            long i = GLFWNativeWin32.glfwGetWin32Window(minecraftclient.getWindow().getHandle());
            return i == 0L ? null : Pointer.createConstant(i);
         } catch (Throwable throwable) {
            return null;
         }
      }

      static boolean Fuhpk() {
         if (!y38fQPBfk) {
            return false;
         }

         IMBlockerModule.WindowsIme.Imm32 imblockermodule$windowsime$imm32 = method971();
         Pointer pointer = imblockermodule$windowsime$imm32 == null ? null : method972();
         if (pointer == null) {
            return false;
         }

         try {
            Pointer pointer1 = imblockermodule$windowsime$imm32.ImmGetContext(pointer);
            if (pointer1 == null) {
               return false;
            }

            try {
               return imblockermodule$windowsime$imm32.ImmGetOpenStatus(pointer1);
            } finally {
               imblockermodule$windowsime$imm32.ImmReleaseContext(pointer, pointer1);
            }
         } catch (Throwable throwable) {
            return false;
         }
      }

      static void method973(boolean var0) {
         if (y38fQPBfk) {
            IMBlockerModule.WindowsIme.Imm32 imblockermodule$windowsime$imm32 = method971();
            Pointer pointer = imblockermodule$windowsime$imm32 == null ? null : method972();
            if (pointer != null) {
               try {
                  Pointer pointer1 = imblockermodule$windowsime$imm32.ImmGetContext(pointer);
                  if (pointer1 == null) {
                     return;
                  }

                  try {
                     imblockermodule$windowsime$imm32.ImmSetOpenStatus(pointer1, var0);
                  } finally {
                     imblockermodule$windowsime$imm32.ImmReleaseContext(pointer, pointer1);
                  }
               } catch (Throwable throwable) {
               }
            }
         }
      }

      interface Imm32 extends Library {
         Pointer ImmGetContext(Pointer var1);

         boolean ImmReleaseContext(Pointer var1, Pointer var2);

         boolean ImmGetOpenStatus(Pointer var1);

         boolean ImmSetOpenStatus(Pointer var1, boolean var2);
      }
   }
}
