
import java.util.Scanner;
class ProfitLoss {

    private static double getCostprice(double sp, double pr) {
        double cp = (sp-pr)/15;
        return cp;
    }
public static void main(String [] args){
        Scanner scan = new Scanner(System.in);

            System.out.println("Enter the selling price of 15 items and profit earned: ");
            double sp = scan.nextDouble();
            double pr = scan.nextDouble();

            double R =getCostprice(sp, pr);
            System.out.println("The Cost Price of each item: " +R);

            scan.close();
            }
}
