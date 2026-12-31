import java.util.Scanner;
public class SmartBillingSystem {
    

    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("======================================================");
        System.out.println("                Smart Billing System");
        System.out.println("======================================================");

        System.out.print("Enter number of products: ");
        int products = sc.nextInt();
        sc.nextLine();
        
        String[] pNames = new String[products];
        double[] prices = new double[products];
        int[] qty = new int[products];

        for(int i = 0; i < products; i++) {

        System.out.println("Enter details of Product " + (i + 1));

        System.out.print("Product Name: ");
        pNames[i] = sc.nextLine();

        System.out.print("Price: ");
        prices[i] = sc.nextDouble();

        System.out.print("Quantity: ");
        qty[i] = sc.nextInt();

        sc.nextLine();
    }
    }
}
