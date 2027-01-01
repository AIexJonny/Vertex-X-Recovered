package dev.asahikawa.recovered;

import dev.asahikawa.recovered.other.MissingListenerFactoryException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;

public class EventBus implements EventBusApi {
   public final Map<Class<?>, List<EventListener>> csevQuG7 = new ConcurrentHashMap<>();
   private final Map<Object, List<EventListener>> tbZ8IW4Z4 = new ConcurrentHashMap<>();
   private final Map<Class<?>, List<EventListener>> druFBPv5u = new ConcurrentHashMap<>();
   private final List<EventBus.LambdaFactoryInfo> h9D0vG = new ArrayList<>();

   @Override
   public void registerLambdaFactory(LambdaListener.Factory var1) {
      synchronized (this.h9D0vG) {
         this.h9D0vG.add(new EventBus.LambdaFactoryInfo(var1));
      }
   }

   @Override
   public <T> T post(T var1) {
      List<EventListener> list = this.csevQuG7.get(var1.getClass());
      if (list != null) {
         for (EventListener eventlistener : list) {
            eventlistener.method356(var1);
         }
      }

      return (T)var1;
   }

   @Override
   public <T extends Cancellable> T post(T var1) {
      List<EventListener> list = this.csevQuG7.get(var1.getClass());
      if (list != null) {
         var1.setCancelled(false);

         for (EventListener eventlistener : list) {
            eventlistener.method356(var1);
            if (var1.isCancelled()) {
               break;
            }
         }
      }

      return (T)var1;
   }

   @Override
   public void subscribe(Object var1) {
      this.method1052(this.method1057(var1.getClass(), var1), false);
   }

   @Override
   public void subscribe(Class<?> var1) {
      this.method1052(this.method1057(var1, null), true);
   }

   @Override
   public void subscribe(EventListener var1) {
      this.method1053(var1, false);
   }

   private void method1052(List<EventListener> var1, boolean var2) {
      for (EventListener eventlistener : var1) {
         this.method1053(eventlistener, var2);
      }
   }

   private void method1053(EventListener var1, boolean var2) {
      if (var2) {
         if (var1.method358()) {
            this.method1054(this.csevQuG7.computeIfAbsent(var1.method357(), var0 -> new CopyOnWriteArrayList<>()), var1);
         }
      } else {
         this.method1054(this.csevQuG7.computeIfAbsent(var1.method357(), var0 -> new CopyOnWriteArrayList<>()), var1);
      }
   }

   private void method1054(List<EventListener> var1, EventListener var2) {
      int i = 0;

      while (i < var1.size() && var2.G458() <= ((EventListener)var1.get(i)).G458()) {
         i++;
      }

      var1.add(i, var2);
   }

   @Override
   public void unsubscribe(Object var1) {
      this.method1055(this.method1057(var1.getClass(), var1), false);
   }

   @Override
   public void unsubscribe(Class<?> var1) {
      this.method1055(this.method1057(var1, null), true);
   }

   @Override
   public void unsubscribe(EventListener var1) {
      this.method1056(var1, false);
   }

   private void method1055(List<EventListener> var1, boolean var2) {
      for (EventListener eventlistener : var1) {
         this.method1056(eventlistener, var2);
      }
   }

   private void method1056(EventListener var1, boolean var2) {
      List list = this.csevQuG7.get(var1.method357());
      if (list != null) {
         if (var2) {
            if (var1.method358()) {
               list.remove(var1);
            }
         } else {
            list.remove(var1);
         }
      }
   }

   private List<EventListener> method1057(Class<?> var1, Object var2) {
      Function function = var3x -> {
         CopyOnWriteArrayList copyonwritearraylist = new CopyOnWriteArrayList();
         this.method1058(copyonwritearraylist, var1, var2);
         return copyonwritearraylist;
      };
      if (var2 == null) {
         return this.druFBPv5u.computeIfAbsent(var1, var2x -> {
            CopyOnWriteArrayList copyonwritearraylist = new CopyOnWriteArrayList();
            this.method1058(copyonwritearraylist, var1, null);
            return copyonwritearraylist;
         });
      }

      for (Object object : this.tbZ8IW4Z4.keySet()) {
         if (object == var2) {
            return this.tbZ8IW4Z4.get(var2);
         }
      }

      List list = (List)function.apply(var2);
      this.tbZ8IW4Z4.put(var2, list);
      return list;
   }

   private void method1058(List<EventListener> var1, Class<?> var2, Object var3) {
      for (Method method : var2.getDeclaredMethods()) {
         if (this.method1059(method)) {
            var1.add(new LambdaListener(this.method1060(var2), var2, var3, method));
         }
      }

      if (var2.getSuperclass() != null) {
         this.method1058(var1, var2.getSuperclass(), var3);
      }
   }

   private boolean method1059(Method var1) {
      if (!var1.isAnnotationPresent(EventHandler.class)) {
         return false;
      }

      if (var1.getReturnType() != void.class) {
         return false;
      }

      if (var1.getParameterCount() != 1) {
         return false;
      }

      boolean flag;
      if (!var1.getParameters()[0].getType().isPrimitive()) {
         flag = true;
      } else {
         flag = false;
      }

      return flag;
   }

   private LambdaListener.Factory method1060(Class<?> var1) {
      synchronized (this.h9D0vG) {
         Iterator iterator = this.h9D0vG.iterator();
         if (iterator.hasNext()) {
            EventBus.LambdaFactoryInfo eventbus$lambdafactoryinfo = (EventBus.LambdaFactoryInfo)iterator.next();
            return eventbus$lambdafactoryinfo.factory;
         }
      }

      throw new MissingListenerFactoryException(var1);
   }

   private record LambdaFactoryInfo(LambdaListener.Factory factory) {
   }
}
