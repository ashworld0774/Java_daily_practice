import java.util.Scanner;

public class BatterySaver {
    public static void main(String [] args)
    {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the battery percentage: ");
        int n = sc.nextInt();

        if (n<20)
            System.out.println("Turn On battery saver mode!");
        else if(n<40)
            System.out.println("Put it on charger");
        else
            System.out.println("sufficient battery");

        sc.close();
    }
}
