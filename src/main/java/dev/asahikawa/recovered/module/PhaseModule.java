package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.RotationManager;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.Enum073;
import dev.asahikawa.recovered.other.Type002;
import dev.asahikawa.recovered.other.Type036;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import net.minecraft.block.LadderBlock;
import net.minecraft.block.ScaffoldingBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.decoration.painting.PaintingEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class PhaseModule extends ClientModule {
   public static PhaseModule INSTANCE;
   private final EnumSetting<PhaseModule.Mode> mode = this.register(new EnumSetting<>("Mode", PhaseModule.Mode.Pearl));
   public final BooleanSetting onEnable = this.register(new BooleanSetting("OnEnable", true));
   public final BooleanSetting onlyGround = this.register(new BooleanSetting("OnlyGround", true));
   private final BooleanSetting breakSetting = this.register(new BooleanSetting("Break", true).method1830());
   private final BooleanSetting scaffolding = this.register(new BooleanSetting("Scaffolding", true, this.breakSetting::Fuhpk));
   private final BooleanSetting packetMine = this.register(new BooleanSetting("PacketMine", false, this.breakSetting::Fuhpk));
   private final BooleanSetting crystal = this.register(new BooleanSetting("Crystal", true, this.breakSetting::Fuhpk));
   private final BooleanSetting itemFrame = this.register(new BooleanSetting("ItemFrame", true, this.breakSetting::Fuhpk));
   private final BooleanSetting paint = this.register(new BooleanSetting("Paint", true, this.breakSetting::Fuhpk));
   private final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", true, this.breakSetting::Fuhpk));
   public final BooleanSetting correct = this.register(new BooleanSetting("Correct", true));
   public final BooleanSetting dynamicPitch = this.register(new BooleanSetting("DynamicPitch", true, this.correct::getValue).method1830());
   private final NumberSetting factor = this.register(new NumberSetting("Factor", 0.5, 0.0, 1.0, 0.01, () -> {
      boolean flag;
      if (this.dynamicPitch.Fuhpk() && this.correct.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting onlyHard = this.register(new BooleanSetting("OnlyHard", false, () -> {
      boolean flag;
      if (this.dynamicPitch.Fuhpk() && this.correct.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final NumberSetting pitch = this.register(new NumberSetting("Pitch", 88, 0, 90, () -> {
      boolean flag;
      if (this.dynamicPitch.getValue() && this.correct.getValue()) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }));
   private final EnumSetting<Enum073> timing = this.register(new EnumSetting<>("Timing", Enum073.All));
   private final BooleanSetting yawStep = this.register(new BooleanSetting("YawStep", false).method1830());
   private final BooleanSetting fallFlying = this.register(new BooleanSetting("FallFlying", true, this.yawStep::Fuhpk));
   private final NumberSetting steps = this.register(new NumberSetting("Steps", 0.05, 0.0, 1.0, 0.01, this.yawStep::Fuhpk));
   private final NumberSetting fov = this.register(new NumberSetting("Fov", 20.0, 0.0, 360.0, 0.1, this.yawStep::Fuhpk));
   private final NumberSetting priority = this.register(new NumberSetting("Priority", 100, 0, 100, this.yawStep::Fuhpk));
   private final BooleanSetting sync = this.register(new BooleanSetting("Sync", true, this.yawStep::Fuhpk));
   public Vec3d TsKrAnT = null;
   Vec3d G2dOy4PAw;

   public PhaseModule() {
      super("Phase", ClientModule.Category.Exploit);
      this.setLocalizedName("珍珠穿墙");
      INSTANCE = this;
   }

   @EventHandler
   public void method22(Type002 var1) {
      if (this.TsKrAnT != null) {
         var1.method7(this.TsKrAnT, this.steps.getFloat(), this.priority.getFloat());
      }
   }

   private boolean method28(Vec3d var1) {
      this.TsKrAnT = var1;
      return Frog.ROTATION.method1565(var1, this.fov.getFloat());
   }

   private void method774() {
      this.G2dOy4PAw = new Vec3d(
         mc.player.getX()
            + MathHelper.clamp(
               this.method511(mc.player.getX(), Math.floor(mc.player.getX()) + 0.241, Math.floor(mc.player.getX()) + 0.759) - mc.player.getX(), -0.2, 0.2
            ),
         mc.player.getY() - 0.5,
         mc.player.getZ()
            + MathHelper.clamp(
               this.method511(mc.player.getZ(), Math.floor(mc.player.getZ()) + 0.241, Math.floor(mc.player.getZ()) + 0.759) - mc.player.getZ(), -0.2, 0.2
            )
      );
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!isClientUnavailable()) {
         if ((!this.timing.is(Enum073.Pre) || !var1.method180()) && (!this.timing.is(Enum073.Post) || !var1.method181())) {
            if (!AutoPearlModule.INSTANCE.inventorySwap.getValue() || Type046.IJOI2()) {
               if (!BlinkModule.INSTANCE.isEnabled() || !BlinkModule.INSTANCE.pauseModule.getValue()) {
                  if (!this.onlyGround.getValue() || mc.player.isOnGround() || Type083.method54(mc.player.getBlockPos()) instanceof LadderBlock) {
                     if (this.breakSetting.getValue()) {
                        if (this.scaffolding.getValue()) {
                           BlockPos blockpos = Type046.method943(true);
                           BlockPos blockpos1 = blockpos.up();
                           if (Type083.method54(blockpos) instanceof ScaffoldingBlock) {
                              this.V8sxcw(blockpos);
                              return;
                           }

                           if (Type083.method54(blockpos1) instanceof ScaffoldingBlock) {
                              this.V8sxcw(blockpos1);
                              return;
                           }
                        }

                        for (Entity entity : Frog.THREAD.method229()) {
                           if (entity instanceof EndCrystalEntity && this.crystal.getValue()) {
                              if (!(entity.getY() >= mc.player.getY()) && entity.getBoundingBox().intersects(mc.player.getBoundingBox())) {
                                 Type036.method765(entity, this.rotate.getValue());
                              }
                           } else if (this.itemFrame.getValue() && entity instanceof ItemFrameEntity itemframeentity) {
                              if (entity.getBoundingBox().intersects(new Box(mc.player.getBlockPos()))) {
                                 if (!itemframeentity.getHeldItemStack().isEmpty()) {
                                    Type036.method765(entity, this.rotate.getValue());
                                 }

                                 Type036.method765(entity, this.rotate.getValue());
                              }
                           } else if (this.paint.getValue()
                              && entity instanceof PaintingEntity
                              && entity.getBoundingBox().intersects(new Box(mc.player.getBlockPos()))) {
                              Type036.method765(entity, this.rotate.getValue());
                           }
                        }
                     }

                     if (!this.method27()) {
                        VelocityModule.INSTANCE.field_9q8C4IAb.reset();
                        AutoPearlModule.INSTANCE.method193(this.wiNR(), this.method6());
                     } else {
                        this.method774();
                        if (!this.method28(this.G2dOy4PAw)) {
                           return;
                        }

                        VelocityModule.INSTANCE.field_9q8C4IAb.reset();
                        if (this.sync.getValue()) {
                           AutoPearlModule.INSTANCE.method193(this.wiNR(), this.method6());
                        } else {
                           this.method776();
                        }
                     }

                     this.disable();
                  }
               }
            }
         }
      }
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

   private void V8sxcw(BlockPos var1) {
      method1298(var1x -> new PlayerActionC2SPacket(Action.START_DESTROY_BLOCK, var1, Direction.UP, var1x));
      method1298(var1x -> new PlayerActionC2SPacket(Action.STOP_DESTROY_BLOCK, var1, Direction.UP, var1x));
      if (this.packetMine.getValue()) {
         PacketMineModule.INSTANCE.cry2dN3u(var1);
      }
   }

   private Vec3d method775() {
      BlockPos blockpos = mc.player.getBlockPos();
      Vec3d vec3d = mc.player.getPos();
      Vec3d vec3d1 = mc.player.getBlockPos().toBottomCenterPos();
      float f = this.factor.getFloat();
      Vec3d vec3d2 = vec3d1;
      double d0 = Double.MAX_VALUE;

      int[] aint;
      for (int i : aint = new int[]{1, -1}) {
         for (int j : aint) {
            Vec3d vec3d3;
            double d1;
            if ((
                  !this.onlyHard.getValue()
                        && (!mc.world.isAir(blockpos.add(i, 0, 0)) || !mc.world.isAir(blockpos.add(0, 0, j)) || !mc.world.isAir(blockpos.add(i, 0, j)))
                     || Frog.HOLE.jfQSmAs(blockpos.add(i, 0, 0))
                     || Frog.HOLE.jfQSmAs(blockpos.add(0, 0, j))
                     || Frog.HOLE.jfQSmAs(blockpos.add(i, 0, j))
               )
               && (d1 = (vec3d3 = vec3d1.add(i * f, 0.0, j * f)).distanceTo(vec3d)) < d0) {
               d0 = d1;
               vec3d2 = vec3d3;
            }
         }
      }

      return vec3d2;
   }

   private float wiNR() {
      if (this.correct.getValue()) {
         Vec3d vec3d;
         return this.dynamicPitch.getValue() && (vec3d = this.method775()) != null
            ? RotationManager.method1573(vec3d)[0]
            : MathHelper.wrapDegrees(RotationManager.method1573(mc.player.getBlockPos().toCenterPos())[0] - 180.0F);
      } else {
         return mc.player.getYaw();
      }
   }

   private float method6() {
      Vec3d vec3d;
      return this.correct.getValue() && this.dynamicPitch.getValue() && (vec3d = this.method775()) != null
         ? RotationManager.method1573(vec3d)[1]
         : this.pitch.getFloat();
   }

   public void method776() {
      AutoPearlModule.G74tP5O5E = true;
      if (mc.player.getMainHandStack().getItem() == Items.ENDER_PEARL) {
         method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582()));
         Type046.method946(Hand.MAIN_HAND, AutoPearlModule.INSTANCE.swing.getValue());
      } else {
         int i;
         if (AutoPearlModule.INSTANCE.inventorySwap.getValue() && (i = Type082.method1732(Items.ENDER_PEARL)) != -1) {
            Type082.fre9(i, mc.player.getInventory().selectedSlot);
            method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582()));
            Type046.method946(Hand.MAIN_HAND, AutoPearlModule.INSTANCE.swing.getValue());
            Type082.fre9(i, mc.player.getInventory().selectedSlot);
            Type046.method947();
         } else {
            i = Type082.method1709(Items.ENDER_PEARL);
            if (i != -1) {
               int j = mc.player.getInventory().selectedSlot;
               Type082.fre9(i);
               method1298(var0 -> new PlayerInteractItemC2SPacket(Hand.MAIN_HAND, var0, Frog.ROTATION.method1580(), Frog.ROTATION.method1582()));
               Type046.method946(Hand.MAIN_HAND, AutoPearlModule.INSTANCE.swing.getValue());
               Type082.fre9(j);
            }
         }
      }

      AutoPearlModule.G74tP5O5E = false;
   }

   @Override
   public void onEnable() {
      if (isClientUnavailable()) {
         this.disable();
      } else {
         if (AutoPearlModule.INSTANCE.inventorySwap.getValue()) {
            if (Type082.method1732(Items.ENDER_PEARL) == -1) {
               this.disable();
               return;
            }
         } else if (Type082.method1709(Items.ENDER_PEARL) == -1) {
            this.disable();
            return;
         }

         if (this.onEnable.getValue()) {
            if (!this.onlyGround.getValue() || mc.player.isOnGround() || Type083.method54(mc.player.getBlockPos()) instanceof LadderBlock) {
               if (this.breakSetting.getValue()) {
                  if (this.scaffolding.getValue()) {
                     BlockPos blockpos = Type046.method943(true);
                     BlockPos blockpos1 = blockpos.up();
                     if (Type083.method54(blockpos) instanceof ScaffoldingBlock) {
                        this.V8sxcw(blockpos);
                        return;
                     }

                     if (Type083.method54(blockpos1) instanceof ScaffoldingBlock) {
                        this.V8sxcw(blockpos1);
                        return;
                     }
                  }

                  for (Entity entity : Frog.THREAD.method229()) {
                     if (entity instanceof EndCrystalEntity && this.crystal.getValue()) {
                        if (!(entity.getY() >= mc.player.getY()) && entity.getBoundingBox().intersects(mc.player.getBoundingBox())) {
                           Type036.method765(entity, this.rotate.getValue());
                        }
                     } else if (this.itemFrame.getValue() && entity instanceof ItemFrameEntity itemframeentity) {
                        if (entity.getBoundingBox().intersects(new Box(mc.player.getBlockPos()))) {
                           if (!itemframeentity.getHeldItemStack().isEmpty()) {
                              Type036.method765(entity, this.rotate.getValue());
                           }

                           Type036.method765(entity, this.rotate.getValue());
                        }
                     } else if (this.paint.getValue()
                        && entity instanceof PaintingEntity
                        && entity.getBoundingBox().intersects(new Box(mc.player.getBlockPos()))) {
                        Type036.method765(entity, this.rotate.getValue());
                     }
                  }
               }

               this.TsKrAnT = null;
               this.method774();
               if (!this.method27()) {
                  if (!AutoPearlModule.INSTANCE.inventorySwap.getValue() || Type046.IJOI2()) {
                     if (!BlinkModule.INSTANCE.isEnabled() || !BlinkModule.INSTANCE.pauseModule.getValue()) {
                        VelocityModule.INSTANCE.field_9q8C4IAb.reset();
                        AutoPearlModule.INSTANCE.method193(this.wiNR(), this.method6());
                        this.disable();
                     }
                  }
               }
            }
         }
      }
   }

   private double method511(double var1, double var3, double var5) {
      double d0 = var5 - var1;
      double d1 = var1 - var3;
      return d0 > d1 ? var3 : var5;
   }

   private enum Mode {
      Pearl;
   }
}
