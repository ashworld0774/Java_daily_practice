public class Arithmetic {
    private static double getAdd(double a, double b)
    {
        double A = a+b;
        return A;
    }

    public static double getSubtract(double a, double b){
        double S = a-b;
        return S;
    }

    public static double getMultiply(double a, double b){
        double M = a*b;
        return M;
    }

    public static double getDivide(double a, double b){
        double D = a/b;
        return D;
    }

    public static double getModulus(double a, double b){
        double C = a%b;
        return C;
    }
    public static void main (String [] args){
        double R = getAdd(20.0, 10.0);
        System.out.println("Addition: "+R);

        R = getSubtract(20.0, 10.0);
        System.out.println("Subtraction: "+R);

        R = getMultiply(20.0, 10.0);
        System.out.println("Multiplication: "+R);

        R = getDivide(20.0, 10.0);
        System.out.println("Division: "+R);

        R = getModulus(20.0, 10.0);
        System.out.println("Modulus: "+R);
    }
}
