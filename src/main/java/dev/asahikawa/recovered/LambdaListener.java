package dev.asahikawa.recovered;

import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.function.Consumer;

public class LambdaListener implements EventListener {
   private static Method field_4Pft;
   private final Class<?> IF74PU;
   private final boolean yxEkz39K;
   private final int DQl4lrJ;
   private Consumer<Object> IodD;

   public LambdaListener(LambdaListener.Factory var1, Class<?> var2, Object var3, Method var4) {
      this.IF74PU = var4.getParameters()[0].getType();
      this.yxEkz39K = Modifier.isStatic(var4.getModifiers());
      this.DQl4lrJ = var4.getAnnotation(EventHandler.class).priority();

      try {
         String s = var4.getName();
         Lookup lookup = var1.create(field_4Pft, var2);
         MethodType methodtype1 = MethodType.methodType(void.class, var4.getParameters()[0].getType());
         MethodType methodtype;
         MethodHandle methodhandle;
         if (this.yxEkz39K) {
            methodhandle = lookup.findStatic(var2, s, methodtype1);
            methodtype = MethodType.methodType(Consumer.class);
         } else {
            methodhandle = lookup.findVirtual(var2, s, methodtype1);
            methodtype = MethodType.methodType(Consumer.class, var2);
         }

         MethodHandle methodhandle1 = LambdaMetafactory.metafactory(
               lookup, "accept", methodtype, MethodType.methodType(void.class, Object.class), methodhandle, methodtype1
            )
            .getTarget();
         this.IodD = (Consumer<Object>)(this.yxEkz39K ? (Object)methodhandle1.invoke() : (Object)methodhandle1.invoke((Object)var3));
      } catch (Throwable throwable) {
         throwable.printStackTrace();
      }
   }

   @Override
   public void method356(Object var1) {
      this.IodD.accept(var1);
   }

   @Override
   public Class<?> method357() {
      return this.IF74PU;
   }

   @Override
   public int G458() {
      return this.DQl4lrJ;
   }

   @Override
   public boolean method358() {
      return this.yxEkz39K;
   }

   static {
      try {
         field_4Pft = MethodHandles.class.getDeclaredMethod("privateLookupIn", Class.class, Lookup.class);
      } catch (NoSuchMethodException nosuchmethodexception) {
         nosuchmethodexception.printStackTrace();
      }
   }

   public interface Factory {
      Lookup create(Method var1, Class<?> var2) throws InvocationTargetException, IllegalAccessException;
   }
}
