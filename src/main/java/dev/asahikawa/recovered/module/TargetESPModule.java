package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.Type078;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;

public class TargetESPModule extends ClientModule {
   public static TargetESPModule INSTANCE;
   public final BooleanSetting nurikZapen = this.register(new BooleanSetting("NurikZapen", true));
   public final BooleanSetting players = this.register(new BooleanSetting("Players", true));
   public final BooleanSetting skipFriends = this.register(new BooleanSetting("SkipFriends", true));
   public final BooleanSetting skipDead = this.register(new BooleanSetting("SkipDead", true));
   public final BooleanSetting skipLogged = this.register(new BooleanSetting("SkipLogged", true));
   public final BooleanSetting autoTarget = this.register(new BooleanSetting("AutoTarget", true));
   public final NumberSetting range = this.register(new NumberSetting("Range", 20.0, 0.0, 50.0, 0.1));
   public final NumberSetting targetCount = this.register(new NumberSetting("TargetCount", 1.0, 1.0, 10.0, 1.0));
   public final BooleanSetting rainbow = this.register(new BooleanSetting("Rainbow", false));
   public final BooleanSetting colorCycle = this.register(new BooleanSetting("ColorCycle", false));
   public final BooleanSetting pastel = this.register(new BooleanSetting("Pastel", true, () -> this.colorCycle.getValue()));
   public final NumberSetting cycleSpeed = this.register(new NumberSetting("CycleSpeed", 5.0, 1.0, 10.0, 0.5, () -> this.colorCycle.getValue()).suffix("s"));
   public final ColorSetting color = this.register(new ColorSetting("Color", new Color(255, 255, 255, 255)));
   public static Entity p4E9aJ;
   public static List<Entity> drD4N3U = new ArrayList<>();

   public TargetESPModule() {
      super("TargetESP", ClientModule.Category.Render);
      this.setLocalizedName("目标ESP");
      INSTANCE = this;
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!isClientUnavailable()) {
         Type078.method216();
         if (this.autoTarget.getValue()) {
            drD4N3U.clear();
            ArrayList<Entity> arraylist = new ArrayList();
            float f = Float.MAX_VALUE;

            for (Entity entity : Frog.THREAD.method229()) {
               if (entity instanceof PlayerEntity
                  && entity != mc.player
                  && this.players.getValue()
                  && (!this.skipFriends.getValue() || !Frog.FRIEND.method1585((PlayerEntity)entity))) {
                  float f1 = entity.distanceTo(mc.player);
                  if (this.range.getValue() <= 0.0 || f1 <= this.range.getValue()) {
                     arraylist.add(entity);
                  }
               }
            }

            arraylist.sort((var0, var1x) -> Float.compare(var0.distanceTo(mc.player), var1x.distanceTo(mc.player)));
            int i = Math.min(this.targetCount.getInt(), arraylist.size());

            for (int j = 0; j < i; j++) {
               drD4N3U.add((Entity)arraylist.get(j));
            }

            p4E9aJ = drD4N3U.isEmpty() ? null : drD4N3U.get(0);
         }
      }
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      if (!isClientUnavailable() && this.nurikZapen.getValue()) {
         if (this.autoTarget.getValue() && !drD4N3U.isEmpty()) {
            for (Entity entity : drD4N3U) {
               if (this.players.getValue()
                  && entity instanceof PlayerEntity
                  && (!this.skipDead.getValue() || entity.isAlive())
                  && (!this.skipFriends.getValue() || !Frog.FRIEND.method1585((PlayerEntity)entity))
                  && (this.range.getValue() <= 0.0 || entity.distanceTo(mc.player) <= this.range.getValue())) {
                  if (this.colorCycle.getValue()) {
                     Type078.method1658(entity, this.color.getValue(), this.method309(this.cycleSpeed.getFloat()), this.pastel.getValue());
                  } else {
                     Type078.method1656(entity, this.color.getValue(), this.rainbow.getValue());
                  }
               }
            }
         }
      }
   }

   private float method309(float var1) {
      return (float)(System.currentTimeMillis() % (long)(var1 * 1000.0F)) / (var1 * 1000.0F);
   }
}
