package dev.asahikawa.asm.mixins;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.module.AmbienceModule;
import dev.asahikawa.recovered.module.NoRenderModule;
import dev.asahikawa.recovered.module.PacketMineModule;
import dev.asahikawa.recovered.other.Event034;
import dev.asahikawa.recovered.other.Event081;
import dev.asahikawa.recovered.other.Type028;
import dev.asahikawa.recovered.other.Type067;
import java.awt.Color;
import java.util.function.Supplier;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.DimensionEffects;
import net.minecraft.client.render.DimensionEffects.Overworld;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.world.MutableWorldProperties;
import net.minecraft.world.World;
import net.minecraft.world.dimension.DimensionType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientWorld.class)
public abstract class MixinClientWorld extends World {
   @Unique
   private final DimensionEffects overworld = new Overworld();

   protected MixinClientWorld(
      MutableWorldProperties var1,
      RegistryKey<World> var2,
      DynamicRegistryManager var3,
      RegistryEntry<DimensionType> var4,
      Supplier<Profiler> var5,
      boolean var6,
      boolean var7,
      long var8,
      int var10
   ) {
      super(var1, var2, var3, var4, var5, var6, var7, var8, var10);
   }

   @Inject(method = "handleBlockUpdate", at = @At("TAIL"))
   private void frog$mineBlockUpdate(BlockPos var1, BlockState var2, int var3, CallbackInfo var4) {
      if (PacketMineModule.INSTANCE != null) {
         PacketMineModule.INSTANCE.method98((ClientWorld)(Object)this, var1, var2);
      }
   }

   @Inject(method = "handlePlayerActionResponse", at = @At("TAIL"))
   private void frog$mineAck(int var1, CallbackInfo var2) {
      if (PacketMineModule.INSTANCE != null) {
         PacketMineModule.INSTANCE.method99((ClientWorld)(Object)this, var1);
      }
   }

   @Inject(method = "tickEntity", at = @At("HEAD"), cancellable = true)
   public void onTickEntity(Entity var1, CallbackInfo var2) {
      Event034 event034 = Event034.method730(var1);
      Frog.EVENT_BUS.post(event034);
      if (event034.isCancelled()) {
         var2.cancel();
      }
   }

   @Inject(method = "addEntity", at = @At("HEAD"), cancellable = true)
   public void onAddEntity(Entity var1, CallbackInfo var2) {
      Event081 event081 = Event081.method1725(var1);
      Frog.EVENT_BUS.post(event081);
      if (event081.isCancelled()) {
         var2.cancel();
      }
   }

   @Inject(method = "removeEntity", at = @At("HEAD"))
   private void hookRemoveEntity(int var1, RemovalReason var2, CallbackInfo var3) {
      Entity entity = this.getEntityById(var1);
      if (entity != null) {
         Type028 type028 = Type028.method637(entity, var2);
         Frog.EVENT_BUS.post(type028);
      }
   }

   @Inject(method = "addEntity", at = @At("TAIL"))
   public void onAddEntityTail(Entity var1, CallbackInfo var2) {
      Type067 type067 = Type067.method1526(var1);
      Frog.EVENT_BUS.post(type067);
   }

   @Inject(method = "getSkyColor", at = @At("HEAD"), cancellable = true)
   private void onGetSkyColor(Vec3d var1, float var2, CallbackInfoReturnable<Vec3d> var3) {
      if (AmbienceModule.INSTANCE.isEnabled() && AmbienceModule.INSTANCE.skyColor.g55D5fC) {
         Color color = AmbienceModule.INSTANCE.skyColor.getValue();
         var3.setReturnValue(new Vec3d(color.getRed() / 255.0, color.getGreen() / 255.0, color.getBlue() / 255.0));
      }
   }

   @Inject(method = "getCloudsColor", at = @At("HEAD"), cancellable = true)
   private void hookGetCloudsColor(float var1, CallbackInfoReturnable<Vec3d> var2) {
      if (AmbienceModule.INSTANCE.isEnabled() && AmbienceModule.INSTANCE.cloudColor.g55D5fC) {
         Color color = AmbienceModule.INSTANCE.cloudColor.getValue();
         var2.setReturnValue(new Vec3d(color.getRed() / 255.0, color.getGreen() / 255.0, color.getBlue() / 255.0));
      }
   }

   @Inject(method = "getDimensionEffects", at = @At("HEAD"), cancellable = true)
   private void onGetSkyProperties(CallbackInfoReturnable<DimensionEffects> var1) {
      if (AmbienceModule.INSTANCE.isEnabled() && AmbienceModule.INSTANCE.forceOverworld.getValue()) {
         var1.setReturnValue(this.overworld);
      }
   }

   public float getRainGradient(float var1) {
      return NoRenderModule.INSTANCE.isEnabled() && NoRenderModule.INSTANCE.weather.getValue() ? 0.0F : super.getRainGradient(var1);
   }

   public float getThunderGradient(float var1) {
      return NoRenderModule.INSTANCE.isEnabled() && NoRenderModule.INSTANCE.weather.getValue() ? 0.0F : super.getThunderGradient(var1);
   }
}
