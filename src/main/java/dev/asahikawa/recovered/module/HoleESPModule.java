package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.other.ColorUtil;
import dev.asahikawa.recovered.other.Type059;
import dev.asahikawa.recovered.other.Type083;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Blocks;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;

public class HoleESPModule extends ClientModule {
   public static HoleESPModule INSTANCE;
   public final NumberSetting startFade = this.register(new NumberSetting("StartFade", 5.0, 1.0, 20.0));
   public final NumberSetting distance = this.register(new NumberSetting("Distance", 6.0, 1.0, 20.0));
   public final NumberSetting airHeight = this.register(new NumberSetting("AirHeight", 1.0, -3.0, 3.0, 0.01));
   public final BooleanSetting airYCheck = this.register(new BooleanSetting("AirYCheck", true));
   public final NumberSetting height = this.register(new NumberSetting("Height", 1.0, -3.0, 3.0, 0.1));
   public final NumberSetting wallHeight = this.register(new NumberSetting("WallHeight", 3.0, -3.0, 3.0, 0.1));
   public final BooleanSetting sideCheck = this.register(new BooleanSetting("SideCheck", true));
   private final ColorSetting airFill = this.register(new ColorSetting("AirFill", new Color(148, 0, 0, 100)).method207(true));
   private final ColorSetting airBox = this.register(new ColorSetting("AirBox", new Color(148, 0, 0, 100)).method207(true));
   private final ColorSetting airFade = this.register(new ColorSetting("AirFade", new Color(148, 0, 0, 0)).method207(true));
   private final ColorSetting unsafeFill = this.register(new ColorSetting("UnsafeFill", new Color(255, 0, 0, 50)).method207(true));
   private final ColorSetting unsafeBox = this.register(new ColorSetting("UnsafeBox", new Color(255, 0, 0, 100)).method207(true));
   private final ColorSetting unsafeFade = this.register(new ColorSetting("UnsafeFade", new Color(255, 0, 0, 0)).method207(true));
   private final ColorSetting safeFill = this.register(new ColorSetting("SafeFill", new Color(8, 255, 79, 50)).method207(true));
   private final ColorSetting safeBox = this.register(new ColorSetting("SafeBox", new Color(8, 255, 79, 100)).method207(true));
   private final ColorSetting safeFade = this.register(new ColorSetting("SafeFade", new Color(8, 255, 79, 100)).method207(true));
   private final ColorSetting wallFill = this.register(new ColorSetting("WallFill", new Color(0, 255, 255, 128)).method207(true));
   private final ColorSetting wallBox = this.register(new ColorSetting("WallBox", new Color(0, 225, 255, 255)).method207(true));
   private final ColorSetting wallFade = this.register(new ColorSetting("WallFade", new Color(0, 255, 255, 64)).method207(true));
   private final ColorSetting wallSideFill = this.register(new ColorSetting("WallSideFill", new Color(0, 255, 255, 128)).method207(true));
   private final ColorSetting wallSideBox = this.register(new ColorSetting("WallSideBox", new Color(0, 225, 255, 255)).method207(true));
   private final ColorSetting wallSideFade = this.register(new ColorSetting("WallSideFade", new Color(0, 255, 255, 64)).method207(true));
   private final NumberSetting updateDelay = this.register(new NumberSetting("UpdateDelay", 50, 0, 1000));
   private final List<BlockPos> gIod = new ArrayList<>();
   private final List<BlockPos> THXV = new ArrayList<>();
   private final List<BlockPos> sZwgJ6N = new ArrayList<>();
   private final List<BlockPos> D5FEd27E = new ArrayList<>();
   private final List<BlockPos> field_5PfIYgt = new ArrayList<>();
   private final Stopwatch P549V = new Stopwatch();
   boolean KWurD75N = false;
   private List<BlockPos> g1puId = new ArrayList<>();
   private List<BlockPos> Bt346qoB = new ArrayList<>();
   private List<BlockPos> J90bH4GD = new ArrayList<>();
   private List<BlockPos> field_234X8a7e = new ArrayList<>();
   private List<BlockPos> J9RK0y = new ArrayList<>();

   public HoleESPModule() {
      super("HoleESP", ClientModule.Category.Render);
      this.setLocalizedName("坑透视");
      INSTANCE = this;
   }

   @Override
   public void onToggle() {
      if (Frog.THREAD != null) {
         Frog.THREAD.method233();
      }
   }

   public void method416() {
      if (!isClientUnavailable() && !this.isDisabled()) {
         if (!this.KWurD75N && this.P549V.passedMillis(this.updateDelay.getValue())) {
            this.g1puId = new ArrayList<>(this.gIod);
            this.Bt346qoB = new ArrayList<>(this.THXV);
            this.J90bH4GD = new ArrayList<>(this.sZwgJ6N);
            this.field_234X8a7e = new ArrayList<>(this.D5FEd27E);
            this.J9RK0y = new ArrayList<>(this.field_5PfIYgt);
            this.P549V.reset();
            this.THXV.clear();
            this.gIod.clear();
            this.sZwgJ6N.clear();
            this.D5FEd27E.clear();
            this.field_5PfIYgt.clear();

            for (BlockPos blockpos : Type083.method1779(this.distance.getFloat(), mc.player.getPos())) {
               if (this.wiNR(blockpos) && this.wiNR(blockpos.up(2)) && this.wiNR(blockpos.down())) {
                  Direction direction = this.method417(blockpos);
                  if (direction != null || !this.sideCheck.getValue()) {
                     this.D5FEd27E.add(blockpos);
                  }

                  if (direction != null) {
                     this.field_5PfIYgt.add(blockpos.offset(direction));
                  }
               }

               HoleESPModule.Type holeespmodule$type;
               if ((holeespmodule$type = this.method418(blockpos)) == HoleESPModule.Type.Bedrock) {
                  this.THXV.add(blockpos);
               } else if (holeespmodule$type == HoleESPModule.Type.Normal) {
                  this.gIod.add(blockpos);
               } else if (holeespmodule$type == HoleESPModule.Type.Air) {
                  this.sZwgJ6N.add(blockpos);
               }
            }
         }
      }
   }

   private Direction method417(BlockPos var1) {
      double d0 = Double.MAX_VALUE;
      Direction direction = null;

      for (Direction direction1 : Direction.values()) {
         BlockPos blockpos;
         if (direction1 != Direction.UP
            && direction1 != Direction.DOWN
            && Type083.method1781(new Box((blockpos = var1.offset(direction1)).down()))
            && !Type083.method1781(new Box(blockpos))
            && !Type083.method1781(new Box(blockpos.up()))) {
            if (direction == null) {
               direction = direction1;
               d0 = mc.player.getEyePos().distanceTo(blockpos.toCenterPos());
            } else if (mc.player.getEyePos().distanceTo(blockpos.toCenterPos()) < d0) {
               direction = direction1;
               d0 = mc.player.getEyePos().distanceTo(blockpos.toCenterPos());
            }
         }
      }

      return direction;
   }

   private boolean wiNR(BlockPos var1) {
      boolean flag;
      if (mc.world.getBlockState(var1).getBlock() == Blocks.BEDROCK) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   HoleESPModule.Type method418(BlockPos var1) {
      if (mc.world.isAir(var1)
         && (!this.airYCheck.getValue() || var1.getY() == mc.player.getBlockY() - 1 || var1.getY() == mc.player.getBlockY())
         && Frog.HOLE.jfQSmAs(var1.up())) {
         return HoleESPModule.Type.Air;
      }

      int i = 0;
      boolean flag = true;

      for (Direction direction : Direction.values()) {
         if (direction != Direction.UP && direction != Direction.DOWN && Frog.HOLE.jfQSmAs(var1.offset(direction))) {
            if (mc.world.getBlockState(var1.offset(direction)).getBlock() != Blocks.BEDROCK) {
               flag = false;
            }

            i++;
         }
      }

      if (mc.world.isAir(var1) && mc.world.isAir(var1.up()) && mc.world.isAir(var1.up(2)) && i > 3 && Type083.method1782(mc.player, new Box(var1.down()))) {
         return flag ? HoleESPModule.Type.Bedrock : HoleESPModule.Type.Normal;
      } else {
         return Frog.HOLE.method1530(var1) ? HoleESPModule.Type.Normal : HoleESPModule.Type.None;
      }
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      this.KWurD75N = true;
      this.method419(var1, this.Bt346qoB, this.safeFill, this.safeFade, this.safeBox, this.height.getValue());
      this.method419(var1, this.J90bH4GD, this.airFill, this.airFade, this.airBox, this.airHeight.getValue());
      this.method419(var1, this.g1puId, this.unsafeFill, this.unsafeFade, this.unsafeBox, this.height.getValue());
      this.method419(var1, this.field_234X8a7e, this.wallFill, this.wallFade, this.wallBox, this.wallHeight.getValue());
      this.method419(var1, this.J9RK0y, this.wallSideFill, this.wallSideFade, this.wallSideBox, this.height.getValue());
      this.KWurD75N = false;
   }

   private void method419(MatrixStack var1, List<BlockPos> var2, ColorSetting var3, ColorSetting var4, ColorSetting var5, double var6) {
      for (BlockPos blockpos : var2) {
         double d0 = mc.player.getPos().distanceTo(blockpos.toCenterPos());
         double d1 = d0 > this.startFade.getValue()
            ? Math.max(Math.min(1.0, 1.0 - (d0 - this.startFade.getValue()) / (this.distance.getValue() - this.startFade.getValue())), 0.0)
            : 1.0;
         Box box = new Box(blockpos.getX(), blockpos.getY(), blockpos.getZ(), blockpos.getX() + 1, blockpos.getY() + var6, blockpos.getZ() + 1);
         if (var3.g55D5fC) {
            if (var4.g55D5fC) {
               Type059.method1435(
                  var1,
                  box,
                  ColorUtil.method519(var3.getValue(), (int)(var3.getValue().getAlpha() * d1)),
                  ColorUtil.method519(var4.getValue(), (int)(var4.getValue().getAlpha() * d1))
               );
            } else {
               Type059.method1429(var1, box, ColorUtil.method519(var3.getValue(), (int)(var3.getValue().getAlpha() * d1)));
            }
         }

         if (var5.g55D5fC) {
            Type059.method1430(var1, box, ColorUtil.method519(var5.getValue(), (int)(var5.getValue().getAlpha() * d1)));
         }
      }
   }

   public enum Type {
      None,
      Air,
      Normal,
      Bedrock;
   }
}
