import java.util.Scanner;
public class Distance {
    public static void main (String [] args)
    {
        Scanner scan = new Scanner (System.in);
        System.out.print("Enter the coordinates (x1,y1)  x1=");
            double x1 = scan.nextDouble();
        System.out.print("y1=");
            double y1 = scan.nextDouble();
        System.out.print("Enter the coordinates (x2,y2)  x2=");
            double x2 = scan.nextDouble();
        System.out.print("y2 =");
            double y2 = scan.nextDouble();

        double distance = Math.sqrt(Math.pow(x2 - x1, 2)+Math.pow(y2 - y1, 2));
        System.out.println("The distance between the two points is: "+distance);

        scan.close();

    }
}
