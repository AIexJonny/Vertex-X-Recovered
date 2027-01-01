package dev.asahikawa.recovered.module;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.PathingHelper;
import dev.asahikawa.recovered.StringSetting;
import dev.asahikawa.recovered.other.Type014;
import java.awt.Color;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.Heightmap.Type;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;

public class AutoNavigateModule extends ClientModule {
   public static AutoNavigateModule INSTANCE;
   private static final double Fshx835I2 = 3.0;
   private static final double field_2l21c01D1 = 96.0;
   private static final double Js09 = 2048.0;
   private static final float p3s71N1 = 0.4F;
   private static final float field_0U3R9 = 0.12F;
   private static final float JO5i0z = 512.0F;
   private static final int YLrx7wZ = 20;
   private final StringSetting x = this.register(new StringSetting("X", ""));
   private final StringSetting z = this.register(new StringSetting("Z", ""));
   private final EnumSetting<AutoNavigateModule.Dimension> dimension = this.register(new EnumSetting<>("Dimension", AutoNavigateModule.Dimension.Auto));
   private final ColorSetting beamColor = this.register(new ColorSetting("BeamColor", new Color(189, 153, 255, 255)));
   private int field_4R1n = Integer.MIN_VALUE;
   private int oqi0I7bv = Integer.MIN_VALUE;
   private double field_0bmW;
   private int l6G5;
   private double DRxAEWf0;
   private Vec3d iwq7;
   private boolean z7l8s;
   private boolean nUL9IYPZC;
   private boolean gh27YTuQ;
   private int lCE8V6t7 = Integer.MIN_VALUE;
   private int YWWt1 = Integer.MIN_VALUE;
   private AutoNavigateModule.ElytraInfo Hg9y = new AutoNavigateModule.ElytraInfo();

   public AutoNavigateModule() {
      super("AutoNavigate", ClientModule.Category.Movement);
      this.setLocalizedName("自动寻路");
      INSTANCE = this;
   }

   @Override
   public void onEnable() {
      this.method1030();
      this.method1029();
      this.DRxAEWf0 = 0.0;
      this.iwq7 = null;
      this.field_4R1n = Integer.MIN_VALUE;
      this.oqi0I7bv = Integer.MIN_VALUE;
      this.l6G5 = 0;
      this.Hg9y = this.method1324();
      AutoNavigateModule.Coord autonavigatemodule$coord = this.method1336();
      if (autonavigatemodule$coord == null) {
         this.sendMessage("§7AutoNavigate: §fenter X and Z first.");
      } else if (this.jmOY()) {
         AutoNavigateModule.Coord autonavigatemodule$coord1 = this.method1337();
         int k1 = autonavigatemodule$coord.d7x8;
         int l1 = autonavigatemodule$coord.field_6z67;
         String s1 = this.method1319();
         int l = autonavigatemodule$coord1.field_6z67;
         int k = autonavigatemodule$coord1.d7x8;
         String s = s1;
         int j = l1;
         int i = k1;
         this.sendMessage("§7AutoNavigate: §fheading to §b" + i + ", " + j + "§7 (" + s + " §f→ §b" + k + ", " + l + "§7).");
      } else {
         int j1 = autonavigatemodule$coord.field_6z67;
         int i1 = autonavigatemodule$coord.d7x8;
         this.sendMessage("§7AutoNavigate: §fheading to §b" + i1 + ", " + j1 + "§7.");
      }
   }

   @Override
   public void onDisable() {
      this.method1030();
      this.method1029();
      this.DRxAEWf0 = 0.0;
      this.iwq7 = null;
      this.field_4R1n = Integer.MIN_VALUE;
      this.oqi0I7bv = Integer.MIN_VALUE;
   }

   @Override
   public void onTick() {
      this.disable();
   }

   @Override
   public String getInfo() {
      AutoNavigateModule.Coord autonavigatemodule$coord = this.method1336();
      if (autonavigatemodule$coord == null) {
         return null;
      }

      String s3;
      if (this.jmOY()) {
         String s1 = this.method1319();
         s3 = " " + s1;
      } else {
         s3 = "";
      }

      String s = s3;
      String s2 = s;
      int j = autonavigatemodule$coord.field_6z67;
      int i = autonavigatemodule$coord.d7x8;
      return i + ", " + j + s2;
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (!isClientUnavailable()) {
         this.Hg9y = this.method1324();
         AutoNavigateModule.Coord autonavigatemodule$coord = this.method1337();
         if (autonavigatemodule$coord == null) {
            this.method1333();
            this.DRxAEWf0 = 0.0;
            this.iwq7 = null;
            this.field_4R1n = Integer.MIN_VALUE;
            this.oqi0I7bv = Integer.MIN_VALUE;
         } else {
            int i = autonavigatemodule$coord.d7x8;
            int j = autonavigatemodule$coord.field_6z67;
            this.method1328();
            int l = j;
            int k = i;
            this.method1329((long)k << 32 | l & 4294967295L);
            int j1 = j;
            int i1 = i;
            if (this.method1334((long)i1 << 32 | j1 & 4294967295L) <= 3.0) {
               this.method1332();
               int l2 = j;
               int k2 = i;
               this.sendMessage("§aAutoNavigate: §freached §b" + k2 + ", " + l2 + "§7.");
               this.disable();
            } else {
               if (PathingHelper.field_2UzO) {
                  int l1 = j;
                  int k1 = i;
                  this.method1331((long)k1 << 32 | l1 & 4294967295L);
               } else {
                  int j2 = j;
                  int i2 = i;
                  this.method526((long)i2 << 32 | j2 & 4294967295L);
               }
            }
         }
      }
   }

   public double A3b5mhqG() {
      AutoNavigateModule.Coord autonavigatemodule$coord = this.method1337();
      if (autonavigatemodule$coord != null && mc.player != null) {
         int j = autonavigatemodule$coord.field_6z67;
         int i = autonavigatemodule$coord.d7x8;
         return this.method1334((long)i << 32 | j & 4294967295L);
      } else {
         return 0.0;
      }
   }

   public double V8sxcw() {
      double d0 = this.A3b5mhqG();
      double d1;
      if (this.method1340()) {
         d1 = d0 * 8.0;
      } else {
         d1 = d0 / 8.0;
      }

      return d1;
   }

   public boolean jmOY() {
      boolean flag;
      if (this.method1322() && this.method1338() != this.method1339()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public String method1319() {
      String s;
      if (this.method1338() == AutoNavigateModule.Dimension.Nether) {
         s = "NE";
      } else {
         s = "OW";
      }

      return s;
   }

   public double jzlPi0() {
      return this.DRxAEWf0 < 0.2 ? -1.0 : Math.max(0.0, (this.A3b5mhqG() - 3.0) / this.DRxAEWf0);
   }

   public double method1320() {
      return this.DRxAEWf0;
   }

   public int method697() {
      AutoNavigateModule.Coord autonavigatemodule$coord = this.method1337();
      int i;
      if (autonavigatemodule$coord == null) {
         i = 0;
      } else {
         i = autonavigatemodule$coord.d7x8;
      }

      return i;
   }

   public int method1321() {
      AutoNavigateModule.Coord autonavigatemodule$coord = this.method1337();
      int i;
      if (autonavigatemodule$coord == null) {
         i = 0;
      } else {
         i = autonavigatemodule$coord.field_6z67;
      }

      return i;
   }

   public boolean method1322() {
      boolean flag;
      if (this.method1337() != null) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public AutoNavigateModule.ElytraInfo method1323() {
      return this.Hg9y;
   }

   private AutoNavigateModule.ElytraInfo method1324() {
      AutoNavigateModule.ElytraInfo autonavigatemodule$elytrainfo = new AutoNavigateModule.ElytraInfo();
      if (mc.player == null) {
         return autonavigatemodule$elytrainfo;
      }

      ItemStack itemstack = mc.player.getEquippedStack(EquipmentSlot.CHEST);
      ItemStack itemstack1 = ItemStack.EMPTY;
      int i = itemstack.isOf(Items.ELYTRA) ? 1 : 0;

      for (ItemStack itemstack2 : mc.player.getInventory().main) {
         if (itemstack2.isOf(Items.ELYTRA)) {
            i++;
            if (itemstack1.isEmpty() || method1325(itemstack2) > method1325(itemstack1)) {
               itemstack1 = itemstack2;
            }
         }
      }

      ItemStack itemstack3 = mc.player.getOffHandStack();
      if (itemstack3.isOf(Items.ELYTRA)) {
         i++;
         if (itemstack1.isEmpty() || method1325(itemstack3) > method1325(itemstack1)) {
            itemstack1 = itemstack3;
         }
      }

      ItemStack itemstack4 = itemstack.isOf(Items.ELYTRA) ? itemstack : itemstack1;
      if (itemstack4.isEmpty()) {
         return autonavigatemodule$elytrainfo;
      }

      autonavigatemodule$elytrainfo.P6dqYVf = true;
      autonavigatemodule$elytrainfo.q06enlK = itemstack.isOf(Items.ELYTRA);
      autonavigatemodule$elytrainfo.field_3VCB5 = i;
      autonavigatemodule$elytrainfo.J6lg9oEr = Math.max(1, itemstack4.getMaxDamage());
      autonavigatemodule$elytrainfo.field_3NGmti58 = Math.max(0, autonavigatemodule$elytrainfo.J6lg9oEr - itemstack4.getDamage());
      autonavigatemodule$elytrainfo.WgU6 = (int)Math.round(autonavigatemodule$elytrainfo.field_3NGmti58 * 100.0 / autonavigatemodule$elytrainfo.J6lg9oEr);
      ItemEnchantmentsComponent itemenchantmentscomponent = EnchantmentHelper.getEnchantments(itemstack4);
      autonavigatemodule$elytrainfo.kfK3g1uPY = method1327(itemenchantmentscomponent);
      autonavigatemodule$elytrainfo.d13i3tWm = method1326(itemenchantmentscomponent);
      return autonavigatemodule$elytrainfo;
   }

   private static int method1325(ItemStack var0) {
      return var0.getMaxDamage() - var0.getDamage();
   }

   private static int method1326(ItemEnchantmentsComponent var0) {
      for (RegistryEntry registryentry : var0.getEnchantments()) {
         if (Enchantments.UNBREAKING.equals(registryentry.getKey().orElse(null))) {
            return var0.getLevel(registryentry);
         }
      }

      return 0;
   }

   private static String method1327(ItemEnchantmentsComponent var0) {
      if (var0.isEmpty()) {
         return "None";
      }

      StringBuilder stringbuilder = new StringBuilder();

      for (RegistryEntry registryentry : var0.getEnchantments()) {
         if (stringbuilder.length() > 0) {
            stringbuilder.append(", ");
         }

         stringbuilder.append(Enchantment.getName(registryentry, var0.getLevel(registryentry)).getString());
      }

      return stringbuilder.toString();
   }

   private void method1328() {
      Vec3d vec3d = mc.player.getPos();
      if (this.iwq7 != null) {
         double d0 = vec3d.x - this.iwq7.x;
         double d1 = vec3d.z - this.iwq7.z;
         double d2 = Math.min(Math.sqrt(d0 * d0 + d1 * d1) * 20.0, 30.0);
         this.DRxAEWf0 = this.DRxAEWf0 * 0.85 + d2 * 0.15;
      }

      this.iwq7 = vec3d;
   }

   private void method1329(long var1) {
      int l = (int)(var1 >> 32);
      int var2 = (int)var1;
      int k = l;
      if (this.field_4R1n != k || this.oqi0I7bv != var2 || ++this.l6G5 >= 20) {
         this.l6G5 = 0;
         this.field_4R1n = k;
         this.oqi0I7bv = var2;
         int j = var2;
         int i = k;
         this.field_0bmW = this.method1330((long)i << 32 | j & 4294967295L);
      }
   }

   private double method1330(long var1) {
      int k = (int)(var1 >> 32);
      int var2 = (int)var1;
      int j = k;
      WorldChunk worldchunk = mc.world.getChunkManager().getChunk(j >> 4, var2 >> 4, ChunkStatus.FULL, false);
      if (worldchunk != null) {
         int i = worldchunk.getHeightmap(Type.MOTION_BLOCKING).get(j & 15, var2 & 15);
         if (i > mc.world.getBottomY() + 1) {
            return i;
         }
      }

      return mc.player.getY();
   }

   private void method1331(long var1) {
      int j = (int)(var1 >> 32);
      int var2 = (int)var1;
      int i = j;
      if (!this.gh27YTuQ || this.lCE8V6t7 != i || this.YWWt1 != var2) {
         PathingHelper.method294();
         PathingHelper.method290(i, var2);
         this.gh27YTuQ = true;
         this.lCE8V6t7 = i;
         this.YWWt1 = var2;
         this.method1030();
      }
   }

   private void method526(long var1) {
      int j = (int)(var1 >> 32);
      int var2 = (int)var1;
      int i = j;
      double d0 = i + 0.5 - mc.player.getX();
      double d1 = var2 + 0.5 - mc.player.getZ();
      float f = (float)Math.toDegrees(Math.atan2(-d0, d1));
      mc.player.setYaw(f);
      if (!mc.player.isSprinting()) {
         mc.player.setSprinting(true);
      }

      mc.options.forwardKey.setPressed(true);
      this.z7l8s = true;
      if (mc.player.isOnGround() && mc.player.horizontalCollision) {
         mc.options.jumpKey.setPressed(true);
         this.nUL9IYPZC = true;
      } else if (this.nUL9IYPZC) {
         mc.options.jumpKey.setPressed(false);
         this.nUL9IYPZC = false;
      }
   }

   private void method1332() {
      if (mc.world != null && mc.player != null) {
         mc.world.playSound(mc.player, mc.player.getBlockPos(), SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, SoundCategory.PLAYERS, 100.0F, 1.5F);
      }
   }

   private void method1333() {
      this.method1030();
      this.method1029();
   }

   private void method1029() {
      if (this.gh27YTuQ) {
         PathingHelper.method294();
      }

      this.gh27YTuQ = false;
      this.lCE8V6t7 = Integer.MIN_VALUE;
      this.YWWt1 = Integer.MIN_VALUE;
   }

   private void method1030() {
      if (this.z7l8s) {
         mc.options.forwardKey.setPressed(false);
         this.z7l8s = false;
      }

      if (this.nUL9IYPZC) {
         mc.options.jumpKey.setPressed(false);
         this.nUL9IYPZC = false;
      }
   }

   private double method1334(long var1) {
      int j = (int)(var1 >> 32);
      int var2 = (int)var1;
      int i = j;
      double d0 = i + 0.5 - mc.player.getX();
      double d1 = var2 + 0.5 - mc.player.getZ();
      return Math.sqrt(d0 * d0 + d1 * d1);
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      if (mc.player != null && mc.world != null && this.field_4R1n != Integer.MIN_VALUE) {
         Color color = this.beamColor.getValue();
         float f = color.getAlpha() / 255.0F;
         if (!(f <= 0.0F)) {
            Camera camera = mc.gameRenderer.getCamera();
            Vec3d vec3d = camera.getPos();
            double d0 = this.field_4R1n + 0.5 - vec3d.x;
            double d1 = this.oqi0I7bv + 0.5 - vec3d.z;
            double d2 = this.field_0bmW - vec3d.y;
            double d3 = Math.sqrt(d0 * d0 + d1 * d1);
            double d4 = Math.min(Math.max(96.0, d3 * 0.03), 2048.0);
            double d5 = d2 + d4;
            double d6 = Math.sqrt(d3 * d3 + Math.max(d2 * d2, d5 * d5));
            double d7 = 1.0;
            double d8 = Math.max(64.0, mc.gameRenderer.getFarPlaneDistance() * 0.85);
            if (d6 > d8) {
               d7 = d8 / d6;
            }

            d0 *= d7;
            d1 *= d7;
            d2 *= d7;
            d4 *= d7;
            double d9 = Math.max(d6 * d7, 1.0);
            float f1 = Math.max(0.4F * (float)d7, (float)Math.min(d9 * 0.005, 512.0));
            float f2 = Math.max(0.12F * (float)d7, (float)Math.min(d9 * 0.0017, 512.0));
            Matrix4f matrix4f = var1.peek().getPositionMatrix();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableDepthTest();
            RenderSystem.disableCull();
            RenderSystem.setShader(GameRenderer::getPositionColorProgram);
            BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            int k1 = Math.min(255, color.getRed() + 50);
            int l1 = Math.min(255, color.getGreen() + 50);
            int i2 = Math.min(255, color.getBlue() + 50);
            float f4 = f * 0.4F;
            int k = i2;
            int j = l1;
            int i = k1;
            float f3 = f1;
            double d13 = d4;
            double d12 = d2;
            double d11 = d1;
            double d10 = d0;
            Matrix4f matrix4f1 = matrix4f;
            BufferBuilder bufferbuilder1 = bufferbuilder;
            this.method1335(bufferbuilder1, matrix4f1, d10, d11, d12, d13, f3, (long)i << 32 | j & 4294967295L, k, f4);
            k1 = color.getRed() + (255 - color.getRed()) * 2 / 3;
            l1 = color.getGreen() + (255 - color.getGreen()) * 2 / 3;
            i2 = color.getBlue() + (255 - color.getBlue()) * 2 / 3;
            float f6 = f * 0.7F;
            int j1 = i2;
            int i1 = l1;
            int l = k1;
            float f5 = f2;
            double d17 = d4;
            double d16 = d2;
            double d15 = d1;
            double d14 = d0;
            Matrix4f matrix4f2 = matrix4f;
            BufferBuilder bufferbuilder2 = bufferbuilder;
            this.method1335(bufferbuilder2, matrix4f2, d14, d15, d16, d17, f5, (long)l << 32 | i1 & 4294967295L, j1, f6);
            BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
            RenderSystem.enableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.disableBlend();
         }
      }
   }

   private void method1335(
      BufferBuilder var1, Matrix4f var2, double var3, double var5, double var7, double var9, float var11, long var12, int var14, float var15
   ) {
      int j = (int)(var12 >> 32);
      int var13 = (int)var12;
      int i = j;
      float f = i / 255.0F;
      float f1 = var13 / 255.0F;
      float f2 = var14 / 255.0F;
      float f3 = (float)var7;
      float f4 = (float)(var7 + var9);
      float f5 = (float)(var3 - var11);
      float f6 = (float)(var3 + var11);
      float f7 = (float)(var5 - var11);
      float f8 = (float)(var5 + var11);
      float f9 = (float)var3;
      float f10 = (float)var5;
      var1.vertex(var2, f5, f3, f10).color(f, f1, f2, var15);
      var1.vertex(var2, f6, f3, f10).color(f, f1, f2, var15);
      var1.vertex(var2, f6, f4, f10).color(f, f1, f2, 0.0F);
      var1.vertex(var2, f5, f4, f10).color(f, f1, f2, 0.0F);
      var1.vertex(var2, f9, f3, f7).color(f, f1, f2, var15);
      var1.vertex(var2, f9, f3, f8).color(f, f1, f2, var15);
      var1.vertex(var2, f9, f4, f8).color(f, f1, f2, 0.0F);
      var1.vertex(var2, f9, f4, f7).color(f, f1, f2, 0.0F);
   }

   private AutoNavigateModule.Coord method1336() {
      Integer integer = method1034(this.x.getValue());
      Integer integer1 = method1034(this.z.getValue());
      return integer != null && integer1 != null ? new AutoNavigateModule.Coord(integer, integer1) : null;
   }

   private static Integer method1034(String var0) {
      if (var0 == null) {
         return null;
      }

      try {
         double d0 = Double.parseDouble(var0.trim());
         return !Double.isFinite(d0) ? null : (int)Math.floor(d0);
      } catch (NumberFormatException numberformatexception) {
         return null;
      }
   }

   private AutoNavigateModule.Coord method1337() {
      AutoNavigateModule.Coord autonavigatemodule$coord = this.method1336();
      if (autonavigatemodule$coord == null) {
         return null;
      } else {
         AutoNavigateModule.Dimension autonavigatemodule$dimension = this.method1338();
         if (autonavigatemodule$dimension == this.method1339()) {
            return autonavigatemodule$coord;
         } else {
            return autonavigatemodule$dimension == AutoNavigateModule.Dimension.Overworld
               ? new AutoNavigateModule.Coord((int)Math.floor(autonavigatemodule$coord.d7x8 / 8.0), (int)Math.floor(autonavigatemodule$coord.field_6z67 / 8.0))
               : new AutoNavigateModule.Coord(autonavigatemodule$coord.d7x8 * 8, autonavigatemodule$coord.field_6z67 * 8);
         }
      }
   }

   private AutoNavigateModule.Dimension method1338() {
      AutoNavigateModule.Dimension autonavigatemodule$dimension = this.dimension.getValue();
      AutoNavigateModule.Dimension autonavigatemodule$dimension1;
      if (autonavigatemodule$dimension == AutoNavigateModule.Dimension.Auto) {
         autonavigatemodule$dimension1 = this.method1339();
      } else {
         autonavigatemodule$dimension1 = autonavigatemodule$dimension;
      }

      return autonavigatemodule$dimension1;
   }

   private AutoNavigateModule.Dimension method1339() {
      AutoNavigateModule.Dimension autonavigatemodule$dimension;
      if (this.method1340()) {
         autonavigatemodule$dimension = AutoNavigateModule.Dimension.Nether;
      } else {
         autonavigatemodule$dimension = AutoNavigateModule.Dimension.Overworld;
      }

      return autonavigatemodule$dimension;
   }

   private boolean method1340() {
      boolean flag;
      if (mc.world != null && mc.world.getRegistryKey() == World.NETHER) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private static final class Coord {
      private final int d7x8;
      private final int field_6z67;

      private Coord(int var1, int var2) {
         this.d7x8 = var1;
         this.field_6z67 = var2;
      }
   }

   public enum Dimension {
      Auto,
      Overworld,
      Nether;
   }

   public static final class ElytraInfo {
      public boolean P6dqYVf;
      public boolean q06enlK;
      public int field_3VCB5;
      public int field_3NGmti58;
      public int J6lg9oEr;
      public int WgU6;
      public int d13i3tWm;
      public String kfK3g1uPY = "None";
   }
}
