package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.asm.accessors.IEntity;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.DrawUtil;
import dev.asahikawa.recovered.other.Type020;
import dev.asahikawa.recovered.other.Type031;
import dev.asahikawa.recovered.other.Type059;
import dev.asahikawa.recovered.other.Type067;
import dev.asahikawa.recovered.other.Type083;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.EndPortalBlockEntity;
import net.minecraft.block.entity.EnderChestBlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class ESPModule extends ClientModule {
   public static ESPModule INSTANCE;
   public final EnumSetting<ESPModule.RenderMode> mode = this.register(new EnumSetting<>("Mode", ESPModule.RenderMode.ThreeD));
   private final BooleanSetting n2DOutline = this.register(new BooleanSetting("2DOutline", true, () -> {
      boolean flag;
      if (this.mode.getValue() == ESPModule.RenderMode.TwoD) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting n2DHealth = this.register(new BooleanSetting("2DHealth", true, () -> {
      boolean flag;
      if (this.mode.getValue() == ESPModule.RenderMode.TwoD) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final ColorSetting highHealth = this.register(new ColorSetting("HighHealth", new Color(0, 255, 0, 255), () -> {
      boolean flag;
      if (this.mode.getValue() == ESPModule.RenderMode.TwoD) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final ColorSetting midHealth = this.register(new ColorSetting("MidHealth", new Color(255, 255, 0, 255), () -> {
      boolean flag;
      if (this.mode.getValue() == ESPModule.RenderMode.TwoD) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final ColorSetting lowHealth = this.register(new ColorSetting("LowHealth", new Color(255, 0, 0, 255), () -> {
      boolean flag;
      if (this.mode.getValue() == ESPModule.RenderMode.TwoD) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting n2DArmorDura = this.register(new BooleanSetting("2DArmorDura", true, () -> {
      boolean flag;
      if (this.mode.getValue() == ESPModule.RenderMode.TwoD) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final ColorSetting armorDuraColor = this.register(new ColorSetting("ArmorDuraColor", new Color(3145472), () -> {
      boolean flag;
      if (this.mode.getValue() == ESPModule.RenderMode.TwoD && this.n2DArmorDura.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting duraScale = this.register(new NumberSetting("DuraScale", 1.0, 0.0, 2.0, 0.1, () -> {
      boolean flag;
      if (this.mode.getValue() == ESPModule.RenderMode.TwoD && this.n2DArmorDura.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final BooleanSetting target = this.register(new BooleanSetting("Target", true).method1830());
   public final BooleanSetting self = this.register(new BooleanSetting("Self", false, this.target::Fuhpk));
   private final ColorSetting endPortalFill = this.register(new ColorSetting("EndPortalFill", new Color(255, 243, 129, 100), () -> {
      boolean flag;
      if (this.mode.getValue() != ESPModule.RenderMode.TwoD && this.target.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method207(false));
   private final ColorSetting endPortalOutline = this.register(new ColorSetting("EndPortalOutline", new Color(255, 243, 129, 100), () -> {
      boolean flag;
      if (this.mode.getValue() != ESPModule.RenderMode.TwoD && this.target.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method207(false));
   private final ColorSetting itemFill = this.register(new ColorSetting("ItemFill", new Color(255, 255, 255, 100), this.target::Fuhpk).method207(true));
   private final ColorSetting itemOutline = this.register(new ColorSetting("ItemOutline", new Color(255, 255, 255, 100), this.target::Fuhpk).method207(true));
   private final ColorSetting playerFill = this.register(new ColorSetting("PlayerFill", new Color(255, 255, 255, 100), this.target::Fuhpk).method207(true));
   private final ColorSetting playerOutline = this.register(
      new ColorSetting("PlayerOutline", new Color(255, 255, 255, 100), this.target::Fuhpk).method207(true)
   );
   private final ColorSetting chestFill = this.register(new ColorSetting("ChestFill", new Color(255, 198, 123, 100), () -> {
      boolean flag;
      if (this.mode.getValue() != ESPModule.RenderMode.TwoD && this.target.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method207(false));
   private final ColorSetting chestOutline = this.register(new ColorSetting("ChestOutline", new Color(255, 198, 123, 100), () -> {
      boolean flag;
      if (this.mode.getValue() != ESPModule.RenderMode.TwoD && this.target.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method207(false));
   private final ColorSetting enderChestFill = this.register(new ColorSetting("EnderChestFill", new Color(255, 100, 255, 100), () -> {
      boolean flag;
      if (this.mode.getValue() != ESPModule.RenderMode.TwoD && this.target.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method207(false));
   private final ColorSetting enderChestOutline = this.register(new ColorSetting("EnderChestOutline", new Color(255, 100, 255, 100), () -> {
      boolean flag;
      if (this.mode.getValue() != ESPModule.RenderMode.TwoD && this.target.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method207(false));
   private final ColorSetting shulkerBoxFill = this.register(new ColorSetting("ShulkerBoxFill", new Color(15, 255, 255, 100), () -> {
      boolean flag;
      if (this.mode.getValue() != ESPModule.RenderMode.TwoD && this.target.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method207(false));
   private final ColorSetting shulkerBoxOutline = this.register(new ColorSetting("ShulkerBoxOutline", new Color(15, 255, 255, 100), () -> {
      boolean flag;
      if (this.mode.getValue() != ESPModule.RenderMode.TwoD && this.target.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }).method207(false));
   public final BooleanSetting itemName = this.register(new BooleanSetting("ItemName", false).method1830());
   public final BooleanSetting customName = this.register(new BooleanSetting("CustomName", false, this.itemName::Fuhpk));
   public final BooleanSetting count = this.register(new BooleanSetting("Count", true, this.itemName::Fuhpk));
   private final ColorSetting text = this.register(new ColorSetting("Text", new Color(255, 255, 255, 255), this.itemName::Fuhpk));
   public final BooleanSetting pearlOwner = this.register(new BooleanSetting("PearlOwner", true));

   public ESPModule() {
      super("ESP", ClientModule.Category.Render);
      this.setLocalizedName("透视");
      INSTANCE = this;
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      if (this.mode.getValue() != ESPModule.RenderMode.TwoD) {
         if (this.itemName.getValue()) {
            for (Entity entity : Frog.THREAD.method229()) {
               if (entity instanceof ItemEntity itementity) {
                  int i = itementity.getStack().getCount();
                  String s4;
                  if (this.count.getValue() && i > 1) {
                     int j = i;
                     s4 = " x" + j;
                  } else {
                     s4 = "";
                  }

                  String s = s4;
                  String s1 = (this.customName.getValue() ? itementity.getStack().getName() : itementity.getStack().getItem().getName()).getString();
                  String s3 = s;
                  String s2 = s1;
                  Type059.method1425(
                     s2 + s3,
                     ((IEntity)itementity)
                        .getDimensions()
                        .getBoxAt(
                           new Vec3d(
                              Type020.method482(itementity.lastRenderX, itementity.getX(), mc.getRenderTickCounter().getTickDelta(true)),
                              Type020.method482(itementity.lastRenderY, itementity.getY(), mc.getRenderTickCounter().getTickDelta(true)),
                              Type020.method482(itementity.lastRenderZ, itementity.getZ(), mc.getRenderTickCounter().getTickDelta(true))
                           )
                        )
                        .expand(0.0, 0.1, 0.0)
                        .getCenter()
                        .add(0.0, 0.5, 0.0),
                     this.text.getValue()
                  );
               }
            }
         }

         if (this.target.getValue()) {
            if (this.itemFill.g55D5fC || this.playerFill.g55D5fC) {
               for (Entity entity1 : Frog.THREAD.method229()) {
                  if (!(entity1 instanceof ItemEntity) || !this.itemFill.g55D5fC && !this.itemOutline.g55D5fC) {
                     if ((entity1 != mc.player || this.self.getValue() && !mc.options.getPerspective().isFirstPerson())
                        && entity1 instanceof PlayerEntity
                        && (this.playerFill.g55D5fC || this.playerOutline.g55D5fC)) {
                        Color color1 = this.playerFill.getValue();
                        Type059.method1433(
                           var1,
                           ((IEntity)entity1)
                              .getDimensions()
                              .getBoxAt(
                                 new Vec3d(
                                    Type020.method482(entity1.lastRenderX, entity1.getX(), mc.getRenderTickCounter().getTickDelta(true)),
                                    Type020.method482(entity1.lastRenderY, entity1.getY(), mc.getRenderTickCounter().getTickDelta(true)),
                                    Type020.method482(entity1.lastRenderZ, entity1.getZ(), mc.getRenderTickCounter().getTickDelta(true))
                                 )
                              )
                              .expand(0.0, 0.1, 0.0),
                           color1,
                           this.playerOutline.getValue(),
                           this.playerOutline.g55D5fC,
                           this.playerFill.g55D5fC
                        );
                     }
                  } else {
                     Color color = this.itemFill.getValue();
                     Type059.method1433(
                        var1,
                        ((IEntity)entity1)
                           .getDimensions()
                           .getBoxAt(
                              new Vec3d(
                                 Type020.method482(entity1.lastRenderX, entity1.getX(), mc.getRenderTickCounter().getTickDelta(true)),
                                 Type020.method482(entity1.lastRenderY, entity1.getY(), mc.getRenderTickCounter().getTickDelta(true)),
                                 Type020.method482(entity1.lastRenderZ, entity1.getZ(), mc.getRenderTickCounter().getTickDelta(true))
                              )
                           ),
                        color,
                        this.itemOutline.getValue(),
                        this.itemOutline.g55D5fC,
                        this.itemFill.g55D5fC
                     );
                  }
               }
            }

            for (BlockEntity blockentity : Type083.method1774()) {
               if (!(blockentity instanceof ChestBlockEntity) || !this.chestFill.g55D5fC && !this.chestOutline.g55D5fC) {
                  if (!(blockentity instanceof EnderChestBlockEntity) || !this.enderChestFill.g55D5fC && !this.enderChestOutline.g55D5fC) {
                     if (!(blockentity instanceof ShulkerBoxBlockEntity) || !this.shulkerBoxFill.g55D5fC && !this.shulkerBoxOutline.g55D5fC) {
                        if (blockentity instanceof EndPortalBlockEntity && (this.endPortalFill.g55D5fC || this.endPortalOutline.g55D5fC)) {
                           Box box3 = new Box(blockentity.getPos());
                           Type059.method1433(
                              var1,
                              box3,
                              this.endPortalFill.getValue(),
                              this.endPortalOutline.getValue(),
                              this.endPortalOutline.g55D5fC,
                              this.endPortalFill.g55D5fC
                           );
                        }
                     } else {
                        Box box2 = new Box(blockentity.getPos());
                        Type059.method1433(
                           var1,
                           box2,
                           this.shulkerBoxFill.getValue(),
                           this.shulkerBoxOutline.getValue(),
                           this.shulkerBoxOutline.g55D5fC,
                           this.shulkerBoxFill.g55D5fC
                        );
                     }
                  } else {
                     Box box1 = new Box(blockentity.getPos());
                     Type059.method1433(
                        var1,
                        box1,
                        this.enderChestFill.getValue(),
                        this.enderChestOutline.getValue(),
                        this.enderChestOutline.g55D5fC,
                        this.enderChestFill.g55D5fC
                     );
                  }
               } else {
                  Box box = new Box(blockentity.getPos());
                  Type059.method1433(var1, box, this.chestFill.getValue(), this.chestOutline.getValue(), this.chestOutline.g55D5fC, this.chestFill.g55D5fC);
               }
            }
         }
      }
   }

   @Override
   public void onRender2D(DrawContext var1, float var2) {
      if (this.mode.getValue() == ESPModule.RenderMode.TwoD) {
         if (!isClientUnavailable()) {
            if (this.target.getValue()) {
               for (Entity entity : Frog.THREAD.method229()) {
                  if (entity instanceof ItemEntity) {
                     byte b0 = this.itemOutline.g55D5fC ? (byte)1 : (byte)0;
                     byte b1 = this.itemFill.g55D5fC ? (byte)1 : (byte)0;
                     if (b0 != 0 || b1 != 0) {
                        MatrixStack matrixstack3 = var1.getMatrices();
                        Color color6 = this.itemOutline.getValue();
                        Color color7 = this.itemFill.getValue();
                        boolean flag = false;
                        float f = var2;
                        byte b3 = b1;
                        byte b2 = b0;
                        Color color1 = color7;
                        Color color = color6;
                        Entity entity1 = entity;
                        MatrixStack matrixstack = matrixstack3;
                        this.method1272(matrixstack, entity1, color, color1, (long)b2 << 32 | b3 & 4294967295L, f, flag);
                     }
                  } else if ((entity != mc.player || this.self.getValue() && !mc.options.getPerspective().isFirstPerson()) && entity instanceof PlayerEntity) {
                     byte b6 = this.playerOutline.g55D5fC ? (byte)1 : (byte)0;
                     byte b7 = this.playerFill.g55D5fC ? (byte)1 : (byte)0;
                     if (b6 != 0 || b7 != 0) {
                        MatrixStack matrixstack2 = var1.getMatrices();
                        Color color4 = this.playerOutline.getValue();
                        Color color5 = this.playerFill.getValue();
                        boolean flag1 = true;
                        float f1 = var2;
                        byte b5 = b7;
                        byte b4 = b6;
                        Color color3 = color5;
                        Color color2 = color4;
                        Entity entity2 = entity;
                        MatrixStack matrixstack1 = matrixstack2;
                        this.method1272(matrixstack1, entity2, color2, color3, (long)b4 << 32 | b5 & 4294967295L, f1, flag1);
                     }
                  }
               }
            }

            if (this.itemName.getValue()) {
               for (Entity entity3 : Frog.THREAD.method229()) {
                  if (entity3 instanceof ItemEntity) {
                     this.method1278(var1, (ItemEntity)entity3, var2);
                  }
               }
            }
         }
      }
   }

   private void method1272(MatrixStack var1, Entity var2, Color var3, Color var4, long var5, float var7, boolean var8) {
      int j = (int)(var5 >> 32);
      int var6 = (int)var5;
      int i = j;
      double[] adouble = this.method1277(var2, var7);
      if (adouble != null) {
         float f = (float)adouble[0];
         float f1 = (float)adouble[1];
         float f2 = (float)adouble[2];
         float f3 = (float)adouble[3];
         if (!(f2 - f <= 0.0F) && !(f3 - f1 <= 0.0F)) {
            if (var6 != 0) {
               DrawUtil.method551(var1, f, f1, f2 - f, f3 - f1, var4);
            }

            if (i != 0) {
               Color color = var3;
               float f7 = f3;
               float f6 = f2;
               float f5 = f1;
               float f4 = f;
               MatrixStack matrixstack = var1;
               this.method1273(
                  matrixstack,
                  (long)Float.floatToRawIntBits(f4) << 32 | Float.floatToRawIntBits(f5) & 4294967295L,
                  (long)Float.floatToRawIntBits(f6) << 32 | Float.floatToRawIntBits(f7) & 4294967295L,
                  color
               );
            }

            if (this.n2DHealth.getValue() && var2 instanceof LivingEntity livingentity && livingentity.getMaxHealth() > 0.0F && livingentity.getHealth() > 0.0F
               )
             {
               LivingEntity livingentity1 = livingentity;
               float f10 = f3;
               float f9 = f1;
               float f8 = f;
               MatrixStack matrixstack1 = var1;
               this.method1274(matrixstack1, (long)Float.floatToRawIntBits(f8) << 32 | Float.floatToRawIntBits(f9) & 4294967295L, f10, livingentity1);
            }

            if (var8 && this.n2DArmorDura.getValue() && var2 instanceof PlayerEntity playerentity) {
               float f13 = f3;
               float f12 = f1;
               float f11 = f2;
               MatrixStack matrixstack2 = var1;
               this.method1276(matrixstack2, (long)Float.floatToRawIntBits(f11) << 32 | Float.floatToRawIntBits(f12) & 4294967295L, f13, playerentity);
            }
         }
      }
   }

   private void method1273(MatrixStack var1, long var2, long var4, Color var6) {
      float f2 = Float.intBitsToFloat((int)(var2 >> 32));
      float var3 = Float.intBitsToFloat((int)var2);
      float f = f2;
      f2 = Float.intBitsToFloat((int)(var4 >> 32));
      float var5 = Float.intBitsToFloat((int)var4);
      float f1 = f2;
      if (this.n2DOutline.getValue()) {
         DrawUtil.method551(var1, f - 1.0F, var3, 1.5F, var5 - var3 + 0.5F, Color.BLACK);
         DrawUtil.method551(var1, f - 1.0F, var3 - 0.5F, f1 - f + 1.5F, 1.5F, Color.BLACK);
         DrawUtil.method551(var1, f1 - 1.0F, var3, 1.5F, var5 - var3 + 0.5F, Color.BLACK);
         DrawUtil.method551(var1, f - 1.0F, var5 - 1.0F, f1 - f + 1.5F, 1.5F, Color.BLACK);
      }

      DrawUtil.method551(var1, f - 0.5F, var3, 0.5F, var5 - var3, var6);
      DrawUtil.method551(var1, f, var5 - 0.5F, f1 - f, 0.5F, var6);
      DrawUtil.method551(var1, f - 0.5F, var3, f1 - f + 0.5F, 0.5F, var6);
      DrawUtil.method551(var1, f1 - 0.5F, var3, 0.5F, var5 - var3, var6);
   }

   private void method1274(MatrixStack var1, long var2, float var4, LivingEntity var5) {
      float f5 = Float.intBitsToFloat((int)(var2 >> 32));
      float var3 = Float.intBitsToFloat((int)var2);
      float f4 = f5;
      float f = var4 - var3;
      float f1 = var5.getHealth();
      float f2 = var5.getMaxHealth();
      float f3 = Math.max(0.0F, Math.min(1.0F, f1 / f2));
      DrawUtil.method551(var1, f4 - 4.0F, var3, 1.0F, f, Color.BLACK);
      DrawUtil.method551(var1, f4 - 4.0F, var4 - f * f3, 1.0F, f * f3, this.method1275(f1));
   }

   private Color method1275(float var1) {
      if (var1 >= 20.0F) {
         return this.highHealth.getValue();
      } else {
         return var1 > 10.0F ? this.midHealth.getValue() : this.lowHealth.getValue();
      }
   }

   private void method1276(MatrixStack var1, long var2, float var4, PlayerEntity var5) {
      float f7 = Float.intBitsToFloat((int)(var2 >> 32));
      float var3 = Float.intBitsToFloat((int)var2);
      float f6 = f7;
      float f = var4 - var3;
      float f1 = f / 4.0F;
      ArrayList arraylist = new ArrayList();
      arraylist.add((ItemStack)var5.getInventory().armor.get(3));
      arraylist.add((ItemStack)var5.getInventory().armor.get(2));
      arraylist.add((ItemStack)var5.getInventory().armor.get(1));
      arraylist.add((ItemStack)var5.getInventory().armor.get(0));

      for (int i = 0; i < arraylist.size(); i++) {
         ItemStack itemstack = (ItemStack)arraylist.get(i);
         if (!itemstack.isEmpty() && itemstack.getMaxDamage() > 0) {
            float f2 = (float)(itemstack.getMaxDamage() - itemstack.getDamage()) / itemstack.getMaxDamage();
            f2 = Math.max(0.0F, Math.min(1.0F, f2));
            float f3 = var3 + f1 * i;
            float f4 = f3 + f1;
            float f5 = f1 * f2 * this.duraScale.getFloat();
            f5 = Math.min(f1, f5);
            DrawUtil.method551(var1, f6 + 1.5F, f4 - f5, 1.5F, f5, this.armorDuraColor.getValue());
         }
      }
   }

   private double[] method1277(Entity var1, float var2) {
      double d0 = Type020.method482(var1.lastRenderX, var1.getX(), var2);
      double d1 = Type020.method482(var1.lastRenderY, var1.getY(), var2);
      double d2 = Type020.method482(var1.lastRenderZ, var1.getZ(), var2);
      Box box = var1.getBoundingBox();
      Box box1 = new Box(
         box.minX - var1.getX() + d0 - 0.05,
         box.minY - var1.getY() + d1,
         box.minZ - var1.getZ() + d2 - 0.05,
         box.maxX - var1.getX() + d0 + 0.05,
         box.maxY - var1.getY() + d1 + 0.15,
         box.maxZ - var1.getZ() + d2 + 0.05
      );
      Vec3d[] avec3d = new Vec3d[]{
         new Vec3d(box1.minX, box1.minY, box1.minZ),
         new Vec3d(box1.minX, box1.maxY, box1.minZ),
         new Vec3d(box1.maxX, box1.minY, box1.minZ),
         new Vec3d(box1.maxX, box1.maxY, box1.minZ),
         new Vec3d(box1.minX, box1.minY, box1.maxZ),
         new Vec3d(box1.minX, box1.maxY, box1.maxZ),
         new Vec3d(box1.maxX, box1.minY, box1.maxZ),
         new Vec3d(box1.maxX, box1.maxY, box1.maxZ)
      };
      double d3 = Double.POSITIVE_INFINITY;
      double d4 = Double.POSITIVE_INFINITY;
      double d5 = Double.NEGATIVE_INFINITY;
      double d6 = Double.NEGATIVE_INFINITY;
      boolean flag = false;

      for (Vec3d vec3d : avec3d) {
         Vec3d vec3d1 = Type031.method690(new Vec3d(vec3d.x, vec3d.y, vec3d.z));
         if (vec3d1.z > 0.0 && vec3d1.z < 1.0) {
            flag = true;
            d3 = Math.min(vec3d1.x, d3);
            d4 = Math.min(vec3d1.y, d4);
            d5 = Math.max(vec3d1.x, d5);
            d6 = Math.max(vec3d1.y, d6);
         }
      }

      return !flag ? null : new double[]{d3, d4, d5, d6};
   }

   private void method1278(DrawContext var1, ItemEntity var2, float var3) {
      double[] adouble = this.method1277(var2, var3);
      if (adouble != null) {
         int i = var2.getStack().getCount();
         String s5;
         if (this.count.getValue() && i > 1) {
            int k = i;
            s5 = " x" + k;
         } else {
            s5 = "";
         }

         String s = s5;
         Text textx;
         if (this.customName.getValue()) {
            textx = var2.getStack().getName();
         } else {
            textx = var2.getStack().getItem().getName();
         }

         String s1 = textx.getString();
         String s4 = s;
         String s3 = s1;
         String s2 = s3 + s4;
         int j = mc.textRenderer.getWidth(s2);
         float f = (float)(adouble[0] + (adouble[2] - adouble[0]) / 2.0 - j / 2.0);
         var1.drawText(mc.textRenderer, s2, (int)f, (int)(adouble[1] - 10.0), this.text.getValue().getRGB(), false);
      }
   }

   @EventHandler
   public void method1279(Type067 var1) {
      if (!isClientUnavailable()) {
         Entity entity;
         if (this.pearlOwner.getValue() && (entity = var1.method508()) instanceof EnderPearlEntity) {
            EnderPearlEntity enderpearlentity = (EnderPearlEntity)entity;
            if (enderpearlentity.getOwner() != null) {
               enderpearlentity.setCustomName(enderpearlentity.getOwner().getName());
               enderpearlentity.setCustomNameVisible(true);
            } else {
               mc.world
                  .getPlayers()
                  .stream()
                  .min(
                     Comparator.comparingDouble(
                        var1x -> var1x.getPos().distanceTo(new Vec3d(enderpearlentity.getX(), enderpearlentity.getY(), enderpearlentity.getZ()))
                     )
                  )
                  .ifPresent(var1x -> {
                     enderpearlentity.setCustomName(var1x.getName());
                     enderpearlentity.setCustomNameVisible(true);
                  });
            }
         }
      }
   }

   private enum RenderMode {
      ThreeD,
      TwoD;
   }
}
