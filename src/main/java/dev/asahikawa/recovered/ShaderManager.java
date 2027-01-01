package dev.asahikawa.recovered;

import com.mojang.blaze3d.platform.GlStateManager.DstFactor;
import com.mojang.blaze3d.platform.GlStateManager.SrcFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.asahikawa.recovered.module.ShaderModule;
import dev.asahikawa.recovered.other.Interface044;
import java.awt.Color;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.ladysnake.satin.api.managed.ManagedShaderEffect;
import org.ladysnake.satin.api.managed.ShaderEffectManager;

public class ShaderManager implements ClientAccess {
   static final Stopwatch SKF4TO = new Stopwatch();
   private static final List<ShaderManager.RenderTask> field_3yje3 = new ArrayList<>();
   private final EnumMap<ShaderManager.Shader, ManagedShaderEffect> J38v4W9 = new EnumMap<>(ShaderManager.Shader.class);
   private final EnumMap<ShaderManager.Shader, ManagedShaderEffect> KD20hbUVJ = new EnumMap<>(ShaderManager.Shader.class);
   private ManagedShaderEffect field_6MzEj0;
   public float field_0u51 = 0.0F;

   public void method1066(Runnable var1, ShaderManager.Shader var2) {
      field_3yje3.add(new ShaderManager.RenderTask(var1, var2, null));
   }

   public void method1067(Runnable var1, ShaderManager.Shader var2, Color var3) {
      field_3yje3.add(new ShaderManager.RenderTask(var1, var2, var3));
   }

   public void method1068() {
      try {
         field_3yje3.forEach(var1 -> this.method1071(var1.task(), var1.shader(), var1.color()));
      } finally {
         field_3yje3.clear();
      }
   }

   public void method1069() {
      field_3yje3.clear();
   }

   public void method1070(Runnable var1, ShaderManager.Shader var2) {
      this.method1071(var1, var2, null);
   }

   public void method1071(Runnable var1, ShaderManager.Shader var2, Color var3) {
      RenderSystem.assertOnRenderThreadOrInit();
      if (!this.method1102()) {
         Framebuffer framebuffer = mc.getFramebuffer();
         ManagedShaderEffect managedshadereffect = this.method1073(var2);
         PostEffectProcessor posteffectprocessor = managedshadereffect.getShaderEffect();
         if (posteffectprocessor != null) {
            Framebuffer framebuffer1 = posteffectprocessor.getSecondaryTarget("bufIn");
            Framebuffer framebuffer2 = posteffectprocessor.getSecondaryTarget("bufOut");
            if (framebuffer1 != null && framebuffer2 != null) {
               try {
                  framebuffer1.clear(false);
                  framebuffer1.beginWrite(true);
                  var1.run();
                  framebuffer1.endWrite();
                  framebuffer.beginWrite(true);
                  this.method1077(var2, managedshadereffect, var3);
                  RenderSystem.enableBlend();
                  RenderSystem.blendFuncSeparate(SrcFactor.SRC_ALPHA, DstFactor.ONE_MINUS_SRC_ALPHA, SrcFactor.ZERO, DstFactor.ONE);
                  RenderSystem.backupProjectionMatrix();

                  try {
                     framebuffer2.draw(framebuffer.textureWidth, framebuffer.textureHeight, false);
                  } finally {
                     RenderSystem.restoreProjectionMatrix();
                  }
               } finally {
                  framebuffer.beginWrite(true);
                  RenderSystem.disableBlend();
                  RenderSystem.defaultBlendFunc();
                  RenderSystem.enableDepthTest();
                  RenderSystem.depthMask(true);
               }
            }
         }
      }
   }

   public boolean method1072(ShaderManager.Shader var1) {
      if (this.method1102()) {
         return false;
      }

      Framebuffer framebuffer = mc.worldRenderer.getEntityOutlinesFramebuffer();
      ManagedShaderEffect managedshadereffect = this.method1074(var1);
      if (framebuffer != null && managedshadereffect != null) {
         PostEffectProcessor posteffectprocessor = managedshadereffect.getShaderEffect();
         if (posteffectprocessor == null) {
            return false;
         }

         Interface044 interface044 = (Interface044)posteffectprocessor;
         interface044.frogClient$addHook("bufIn", framebuffer);
         interface044.frogClient$addHook("bufOut", framebuffer);
         this.method1076(var1, managedshadereffect);
         return true;
      } else {
         return false;
      }
   }

   public ManagedShaderEffect method1073(@NotNull ShaderManager.Shader var1) {
      return this.J38v4W9.computeIfAbsent(var1, ShaderManager::method1075);
   }

   public ManagedShaderEffect method1074(@NotNull ShaderManager.Shader var1) {
      return this.KD20hbUVJ.computeIfAbsent(var1, ShaderManager::method1075);
   }

   private static ManagedShaderEffect method1075(ShaderManager.Shader var0) {
      String s = var0.field_2stQ;
      Identifier identifier = Identifier.of("shaders/post/" + s + ".json");
      return ShaderEffectManager.getInstance().manage(identifier, var1x -> {
         if (var0 == ShaderManager.Shader.Hachimi && ShaderModule.INSTANCE != null) {
            ShaderModule.INSTANCE.VJql();
         }
      });
   }

   public void method1076(ShaderManager.Shader var1, ManagedShaderEffect var2) {
      this.method1077(var1, var2, null);
   }

   public void method1077(ShaderManager.Shader var1, ManagedShaderEffect var2, Color var3) {
      ShaderModule shadermodule = ShaderModule.INSTANCE;
      float f = (float)SKF4TO.elapsedMillis() / 1000.0F;
      if (var1 == ShaderManager.Shader.Hachimi) {
         this.method1088(var2, shadermodule, f);
      } else {
         this.field_0u51 = f * 0.8F * shadermodule.speed.getFloat();
         float f1 = shadermodule.overlayAlpha.getFloat();
         Color color3;
         if (var3 != null) {
            color3 = var3;
         } else {
            color3 = shadermodule.fill.getValue();
         }

         Color color = color3;
         float f2 = Math.max(0.5F, shadermodule.lineWidth.getFloat() * 2.0F);
         float f3 = mc.getWindow().getScaledWidth();
         float f4 = mc.getWindow().getScaledHeight();
         if (var1 == ShaderManager.Shader.Rainbow) {
            float f8 = f4;
            float f7 = f3;
            float f6 = f2;
            float f5 = f1;
            ManagedShaderEffect managedshadereffect = var2;
            this.method1080(
               managedshadereffect,
               (long)Float.floatToRawIntBits(f5) << 32 | Float.floatToRawIntBits(f6) & 4294967295L,
               (long)Float.floatToRawIntBits(f7) << 32 | Float.floatToRawIntBits(f8) & 4294967295L
            );
         } else if (var1 == ShaderManager.Shader.Gradient) {
            float f12 = f4;
            float f11 = f3;
            float f10 = f2;
            float f9 = f1;
            ShaderModule shadermodule1 = shadermodule;
            ManagedShaderEffect managedshadereffect1 = var2;
            this.method1081(
               managedshadereffect1,
               shadermodule1,
               (long)Float.floatToRawIntBits(f9) << 32 | Float.floatToRawIntBits(f10) & 4294967295L,
               (long)Float.floatToRawIntBits(f11) << 32 | Float.floatToRawIntBits(f12) & 4294967295L
            );
         } else if (var1 == ShaderManager.Shader.Smoke) {
            float f16 = f4;
            float f15 = f3;
            float f14 = f2;
            float f13 = f1;
            ShaderModule shadermodule2 = shadermodule;
            ManagedShaderEffect managedshadereffect2 = var2;
            this.method1083(
               managedshadereffect2,
               shadermodule2,
               (long)Float.floatToRawIntBits(f13) << 32 | Float.floatToRawIntBits(f14) & 4294967295L,
               (long)Float.floatToRawIntBits(f15) << 32 | Float.floatToRawIntBits(f16) & 4294967295L
            );
         } else if (var1 == ShaderManager.Shader.Solid) {
            float f20 = f4;
            float f19 = f3;
            float f18 = f2;
            float f17 = f1;
            Color color1 = color;
            ManagedShaderEffect managedshadereffect3 = var2;
            this.method1085(
               managedshadereffect3,
               color1,
               (long)Float.floatToRawIntBits(f17) << 32 | Float.floatToRawIntBits(f18) & 4294967295L,
               (long)Float.floatToRawIntBits(f19) << 32 | Float.floatToRawIntBits(f20) & 4294967295L
            );
         } else if (var1 == ShaderManager.Shader.Flow) {
            float f24 = f4;
            float f23 = f3;
            float f22 = f2;
            float f21 = f1;
            ManagedShaderEffect managedshadereffect4 = var2;
            this.method1086(
               managedshadereffect4,
               (long)Float.floatToRawIntBits(f21) << 32 | Float.floatToRawIntBits(f22) & 4294967295L,
               (long)Float.floatToRawIntBits(f23) << 32 | Float.floatToRawIntBits(f24) & 4294967295L
            );
         } else if (var1 == ShaderManager.Shader.Snow) {
            float f28 = f4;
            float f27 = f3;
            float f26 = f2;
            float f25 = f1;
            Color color2 = color;
            ManagedShaderEffect managedshadereffect5 = var2;
            this.method1087(
               managedshadereffect5,
               color2,
               (long)Float.floatToRawIntBits(f25) << 32 | Float.floatToRawIntBits(f26) & 4294967295L,
               (long)Float.floatToRawIntBits(f27) << 32 | Float.floatToRawIntBits(f28) & 4294967295L
            );
         }
      }
   }

   private static void method1078(ManagedShaderEffect var0, String var1, Color var2) {
      var0.setUniformValue(var1, var2.getRed() / 255.0F, var2.getGreen() / 255.0F, var2.getBlue() / 255.0F);
   }

   private static void method1079(ManagedShaderEffect var0, String var1, Color var2, float var3) {
      var0.setUniformValue(var1, var2.getRed() / 255.0F, var2.getGreen() / 255.0F, var2.getBlue() / 255.0F, var3);
   }

   private void method1080(ManagedShaderEffect var1, long var2, long var4) {
      float f2 = Float.intBitsToFloat((int)(var2 >> 32));
      float var3 = Float.intBitsToFloat((int)var2);
      float f = f2;
      f2 = Float.intBitsToFloat((int)(var4 >> 32));
      float var5 = Float.intBitsToFloat((int)var4);
      float f1 = f2;
      var1.setUniformValue("alpha2", f);
      var1.setUniformValue("radius", var3);
      var1.setUniformValue("quality", 1.0F);
      var1.setUniformValue("divider", 150.0F);
      var1.setUniformValue("maxSample", 10.0F);
      var1.setUniformValue("resolution", f1, var5);
      var1.setUniformValue("time", this.field_0u51);
      var1.render(mc.getRenderTickCounter().getTickDelta(true));
   }

   private void method1081(ManagedShaderEffect var1, ShaderModule var2, long var3, long var5) {
      float f2 = Float.intBitsToFloat((int)(var3 >> 32));
      float var4 = Float.intBitsToFloat((int)var3);
      float f = f2;
      f2 = Float.intBitsToFloat((int)(var5 >> 32));
      float var6 = Float.intBitsToFloat((int)var5);
      float f1 = f2;
      this.method1082(var1, var2);
      var1.setUniformValue("alpha2", f);
      var1.setUniformValue("step", var2.step.getFloat() * 300.0F);
      var1.setUniformValue("radius", var4);
      var1.setUniformValue("quality", 1.0F);
      var1.setUniformValue("divider", 150.0F);
      var1.setUniformValue("maxSample", 10.0F);
      var1.setUniformValue("resolution", f1, var6);
      var1.setUniformValue("time", this.field_0u51 * 300.0F);
      var1.render(mc.getRenderTickCounter().getTickDelta(true));
   }

   private void method1082(ManagedShaderEffect var1, ShaderModule var2) {
      method1078(var1, "rgb", var2.method1391());
      method1078(var1, "rgb1", var2.method1392());
      method1078(var1, "rgb2", var2.method1393());
      method1078(var1, "rgb3", var2.method1394());
   }

   private void method1083(ManagedShaderEffect var1, ShaderModule var2, long var3, long var5) {
      float f2 = Float.intBitsToFloat((int)(var3 >> 32));
      float var4 = Float.intBitsToFloat((int)var3);
      float f = f2;
      f2 = Float.intBitsToFloat((int)(var5 >> 32));
      float var6 = Float.intBitsToFloat((int)var5);
      float f1 = f2;
      var1.setUniformValue("alpha1", f);
      var1.setUniformValue("radius", var4);
      var1.setUniformValue("quality", 1.0F);
      var1.setUniformValue("divider", 150.0F);
      var1.setUniformValue("maxSample", 10.0F);
      this.method1084(var1, var2, f);
      var1.setUniformValue("oct", 10);
      var1.setUniformValue("resolution", f1, var6);
      var1.setUniformValue("time", this.field_0u51);
      var1.render(mc.getRenderTickCounter().getTickDelta(true));
   }

   private void method1084(ManagedShaderEffect var1, ShaderModule var2, float var3) {
      method1079(var1, "first", var2.method1391(), var3);
      method1078(var1, "second", var2.method1392());
      method1078(var1, "third", var2.method1393());
   }

   private void method1085(ManagedShaderEffect var1, Color var2, long var3, long var5) {
      float f2 = Float.intBitsToFloat((int)(var3 >> 32));
      float var4 = Float.intBitsToFloat((int)var3);
      float f = f2;
      f2 = Float.intBitsToFloat((int)(var5 >> 32));
      float var6 = Float.intBitsToFloat((int)var5);
      float f1 = f2;
      var1.setUniformValue("mixFactor", f);
      var1.setUniformValue("minAlpha", f);
      var1.setUniformValue("radius", var4);
      var1.setUniformValue("quality", 1.0F);
      var1.setUniformValue("divider", 150.0F);
      var1.setUniformValue("maxSample", 10.0F);
      method1078(var1, "color", var2);
      var1.setUniformValue("resolution", f1, var6);
      var1.render(mc.getRenderTickCounter().getTickDelta(true));
   }

   private void method1086(ManagedShaderEffect var1, long var2, long var4) {
      float f2 = Float.intBitsToFloat((int)(var2 >> 32));
      float var3 = Float.intBitsToFloat((int)var2);
      float f = f2;
      f2 = Float.intBitsToFloat((int)(var4 >> 32));
      float var5 = Float.intBitsToFloat((int)var4);
      float f1 = f2;
      var1.setUniformValue("mixFactor", f);
      var1.setUniformValue("radius", var3);
      var1.setUniformValue("quality", 1.0F);
      var1.setUniformValue("divider", 150.0F);
      var1.setUniformValue("maxSample", 10.0F);
      var1.setUniformValue("resolution", f1, var5);
      var1.setUniformValue("time", this.field_0u51);
      var1.render(mc.getRenderTickCounter().getTickDelta(true));
   }

   private void method1087(ManagedShaderEffect var1, Color var2, long var3, long var5) {
      float f2 = Float.intBitsToFloat((int)(var3 >> 32));
      float var4 = Float.intBitsToFloat((int)var3);
      float f = f2;
      f2 = Float.intBitsToFloat((int)(var5 >> 32));
      float var6 = Float.intBitsToFloat((int)var5);
      float f1 = f2;
      method1079(var1, "color", var2, f);
      var1.setUniformValue("radius", var4);
      var1.setUniformValue("quality", 1.0F);
      var1.setUniformValue("divider", 150.0F);
      var1.setUniformValue("maxSample", 10.0F);
      var1.setUniformValue("resolution", f1, var6);
      var1.setUniformValue("time", this.field_0u51);
      var1.render(mc.getRenderTickCounter().getTickDelta(true));
   }

   private void method1088(ManagedShaderEffect var1, ShaderModule var2, float var3) {
      boolean flag1;
      if (var1 == this.J38v4W9.get(ShaderManager.Shader.Hachimi)) {
         flag1 = true;
      } else {
         flag1 = false;
      }

      boolean flag = flag1;
      float f9;
      if (flag && !var2.method1399()) {
         f9 = 0.0F;
      } else {
         f9 = var2.method1396();
      }

      float f = f9;
      float f10;
      if (flag && !var2.method1400()) {
         f10 = 0.0F;
      } else {
         f10 = var2.method1396();
      }

      float f1 = f10;
      float f2 = var2.lineWidth.getFloat();
      float f3 = var2.glow.getFloat();
      float f11;
      if (f3 == 0.0F) {
         f11 = 0.0F;
      } else {
         f11 = 2.0F + 3.0F * f3;
      }

      float f4 = f11;
      if (var2.method1397() && f2 > 2.0F) {
         f4 *= 0.4F;
      }

      int k;
      if (f1 == 0.0F) {
         k = 0;
      } else {
         k = (int)Math.ceil(f2 + f4);
      }

      int i = k;
      int j = i;
      float f6 = f3;
      float f5 = f2;
      ShaderModule shadermodule = var2;
      ManagedShaderEffect managedshadereffect = var1;
      this.method1089(managedshadereffect, shadermodule, (long)Float.floatToRawIntBits(f5) << 32 | Float.floatToRawIntBits(f6) & 4294967295L, j);
      this.method1090(var1, var2, var3);
      this.method1091(var1, var2);
      float f8 = f1;
      float f7 = f;
      ShaderModule shadermodule1 = var2;
      ManagedShaderEffect managedshadereffect1 = var1;
      this.method1092(managedshadereffect1, shadermodule1, (long)Float.floatToRawIntBits(f7) << 32 | Float.floatToRawIntBits(f8) & 4294967295L);
      this.method1093(var1, var2, f);
      var1.render(mc.getRenderTickCounter().getTickDelta(true));
   }

   private void method1089(ManagedShaderEffect var1, ShaderModule var2, long var3, int var5) {
      float f1 = Float.intBitsToFloat((int)(var3 >> 32));
      float var4 = Float.intBitsToFloat((int)var3);
      float f = f1;
      var1.setUniformValue("extent", var5);
      var1.setUniformValue("radius", f);
      var1.setUniformValue("glow", var4);
      var1.setUniformValue("mode", var2.method1390());
   }

   private void method1090(ManagedShaderEffect var1, ShaderModule var2, float var3) {
      var1.setUniformValue("time", var3 * var2.speed.getFloat());
      var1.setUniformValue("rainbowTime", var3 * var2.V8sxcw(), var3 * var2.jzlPi0());
      var1.setUniformValue("strength", var2.A3b5mhqG(), var2.method1395());
      var1.setUniformValue("factor", var2.step.getFloat());
   }

   private void method1091(ManagedShaderEffect var1, ShaderModule var2) {
      var1.setUniformValue("quality", var2.wiNR());
      var1.setUniformValue("pattern", var2.method1398());
      var1.setUniformValue("spacing", var2.Asxg1116());
      var1.setUniformValue("patternAlpha", var2.method1401());
   }

   private void method1092(ManagedShaderEffect var1, ShaderModule var2, long var3) {
      float f1 = Float.intBitsToFloat((int)(var3 >> 32));
      float var4 = Float.intBitsToFloat((int)var3);
      float f = f1;
      method1094(var1, "color", var2.method1391(), f);
      method1094(var1, "color2", var2.method1392(), f);
      method1094(var1, "outlineColor", var2.method1393(), var4);
      method1094(var1, "outlineColor2", var2.method1394(), var4);
   }

   private void method1093(ManagedShaderEffect var1, ShaderModule var2, float var3) {
      int j;
      if (var3 > 0.0F) {
         j = var2.LAxlce6();
      } else {
         j = 0;
      }

      int i = j;
      ManagedShaderEffect managedshadereffect2;
      String s2;
      byte b0;
      if (i != 0) {
         String s = "useImage";
         ManagedShaderEffect managedshadereffect = var1;
         b0 = 1;
         s2 = s;
         managedshadereffect2 = managedshadereffect;
      } else {
         String s1 = "useImage";
         ManagedShaderEffect managedshadereffect1 = var1;
         b0 = 0;
         s2 = s1;
         managedshadereffect2 = managedshadereffect1;
      }

      managedshadereffect2.setUniformValue(s2, b0);
      var1.setSamplerUniform("imageTexture", i);
   }

   private static void method1094(ManagedShaderEffect var0, String var1, Color var2, float var3) {
      var0.setUniformValue(var1, var2.getRed() / 255.0F, var2.getGreen() / 255.0F, var2.getBlue() / 255.0F, var3 * var2.getAlpha() / 255.0F);
   }

   public boolean method1095() {
      if (mc != null && mc.getFramebuffer() != null) {
         if (this.field_6MzEj0 == null) {
            this.field_6MzEj0 = ShaderEffectManager.getInstance().manage(Identifier.of("shaders/post/skybox.json"));
         }

         return false;
      } else {
         return true;
      }
   }

   public void method1096(
      Color var1,
      Color var2,
      float var3,
      float var4,
      float var5,
      int var6,
      float var7,
      float var8,
      Vec3d var9,
      Vec3d var10,
      Vec3d var11,
      float var12,
      float var13
   ) {
      if (!this.method1095()) {
         RenderSystem.assertOnRenderThreadOrInit();
         ManagedShaderEffect managedshadereffect = this.field_6MzEj0;
         if (managedshadereffect != null && managedshadereffect.getShaderEffect() != null) {
            Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
            PostEffectProcessor posteffectprocessor = managedshadereffect.getShaderEffect();
            this.method1097(posteffectprocessor, framebuffer);
            Framebuffer framebuffer1 = managedshadereffect.getShaderEffect().getSecondaryTarget("bufOut");
            if (framebuffer1 != null) {
               float f = (float)SKF4TO.elapsedMillis() / 5.0F * var4 * 0.004F;
               float f2 = var13;
               float f1 = var12;
               Vec3d vec3d2 = var11;
               Vec3d vec3d1 = var10;
               Vec3d vec3d = var9;
               ManagedShaderEffect managedshadereffect1 = managedshadereffect;
               this.method1098(managedshadereffect1, vec3d, vec3d1, vec3d2, (long)Float.floatToRawIntBits(f1) << 32 | Float.floatToRawIntBits(f2) & 4294967295L);
               this.method1099(managedshadereffect, var1, var2, var5);
               float f6 = f;
               float f5 = var8;
               float f4 = var7;
               int i = var6;
               float f3 = var3;
               ManagedShaderEffect managedshadereffect2 = managedshadereffect;
               this.method1100(managedshadereffect2, f3, i, (long)Float.floatToRawIntBits(f4) << 32 | Float.floatToRawIntBits(f5) & 4294967295L, f6);

               try {
                  managedshadereffect.render(mc.getRenderTickCounter().getTickDelta(true));
               } catch (Exception exception) {
               }

               this.method1101(framebuffer, framebuffer1);
            }
         }
      }
   }

   private void method1097(PostEffectProcessor var1, Framebuffer var2) {
      if (var1 != null) {
         try {
            ((Interface044)var1).frogClient$addHook("bufIn", var2);
         } catch (Exception exception) {
         }
      }
   }

   private void method1098(ManagedShaderEffect var1, Vec3d var2, Vec3d var3, Vec3d var4, long var5) {
      float f1 = Float.intBitsToFloat((int)(var5 >> 32));
      float var6 = Float.intBitsToFloat((int)var5);
      float f = f1;
      var1.setUniformValue("u_CamForward", (float)var2.x, (float)var2.y, (float)var2.z);
      var1.setUniformValue("u_CamRight", (float)var3.x, (float)var3.y, (float)var3.z);
      var1.setUniformValue("u_CamUp", (float)var4.x, (float)var4.y, (float)var4.z);
      var1.setUniformValue("u_Tan", f, var6);
   }

   private void method1099(ManagedShaderEffect var1, Color var2, Color var3, float var4) {
      var1.setUniformValue("mixFactor", var4);
      var1.setUniformValue("u_Color", var2.getRed() / 255.0F, var2.getGreen() / 255.0F, var2.getBlue() / 255.0F, var2.getAlpha() / 255.0F);
      var1.setUniformValue("u_BackgroundColor", var3.getRed() / 255.0F, var3.getGreen() / 255.0F, var3.getBlue() / 255.0F, var3.getAlpha() / 255.0F);
   }

   private void method1100(ManagedShaderEffect var1, float var2, int var3, long var4, float var6) {
      float f1 = Float.intBitsToFloat((int)(var4 >> 32));
      float var5 = Float.intBitsToFloat((int)var4);
      float f = f1;
      var1.setUniformValue("u_Resolution", mc.getWindow().getScaledWidth(), mc.getWindow().getScaledHeight());
      var1.setUniformValue("u_Mouse", 0.0F, 0.0F);
      var1.setUniformValue("u_Scale", var2);
      var1.setUniformValue("u_Time", var6);
      var1.setUniformValue("u_Style", var3);
      var1.setUniformValue("u_PA", f);
      var1.setUniformValue("u_PB", var5);
   }

   private void method1101(Framebuffer var1, Framebuffer var2) {
      var1.beginWrite(false);
      RenderSystem.enableBlend();
      RenderSystem.blendFuncSeparate(SrcFactor.SRC_ALPHA, DstFactor.ONE_MINUS_SRC_ALPHA, SrcFactor.ZERO, DstFactor.ONE);
      RenderSystem.backupProjectionMatrix();
      var2.draw(var2.textureWidth, var2.textureHeight, false);
      RenderSystem.restoreProjectionMatrix();
      RenderSystem.disableBlend();
   }

   public boolean method1102() {
      boolean flag;
      if (mc != null && mc.getFramebuffer() != null) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   }

   public record RenderTask(Runnable task, ShaderManager.Shader shader, Color color) {
   }

   public enum Shader {
      Solid("outline"),
      Smoke("smoke"),
      Gradient("gradient"),
      Flow("flow"),
      Rainbow("rainbow"),
      Snow("snow"),
      Hachimi("hachimi");

      private final String field_2stQ;

      Shader(String var3) {
         this.field_2stQ = var3;
      }
   }
}
