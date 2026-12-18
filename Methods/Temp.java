import java.util.Scanner;

class Temp {

    private static double gettemp(double fr) {
        double C = (fr - 32) * 5 / 9;
        return C;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter the temperature in farenite to convert it into celcius: ");
        double fr = scan.nextDouble();

        double R = gettemp(fr);
        System.out.println("The converted temp into celcius is : " +  R + " degree celcius");
        scan.close();
    }
}