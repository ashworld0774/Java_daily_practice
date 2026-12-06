import java.util.Scanner;
public class Bankingapp {
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        char ch = ' ';
    do{


        int pin = 1234;
        double bal = 45000.0;
        double dailylimit = 20000;
    
        System.out.println("===========Welcome to the Banking App==============");
        System.out.print("Please make the choice \n1. Check Balance \n2.Withdraw Money \n3. Deposit money \n4. Exit \n Enter your choice: ");
        int choice = sc.nextInt();

        System.out.println("====================================================");

        switch(choice)
        {
            case 1: 
                    System.out.println("Your current balance is Rs. "+bal);
                    System.out.println("-------------------------------------------------");
                    System.out.println("Transaction completed successfully !");
                break;
        
            case 2: 
                    System.out.print("To withdraw money please enter your pin first: ");
                    int upin = sc.nextInt();
                    if (upin == pin)
                    {
                        System.out.print("Pin Verified successfully !\nEnter amount to withdraw: ");
                        double amt = sc.nextDouble();
                        if (amt <= dailylimit)
                        {
                            bal = bal - amt;
                            System.out.println("Withdrawal successful! \nAvailable balance is Rs. "+bal);
                            System.out.println("-------------------------------------------------");
                            System.out.println("Transaction completed successfully !");
                        }
                        else
                        {
                            System.out.println("Sorry! the daily limit exceeded!");
                            System.out.println("-------------------------------------------------");
                        }
                    }
                    else
                    {
                        System.out.println("Sorry your entered pin is invalid! Try again!");
                        System.out.println("-------------------------------------------------");
                    }
                break;
            case 3:
                System.out.print("To Deposit money please enter your pin first: ");
                    upin = sc.nextInt();
                    if (upin == pin)
                    {
                        System.out.print("Pin Verified successfully !\nEnter amount to deposit: ");
                        double amt = sc.nextDouble();
                            bal = bal + amt;
                            System.out.println("Amount deposited successfully! \nAvailable balance is Rs. "+bal);
                            System.out.println("-------------------------------------------------");
                            System.out.println("Transaction completed successfully !");
                    }
                    else
                    {
                        System.out.println("Sorry your entered pin is invalid! Try again!");
                        System.out.println("-------------------------------------------------");
                    }
                break;
            case 4:
                System.out.println("Exited...");
                System.out.println("-------------------------------------------------");
                break;
            default:
                System.out.println("Invalid choice!");
                break;
        }
        System.out.println("====================================================");
        System.out.println("Do you want to continue (y/n): ");
        ch = sc.next().charAt(0);
    }
    while(ch == 'Y'|| ch == 'y');
    System.out.println("Thank you .");

    sc.close();
    }
}
