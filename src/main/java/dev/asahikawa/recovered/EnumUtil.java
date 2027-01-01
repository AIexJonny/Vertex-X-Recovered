package dev.asahikawa.recovered;

public class EnumUtil {
   public static int method1017(Enum<?> var0) {
      for (int i = 0; i < ((Enum[])var0.getDeclaringClass().getEnumConstants()).length; i++) {
         Enum oenum = ((Enum[])var0.getDeclaringClass().getEnumConstants())[i];
         if (oenum.name().equalsIgnoreCase(var0.name())) {
            return i;
         }
      }

      return -1;
   }

   public static Enum<?> method1018(Enum<?> var0) {
      int i = method1017(var0);

      for (int j = 0; j < ((Enum[])var0.getDeclaringClass().getEnumConstants()).length; j++) {
         if (j == i + 1) {
            return ((Enum[])var0.getDeclaringClass().getEnumConstants())[j];
         }
      }

      return ((Enum[])var0.getDeclaringClass().getEnumConstants())[0];
   }

   public Enum<?> method1019(Enum<?> var1, String var2) {
      try {
         for (int i = 0; i < ((Enum[])var1.getDeclaringClass().getEnumConstants()).length; i++) {
            Enum oenum = ((Enum[])var1.getDeclaringClass().getEnumConstants())[i];
            if (oenum.name().equalsIgnoreCase(var2)) {
               return oenum;
            }
         }

         return null;
      } catch (IllegalArgumentException illegalargumentexception) {
         return null;
      }
   }
}
