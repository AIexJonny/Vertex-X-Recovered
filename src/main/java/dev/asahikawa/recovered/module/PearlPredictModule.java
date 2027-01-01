package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type059;
import dev.asahikawa.recovered.other.Type067;
import java.awt.Color;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.block.Blocks;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.item.EnderPearlItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class PearlPredictModule extends ClientModule {
   private final BooleanSetting self = this.register(new BooleanSetting("Self", true));
   private final ColorSetting selfColor = this.register(new ColorSetting("SelfColor", new Color(0, 255, 0, 100)));
   private final BooleanSetting others = this.register(new BooleanSetting("Others", true));
   private final ColorSetting othersColor = this.register(new ColorSetting("OthersColor", new Color(255, 0, 0, 100)));
   private final BooleanSetting preview = this.register(new BooleanSetting("Preview", true));
   private final ColorSetting outline = this.register(new ColorSetting("Outline", new Color(255, 255, 255, 180)));
   private final NumberSetting clearTime = this.register(new NumberSetting("ClearTime", 10.0, 1.0, 30.0, 0.5).suffix("s"));
   private final ConcurrentHashMap<Integer, PearlPredictModule.PearlSpot> b50Zs2 = new ConcurrentHashMap<>();

   public PearlPredictModule() {
      super("PearlPredict", ClientModule.Category.Render);
      this.setLocalizedName("珍珠落点预测");
   }

   @Override
   public void onDisable() {
      this.b50Zs2.clear();
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (!isClientUnavailable()) {
         for (Entry entry : this.b50Zs2.entrySet()) {
            PearlPredictModule.PearlSpot pearlpredictmodule$pearlspot = (PearlPredictModule.PearlSpot)entry.getValue();
            if (pearlpredictmodule$pearlspot.bSCd != null && !pearlpredictmodule$pearlspot.bSCd.isRemoved()) {
               Vec3d vec3d = this.method57(pearlpredictmodule$pearlspot.bSCd.getPos(), pearlpredictmodule$pearlspot.bSCd.getVelocity());
               if (vec3d != null) {
                  pearlpredictmodule$pearlspot.field_0ni0Wwm2 = vec3d;
                  pearlpredictmodule$pearlspot.field_72RCQ4 = false;
               }
            } else if (!pearlpredictmodule$pearlspot.field_72RCQ4) {
               pearlpredictmodule$pearlspot.field_72RCQ4 = true;
               pearlpredictmodule$pearlspot.tWPfU0.reset();
            }
         }

         this.b50Zs2.values().removeIf(var1x -> {
            boolean flag;
            if (var1x.field_72RCQ4 && var1x.tWPfU0.passedSeconds(this.clearTime.getValue())) {
               flag = true;
            } else {
               flag = false;
            }

            return flag;
         });
      }
   }

   @EventHandler
   public void method55(Type067 var1) {
      if (!isClientUnavailable()) {
         if (var1.method508() instanceof EnderPearlEntity enderpearlentity) {
            Entity entity = enderpearlentity.getOwner();
            boolean flag2;
            if (entity == mc.player) {
               flag2 = true;
            } else {
               flag2 = false;
            }

            boolean flag = flag2;
            boolean flag3;
            if (entity instanceof PlayerEntity && Frog.FRIEND.method1585((PlayerEntity)entity)) {
               flag3 = true;
            } else {
               flag3 = false;
            }

            boolean flag1 = flag3;
            if (!flag || this.self.getValue()) {
               if (flag || flag1 || this.others.getValue()) {
                  Vec3d vec3d = this.method57(enderpearlentity.getPos(), enderpearlentity.getVelocity());
                  if (vec3d != null) {
                     String s1;
                     if (flag) {
                        s1 = "You";
                     } else if (entity != null) {
                        s1 = entity.getName().getString();
                     } else {
                        s1 = "Unknown";
                     }

                     String s = s1;
                     Color color1;
                     if (!flag && !flag1) {
                        color1 = this.othersColor.getValue();
                     } else {
                        color1 = this.selfColor.getValue();
                     }

                     Color color = color1;
                     this.b50Zs2.put(enderpearlentity.getId(), new PearlPredictModule.PearlSpot(enderpearlentity, vec3d, s, color, new Stopwatch()));
                  }
               }
            }
         }
      }
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      if (!isClientUnavailable()) {
         for (PearlPredictModule.PearlSpot pearlpredictmodule$pearlspot : this.b50Zs2.values()) {
            this.method56(var1, pearlpredictmodule$pearlspot.field_0ni0Wwm2, pearlpredictmodule$pearlspot.HhALAg);
         }

         if (this.preview.getValue()) {
            ItemStack itemstack = mc.player.getMainHandStack();
            ItemStack itemstack1 = mc.player.getOffHandStack();
            if (itemstack.getItem() instanceof EnderPearlItem || itemstack1.getItem() instanceof EnderPearlItem) {
               Vec3d vec3d = this.method58();
               if (vec3d != null) {
                  this.method56(var1, vec3d, this.selfColor.getValue());
               }
            }
         }
      }
   }

   private void method56(MatrixStack var1, Vec3d var2, Color var3) {
      Type059.method1434(var1, new Box(var2.x - 0.3, -60.0, var2.z - 0.3, var2.x + 0.3, 320.0, var2.z + 0.3), var3, this.outline.getValue(), true, true, 2.0F);
   }

   private Vec3d method57(Vec3d var1, Vec3d var2) {
      double d0 = var1.x;
      double d1 = var1.y;
      double d2 = var1.z;
      double d3 = var2.x;
      double d4 = var2.y;
      double d5 = var2.z;

      for (int i = 0; i < 300; i++) {
         Vec3d vec3d = new Vec3d(d0, d1, d2);
         int i1;
         if (d0 + d3 >= 0.0) {
            i1 = (int)(d0 + d3);
         } else {
            i1 = (int)(d0 + d3) - 1;
         }

         int j = i1;
         int j1;
         if (d1 + d4 >= 0.0) {
            j1 = (int)(d1 + d4);
         } else {
            j1 = (int)(d1 + d4) - 1;
         }

         int k = j1;
         int k1;
         if (d2 + d5 >= 0.0) {
            k1 = (int)(d2 + d5);
         } else {
            k1 = (int)(d2 + d5) - 1;
         }

         int l = k1;
         if (mc.world.getBlockState(new BlockPos(j, k, l)).getBlock() == Blocks.WATER) {
            d3 *= 0.8;
            d4 *= 0.8;
            d5 *= 0.8;
         } else {
            d3 *= 0.99;
            d4 *= 0.99;
            d5 *= 0.99;
         }

         d0 += d3;
         d1 += d4;
         d2 += d5;
         d4 -= 0.03;
         Vec3d vec3d1 = new Vec3d(d0, d1, d2);
         BlockHitResult blockhitresult = mc.world.raycast(new RaycastContext(vec3d, vec3d1, ShapeType.OUTLINE, FluidHandling.NONE, mc.player));
         if (blockhitresult != null && blockhitresult.getType() != Type.MISS) {
            return blockhitresult.getPos();
         }

         if (d1 <= -65.0) {
            break;
         }
      }

      return null;
   }

   private Vec3d method58() {
      double d0 = mc.player.prevX + (mc.player.getX() - mc.player.prevX) * mc.getRenderTickCounter().getTickDelta(true);
      double d1 = mc.player.prevY + (mc.player.getY() - mc.player.prevY) * mc.getRenderTickCounter().getTickDelta(true);
      double d2 = mc.player.prevZ + (mc.player.getZ() - mc.player.prevZ) * mc.getRenderTickCounter().getTickDelta(true);
      d1 = d1 + mc.player.getEyeHeight(mc.player.getPose()) - 0.1000000014901161;
      float f = mc.player.getYaw();
      float f1 = mc.player.getPitch();
      d0 -= MathHelper.cos(f / 180.0F * (float) Math.PI) * 0.16F;
      d2 -= MathHelper.sin(f / 180.0F * (float) Math.PI) * 0.16F;
      double d3 = 0.4;
      double d4 = -MathHelper.sin(f / 180.0F * (float) Math.PI) * MathHelper.cos(f1 / 180.0F * (float) Math.PI) * d3;
      double d5 = -MathHelper.sin(f1 / 180.0F * (float) Math.PI) * d3;
      double d6 = MathHelper.cos(f / 180.0F * (float) Math.PI) * MathHelper.cos(f1 / 180.0F * (float) Math.PI) * d3;
      double d7 = Math.sqrt(d4 * d4 + d5 * d5 + d6 * d6);
      d4 /= d7;
      d5 /= d7;
      d6 /= d7;
      d4 *= 1.5;
      d5 *= 1.5;
      d6 *= 1.5;
      d4 += mc.player.getVelocity().x;
      d5 += mc.player.getVelocity().y;
      d6 += mc.player.getVelocity().z;

      for (int i = 0; i < 300; i++) {
         Vec3d vec3d = new Vec3d(d0, d1, d2);
         int i1;
         if (d0 + d4 >= 0.0) {
            i1 = (int)(d0 + d4);
         } else {
            i1 = (int)(d0 + d4) - 1;
         }

         int j = i1;
         int j1;
         if (d1 + d5 >= 0.0) {
            j1 = (int)(d1 + d5);
         } else {
            j1 = (int)(d1 + d5) - 1;
         }

         int k = j1;
         int k1;
         if (d2 + d6 >= 0.0) {
            k1 = (int)(d2 + d6);
         } else {
            k1 = (int)(d2 + d6) - 1;
         }

         int l = k1;
         if (mc.world.getBlockState(new BlockPos(j, k, l)).getBlock() == Blocks.WATER) {
            d4 *= 0.8;
            d5 *= 0.8;
            d6 *= 0.8;
         } else {
            d4 *= 0.99;
            d5 *= 0.99;
            d6 *= 0.99;
         }

         d0 += d4;
         d1 += d5;
         d2 += d6;
         d5 -= 0.03;
         Vec3d vec3d1 = new Vec3d(d0, d1, d2);
         BlockHitResult blockhitresult = mc.world.raycast(new RaycastContext(vec3d, vec3d1, ShapeType.OUTLINE, FluidHandling.NONE, mc.player));
         if (blockhitresult != null && blockhitresult.getType() != Type.MISS) {
            return blockhitresult.getPos();
         }

         if (d1 <= -65.0) {
            return null;
         }
      }

      return null;
   }

   private static class PearlSpot {
      final EnderPearlEntity bSCd;
      Vec3d field_0ni0Wwm2;
      final String field_0rmG7b;
      final Color HhALAg;
      final Stopwatch tWPfU0;
      boolean field_72RCQ4;

      PearlSpot(EnderPearlEntity var1, Vec3d var2, String var3, Color var4, Stopwatch var5) {
         this.bSCd = var1;
         this.field_0ni0Wwm2 = var2;
         this.field_0rmG7b = var3;
         this.HhALAg = var4;
         this.tWPfU0 = var5;
      }
   }
}
