package dev.asahikawa.recovered.other;

import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.ClientModule;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class Type030 extends Screen {
   public static Type029 Iw4e2906W;
   public static Type029 field_6X31;
   private List<Type029> wlu29 = new ArrayList<>();

   public Type030(Type029... var1) {
      super(Text.of("CustomWindows"));
      this.wlu29.clear();
      Iw4e2906W = null;
      this.wlu29 = Arrays.stream(var1).toList();
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      if (ClientModule.isClientUnavailable()) {
         this.renderBackground(var1, var2, var3, var4);
      }

      this.wlu29.stream().filter(Type029::method660).forEach(var3x -> {
         if (var3x != Iw4e2906W) {
            var3x.method647(var1, var2, var3);
         }
      });
      if (Iw4e2906W != null && Iw4e2906W.method660()) {
         Iw4e2906W.method647(var1, var2, var3);
      }
   }

   public boolean mouseReleased(double var1, double var3, int var5) {
      this.wlu29.forEach(var5x -> var5x.method651(var1, var3, var5));
      return super.mouseReleased(var1, var3, var5);
   }

   public boolean mouseClicked(double var1, double var3, int var5) {
      this.wlu29.stream().filter(Type029::method660).forEach(var5x -> var5x.method648(var1, var3, var5));
      int i = ClientAccess.mc.getWindow().getScaledWidth() / 2;
      float f = this.wlu29.size() * 20.0F / -2.0F - 23.0F;
      if (DrawUtil.method555(var1, var3, i + f + 1.0F, ClientAccess.mc.getWindow().getScaledHeight() - 23, 15.0, 15.0)) {
         ClientAccess.mc.setScreen(Type050.method1179());
      }

      f += 23.0F;

      for (Type029 type029 : this.wlu29) {
         if (DrawUtil.method555(var1, var3, i + f, ClientAccess.mc.getWindow().getScaledHeight() - 24, 17.0, 17.0)) {
            type029.cry2dN3u(!type029.method660());
         }

         f += 20.0F;
      }

      return super.mouseClicked(var1, var3, var5);
   }

   public boolean keyPressed(int var1, int var2, int var3) {
      this.wlu29.stream().filter(Type029::method660).forEach(var3x -> var3x.method649(var1, var2, var3));
      return super.keyPressed(var1, var2, var3);
   }

   public boolean charTyped(char var1, int var2) {
      this.wlu29.stream().filter(Type029::method660).forEach(var2x -> var2x.method650(var1, var2));
      return super.charTyped(var1, var2);
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      this.wlu29.stream().filter(Type029::method660).forEach(var2 -> var2.DyfdmL4((int)(var7 * 5.0)));
      return super.mouseScrolled(var1, var3, var5, var7);
   }
}
