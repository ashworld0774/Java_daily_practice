import java.util.Scanner;
public class Login_System {
    public static void main (String [] args)
    {
        Scanner sc = new Scanner(System.in);
        String user1 = "aishwarya";
        int pass1 = 1234;

        String user2 = "shruti";
        int pass2 = 2345;

        String user3 = "apurva";
        int pass3 = 3456;
        System.out.println("========== Verify your Login Credentials here ===============");
        System.out.print("Enter the username: ");
        String name = sc.next();
        System.out.print("Enter your password: ");
        int pass = sc.nextInt();

        if (name.equals(user1) && pass == pass1 || name.equals(user2) && pass == pass2 || name.equals(user3) && pass == pass3)
            System.out.println("Access granted! Logged in successfully!");
        else
            System.out.println("Access Denied! Login failed");

        sc.close();

    }
}
