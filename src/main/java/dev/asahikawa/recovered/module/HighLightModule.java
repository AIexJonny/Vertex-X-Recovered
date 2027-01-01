package dev.asahikawa.recovered.module;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import java.awt.Color;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.shape.VoxelShape;
import org.joml.Matrix4f;

public class HighLightModule extends ClientModule {
   public static HighLightModule INSTANCE;
   private final BooleanSetting depth = this.register(new BooleanSetting("Depth", true));
   private final ColorSetting fill = this.register(new ColorSetting("Fill", new Color(255, 0, 0, 50)).method207(true));
   private final ColorSetting box = this.register(new ColorSetting("Box", new Color(255, 0, 0, 100)).method207(true));

   public HighLightModule() {
      super("HighLight", ClientModule.Category.Render);
      INSTANCE = this;
      this.setLocalizedName("方块高亮");
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      if (mc.crosshairTarget.getType() == Type.BLOCK) {
         HitResult hitresult = mc.crosshairTarget;
         if (mc.crosshairTarget instanceof BlockHitResult) {
            BlockHitResult blockhitresult = (BlockHitResult)hitresult;
            if (this.fill.g55D5fC || this.box.g55D5fC) {
               VoxelShape voxelshape = mc.world.getBlockState(blockhitresult.getBlockPos()).getOutlineShape(mc.world, blockhitresult.getBlockPos());
               if (voxelshape == null) {
                  return;
               }

               if (voxelshape.isEmpty()) {
                  return;
               }

               Box boxx = voxelshape.getBoundingBox().offset(blockhitresult.getBlockPos()).expand(0.001);
               boxx = boxx.offset(mc.gameRenderer.getCamera().getPos().negate());
               RenderSystem.enableBlend();
               if (!this.depth.getValue()) {
                  RenderSystem.disableDepthTest();
               } else {
                  RenderSystem.enableDepthTest();
               }

               Matrix4f matrix4f = var1.peek().getPositionMatrix();
               if (this.fill.g55D5fC) {
                  Color color = this.fill.getValue();
                  float f3 = color.getAlpha() / 255.0F;
                  float f2 = color.getRed() / 255.0F;
                  float f1 = color.getGreen() / 255.0F;
                  float f = color.getBlue() / 255.0F;
                  RenderSystem.setShader(GameRenderer::getPositionColorProgram);
                  BufferBuilder bufferbuilder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
                  bufferbuilder.vertex(matrix4f, (float)boxx.minX, (float)boxx.minY, (float)boxx.minZ).color(f2, f1, f, f3);
                  bufferbuilder.vertex(matrix4f, (float)boxx.maxX, (float)boxx.minY, (float)boxx.minZ).color(f2, f1, f, f3);
                  bufferbuilder.vertex(matrix4f, (float)boxx.maxX, (float)boxx.minY, (float)boxx.maxZ).color(f2, f1, f, f3);
                  bufferbuilder.vertex(matrix4f, (float)boxx.minX, (float)boxx.minY, (float)boxx.maxZ).color(f2, f1, f, f3);
                  bufferbuilder.vertex(matrix4f, (float)boxx.minX, (float)boxx.maxY, (float)boxx.minZ).color(f2, f1, f, f3);
                  bufferbuilder.vertex(matrix4f, (float)boxx.minX, (float)boxx.maxY, (float)boxx.maxZ).color(f2, f1, f, f3);
                  bufferbuilder.vertex(matrix4f, (float)boxx.maxX, (float)boxx.maxY, (float)boxx.maxZ).color(f2, f1, f, f3);
                  bufferbuilder.vertex(matrix4f, (float)boxx.maxX, (float)boxx.maxY, (float)boxx.minZ).color(f2, f1, f, f3);
                  bufferbuilder.vertex(matrix4f, (float)boxx.minX, (float)boxx.minY, (float)boxx.minZ).color(f2, f1, f, f3);
                  bufferbuilder.vertex(matrix4f, (float)boxx.minX, (float)boxx.maxY, (float)boxx.minZ).color(f2, f1, f, f3);
                  bufferbuilder.vertex(matrix4f, (float)boxx.maxX, (float)boxx.maxY, (float)boxx.minZ).color(f2, f1, f, f3);
                  bufferbuilder.vertex(matrix4f, (float)boxx.maxX, (float)boxx.minY, (float)boxx.minZ).color(f2, f1, f, f3);
                  bufferbuilder.vertex(matrix4f, (float)boxx.maxX, (float)boxx.minY, (float)boxx.minZ).color(f2, f1, f, f3);
                  bufferbuilder.vertex(matrix4f, (float)boxx.maxX, (float)boxx.maxY, (float)boxx.minZ).color(f2, f1, f, f3);
                  bufferbuilder.vertex(matrix4f, (float)boxx.maxX, (float)boxx.maxY, (float)boxx.maxZ).color(f2, f1, f, f3);
                  bufferbuilder.vertex(matrix4f, (float)boxx.maxX, (float)boxx.minY, (float)boxx.maxZ).color(f2, f1, f, f3);
                  bufferbuilder.vertex(matrix4f, (float)boxx.minX, (float)boxx.minY, (float)boxx.maxZ).color(f2, f1, f, f3);
                  bufferbuilder.vertex(matrix4f, (float)boxx.maxX, (float)boxx.minY, (float)boxx.maxZ).color(f2, f1, f, f3);
                  bufferbuilder.vertex(matrix4f, (float)boxx.maxX, (float)boxx.maxY, (float)boxx.maxZ).color(f2, f1, f, f3);
                  bufferbuilder.vertex(matrix4f, (float)boxx.minX, (float)boxx.maxY, (float)boxx.maxZ).color(f2, f1, f, f3);
                  bufferbuilder.vertex(matrix4f, (float)boxx.minX, (float)boxx.minY, (float)boxx.minZ).color(f2, f1, f, f3);
                  bufferbuilder.vertex(matrix4f, (float)boxx.minX, (float)boxx.minY, (float)boxx.maxZ).color(f2, f1, f, f3);
                  bufferbuilder.vertex(matrix4f, (float)boxx.minX, (float)boxx.maxY, (float)boxx.maxZ).color(f2, f1, f, f3);
                  bufferbuilder.vertex(matrix4f, (float)boxx.minX, (float)boxx.maxY, (float)boxx.minZ).color(f2, f1, f, f3);
                  BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
               }

               if (this.depth.getValue()) {
                  RenderSystem.disableDepthTest();
               }

               if (this.box.g55D5fC) {
                  Color color1 = this.box.getValue();
                  float f7 = color1.getAlpha() / 255.0F;
                  float f6 = color1.getRed() / 255.0F;
                  float f5 = color1.getGreen() / 255.0F;
                  float f4 = color1.getBlue() / 255.0F;
                  RenderSystem.setShader(GameRenderer::getPositionColorProgram);
                  BufferBuilder bufferbuilder1 = Tessellator.getInstance().begin(DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
                  bufferbuilder1.vertex(matrix4f, (float)boxx.minX, (float)boxx.minY, (float)boxx.minZ).color(f6, f5, f4, f7);
                  bufferbuilder1.vertex(matrix4f, (float)boxx.maxX, (float)boxx.minY, (float)boxx.minZ).color(f6, f5, f4, f7);
                  bufferbuilder1.vertex(matrix4f, (float)boxx.maxX, (float)boxx.minY, (float)boxx.minZ).color(f6, f5, f4, f7);
                  bufferbuilder1.vertex(matrix4f, (float)boxx.maxX, (float)boxx.minY, (float)boxx.maxZ).color(f6, f5, f4, f7);
                  bufferbuilder1.vertex(matrix4f, (float)boxx.maxX, (float)boxx.minY, (float)boxx.maxZ).color(f6, f5, f4, f7);
                  bufferbuilder1.vertex(matrix4f, (float)boxx.minX, (float)boxx.minY, (float)boxx.maxZ).color(f6, f5, f4, f7);
                  bufferbuilder1.vertex(matrix4f, (float)boxx.minX, (float)boxx.minY, (float)boxx.maxZ).color(f6, f5, f4, f7);
                  bufferbuilder1.vertex(matrix4f, (float)boxx.minX, (float)boxx.minY, (float)boxx.minZ).color(f6, f5, f4, f7);
                  bufferbuilder1.vertex(matrix4f, (float)boxx.minX, (float)boxx.minY, (float)boxx.minZ).color(f6, f5, f4, f7);
                  bufferbuilder1.vertex(matrix4f, (float)boxx.minX, (float)boxx.maxY, (float)boxx.minZ).color(f6, f5, f4, f7);
                  bufferbuilder1.vertex(matrix4f, (float)boxx.maxX, (float)boxx.minY, (float)boxx.minZ).color(f6, f5, f4, f7);
                  bufferbuilder1.vertex(matrix4f, (float)boxx.maxX, (float)boxx.maxY, (float)boxx.minZ).color(f6, f5, f4, f7);
                  bufferbuilder1.vertex(matrix4f, (float)boxx.maxX, (float)boxx.minY, (float)boxx.maxZ).color(f6, f5, f4, f7);
                  bufferbuilder1.vertex(matrix4f, (float)boxx.maxX, (float)boxx.maxY, (float)boxx.maxZ).color(f6, f5, f4, f7);
                  bufferbuilder1.vertex(matrix4f, (float)boxx.minX, (float)boxx.minY, (float)boxx.maxZ).color(f6, f5, f4, f7);
                  bufferbuilder1.vertex(matrix4f, (float)boxx.minX, (float)boxx.maxY, (float)boxx.maxZ).color(f6, f5, f4, f7);
                  bufferbuilder1.vertex(matrix4f, (float)boxx.minX, (float)boxx.maxY, (float)boxx.minZ).color(f6, f5, f4, f7);
                  bufferbuilder1.vertex(matrix4f, (float)boxx.maxX, (float)boxx.maxY, (float)boxx.minZ).color(f6, f5, f4, f7);
                  bufferbuilder1.vertex(matrix4f, (float)boxx.maxX, (float)boxx.maxY, (float)boxx.minZ).color(f6, f5, f4, f7);
                  bufferbuilder1.vertex(matrix4f, (float)boxx.maxX, (float)boxx.maxY, (float)boxx.maxZ).color(f6, f5, f4, f7);
                  bufferbuilder1.vertex(matrix4f, (float)boxx.maxX, (float)boxx.maxY, (float)boxx.maxZ).color(f6, f5, f4, f7);
                  bufferbuilder1.vertex(matrix4f, (float)boxx.minX, (float)boxx.maxY, (float)boxx.maxZ).color(f6, f5, f4, f7);
                  bufferbuilder1.vertex(matrix4f, (float)boxx.minX, (float)boxx.maxY, (float)boxx.maxZ).color(f6, f5, f4, f7);
                  bufferbuilder1.vertex(matrix4f, (float)boxx.minX, (float)boxx.maxY, (float)boxx.minZ).color(f6, f5, f4, f7);
                  BufferRenderer.drawWithGlobalProgram(bufferbuilder1.end());
               }

               RenderSystem.enableDepthTest();
               RenderSystem.disableBlend();
            }
         }
      }
   }
}
