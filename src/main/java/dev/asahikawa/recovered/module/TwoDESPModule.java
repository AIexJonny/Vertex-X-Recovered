package dev.asahikawa.recovered.module;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.FontManager;
import dev.asahikawa.recovered.other.Type020;
import dev.asahikawa.recovered.other.Type031;
import java.awt.Color;
import java.util.ArrayList;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector4d;

public class TwoDESPModule extends ClientModule {
   public static TwoDESPModule INSTANCE;
   private final EnumSetting<TwoDESPModule.TwoDESPMode> settings = this.register(new EnumSetting<>("Settings", TwoDESPModule.TwoDESPMode.Target));
   public final ColorSetting armorDuraColor = this.register(new ColorSetting("Armor Dura Color", new Color(3145472), () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Color) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final ColorSetting highHealthColor = this.register(new ColorSetting("High Health Color", new Color(0, 255, 0, 255), () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Color) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final ColorSetting midHealthColor = this.register(new ColorSetting("Mid Health Color", new Color(255, 255, 0, 255), () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Color) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final ColorSetting lowHealthColor = this.register(new ColorSetting("Low Health Color", new Color(255, 0, 0, 255), () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Color) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting outline = this.register(new BooleanSetting("Outline", true, () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Setting) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting renderHealth = this.register(new BooleanSetting("renderHealth", true, () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Setting) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting armorDura = this.register(new BooleanSetting("Armor Dura", true, () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Setting) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting effects = this.register(new BooleanSetting("Effects", true, () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Setting) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final NumberSetting duraScale = this.register(new NumberSetting("DuraScale", 1.0, 0.0, 2.0, 0.1, () -> this.armorDura.getValue()));
   private final BooleanSetting drawItemName = this.register(new BooleanSetting("draw Item Name", true, () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Setting) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting drawItemCount = this.register(new BooleanSetting("draw Item Count", true, () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Setting && this.drawItemName.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final ColorSetting itemCountColor = this.register(new ColorSetting("Item Count Color", new Color(255, 255, 0, 255), () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Color && this.drawItemCount.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   public final ColorSetting itemNameColor = this.register(new ColorSetting("Item Name Color", new Color(255, 255, 255, 255), () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Color && this.drawItemName.getValue()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting customFont = this.register(new BooleanSetting("CustomFont", true, () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Setting) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting players = this.register(new BooleanSetting("Players", true, () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Target) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting friends = this.register(new BooleanSetting("Friends", true, () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Target) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting crystals = this.register(new BooleanSetting("Crystals", true, () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Target) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting creatures = this.register(new BooleanSetting("Creatures", false, () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Target) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting monsters = this.register(new BooleanSetting("Monsters", false, () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Target) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting ambients = this.register(new BooleanSetting("Ambients", false, () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Target) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final BooleanSetting others = this.register(new BooleanSetting("Others", false, () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Target) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final ColorSetting playersBox = this.register(new ColorSetting("PlayersBox", new Color(16749056), () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Color) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final ColorSetting friendsBox = this.register(new ColorSetting("FriendsBox", new Color(3211008), () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Color) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final ColorSetting crystalsBox = this.register(new ColorSetting("CrystalsBox", new Color(48127), () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Color) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final ColorSetting creaturesBox = this.register(new ColorSetting("CreaturesBox", new Color(10527910), () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Color) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final ColorSetting monstersBox = this.register(new ColorSetting("MonstersBox", new Color(16711680), () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Color) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final ColorSetting ambientsBox = this.register(new ColorSetting("AmbientsBox", new Color(8061183), () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Color) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));
   private final ColorSetting othersBox = this.register(new ColorSetting("OthersBox", new Color(16711778), () -> {
      boolean flag;
      if (this.settings.getValue() == TwoDESPModule.TwoDESPMode.Color) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }));

   public TwoDESPModule() {
      super("TwoDESP", ClientModule.Category.Render);
      this.setLocalizedName("2D透视");
      INSTANCE = this;
   }

   @Override
   public void onRender2D(DrawContext var1, float var2) {
      if (!isClientUnavailable()) {
         Matrix4f matrix4f = var1.getMatrices().peek().getPositionMatrix();
         RenderSystem.enableBlend();
         RenderSystem.setShader(GameRenderer::getPositionColorProgram);
         BufferBuilder bufferbuilder = null;
         boolean flag = false;

         for (Entity entity : Frog.THREAD.method229()) {
            if (this.method950(entity)) {
               if (bufferbuilder == null) {
                  bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
               }

               if (this.method952(bufferbuilder, entity, matrix4f, var1)) {
                  flag = true;
               }
            }
         }

         if (flag && bufferbuilder != null) {
            BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
         }

         RenderSystem.disableBlend();

         for (Entity entity1 : Frog.THREAD.method229()) {
            if (this.method950(entity1)) {
               this.method954(entity1, var1);
            }
         }
      }
   }

   public boolean method950(Entity var1) {
      if (var1 == null) {
         return false;
      }

      if (mc.player == null) {
         return false;
      }

      if (var1 instanceof PlayerEntity) {
         if (var1 == mc.player && mc.options.getPerspective().isFirstPerson()) {
            return false;
         } else {
            return Frog.FRIEND.method1585((PlayerEntity)var1) ? this.friends.getValue() : this.players.getValue();
         }
      } else {
         if (var1 instanceof EndCrystalEntity) {
            return this.crystals.getValue();
         }

         return switch (var1.getType().getSpawnGroup()) {
            case CREATURE, WATER_CREATURE -> this.creatures.getValue();
            case MONSTER -> this.monsters.getValue();
            case AMBIENT, WATER_AMBIENT -> this.ambients.getValue();
            default -> this.others.getValue();
         };
      }
   }

   public Color method951(Entity var1) {
      if (var1 == null) {
         return new Color(-1);
      }

      if (var1 instanceof PlayerEntity) {
         return Frog.FRIEND.method1585((PlayerEntity)var1) ? this.friendsBox.getValue() : this.playersBox.getValue();
      }

      if (var1 instanceof EndCrystalEntity) {
         return this.crystalsBox.getValue();
      }

      return switch (var1.getType().getSpawnGroup()) {
         case CREATURE, WATER_CREATURE -> this.creaturesBox.getValue();
         case MONSTER -> this.monstersBox.getValue();
         case AMBIENT, WATER_AMBIENT -> this.ambientsBox.getValue();
         default -> this.othersBox.getValue();
      };
   }

   public boolean method952(BufferBuilder var1, Entity var2, Matrix4f var3, DrawContext var4) {
      double d0 = Type020.method482(var2.lastRenderX, var2.getX(), mc.getRenderTickCounter().getTickDelta(true));
      double d1 = Type020.method482(var2.lastRenderY, var2.getY(), mc.getRenderTickCounter().getTickDelta(true));
      double d2 = Type020.method482(var2.lastRenderZ, var2.getZ(), mc.getRenderTickCounter().getTickDelta(true));
      Box box = var2.getBoundingBox();
      Box box1 = new Box(
         box.minX - var2.getX() + d0 - 0.05,
         box.minY - var2.getY() + d1,
         box.minZ - var2.getZ() + d2 - 0.05,
         box.maxX - var2.getX() + d0 + 0.05,
         box.maxY - var2.getY() + d1 + 0.15,
         box.maxZ - var2.getZ() + d2 + 0.05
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
      Color color = this.method951(var2);
      Vector4d vector4d = null;

      for (Vec3d vec3d : avec3d) {
         vec3d = Type031.method690(new Vec3d(vec3d.x, vec3d.y, vec3d.z));
         if (vec3d.z > 0.0 && vec3d.z < 1.0) {
            if (vector4d == null) {
               vector4d = new Vector4d(vec3d.x, vec3d.y, vec3d.z, 0.0);
            }

            vector4d.x = Math.min(vec3d.x, vector4d.x);
            vector4d.y = Math.min(vec3d.y, vector4d.y);
            vector4d.z = Math.max(vec3d.x, vector4d.z);
            vector4d.w = Math.max(vec3d.y, vector4d.w);
         }
      }

      if (vector4d == null) {
         return false;
      }

      double d6 = vector4d.x;
      double d7 = vector4d.y;
      double d3 = vector4d.z;
      double d4 = vector4d.w;
      if (this.outline.getValue()) {
         float f52 = (float)(d6 - 1.0);
         float f53 = (float)d7;
         float f55 = (float)(d4 - d7 + 0.5);
         Color color2 = Color.BLACK;
         float f5 = f55;
         float f4 = 1.5F;
         float f3 = f53;
         float f2 = f52;
         Matrix4f matrix4f = var3;
         BufferBuilder bufferbuilder = var1;
         this.method953(
            bufferbuilder,
            matrix4f,
            (long)Float.floatToRawIntBits(f2) << 32 | Float.floatToRawIntBits(f3) & 4294967295L,
            (long)Float.floatToRawIntBits(f4) << 32 | Float.floatToRawIntBits(f5) & 4294967295L,
            color2
         );
         f52 = (float)(d6 - 1.0);
         f53 = (float)(d7 - 0.5);
         float f54 = (float)(d3 - d6 + 1.5);
         Color color3 = Color.BLACK;
         float f9 = 1.5F;
         float f8 = f54;
         float f7 = f53;
         float f6 = f52;
         Matrix4f matrix4f1 = var3;
         BufferBuilder bufferbuilder1 = var1;
         this.method953(
            bufferbuilder1,
            matrix4f1,
            (long)Float.floatToRawIntBits(f6) << 32 | Float.floatToRawIntBits(f7) & 4294967295L,
            (long)Float.floatToRawIntBits(f8) << 32 | Float.floatToRawIntBits(f9) & 4294967295L,
            color3
         );
         f52 = (float)(d3 - 1.0);
         f53 = (float)d7;
         f55 = (float)(d4 - d7 + 0.5);
         Color color4 = Color.BLACK;
         float f13 = f55;
         float f12 = 1.5F;
         float f11 = f53;
         float f10 = f52;
         Matrix4f matrix4f2 = var3;
         BufferBuilder bufferbuilder2 = var1;
         this.method953(
            bufferbuilder2,
            matrix4f2,
            (long)Float.floatToRawIntBits(f10) << 32 | Float.floatToRawIntBits(f11) & 4294967295L,
            (long)Float.floatToRawIntBits(f12) << 32 | Float.floatToRawIntBits(f13) & 4294967295L,
            color4
         );
         f52 = (float)(d6 - 1.0);
         f53 = (float)(d4 - 1.0);
         f54 = (float)(d3 - d6 + 1.5);
         Color color5 = Color.BLACK;
         float f17 = 1.5F;
         float f16 = f54;
         float f15 = f53;
         float f14 = f52;
         Matrix4f matrix4f3 = var3;
         BufferBuilder bufferbuilder3 = var1;
         this.method953(
            bufferbuilder3,
            matrix4f3,
            (long)Float.floatToRawIntBits(f14) << 32 | Float.floatToRawIntBits(f15) & 4294967295L,
            (long)Float.floatToRawIntBits(f16) << 32 | Float.floatToRawIntBits(f17) & 4294967295L,
            color5
         );
         f52 = (float)(d6 - 0.5);
         f53 = (float)d7;
         f55 = (float)(d4 - d7);
         Color color6 = color;
         float f21 = f55;
         float f20 = 0.5F;
         float f19 = f53;
         float f18 = f52;
         Matrix4f matrix4f4 = var3;
         BufferBuilder bufferbuilder4 = var1;
         this.method953(
            bufferbuilder4,
            matrix4f4,
            (long)Float.floatToRawIntBits(f18) << 32 | Float.floatToRawIntBits(f19) & 4294967295L,
            (long)Float.floatToRawIntBits(f20) << 32 | Float.floatToRawIntBits(f21) & 4294967295L,
            color6
         );
         f52 = (float)d6;
         f53 = (float)(d4 - 0.5);
         f54 = (float)(d3 - d6);
         Color color7 = color;
         float f25 = 0.5F;
         float f24 = f54;
         float f23 = f53;
         float f22 = f52;
         Matrix4f matrix4f5 = var3;
         BufferBuilder bufferbuilder5 = var1;
         this.method953(
            bufferbuilder5,
            matrix4f5,
            (long)Float.floatToRawIntBits(f22) << 32 | Float.floatToRawIntBits(f23) & 4294967295L,
            (long)Float.floatToRawIntBits(f24) << 32 | Float.floatToRawIntBits(f25) & 4294967295L,
            color7
         );
         f52 = (float)(d6 - 0.5);
         f53 = (float)d7;
         f54 = (float)(d3 - d6 + 0.5);
         Color color8 = color;
         float f29 = 0.5F;
         float f28 = f54;
         float f27 = f53;
         float f26 = f52;
         Matrix4f matrix4f6 = var3;
         BufferBuilder bufferbuilder6 = var1;
         this.method953(
            bufferbuilder6,
            matrix4f6,
            (long)Float.floatToRawIntBits(f26) << 32 | Float.floatToRawIntBits(f27) & 4294967295L,
            (long)Float.floatToRawIntBits(f28) << 32 | Float.floatToRawIntBits(f29) & 4294967295L,
            color8
         );
         f52 = (float)(d3 - 0.5);
         f53 = (float)d7;
         f55 = (float)(d4 - d7);
         Color color9 = color;
         float f33 = f55;
         float f32 = 0.5F;
         float f31 = f53;
         float f30 = f52;
         Matrix4f matrix4f7 = var3;
         BufferBuilder bufferbuilder7 = var1;
         this.method953(
            bufferbuilder7,
            matrix4f7,
            (long)Float.floatToRawIntBits(f30) << 32 | Float.floatToRawIntBits(f31) & 4294967295L,
            (long)Float.floatToRawIntBits(f32) << 32 | Float.floatToRawIntBits(f33) & 4294967295L,
            color9
         );
      }

      if (var2 instanceof LivingEntity livingentity && livingentity.getHealth() != 0.0F && this.renderHealth.getValue()) {
         float f46 = (float)(d6 - 4.0);
         float f48 = (float)d7;
         float f50 = (float)(d4 - d7);
         Color color10 = Color.BLACK;
         float f37 = f50;
         float f36 = 1.0F;
         float f35 = f48;
         float f34 = f46;
         Matrix4f matrix4f8 = var3;
         BufferBuilder bufferbuilder8 = var1;
         this.method953(
            bufferbuilder8,
            matrix4f8,
            (long)Float.floatToRawIntBits(f34) << 32 | Float.floatToRawIntBits(f35) & 4294967295L,
            (long)Float.floatToRawIntBits(f36) << 32 | Float.floatToRawIntBits(f37) & 4294967295L,
            color10
         );
         Color color1 = this.method955(livingentity.getHealth());
         float f = (float)(d4 - (d4 + (d7 - d4) * livingentity.getHealth() / livingentity.getMaxHealth()));
         f46 = (float)(d6 - 4.0);
         f48 = (float)(d4 - f);
         Color color11 = color1;
         float f41 = f;
         float f40 = 1.0F;
         float f39 = f48;
         float f38 = f46;
         Matrix4f matrix4f9 = var3;
         BufferBuilder bufferbuilder9 = var1;
         this.method953(
            bufferbuilder9,
            matrix4f9,
            (long)Float.floatToRawIntBits(f38) << 32 | Float.floatToRawIntBits(f39) & 4294967295L,
            (long)Float.floatToRawIntBits(f40) << 32 | Float.floatToRawIntBits(f41) & 4294967295L,
            color11
         );
      }

      if (var2 instanceof PlayerEntity playerentity && this.armorDura.getValue()) {
         double d8 = (d4 - d7) / 4.0;
         ArrayList<ItemStack> arraylist = new ArrayList();
         arraylist.add((ItemStack)playerentity.getInventory().armor.get(3));
         arraylist.add((ItemStack)playerentity.getInventory().armor.get(2));
         arraylist.add((ItemStack)playerentity.getInventory().armor.get(1));
         arraylist.add((ItemStack)playerentity.getInventory().armor.get(0));
         int i = -1;

         for (ItemStack itemstack : arraylist) {
            i++;
            if (!itemstack.isEmpty()) {
               float f1 = itemstack.getMaxDamage() - itemstack.getDamage();
               int j = (int)(f1 / itemstack.getMaxDamage() * 100.0F);
               double d5 = d8 * (j / 100) * this.duraScale.getFloat();
               d5 = Math.min(d8, d5);
               float f47 = (float)(d3 + 1.5);
               float f49 = (float)((float)d7 + d8 * i + 1.2 * (i + 1));
               float f51 = (float)d5;
               Color color12 = this.armorDuraColor.getValue();
               float f45 = f51;
               float f44 = 1.5F;
               float f43 = f49;
               float f42 = f47;
               Matrix4f matrix4f10 = var3;
               BufferBuilder bufferbuilder10 = var1;
               this.method953(
                  bufferbuilder10,
                  matrix4f10,
                  (long)Float.floatToRawIntBits(f42) << 32 | Float.floatToRawIntBits(f43) & 4294967295L,
                  (long)Float.floatToRawIntBits(f44) << 32 | Float.floatToRawIntBits(f45) & 4294967295L,
                  color12
               );
            }
         }
      }

      return true;
   }

   private void method953(BufferBuilder var1, Matrix4f var2, long var3, long var5, Color var7) {
      float f6 = Float.intBitsToFloat((int)(var3 >> 32));
      float var4 = Float.intBitsToFloat((int)var3);
      float f4 = f6;
      f6 = Float.intBitsToFloat((int)(var5 >> 32));
      float var6 = Float.intBitsToFloat((int)var5);
      float f5 = f6;
      float f = var7.getAlpha() / 255.0F;
      float f1 = var7.getRed() / 255.0F;
      float f2 = var7.getGreen() / 255.0F;
      float f3 = var7.getBlue() / 255.0F;
      var1.vertex(var2, f4, var4, 0.0F).color(f1, f2, f3, f);
      var1.vertex(var2, f4, var4 + var6, 0.0F).color(f1, f2, f3, f);
      var1.vertex(var2, f4 + f5, var4 + var6, 0.0F).color(f1, f2, f3, f);
      var1.vertex(var2, f4 + f5, var4, 0.0F).color(f1, f2, f3, f);
   }

   public void method954(Entity var1, DrawContext var2) {
      double d0 = Type020.method482(var1.lastRenderX, var1.getX(), mc.getRenderTickCounter().getTickDelta(true));
      double d1 = Type020.method482(var1.lastRenderY, var1.getY(), mc.getRenderTickCounter().getTickDelta(true));
      double d2 = Type020.method482(var1.lastRenderZ, var1.getZ(), mc.getRenderTickCounter().getTickDelta(true));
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
      Vector4d vector4d = null;

      for (Vec3d vec3d : avec3d) {
         vec3d = Type031.method690(new Vec3d(vec3d.x, vec3d.y, vec3d.z));
         if (vec3d.z > 0.0 && vec3d.z < 1.0) {
            if (vector4d == null) {
               vector4d = new Vector4d(vec3d.x, vec3d.y, vec3d.z, 0.0);
            }

            vector4d.x = Math.min(vec3d.x, vector4d.x);
            vector4d.y = Math.min(vec3d.y, vector4d.y);
            vector4d.z = Math.max(vec3d.x, vector4d.z);
            vector4d.w = Math.max(vec3d.y, vector4d.w);
         }
      }

      if (vector4d != null) {
         double d6 = vector4d.x;
         double d7 = vector4d.y;
         double d3 = vector4d.z;
         double d4 = vector4d.w;
         if (var1 instanceof ItemEntity itementity && this.drawItemName.getValue()) {
            float f = (float)((d3 - d6) / 2.0);
            float f1 = FontManager.field_18LrfxnG != null
               ? FontManager.field_18LrfxnG.getWidth(itementity.getDisplayName().getString())
               : Type031.method682(itementity.getDisplayName().getString());
            float f2 = (float)(d6 + f - f1 / 2.0F);
            int i = itementity.getStack().getCount();
            var2.drawText(mc.textRenderer, itementity.getDisplayName().getString(), (int)f2, (int)(d7 - 10.0), this.itemNameColor.getValue().getRGB(), false);
            if (this.drawItemCount.getValue()) {
               TextRenderer textrenderer = mc.textRenderer;
               int k = i;
               String s6 = " x" + k;
               TextRenderer textrenderer1 = mc.textRenderer;
               String s = itementity.getDisplayName().getString();
               var2.drawText(textrenderer, s6, (int)(f2 + textrenderer1.getWidth(s + " ")), (int)d7 - 10, this.itemCountColor.getValue().getRGB(), false);
            }
         }

         if (var1 instanceof PlayerEntity playerentity) {
            if (this.armorDura.getValue()) {
               double d8 = (d4 - d7) / 4.0;
               ArrayList<ItemStack> arraylist = new ArrayList();
               arraylist.add((ItemStack)playerentity.getInventory().armor.get(3));
               arraylist.add((ItemStack)playerentity.getInventory().armor.get(2));
               arraylist.add((ItemStack)playerentity.getInventory().armor.get(1));
               arraylist.add((ItemStack)playerentity.getInventory().armor.get(0));
               int l = -1;

               for (ItemStack itemstack : arraylist) {
                  l++;
                  if (!itemstack.isEmpty()) {
                     float f3 = itemstack.getMaxDamage() - itemstack.getDamage();
                     int j = (int)(f3 / itemstack.getMaxDamage() * 100.0F);
                     double d5 = d8 * (j / 100.0) * this.duraScale.getFloat();
                     d5 = Math.min(d8, d5);
                     var2.drawItem(itemstack, (int)(d3 + 4.0), (int)(d7 + d8 * l + 1.2 * (l + 1) + d5 / 2.0));
                  }
               }
            }

            if (this.effects.getValue()) {
               float f6 = (float)d7 - 20.0F;

               for (StatusEffectInstance statuseffectinstance : playerentity.getStatusEffects()) {
                  StatusEffect statuseffect = (StatusEffect)statuseffectinstance.getEffectType().value();
                  String s3 = statuseffect.getName().getString();
                  int i1 = statuseffectinstance.getDuration();
                  String s4;
                  if (i1 >= 72000) {
                     int j1 = i1 / 72000;
                     int i2 = i1 % 72000 / 1200;
                     s4 = String.format("%dh%dm", j1, i2);
                  } else if (i1 >= 1200) {
                     int k1 = i1 / 1200;
                     int j2 = i1 % 1200 / 20;
                     s4 = String.format("%dm%ds", k1, j2);
                  } else {
                     int l1 = i1 / 20;
                     s4 = String.format("%ds", l1);
                  }

                  String s2 = s4;
                  String s1 = s3;
                  String s5 = s1 + " " + s2;
                  int k2 = statuseffect.getColor();
                  float f4 = this.customFont.getValue() && FontManager.field_18LrfxnG != null ? FontManager.field_18LrfxnG.getWidth(s5) : Type031.method682(s5);
                  float f5 = (float)(d6 + (d3 - d6) / 2.0 - f4 / 2.0);
                  Type031.method687(var2, s5, f5, f6, k2, this.customFont.getValue(), false);
                  f6 -= 12.0F;
               }
            }
         }
      }
   }

   public Color method955(float var1) {
      if (var1 >= 20.0F) {
         return this.highHealthColor.getValue();
      } else {
         return 20.0F > var1 && var1 > 10.0F ? this.midHealthColor.getValue() : this.lowHealthColor.getValue();
      }
   }

   public enum TwoDESPMode {
      Setting,
      Target,
      Color;
   }
}
