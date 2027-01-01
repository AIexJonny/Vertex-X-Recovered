package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.asm.accessors.IEntity;
import dev.asahikawa.asm.accessors.ILivingEntity;
import dev.asahikawa.recovered.Animation;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.Easing;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.ColorUtil;
import dev.asahikawa.recovered.other.Enum054;
import dev.asahikawa.recovered.other.Enum073;
import dev.asahikawa.recovered.other.Type002;
import dev.asahikawa.recovered.other.Type020;
import dev.asahikawa.recovered.other.Type036;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type059;
import dev.asahikawa.recovered.other.Type077;
import java.awt.Color;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.passive.WanderingTraderEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PickFromInventoryC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket.InteractType;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;

public class AuraModule extends ClientModule {
   public static AuraModule INSTANCE;
   public static Entity field_0C0MV;
   public final EnumSetting<AuraModule.Page> page = this.register(new EnumSetting<>("Page", AuraModule.Page.General));
   public final NumberSetting range = this.register(new NumberSetting("Range", 6.0, 0.1F, 7.0, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting targetRange = this.register(new NumberSetting("TargetRange", 8.0, 0.1F, 14.0, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final EnumSetting<AuraModule.Cooldown> cooldownMode = this.register(new EnumSetting<>("CooldownMode", AuraModule.Cooldown.Delay, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting reset = this.register(new BooleanSetting("Reset", true, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.General && this.cooldownMode.is(AuraModule.Cooldown.Delay)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final EnumSetting<Enum054> swing = this.register(new EnumSetting<>("Swing", Enum054.All, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting hurtTime = this.register(new NumberSetting("HurtTime", 10.0, 0.0, 10.0, 1.0, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting cooldown = this.register(new NumberSetting("Cooldown", 1.1F, 0.0, 1.2F, 0.01, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting wallRange = this.register(new NumberSetting("WallRange", 6.0, 0.1F, 7.0, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting whileUsing = this.register(new BooleanSetting("WhileUsing", true, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting weaponOnly = this.register(new BooleanSetting("WeaponOnly", true, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting mace = this.register(new BooleanSetting("Mace", false, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final EnumSetting<Enum073> timing = this.register(new EnumSetting<>("Timing", Enum073.All, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.General) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting players = this.register(new BooleanSetting("Players", true, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.Target) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method1830());
   private final BooleanSetting armorLow = this.register(new BooleanSetting("ArmorLow", true, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.Target && this.players.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting mobs = this.register(new BooleanSetting("Mobs", true, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.Target) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting animals = this.register(new BooleanSetting("Animals", true, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.Target) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting villagers = this.register(new BooleanSetting("Villagers", true, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.Target) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting slimes = this.register(new BooleanSetting("Slimes", true, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.Target) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final EnumSetting<AuraModule.TargetMode> filter = this.register(new EnumSetting<>("Filter", AuraModule.TargetMode.DISTANCE, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.Target) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final EnumSetting<AuraModule.TargetESP> targetESP = this.register(new EnumSetting<>("TargetESP", AuraModule.TargetESP.Fill, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.Render) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting animationTime = this.register(new NumberSetting("AnimationTime", 200.0, 0.0, 2000.0, 1.0, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.Render) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final EnumSetting<Easing> ease = this.register(new EnumSetting<>("Ease", Easing.CubicInOut, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.Render) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final ColorSetting color = this.register(new ColorSetting("Color", new Color(255, 255, 255, 50), () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.Render) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final ColorSetting outlineColor = this.register(new ColorSetting("OutlineColor", new Color(255, 255, 255, 50), () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.Render) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final ColorSetting hitColor = this.register(new ColorSetting("HitColor", new Color(255, 255, 255, 150), () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.Render) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final ColorSetting hitOutlineColor = this.register(new ColorSetting("HitOutlineColor", new Color(255, 255, 255, 150), () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.Render) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final Animation riVC = new Animation();
   private final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", true, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.Rotate) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting yawStep = this.register(new BooleanSetting("YawStep", false, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.page.getValue() == AuraModule.Page.Rotate) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method1830());
   private final BooleanSetting fallFlying = this.register(new BooleanSetting("FallFlying", true, () -> {
      boolean flag;
      if (this.rotate.Fuhpk() && this.yawStep.Fuhpk() && this.page.getValue() == AuraModule.Page.Rotate) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting steps = this.register(new NumberSetting("Steps", 0.05, 0.0, 1.0, 0.01, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.Rotate && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting onlyLooking = this.register(new BooleanSetting("OnlyLooking", true, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.Rotate && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting fov = this.register(new NumberSetting("Fov", 20.0, 0.0, 360.0, 0.1, () -> {
      boolean flag;
      if (this.onlyLooking.getValue() && this.page.getValue() == AuraModule.Page.Rotate && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting priority = this.register(new NumberSetting("Priority", 10, 0, 100, () -> {
      boolean flag;
      if (this.page.getValue() == AuraModule.Page.Rotate && this.yawStep.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final Stopwatch VbZ0xI = new Stopwatch();
   public Vec3d c1Nfa8Y = null;
   private int field_8776s = -1;
   private int P65Sy = -1;

   public AuraModule() {
      super("Aura", ClientModule.Category.Combat);
      this.setLocalizedName("杀戮光环");
      INSTANCE = this;
   }

   public static void method19(MatrixStack var0, float var1, Entity var2, Color var3, Color var4, AuraModule.TargetESP var5) {
      switch (var5) {
         case Fill:
            Type059.method1433(
               var0,
               ((IEntity)var2)
                  .getDimensions()
                  .getBoxAt(
                     new Vec3d(
                        Type020.method482(var2.lastRenderX, var2.getX(), var1),
                        Type020.method482(var2.lastRenderY, var2.getY(), var1),
                        Type020.method482(var2.lastRenderZ, var2.getZ(), var1)
                     )
                  )
                  .expand(0.0, 0.1, 0.0),
               var3,
               var4,
               false,
               true
            );
            break;
         case Box:
            Type059.method1433(
               var0,
               ((IEntity)var2)
                  .getDimensions()
                  .getBoxAt(
                     new Vec3d(
                        Type020.method482(var2.lastRenderX, var2.getX(), var1),
                        Type020.method482(var2.lastRenderY, var2.getY(), var1),
                        Type020.method482(var2.lastRenderZ, var2.getZ(), var1)
                     )
                  )
                  .expand(0.0, 0.1, 0.0),
               var3,
               var4,
               true,
               true
            );
            break;
         case Jello:
            Type077.method1638(var0, var2, var3);
            break;
         case ThunderHack:
            Type059.method1440(var0, field_0C0MV, var3);
      }
   }

   public static float method20() {
      return (float)(1.0 / mc.player.getAttributeValue(EntityAttributes.GENERIC_ATTACK_SPEED) * 20.0);
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      if (field_0C0MV != null) {
         this.method21(var1, mc.getRenderTickCounter().getTickDelta(true), field_0C0MV, this.targetESP.getValue());
      }
   }

   public void method21(MatrixStack var1, float var2, Entity var3, AuraModule.TargetESP var4) {
      switch (var4) {
         case Fill:
            Type059.method1433(
               var1,
               ((IEntity)var3)
                  .getDimensions()
                  .getBoxAt(
                     new Vec3d(
                        Type020.method482(var3.lastRenderX, var3.getX(), var2),
                        Type020.method482(var3.lastRenderY, var3.getY(), var2),
                        Type020.method482(var3.lastRenderZ, var3.getZ(), var2)
                     )
                  )
                  .expand(0.0, 0.1, 0.0),
               ColorUtil.method514(
                  this.color.getValue(), this.hitColor.getValue(), this.riVC.method1843(0.0, this.animationTime.getInt(), this.ease.getValue())
               ),
               ColorUtil.method514(
                  this.outlineColor.getValue(), this.hitOutlineColor.getValue(), this.riVC.method1843(0.0, this.animationTime.getInt(), this.ease.getValue())
               ),
               false,
               true
            );
            break;
         case Box:
            Type059.method1433(
               var1,
               ((IEntity)var3)
                  .getDimensions()
                  .getBoxAt(
                     new Vec3d(
                        Type020.method482(var3.lastRenderX, var3.getX(), var2),
                        Type020.method482(var3.lastRenderY, var3.getY(), var2),
                        Type020.method482(var3.lastRenderZ, var3.getZ(), var2)
                     )
                  )
                  .expand(0.0, 0.1, 0.0),
               ColorUtil.method514(
                  this.color.getValue(), this.hitColor.getValue(), this.riVC.method1843(0.0, this.animationTime.getInt(), this.ease.getValue())
               ),
               ColorUtil.method514(
                  this.outlineColor.getValue(), this.hitOutlineColor.getValue(), this.riVC.method1843(0.0, this.animationTime.getInt(), this.ease.getValue())
               ),
               true,
               true
            );
            break;
         case Jello:
            Type077.method1638(var1, var3, this.color.getValue());
            break;
         case ThunderHack:
            Type059.method1440(var1, field_0C0MV, this.color.getValue());
      }
   }

   @Override
   public String getInfo() {
      String s;
      if (field_0C0MV == null) {
         s = null;
      } else {
         s = field_0C0MV.getName().getString();
      }

      return s;
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!isClientUnavailable()) {
         if ((!this.timing.is(Enum073.Pre) || !var1.method180()) && (!this.timing.is(Enum073.Post) || !var1.method181())) {
            if (this.mace.getValue()) {
               this.field_8776s = this.method26();
            }

            if (this.weaponOnly.getValue() && !Type046.method936(mc.player)) {
               field_0C0MV = null;
            } else {
               field_0C0MV = this.method29(this.range.getFloat());
               if (field_0C0MV == null) {
                  field_0C0MV = this.method29(this.targetRange.getFloat());
               } else {
                  this.method24();
               }
            }
         }
      }
   }

   @EventHandler
   public void method22(Type002 var1) {
      if (field_0C0MV != null && this.rotate.getValue() && this.method27()) {
         this.c1Nfa8Y = this.method25(field_0C0MV);
         var1.method7(this.c1Nfa8Y, this.steps.getFloat(), this.priority.getFloat());
      }
   }

   @EventHandler
   public void onPacketEventSend(PacketEvent.Send var1) {
      Packet packet;
      if (this.reset.getValue()
         && (
            (packet = var1.getPacket()) instanceof HandSwingC2SPacket
               || packet instanceof PlayerInteractEntityC2SPacket && CriticalsModule.method396((PlayerInteractEntityC2SPacket)packet) == InteractType.ATTACK
         )) {
         this.VbZ0xI.reset();
      }
   }

   private boolean method23() {
      if (BlinkModule.INSTANCE.isEnabled() && BlinkModule.INSTANCE.pauseModule.getValue()) {
         return false;
      }

      int i = (int)(this.VbZ0xI.elapsedMillis() / 50L);
      if (this.cooldownMode.getValue() == AuraModule.Cooldown.Vanilla) {
         i = ((ILivingEntity)mc.player).getLastAttackedTicks();
      }

      if (!(Math.max((int)(i * Frog.SERVER.method1465()) / method20(), 0.0F) >= this.cooldown.getValue())) {
         return false;
      } else if (field_0C0MV instanceof LivingEntity livingentity && livingentity.hurtTime > this.hurtTime.getValue()) {
         return false;
      } else {
         boolean flag;
         if (!this.whileUsing.getValue() && mc.player.isUsingItem()) {
            flag = false;
         } else {
            flag = true;
         }

         return flag;
      }
   }

   private void method24() {
      if (this.method23()) {
         if (!this.rotate.getValue() || this.method28(this.method25(field_0C0MV))) {
            this.riVC.field_8z31PK63 = 1.0;
            this.riVC.NaS2 = 1.0;
            boolean flag1;
            if (this.field_8776s >= 0 && this.field_8776s < 9) {
               flag1 = true;
            } else {
               flag1 = false;
            }

            boolean flag = flag1;
            if (this.mace.getValue() && this.field_8776s != -1) {
               this.P65Sy = mc.player.getInventory().selectedSlot;
               if (this.P65Sy != this.field_8776s) {
                  if (flag) {
                     mc.player.getInventory().selectedSlot = this.field_8776s;
                  } else {
                     mc.getNetworkHandler().sendPacket(new PickFromInventoryC2SPacket(this.field_8776s));
                  }
               }
            }

            mc.getNetworkHandler().sendPacket(PlayerInteractEntityC2SPacket.attack(field_0C0MV, mc.player.isSneaking()));
            mc.player.resetLastAttackedTicks();
            Type046.method946(Hand.MAIN_HAND, this.swing.getValue());
            this.VbZ0xI.reset();
            if (this.mace.getValue() && this.field_8776s != -1 && this.P65Sy != -1 && this.P65Sy != this.field_8776s) {
               if (flag) {
                  mc.player.getInventory().selectedSlot = this.P65Sy;
               } else {
                  mc.getNetworkHandler().sendPacket(new PickFromInventoryC2SPacket(this.field_8776s));
               }

               this.P65Sy = -1;
            }

            if (this.rotate.getValue() && !this.method27()) {
               Frog.ROTATION.method1559();
            }
         }
      }
   }

   private Vec3d method25(Entity var1) {
      return Type020.method490(mc.player.getEyePos(), var1.getBoundingBox());
   }

   private int method26() {
      for (int i = 0; i < 9; i++) {
         if (mc.player.getInventory().getStack(i).getItem() == Items.MACE) {
            return i;
         }
      }

      for (int j = 9; j < 36; j++) {
         if (mc.player.getInventory().getStack(j).getItem() == Items.MACE) {
            return j;
         }
      }

      return -1;
   }

   private boolean method27() {
      if (this.fallFlying.getValue() || !mc.player.isFallFlying() && (!ElytraFlyModule.INSTANCE.isEnabled() || !ElytraFlyModule.INSTANCE.method1518())) {
         boolean flag;
         if (this.yawStep.getValue() && !VelocityModule.INSTANCE.c1gbd7Qj()) {
            flag = true;
         } else {
            flag = false;
         }

         return flag;
      } else {
         return false;
      }
   }

   public boolean method28(Vec3d var1) {
      if (!this.method27()) {
         Frog.ROTATION.method1560(var1);
         return true;
      }

      this.c1Nfa8Y = var1;
      if (Frog.ROTATION.method1565(var1, this.fov.getFloat())) {
         return true;
      }

      boolean flag;
      if (!this.onlyLooking.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public Entity method29(double var1) {
      Entity entity = null;
      double d0 = var1;
      double d1 = 36.0;

      for (Entity entity1 : Frog.THREAD.method229()) {
         if (this.method30(entity1)) {
            Vec3d vec3d = this.method25(entity1);
            if (!(mc.player.getEyePos().distanceTo(vec3d) > var1)
               && (mc.player.canSee(entity1) || !(mc.player.getEyePos().distanceTo(vec3d) > this.wallRange.getValue()))
               && Type036.method768(entity1)) {
               if (entity == null) {
                  entity = entity1;
                  d0 = mc.player.getEyePos().distanceTo(vec3d);
                  d1 = Type046.method941(entity1);
               } else {
                  if (this.armorLow.getValue() && entity1 instanceof PlayerEntity && Type046.method940((PlayerEntity)entity1, 10)) {
                     entity = entity1;
                     break;
                  }

                  if (this.filter.getValue() == AuraModule.TargetMode.HEALTH && Type046.method941(entity1) < d1) {
                     entity = entity1;
                     d1 = Type046.method941(entity1);
                  } else if (this.filter.getValue() == AuraModule.TargetMode.DISTANCE && mc.player.getEyePos().distanceTo(vec3d) < d0) {
                     entity = entity1;
                     d0 = mc.player.getEyePos().distanceTo(vec3d);
                  }
               }
            }
         }
      }

      return entity;
   }

   private boolean method30(Entity var1) {
      if (var1 instanceof SlimeEntity) {
         return this.slimes.getValue();
      } else if (var1 instanceof PlayerEntity) {
         return this.players.getValue();
      } else if (var1 instanceof VillagerEntity || var1 instanceof WanderingTraderEntity) {
         return this.villagers.getValue();
      } else if (var1 instanceof AnimalEntity) {
         return this.animals.getValue();
      } else {
         return var1 instanceof MobEntity ? this.mobs.getValue() : false;
      }
   }

   public enum Cooldown {
      Vanilla,
      Delay;
   }

   public enum Mode {
      Mace,
      Axe,
      Sword;
   }

   public enum Page {
      General,
      Rotate,
      Target,
      Render;
   }

   public enum TargetESP {
      Fill,
      Box,
      Jello,
      ThunderHack,
      None;
   }

   private enum TargetMode {
      DISTANCE,
      HEALTH;
   }
}
