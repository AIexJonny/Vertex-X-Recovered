package dev.asahikawa.recovered;

public interface EventBusApi {
   void registerLambdaFactory(LambdaListener.Factory var1);

   <T> T post(T var1);

   <T extends Cancellable> T post(T var1);

   void subscribe(Object var1);

   void subscribe(Class<?> var1);

   void subscribe(EventListener var1);

   void unsubscribe(Object var1);

   void unsubscribe(Class<?> var1);

   void unsubscribe(EventListener var1);
}
