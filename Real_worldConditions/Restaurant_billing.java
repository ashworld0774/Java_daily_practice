import java.util.Scanner;
public class Restaurant_billing {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double price = 0, total;

        System.out.println("==================================");
        System.out.println("       WELCOME TO OUR RESTAURANT");
        System.out.println("==================================");

        System.out.println("             MENU");
        System.out.println("----------------------------------");
        System.out.println("  1. Pizza       - Rs. 200");
        System.out.println("  2. Burger      - Rs. 100");
        System.out.println("  3. Sandwich    - Rs. 80");
        System.out.println("  4. Pasta       - Rs. 150");
        System.out.println("----------------------------------");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch(choice) {

            case 1:
                price = 200;
                System.out.println("You selected Pizza");
                break;

            case 2:
                price = 100;
                System.out.println("You selected Burger");
                break;

            case 3:
                price = 80;
                System.out.println("You selected Sandwich");
                break;

            case 4:
                price = 150;
                System.out.println("You selected Pasta");
                break;

            default:
                System.out.println("Invalid Choice!");
        }

        if(choice >= 1 && choice <= 4) {

            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();

            total = price * quantity;

            System.out.println("----------------------------------");
            System.out.println("          RESTAURANT BILL");
            System.out.println("----------------------------------");
            System.out.println("Price per item  : Rs. " + price);
            System.out.println("Quantity        : " + quantity);
            System.out.println("----------------------------------");
            System.out.println("Total Amount    : Rs. " + total);
            System.out.println("==================================");
            System.out.println("       THANK YOU! VISIT AGAIN");
            System.out.println("==================================");
        }

        sc.close();
    }
}

