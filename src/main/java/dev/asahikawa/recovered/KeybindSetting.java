package dev.asahikawa.recovered;

import java.lang.reflect.Field;
import java.util.function.BooleanSupplier;
import org.lwjgl.glfw.GLFW;

public class KeybindSetting extends Setting {
   private final int defaultKey;
   public boolean field_7FYb = false;
   private int key;
   private boolean field_2mP7v1nz6 = false;
   private boolean field_45XP = false;

   public KeybindSetting(String var1, int var2) {
      super(var1);
      this.defaultKey = var2;
      this.key = var2;
   }

   public KeybindSetting(String var1, int var2, BooleanSupplier var3) {
      super(var1, var3);
      this.defaultKey = var2;
      this.key = var2;
   }

   public int getKey() {
      return this.key;
   }

   public void setKey(int var1) {
      this.key = var1;
   }

   public String getKeyName() {
      if (this.key == -1) {
         return "None";
      }

      if (this.key < -1) {
         int i = Math.abs(this.key) - 1;
         return "Mouse" + i;
      }

      String s = this.key > 0 ? GLFW.glfwGetKeyName(this.key, GLFW.glfwGetKeyScancode(this.key)) : "None";
      if (s == null) {
         try {
            for (Field field : GLFW.class.getDeclaredFields()) {
               if (field.getName().startsWith("GLFW_KEY_") && (Integer)field.get(null) == this.key) {
                  String s1 = field.getName().substring("GLFW_KEY_".length());
                  String s4 = s1.substring(0, 1).toUpperCase();
                  String s3 = s1.substring(1).toLowerCase();
                  String s2 = s4;
                  s = s2 + s3;
               }
            }
         } catch (Exception exception) {
            s = "None";
         }
      }

      if (s == null) {
         int j = this.key;
         return "Unknown " + j;
      } else {
         return s.toUpperCase();
      }
   }

   public boolean method1797() {
      return this.field_2mP7v1nz6;
   }

   public void fre9(boolean var1) {
      this.field_2mP7v1nz6 = var1;
   }

   public boolean q3q0nmpF7() {
      return this.field_45XP;
   }

   public void method1798(boolean var1) {
      this.field_45XP = var1;
   }

   public int getDefaultKey() {
      return this.defaultKey;
   }
}
