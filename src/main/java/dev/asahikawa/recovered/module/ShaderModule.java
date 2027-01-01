package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.asm.accessors.IGameRenderer;
import dev.asahikawa.recovered.BooleanSetting;
import dev.asahikawa.recovered.ClientModule;
import dev.asahikawa.recovered.ColorSetting;
import dev.asahikawa.recovered.EnumSetting;
import dev.asahikawa.recovered.NumberSetting;
import dev.asahikawa.recovered.ShaderManager;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.lang.System.Logger;
import java.lang.System.Logger.Level;
import java.util.Optional;
import javax.imageio.ImageIO;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.passive.FishEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.passive.SquidEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.resource.Resource;
import net.minecraft.util.Identifier;

public class ShaderModule extends ClientModule {
   public static ShaderModule INSTANCE;
   public final EnumSetting<ShaderModule.Mode> shader = this.register(new EnumSetting<>("Shader", ShaderModule.Mode.Solid))
      .method334("Shader effect used for the entity fill.");
   private final NumberSetting range = this.register(new NumberSetting("Range", 60, 1, 256))
      .suffix("m")
      .method334("Maximum distance at which entities are rendered.");
   public final NumberSetting lineWidth = this.register(new NumberSetting("LineWidth", 1, 1, 10)).method334("Outline width in pixels.");
   public final BooleanSetting fastLines = this.register(new BooleanSetting("FastLines", false, () -> {
      boolean flag;
      if (this.lineWidth.getValue() > 2.0) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   })).method334("Shortens the glow falloff to reduce the sampling cost.");
   public final NumberSetting glow = this.register(new NumberSetting("Glow", 1.0, 0.0, 3.0, 0.1)).method334("Glow multiplier around the rendered entities.");
   private final NumberSetting quality = this.register(new NumberSetting("Quality", 1, 1, 32, () -> {
      boolean flag;
      if (this.shader.getValue() == ShaderModule.Mode.Bloom) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   })).method334("Detail of the animated bloom pattern.");
   public final NumberSetting step = this.register(new NumberSetting("Step", 0.5, 0.1, 5.0, 0.1, () -> this.shader.getValue().method1387()))
      .method334("Color step / gradient scale.");
   public final NumberSetting speed = this.register(new NumberSetting("Speed", 1.0, 0.01, 10.0, 0.01, () -> {
      boolean flag;
      if (!this.shader.getValue().method1387() && !this.shader.is(ShaderModule.Mode.Pulse)) {
         flag = false;
      } else {
         flag = true;
      }

      return flag;
   })).method334("Animation speed.");
   private final NumberSetting fillSpeed = this.register(new NumberSetting("FillSpeed", 1.0, 0.0, 5.0, 0.01, () -> {
      boolean flag;
      if (this.shader.getValue() == ShaderModule.Mode.Rainbow) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   })).method334("Fill animation speed multiplier.");
   private final NumberSetting outlineSpeed = this.register(new NumberSetting("OutlineSpeed", 1.0, 0.0, 5.0, 0.01, () -> {
      boolean flag;
      if (this.shader.getValue() == ShaderModule.Mode.Rainbow) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   })).method334("Outline animation speed multiplier.");
   private final NumberSetting fillStrength = this.register(new NumberSetting("FillStrength", 1.0, 0.0, 3.0, 0.01, () -> {
      boolean flag;
      if (this.shader.getValue() == ShaderModule.Mode.Rainbow) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   })).method334("Fill color strength.");
   private final NumberSetting outlineStrength = this.register(new NumberSetting("OutlineStrength", 1.0, 0.0, 3.0, 0.01, () -> {
      boolean flag;
      if (this.shader.getValue() == ShaderModule.Mode.Rainbow) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   })).method334("Outline color strength.");
   public final BooleanSetting image = this.register(new BooleanSetting("Image", false))
      .method334("Uses shaders/shader.png or shader.jpg as the fill texture.");
   public final NumberSetting overlayAlpha = this.register(new NumberSetting("OverlayAlpha", 1.0, 0.0, 1.0, 0.01))
      .method334("Overall opacity of the shader effect.");
   private final BooleanSetting decorator = this.register(new BooleanSetting("Decorator", true).method1831())
      .method334("Draws a decorator pattern on top of the shader fill.");
   private final EnumSetting<ShaderModule.DecoratorType> type = this.register(
         new EnumSetting<>("Type", ShaderModule.DecoratorType.None, () -> this.decorator.Fuhpk())
      )
      .method334("Decorator pattern type.");
   private final NumberSetting decoratorRadius = this.register(new NumberSetting("DecoratorRadius", 5, 1, 16, () -> this.decorator.Fuhpk()))
      .method334("Distance between decorator dots or grid lines.");
   private final NumberSetting decoratorAlpha = this.register(new NumberSetting("DecoratorAlpha", 1.0, 0.0, 1.0, 0.01, () -> this.decorator.Fuhpk()))
      .method334("Opacity of the decorator pattern.");
   private final BooleanSetting colors = this.register(new BooleanSetting("Colors", true).method1831()).method334("Uses independent fill and outline colors.");
   public final ColorSetting fill = this.register(new ColorSetting("Fill", new Color(189, 153, 255, 120), () -> this.colors.Fuhpk()))
      .method334("Primary fill color.");
   private final ColorSetting fillSecond = this.register(new ColorSetting("FillSecond", new Color(79, 207, 232, 115), () -> this.colors.Fuhpk()))
      .method334("Secondary fill color used by gradient modes.");
   public final ColorSetting outline = this.register(new ColorSetting("Outline", new Color(189, 153, 255, 255), () -> this.colors.Fuhpk()))
      .method334("Primary outline color.");
   private final ColorSetting outlineSecond = this.register(new ColorSetting("OutlineSecond", new Color(140, 235, 255, 255), () -> this.colors.Fuhpk()))
      .method334("Secondary outline color used by gradient modes.");
   private final BooleanSetting targets = this.register(new BooleanSetting("Targets", true).method1831()).method334("Enables the target type filters below.");
   private final BooleanSetting hands = this.register(new BooleanSetting("Hands", true, () -> this.targets.Fuhpk()).method1830())
      .method334("Renders the shader on first-person hands.");
   private final BooleanSetting handsFill = this.register(new BooleanSetting("HandsFill", true, () -> {
      boolean flag;
      if (this.targets.Fuhpk() && this.hands.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   })).method334("Uses the fill color for hands.");
   private final BooleanSetting handsOutline = this.register(new BooleanSetting("HandsOutline", true, () -> {
      boolean flag;
      if (this.targets.Fuhpk() && this.hands.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   })).method334("Uses the outline color for hands.");
   private final BooleanSetting crystals = this.register(new BooleanSetting("Crystals", false, () -> this.targets.Fuhpk()).method1830())
      .method334("Renders end crystals.");
   private final NumberSetting crystalRange = this.register(new NumberSetting("CrystalRange", 60, 1, 128, () -> {
      boolean flag;
      if (this.targets.Fuhpk() && this.crystals.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   })).suffix("m").method334("Maximum crystal render distance.");
   private final BooleanSetting items = this.register(new BooleanSetting("Items", false, () -> this.targets.Fuhpk()).method1830())
      .method334("Renders dropped items.");
   private final NumberSetting itemRange = this.register(new NumberSetting("ItemRange", 60, 1, 128, () -> {
      boolean flag;
      if (this.targets.Fuhpk() && this.items.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   })).suffix("m").method334("Maximum item render distance.");
   private final BooleanSetting animals = this.register(new BooleanSetting("Animals", false, () -> this.targets.Fuhpk())).method334("Renders passive animals.");
   private final BooleanSetting hostiles = this.register(new BooleanSetting("Hostiles", false, () -> this.targets.Fuhpk())).method334("Renders hostile mobs.");
   private final BooleanSetting players = this.register(new BooleanSetting("Players", false, () -> this.targets.Fuhpk()).method1830())
      .method334("Renders other players.");
   private final BooleanSetting self = this.register(new BooleanSetting("Self", false, () -> {
      boolean flag;
      if (this.targets.Fuhpk() && this.players.Fuhpk()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   })).method334("Renders yourself in third person or freecam.");
   private final BooleanSetting exp = this.register(new BooleanSetting("Exp", false, () -> this.targets.Fuhpk())).method334("Renders experience bottles.");
   private final BooleanSetting pearls = this.register(new BooleanSetting("Pearls", false, () -> this.targets.Fuhpk())).method334("Renders ender pearls.");
   private final BooleanSetting minecarts = this.register(new BooleanSetting("Minecarts", false, () -> this.targets.Fuhpk())).method334("Renders minecarts.");
   private final BooleanSetting dead = this.register(new BooleanSetting("Dead", false, () -> this.targets.Fuhpk())).method334("Keeps rendering dead entities.");
   private NativeImageBackedTexture OC8uWx25;
   private boolean BUPv;

   public ShaderModule() {
      super("Shader", "Advanced ESP using shaders.", ClientModule.Category.Render);
      this.setLocalizedName("着色器");
      INSTANCE = this;
   }

   @Override
   public String getInfo() {
      return this.shader.getValue().name();
   }

   public ShaderManager.Shader method1389() {
      return ShaderManager.Shader.Hachimi;
   }

   public int method1390() {
      return switch ((ShaderModule.Mode)this.shader.getValue()) {
         case Solid -> 0;
         case Rainbow -> 3;
         case Gradient -> 1;
         case Bloom -> 2;
         case Aurora -> 4;
         case Nebula -> 5;
         case Prism -> 6;
         case Ripple -> 7;
         case Matte -> 8;
         case Frost -> 9;
         case Fade -> 10;
         case Silk -> 11;
         case Onyx -> 12;
         case Pulse -> 13;
      };
   }

   public boolean method950(Entity var1) {
      if (var1 != null && mc.player != null && mc.world != null) {
         float f = this.range.getInt();
         if (var1 instanceof EndCrystalEntity) {
            f = this.crystalRange.getInt();
         } else if (var1 instanceof ItemEntity) {
            f = this.itemRange.getInt();
         }

         if (mc.options.getPerspective().isFirstPerson() && var1 != mc.player && var1 == mc.cameraEntity) {
            return false;
         }

         if (mc.player.distanceTo(var1) > f) {
            return false;
         }

         if (!var1.isAlive() && !this.dead.getValue()) {
            return false;
         }

         boolean flag1;
         if (mc.options.getPerspective().isFirstPerson() && (FreecamModule.INSTANCE == null || !FreecamModule.INSTANCE.isEnabled())) {
            flag1 = false;
         } else {
            flag1 = true;
         }

         boolean flag = flag1;
         if (var1 == mc.player) {
            boolean flag2;
            if (this.players.getValue() && this.self.getValue() && flag) {
               flag2 = true;
            } else {
               flag2 = false;
            }

            return flag2;
         } else {
            boolean flag3;
            if ((!(var1 instanceof PlayerEntity) || !this.players.getValue())
               && (!(var1 instanceof ItemEntity) || !this.items.getValue())
               && (!(var1 instanceof ExperienceBottleEntity) || !this.exp.getValue())
               && (!(var1 instanceof PassiveEntity) && !(var1 instanceof FishEntity) && !(var1 instanceof SquidEntity) || !this.animals.getValue())
               && (!(var1 instanceof Monster) || !this.hostiles.getValue())
               && (!(var1 instanceof EnderPearlEntity) || !this.pearls.getValue())
               && (!(var1 instanceof EndCrystalEntity) || !this.crystals.getValue())
               && (!(var1 instanceof AbstractMinecartEntity) || !this.minecarts.getValue())) {
               flag3 = false;
            } else {
               flag3 = true;
            }

            return flag3;
         }
      } else {
         return false;
      }
   }

   public Color method951(Entity var1) {
      Color color;
      if (this.colors.getValue() && var1 instanceof PlayerEntity) {
         color = this.method1392();
      } else {
         color = this.method1391();
      }

      return color;
   }

   public Color method1391() {
      return this.fill.getValue();
   }

   public Color method1392() {
      Color color;
      if (this.colors.getValue()) {
         color = this.fillSecond.getValue();
      } else {
         color = this.fill.getValue();
      }

      return color;
   }

   public Color method1393() {
      Color color;
      if (this.colors.getValue()) {
         color = this.outline.getValue();
      } else {
         color = this.fill.getValue();
      }

      return color;
   }

   public Color method1394() {
      Color color;
      if (this.colors.getValue()) {
         color = this.outlineSecond.getValue();
      } else {
         color = this.fill.getValue();
      }

      return color;
   }

   public float V8sxcw() {
      return this.fillSpeed.getFloat() * this.speed.getFloat();
   }

   public float jzlPi0() {
      return this.outlineSpeed.getFloat() * this.speed.getFloat();
   }

   public float A3b5mhqG() {
      return this.fillStrength.getFloat();
   }

   public float method1395() {
      return this.outlineStrength.getFloat();
   }

   public float method1396() {
      return this.overlayAlpha.getFloat();
   }

   public boolean method1397() {
      return this.fastLines.getValue();
   }

   public int wiNR() {
      return this.quality.getInt();
   }

   public int method1398() {
      int i;
      if (this.decorator.getValue()) {
         i = this.type.getValue().ordinal();
      } else {
         i = 0;
      }

      return i;
   }

   public boolean method1399() {
      return this.handsFill.getValue();
   }

   public boolean method1400() {
      return this.handsOutline.getValue();
   }

   public int Asxg1116() {
      return this.decoratorRadius.getInt();
   }

   public float method1401() {
      return this.decoratorAlpha.getFloat();
   }

   public int LAxlce6() {
      if (!this.image.getValue()) {
         return 0;
      }

      if (this.OC8uWx25 == null && !this.BUPv) {
         this.method1402();
      }

      int i;
      if (this.OC8uWx25 == null) {
         i = 0;
      } else {
         i = this.OC8uWx25.getGlId();
      }

      return i;
   }

   private void method1402() {
      this.BUPv = true;

      for (String s : new String[]{"png", "jpg"}) {
         String s1 = s;
         Identifier identifier = Identifier.of("minecraft", "shaders/shader." + s1);
         Optional optional = mc.getResourceManager().getResource(identifier);
         if (!optional.isEmpty()) {
            try (InputStream inputstream = ((Resource)optional.get()).getInputStream()) {
               BufferedImage bufferedimage = ImageIO.read(inputstream);
               if (bufferedimage != null) {
                  int i = bufferedimage.getWidth();
                  int j = bufferedimage.getHeight();
                  NativeImage nativeimage = new NativeImage(i, j, false);

                  try {
                     for (int k = 0; k < j; k++) {
                        for (int l = 0; l < i; l++) {
                           int i1 = bufferedimage.getRGB(l, k);
                           int j1 = i1 & -16711936 | (i1 & 0xFF) << 16 | i1 >>> 16 & 0xFF;
                           nativeimage.setColor(l, k, j1);
                        }
                     }

                     this.OC8uWx25 = new NativeImageBackedTexture(nativeimage);
                     return;
                  } catch (RuntimeException runtimeexception) {
                     nativeimage.close();
                     throw runtimeexception;
                  }
               }
            } catch (IOException | RuntimeException ioexception) {
               Logger logger = System.getLogger(ShaderModule.class.getName());
               Level level = Level.WARNING;
               String s2 = String.valueOf(identifier);
               logger.log(level, "Cannot load shader texture " + s2, ioexception);
            }
         }
      }
   }

   public void VJql() {
      if (this.OC8uWx25 != null) {
         this.OC8uWx25.close();
      }

      this.OC8uWx25 = null;
      this.BUPv = false;
   }

   @Override
   public void onRender3D(MatrixStack var1) {
      if (this.hands.getValue() && (this.method1399() || this.method1400()) && mc.options.getPerspective().isFirstPerson() && !mc.options.hudHidden) {
         Frog.SHADER
            .method1066(
               () -> ((IGameRenderer)mc.gameRenderer)
                  .IRenderHand(mc.gameRenderer.getCamera(), mc.getRenderTickCounter().getTickDelta(true), var1.peek().getPositionMatrix()),
               this.method1389()
            );
      }
   }

   @Override
   public void onDisable() {
      this.VJql();
   }

   public enum DecoratorType {
      None,
      Dots,
      Grid;
   }

   public enum Mode {
      Solid,
      Rainbow,
      Gradient,
      Bloom,
      Aurora,
      Nebula,
      Prism,
      Ripple,
      Matte,
      Frost,
      Fade,
      Silk,
      Onyx,
      Pulse;

      private boolean method1387() {
         return switch (this) {
            case Solid, Matte, Frost, Onyx, Pulse -> false;
            default -> true;
         };
      }
   }
}
