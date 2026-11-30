
import java.util.Scanner;

public class IncomeTax_System {
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("===========Income Tax System (Slab rate) ================");
        System.out.print("Enter the annual salary : ");
        int sal = sc.nextInt();
        double tax, finalSal;

        if (sal >= 0 && sal <= 150000)
            tax = 0;

        else if (sal <= 300000)
            tax = sal * 0.05;

        else if (sal <= 500000)
            tax = sal * 0.10;

        else if (sal > 500000)
            tax = sal * 0.20;

        else
        {
            System.out.println("Invalid Salary!");
            sc.close();
            return;
        }

        finalSal = sal - tax;

        System.out.println("Annual Salary : " + sal);
        System.out.println("Income Tax    : " + tax);
        System.out.println("Final Salary  : " + finalSal);

        sc.close();
    }
}
