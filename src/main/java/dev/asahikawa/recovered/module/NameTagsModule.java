package dev.asahikawa.recovered.module;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.ColorUtil;
import dev.asahikawa.recovered.other.DrawUtil;
import dev.asahikawa.recovered.other.Type020;
import dev.asahikawa.recovered.other.Type072;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.font.TextRenderer.TextLayerType;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.DiffuseLighting;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

public class NameTagsModule extends ClientModule {
   public static NameTagsModule INSTANCE;
   final ColorSetting color = this.register(new ColorSetting("Color", new Color(255, 255, 255)));
   final ColorSetting friend = this.register(new ColorSetting("Friend", new Color(155, 155, 255)).method207(true));
   final ColorSetting invisible = this.register(new ColorSetting("Invisible", new Color(200, 200, 200)).method207(true));
   final ColorSetting died = this.register(new ColorSetting("Died", new Color(180, 0, 0)).method207(true));
   final ColorSetting sneaking = this.register(new ColorSetting("Sneaking", new Color(200, 200, 0)).method207(true));
   final ColorSetting rectangle = this.register(new ColorSetting("Rectangle", new Color(0, 0, 0, 100)).method207(true));
   final BooleanSetting armor = this.register(new BooleanSetting("Armor", true).method1830());
   final BooleanSetting drawItem = this.register(new BooleanSetting("DrawItem", true, this.armor::Fuhpk));
   final NumberSetting offset = this.register(new NumberSetting("Offset", -20.0, -30.0, 10.0, 0.01, this.armor::Fuhpk));
   final BooleanSetting enchantments = this.register(new BooleanSetting("Enchantments", true));
   final BooleanSetting durability = this.register(new BooleanSetting("Durability", true).method1830());
   final BooleanSetting forceBar = this.register(new BooleanSetting("ForceBar", true, this.durability::Fuhpk));
   final BooleanSetting itemName = this.register(new BooleanSetting("ItemName", false));
   final BooleanSetting entityId = this.register(new BooleanSetting("EntityId", false));
   final BooleanSetting gamemode = this.register(new BooleanSetting("Gamemode", false));
   final BooleanSetting ping = this.register(new BooleanSetting("Ping", true));
   final BooleanSetting health = this.register(new BooleanSetting("Health", true));
   final BooleanSetting totems = this.register(new BooleanSetting("Totems", false));
   final NumberSetting scale = this.register(new NumberSetting("Scale", 1.0, 0.0, 3.0, 0.1));
   final BooleanSetting factor = this.register(new BooleanSetting("Factor", true).method1830());
   final NumberSetting scaling = this.register(new NumberSetting("Scaling", 1.0, 0.0, 3.0, 0.1, this.factor::Fuhpk));
   final NumberSetting distance = this.register(new NumberSetting("Distance", 6.0, 0.0, 20.0, 0.1, this.factor::Fuhpk));
   final NumberSetting height = this.register(new NumberSetting("Height", 0.0, -3.0, 3.0, 0.01));
   final DecimalFormat Qn9a = new DecimalFormat("0.0");

   public NameTagsModule() {
      super("NameTags", "Renders info on player NameTags", ClientModule.Category.Render);
      this.setLocalizedName("名字标签");
      INSTANCE = this;
   }

   @EventHandler
   public void method77(Type072 var1) {
      if (mc.gameRenderer != null && mc.getCameraEntity() != null) {
         Camera camera = mc.gameRenderer.getCamera();
         RenderSystem.enableBlend();
         GL11.glDepthFunc(519);
         MatrixStack matrixstack = new MatrixStack();

         for (PlayerEntity playerentity : Frog.THREAD.method230()) {
            if ((this.died.g55D5fC || playerentity.isAlive())
               && (playerentity != mc.player || !mc.options.getPerspective().isFirstPerson())
               && (this.invisible.g55D5fC || !playerentity.isInvisible())) {
               String s = this.method1598(playerentity);
               Vec3d vec3d = Type020.method487(playerentity, var1.field_2bqP);
               double d0 = vec3d.getX();
               double d1 = vec3d.getY();
               double d2 = vec3d.getZ();
               int i = mc.textRenderer.getWidth(s);
               float f = i / 2.0F;
               this.method1589(s, f, playerentity, d0, d1, d2, camera, matrixstack);
            }
         }

         GL11.glDepthFunc(515);
         RenderSystem.disableBlend();
      }
   }

   private void method1589(String var1, float var2, PlayerEntity var3, double var4, double var6, double var8, Camera var10, MatrixStack var11) {
      Vec3d vec3d = var10.getPos();
      double d0 = var6 + var3.getHeight() + (var3.isSneaking() ? 0.4F : 0.43F) + this.height.getFloat();
      float f = (float)(
         -0.025F * this.scale.getFloat()
            + (
               this.factor.getValue() && vec3d.squaredDistanceTo(var4, d0, var8) > this.distance.getFloat() * this.distance.getFloat()
                  ? (Math.sqrt(vec3d.squaredDistanceTo(var4, d0, var8)) - this.distance.getFloat()) * -0.0025F * this.scaling.getFloat()
                  : 0.0
            )
      );
      var11.push();
      var11.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var10.getPitch()));
      var11.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var10.getYaw() + 180.0F));
      var11.translate(var4 - vec3d.getX(), d0 - vec3d.getY() + (f / -0.025F - 1.0F) / 4.0F, var8 - vec3d.getZ());
      var11.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-var10.getYaw()));
      var11.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var10.getPitch()));
      var11.scale(f, f, -1.0F);
      if (this.rectangle.g55D5fC) {
         float f1 = -var2 - 2.0F;
         Objects.requireNonNull(mc.textRenderer);
         DrawUtil.method551(var11, f1, -1.0F, var2 * 2.0F + 3.0F, 10.0F, this.rectangle.getValue());
      }

      float f4 = -var2;
      int i = this.method1600(var3);
      float f3 = 0.0F;
      float f2 = f4;
      String s = var1;
      MatrixStack matrixstack = var11;
      this.method1590(matrixstack, s, (long)Float.floatToRawIntBits(f2) << 32 | Float.floatToRawIntBits(f3) & 4294967295L, i);
      if (this.armor.getValue()) {
         this.method1591(var11, var3);
      }

      var11.pop();
   }

   private void method1590(MatrixStack var1, String var2, long var3, int var5) {
      float f1 = Float.intBitsToFloat((int)(var3 >> 32));
      float var4 = Float.intBitsToFloat((int)var3);
      float f = f1;
      Immediate immediate = mc.getBufferBuilders().getEntityVertexConsumers();
      mc.textRenderer.draw(var2, f, var4, var5, true, var1.peek().getPositionMatrix(), immediate, TextLayerType.SEE_THROUGH, 0, 15728880);
      immediate.draw();
      mc.textRenderer.draw(var2, f, var4, var5, false, var1.peek().getPositionMatrix(), immediate, TextLayerType.SEE_THROUGH, 0, 15728880);
      immediate.draw();
   }

   private void method1591(MatrixStack var1, PlayerEntity var2) {
      CopyOnWriteArrayList<ItemStack> copyonwritearraylist = new CopyOnWriteArrayList();
      if (!var2.getOffHandStack().isEmpty()) {
         copyonwritearraylist.add(var2.getOffHandStack());
      }

      var2.getInventory().armor.forEach(var1x -> {
         if (!var1x.isEmpty()) {
            copyonwritearraylist.add(var1x);
         }
      });
      if (!var2.getMainHandStack().isEmpty()) {
         copyonwritearraylist.add(var2.getMainHandStack());
      }

      Collections.reverse(copyonwritearraylist);
      float f = 0.0F;
      int i = 0;

      for (ItemStack itemstack : copyonwritearraylist) {
         f -= 8.0F;
         if (itemstack.getEnchantments().getSize() > i) {
            i = itemstack.getEnchantments().getSize();
         }
      }

      float f9 = this.offset.getFloat();

      for (ItemStack itemstack1 : copyonwritearraylist) {
         GL11.glDepthFunc(519);
         if (this.drawItem.getValue()) {
            float f2 = f9 + 1.0F;
            float f1 = f;
            ItemStack itemstack2 = itemstack1;
            MatrixStack matrixstack = var1;
            this.method1592(matrixstack, itemstack2, (long)Float.floatToRawIntBits(f1) << 32 | Float.floatToRawIntBits(f2) & 4294967295L);
         }

         float f4 = f9 + 2.5F;
         float f3 = f;
         ItemStack itemstack3 = itemstack1;
         MatrixStack matrixstack1 = var1;
         this.method1593(matrixstack1, itemstack3, (long)Float.floatToRawIntBits(f3) << 32 | Float.floatToRawIntBits(f4) & 4294967295L);
         var1.scale(0.5F, 0.5F, 0.5F);
         if (this.durability.getValue()) {
            float f11 = f + 2.0F;
            float f6 = f9 + 11.5F;
            float f5 = f11;
            ItemStack itemstack4 = itemstack1;
            MatrixStack matrixstack2 = var1;
            this.method1594(matrixstack2, itemstack4, (long)Float.floatToRawIntBits(f5) << 32 | Float.floatToRawIntBits(f6) & 4294967295L);
         }

         if (this.enchantments.getValue()) {
            float f10 = f + 2.0F;
            float f8 = f9 + 7.0F;
            float f7 = f10;
            ItemStack itemstack5 = itemstack1;
            MatrixStack matrixstack3 = var1;
            this.method1595(matrixstack3, itemstack5, (long)Float.floatToRawIntBits(f7) << 32 | Float.floatToRawIntBits(f8) & 4294967295L);
         }

         var1.scale(2.0F, 2.0F, 2.0F);
         f += 16.0F;
         GL11.glDepthFunc(515);
      }

      ItemStack itemstack6 = var2.getMainHandStack();
      if (!itemstack6.isEmpty()) {
         var1.scale(0.5F, 0.5F, 0.5F);
         if (this.itemName.getValue()) {
            this.method1597(var1, itemstack6, f9 - 4.5F + this.method1596(i));
         }

         var1.scale(2.0F, 2.0F, 2.0F);
      }
   }

   private void method1592(MatrixStack var1, ItemStack var2, long var3) {
      float f1 = Float.intBitsToFloat((int)(var3 >> 32));
      float var4 = Float.intBitsToFloat((int)var3);
      float f = f1;
      var1.push();
      var1.translate(f, var4, 0.0F);
      var1.translate(8.0F, 8.0F, 0.0F);
      var1.scale(16.0F, 16.0F, 1.0E-8F);
      var1.multiplyPositionMatrix(new Matrix4f().scaling(1.0F, -1.0F, 1.0F));
      DiffuseLighting.disableGuiDepthLighting();
      BakedModel bakedmodel = mc.getItemRenderer().getModel(var2, mc.world, null, 0);
      Immediate immediate = mc.getBufferBuilders().getEntityVertexConsumers();
      mc.getItemRenderer().renderItem(var2, ModelTransformationMode.GUI, false, var1, immediate, 16711680, OverlayTexture.DEFAULT_UV, bakedmodel);
      immediate.draw();
      DiffuseLighting.enableGuiDepthLighting();
      var1.pop();
   }

   private void method1593(MatrixStack var1, ItemStack var2, long var3) {
      float f5 = Float.intBitsToFloat((int)(var3 >> 32));
      float var4 = Float.intBitsToFloat((int)var3);
      float f4 = f5;
      var1.push();
      if (var2.getCount() != 1) {
         String s = String.valueOf(var2.getCount());
         float f6 = f4 + 17.0F - mc.textRenderer.getWidth(s);
         float f7 = var4 + 9.0F;
         byte b0 = -1;
         float f3 = f7;
         float f2 = f6;
         String s1 = s;
         MatrixStack matrixstack = var1;
         this.method1590(matrixstack, s1, (long)Float.floatToRawIntBits(f2) << 32 | Float.floatToRawIntBits(f3) & 4294967295L, b0);
      }

      if (var2.isItemBarVisible() || var2.isDamageable() && this.forceBar.getValue()) {
         int j = var2.getItemBarStep();
         int i = var2.getItemBarColor();
         float f = f4 + 2.0F;
         float f1 = var4 + 13.0F;
         DrawUtil.method550(var1, f, f1, 13.0F, 2.0F, -16777216);
         DrawUtil.method550(var1, f, f1, j, 1.0F, i | 0xFF000000);
      }

      var1.pop();
   }

   private void method1594(MatrixStack var1, ItemStack var2, long var3) {
      float f3 = Float.intBitsToFloat((int)(var3 >> 32));
      float var4 = Float.intBitsToFloat((int)var3);
      float f2 = f3;
      if (var2.isDamageable()) {
         int i = var2.getMaxDamage();
         int j = var2.getDamage();
         int k = (int)((float)(i - j) / i * 100.0F);
         int i1 = k;
         String s1 = i1 + "%";
         float f4 = f2 * 2.0F;
         float f5 = var4 * 2.0F;
         int l = ColorUtil.method515((float)(i - j) / i * 120.0F, 100.0F, 50.0F, 1.0F).getRGB();
         float f1 = f5;
         float f = f4;
         String s = s1;
         MatrixStack matrixstack = var1;
         this.method1590(matrixstack, s, (long)Float.floatToRawIntBits(f) << 32 | Float.floatToRawIntBits(f1) & 4294967295L, l);
      }
   }

   private void method1595(MatrixStack var1, ItemStack var2, long var3) {
      float f8 = Float.intBitsToFloat((int)(var3 >> 32));
      float var4 = Float.intBitsToFloat((int)var3);
      float f5 = f8;
      if (var2.getItem() == Items.ENCHANTED_GOLDEN_APPLE) {
         float f6 = f5 * 2.0F;
         float f7 = var4 * 2.0F;
         int k = -3977663;
         float f2 = f7;
         float f1 = f6;
         String s1 = "God";
         MatrixStack matrixstack = var1;
         this.method1590(matrixstack, s1, (long)Float.floatToRawIntBits(f1) << 32 | Float.floatToRawIntBits(f2) & 4294967295L, k);
      } else if (var2.hasEnchantments()) {
         ItemEnchantmentsComponent itemenchantmentscomponent = EnchantmentHelper.getEnchantments(var2);
         float f = 0.0F;

         for (RegistryEntry registryentry : itemenchantmentscomponent.getEnchantments()) {
            int i = itemenchantmentscomponent.getLevel(registryentry);
            StringBuilder stringbuilder = new StringBuilder();
            String s = ((Enchantment)registryentry.value()).toString().replace("Enchantment ", "");
            if (s.contains("Vanish")) {
               stringbuilder.append("§cVan");
            } else if (s.contains("Bind")) {
               stringbuilder.append("§cBind");
            } else {
               int j = i > 1 ? 2 : 3;
               if (s.length() > j) {
                  s = s.substring(0, j);
               }

               stringbuilder.append(s);
               stringbuilder.append(i);
            }

            String s3 = stringbuilder.toString();
            float f9 = f5 * 2.0F;
            float f10 = (var4 + f) * 2.0F;
            byte b0 = -1;
            float f4 = f10;
            float f3 = f9;
            String s2 = s3;
            MatrixStack matrixstack1 = var1;
            this.method1590(matrixstack1, s2, (long)Float.floatToRawIntBits(f3) << 32 | Float.floatToRawIntBits(f4) & 4294967295L, b0);
            f -= 4.5F;
         }
      }
   }

   private float method1596(int var1) {
      if (this.enchantments.getValue() && var1 > 2) {
         float f = -2.0F;
         float f1;
         return f1 = f - (var1 - 3) * 4.5F;
      } else {
         return 0.0F;
      }
   }

   private void method1597(MatrixStack var1, ItemStack var2, float var3) {
      String s = var2.getName().getString();
      float f = mc.textRenderer.getWidth(s) / 4.0F;
      float f3 = (0.0F - f) * 2.0F;
      float f4 = var3 * 2.0F;
      byte b0 = -1;
      float f2 = f4;
      float f1 = f3;
      String s1 = s;
      MatrixStack matrixstack = var1;
      this.method1590(matrixstack, s1, (long)Float.floatToRawIntBits(f1) << 32 | Float.floatToRawIntBits(f2) & 4294967295L, b0);
   }

   private String method1598(PlayerEntity var1) {
      StringBuilder stringbuilder = new StringBuilder();
      if (this.gamemode.getValue()) {
         if (var1.isCreative()) {
            stringbuilder.append(Formatting.GOLD);
            stringbuilder.append("[C] ");
         } else if (var1.isSpectator()) {
            stringbuilder.append(Formatting.GRAY);
            stringbuilder.append("[I] ");
         } else {
            stringbuilder.append(Formatting.BOLD);
            stringbuilder.append("[S] ");
         }
      }

      if (this.ping.getValue()) {
         stringbuilder.append(this.method1599(var1));
         stringbuilder.append("ms ");
         stringbuilder.append(Formatting.RESET);
      }

      stringbuilder.append(var1.getName().getString());
      stringbuilder.append(" ");
      if (this.entityId.getValue()) {
         stringbuilder.append("ID: ");
         stringbuilder.append(var1.getId());
         stringbuilder.append(" ");
      }

      if (this.health.getValue()) {
         double d0 = var1.getHealth() + var1.getAbsorptionAmount();
         Formatting formatting = d0 > 18.0
            ? Formatting.GREEN
            : (
               d0 > 16.0
                  ? Formatting.DARK_GREEN
                  : (d0 > 12.0 ? Formatting.YELLOW : (d0 > 8.0 ? Formatting.GOLD : (d0 > 4.0 ? Formatting.RED : Formatting.DARK_RED)))
            );
         String s = this.Qn9a.format(d0);
         stringbuilder.append(formatting);
         stringbuilder.append(s);
         stringbuilder.append(" ");
      }

      int i;
      if (this.totems.getValue() && (i = Frog.POP.method902(var1)) > 0) {
         Formatting formatting1 = TextRadarModule.method214(i);
         stringbuilder.append(formatting1);
         stringbuilder.append(-i);
         stringbuilder.append(" ");
      }

      return stringbuilder.toString().trim();
   }

   private String method1599(PlayerEntity var1) {
      if (mc.getNetworkHandler() == null) {
         return "§7-1";
      }

      PlayerListEntry playerlistentry = mc.getNetworkHandler().getPlayerListEntry(var1.getUuid());
      if (playerlistentry == null) {
         return "§7-1";
      }

      int i = playerlistentry.getLatency();
      Formatting formatting1;
      if (i >= 200) {
         formatting1 = Formatting.RED;
      } else if (i >= 100) {
         formatting1 = Formatting.YELLOW;
      } else {
         formatting1 = Formatting.GREEN;
      }

      Formatting formatting = formatting1;
      String s1 = formatting.toString();
      int j = i;
      String s = s1;
      return s + j;
   }

   private int method1600(PlayerEntity var1) {
      if (this.friend.g55D5fC && var1.getDisplayName() != null && Frog.FRIEND.method1585(var1)) {
         return this.friend.getValue().getRGB();
      } else if (this.invisible.g55D5fC && var1.isInvisible()) {
         return this.invisible.getValue().getRGB();
      } else if (this.sneaking.g55D5fC && var1.isSneaking()) {
         return this.sneaking.getValue().getRGB();
      } else {
         return !var1.isAlive() ? this.died.getValue().getRGB() : this.color.getValue().getRGB();
      }
   }
}
