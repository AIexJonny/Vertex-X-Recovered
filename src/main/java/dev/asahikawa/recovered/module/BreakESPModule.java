package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.BreakManager;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.Easing;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.other.ColorUtil;
import dev.asahikawa.recovered.other.Type059;
import dev.asahikawa.recovered.other.Type082;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.block.BlockState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AirBlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

public class BreakESPModule extends ClientModule {
   public static BreakESPModule INSTANCE;
   private final BooleanSetting progress = this.register(new BooleanSetting("Progress", true));
   private final NumberSetting damage = this.register(new NumberSetting("Damage", 1.0, 0.0, 2.0, 0.01));
   private final ColorSetting box = this.register(new ColorSetting("Box", new Color(198, 176, 12, 255)).method207(true));
   private final ColorSetting fill = this.register(new ColorSetting("Fill", new Color(198, 176, 12, 78)).method207(true));
   private final ColorSetting friendBox = this.register(new ColorSetting("FriendBox", new Color(30, 45, 169, 255)).method207(true));
   private final ColorSetting friendFill = this.register(new ColorSetting("FriendFill", new Color(30, 45, 169, 78)).method207(true));
   private final EnumSetting<Easing> ease = this.register(new EnumSetting<>("Ease", Easing.CubicInOut));
   private final BooleanSetting second = this.register(new BooleanSetting("Second", true));
   private final ColorSetting secondBox = this.register(new ColorSetting("SecondBox", new Color(255, 255, 255, 255)).method207(true));
   private final ColorSetting secondFill = this.register(new ColorSetting("SecondFill", new Color(255, 255, 255, 100)).method207(true));
   final DecimalFormat w8m64s = new DecimalFormat("0.0");
   final Color fe5B0wG6Z = new Color(255, 6, 6);
   final Color rRaPeph = new Color(0, 255, 12);
   final Color h1h8 = new Color(255, 179, 96);

   public BreakESPModule() {
      super("BreakESP", ClientModule.Category.Render);
      this.setLocalizedName("挖掘显示");
      INSTANCE = this;
   }

   private Color method784(PlayerEntity var1) {
      Color color;
      if (Frog.FRIEND.method1585(var1)) {
         color = this.friendFill.getValue();
      } else {
         color = this.fill.getValue();
      }

      return color;
   }

   private Color method785(PlayerEntity var1) {
      Color color;
      if (Frog.FRIEND.method1585(var1)) {
         color = this.friendBox.getValue();
      } else {
         color = this.box.getValue();
      }

      return color;
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      for (BreakManager.BreakData breakmanager$breakdata : Frog.BREAK.v9no.values()) {
         if (breakmanager$breakdata != null && breakmanager$breakdata.method508() != null) {
            PlayerEntity playerentity = (PlayerEntity)breakmanager$breakdata.method508();
            double d0 = 0.5 * (1.0 - breakmanager$breakdata.field_7Z4UJNT.method1475(this.ease.getValue()));
            Box boxx = new Box(breakmanager$breakdata.hv6U6p).shrink(d0, d0, d0).shrink(-d0, -d0, -d0);
            if (this.fill.g55D5fC) {
               Type059.method1429(var1, boxx, this.method784(playerentity));
            }

            if (this.box.g55D5fC) {
               Type059.method1430(var1, boxx, this.method785(playerentity));
            }

            Type059.method1426(
               playerentity.getName().getString(), breakmanager$breakdata.hv6U6p.toCenterPos().add(0.0, this.progress.getValue() ? 0.15 : 0.0, 0.0), -1
            );
            if (this.progress.getValue()) {
               Type059.method1427(
                  Text.of(
                     breakmanager$breakdata.field_7f8U0v6
                        ? "§4Failed"
                        : (
                           breakmanager$breakdata.field_1f26yR2nV
                              ? "Broke"
                              : this.w8m64s.format(Math.min(1.0, breakmanager$breakdata.Zq6q.elapsedMillis() / breakmanager$breakdata.gESmOECVB) * 100.0)
                        )
                  ),
                  breakmanager$breakdata.hv6U6p.toCenterPos().add(0.0, -0.15, 0.0),
                  0.0,
                  0.0,
                  1.0,
                  breakmanager$breakdata.field_1f26yR2nV
                     ? (mc.world.isAir(breakmanager$breakdata.hv6U6p) ? this.rRaPeph : this.fe5B0wG6Z)
                     : ColorUtil.method514(this.fe5B0wG6Z, this.rRaPeph, breakmanager$breakdata.Zq6q.elapsedMillis() / breakmanager$breakdata.gESmOECVB)
               );
            }
         }
      }

      if (this.second.getValue()) {
         for (int i : Frog.BREAK.field_9oW9.keySet()) {
            BreakManager.BreakData breakmanager$breakdata1 = Frog.BREAK.field_9oW9.get(i);
            if (breakmanager$breakdata1 != null && breakmanager$breakdata1.method508() != null && !mc.world.isAir(breakmanager$breakdata1.hv6U6p)) {
               BreakManager.BreakData breakmanager$breakdata2 = Frog.BREAK.v9no.get(i);
               if (breakmanager$breakdata2 == null || !breakmanager$breakdata2.hv6U6p.equals(breakmanager$breakdata1.hv6U6p)) {
                  double d1 = 0.5 * (1.0 - breakmanager$breakdata1.field_7Z4UJNT.method1475(this.ease.getValue()));
                  Box box1 = new Box(breakmanager$breakdata1.hv6U6p).shrink(d1, d1, d1).shrink(-d1, -d1, -d1);
                  if (this.secondFill.g55D5fC) {
                     Type059.method1429(var1, box1, this.secondFill.getValue());
                  }

                  if (this.secondBox.g55D5fC) {
                     Type059.method1430(var1, box1, this.secondBox.getValue());
                  }

                  Type059.method1426(
                     breakmanager$breakdata1.method508().getName().getString(), breakmanager$breakdata1.hv6U6p.toCenterPos().add(0.0, 0.15, 0.0), -1
                  );
                  Type059.method1426("Double", breakmanager$breakdata1.hv6U6p.toCenterPos().add(0.0, -0.15, 0.0), this.h1h8.getRGB());
               }
            } else {
               Frog.BREAK.field_9oW9.remove(i);
            }
         }
      }
   }

   public static double method786(BlockPos var0, boolean var1) {
      int i = method117(var0);
      if (i == -1) {
         i = mc.player.getInventory().selectedSlot;
      }

      BlockPos blockpos2;
      int l;
      double d0;
      if (var1) {
         int j = i;
         BlockPos blockpos = var0;
         d0 = 1.0;
         l = j;
         blockpos2 = blockpos;
      } else {
         int k = i;
         BlockPos blockpos1 = var0;
         d0 = INSTANCE.damage.getValue();
         l = k;
         blockpos2 = blockpos1;
      }

      return method112(blockpos2, l, d0);
   }

   static int method117(BlockPos var0) {
      AtomicInteger atomicinteger = new AtomicInteger();
      atomicinteger.set(-1);
      float f = 1.0F;

      for (Entry entry : Type082.method1733().entrySet()) {
         float f1;
         float f2;
         if (!(((ItemStack)entry.getValue()).getItem() instanceof AirBlockItem)
            && (
                     f2 = EnchantmentHelper.getLevel(
                        (RegistryEntry)mc.world.getRegistryManager().get(Enchantments.EFFICIENCY.getRegistryRef()).getEntry(Enchantments.EFFICIENCY).get(),
                        (ItemStack)entry.getValue()
                     )
                  )
                  + (f1 = ((ItemStack)entry.getValue()).getMiningSpeedMultiplier(mc.world.getBlockState(var0)))
               > f) {
            f = f2 + f1;
            atomicinteger.set((Integer)entry.getKey());
         }
      }

      return atomicinteger.get();
   }

   static double method112(BlockPos var0, int var1, double var2) {
      return 1.0F / method113(var0, mc.player.getInventory().getStack(var1)) / 20.0F * 1000.0F * var2;
   }

   static float method113(BlockPos var0, ItemStack var1) {
      BlockState blockstate = mc.world.getBlockState(var0);
      float f = blockstate.getHardness(mc.world, var0);
      if (f < 0.0F) {
         return 0.0F;
      }

      float f2;
      if (blockstate.isToolRequired() && !var1.isSuitableFor(blockstate)) {
         f2 = 100.0F;
      } else {
         f2 = 30.0F;
      }

      float f1 = f2;
      return method114(blockstate, var1) / f / f1;
   }

   static float method114(BlockState var0, ItemStack var1) {
      float f = method115(var0, var1);
      int i;
      if (f > 1.0F
         && (
               i = EnchantmentHelper.getLevel(
                  (RegistryEntry)mc.world.getRegistryManager().get(Enchantments.EFFICIENCY.getRegistryRef()).getEntry(Enchantments.EFFICIENCY).get(), var1
               )
            )
            > 0
         && !var1.isEmpty()) {
         f += (float)(StrictMath.pow(i, 2.0) + 1.0);
      }

      float f1;
      if (f < 0.0F) {
         f1 = 0.0F;
      } else {
         f1 = f;
      }

      return f1;
   }

   static float method115(BlockState var0, ItemStack var1) {
      float f = 1.0F;
      if (var1 != null && !var1.isEmpty()) {
         f *= var1.getMiningSpeedMultiplier(var0);
      }

      return f;
   }
}
