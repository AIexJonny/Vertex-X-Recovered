package dev.asahikawa.recovered;

import dev.asahikawa.Frog;
import dev.asahikawa.recovered.module.AutoAnchorModule;
import dev.asahikawa.recovered.module.ClientSettingModule;
import dev.asahikawa.recovered.module.HoleESPModule;
import dev.asahikawa.recovered.module.PlaceRenderModule;
import dev.asahikawa.recovered.other.ClientTickEvent;
import dev.asahikawa.recovered.other.Type014;
import dev.asahikawa.recovered.other.Type077;
import dev.asahikawa.recovered.other.Type083;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.LockSupport;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;

public class ThreadManager implements ClientAccess {
   public static final ExecutorService field_800b5Rz8B = Executors.newCachedThreadPool();
   private final ThreadManager.ClientService field_6AFQcw7 = new ThreadManager.ClientService();
   private volatile boolean field_1oB61rrE;
   public volatile List<Entity> field_6Z6H61 = Collections.emptyList();
   public volatile List<AbstractClientPlayerEntity> egSmK = Collections.emptyList();
   public volatile boolean o1n9 = false;

   public ThreadManager() {
      this.method184();
   }

   public void method184() {
      Frog.EVENT_BUS.subscribe(this);
      this.field_6AFQcw7.setName("FrogClientService");
      this.field_6AFQcw7.setDaemon(true);
      this.field_6AFQcw7.start();
   }

   public Iterable<Entity> method229() {
      return this.field_6Z6H61;
   }

   public List<AbstractClientPlayerEntity> method230() {
      return this.egSmK;
   }

   public void method231(Runnable var1) {
      field_800b5Rz8B.execute(var1);
   }

   @EventHandler(priority = 200)
   public void onClientTick(ClientTickEvent var1) {
      Frog.POP.q3q0nmpF7();
      Frog.SERVER.q3q0nmpF7();
      if (var1.method181()) {
         Type077.method1639();
         this.o1n9 = true;
         Type083.aR186Z.forEach(var0 -> PlaceRenderModule.INSTANCE.jzlPi0(var0));
         Type083.aR186Z.clear();
         Frog.PLAYER.q3q0nmpF7();
         if (!ClientModule.isClientUnavailable()) {
            Frog.EVENT_BUS.post(Type014.INSTANCE);
         }
      } else {
         if (mc.world != null && mc.player != null) {
            this.field_6Z6H61 = method232(this.field_6Z6H61, mc.world.getEntities());
            this.egSmK = method232(this.egSmK, mc.world.getPlayers());
         } else {
            this.field_6Z6H61 = Collections.emptyList();
            this.egSmK = Collections.emptyList();
         }

         this.o1n9 = false;
         this.method233();
      }
   }

   static <T> List<T> method232(List<T> var0, Iterable<? extends T> var1) {
      ArrayList arraylist = null;
      int i = 0;

      for (Object object : var1) {
         if (arraylist == null && (i >= var0.size() || var0.get(i) != object)) {
            arraylist = new ArrayList(Math.max(var0.size(), 16));

            for (int j = 0; j < i; j++) {
               arraylist.add(var0.get(j));
            }
         }

         if (arraylist != null) {
            arraylist.add(object);
         }

         i++;
      }

      if (arraylist != null) {
         return arraylist;
      } else {
         return i == var0.size() ? var0 : List.copyOf(var0.subList(0, i));
      }
   }

   public void method233() {
      ThreadManager threadmanager5;
      boolean flag;
      label38: {
         ThreadManager threadmanager3;
         label37: {
            ThreadManager threadmanager4;
            if (mc.world != null) {
               ThreadManager threadmanager = this;
               if (mc.player != null) {
                  ThreadManager threadmanager1 = threadmanager;
                  if (HoleESPModule.INSTANCE.isEnabled()) {
                     threadmanager3 = threadmanager1;
                     break label37;
                  }

                  ThreadManager threadmanager2 = threadmanager1;
                  if (AutoAnchorModule.INSTANCE.method1808()) {
                     threadmanager3 = threadmanager2;
                     break label37;
                  }

                  threadmanager4 = threadmanager2;
               } else {
                  threadmanager4 = threadmanager;
               }
            } else {
               threadmanager4 = this;
            }

            flag = false;
            threadmanager5 = threadmanager4;
            break label38;
         }

         flag = true;
         threadmanager5 = threadmanager3;
      }

      threadmanager5.field_1oB61rrE = flag;
      if (this.field_1oB61rrE && !this.o1n9) {
         LockSupport.unpark(this.field_6AFQcw7);
      }
   }

   public class ClientService extends Thread {
      @Override
      public void run() {
         while (!this.isInterrupted()) {
            if (ThreadManager.this.field_1oB61rrE && !ThreadManager.this.o1n9) {
               try {
                  HoleESPModule.INSTANCE.method416();
                  if (AutoAnchorModule.INSTANCE.method1808()) {
                     AutoAnchorModule.INSTANCE.method416();
                  } else {
                     LockSupport.parkNanos(this, 1000000L);
                  }
               } catch (Exception exception) {
                  exception.printStackTrace();
                  if (ClientSettingModule.INSTANCE.debugException.getValue()) {
                     String s = exception.getMessage();
                     CommandManager.method1538("§4An error has occurred [Thread] Message: [" + s + "]");
                  }
               }
            } else {
               LockSupport.park(this);
            }
         }
      }
   }
}
