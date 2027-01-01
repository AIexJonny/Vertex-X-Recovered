package dev.asahikawa.recovered.other;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.client.render.model.json.ModelOverrideList;
import net.minecraft.client.render.model.json.ModelTransformation;
import net.minecraft.client.texture.Sprite;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import org.jetbrains.annotations.Nullable;

public class Type004 implements BakedModel {
   private BakedModel field_7C18Em;
   private final List<BakedQuad> s7Er = new ArrayList<>();

   public void method49(BakedModel var1) {
      this.field_7C18Em = var1;
   }

   private boolean method50(Direction var1) {
      boolean flag;
      if (var1 == Direction.SOUTH) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   public List<BakedQuad> getQuads(@Nullable BlockState var1, @Nullable Direction var2, Random var3) {
      if (var2 != null) {
         return (List<BakedQuad>)(this.method50(var2) ? this.field_7C18Em.getQuads(var1, var2, var3) : ImmutableList.of());
      }

      this.s7Er.clear();

      for (BakedQuad bakedquad : this.field_7C18Em.getQuads(var1, null, var3)) {
         if (this.method50(bakedquad.getFace())) {
            this.s7Er.add(bakedquad);
         }
      }

      return this.s7Er;
   }

   public boolean useAmbientOcclusion() {
      return this.field_7C18Em.useAmbientOcclusion();
   }

   public boolean hasDepth() {
      return this.field_7C18Em.hasDepth();
   }

   public boolean isSideLit() {
      return this.field_7C18Em.isSideLit();
   }

   public boolean isBuiltin() {
      return this.field_7C18Em.isBuiltin();
   }

   public Sprite getParticleSprite() {
      return this.field_7C18Em.getParticleSprite();
   }

   public ModelTransformation getTransformation() {
      return this.field_7C18Em.getTransformation();
   }

   public ModelOverrideList getOverrides() {
      return this.field_7C18Em.getOverrides();
   }
}
