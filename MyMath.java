public class MyMath {
    private MyMath(){}
    public static double PI = find_PI();  //
    public static double E = exp(1);
    private static double find_PI() {
        double piCalc = 0;
        double oddNumber = 1;
        for (int i = 0; i<5000000;i++){    //5 млн итераций
            piCalc = piCalc + 4 / oddNumber;
            oddNumber = oddNumber + 2;
            piCalc = piCalc - 4 / oddNumber;
            oddNumber = oddNumber + 2;
        }
        return piCalc;
    }
    public static double conversion(double x){ //conversion from degrees to radians
        double angleInDeg = x;
        double angleInRad = angleInDeg * PI/180;
        return angleInRad;
    }
    public static double sin(double x) {
        //sin(x) = x^1/1! - x^3/3!+x^5/5!- x^7/7!+...
        double sum = 0;
        if(x == 90)
            return 1;
        else if(x == 180)
            return 0;
        else if(x == 270)
            return -1;
        else if(x == 360)
            return 0;
        x = conversion(x);
        if (x<0){
            System.out.println(x*=-1);
            throw new ArithmeticException("Sine function is not even.");}
        for (int n = 1; n <= 7; n++) {
            int seq = 2*n-1;
            int sign = (int) power(-1, n+1);
            double term = sign * power(x, seq) / factorial(seq);
            sum += term;
        }
        return sum;
    }
    public static double cos(double x) {
        //cos(x) = x^1/1! - x^2/2!+x^4/4!- x^6/6!+...
        double sum = 0;
        if(x == 0) return 1;
        else if(x == 90) return 0;
        else if(x == 180) return -1;
        else if(x == 270) return -1;
        else if(x == 360) return 1;
        x = conversion(x);
        if (x<0){
            throw new ArithmeticException("Cosine function is even.");}
        for (int n = 1; n <= 6; n++) {
            int seq = 2*n;
            int sign = (int) power(-1, n+1);
            double term = sign * power(x, seq) / factorial(seq);
            sum += term;}
        return sum;}
    public static double tg(double x) {
        //tan x = sin x / cos x
        double sinValue = sin(x);
        double cosValue = cos(x);
        double tanValue = sinValue / cosValue;
        if (x == 45) return 1;
        else if (x == 135)  return -1;
        else if (x == 180)  return 0;
        else if (x == 225)  return -1;
        else if (x == 315)  return -1;
        else if (x == 360)  return 0;
        x = conversion(x);
        if (cosValue == 0)
            throw new ArithmeticException("Tangent function is not exist.");
        return tanValue;
    }
    public static double ctg(double x) {
        //ctan x = cos x / sin x
        double sinValue = sin(x);
        double cosValue = cos(x);
        double ctanValue = cosValue / sinValue;
        if (x == 45) return 1;
        else if (x == 90)  return 0;
        else if (x == 135)  return -1;
        else if (x == 225)  return 1;
        else if (x == 270)  return 0;
        else if (x == 360)  return 0;
        x = conversion(x);
        if (sinValue == 0)
            throw new ArithmeticException("Cotangent function is not exist.");
        return ctanValue;
    }
    public static long factorial(double x) {
        if (x<0){
            throw new ArithmeticException("factorial of negative number cannot be found");}
        if (x == 0){
            return 1;}
        long res = 1;
        for(int i = 1; i<=x;i++){
            res *= i;}
        return res;

    }
    public static double exp(int x) {
        int n = 10;
        double sum = 0;
        for (int i = 0; i <= n; i++) {
            sum += 1.0 / factorial(i);
        }
        return sum;
    }
    // sin, cos, exp, tan, ctg: Taylor Series
    public static double power(double a, double b) {
        if(a == 0 && b == 0)
            throw new ArithmeticException("Params cannot be zero");
        double res = 1;
        for(int i = 0; i < b; i++)
            res *= a;
        return res;
    }
    public static double sqrt(int x) {
        if (x < 0)
            throw new ArithmeticException("Square root is not exist.");
        double y = x;
        double z = (y + (x / y)) / 2;
        while (Math.abs(y - z) >= 0.00001) {
            y = z;
            z = (y + (x / y)) / 2;
        }
        return z;
    }
    public static void main(String[] args){       //TestMain
        System.out.println("Irrational numbers are pi and e.They are equal "+PI+" and e is: "+E+".");
        System.out.println("Sin(90) = "+sin(90));   //return 1;
        System.out.println("Cos(30) = "+cos(30));  //Math.sqrt(3)/2;
        System.out.println("Tan(60) = "+tg(60));   //Math.sqrt(3);
        System.out.println("Ctg(90) = "+ctg(90)); // returns 0;
        System.out.println("factorial of six is equal to "+factorial(6)); //return 720;
        System.out.println("Square root of 25 is equal to "+sqrt(25)); //return 5.0;
        System.out.println("2 in 3 power is equal to "+power(2,3)); //return 8.0;

    }
}