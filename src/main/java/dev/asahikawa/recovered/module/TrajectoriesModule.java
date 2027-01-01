package dev.asahikawa.recovered.module;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.other.ColorUtil;
import dev.asahikawa.recovered.other.Type020;
import dev.asahikawa.recovered.other.Type059;
import java.awt.Color;
import net.minecraft.block.Blocks;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.EggItem;
import net.minecraft.item.EnderPearlItem;
import net.minecraft.item.ExperienceBottleItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.LingeringPotionItem;
import net.minecraft.item.SnowballItem;
import net.minecraft.item.SplashPotionItem;
import net.minecraft.item.TridentItem;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public class TrajectoriesModule extends ClientModule {
   static MatrixStack IMGw1m;
   private final ColorSetting hand = this.register(new ColorSetting("Hand", new Color(255, 255, 255, 255)).method207(true));
   private final ColorSetting pearl = this.register(new ColorSetting("Pearl", new Color(255, 255, 255, 255)).method207(true));
   private final ColorSetting arrow = this.register(new ColorSetting("Arrow", new Color(255, 255, 255, 255)).method207(true));
   private final ColorSetting xP = this.register(new ColorSetting("XP", new Color(255, 255, 255, 255)).method207(true));

   public TrajectoriesModule() {
      super("Trajectories", ClientModule.Category.Render);
      this.setLocalizedName("抛物线预测");
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      if (!isClientUnavailable()) {
         IMGw1m = var1;
         if (this.pearl.g55D5fC || this.arrow.g55D5fC || this.xP.g55D5fC) {
            RenderSystem.disableDepthTest();

            for (Entity entity : Frog.THREAD.method229()) {
               if (entity instanceof EnderPearlEntity && this.pearl.g55D5fC) {
                  this.method501(entity, this.pearl.getValue());
               }

               if (entity instanceof ArrowEntity && this.arrow.g55D5fC) {
                  this.method501(entity, this.arrow.getValue());
               }

               if (entity instanceof ExperienceBottleEntity && this.xP.g55D5fC) {
                  this.method501(entity, this.xP.getValue());
               }
            }

            RenderSystem.enableDepthTest();
         }

         if (this.hand.g55D5fC) {
            if (!mc.options.getPerspective().isFirstPerson()) {
               return;
            }

            ItemStack itemstack1 = mc.player.getMainHandStack();
            ItemStack itemstack = mc.player.getOffHandStack();
            Hand handx;
            if (!(itemstack1.getItem() instanceof BowItem)
               && !(itemstack1.getItem() instanceof CrossbowItem)
               && !this.method503(itemstack1.getItem())
               && !AutoPearlModule.INSTANCE.isEnabled()) {
               if (!(itemstack.getItem() instanceof BowItem) && !(itemstack.getItem() instanceof CrossbowItem) && !this.method503(itemstack.getItem())) {
                  return;
               }

               handx = Hand.OFF_HAND;
            } else {
               handx = Hand.MAIN_HAND;
            }

            RenderSystem.disableDepthTest();
            boolean flag = (Boolean)mc.options.getBobView().getValue();
            mc.options.getBobView().setValue(false);
            double d0 = Type020.method482(mc.player.prevX, mc.player.getX(), mc.getRenderTickCounter().getTickDelta(true));
            double d1 = Type020.method482(mc.player.prevY, mc.player.getY(), mc.getRenderTickCounter().getTickDelta(true));
            double d2 = Type020.method482(mc.player.prevZ, mc.player.getZ(), mc.getRenderTickCounter().getTickDelta(true));
            if (itemstack.getItem() instanceof CrossbowItem
                  && EnchantmentHelper.getLevel(
                        (RegistryEntry)mc.world.getRegistryManager().get(Enchantments.MULTISHOT.getRegistryRef()).getEntry(Enchantments.MULTISHOT).get(),
                        itemstack
                     )
                     != 0
               || itemstack1.getItem() instanceof CrossbowItem
                  && EnchantmentHelper.getLevel(
                        (RegistryEntry)mc.world.getRegistryManager().get(Enchantments.MULTISHOT.getRegistryRef()).getEntry(Enchantments.MULTISHOT).get(),
                        itemstack1
                     )
                     != 0) {
               this.method502(handx == Hand.OFF_HAND ? itemstack.getItem() : itemstack1.getItem(), mc.player.getYaw() - 10.0F, d0, d1, d2);
               this.method502(handx == Hand.OFF_HAND ? itemstack.getItem() : itemstack1.getItem(), mc.player.getYaw(), d0, d1, d2);
               this.method502(handx == Hand.OFF_HAND ? itemstack.getItem() : itemstack1.getItem(), mc.player.getYaw() + 10.0F, d0, d1, d2);
            } else {
               this.method502(handx == Hand.OFF_HAND ? itemstack.getItem() : itemstack1.getItem(), mc.player.getYaw(), d0, d1, d2);
            }

            mc.options.getBobView().setValue(flag);
            RenderSystem.enableDepthTest();
         }
      }
   }

   private void method501(Entity var1, Color var2) {
      double d0 = var1.getVelocity().x;
      double d1 = var1.getVelocity().y;
      double d2 = var1.getVelocity().z;
      if (d0 != 0.0 || d1 != 0.0 || d2 != 0.0) {
         double d3 = var1.getX();
         double d4 = var1.getY();
         double d5 = var1.getZ();

         for (int i = 0; i < 300; i++) {
            Vec3d vec3d = new Vec3d(d3, d4, d5);
            if (mc.world.getBlockState(new BlockPos((int)(d3 += d0), (int)(d4 += d1), (int)(d5 += d2))).getBlock() == Blocks.WATER) {
               d0 *= 0.8;
               d1 *= 0.8;
               d2 *= 0.8;
            } else {
               d0 *= 0.99;
               d1 *= 0.99;
               d2 *= 0.99;
            }

            double d6;
            if (var1 instanceof ArrowEntity) {
               double d7;
               d6 = d7 = d1 - 0.05F;
            } else {
               double d8;
               d6 = d8 = d1 - 0.03F;
            }

            d1 = d6;
            Vec3d vec3d1 = new Vec3d(d3, d4, d5);
            if (mc.world.raycast(new RaycastContext(vec3d, vec3d1, ShapeType.OUTLINE, FluidHandling.NONE, mc.player)) != null
                  && (
                     mc.world.raycast(new RaycastContext(vec3d, vec3d1, ShapeType.OUTLINE, FluidHandling.NONE, mc.player)).getType() == Type.ENTITY
                        || mc.world.raycast(new RaycastContext(vec3d, vec3d1, ShapeType.OUTLINE, FluidHandling.NONE, mc.player)).getType() == Type.BLOCK
                  )
               || d4 <= -65.0) {
               break;
            }

            int j = (int)Type020.method475(255.0F * ((i + 1) / 10.0F), 0.0F, 255.0F);
            Type059.method1436(vec3d, vec3d1, ColorUtil.method519(var2, j));
         }
      }
   }

   private void method502(Item var1, float var2, double var3, double var5, double var7) {
      var5 = var5 + mc.player.getEyeHeight(mc.player.getPose()) - 0.1000000014901161;
      if (var1 == mc.player.getMainHandStack().getItem()) {
         var3 -= MathHelper.cos(var2 / 180.0F * (float) Math.PI) * 0.16F;
         var7 -= MathHelper.sin(var2 / 180.0F * (float) Math.PI) * 0.16F;
      } else {
         var3 += MathHelper.cos(var2 / 180.0F * (float) Math.PI) * 0.16F;
         var7 += MathHelper.sin(var2 / 180.0F * (float) Math.PI) * 0.16F;
      }

      float f = this.method504(var1);
      double d0 = -MathHelper.sin(var2 / 180.0F * (float) Math.PI) * MathHelper.cos(mc.player.getPitch() / 180.0F * (float) Math.PI) * f;
      double d1 = -MathHelper.sin((mc.player.getPitch() - this.method506(var1)) / 180.0F * 3.141593F) * f;
      double d2 = MathHelper.cos(var2 / 180.0F * (float) Math.PI) * MathHelper.cos(mc.player.getPitch() / 180.0F * (float) Math.PI) * f;
      float f1 = mc.player.getItemUseTime() / 20.0F;
      f1 = (f1 * f1 + f1 * 2.0F) / 3.0F;
      if (f1 > 1.0F) {
         f1 = 1.0F;
      }

      float f2 = MathHelper.sqrt((float)(d0 * d0 + d1 * d1 + d2 * d2));
      d0 /= f2;
      d1 /= f2;
      d2 /= f2;
      float f3 = (var1 instanceof BowItem ? f1 * 2.0F : (var1 instanceof CrossbowItem ? 2.2F : 1.0F)) * this.method505(var1);
      d0 *= f3;
      d1 *= f3;
      d2 *= f3;
      d0 += mc.player.getVelocity().getX();
      d1 += mc.player.getVelocity().getY();
      d2 += mc.player.getVelocity().getZ();

      for (int i = 0; i < 300; i++) {
         Vec3d vec3d = new Vec3d(var3, var5, var7);
         if (mc.world.getBlockState(new BlockPos((int)(var3 += d0), (int)(var5 += d1), (int)(var7 += d2))).getBlock() == Blocks.WATER) {
            d0 *= 0.8;
            d1 *= 0.8;
            d2 *= 0.8;
         } else {
            d0 *= 0.99;
            d1 *= 0.99;
            d2 *= 0.99;
         }

         double d3;
         double d4;
         double d5;
         d1 = var1 instanceof BowItem
            ? (d3 = d1 - 0.05F)
            : (mc.player.getMainHandStack().getItem() instanceof CrossbowItem ? (d4 = d1 - 0.05F) : (d5 = d1 - 0.03F));
         Vec3d vec3d1 = new Vec3d(var3, var5, var7);

         for (Entity entity : Frog.THREAD.method229()) {
            if (!(entity instanceof ArrowEntity)
               && !entity.equals(mc.player)
               && entity.getBoundingBox().intersects(new Box(var3 - 0.3, var5 - 0.3, var7 - 0.3, var3 + 0.3, var5 + 0.3, var7 + 0.3))) {
               Type059.method1430(IMGw1m, entity.getBoundingBox(), this.hand.getValue());
               break;
            }
         }

         BlockHitResult blockhitresult;
         if ((blockhitresult = mc.world.raycast(new RaycastContext(vec3d, vec3d1, ShapeType.OUTLINE, FluidHandling.NONE, mc.player))) != null
            && blockhitresult.getType() == Type.BLOCK) {
            Type059.method1430(IMGw1m, new Box(blockhitresult.getBlockPos()), this.hand.getValue());
            break;
         }

         if (var5 <= -65.0) {
            break;
         }

         if (d0 != 0.0 || d1 != 0.0 || d2 != 0.0) {
            Type059.method1436(vec3d, vec3d1, this.hand.getValue());
         }
      }
   }

   private boolean method503(Item var1) {
      boolean flag;
      if (!(var1 instanceof EnderPearlItem)
         && !(var1 instanceof TridentItem)
         && !(var1 instanceof ExperienceBottleItem)
         && !(var1 instanceof SnowballItem)
         && !(var1 instanceof EggItem)
         && !(var1 instanceof SplashPotionItem)
         && !(var1 instanceof LingeringPotionItem)) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   private float method504(Item var1) {
      float f;
      if (var1 instanceof BowItem) {
         f = 1.0F;
      } else {
         f = 0.4F;
      }

      return f;
   }

   private float method505(Item var1) {
      if (var1 instanceof SplashPotionItem || var1 instanceof LingeringPotionItem) {
         return 0.5F;
      } else if (var1 instanceof ExperienceBottleItem) {
         return 0.59F;
      } else {
         return var1 instanceof TridentItem ? 2.0F : 1.5F;
      }
   }

   private int method506(Item var1) {
      return !(var1 instanceof SplashPotionItem) && !(var1 instanceof LingeringPotionItem) && !(var1 instanceof ExperienceBottleItem) ? 0 : 20;
   }
}
