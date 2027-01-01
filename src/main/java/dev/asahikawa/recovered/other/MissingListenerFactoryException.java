package dev.asahikawa.recovered.other;

public class MissingListenerFactoryException extends RuntimeException {
   public MissingListenerFactoryException(Class<?> var1) {
      super("No registered lambda listener for '" + var1.getName() + "'.");
   }
}
