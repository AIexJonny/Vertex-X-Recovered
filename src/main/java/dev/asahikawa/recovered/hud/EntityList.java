package dev.asahikawa.recovered.hud;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.HudModule;
import dev.asahikawa.recovered.module.HUDModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map.Entry;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;

public class EntityList extends HudModule {
   public static EntityList INSTANCE;
   public final BooleanSetting coloredCount = this.register(new BooleanSetting("ColoredCount", true));

   public EntityList() {
      super("EntityList", "Lists nearby entities.", HUDModule.Element.EntityList, false);
      INSTANCE = this;
   }

   @Override
   public void renderHud(DrawContext var1) {
      if (mc.world != null && mc.player != null) {
         HashMap<String, Integer> hashmap = new HashMap();

         for (Entity entity : mc.world.getEntities()) {
            if (entity != mc.player) {
               int i = 1;
               String s;
               if (entity instanceof ItemEntity itementity) {
                  if (itementity.getStack().isEmpty()) {
                     continue;
                  }

                  s = itementity.getStack().getName().getString();
                  i = itementity.getStack().getCount();
               } else {
                  if (!(entity instanceof PlayerEntity playerentity)) {
                     continue;
                  }

                  s = playerentity.getName().getString();
               }

               hashmap.merge(s, i, Integer::sum);
            }
         }

         ArrayList arraylist = new ArrayList();
         hashmap.entrySet().stream().sorted(Entry.comparingByKey()).forEach(var2x -> {
            if (this.coloredCount.getValue()) {
               String s6 = (String)var2x.getKey();
               String s2 = String.valueOf(var2x.getValue());
               String s1 = s6;
               arraylist.add("§f" + s1 + " §7x" + s2);
            } else {
               String s5 = (String)var2x.getKey();
               String s4 = String.valueOf(var2x.getValue());
               String s3 = s5;
               arraylist.add(s3 + " x" + s4);
            }
         });
         float f = this.method79();
         float f1 = this.method1840(mc.getWindow().getScaledWidth() - 160.0F);
         float f2 = this.method1841(40.0F);
         this.method1838(this.method1842(var1, arraylist, f1, f2, f));
      } else {
         this.method1836();
      }
   }
}
