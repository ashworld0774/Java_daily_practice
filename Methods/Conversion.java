import java.util.Scanner;

public class Conversion {
    
    private static double getMeter(double k){
        double M = k*1000;
        return M;
    }

    private static double getCentimeter(double M){
        double C = M*100;
        return C;
    }

    private static double getInches(double C){
        double I = C/2.54;
        return I;
    }

    private static double getFeet (double I){
        double F = I/12;
        return F;
    }

    public static void main (String [] args){
        Scanner sc = new Scanner (System.in);

        System.out.println("Enter distance is kilometers: ");
        double K = sc.nextDouble();

        double R = getMeter(K);
        System.out.println("The distance in meters is: " + R);

        R = getCentimeter(R);
        System.out.println("The distance in centimeters is: " + R);

        R = getInches(R);
        System.out.println("The distance in inches is: " + R);

        R = getFeet(R);
        System.out.println("The distance in feet is: " + R);

        sc.close();

    }
}
