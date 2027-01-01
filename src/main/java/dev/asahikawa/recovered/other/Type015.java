package dev.asahikawa.recovered.other;

public class Type015 {
   private static final String O80cci = "gl_FragColor";
   private static final String field_1EdBBr = "fragColor";

   public static String method351(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         if (var0.contains("gl_FragColor")) {
            String s = var0.replace("gl_FragColor", "fragColor");
            var0 = "out vec4 fragColor;\n" + s;
         }

         if (!var0.contains("#version")) {
            String s1 = var0;
            var0 = "#version 330\n" + s1;
         }

         return var0;
      } else {
         return "#version 330\nvoid main() {}";
      }
   }
}
