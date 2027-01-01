package dev.asahikawa.recovered.other;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientAccess;
import dev.asahikawa.recovered.PlayerManager;
import dev.asahikawa.recovered.module.ClientSettingModule;
import dev.asahikawa.recovered.module.CriticalsModule;
import it.unimi.dsi.fastutil.objects.Object2IntArrayMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.Set;
import java.util.function.BiFunction;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.DamageUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.MaceItem;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.BlockView;
import net.minecraft.world.GameMode;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.Heightmap.Type;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.apache.commons.lang3.mutable.MutableInt;

public class Type009 {
   public static final Type009.RaycastFactory field_4z0z = (var0, var1) -> {
      BlockState blockstate = ClientAccess.mc.world.getBlockState(var1);
      return blockstate.getBlock().getBlastResistance() < 600.0F
         ? null
         : blockstate.getCollisionShape(ClientAccess.mc.world, var1).raycast(var0.start(), var0.end(), var1);
   };

   public static float method234(BlockPos var0, LivingEntity var1) {
      return method240(var1, null, new Vec3d(var0.getX() + 0.5, var0.getY() + 1, var0.getZ() + 0.5), 12.0F);
   }

   public static float method235(Vec3d var0, LivingEntity var1) {
      return method240(var1, null, var0, 12.0F);
   }

   public static float method236(LivingEntity var0, Vec3d var1, Box var2, Vec3d var3, float var4, Type009.RaycastFactory var5) {
      double d0 = method260(var1.x, var1.y, var1.z, var3.x, var3.y, var3.z);
      if (d0 > var4) {
         return 0.0F;
      }

      double d1 = method255(var3, var2, var5);
      double d2 = (1.0 - d0 / var4) * d1;
      float f = (int)((d2 * d2 + d2) / 2.0 * 7.0 * 12.0 + 1.0);
      return method247(f, var0, ClientAccess.mc.world.getDamageSources().explosion(null));
   }

   public static float method237(LivingEntity var0, LivingEntity var1, Vec3d var2) {
      return method238(var0, var1, var2, 10.0F, BlockPos.ofFloored(var2), Blocks.AIR.getDefaultState());
   }

   public static float method238(LivingEntity var0, LivingEntity var1, Vec3d var2, float var3, BlockPos var4, BlockState var5) {
      return method239(var0, var1, var2, var3, method241(var4, var5));
   }

   private static float method239(LivingEntity var0, LivingEntity var1, Vec3d var2, float var3, Type009.RaycastFactory var4) {
      if (var0 == null) {
         return 0.0F;
      }

      PlayerEntity playerentity;
      if (var0 instanceof PlayerEntity && method261(playerentity = (PlayerEntity)var0) == GameMode.CREATIVE) {
         return 0.0F;
      }

      LivingEntity livingentity2;
      Vec3d vec3d;
      if (var1 != null) {
         LivingEntity livingentity = var0;
         vec3d = var1.getPos();
         livingentity2 = livingentity;
      } else {
         LivingEntity livingentity1 = var0;
         vec3d = var0.getPos();
         livingentity2 = livingentity1;
      }

      LivingEntity livingentity5;
      Vec3d vec3d3;
      Box box;
      if (var1 != null) {
         Vec3d vec3d1 = vec3d;
         LivingEntity livingentity3 = livingentity2;
         box = var1.getBoundingBox();
         vec3d3 = vec3d1;
         livingentity5 = livingentity3;
      } else {
         Vec3d vec3d2 = vec3d;
         LivingEntity livingentity4 = livingentity2;
         box = var0.getBoundingBox();
         vec3d3 = vec3d2;
         livingentity5 = livingentity4;
      }

      return method236(livingentity5, vec3d3, box, var2, var3, var4);
   }

   public static float method240(LivingEntity var0, LivingEntity var1, Vec3d var2, float var3) {
      if (var0 == null) {
         return 0.0F;
      }

      PlayerEntity playerentity;
      if (var0 instanceof PlayerEntity && method261(playerentity = (PlayerEntity)var0) == GameMode.CREATIVE) {
         return 0.0F;
      }

      LivingEntity livingentity2;
      Vec3d vec3d;
      if (var1 != null) {
         LivingEntity livingentity = var0;
         vec3d = var1.getPos();
         livingentity2 = livingentity;
      } else {
         LivingEntity livingentity1 = var0;
         vec3d = var0.getPos();
         livingentity2 = livingentity1;
      }

      LivingEntity livingentity5;
      Vec3d vec3d3;
      Box box;
      if (var1 != null) {
         Vec3d vec3d1 = vec3d;
         LivingEntity livingentity3 = livingentity2;
         box = var1.getBoundingBox();
         vec3d3 = vec3d1;
         livingentity5 = livingentity3;
      } else {
         Vec3d vec3d2 = vec3d;
         LivingEntity livingentity4 = livingentity2;
         box = var0.getBoundingBox();
         vec3d3 = vec3d2;
         livingentity5 = livingentity4;
      }

      return method236(livingentity5, vec3d3, box, var2, var3, field_4z0z);
   }

   public static Type009.RaycastFactory method241(BlockPos var0, BlockState var1) {
      return (var2, var3) -> {
         BlockState blockstate;
         if (var3.equals(var0)) {
            blockstate = var1;
         } else {
            blockstate = ClientAccess.mc.world.getBlockState(var3);
            if (blockstate.getBlock().getBlastResistance() < 600.0F) {
               return null;
            }
         }

         return blockstate.getCollisionShape(ClientAccess.mc.world, var3).raycast(var2.start(), var2.end(), var3);
      };
   }

   public static float method242(LivingEntity var0, LivingEntity var1) {
      float f = (float)var0.getAttributeValue(EntityAttributes.GENERIC_ATTACK_DAMAGE);
      DamageSource damagesource;
      if (var0 instanceof PlayerEntity playerentity) {
         damagesource = ClientAccess.mc.world.getDamageSources().playerAttack(playerentity);
      } else {
         damagesource = ClientAccess.mc.world.getDamageSources().mobAttack(var0);
      }

      DamageSource damagesource1 = damagesource;
      StatusEffectInstance statuseffectinstance = var0.getStatusEffect(StatusEffects.STRENGTH);
      if (statuseffectinstance != null) {
         f += 3.0F * (statuseffectinstance.getAmplifier() + 1);
      }

      float f1 = method244(var0, var1, var0.getWeaponStack(), damagesource1, f);
      return method248(f1, var1, damagesource1);
   }

   public static float method243(LivingEntity var0, LivingEntity var1, ItemStack var2) {
      EntityAttributeInstance entityattributeinstance = var0.getAttributeInstance(EntityAttributes.GENERIC_ATTACK_DAMAGE);
      EntityAttributeInstance entityattributeinstance1 = new EntityAttributeInstance(EntityAttributes.GENERIC_ATTACK_DAMAGE, var0x -> {});
      entityattributeinstance1.setBaseValue(entityattributeinstance.getBaseValue());

      for (EntityAttributeModifier entityattributemodifier : entityattributeinstance.getModifiers()) {
         entityattributeinstance1.addTemporaryModifier(entityattributemodifier);
      }

      entityattributeinstance1.removeModifier(Item.BASE_ATTACK_DAMAGE_MODIFIER_ID);
      AttributeModifiersComponent attributemodifierscomponent = (AttributeModifiersComponent)var2.get(DataComponentTypes.ATTRIBUTE_MODIFIERS);
      if (attributemodifierscomponent != null) {
         attributemodifierscomponent.applyModifiers(EquipmentSlot.MAINHAND, (var1x, var2x) -> {
            if (var1x == EntityAttributes.GENERIC_ATTACK_DAMAGE) {
               entityattributeinstance1.updateModifier(var2x);
            }
         });
      }

      float f1 = (float)entityattributeinstance1.getValue();
      DamageSource damagesource;
      if (var0 instanceof PlayerEntity playerentity) {
         damagesource = ClientAccess.mc.world.getDamageSources().playerAttack(playerentity);
      } else {
         damagesource = ClientAccess.mc.world.getDamageSources().mobAttack(var0);
      }

      DamageSource damagesource1 = damagesource;
      float f = method244(var0, var1, var2, damagesource1, f1);
      return method248(f, var1, damagesource1);
   }

   private static float method244(LivingEntity var0, LivingEntity var1, ItemStack var2, DamageSource var3, float var4) {
      Object2IntOpenHashMap object2intopenhashmap = new Object2IntOpenHashMap();
      method266(var2, object2intopenhashmap);
      float f = 0.0F;
      int l = method259(object2intopenhashmap, Enchantments.SHARPNESS);
      if (l > 0) {
         f += 1.0F + 0.5F * (l - 1);
      }

      int k;
      if ((k = method259(object2intopenhashmap, Enchantments.BANE_OF_ARTHROPODS)) > 0 && var1.getType().isIn(EntityTypeTags.SENSITIVE_TO_BANE_OF_ARTHROPODS)) {
         f += 2.5F * k;
      }

      int j;
      if ((j = method259(object2intopenhashmap, Enchantments.IMPALING)) > 0 && var1.getType().isIn(EntityTypeTags.SENSITIVE_TO_IMPALING)) {
         f += 2.5F * j;
      }

      int i;
      if ((i = method259(object2intopenhashmap, Enchantments.SMITE)) > 0 && var1.getType().isIn(EntityTypeTags.SENSITIVE_TO_SMITE)) {
         f += 2.5F * i;
      }

      if (var0 instanceof PlayerEntity playerentity) {
         float f2 = playerentity.getAttackCooldownProgress(0.5F);
         var4 *= 0.2F + f2 * f2 * 0.8F;
         f *= f2;
         Item item = var2.getItem();
         MaceItem maceitem;
         float f1;
         if (item instanceof MaceItem && (f1 = (maceitem = (MaceItem)item).getBonusAttackDamage(var1, var4, var3)) > 0.0F) {
            int i1 = method258(var2, Enchantments.DENSITY);
            if (i1 > 0) {
               f1 += 0.5F * var0.fallDistance;
            }

            var4 += f1;
         }

         if (f2 > 0.9F
            && (
               var0.fallDistance > 0.0F
                  || var0 == ClientAccess.mc.player
                     && CriticalsModule.INSTANCE.isEnabled()
                     && !CriticalsModule.INSTANCE.mode.is(CriticalsModule.Mode.Ground)
                     && (ClientAccess.mc.player.isOnGround() || !CriticalsModule.INSTANCE.onlyGround.getValue())
            )
            && (
               !var0.isOnGround()
                  || var0 == ClientAccess.mc.player && CriticalsModule.INSTANCE.isEnabled() && !CriticalsModule.INSTANCE.mode.is(CriticalsModule.Mode.Ground)
            )
            && !var0.isClimbing()
            && !var0.isTouchingWater()
            && !var0.hasStatusEffect(StatusEffects.BLINDNESS)
            && !var0.hasVehicle()) {
            var4 *= 1.5F;
         }
      }

      return var4 + f;
   }

   public static float method245(LivingEntity var0) {
      if (var0 instanceof PlayerEntity playerentity && playerentity.getAbilities().flying) {
         return 0.0F;
      } else if (!var0.hasStatusEffect(StatusEffects.SLOW_FALLING) && !var0.hasStatusEffect(StatusEffects.LEVITATION)) {
         int i = ClientAccess.mc.world.getWorldChunk(var0.getBlockPos()).getHeightmap(Type.MOTION_BLOCKING).get(var0.getBlockX() & 15, var0.getBlockZ() & 15);
         if (var0.getBlockY() >= i) {
            return method246(var0, i);
         }

         BlockHitResult blockhitresult = ClientAccess.mc
            .world
            .raycast(
               new RaycastContext(
                  var0.getPos(), new Vec3d(var0.getX(), ClientAccess.mc.world.getBottomY(), var0.getZ()), ShapeType.COLLIDER, FluidHandling.WATER, var0
               )
            );
         return blockhitresult.getType() == net.minecraft.util.hit.HitResult.Type.MISS ? 0.0F : method246(var0, blockhitresult.getBlockPos().getY());
      } else {
         return 0.0F;
      }
   }

   private static float method246(LivingEntity var0, int var1) {
      int i = (int)(var0.getY() - var1 + var0.fallDistance - 3.0);
      StatusEffectInstance statuseffectinstance = var0.getStatusEffect(StatusEffects.JUMP_BOOST);
      if (statuseffectinstance != null) {
         i -= statuseffectinstance.getAmplifier() + 1;
      }

      return method248(i, var0, ClientAccess.mc.world.getDamageSources().fall());
   }

   public static float method247(float var0, LivingEntity var1, DamageSource var2) {
      if (var2.isScaledWithDifficulty()) {
         switch (ClientAccess.mc.world.getDifficulty()) {
            case EASY:
               var0 = Math.min(var0 / 2.0F + 1.0F, var0);
               break;
            case HARD:
               var0 *= 1.5F;
         }
      }

      var0 = DamageUtil.getDamageLeft(var1, var0, var2, method250(var1), (float)method249(var1));
      var0 = method254(var1, var0);
      var0 = DamageUtil.getInflictedDamage(var0, method252(var1.getArmorItems()));
      return Math.max(var0, 0.0F);
   }

   public static float method248(float var0, LivingEntity var1, DamageSource var2) {
      if (var2.isScaledWithDifficulty()) {
         switch (ClientAccess.mc.world.getDifficulty()) {
            case EASY:
               var0 = Math.min(var0 / 2.0F + 1.0F, var0);
               break;
            case HARD:
               var0 *= 1.5F;
         }
      }

      var0 = DamageUtil.getDamageLeft(var1, var0, var2, method250(var1), (float)method249(var1));
      var0 = method254(var1, var0);
      var0 = method251(var1, var0, var2);
      return Math.max(var0, 0.0F);
   }

   public static double method249(LivingEntity var0) {
      PlayerEntity playerentity;
      PlayerManager.EntityAttribute playermanager$entityattribute;
      return var0 instanceof PlayerEntity && (playermanager$entityattribute = Frog.PLAYER.VQoE1tI9O.get(playerentity = (PlayerEntity)var0)) != null
         ? playermanager$entityattribute.toughness()
         : var0.getAttributeValue(EntityAttributes.GENERIC_ARMOR_TOUGHNESS);
   }

   private static float method250(LivingEntity var0) {
      PlayerEntity playerentity;
      PlayerManager.EntityAttribute playermanager$entityattribute;
      return var0 instanceof PlayerEntity && (playermanager$entityattribute = Frog.PLAYER.VQoE1tI9O.get(playerentity = (PlayerEntity)var0)) != null
         ? playermanager$entityattribute.armor()
         : (float)Math.floor(var0.getAttributeValue(EntityAttributes.GENERIC_ARMOR));
   }

   private static float method251(LivingEntity var0, float var1, DamageSource var2) {
      if (var2.isIn(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
         return var1;
      }

      int i = 0;

      for (ItemStack itemstack : var0.getAllArmorItems()) {
         Object2IntOpenHashMap object2intopenhashmap = new Object2IntOpenHashMap();
         method266(itemstack, object2intopenhashmap);
         int j1 = method259(object2intopenhashmap, Enchantments.PROTECTION);
         if (j1 > 0) {
            i += j1;
         }

         int i1;
         if ((i1 = method259(object2intopenhashmap, Enchantments.FIRE_PROTECTION)) > 0 && var2.isIn(DamageTypeTags.IS_FIRE)) {
            i += 2 * i1;
         }

         int l;
         if ((l = method259(object2intopenhashmap, Enchantments.BLAST_PROTECTION)) > 0 && var2.isIn(DamageTypeTags.IS_EXPLOSION)) {
            i += 2 * l;
         }

         int k;
         if ((k = method259(object2intopenhashmap, Enchantments.PROJECTILE_PROTECTION)) > 0 && var2.isIn(DamageTypeTags.IS_PROJECTILE)) {
            i += 2 * k;
         }

         int j;
         if ((j = method259(object2intopenhashmap, Enchantments.FEATHER_FALLING)) > 0 && var2.isIn(DamageTypeTags.IS_FALL)) {
            i += 3 * j;
         }
      }

      return DamageUtil.getInflictedDamage(var1, i);
   }

   public static int method252(Iterable<ItemStack> var0) {
      MutableInt mutableint = new MutableInt();
      var0.forEach(var1x -> mutableint.add(method253(var1x)));
      return mutableint.intValue();
   }

   public static int method253(ItemStack var0) {
      int i = EnchantmentHelper.getLevel(
         (RegistryEntry)ClientAccess.mc
            .world
            .getRegistryManager()
            .get(Enchantments.BLAST_PROTECTION.getRegistryRef())
            .getEntry(Enchantments.BLAST_PROTECTION)
            .get(),
         var0
      );
      int j = EnchantmentHelper.getLevel(
         (RegistryEntry)ClientAccess.mc.world.getRegistryManager().get(Enchantments.PROTECTION.getRegistryRef()).getEntry(Enchantments.PROTECTION).get(), var0
      );
      return i * 2 + j;
   }

   private static float method254(LivingEntity var0, float var1) {
      StatusEffectInstance statuseffectinstance = var0.getStatusEffect(StatusEffects.RESISTANCE);
      if (statuseffectinstance != null) {
         int i = statuseffectinstance.getAmplifier() + 1;
         var1 *= 1.0F - i * 0.2F;
      }

      return Math.max(var1, 0.0F);
   }

   private static float method255(Vec3d var0, Box var1, Type009.RaycastFactory var2) {
      if (ClientSettingModule.INSTANCE.optimizedCalc.getValue()) {
         int i1 = 0;
         int i = 0;

         for (int j1 = 0; j1 <= 1; j1++) {
            for (int j = 0; j <= 1; j++) {
               for (int k1 = 0; k1 <= 1; k1++) {
                  double d5 = MathHelper.lerp(j1, var1.minX, var1.maxX);
                  Vec3d vec3d = new Vec3d(d5, MathHelper.lerp(j, var1.minY, var1.maxY), MathHelper.lerp(k1, var1.minZ, var1.maxZ));
                  if (method256(vec3d, var0, Type036.field_8uOxMi13) == net.minecraft.util.hit.HitResult.Type.MISS) {
                     i1++;
                  }

                  i++;
               }
            }
         }

         return (float)i1 / i;
      } else {
         double d0 = var1.maxX - var1.minX;
         double d1 = var1.maxY - var1.minY;
         double d2 = var1.maxZ - var1.minZ;
         double d3 = 1.0 / (d0 * 2.0 + 1.0);
         double d4 = 1.0 / (d1 * 2.0 + 1.0);
         double d6 = 1.0 / (d2 * 2.0 + 1.0);
         if (d3 > 0.0 && d4 > 0.0 && d6 > 0.0) {
            int k = 0;
            int l = 0;
            double d7 = (1.0 - Math.floor(1.0 / d3) * d3) * 0.5;
            double d8 = (1.0 - Math.floor(1.0 / d6) * d6) * 0.5;
            d3 *= d0;
            d4 *= d1;
            d6 *= d2;
            double d9 = var1.minX + d7;
            double d10 = var1.minY;
            double d11 = var1.minZ + d8;
            double d12 = var1.maxX + d7;
            double d13 = var1.maxY;
            double d14 = var1.maxZ + d8;

            for (double d15 = d9; d15 <= d12; d15 += d3) {
               for (double d16 = d10; d16 <= d13; d16 += d4) {
                  for (double d17 = d11; d17 <= d14; d17 += d6) {
                     Vec3d vec3d1 = new Vec3d(d15, d16, d17);
                     if (method257(new Type009.ExposureRaycastContext(vec3d1, var0), var2) == null) {
                        k++;
                     }

                     l++;
                  }
               }
            }

            return (float)k / l;
         } else {
            return 0.0F;
         }
      }
   }

   public static net.minecraft.util.hit.HitResult.Type method256(Vec3d var0, Vec3d var1, boolean var2) {
      return (net.minecraft.util.hit.HitResult.Type)BlockView.raycast(var0, var1, null, (var3, var4) -> {
         BlockState blockstate = ClientAccess.mc.world.getBlockState(var4);
         if (blockstate.getBlock().getBlastResistance() < 600.0F && var2) {
            return null;
         }

         BlockHitResult blockhitresult = blockstate.getCollisionShape(ClientAccess.mc.world, var4).raycast(var0, var1, var4);
         net.minecraft.util.hit.HitResult.Type type;
         if (blockhitresult == null) {
            type = null;
         } else {
            type = blockhitresult.getType();
         }

         return type;
      }, var0x -> net.minecraft.util.hit.HitResult.Type.MISS);
   }

   public static BlockHitResult method257(Type009.ExposureRaycastContext var0, Type009.RaycastFactory var1) {
      return (BlockHitResult)BlockView.raycast(var0.start(), var0.end(), var0, var1, var0x -> null);
   }

   public static int method258(ItemStack var0, RegistryKey<Enchantment> var1) {
      if (var0.isEmpty()) {
         return 0;
      }

      Object2IntArrayMap object2intarraymap = new Object2IntArrayMap();
      method266(var0, object2intarraymap);
      return method259(object2intarraymap, var1);
   }

   public static int method259(Object2IntMap<RegistryEntry<Enchantment>> var0, RegistryKey<Enchantment> var1) {
      ObjectIterator objectiterator = Object2IntMaps.fastIterable(var0).iterator();

      while (objectiterator.hasNext()) {
         Entry entry = (Entry)objectiterator.next();
         if (((RegistryEntry)entry.getKey()).matchesKey(var1)) {
            return entry.getIntValue();
         }
      }

      return 0;
   }

   public static double method260(double var0, double var2, double var4, double var6, double var8, double var10) {
      return Math.sqrt(method265(var0, var2, var4, var6, var8, var10));
   }

   public static GameMode method261(PlayerEntity var0) {
      if (var0 == null) {
         return null;
      }

      PlayerListEntry playerlistentry = ClientAccess.mc.getNetworkHandler().getPlayerListEntry(var0.getUuid());
      return playerlistentry == null ? null : playerlistentry.getGameMode();
   }

   public static double method262(Entity var0) {
      return method264(var0.getX(), var0.getY(), var0.getZ());
   }

   public static double method263(BlockPos var0) {
      return method264(var0.getX(), var0.getY(), var0.getZ());
   }

   public static double method264(double var0, double var2, double var4) {
      return method265(ClientAccess.mc.player.getX(), ClientAccess.mc.player.getY(), ClientAccess.mc.player.getZ(), var0, var2, var4);
   }

   public static double method265(double var0, double var2, double var4, double var6, double var8, double var10) {
      double d0 = var0 - var6;
      double d1 = var2 - var8;
      double d2 = var4 - var10;
      return org.joml.Math.fma(d0, d0, org.joml.Math.fma(d1, d1, d2 * d2));
   }

   public static void method266(ItemStack var0, Object2IntMap<RegistryEntry<Enchantment>> var1) {
      var1.clear();
      if (!var0.isEmpty()) {
         Set<Entry<RegistryEntry<Enchantment>>> set;
         if (var0.getItem() == Items.ENCHANTED_BOOK) {
            set = ((ItemEnchantmentsComponent)var0.get(DataComponentTypes.STORED_ENCHANTMENTS)).getEnchantmentEntries();
         } else {
            set = var0.getEnchantments().getEnchantmentEntries();
         }

         for (Entry entry : set) {
            var1.put((RegistryEntry)entry.getKey(), entry.getIntValue());
         }
      }
   }

   public record ExposureRaycastContext(Vec3d start, Vec3d end) {
   }

   @FunctionalInterface
   public interface RaycastFactory extends BiFunction<Type009.ExposureRaycastContext, BlockPos, BlockHitResult> {
   }
}
