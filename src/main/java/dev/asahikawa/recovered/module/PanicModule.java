package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.StringSetting;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class PanicModule extends ClientModule {
   private final BooleanSetting field_9V7D93eF;
   private final StringSetting mk60QRuzi;
   private final List<ClientModule> G0e38BsIh = new ArrayList<>();

   public PanicModule() {
      super("Panic", "紧急停止所有功能", ClientModule.Category.Combat);
      this.setLocalizedName("紧急停止所有功能");
      this.field_9V7D93eF = this.register(new BooleanSetting("恢复启用", true));
      this.mk60QRuzi = this.register(new StringSetting("白名单", "ClickGui,HUD,Offhand"));
   }

   @Override
   public void onEnable() {
      this.G0e38BsIh.clear();
      List<ClientModule> list = this.method1623();
      String[] astring = this.mk60QRuzi.getValue().split(",");
      ArrayList<String> arraylist = new ArrayList<>();

      for (String s : astring) {
         arraylist.add(s.trim().toLowerCase());
      }

      for (ClientModule clientmodule : list) {
         if (clientmodule != this && !this.method1625(clientmodule, arraylist) && clientmodule.isEnabled()) {
            this.G0e38BsIh.add(clientmodule);
            clientmodule.disable();
         }
      }

      int i = this.G0e38BsIh.size();
      this.sendMessage("§c已紧急停止 " + i + " 个功能");
   }

   @Override
   public void onDisable() {
      if (this.field_9V7D93eF.getValue() && !this.G0e38BsIh.isEmpty()) {
         int i = 0;

         for (ClientModule clientmodule : this.G0e38BsIh) {
            if (clientmodule.isDisabled()) {
               clientmodule.enable();
               i++;
            }
         }

         int j = i;
         this.sendMessage("§a已恢复 " + j + " 个功能");
      }

      this.G0e38BsIh.clear();
   }

   @Override
   public String getInfo() {
      String s;
      if (this.G0e38BsIh.isEmpty()) {
         s = "";
      } else {
         int i = this.G0e38BsIh.size();
         s = "" + i;
      }

      return s;
   }

   private List<ClientModule> method1623() {
      ArrayList arraylist = new ArrayList();

      for (String s : new String[]{
         "AutoKit",
         "Fonts",
         "NoTerrainScreen",
         "AutoCrystal",
         "Ambience",
         "AntiHunger",
         "AntiVoid",
         "AutoWalk",
         "VClip",
         "ExtraTab",
         "AntiWeak",
         "BedCrafter",
         "Friend",
         "AspectRatio",
         "ChunkESP",
         "Aura",
         "PistonCrystal",
         "AutoAnchor",
         "PhaseESP",
         "AutoArmor",
         "Breaker",
         "AutoLog",
         "AutoEZ",
         "SelfTrap",
         "Sorter",
         "AutoMend",
         "AutoPot",
         "AutoPush",
         "Offhand",
         "Nuker",
         "AutoTrap",
         "AutoWeb",
         "Blink",
         "ChorusControl",
         "BlockStrafe",
         "FastSwim",
         "Blocker",
         "Quiver",
         "BowBomb",
         "BreakESP",
         "Burrow",
         "Punctuation",
         "MaceSpoof",
         "CameraClip",
         "ChatAppend",
         "ClickGui",
         "InfiniteTrident",
         "ColorsModule",
         "LavaFiller",
         "AntiPhase",
         "Clip",
         "AntiCheat",
         "IRC",
         "Fov",
         "Criticals",
         "CevBreaker",
         "Crosshair",
         "Chams",
         "AntiPacket",
         "AutoReconnect",
         "ESP",
         "HoleESP",
         "Tracers",
         "MovementSync",
         "ElytraFly",
         "PacketLogger",
         "TeleportLogger",
         "SkinFlicker",
         "EntityControl",
         "NameTags",
         "ShulkerViewer",
         "PingSpoof",
         "FakePlayer",
         "Spammer",
         "MotionCamera",
         "HighLight",
         "FastFall",
         "FastWeb",
         "Flatten",
         "Fly",
         "Yaw",
         "Freecam",
         "FreeLook",
         "TimerModule",
         "Tips",
         "ClientSetting",
         "TextRadar",
         "HUD",
         "NoResourcePack",
         "RocketExtend",
         "HoleFiller",
         "HoleSnap",
         "LogoutSpots",
         "AutoTool",
         "Trajectories",
         "KillEffect",
         "AutoPearl",
         "AntiEffects",
         "NoFall",
         "NoRender",
         "NoSlow",
         "NoSound",
         "AirPlace",
         "Xray",
         "PacketEat",
         "PacketFly",
         "PacketMine",
         "PacketControl",
         "Phase",
         "PlaceRender",
         "InteractTweaks",
         "PopChams",
         "Replenish",
         "Scaffold",
         "ShaderModule",
         "AntiCrawl",
         "AntiRegear",
         "SafeWalk",
         "NoJumpDelay",
         "Speed",
         "Sprint",
         "Strafe",
         "Step",
         "Surround",
         "TotemParticle",
         "Velocity",
         "ViewModel",
         "XCarry",
         "Zoom"
      }) {
         ClientModule clientmodule = this.method1624(s);
         if (clientmodule != null) {
            arraylist.add(clientmodule);
         }
      }

      return arraylist;
   }

   private ClientModule method1624(String var1) {
      try {
         for (String s : new String[]{
            "dev.luminous.mod.modules.impl.combat.",
            "dev.luminous.mod.modules.impl.movement.",
            "dev.luminous.mod.modules.impl.player.",
            "dev.luminous.mod.modules.impl.render.",
            "dev.luminous.mod.modules.impl.misc.",
            "dev.luminous.mod.modules.impl.client.",
            "dev.luminous.mod.modules.impl.exploit."
         }) {
            try {
               String s3 = var1;
               String s2 = s;
               String s1 = s2 + s3;
               Class oclass = Class.forName(s1);
               Field field = oclass.getDeclaredField("INSTANCE");
               field.setAccessible(true);
               Object object = field.get(null);
               if (object instanceof ClientModule) {
                  return (ClientModule)object;
               }
            } catch (ClassNotFoundException | NoSuchFieldException classnotfoundexception) {
            }
         }
      } catch (Exception exception) {
      }

      return null;
   }

   private boolean method1625(ClientModule var1, List<String> var2) {
      if (var1 == null) {
         return false;
      }

      String s = var1.getName().toLowerCase();

      for (String s1 : var2) {
         if (s.equals(s1.toLowerCase())) {
            return true;
         }
      }

      return false;
   }

   public void method1626() {
      if (!this.isEnabled()) {
         this.enable();
      }
   }

   public void Yuoh7q() {
      if (this.isEnabled()) {
         this.disable();
      }
   }
}
