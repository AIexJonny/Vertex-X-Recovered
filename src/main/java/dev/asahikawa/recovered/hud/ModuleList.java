package dev.asahikawa.recovered.hud;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.HudModule;
import dev.asahikawa.recovered.module.HUDModule;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.DrawContext;

public class ModuleList extends HudModule {
   public static ModuleList INSTANCE;
   public final BooleanSetting listSort = this.register(new BooleanSetting("ListSort", true));
   private final List<HUDModule.Info> o5pZ9Az = new ArrayList<>();
   private boolean ldrpiJgm;

   public ModuleList() {
      super("ModuleList", "Shows enabled modules.", HUDModule.Element.ModuleList, true);
      INSTANCE = this;
   }

   @Override
   public void method80(float var1, float var2, float var3, float var4) {
      this.method1839(var1 + var3, var2);
   }

   @Override
   public void method216() {
      if (!this.ldrpiJgm) {
         if (Frog.MODULE == null) {
            return;
         }

         for (ClientModule clientmodule : Frog.MODULE.getModules()) {
            this.o5pZ9Az.add(new HUDModule.Info(clientmodule::getDisplayText, () -> {
               boolean flag;
               if (clientmodule.isEnabled() && clientmodule.drawn.getValue()) {
                  flag = true;
               } else {
                  flag = false;
               }

               return flag;
            }));
         }

         this.ldrpiJgm = true;
      }

      HUDModule.Info.method1822(this.o5pZ9Az, this.listSort.getValue());
   }

   @Override
   public void renderHud(DrawContext var1) {
      HUDModule hudmodule = HUDModule.INSTANCE;
      boolean flag1;
      if (this.x.getFloat() >= 0.0F && this.y.getFloat() >= 0.0F) {
         flag1 = true;
      } else {
         flag1 = false;
      }

      boolean flag = flag1;
      float f1;
      if (flag) {
         f1 = this.x.getFloat();
      } else {
         f1 = mc.getWindow().getScaledWidth() - hudmodule.xOffset.getFloat();
      }

      float f = f1;
      List list3 = this.o5pZ9Az;
      ModuleList modulelist2;
      DrawContext drawcontext2;
      List list2;
      boolean flag2;
      if (!hudmodule.renderingUp.getValue()) {
         List list = list3;
         DrawContext drawcontext = var1;
         ModuleList modulelist = this;
         flag2 = true;
         list2 = list;
         drawcontext2 = drawcontext;
         modulelist2 = modulelist;
      } else {
         List list1 = list3;
         DrawContext drawcontext1 = var1;
         ModuleList modulelist1 = this;
         flag2 = false;
         list2 = list1;
         drawcontext2 = drawcontext1;
         modulelist2 = modulelist1;
      }

      modulelist2.method1838(HUDModule.Info.method1821(drawcontext2, list2, flag2, flag, f, this.y.getFloat(), this.method79()));
   }
}
