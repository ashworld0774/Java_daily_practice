import java.util.Scanner;

public class ATM_System {
    public static void main(String [] args)
    {
        Scanner sc = new Scanner (System.in);
        double balance = 20000;

        System.out.println("===============ATM System================");
        System.out.println("1. Withdraw \n2. Deposit \n3. Check Balance \n4. Exit");
        System.out.print("Enter your choice: ");
        int c = sc.nextInt();

        switch(c)
        {
            case 1:
                System.out.print("Enter the amount to withdraw: ");
                double amt = sc.nextDouble();
                balance = balance - amt;
                System.out.println("Withdraw successful! your current balance is Rs. "+balance);
                break;
            case 2:
                System.out.print("Enter the amount to deposit: ");
                amt = sc.nextDouble();
                balance = balance + amt;
                System.out.println("Deposit successful! your current balance is Rs. "+balance);
                break;
            case 3:
                System.out.print("Your current balance is Rs. "+balance);
                break;
            case 4:
                System.out.print("Thank you !");
                break;
            default:
                System.out.println("Invalid choice, Try again");
        }

        sc.close();
    }
}
