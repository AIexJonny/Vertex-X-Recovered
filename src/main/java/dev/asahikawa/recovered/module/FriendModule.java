package dev.asahikawa.recovered.module;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.ClientModule;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;

public class FriendModule extends ClientModule {
   public static FriendModule INSTANCE;

   public FriendModule() {
      super("Friend", ClientModule.Category.Misc);
      this.setLocalizedName("好友");
      INSTANCE = this;
   }

   @Override
   public void onEnable() {
      if (isClientUnavailable()) {
         this.disable();
      } else {
         HitResult hitresult = mc.crosshairTarget;
         EntityHitResult entityhitresult;
         Entity entity;
         if (hitresult instanceof EntityHitResult && (entity = (entityhitresult = (EntityHitResult)hitresult).getEntity()) instanceof PlayerEntity) {
            PlayerEntity playerentity = (PlayerEntity)entity;
            Frog.FRIEND.method1586(playerentity);
         }

         this.disable();
      }
   }
}
