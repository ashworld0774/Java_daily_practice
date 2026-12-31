//Create a Smart billing System and generate bill.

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

    //generating bill

private static void generateBill(
        String[] pNames,
        double[] prices,
        int[] qty,
        int n,
        double subtotal,
        double discount,
        double discountedTotal,
        double gst,
        double finalAmount) {

    System.out.println("\n======================================================");
    System.out.println("                    FINAL INVOICE");
    System.out.println("======================================================");

    System.out.printf("%-15s %12s %8s %14s%n",
            "Product", "Price", "Qty", "Total");

    System.out.println("------------------------------------------------------");

    // Display individual product details
    for (int i = 0; i < n; i++) {

        double productTotal = prices[i] * qty[i];

        System.out.printf("%-15s %12.2f %8d %14.2f%n",
                pNames[i], prices[i], qty[i], productTotal);
    }

    System.out.println("------------------------------------------------------");

    System.out.printf("%-30s Rs. %12.2f%n", "Subtotal:", subtotal);

    System.out.printf("%-30s Rs. %12.2f%n", "Discount:", discount);

    System.out.printf("%-30s Rs. %12.2f%n", "After Discount:", discountedTotal);

    System.out.printf("%-30s Rs. %12.2f%n", "GST (18%):", gst);

    System.out.println("------------------------------------------------------");

    System.out.printf("%-30s Rs. %12.2f%n", "FINAL AMOUNT:", finalAmount);

    System.out.println("======================================================");
    System.out.println("             THANK YOU FOR SHOPPING!");
    System.out.println("======================================================");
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

    //Generating final bill
    generateBill(pNames, prices, qty, products,subtotal, discount, discountTotal, gst, finalAmount);

        sc.close();
    }


    }

