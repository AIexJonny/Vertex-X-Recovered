package dev.asahikawa.recovered.other;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.recovered.ClientAccess;
import java.awt.Color;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexFormat.DrawMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;

public class Type077 implements ClientAccess {
   private static float t550;
   private static float D2oB;

   public static void method1638(MatrixStack var0, Entity var1, Color var2) {
      double d0 = t550 + (D2oB - t550) * mc.getRenderTickCounter().getTickDelta(true);
      double d1 = method1640(d0 - 0.45F);
      double d2 = method1640(d0);
      double d3 = var1.prevX
         + (var1.getX() - var1.prevX) * mc.getRenderTickCounter().getTickDelta(true)
         - mc.getEntityRenderDispatcher().camera.getPos().getX();
      double d4 = var1.prevY
         + (var1.getY() - var1.prevY) * mc.getRenderTickCounter().getTickDelta(true)
         - mc.getEntityRenderDispatcher().camera.getPos().getY()
         + d1 * var1.getHeight();
      double d5 = var1.prevZ
         + (var1.getZ() - var1.prevZ) * mc.getRenderTickCounter().getTickDelta(true)
         - mc.getEntityRenderDispatcher().camera.getPos().getZ();
      double d6 = var1.prevY
         + (var1.getY() - var1.prevY) * mc.getRenderTickCounter().getTickDelta(true)
         - mc.getEntityRenderDispatcher().camera.getPos().getY()
         + d2 * var1.getHeight();
      var0.push();
      RenderSystem.enableBlend();
      RenderSystem.disableCull();
      RenderSystem.disableDepthTest();
      Tessellator tessellator = Tessellator.getInstance();
      BufferBuilder bufferbuilder = tessellator.begin(DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);
      RenderSystem.setShader(GameRenderer::getPositionColorProgram);

      for (int i = 0; i <= 30; i++) {
         float f = (float)(
            d3
               + Math.cos(i * 6.28 / 30.0)
                  * (var1.getBoundingBox().maxX - var1.getBoundingBox().minX + (var1.getBoundingBox().maxZ - var1.getBoundingBox().minZ))
                  * 0.5
         );
         float f1 = (float)(
            d5
               + Math.sin(i * 6.28 / 30.0)
                  * (var1.getBoundingBox().maxX - var1.getBoundingBox().minX + (var1.getBoundingBox().maxZ - var1.getBoundingBox().minZ))
                  * 0.5
         );
         bufferbuilder.vertex(var0.peek().getPositionMatrix(), f, (float)d6, f1).color(var2.getRGB());
         bufferbuilder.vertex(var0.peek().getPositionMatrix(), f, (float)d4, f1).color(ColorUtil.method519(var2, 0).getRGB());
      }

      BufferRenderer.drawWithGlobalProgram(bufferbuilder.end());
      RenderSystem.enableCull();
      RenderSystem.disableBlend();
      RenderSystem.enableDepthTest();
      var0.pop();
   }

   public static void method1639() {
      t550 = D2oB;
      D2oB += 0.15F;
   }

   private static double method1640(double var0) {
      return Math.abs(1.0 + Math.sin(var0)) / 2.0;
   }
}
