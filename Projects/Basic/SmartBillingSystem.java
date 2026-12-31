import java.util.Scanner;
public class SmartBillingSystem {

    private static double calculateTotal(double[] prices, int[] qty, int products){
        double total = 0;
        for(int i=0; i < products; i++){
            total += prices[i]*qty[i];
        }        
        return total;
    }
    

    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);

        //input system for no.of products and other details
        System.out.println("======================================================");
        System.out.println("                Smart Billing System");
        System.out.println("======================================================");

        System.out.print("Enter number of products: ");
        int products = sc.nextInt();
        sc.nextLine();

        String[] pNames = new String[products];
        double[] prices = new double[products];
        int[] qty = new int[products];

        //for getting details about each product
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

    //calculate total
    double subtotal = calculateTotal(prices, qty, products);

        System.out.println("\n==================================================");
        System.out.println("                    BILL SUMMARY");
        System.out.println("==================================================");

        System.out.println("Subtotal: Rs. " + subtotal);

        sc.close();
    }


    }

