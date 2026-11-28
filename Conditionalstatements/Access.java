import java.util.Scanner;

public class Access {
    public static void main(String [] args)
    {
        Scanner sc = new Scanner (System.in);

        String name = "Aishwarya";
        int pass = 12345;

        System.out.print("Enter the username: ");
        String n = sc.next();

        System.out.print("Enter the password: ");
        int p = sc.nextInt();


        if (n.equals(name) && p == pass)
            System.out.println("Access Granted");
        else
            System.out.println("Access Denied");

        sc.close();
    }
}
