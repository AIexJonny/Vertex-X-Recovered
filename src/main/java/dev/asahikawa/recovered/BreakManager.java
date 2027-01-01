package dev.asahikawa.recovered;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.module.AntiCheatModule;
import dev.asahikawa.recovered.module.BreakESPModule;
import dev.asahikawa.recovered.module.PacketMineModule;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.FadeAnimation;
import dev.asahikawa.recovered.other.Type003;
import dev.asahikawa.recovered.other.Type058;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.BlockBreakingProgressS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;

public class BreakManager implements ClientAccess {
   public final ConcurrentHashMap<Integer, BreakManager.BreakData> v9no = new ConcurrentHashMap<>();
   public final ConcurrentHashMap<Integer, BreakManager.BreakData> field_9oW9 = new ConcurrentHashMap<>();

   public BreakManager() {
      Frog.EVENT_BUS.subscribe(this);
   }

   @EventHandler
   public void method792(Type058 var1) {
      this.v9no.clear();
      this.field_9oW9.clear();
   }

   @EventHandler
   public void onClientTick(ClientTickEvent var1) {
      if (!ClientModule.isClientUnavailable()) {
         if (AntiCheatModule.INSTANCE.detectDouble.getValue()) {
            for (int i : Frog.BREAK.field_9oW9.keySet()) {
               BreakManager.BreakData breakmanager$breakdata = Frog.BREAK.field_9oW9.get(i);
               if (breakmanager$breakdata == null
                  || breakmanager$breakdata.method508() == null
                  || mc.world.isAir(breakmanager$breakdata.hv6U6p)
                  || breakmanager$breakdata.Zq6q
                     .passedMillis(
                        Math.max(
                           AntiCheatModule.INSTANCE.minTimeout.getValue() * 1000.0,
                           breakmanager$breakdata.gESmOECVB * AntiCheatModule.INSTANCE.doubleTimeout.getValue()
                        )
                     )) {
                  Frog.BREAK.field_9oW9.remove(i);
               }
            }
         }

         for (BreakManager.BreakData breakmanager$breakdata1 : this.v9no.values()) {
            breakmanager$breakdata1.gESmOECVB = Math.max(BreakESPModule.method786(breakmanager$breakdata1.hv6U6p, false), 50.0);
            if (PacketMineModule.isMiningRestricted(breakmanager$breakdata1.hv6U6p)) {
               breakmanager$breakdata1.field_7Z4UJNT.method1331(0L);
               breakmanager$breakdata1.field_1f26yR2nV = false;
               breakmanager$breakdata1.field_7f8U0v6 = true;
            } else if (mc.world.isAir(breakmanager$breakdata1.hv6U6p)) {
               breakmanager$breakdata1.field_7Z4UJNT.method1331(0L);
               breakmanager$breakdata1.field_1f26yR2nV = true;
               breakmanager$breakdata1.field_7f8U0v6 = false;
            } else if (!breakmanager$breakdata1.field_1f26yR2nV
               && breakmanager$breakdata1.Zq6q.passedMillis(breakmanager$breakdata1.gESmOECVB * AntiCheatModule.INSTANCE.breakFailed.getValue())) {
               breakmanager$breakdata1.field_7Z4UJNT.method1331(0L);
               breakmanager$breakdata1.field_7f8U0v6 = true;
            } else {
               breakmanager$breakdata1.field_7Z4UJNT.method1331((long)breakmanager$breakdata1.gESmOECVB);
            }
         }
      }
   }

   @EventHandler
   public void onPacketEventReceive(PacketEvent.Receive var1) {
      if (!ClientModule.isClientUnavailable()) {
         if (var1.getPacket() instanceof BlockBreakingProgressS2CPacket blockbreakingprogresss2cpacket) {
            if (blockbreakingprogresss2cpacket.getPos() == null) {
               return;
            }

            BreakManager.BreakData breakmanager$breakdata1 = new BreakManager.BreakData(
               blockbreakingprogresss2cpacket.getPos(), blockbreakingprogresss2cpacket.getEntityId(), false
            );
            if (breakmanager$breakdata1.method508() == null) {
               return;
            }

            if (MathHelper.sqrt((float)breakmanager$breakdata1.method508().getEyePos().squaredDistanceTo(blockbreakingprogresss2cpacket.getPos().toCenterPos()))
               > 8.0F) {
               return;
            }

            if (AntiCheatModule.INSTANCE.detectDouble.getValue() && blockbreakingprogresss2cpacket.getProgress() != 255) {
               if (blockbreakingprogresss2cpacket.getProgress() != 0) {
                  BreakManager.BreakData breakmanager$breakdata3 = this.field_9oW9.get(blockbreakingprogresss2cpacket.getEntityId());
                  if (breakmanager$breakdata3 != null) {
                     breakmanager$breakdata3.hv6U6p = blockbreakingprogresss2cpacket.getPos();
                     breakmanager$breakdata3.Zq6q.reset();
                  } else if (!PacketMineModule.isMiningRestricted(blockbreakingprogresss2cpacket.getPos())) {
                     this.field_9oW9
                        .put(
                           blockbreakingprogresss2cpacket.getEntityId(),
                           new BreakManager.BreakData(blockbreakingprogresss2cpacket.getPos(), blockbreakingprogresss2cpacket.getEntityId(), true)
                        );
                  }

                  return;
               }

               BreakManager.BreakData breakmanager$breakdata2 = this.field_9oW9.get(blockbreakingprogresss2cpacket.getEntityId());
               if (breakmanager$breakdata2 != null
                  && breakmanager$breakdata2.hv6U6p.equals(blockbreakingprogresss2cpacket.getPos())
                  && !breakmanager$breakdata2.Zq6q.passedSeconds(150.0)) {
                  return;
               }
            }

            BreakManager.BreakData breakmanager$breakdata;
            if ((breakmanager$breakdata = this.v9no.get(blockbreakingprogresss2cpacket.getEntityId())) != null
               && !breakmanager$breakdata.field_7f8U0v6
               && breakmanager$breakdata.hv6U6p.equals(blockbreakingprogresss2cpacket.getPos())) {
               return;
            }

            this.v9no.put(blockbreakingprogresss2cpacket.getEntityId(), breakmanager$breakdata1);
            Frog.EVENT_BUS
               .post(
                  Type003.method13(
                     blockbreakingprogresss2cpacket.getPos(), blockbreakingprogresss2cpacket.getEntityId(), blockbreakingprogresss2cpacket.getProgress()
                  )
               );
            if (AntiCheatModule.INSTANCE.detectDouble.getValue()
               && !this.field_9oW9.containsKey(blockbreakingprogresss2cpacket.getEntityId())
               && !PacketMineModule.isMiningRestricted(blockbreakingprogresss2cpacket.getPos())) {
               this.field_9oW9
                  .put(
                     blockbreakingprogresss2cpacket.getEntityId(),
                     new BreakManager.BreakData(blockbreakingprogresss2cpacket.getPos(), blockbreakingprogresss2cpacket.getEntityId(), true)
                  );
            }
         }
      }
   }

   public boolean method1352(BlockPos var1) {
      return this.method1353(var1, true);
   }

   public boolean method1353(BlockPos var1, boolean var2) {
      if (var2 && PacketMineModule.method94() != null && PacketMineModule.method94().equals(var1)) {
         return true;
      }

      for (BreakManager.BreakData breakmanager$breakdata : this.v9no.values()) {
         if (breakmanager$breakdata.method508() != null
            && !(breakmanager$breakdata.method508().getEyePos().distanceTo(var1.toCenterPos()) > 7.0)
            && !breakmanager$breakdata.field_7f8U0v6
            && breakmanager$breakdata.hv6U6p.equals(var1)) {
            return true;
         }
      }

      return false;
   }

   public static class BreakData {
      public BlockPos hv6U6p;
      private final int PAXR;
      public final FadeAnimation field_7Z4UJNT;
      public final Stopwatch Zq6q;
      public double gESmOECVB;
      public boolean field_7f8U0v6 = false;
      public boolean field_1f26yR2nV = false;

      public BreakData(BlockPos var1, int var2, boolean var3) {
         this.hv6U6p = var1;
         this.PAXR = var2;
         this.gESmOECVB = Math.max(BreakESPModule.method786(var1, var3), 50.0);
         this.field_7Z4UJNT = new FadeAnimation((long)this.gESmOECVB);
         this.Zq6q = new Stopwatch();
      }

      public Entity method508() {
         if (ClientAccess.mc.world == null) {
            return null;
         }

         Entity entity = ClientAccess.mc.world.getEntityById(this.PAXR);
         return entity instanceof PlayerEntity ? entity : null;
      }
   }
}
