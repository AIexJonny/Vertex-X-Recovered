package dev.asahikawa.recovered.module;

import com.google.common.collect.Maps;
import dev.asahikawa.Frog;
import dev.asahikawa.asm.accessors.IEntity;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.PlaySoundEvent;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type051;
import dev.asahikawa.recovered.other.Type059;
import dev.asahikawa.recovered.other.Type075;
import dev.asahikawa.recovered.other.Type079;
import dev.asahikawa.recovered.other.Type083;
import java.awt.Color;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class TeleportLoggerModule extends ClientModule {
   public static TeleportLoggerModule INSTANCE;
   private final BooleanSetting message = this.register(new BooleanSetting("Message", true));
   private final ColorSetting box = this.register(new ColorSetting("Box", new Color(255, 255, 255, 100)).method207(true));
   private final ColorSetting fill = this.register(new ColorSetting("Fill", new Color(255, 255, 255, 100)).method207(true));
   private final ColorSetting text = this.register(new ColorSetting("Text", new Color(255, 255, 255, 255)).method207(true));
   private final ColorSetting chamsFill = this.register(new ColorSetting("ChamsFill", new Color(255, 255, 255, 100)).method207(true));
   private final ColorSetting chamsLine = this.register(new ColorSetting("ChamsLine", new Color(255, 255, 255, 100)).method207(true));
   private final BooleanSetting chorus = this.register(new BooleanSetting("Chorus", false).method1830());
   private final NumberSetting maxTime = this.register(new NumberSetting("MaxTime", 10.0, 0.0, 50.0, 1.0, this.chorus::Fuhpk).suffix("s"));
   private final BooleanSetting teleport = this.register(new BooleanSetting("Teleport", false).method1830());
   private final NumberSetting delay = this.register(new NumberSetting("Delay", 1.0, 0.0, 10.0, 0.01, this.teleport::Fuhpk).suffix("s"));
   private final NumberSetting distance = this.register(new NumberSetting("Distance", 20.0, 0.0, 100.0, 0.01, this.teleport::Fuhpk).suffix("m"));
   private final Map<UUID, Type079> k3KBAW1 = Maps.newConcurrentMap();
   private final Map<UUID, Type051> XRUpHV = Maps.newConcurrentMap();
   private static final CopyOnWriteArrayList<TeleportLoggerModule.Pair> field_0m45ds797 = new CopyOnWriteArrayList<>();
   private final Stopwatch BOlfaeOP = new Stopwatch();

   public TeleportLoggerModule() {
      super("TeleportLogger", ClientModule.Category.Exploit);
      this.setLocalizedName("传送检测");
      INSTANCE = this;
   }

   @Override
   public void onEnable() {
      this.k3KBAW1.clear();
      this.XRUpHV.clear();
   }

   @Override
   public void onUpdate() {
      this.k3KBAW1.clear();
      this.XRUpHV.clear();
   }

   @EventHandler
   public void method1404(Type075 var1) {
      if (this.teleport.getValue()) {
         this.k3KBAW1.remove(var1.method1282().getGameProfile().getId());
         this.XRUpHV.remove(var1.method1282().getGameProfile().getId());
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (this.chorus.getValue()) {
         field_0m45ds797.removeIf(TeleportLoggerModule.Pair::remove);
      }

      if (this.teleport.getValue() && this.BOlfaeOP.passedSeconds(this.delay.getValue())) {
         this.BOlfaeOP.reset();

         for (AbstractClientPlayerEntity abstractclientplayerentity : Frog.THREAD.method230()) {
            if (abstractclientplayerentity != null && !abstractclientplayerentity.equals(mc.player)) {
               Type079 type079 = this.k3KBAW1.get(abstractclientplayerentity.getGameProfile().getId());
               if (type079 != null
                  && Type083.method1761(type079.getX(), type079.getZ(), abstractclientplayerentity.getX(), abstractclientplayerentity.getZ())
                     >= this.distance.getValue()) {
                  if (this.message.getValue()) {
                     String s1 = abstractclientplayerentity.getName().getString();
                     int l = abstractclientplayerentity.getBlockX();
                     int k = abstractclientplayerentity.getBlockZ();
                     int j = abstractclientplayerentity.getBlockY();
                     int i = l;
                     String s = s1;
                     this.sendMessage("§f" + s + " §rTeleported to §f" + i + ", " + j + ", " + k + ".");
                  }

                  this.XRUpHV.put(abstractclientplayerentity.getGameProfile().getId(), new Type051(type079));
               }

               this.k3KBAW1.put(abstractclientplayerentity.getGameProfile().getId(), new Type079(abstractclientplayerentity));
            }
         }
      }
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      if (this.teleport.getValue()) {
         for (Type051 type051 : this.XRUpHV.values()) {
            PlayerEntity playerentity = type051.field_642g;
            Box boxx = ((IEntity)playerentity).getDimensions().getBoxAt(playerentity.getPos());
            if (this.box.g55D5fC) {
               Type059.method1430(var1, boxx, this.box.getValue());
            }

            if (this.fill.g55D5fC) {
               Type059.method1429(var1, boxx, this.fill.getValue());
            }

            if (this.chamsFill.g55D5fC || this.chamsLine.g55D5fC) {
               type051.method1240(var1, this.chamsFill, this.chamsLine);
            }

            if (this.text.g55D5fC) {
               String s = playerentity.getName().getString();
               Type059.method1425(
                  s + " Teleported",
                  new Vec3d(playerentity.getX(), ((IEntity)playerentity).getDimensions().getBoxAt(playerentity.getPos()).maxY + 0.5, playerentity.getZ()),
                  this.text.getValue()
               );
            }
         }
      }

      if (this.chorus.getValue()) {
         for (TeleportLoggerModule.Pair teleportloggermodule$pair : field_0m45ds797) {
            Vec3d vec3d = teleportloggermodule$pair.pos;
            Box box1 = new Box(vec3d.getX() - 0.3, vec3d.getY(), vec3d.getZ() - 0.3, vec3d.getX() + 0.3, vec3d.getY() + 1.85, vec3d.getZ() + 0.3);
            if (this.box.g55D5fC) {
               Type059.method1430(var1, box1, this.box.getValue());
            }

            if (this.fill.g55D5fC) {
               Type059.method1429(var1, box1, this.fill.getValue());
            }

            if (this.text.g55D5fC) {
               Type059.method1425("Chorus", new Vec3d(box1.getCenter().getX(), box1.maxY + 0.5, box1.getCenter().getZ()), this.text.getValue());
            }
         }
      }
   }

   @EventHandler
   public void onPlaySound(PlaySoundEvent var1) {
      if (!isClientUnavailable() && this.chorus.getValue()) {
         if (var1.X535E1DMd.getId() == SoundEvents.ITEM_CHORUS_FRUIT_TELEPORT.getId()) {
            field_0m45ds797.add(new TeleportLoggerModule.Pair(new Vec3d(var1.X535E1DMd.getX(), var1.X535E1DMd.getY(), var1.X535E1DMd.getZ()), new Stopwatch()));
         }
      }
   }

   private record Pair(Vec3d pos, Stopwatch timer) {
      public boolean remove() {
         return this.timer.passedSeconds(TeleportLoggerModule.INSTANCE.maxTime.getValue());
      }
   }
}
