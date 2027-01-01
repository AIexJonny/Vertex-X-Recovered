package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ConfigFiles;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.KeybindSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.Stopwatch;
import dev.asahikawa.recovered.StringSetting;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.ColorUtil;
import dev.asahikawa.recovered.other.Type036;
import dev.asahikawa.recovered.other.Type046;
import dev.asahikawa.recovered.other.Type059;
import dev.asahikawa.recovered.other.Type082;
import dev.asahikawa.recovered.other.Type083;
import java.awt.Color;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;

public class ProjectionModule extends ClientModule {
   public static ProjectionModule INSTANCE;
   private static final long field_0xlD = 100000L;
   private static final int MPwAmGMi1 = 2048;
   private static final double T3erHyVpw = 32.0;
   private static final Color field_51mH = new Color(85, 255, 120, 90);
   private static final Color OA0YKxv76 = new Color(255, 80, 80, 90);
   private static final Color field_3t7Fu = new Color(189, 153, 255, 200);
   public final StringSetting file = this.register(new StringSetting("File", "build"));
   public final KeybindSetting save = this.register(new KeybindSetting("Save", -1));
   public final KeybindSetting load = this.register(new KeybindSetting("Load", -1));
   private final NumberSetting sizeX = this.register(new NumberSetting("SizeX", 5, 1, 64));
   private final NumberSetting sizeY = this.register(new NumberSetting("SizeY", 5, 1, 64));
   private final NumberSetting sizeZ = this.register(new NumberSetting("SizeZ", 5, 1, 64));
   private final BooleanSetting building = this.register(new BooleanSetting("Building", true));
   private final NumberSetting placeDelay = this.register(new NumberSetting("PlaceDelay", 50.0, 0.0, 500.0, 1.0));
   private final NumberSetting blocksPer = this.register(new NumberSetting("BlocksPer", 1, 1, 8));
   private final NumberSetting range = this.register(new NumberSetting("Range", 4.5, 1.0, 6.0, 0.1));
   private final BooleanSetting packetPlace = this.register(new BooleanSetting("PacketPlace", true));
   private final BooleanSetting rotate = this.register(new BooleanSetting("Rotate", true));
   private final BooleanSetting inventorySwap = this.register(new BooleanSetting("InventorySwap", true));
   private final BooleanSetting breakSetting = this.register(new BooleanSetting("Break", true));
   private final BooleanSetting usingPause = this.register(new BooleanSetting("UsingPause", true));
   private final BooleanSetting render = this.register(new BooleanSetting("Render", true));
   private final Map<BlockPos, Block> vuSF4 = new LinkedHashMap<>();
   private final Map<Block, Boolean> field_9gRQC9Jd = new LinkedHashMap<>();
   private final Stopwatch field_6LjtUT2 = new Stopwatch();
   private final Stopwatch ePGXK27Q = new Stopwatch();
   private BlockPos X32690Kks;
   private int rZv1Wq;
   private int n6rx;
   private int field_44V4EXc1N;
   private int UW81;
   private int Iv6LVpZ;
   private boolean sNdnxLKBM;
   private boolean G1n2l;
   private boolean field_5Pi007pn;

   public ProjectionModule() {
      super("Projection", "Saves a region to a file and rebuilds it for you.", ClientModule.Category.Render);
      this.setLocalizedName("投影");
      INSTANCE = this;
   }

   @Override
   public void onEnable() {
      this.method1647();
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!var1.method180() && !isClientUnavailable()) {
         this.method1641();
         if (this.ePGXK27Q.passedMillis(500L)) {
            this.method1647();
            this.ePGXK27Q.reset();
         }

         this.method1643();
      }
   }

   private void method1641() {
      boolean flag1;
      if (mc.currentScreen == null) {
         flag1 = true;
      } else {
         flag1 = false;
      }

      boolean flag = flag1;
      if (flag && this.save.method1797() && !this.G1n2l) {
         this.yyc0q();
      }

      if (flag && this.load.method1797() && !this.field_5Pi007pn) {
         this.method1180();
      }

      this.G1n2l = this.save.method1797();
      this.field_5Pi007pn = this.load.method1797();
   }

   private BlockPos method1642() {
      if (isClientUnavailable()) {
         return null;
      }

      BlockPos blockpos = mc.player.getBlockPos();
      return new BlockPos(blockpos.getX(), blockpos.getY() - 1, blockpos.getZ());
   }

   private void yyc0q() {
      BlockPos blockpos = this.method1642();
      if (blockpos != null) {
         int i = Math.max(1, this.sizeX.getInt());
         int j = Math.max(1, this.sizeY.getInt());
         int k = Math.max(1, this.sizeZ.getInt());
         long l = (long)i * j * k;
         if (l > 100000L) {
            long l1 = l;
            this.sendMessage("§cRegion too big: " + l1 + " blocks (max 100000)");
         } else {
            ArrayList arraylist = new ArrayList();

            for (int i1 = 0; i1 < i; i1++) {
               for (int j1 = 0; j1 < j; j1++) {
                  for (int k1 = 0; k1 < k; k1++) {
                     BlockPos blockpos1 = blockpos.add(i1, j1, k1);
                     BlockState blockstate = mc.world.getBlockState(blockpos1);
                     if (!blockstate.isAir()) {
                        String s = String.valueOf(Registries.BLOCK.getId(blockstate.getBlock()));
                        int k2 = k1;
                        int j2 = j1;
                        int i2 = i1;
                        arraylist.add(i2 + " " + j2 + " " + k2 + " " + s);
                     }
                  }
               }
            }

            if (arraylist.isEmpty()) {
               this.sendMessage("§cRegion is empty");
            } else {
               ArrayList arraylist1 = new ArrayList();
               arraylist1.add("vertex-projection 1");
               int k5 = blockpos.getX();
               int j3 = blockpos.getZ();
               int i3 = blockpos.getY();
               int l2 = k5;
               arraylist1.add("origin " + l2 + " " + i3 + " " + j3);
               int i4 = k;
               int l3 = j;
               int k3 = i;
               arraylist1.add("size " + k3 + " " + l3 + " " + i4);
               int j4 = arraylist.size();
               arraylist1.add("blocks " + j4);
               arraylist1.addAll(arraylist);
               File file1 = this.method424();
               String s1 = DyfdmL4(this.file.getValue());
               File file2 = new File(file1, s1 + ".txt");

               try {
                  Files.write(file2.toPath(), arraylist1, StandardCharsets.UTF_8);
               } catch (Exception exception) {
                  String s2 = exception.getMessage();
                  this.sendMessage("§cFailed to save schematic: " + s2);
                  return;
               }

               String s4 = file2.getName();
               int j5 = arraylist.size();
               int i5 = k;
               int l4 = j;
               int k4 = i;
               String s3 = s4;
               this.sendMessage("§7[§bProjection§7] §aSaved §f" + s3 + " §7(" + k4 + "x" + l4 + "x" + i5 + ", " + j5 + " blocks)");
            }
         }
      }
   }

   private void method1180() {
      File file1 = this.method424();
      String s3 = DyfdmL4(this.file.getValue());
      File file2 = new File(file1, s3 + ".txt");
      if (!file2.isFile()) {
         String s4 = file2.getName();
         this.sendMessage("§cSchematic not found: §f" + s4);
      } else {
         List<String> list;
         try {
            list = Files.readAllLines(file2.toPath(), StandardCharsets.UTF_8);
         } catch (Exception exception) {
            String s5 = exception.getMessage();
            this.sendMessage("§cFailed to read schematic: " + s5);
            return;
         }

         LinkedHashMap<BlockPos, Block> linkedhashmap = new LinkedHashMap();
         BlockPos blockpos = null;
         int i = 0;
         int j = 0;
         int k = 0;

         for (String s : list) {
            String s1 = s.replace("\ufeff", "").trim();
            if (!s1.isEmpty()) {
               String[] astring = s1.split("\\s+");
               String s2 = astring[0].toLowerCase();
               switch (s2) {
                  case "origin":
                     if (astring.length >= 4) {
                        Integer integer4 = method1034(astring[1]);
                        Integer integer6 = method1034(astring[2]);
                        Integer integer8 = method1034(astring[3]);
                        if (integer4 != null && integer6 != null && integer8 != null) {
                           blockpos = new BlockPos(integer4, integer6, integer8);
                        }
                     }
                     break;
                  case "size":
                     if (astring.length >= 4) {
                        Integer integer3 = method1034(astring[1]);
                        Integer integer5 = method1034(astring[2]);
                        Integer integer7 = method1034(astring[3]);
                        if (integer3 != null && integer5 != null && integer7 != null) {
                           i = integer3;
                           j = integer5;
                           k = integer7;
                        }
                     }
                     break;
                  default:
                     if (!s2.equals("vertex-projection") && !s2.equals("blocks") && astring.length >= 4) {
                        Integer integer = method1034(astring[0]);
                        Integer integer1 = method1034(astring[1]);
                        Integer integer2 = method1034(astring[2]);
                        Identifier identifier = Identifier.tryParse(astring[3]);
                        Block block = identifier == null ? null : (Block)Registries.BLOCK.get(identifier);
                        if (integer != null && integer1 != null && integer2 != null && block != null && block != Blocks.AIR) {
                           linkedhashmap.put(new BlockPos(integer, integer1, integer2), block);
                        }
                     }
               }
            }
         }

         if (linkedhashmap.isEmpty()) {
            String s6 = file2.getName();
            this.sendMessage("§cSchematic is empty or invalid: §f" + s6);
         } else {
            if (i <= 0 || j <= 0 || k <= 0) {
               int l = 0;
               int i1 = 0;
               int j1 = 0;

               for (BlockPos blockpos2 : linkedhashmap.keySet()) {
                  l = Math.max(l, blockpos2.getX());
                  i1 = Math.max(i1, blockpos2.getY());
                  j1 = Math.max(j1, blockpos2.getZ());
               }

               i = l + 1;
               j = i1 + 1;
               k = j1 + 1;
            }

            this.vuSF4.clear();
            this.vuSF4.putAll(linkedhashmap);
            this.rZv1Wq = i;
            this.n6rx = j;
            this.field_44V4EXc1N = k;
            this.sNdnxLKBM = true;
            BlockPos blockpos1 = this.method1642();
            this.X32690Kks = blockpos1 != null ? blockpos1 : blockpos;
            this.method1647();
            String s7 = file2.getName();
            this.fre9("Loaded " + s7);
         }
      }
   }

   private File method424() {
      File file1 = new File(ConfigFiles.method424(), "projection");
      if (!file1.exists()) {
         file1.mkdirs();
      }

      return file1;
   }

   private void method1643() {
      if (this.sNdnxLKBM && this.building.getValue() && this.X32690Kks != null) {
         if (!this.usingPause.getValue() || !mc.player.isUsingItem()) {
            if (!this.inventorySwap.getValue() || Type046.IJOI2()) {
               if (this.field_6LjtUT2.passedMillis((long)this.placeDelay.getValue())) {
                  ArrayList<ProjectionModule.Target> arraylist = new ArrayList();

                  for (Entry entry : this.vuSF4.entrySet()) {
                     BlockPos blockpos = this.X32690Kks.add((Vec3i)entry.getKey());
                     if (mc.world.getBlockState(blockpos).getBlock() != entry.getValue()) {
                        arraylist.add(new ProjectionModule.Target(blockpos, (Block)entry.getValue()));
                     }
                  }

                  if (!arraylist.isEmpty()) {
                     Vec3d vec3d = mc.player.getEyePos();
                     arraylist.sort(Comparator.comparingDouble(var1x -> var1x.I4vS.toCenterPos().squaredDistanceTo(vec3d)));
                     int i = 0;
                     int j = this.blocksPer.getInt();

                     for (ProjectionModule.Target projectionmodule$target : arraylist) {
                        if (i >= j || !this.field_6LjtUT2.passedMillis((long)this.placeDelay.getValue())) {
                           break;
                        }

                        if (this.method1644(projectionmodule$target.I4vS, projectionmodule$target.kAD5fAS)) {
                           i++;
                           this.field_6LjtUT2.reset();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean method1644(BlockPos var1, Block var2) {
      if (var2.asItem() == Items.AIR) {
         return false;
      }

      int i = this.method1645(var2);
      if (i == -1) {
         return false;
      }

      BlockPos blockpos = var1;
      Direction direction = Type083.method1763(blockpos);
      if (direction == null) {
         if (!Type083.gyPM(blockpos)) {
            return false;
         }

         blockpos = this.method913(blockpos);
         if (blockpos == null) {
            return false;
         }

         direction = Type083.method1763(blockpos);
         if (direction == null) {
            return false;
         }
      }

      if (!Type083.method1744(blockpos, this.range.getValue(), true)) {
         return false;
      }

      Vec3d vec3d = new Vec3d(
         blockpos.getX() + 0.5 + direction.getVector().getX() * 0.5,
         blockpos.getY() + 0.5 + direction.getVector().getY() * 0.5,
         blockpos.getZ() + 0.5 + direction.getVector().getZ() * 0.5
      );
      if (this.rotate.getValue()) {
         Frog.ROTATION.method1560(vec3d);
      }

      if (this.breakSetting.getValue()) {
         Type036.method762(blockpos, this.rotate.getValue(), true);
      } else if (Type083.method1748(blockpos, false)) {
         return false;
      }

      int j = mc.player.getInventory().selectedSlot;
      this.cry2dN3u(i);
      Type083.aR186Z.add(blockpos);
      if (Type083.method1783()) {
         Type083.method1760(blockpos, false, Hand.MAIN_HAND, this.packetPlace.getValue());
      } else {
         Type083.method860(blockpos.offset(direction), direction.getOpposite(), false, Hand.MAIN_HAND, this.packetPlace.getValue());
      }

      if (this.inventorySwap.getValue()) {
         this.cry2dN3u(i);
         Type046.method947();
      } else {
         this.cry2dN3u(j);
      }

      if (this.rotate.getValue()) {
         Frog.ROTATION.method1559();
      }

      return true;
   }

   private BlockPos method913(BlockPos var1) {
      for (Direction direction : Direction.values()) {
         BlockPos blockpos = var1.offset(direction);
         if (Type083.method1769(blockpos, direction.getOpposite()) && Type083.method298(blockpos)) {
            return blockpos;
         }
      }

      return null;
   }

   private void cry2dN3u(int var1) {
      if (this.inventorySwap.getValue()) {
         Type082.fre9(var1, mc.player.getInventory().selectedSlot);
      } else {
         Type082.fre9(var1);
      }
   }

   private int method1645(Block var1) {
      Item item = var1.asItem();
      if (item == Items.AIR) {
         return -1;
      } else {
         return this.inventorySwap.getValue() ? Type082.method433(item) : Type082.method108(var1);
      }
   }

   private int method1646(Block var1) {
      Item item = var1.asItem();
      if (item == Items.AIR) {
         return 0;
      }

      if (this.inventorySwap.getValue()) {
         return Type082.method868(item);
      }

      int i = 0;

      for (int j = 0; j < 9; j++) {
         ItemStack itemstack = mc.player.getInventory().getStack(j);
         if (itemstack.getItem() == item) {
            i += itemstack.getCount();
         }
      }

      return i;
   }

   private void method1647() {
      this.field_9gRQC9Jd.clear();
      this.UW81 = 0;
      this.Iv6LVpZ = this.vuSF4.size();
      if (this.sNdnxLKBM && !isClientUnavailable() && this.X32690Kks != null) {
         for (Entry entry : this.vuSF4.entrySet()) {
            Block block = (Block)entry.getValue();
            if (!this.field_9gRQC9Jd.containsKey(block)) {
               Map map3 = this.field_9gRQC9Jd;
               Map map2;
               Block block3;
               boolean flag;
               if (this.method1645(block) != -1) {
                  Block block1 = block;
                  Map map = map3;
                  flag = true;
                  block3 = block1;
                  map2 = map;
               } else {
                  Block block2 = block;
                  Map map1 = map3;
                  flag = false;
                  block3 = block2;
                  map2 = map1;
               }

               map2.put(block3, flag);
            }

            BlockPos blockpos = this.X32690Kks.add((Vec3i)entry.getKey());
            if (mc.world.getBlockState(blockpos).getBlock() != block) {
               this.UW81++;
            }
         }
      }
   }

   private void fre9(String var1) {
      if (this.sNdnxLKBM && !isClientUnavailable() && this.X32690Kks != null) {
         LinkedHashMap<Block, Integer> linkedhashmap = new LinkedHashMap();
         int i = 0;

         for (Entry entry : this.vuSF4.entrySet()) {
            BlockPos blockpos = this.X32690Kks.add((Vec3i)entry.getKey());
            if (mc.world.getBlockState(blockpos).getBlock() == entry.getValue()) {
               i++;
            } else {
               Integer integer = (Integer)linkedhashmap.get(entry.getValue());
               linkedhashmap.put((Block)entry.getValue(), integer == null ? 1 : integer + 1);
            }
         }

         int l2 = this.rZv1Wq;
         int i3 = this.n6rx;
         int j3 = this.field_44V4EXc1N;
         int k3 = this.vuSF4.size();
         int i2 = i;
         int l1 = k3;
         int k1 = j3;
         int j1 = i3;
         int i1 = l2;
         String s = var1;
         this.sendMessage("§7[§bProjection§7] §f" + s + " §7(" + i1 + "x" + j1 + "x" + k1 + ", " + l1 + " blocks, §a" + i2 + "§7 placed)");
         StringBuilder stringbuilder = new StringBuilder();
         StringBuilder stringbuilder1 = new StringBuilder();
         int k2 = 0;

         for (Entry entry1 : linkedhashmap.entrySet()) {
            int j = (Integer)entry1.getValue();
            int k = this.method1646((Block)entry1.getKey());
            if (k > 0) {
               if (stringbuilder.length() > 0) {
                  stringbuilder.append("§7, ");
               }

               stringbuilder.append("§a").append(Math.min(k, j)).append("x §f").append(((Block)entry1.getKey()).getName().getString());
            }

            int l = Math.max(0, j - k);
            if (l > 0) {
               if (stringbuilder1.length() > 0) {
                  stringbuilder1.append("§7, ");
               }

               stringbuilder1.append("§c").append(l).append("x §f").append(((Block)entry1.getKey()).getName().getString());
               k2 += l;
            }
         }

         String s1 = stringbuilder.length() == 0 ? "§7nothing" : stringbuilder.toString();
         this.sendMessage("§7Have: " + s1);
         String s2 = stringbuilder1.length() == 0 ? "§anone" : stringbuilder1.toString();
         int j2 = k2;
         this.sendMessage("§7Missing §7(" + j2 + ")§f: " + s2);
      }
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      if (this.render.getValue() && !isClientUnavailable()) {
         if (this.sNdnxLKBM && this.X32690Kks != null) {
            double d0 = 1024.0;
            Vec3d vec3d = mc.player.getEyePos();
            int j = 0;

            for (Entry entry : this.vuSF4.entrySet()) {
               BlockPos blockpos = this.X32690Kks.add((Vec3i)entry.getKey());
               if (!(vec3d.squaredDistanceTo(blockpos.toCenterPos()) > d0) && mc.world.getBlockState(blockpos).getBlock() != entry.getValue()) {
                  boolean flag = Boolean.TRUE.equals(this.field_9gRQC9Jd.get(entry.getValue()));
                  this.method1648(var1, blockpos, flag ? field_51mH : OA0YKxv76);
                  if (++j >= 2048) {
                     break;
                  }
               }
            }
         }

         BlockPos blockpos1 = this.sNdnxLKBM && this.X32690Kks != null ? this.X32690Kks : this.method1642();
         if (blockpos1 != null) {
            int i = this.sNdnxLKBM ? this.rZv1Wq : Math.max(1, this.sizeX.getInt());
            int k = this.sNdnxLKBM ? this.n6rx : Math.max(1, this.sizeY.getInt());
            int l = this.sNdnxLKBM ? this.field_44V4EXc1N : Math.max(1, this.sizeZ.getInt());
            Box box = new Box(blockpos1.getX(), blockpos1.getY(), blockpos1.getZ(), blockpos1.getX() + i, blockpos1.getY() + k, blockpos1.getZ() + l);
            Type059.method1430(var1, box, field_3t7Fu);
         }
      }
   }

   private void method1648(MatrixStack var1, BlockPos var2, Color var3) {
      Box box = new Box(var2);
      Type059.method1429(var1, box, var3);
      Type059.method1430(var1, box, ColorUtil.method519(var3, Math.min(255, var3.getAlpha() + 140)));
   }

   @Override
   public String getInfo() {
      if (this.sNdnxLKBM && this.Iv6LVpZ > 0) {
         int k = this.Iv6LVpZ - this.UW81;
         int j = this.Iv6LVpZ;
         int i = k;
         return i + "/" + j;
      } else {
         return null;
      }
   }

   private static Integer method1034(String var0) {
      try {
         return Integer.parseInt(var0);
      } catch (NumberFormatException numberformatexception) {
         return null;
      }
   }

   private static String DyfdmL4(String var0) {
      if (var0 == null) {
         return "build";
      }

      String s = var0.trim().replaceAll("[\\\\/:*?\"<>|]", "_");
      if (s.toLowerCase().endsWith(".txt")) {
         s = s.substring(0, s.length() - 4);
      }

      String s1;
      if (s.isEmpty()) {
         s1 = "build";
      } else {
         s1 = s;
      }

      return s1;
   }

   private static final class Target {
      private final BlockPos I4vS;
      private final Block kAD5fAS;

      private Target(BlockPos var1, Block var2) {
         this.I4vS = var1;
         this.kAD5fAS = var2;
      }
   }
}
