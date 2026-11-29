import java.util.Scanner;

public class Bill_System {
    public static void main(String [] args)
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("===========ELectricity bill System (Slab rate) ================");
        System.out.print("Enter the number of units: ");
        int unit = sc.nextInt();
        double bill;

        if (unit>=0 && unit<=100)
            bill = unit*2;
        else if (unit>=101 && unit<=200)
            bill = 200+((unit-100)*3);
        else if (unit>=201 && unit <=300)
            bill = 200+300+((unit-200)*4);
        else if (unit>=301 && unit<=400)
            bill = 900+((unit-100)*4);
        else
            bill = 1300+((unit-400)*5);

        System.out.println("Your total amount of bill is Rs. "+bill);

        sc.close();
        }
}
