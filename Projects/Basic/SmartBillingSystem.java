import java.util.Scanner;
public class SmartBillingSystem {

    //this is for calculating total price
    private static double calculateTotal(double[] prices, int[] qty, int products){
        double total = 0;
        for(int i=0; i < products; i++){
            total += prices[i]*qty[i];
        }        
        return total;
    }
    
    //this is for applying discounts
    private static double applyDiscount(double subtotal) {

    double discountRate;

    if (subtotal >= 10000) {
        discountRate = 15;
    }
    else if (subtotal >= 5000) {
        discountRate = 10;
    }
    else if (subtotal >= 1000) {
        discountRate = 5;
    }
    else {
        discountRate = 0;
    }

    double discount = (subtotal * discountRate) / 100;

    return discount;
}

    //calculate GST
    private static double calculateGST(double discountedTotal) {

        double gstRate = 18;

        double gst = (discountedTotal * gstRate) / 100;

        return gst;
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

    //apply discount
    double discount = applyDiscount(subtotal);
    double discountTotal = subtotal - discount;

    //GST calculation
    double gst = calculateGST(discountTotal);
    double finalAmount = discountTotal+gst;

        System.out.println("\n==================================================");
        System.out.println("                    BILL SUMMARY");
        System.out.println("==================================================");

        System.out.printf("Subtotal:              Rs. %.2f%n", subtotal);

        System.out.printf("Discount:              Rs. %.2f%n", discount);

        System.out.printf("Amount After Discount: Rs. %.2f%n", discountTotal);
        
        System.out.printf("GST (18%%):             Rs. %.2f%n", gst);

        System.out.println("------------------------------------------------------");

        System.out.printf("FINAL AMOUNT:          Rs. %.2f%n", finalAmount);

        System.out.println("======================================================");

        sc.close();
    }


    }

