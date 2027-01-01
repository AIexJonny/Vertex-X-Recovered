package dev.asahikawa.recovered.module;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.Frog;
import dev.asahikawa.asm.accessors.IContainerComponent;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PlayerManager;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.DrawUtil;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type033;
import java.awt.Color;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.DiffuseLighting;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.util.collection.DefaultedList;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Unique;

public class ShulkerViewerModule extends ClientModule {
   private static final ItemStack[] Cv13 = new ItemStack[27];
   public static ShulkerViewerModule INSTANCE;
   private static int i37cI;
   public final BooleanSetting toolTips = this.register(new BooleanSetting("ToolTips", true));
   public final BooleanSetting icon = this.register(new BooleanSetting("Icon", true));
   private final HashMap<UUID, ShulkerViewerModule.Shulker> D78IZ12VX = new HashMap<>();
   private final BooleanSetting peek = this.register(new BooleanSetting("Peek", false).method1830());
   private final NumberSetting renderTime = this.register(new NumberSetting("RenderTime", 10.0, 0.0, 100.0, 0.1, this.peek::Fuhpk).suffix("s"));
   private final NumberSetting x = this.register(new NumberSetting("X", 0, 0, 1500, this.peek::Fuhpk));
   private final NumberSetting y = this.register(new NumberSetting("Y", 120, 0, 1000, this.peek::Fuhpk));
   private final NumberSetting space = this.register(new NumberSetting("Space", 78.0, 0.0, 200.0, 1.0, this.peek::Fuhpk));

   public ShulkerViewerModule() {
      super("ShulkerViewer", ClientModule.Category.Misc);
      this.setLocalizedName("潜影盒查看");
      INSTANCE = this;
   }

   public static void method1676(DrawContext var0, int var1, int var2, ItemStack var3) {
      method1679(var3, Cv13);
      int j = var2;
      int i = var1;
      DrawContext drawcontext = var0;
      method1677(drawcontext, (long)i << 32 | j & 4294967295L);
   }

   @Unique
   private static void method1677(DrawContext var0, long var1) {
      int i1 = (int)(var1 >> 32);
      int var2 = (int)var1;
      int k = i1;
      RenderSystem.disableDepthTest();
      GL11.glClear(256);
      MatrixStack matrixstack = var0.getMatrices();
      int l = k + 8;
      float f = l;
      var2 -= 82;
      DrawUtil.method551(matrixstack, f, var2, 176.0F, 67.0F, new Color(0, 0, 0, 120));
      DiffuseLighting.enableGuiDepthLighting();
      int i = 0;
      int j = 0;

      for (ItemStack itemstack : Cv13) {
         var0.drawItem(itemstack, l + 8 + j * 18, var2 + 7 + i * 18);
         var0.drawItemInSlot(mc.textRenderer, itemstack, l + 8 + j * 18, var2 + 7 + i * 18);
         if (++j >= 9) {
            j = 0;
            i++;
         }
      }

      DiffuseLighting.disableGuiDepthLighting();
      RenderSystem.enableDepthTest();
   }

   public static boolean method1678(ItemStack var0) {
      IContainerComponent icontainercomponent = (IContainerComponent)(Object)var0.get(DataComponentTypes.CONTAINER);
      if (icontainercomponent != null && !icontainercomponent.getStacks().isEmpty()) {
         return true;
      }

      NbtCompound nbtcompound = ((NbtComponent)var0.getOrDefault(DataComponentTypes.BLOCK_ENTITY_DATA, NbtComponent.DEFAULT)).getNbt();
      boolean flag;
      if (nbtcompound != null && nbtcompound.contains("Items", 9)) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public static void method1679(ItemStack var0, ItemStack[] var1) {
      if (var0.getItem() == Items.ENDER_CHEST) {
         for (int j = 0; j < Frog.PLAYER.field_7Z9TC4.size(); j++) {
            var1[j] = (ItemStack)Frog.PLAYER.field_7Z9TC4.get(j);
         }
      } else {
         Arrays.fill(var1, ItemStack.EMPTY);
         ComponentMap componentmap = var0.getComponents();
         if (!componentmap.contains(DataComponentTypes.CONTAINER)) {
            NbtComponent nbtcomponent;
            if (componentmap.contains(DataComponentTypes.BLOCK_ENTITY_DATA)
               && (nbtcomponent = (NbtComponent)componentmap.get(DataComponentTypes.BLOCK_ENTITY_DATA)).contains("Items")) {
               NbtList nbtlist = (NbtList)nbtcomponent.getNbt().get("Items");

               for (int i = 0; i < nbtlist.size(); i++) {
                  byte b0 = nbtlist.getCompound(i).getByte("Slot");
                  if (b0 >= 0 && b0 < var1.length) {
                     var1[b0] = ItemStack.fromNbtOrEmpty(mc.player.getRegistryManager(), nbtlist.getCompound(i));
                  }
               }
            }
         } else {
            IContainerComponent icontainercomponent = (IContainerComponent)(Object)componentmap.get(DataComponentTypes.CONTAINER);
            DefaultedList defaultedlist = icontainercomponent.getStacks();

            for (int k = 0; k < defaultedlist.size(); k++) {
               if (k >= 0 && k < var1.length) {
                  var1[k] = (ItemStack)defaultedlist.get(k);
               }
            }
         }
      }
   }

   public static boolean method1680(ItemStack var0, ItemStack[] var1, boolean var2) {
      if (!method1678(var0) && var0.getItem() != Items.ENDER_CHEST) {
         return false;
      }

      method1679(var0, var1);
      if (var2) {
         PlayerManager.oF1D5M = new Type033(var0, var1);
      } else {
         mc.setScreen(new Type033(var0, var1));
      }

      return true;
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (this.peek.getValue()) {
         for (AbstractClientPlayerEntity abstractclientplayerentity : Frog.THREAD.method230()) {
            ItemStack itemstack = abstractclientplayerentity.getMainHandStack();
            Item item = itemstack.getItem();
            BlockItem blockitem;
            if (!(item instanceof BlockItem) || !((blockitem = (BlockItem)item).getBlock() instanceof ShulkerBoxBlock)) {
               itemstack = abstractclientplayerentity.getOffHandStack();
            }

            if ((item = itemstack.getItem()) instanceof BlockItem && (blockitem = (BlockItem)item).getBlock() instanceof ShulkerBoxBlock) {
               this.D78IZ12VX
                  .put(
                     abstractclientplayerentity.getGameProfile().getId(),
                     new ShulkerViewerModule.Shulker(itemstack, abstractclientplayerentity.getGameProfile().getName())
                  );
            }
         }
      }
   }

   @Override
   public void onRender2D(DrawContext var1, float var2) {
      if (this.peek.getValue()) {
         i37cI = 0;
         this.D78IZ12VX.values().removeIf(var1x -> var1x.method664(var1));
      }
   }

   class Shulker {
      final ItemStack G0bg1nG;
      final String field_6Otl;
      private final Stopwatch field_32I67A5;

      public Shulker(ItemStack var2, String var3) {
         this.G0bg1nG = var2;
         this.field_32I67A5 = new Stopwatch();
         this.field_6Otl = var3;
      }

      public boolean method664(DrawContext var1) {
         if (this.field_32I67A5.passedSeconds(ShulkerViewerModule.this.renderTime.getValue())) {
            return true;
         }

         ShulkerViewerModule.method1676(
            var1, ShulkerViewerModule.this.x.getInt() - 8, ShulkerViewerModule.this.y.getInt() + ShulkerViewerModule.i37cI, this.G0bg1nG
         );
         TextRenderer textrenderer = ClientAccess.mc.textRenderer;
         int i = ShulkerViewerModule.this.x.getInt();
         int j = ShulkerViewerModule.this.y.getInt() + ShulkerViewerModule.i37cI;
         Objects.requireNonNull(ClientAccess.mc.textRenderer);
         var1.drawText(textrenderer, this.field_6Otl, i, j - 9 - 82, -1, true);
         ShulkerViewerModule.i37cI = ShulkerViewerModule.i37cI + ShulkerViewerModule.this.space.getInt();
         return false;
      }
   }
}
