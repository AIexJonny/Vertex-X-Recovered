package dev.asahikawa.recovered;

public enum Easing {
   Linear {
      @Override
      public double ease(double var1) {
         return var1;
      }
   },
   SineOut {
      @Override
      public double ease(double var1) {
         return Math.sin(var1 * Math.PI / 2.0);
      }
   },
   SineInOut {
      @Override
      public double ease(double var1) {
         return -(Math.cos(Math.PI * var1) - 1.0) / 2.0;
      }
   },
   CubicIn {
      @Override
      public double ease(double var1) {
         return Math.pow(var1, 3.0);
      }
   },
   CubicOut {
      @Override
      public double ease(double var1) {
         return 1.0 - Math.pow(1.0 - var1, 3.0);
      }
   },
   CubicInOut {
      @Override
      public double ease(double var1) {
         return var1 < 0.5 ? 4.0 * Math.pow(var1, 3.0) : 1.0 - Math.pow(-2.0 * var1 + 2.0, 3.0) / 2.0;
      }
   },
   QuadIn {
      @Override
      public double ease(double var1) {
         return Math.pow(var1, 2.0);
      }
   },
   QuadOut {
      @Override
      public double ease(double var1) {
         return 1.0 - (1.0 - var1) * (1.0 - var1);
      }
   },
   QuadInOut {
      @Override
      public double ease(double var1) {
         return var1 < 0.5 ? 8.0 * Math.pow(var1, 4.0) : 1.0 - Math.pow(-2.0 * var1 + 2.0, 4.0) / 2.0;
      }
   },
   QuartIn {
      @Override
      public double ease(double var1) {
         return Math.pow(var1, 4.0);
      }
   },
   QuartOut {
      @Override
      public double ease(double var1) {
         return 1.0 - Math.pow(1.0 - var1, 4.0);
      }
   },
   QuartInOut {
      @Override
      public double ease(double var1) {
         return var1 < 0.5 ? 8.0 * Math.pow(var1, 4.0) : 1.0 - Math.pow(-2.0 * var1 + 2.0, 4.0) / 2.0;
      }
   },
   QuintIn {
      @Override
      public double ease(double var1) {
         return Math.pow(var1, 5.0);
      }
   },
   QuintOut {
      @Override
      public double ease(double var1) {
         return 1.0 - Math.pow(1.0 - var1, 5.0);
      }
   },
   QuintInOut {
      @Override
      public double ease(double var1) {
         return var1 < 0.5 ? 16.0 * Math.pow(var1, 5.0) : 1.0 - Math.pow(-2.0 * var1 + 2.0, 5.0) / 2.0;
      }
   },
   CircIn {
      @Override
      public double ease(double var1) {
         return 1.0 - Math.sqrt(1.0 - Math.pow(var1, 2.0));
      }
   },
   CircOut {
      @Override
      public double ease(double var1) {
         return Math.sqrt(1.0 - Math.pow(var1 - 1.0, 2.0));
      }
   },
   CircInOut {
      @Override
      public double ease(double var1) {
         return var1 < 0.5 ? (1.0 - Math.sqrt(1.0 - Math.pow(2.0 * var1, 2.0))) / 2.0 : (Math.sqrt(1.0 - Math.pow(-2.0 * var1 + 2.0, 2.0)) + 1.0) / 2.0;
      }
   },
   Expo {
      @Override
      public double ease(double var1) {
         return var1 == 0.0
            ? 0.0
            : (var1 == 1.0 ? 1.0 : (var1 < 0.5 ? Math.pow(2.0, 20.0 * var1 - 10.0) / 2.0 : (2.0 - Math.pow(2.0, -20.0 * var1 + 10.0)) / 2.0));
      }
   },
   BackOut {
      @Override
      public double ease(double var1) {
         double d0 = 1.70158;
         double d1 = d0 + 1.0;
         return 1.0 + d1 * Math.pow(var1 - 1.0, 3.0) + d0 * Math.pow(var1 - 1.0, 2.0);
      }
   },
   BackInOut {
      @Override
      public double ease(double var1) {
         return var1 < 0.5
            ? Math.pow(2.0 * var1, 2.0) * (7.189819 * var1 - 2.5949095) / 2.0
            : (Math.pow(2.0 * var1 - 2.0, 2.0) * (3.5949095 * (var1 * 2.0 - 2.0) + 2.5949095) + 2.0) / 2.0;
      }
   },
   Bounce {
      @Override
      public double ease(double var1) {
         if (var1 < 0.36363636363636365) {
            return 7.5625 * var1 * var1;
         } else if (var1 < 0.7272727272727273) {
            double d2;
            return 7.5625 * (d2 = var1 - 0.5454545454545454) * d2 + 0.75;
         } else {
            double d0;
            double d1;
            return var1 < 0.9090909090909091
               ? 7.5625 * (d0 = var1 - 0.8181818181818182) * d0 + 0.9375
               : 7.5625 * (d1 = var1 - 0.9545454545454546) * d1 + 0.984375;
         }
      }
   };

   public abstract double ease(double var1);
}
