package dev.asahikawa.recovered.module;

import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.EventHandler;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.PacketEvent;
import dev.asahikawa.recovered.other.DisconnectEvent;
import dev.asahikawa.recovered.other.ScreenChangeEvent;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type072;
import java.awt.Color;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.DownloadingTerrainScreen;
import net.minecraft.fluid.FluidState;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.AcknowledgeChunksC2SPacket;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.chunk.BiMapPalette;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.Palette;
import net.minecraft.world.chunk.PalettedContainer;
import net.minecraft.world.chunk.ReadableContainer;
import net.minecraft.world.chunk.WorldChunk;

public class ChunkESPModule extends ClientModule {
   private static final ExecutorService y2laR1yM = Executors.newCachedThreadPool();
   private static final Direction[] W406Oxp = new Direction[]{Direction.EAST, Direction.NORTH, Direction.WEST, Direction.SOUTH, Direction.UP};
   private static final Set<Block> field_4a3UZDk = new HashSet<>();
   private static final Set<Block> J1ps205X5 = new HashSet<>();
   private static final Set<Block> ZyCK3 = new HashSet<>();
   public static int field_92A5772kg = 0;
   public static int M00O3I6 = 0;
   public static int wizBc4 = 0;
   public static int Cz64cLGP3 = 0;
   public static int field_45KL9z = 0;
   public final EnumSetting<ChunkESPModule.DetectMode> detectMode = this.register(new EnumSetting<>("DetectMode", ChunkESPModule.DetectMode.Normal));
   public final NumberSetting chunksDistance = this.register(new NumberSetting("Chunks-Distance", 128, 6, 1024));
   public final NumberSetting renderHeight = this.register(new NumberSetting("RenderHeight", 0, -112, 319));
   final Set<ChunkPos> nH9oiV = Collections.synchronizedSet(new HashSet<>());
   final Set<ChunkPos> ce4r = Collections.synchronizedSet(new HashSet<>());
   final Set<ChunkPos> a60Py0b = Collections.synchronizedSet(new HashSet<>());
   final Set<ChunkPos> field_26AD5 = Collections.synchronizedSet(new HashSet<>());
   final Set<ChunkPos> field_4a33 = Collections.synchronizedSet(new HashSet<>());
   private final BooleanSetting paletteExploit = this.register(new BooleanSetting("PaletteExploit", true));
   private final BooleanSetting beingUpdated = this.register(new BooleanSetting("BeingUpdated", true));
   private final BooleanSetting overworldOldChunks = this.register(new BooleanSetting("OverworldOldChunks", true));
   private final BooleanSetting netherOldChunks = this.register(new BooleanSetting("NetherOldChunks", true));
   private final BooleanSetting endOldChunks = this.register(new BooleanSetting("EndOldChunks", true));
   private final BooleanSetting liquidExploit = this.register(new BooleanSetting("LiquidExploit", false));
   private final BooleanSetting blockUpdateExploit = this.register(new BooleanSetting("blockUpdateExploit", false));
   private final BooleanSetting worldLeaveRemove = this.register(new BooleanSetting("WorldLeaveRemove", true));
   private final BooleanSetting removeRenderDist = this.register(new BooleanSetting("RemoveRenderDist", false));
   private final ColorSetting newSetting = this.register(new ColorSetting("New", new Color(255, 0, 0, 95)));
   private final ColorSetting blockExploit = this.register(new ColorSetting("BlockExploit", new Color(0, 0, 255, 75)));
   private final ColorSetting old = this.register(new ColorSetting("Old", new Color(0, 255, 0, 40)));
   private final ColorSetting beingUpdated2 = this.register(new ColorSetting("BeingUpdated", new Color(0, 255, 0, 40)));
   private final ColorSetting oldVersion = this.register(new ColorSetting("OldVersion", new Color(190, 255, 0, 40)));
   public int ixA7DI = 0;
   private int aqoCT7J1E = 0;

   public ChunkESPModule() {
      super("ChunkESP", ClientModule.Category.Exploit);
      this.setLocalizedName("区块显示");
   }

   private void plgiOR8Ag() {
      this.ixA7DI = 0;
      field_92A5772kg = 0;
      M00O3I6 = 0;
      wizBc4 = 0;
      Cz64cLGP3 = 0;
      field_45KL9z = 0;
   }

   private void method1483() {
      this.nH9oiV.clear();
      this.ce4r.clear();
      this.a60Py0b.clear();
      this.field_26AD5.clear();
      this.field_4a33.clear();
   }

   @Override
   public void onDisable() {
      this.ixA7DI = 0;
   }

   @EventHandler
   private void onScreenChange(ScreenChangeEvent var1) {
      if (var1.DMVui1 instanceof DisconnectedScreen) {
         this.plgiOR8Ag();
         if (this.worldLeaveRemove.getValue()) {
            this.method1483();
         }
      }

      if (var1.DMVui1 instanceof DownloadingTerrainScreen) {
         this.plgiOR8Ag();
      }
   }

   @EventHandler
   private void onDisconnect(DisconnectEvent var1) {
      this.plgiOR8Ag();
      if (this.worldLeaveRemove.getValue()) {
         this.method1483();
      }
   }

   @EventHandler
   public void method17(Type014 var1) {
      if (mc.player.getHealth() == 0.0F) {
         this.plgiOR8Ag();
      }

      if (this.detectMode.getValue() == ChunkESPModule.DetectMode.Normal && this.blockUpdateExploit.getValue()) {
         if (this.aqoCT7J1E < 6) {
            this.aqoCT7J1E++;
         }

         if (this.aqoCT7J1E == 5) {
            this.sendMessage("§4BlockExploitMode RECOMMENDED. Required to determine false positives from the Block Exploit from the OldChunks.");
         }
      } else {
         this.aqoCT7J1E = 0;
      }

      if (this.removeRenderDist.getValue()) {
         this.method1485();
      }
   }

   @EventHandler
   private void method1484(Type072 var1) {
      synchronized (this.nH9oiV) {
         for (ChunkPos chunkpos : this.nH9oiV) {
            if (chunkpos != null && mc.getCameraEntity().getBlockPos().isWithinDistance(chunkpos.getStartPos(), this.chunksDistance.getValue() * 16.0)) {
               var1.method1612(
                  new Box(
                     new Vec3d(chunkpos.getStartPos().getX(), chunkpos.getStartPos().getY() + this.renderHeight.getValue(), chunkpos.getStartPos().getZ()),
                     new Vec3d(
                        chunkpos.getStartPos().getX() + 16, chunkpos.getStartPos().getY() + this.renderHeight.getValue(), chunkpos.getStartPos().getZ() + 16
                     )
                  ),
                  this.newSetting.getValue()
               );
            }
         }
      }

      synchronized (this.field_4a33) {
         for (ChunkPos chunkpos1 : this.field_4a33) {
            if (chunkpos1 != null && mc.getCameraEntity().getBlockPos().isWithinDistance(chunkpos1.getStartPos(), this.chunksDistance.getValue() * 16.0)) {
               if (this.detectMode.getValue() == ChunkESPModule.DetectMode.BlockExploitMode && this.blockUpdateExploit.getValue()) {
                  var1.method1612(
                     new Box(
                        new Vec3d(chunkpos1.getStartPos().getX(), chunkpos1.getStartPos().getY() + this.renderHeight.getValue(), chunkpos1.getStartPos().getZ()),
                        new Vec3d(
                           chunkpos1.getStartPos().getX() + 16,
                           chunkpos1.getStartPos().getY() + this.renderHeight.getValue(),
                           chunkpos1.getStartPos().getZ() + 16
                        )
                     ),
                     this.blockExploit.getValue()
                  );
               } else if (this.detectMode.getValue() == ChunkESPModule.DetectMode.Normal && this.blockUpdateExploit.getValue()) {
                  var1.method1612(
                     new Box(
                        new Vec3d(chunkpos1.getStartPos().getX(), chunkpos1.getStartPos().getY() + this.renderHeight.getValue(), chunkpos1.getStartPos().getZ()),
                        new Vec3d(
                           chunkpos1.getStartPos().getX() + 16,
                           chunkpos1.getStartPos().getY() + this.renderHeight.getValue(),
                           chunkpos1.getStartPos().getZ() + 16
                        )
                     ),
                     this.newSetting.getValue()
                  );
               } else if (this.detectMode.getValue() == ChunkESPModule.DetectMode.IgnoreBlockExploit && this.blockUpdateExploit.getValue()) {
                  var1.method1612(
                     new Box(
                        new Vec3d(chunkpos1.getStartPos().getX(), chunkpos1.getStartPos().getY() + this.renderHeight.getValue(), chunkpos1.getStartPos().getZ()),
                        new Vec3d(
                           chunkpos1.getStartPos().getX() + 16,
                           chunkpos1.getStartPos().getY() + this.renderHeight.getValue(),
                           chunkpos1.getStartPos().getZ() + 16
                        )
                     ),
                     this.old.getValue()
                  );
               } else if (this.detectMode.getValue() == ChunkESPModule.DetectMode.BlockExploitMode
                  | this.detectMode.getValue() == ChunkESPModule.DetectMode.Normal
                  | this.detectMode.getValue() == ChunkESPModule.DetectMode.IgnoreBlockExploit) {
                  var1.method1612(
                     new Box(
                        new Vec3d(chunkpos1.getStartPos().getX(), chunkpos1.getStartPos().getY() + this.renderHeight.getValue(), chunkpos1.getStartPos().getZ()),
                        new Vec3d(
                           chunkpos1.getStartPos().getX() + 16,
                           chunkpos1.getStartPos().getY() + this.renderHeight.getValue(),
                           chunkpos1.getStartPos().getZ() + 16
                        )
                     ),
                     this.old.getValue()
                  );
               }
            }
         }
      }

      synchronized (this.ce4r) {
         for (ChunkPos chunkpos2 : this.ce4r) {
            if (chunkpos2 != null && mc.getCameraEntity().getBlockPos().isWithinDistance(chunkpos2.getStartPos(), this.chunksDistance.getValue() * 16.0)) {
               var1.method1612(
                  new Box(
                     new Vec3d(chunkpos2.getStartPos().getX(), chunkpos2.getStartPos().getY() + this.renderHeight.getValue(), chunkpos2.getStartPos().getZ()),
                     new Vec3d(
                        chunkpos2.getStartPos().getX() + 16, chunkpos2.getStartPos().getY() + this.renderHeight.getValue(), chunkpos2.getStartPos().getZ() + 16
                     )
                  ),
                  this.old.getValue()
               );
            }
         }
      }

      synchronized (this.a60Py0b) {
         for (ChunkPos chunkpos3 : this.a60Py0b) {
            if (chunkpos3 != null && mc.getCameraEntity().getBlockPos().isWithinDistance(chunkpos3.getStartPos(), this.chunksDistance.getValue() * 16.0)) {
               var1.method1612(
                  new Box(
                     new Vec3d(chunkpos3.getStartPos().getX(), chunkpos3.getStartPos().getY() + this.renderHeight.getValue(), chunkpos3.getStartPos().getZ()),
                     new Vec3d(
                        chunkpos3.getStartPos().getX() + 16, chunkpos3.getStartPos().getY() + this.renderHeight.getValue(), chunkpos3.getStartPos().getZ() + 16
                     )
                  ),
                  this.beingUpdated2.getValue()
               );
            }
         }
      }

      synchronized (this.field_26AD5) {
         for (ChunkPos chunkpos4 : this.field_26AD5) {
            if (chunkpos4 != null && mc.getCameraEntity().getBlockPos().isWithinDistance(chunkpos4.getStartPos(), this.chunksDistance.getValue() * 16.0)) {
               var1.method1612(
                  new Box(
                     new Vec3d(chunkpos4.getStartPos().getX(), chunkpos4.getStartPos().getY() + this.renderHeight.getValue(), chunkpos4.getStartPos().getZ()),
                     new Vec3d(
                        chunkpos4.getStartPos().getX() + 16, chunkpos4.getStartPos().getY() + this.renderHeight.getValue(), chunkpos4.getStartPos().getZ() + 16
                     )
                  ),
                  this.oldVersion.getValue()
               );
            }
         }
      }
   }

   @EventHandler
   private void onPacketEventReceive(PacketEvent.Receive var1) {
      if (!(var1.getPacket() instanceof AcknowledgeChunksC2SPacket)) {
         if (var1.getPacket() instanceof ChunkDeltaUpdateS2CPacket chunkdeltaupdates2cpacket && this.liquidExploit.getValue()) {
            chunkdeltaupdates2cpacket.visitUpdates(
               (var1x, var2x) -> {
                  ChunkPos chunkpos2 = new ChunkPos(var1x);
                  if (!var2x.getFluidState().isEmpty() && !var2x.getFluidState().isStill()) {
                     for (Direction direction1 : W406Oxp) {
                        try {
                           if (mc.world.getBlockState(var1x.offset(direction1)).getFluidState().isStill()
                              && !this.field_26AD5.contains(chunkpos2)
                              && !this.a60Py0b.contains(chunkpos2)
                              && !this.nH9oiV.contains(chunkpos2)
                              && !this.ce4r.contains(chunkpos2)) {
                              this.field_4a33.remove(chunkpos2);
                              this.nH9oiV.add(chunkpos2);
                              return;
                           }
                        } catch (Exception exception8) {
                           exception8.printStackTrace();
                        }
                     }
                  }
               }
            );
         } else {
            Packet packet;
            if (!((packet = var1.getPacket()) instanceof BlockUpdateS2CPacket)) {
               if (var1.getPacket() instanceof ChunkDataS2CPacket) {
                  ChunkDataS2CPacket chunkdatas2cpacket = (ChunkDataS2CPacket)var1.getPacket();
                  if (mc.world != null) {
                     ChunkPos chunkpos1 = new ChunkPos(chunkdatas2cpacket.getChunkX(), chunkdatas2cpacket.getChunkZ());
                     if (mc.world.getChunkManager().getChunk(chunkdatas2cpacket.getChunkX(), chunkdatas2cpacket.getChunkZ()) == null) {
                        WorldChunk worldchunk = new WorldChunk(mc.world, chunkpos1);

                        try {
                           CompletableFuture completablefuture = CompletableFuture.runAsync(
                              () -> worldchunk.loadFromPacket(
                                 chunkdatas2cpacket.getChunkData().getSectionsDataBuf(),
                                 new NbtCompound(),
                                 chunkdatas2cpacket.getChunkData().getBlockEntities(chunkdatas2cpacket.getChunkX(), chunkdatas2cpacket.getChunkZ())
                              ),
                              y2laR1yM
                           );
                           completablefuture.join();
                        } catch (CompletionException completionexception) {
                           completionexception.printStackTrace();
                        }

                        boolean flag5 = false;
                        boolean flag = false;
                        boolean flag1 = false;
                        boolean flag2 = false;
                        boolean flag3 = false;
                        boolean flag4 = false;
                        ChunkSection[] achunksection = worldchunk.getSectionArray();
                        if (this.overworldOldChunks.getValue() && mc.world.getRegistryKey() == World.OVERWORLD) {
                           for (int i1 = 0; i1 < 17; i1++) {
                              ChunkSection chunksection = achunksection[i1];
                              if (chunksection != null && !chunksection.isEmpty()) {
                                 for (int l = 0; l < 16; l++) {
                                    for (int k = 0; k < 16; k++) {
                                       for (int j = 0; j < 16; j++) {
                                          if (!flag2 && field_4a3UZDk.contains(chunksection.getBlockState(l, k, j).getBlock())) {
                                             flag2 = true;
                                          }

                                          if (!flag3 && J1ps205X5.contains(chunksection.getBlockState(l, k, j).getBlock())) {
                                             flag3 = true;
                                             break;
                                          }
                                       }
                                    }
                                 }
                              }
                           }

                           if (flag2 && !flag3) {
                              flag = true;
                           }
                        }

                        if (this.netherOldChunks.getValue() && mc.world.getRegistryKey() == World.NETHER) {
                           for (int j4 = 0; j4 < 8; j4++) {
                              ChunkSection chunksection2 = achunksection[j4];
                              if (chunksection2 != null && !chunksection2.isEmpty()) {
                                 for (int i4 = 0; i4 < 16; i4++) {
                                    for (int l3 = 0; l3 < 16; l3++) {
                                       for (int k3 = 0; k3 < 16; k3++) {
                                          if (!flag4 && ZyCK3.contains(chunksection2.getBlockState(i4, l3, k3).getBlock())) {
                                             flag4 = true;
                                             break;
                                          }
                                       }
                                    }
                                 }
                              }
                           }

                           if (!flag && !flag4) {
                              flag = true;
                           }
                        }

                        ReadableContainer readablecontainer;
                        if (this.endOldChunks.getValue()
                           && mc.world.getRegistryKey() == World.END
                           && (readablecontainer = worldchunk.getSection(0).getBiomeContainer()) instanceof PalettedContainer) {
                           PalettedContainer palettedcontainer = (PalettedContainer)readablecontainer;
                           Palette palette = palettedcontainer.data.palette();

                           for (int i = 0; i < palette.getSize(); i++) {
                              if (((RegistryEntry)palette.get(i)).getKey().get() == BiomeKeys.THE_END) {
                                 flag = true;
                                 break;
                              }
                           }
                        }

                        if (this.paletteExploit.getValue()) {
                           boolean flag6 = true;
                           boolean flag7 = false;
                           int j1 = 0;
                           int k1 = 0;
                           int l1 = 0;

                           try {
                              for (int j3 = 0; j3 < 8; j3++) {
                                 ChunkSection chunksection1 = achunksection[j3];
                                 if (chunksection1 != null) {
                                    int i2 = 0;
                                    int j5 = 0;
                                    if (!chunksection1.isEmpty()) {
                                       PalettedContainer palettedcontainer1 = chunksection1.getBlockStateContainer();
                                       Palette palette1 = palettedcontainer1.data.palette();
                                       int j2 = palette1.getSize();
                                       if (palette1 instanceof BiMapPalette) {
                                          HashSet hashset = new HashSet();

                                          for (int k2 = 0; k2 < 16; k2++) {
                                             for (int l2 = 0; l2 < 16; l2++) {
                                                for (int i3 = 0; i3 < 16; i3++) {
                                                   hashset.add((BlockState)palettedcontainer1.get(k2, l2, i3));
                                                }
                                             }
                                          }

                                          int i6 = hashset.size();
                                          if (i6 <= 1) {
                                             i6 = j2;
                                          }

                                          if (i6 < j2) {
                                             i2 = 2;
                                             k1++;
                                          }
                                       }

                                       for (int l5 = 0; l5 < j2; l5++) {
                                          BlockState blockstate = (BlockState)palette1.get(l5);
                                          if (l5 == 0 && j1 == 0 && blockstate.getBlock() == Blocks.AIR && mc.world.getRegistryKey() != World.END) {
                                             flag7 = true;
                                          }

                                          if (l5 == 0
                                             && blockstate.getBlock() == Blocks.AIR
                                             && mc.world.getRegistryKey() != World.NETHER
                                             && mc.world.getRegistryKey() != World.END) {
                                             i2++;
                                          }

                                          if (l5 == 1
                                             && (
                                                blockstate.getBlock() == Blocks.WATER
                                                   || blockstate.getBlock() == Blocks.STONE
                                                   || blockstate.getBlock() == Blocks.GRASS_BLOCK
                                                   || blockstate.getBlock() == Blocks.SNOW_BLOCK
                                             )
                                             && mc.world.getRegistryKey() != World.NETHER
                                             && mc.world.getRegistryKey() != World.END) {
                                             i2++;
                                          }

                                          if (l5 == 2
                                             && (
                                                blockstate.getBlock() == Blocks.SNOW_BLOCK
                                                   || blockstate.getBlock() == Blocks.DIRT
                                                   || blockstate.getBlock() == Blocks.POWDER_SNOW
                                             )
                                             && mc.world.getRegistryKey() != World.NETHER
                                             && mc.world.getRegistryKey() != World.END) {
                                             i2++;
                                          }

                                          if (j1 == 4
                                             && blockstate.getBlock() == Blocks.BEDROCK
                                             && mc.world.getRegistryKey() != World.NETHER
                                             && mc.world.getRegistryKey() != World.END
                                             && !flag1
                                             && this.beingUpdated.getValue()) {
                                             flag1 = true;
                                          }

                                          if (blockstate.getBlock() == Blocks.AIR
                                             && (mc.world.getRegistryKey() == World.NETHER || mc.world.getRegistryKey() == World.END)) {
                                             j5++;
                                          }
                                       }

                                       if (j5 >= 2) {
                                          l1++;
                                       }

                                       if (i2 >= 2) {
                                          k1++;
                                       }
                                    }

                                    ReadableContainer readablecontainer1;
                                    if (mc.world.getRegistryKey() == World.END
                                       && (readablecontainer1 = chunksection1.getBiomeContainer()) instanceof PalettedContainer) {
                                       PalettedContainer palettedcontainer2 = (PalettedContainer)readablecontainer1;
                                       Palette palette2 = palettedcontainer2.data.palette();

                                       for (int k5 = 0; k5 < palette2.getSize(); k5++) {
                                          if (k5 == 0 && ((RegistryEntry)palette2.get(k5)).getKey().get() == BiomeKeys.PLAINS) {
                                             flag5 = true;
                                          }

                                          if (!flag5 && k5 == 0 && ((RegistryEntry)palette2.get(k5)).getKey().get() != BiomeKeys.THE_END) {
                                             flag5 = false;
                                          }
                                       }
                                    }

                                    if (!chunksection1.isEmpty()) {
                                       j1++;
                                    }
                                 }
                              }

                              if (j1 > 0) {
                                 if (this.beingUpdated.getValue() && (mc.world.getRegistryKey() == World.NETHER || mc.world.getRegistryKey() == World.END)) {
                                    double d1 = (double)l1 / j1 * 100.0;
                                    if (d1 >= 25.0) {
                                       flag1 = true;
                                    }
                                 } else if (mc.world.getRegistryKey() != World.NETHER
                                    && mc.world.getRegistryKey() != World.END
                                    && (double)k1 / j1 * 100.0 >= 65.0) {
                                    flag5 = true;
                                 }
                              }
                           } catch (Exception exception7) {
                              if (this.beingUpdated.getValue() && (mc.world.getRegistryKey() == World.NETHER || mc.world.getRegistryKey() == World.END)) {
                                 double d0 = (double)l1 / j1 * 100.0;
                                 if (d0 >= 25.0) {
                                    flag1 = true;
                                 }
                              }

                              if (mc.world.getRegistryKey() != World.NETHER && mc.world.getRegistryKey() != World.END && (double)k1 / j1 * 100.0 >= 65.0) {
                                 flag5 = true;
                              }
                           }

                           if (flag7) {
                              flag5 = true;
                           }

                           if (mc.world.getRegistryKey() != World.END) {
                              flag6 = !flag;
                           }

                           if (flag5 && !flag1 && flag6) {
                              try {
                                 if (!this.field_26AD5.contains(chunkpos1)
                                    && !this.a60Py0b.contains(chunkpos1)
                                    && !this.field_4a33.contains(chunkpos1)
                                    && !this.ce4r.contains(chunkpos1)
                                    && !this.nH9oiV.contains(chunkpos1)) {
                                    this.nH9oiV.add(chunkpos1);
                                    return;
                                 }
                              } catch (Exception exception4) {
                                 exception4.printStackTrace();
                              }
                           } else if (!flag5 && !flag1 && flag) {
                              try {
                                 if (!this.field_26AD5.contains(chunkpos1)
                                    && !this.a60Py0b.contains(chunkpos1)
                                    && !this.ce4r.contains(chunkpos1)
                                    && !this.field_4a33.contains(chunkpos1)
                                    && !this.nH9oiV.contains(chunkpos1)) {
                                    this.field_26AD5.add(chunkpos1);
                                    return;
                                 }
                              } catch (Exception exception3) {
                                 exception3.printStackTrace();
                              }
                           } else if (flag1) {
                              try {
                                 if (!this.field_26AD5.contains(chunkpos1)
                                    && !this.a60Py0b.contains(chunkpos1)
                                    && !this.ce4r.contains(chunkpos1)
                                    && !this.field_4a33.contains(chunkpos1)
                                    && !this.nH9oiV.contains(chunkpos1)) {
                                    this.a60Py0b.add(chunkpos1);
                                    return;
                                 }
                              } catch (Exception exception2) {
                                 exception2.printStackTrace();
                              }
                           } else if (!flag5) {
                              try {
                                 if (!this.field_26AD5.contains(chunkpos1)
                                    && !this.a60Py0b.contains(chunkpos1)
                                    && !this.field_4a33.contains(chunkpos1)
                                    && !this.ce4r.contains(chunkpos1)
                                    && !this.nH9oiV.contains(chunkpos1)) {
                                    this.ce4r.add(chunkpos1);
                                    return;
                                 }
                              } catch (Exception exception1) {
                                 exception1.printStackTrace();
                              }
                           }
                        }

                        if (this.liquidExploit.getValue()) {
                           for (int k4 = 0; k4 < 16; k4++) {
                              for (int l4 = mc.world.getBottomY(); l4 < mc.world.getTopY(); l4++) {
                                 for (int i5 = 0; i5 < 16; i5++) {
                                    FluidState fluidstate = worldchunk.getFluidState(k4, l4, i5);

                                    try {
                                       if (!this.field_26AD5.contains(chunkpos1)
                                          && !this.a60Py0b.contains(chunkpos1)
                                          && !this.ce4r.contains(chunkpos1)
                                          && !this.field_4a33.contains(chunkpos1)
                                          && !this.nH9oiV.contains(chunkpos1)
                                          && !fluidstate.isEmpty()
                                          && !fluidstate.isStill()) {
                                          this.ce4r.add(chunkpos1);
                                          return;
                                       }
                                    } catch (Exception exception) {
                                       exception.printStackTrace();
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               BlockUpdateS2CPacket blockupdates2cpacket = (BlockUpdateS2CPacket)packet;
               ChunkPos chunkpos = new ChunkPos(blockupdates2cpacket.getPos());
               if (this.blockUpdateExploit.getValue()) {
                  try {
                     if (!this.field_26AD5.contains(chunkpos)
                        && !this.a60Py0b.contains(chunkpos)
                        && !this.field_4a33.contains(chunkpos)
                        && !this.ce4r.contains(chunkpos)
                        && !this.nH9oiV.contains(chunkpos)) {
                        this.field_4a33.add(chunkpos);
                     }
                  } catch (Exception exception6) {
                     exception6.printStackTrace();
                  }
               }

               if (!blockupdates2cpacket.getState().getFluidState().isEmpty()
                  && !blockupdates2cpacket.getState().getFluidState().isStill()
                  && this.liquidExploit.getValue()) {
                  for (Direction direction : W406Oxp) {
                     try {
                        if (mc.world.getBlockState(blockupdates2cpacket.getPos().offset(direction)).getFluidState().isStill()
                           && !this.field_26AD5.contains(chunkpos)
                           && !this.a60Py0b.contains(chunkpos)
                           && !this.nH9oiV.contains(chunkpos)
                           && !this.ce4r.contains(chunkpos)) {
                           this.field_4a33.remove(chunkpos);
                           this.nH9oiV.add(chunkpos);
                           return;
                        }
                     } catch (Exception exception5) {
                        exception5.printStackTrace();
                     }
                  }
               }
            }
         }
      }
   }

   private void method1485() {
      BlockPos blockpos = mc.getCameraEntity().getBlockPos();
      double d0 = this.chunksDistance.getValue() * 16.0;
      this.method1486(this.nH9oiV, blockpos, d0);
      this.method1486(this.ce4r, blockpos, d0);
      this.method1486(this.a60Py0b, blockpos, d0);
      this.method1486(this.field_26AD5, blockpos, d0);
      this.method1486(this.field_4a33, blockpos, d0);
   }

   private void method1486(Set<ChunkPos> var1, BlockPos var2, double var3) {
      var1.removeIf(var3x -> !var2.isWithinDistance(var3x.getStartPos(), var3));
   }

   static {
      field_4a3UZDk.add(Blocks.COAL_ORE);
      field_4a3UZDk.add(Blocks.DEEPSLATE_COAL_ORE);
      field_4a3UZDk.add(Blocks.COPPER_ORE);
      field_4a3UZDk.add(Blocks.DEEPSLATE_COPPER_ORE);
      field_4a3UZDk.add(Blocks.IRON_ORE);
      field_4a3UZDk.add(Blocks.DEEPSLATE_IRON_ORE);
      field_4a3UZDk.add(Blocks.GOLD_ORE);
      field_4a3UZDk.add(Blocks.DEEPSLATE_GOLD_ORE);
      field_4a3UZDk.add(Blocks.LAPIS_ORE);
      field_4a3UZDk.add(Blocks.DEEPSLATE_LAPIS_ORE);
      field_4a3UZDk.add(Blocks.DIAMOND_ORE);
      field_4a3UZDk.add(Blocks.DEEPSLATE_DIAMOND_ORE);
      field_4a3UZDk.add(Blocks.REDSTONE_ORE);
      field_4a3UZDk.add(Blocks.DEEPSLATE_REDSTONE_ORE);
      field_4a3UZDk.add(Blocks.EMERALD_ORE);
      field_4a3UZDk.add(Blocks.DEEPSLATE_EMERALD_ORE);
      J1ps205X5.add(Blocks.DEEPSLATE);
      J1ps205X5.add(Blocks.AMETHYST_BLOCK);
      J1ps205X5.add(Blocks.BUDDING_AMETHYST);
      J1ps205X5.add(Blocks.AZALEA);
      J1ps205X5.add(Blocks.FLOWERING_AZALEA);
      J1ps205X5.add(Blocks.BIG_DRIPLEAF);
      J1ps205X5.add(Blocks.BIG_DRIPLEAF_STEM);
      J1ps205X5.add(Blocks.SMALL_DRIPLEAF);
      J1ps205X5.add(Blocks.CAVE_VINES);
      J1ps205X5.add(Blocks.CAVE_VINES_PLANT);
      J1ps205X5.add(Blocks.SPORE_BLOSSOM);
      J1ps205X5.add(Blocks.COPPER_ORE);
      J1ps205X5.add(Blocks.DEEPSLATE_COPPER_ORE);
      J1ps205X5.add(Blocks.DEEPSLATE_IRON_ORE);
      J1ps205X5.add(Blocks.DEEPSLATE_COAL_ORE);
      J1ps205X5.add(Blocks.DEEPSLATE_REDSTONE_ORE);
      J1ps205X5.add(Blocks.DEEPSLATE_EMERALD_ORE);
      J1ps205X5.add(Blocks.DEEPSLATE_GOLD_ORE);
      J1ps205X5.add(Blocks.DEEPSLATE_LAPIS_ORE);
      J1ps205X5.add(Blocks.DEEPSLATE_DIAMOND_ORE);
      J1ps205X5.add(Blocks.GLOW_LICHEN);
      J1ps205X5.add(Blocks.RAW_COPPER_BLOCK);
      J1ps205X5.add(Blocks.RAW_IRON_BLOCK);
      J1ps205X5.add(Blocks.DRIPSTONE_BLOCK);
      J1ps205X5.add(Blocks.MOSS_BLOCK);
      J1ps205X5.add(Blocks.MOSS_CARPET);
      J1ps205X5.add(Blocks.POINTED_DRIPSTONE);
      J1ps205X5.add(Blocks.SMOOTH_BASALT);
      J1ps205X5.add(Blocks.TUFF);
      J1ps205X5.add(Blocks.CALCITE);
      J1ps205X5.add(Blocks.HANGING_ROOTS);
      J1ps205X5.add(Blocks.ROOTED_DIRT);
      J1ps205X5.add(Blocks.AZALEA_LEAVES);
      J1ps205X5.add(Blocks.FLOWERING_AZALEA_LEAVES);
      J1ps205X5.add(Blocks.POWDER_SNOW);
      ZyCK3.add(Blocks.ANCIENT_DEBRIS);
      ZyCK3.add(Blocks.BASALT);
      ZyCK3.add(Blocks.BLACKSTONE);
      ZyCK3.add(Blocks.GILDED_BLACKSTONE);
      ZyCK3.add(Blocks.POLISHED_BLACKSTONE_BRICKS);
      ZyCK3.add(Blocks.CRIMSON_STEM);
      ZyCK3.add(Blocks.CRIMSON_NYLIUM);
      ZyCK3.add(Blocks.NETHER_GOLD_ORE);
      ZyCK3.add(Blocks.WARPED_NYLIUM);
      ZyCK3.add(Blocks.WARPED_STEM);
      ZyCK3.add(Blocks.TWISTING_VINES);
      ZyCK3.add(Blocks.WEEPING_VINES);
      ZyCK3.add(Blocks.BONE_BLOCK);
      ZyCK3.add(Blocks.CHAIN);
      ZyCK3.add(Blocks.OBSIDIAN);
      ZyCK3.add(Blocks.CRYING_OBSIDIAN);
      ZyCK3.add(Blocks.SOUL_SOIL);
      ZyCK3.add(Blocks.SOUL_FIRE);
   }

   public enum DetectMode {
      Normal,
      IgnoreBlockExploit,
      BlockExploitMode;
   }
}
