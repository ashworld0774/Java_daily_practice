/*2. Smart Vending Machine
Develop a vending machine application.
Requirements:
Display multiple products with prices.
Allow product selection.
Check product availability.
Accept payment from customers.
Calculate remaining balance.
Update product stock.
Handle insufficient payment.
 */
import java.util.Scanner;
public class SmartVendingMachine {
    public static void main (String [] args){
        Scanner sc = new Scanner (System.in);

        System.out.println("=========================================================");
        System.out.println("|            Welcome to Smart Vending Machine           |");
        System.out.println("=========================================================");
        System.out.println("Hello! What do you like to have?");
        System.out.println("1.Beverages    2.Wrafers   3.Chocolates    4.Instantfoods");
        System.out.print("Please Enter your choice: ");
        int ch = sc.nextInt();

        System.out.println("---------------------------------------------------------");

        switch (ch){
            case 1:
                System.out.println("You have chose Beverages, here are the available options: \n1.Appy Fizz \n2.RedBull \n3.Monster \n4.Sprite \n5.Nestle Cold Coffee");
                int op = sc.nextInt();

                switch(op){
                    case 1:
                        System.out.println("You chose Appy fizz cost Rs.45 \nPlease enter quantity: ");
                        int qty = sc.nextInt();
                        int tprice = 45*qty;
                        System.out.println("ohk! you total bill amount is Rs. "+tprice);
                        break;

                    case 2:
                        System.out.println("You chose RedBull cost Rs.120 \nPlease enter quantity: ");
                        qty = sc.nextInt();
                        tprice = 120*qty;
                        System.out.println("ohk! you total bill amount is Rs. "+tprice);
                        break;

                    case 3:
                        System.out.println("You chose Monster cost Rs.180 \nPlease enter quantity: ");
                        qty = sc.nextInt();
                        tprice = 180*qty;
                        System.out.println("ohk! you total bill amount is Rs. "+tprice);
                        break;
                    
                    case 4:
                        System.out.println("You chose Sprite cost Rs.60 \nPlease enter quantity: ");
                        qty = sc.nextInt();
                        tprice = 60*qty;
                        System.out.println("ohk! you total bill amount is Rs. "+tprice);
                        break;

                    case 5:
                        System.out.println("You chose Nestle Cold Coffee cost Rs.85 \nPlease enter quantity: ");
                        qty = sc.nextInt();
                        tprice = 85*qty;
                        System.out.println("ohk! you total bill amount is Rs. "+tprice);
                        break;

                    default:
                        System.out.println("OOps! You have made invalid choice, please try again later!");

                }
            case 2: 
                System.out.println("You have chose Wrafers, here are the available options: \n1.Lays Chips\n2.Haldiram Mixture \n3.Dornitos \n4.Korean BBQ \n5.Too Yum");
                op = sc.nextInt();

                switch(op){
                    case 1:
                        System.out.println("You chose Lays Chips cost Rs.30 \nPlease enter quantity: ");
                        int qty = sc.nextInt();
                        int tprice = 30*qty;
                        System.out.println("ohk! you total bill amount is Rs. "+tprice);
                        break;

                    case 2:
                        System.out.println("You chose Haldiram Mixture cost Rs.30 \nPlease enter quantity: ");
                        qty = sc.nextInt();
                        tprice = 30*qty;
                        System.out.println("ohk! you total bill amount is Rs. "+tprice);
                        break;

                    case 3:
                        System.out.println("You chose Dornitos cost Rs.50 \nPlease enter quantity: ");
                        qty = sc.nextInt();
                        tprice = 50*qty;
                        System.out.println("ohk! you total bill amount is Rs. "+tprice);
                        break;
                    
                    case 4:
                        System.out.println("You chose Korean BBQ cost Rs.35 \nPlease enter quantity: ");
                        qty = sc.nextInt();
                        tprice = 35*qty;
                        System.out.println("ohk! you total bill amount is Rs. "+tprice);
                        break;

                    case 5:
                        System.out.println("You chose Too Yum cost Rs.50 \nPlease enter quantity: ");
                        qty = sc.nextInt();
                        tprice = 50*qty;
                        System.out.println("ohk! you total bill amount is Rs. "+tprice);
                        break;

                    default:
                        System.out.println("OOps! You have made invalid choice, please try again later!");

                }
            case 3: 
                System.out.println("You have chose Chocolates, here are the available options: \n1.Amul DarkChocolate \n2.Bournvillae \n3.Kitkat \n4.Dairymilk \n5.Crispello");
                op = sc.nextInt();

                switch(op){
                    case 1:
                        System.out.println("You chose Amul DarkChocolate cost Rs.100 \nPlease enter quantity: ");
                        int qty = sc.nextInt();
                        int tprice = 100*qty;
                        System.out.println("ohk! you total bill amount is Rs. "+tprice);
                        break;

                    case 2:
                        System.out.println("You chose Bournvillae cost Rs.135 \nPlease enter quantity: ");
                        qty = sc.nextInt();
                        tprice = 135*qty;
                        System.out.println("ohk! you total bill amount is Rs. "+tprice);
                        break;

                    case 3:
                        System.out.println("You chose Kitkat cost Rs.185 \nPlease enter quantity: ");
                        qty = sc.nextInt();
                        tprice = 185*qty;
                        System.out.println("ohk! you total bill amount is Rs. "+tprice);
                        break;
                    
                    case 4:
                        System.out.println("You chose DairyMilk cost Rs.85 \nPlease enter quantity: ");
                        qty = sc.nextInt();
                        tprice = 85*qty;
                        System.out.println("ohk! you total bill amount is Rs. "+tprice);
                        break;

                    case 5:
                        System.out.println("You chose Crispello cost Rs.50 \nPlease enter quantity: ");
                        qty = sc.nextInt();
                        tprice = 50*qty;
                        System.out.println("ohk! you total bill amount is Rs. "+tprice);
                        break;

                    default:
                        System.out.println("OOps! You have made invalid choice, please try again later!");

                }

            case 4:
                System.out.println("You have chose Instantfoods, here are the available options: \n1.InstantNoodles \n2.2minSoup \n3.QuickRiceBowl");
                op = sc.nextInt();

                switch(op){
                    case 1:
                        System.out.println("You chose Instant Noodles cost Rs.250 \nPlease enter quantity: ");
                        int qty = sc.nextInt();
                        int tprice = 250*qty;
                        System.out.println("ohk! you total bill amount is Rs. "+tprice);
                        break;

                    case 2:
                        System.out.println("You chose 2minSoup cost Rs.120 \nPlease enter quantity: ");
                        qty = sc.nextInt();
                        tprice = 120*qty;
                        System.out.println("ohk! you total bill amount is Rs. "+tprice);
                        break;

                    case 3:
                        System.out.println("You chose QuickRiceBowl cost Rs.280 \nPlease enter quantity: ");
                        qty = sc.nextInt();
                        tprice = 280*qty;
                        System.out.println("ohk! you total bill amount is Rs. "+tprice);
                        break;

                    default:
                        System.out.println("OOps! You have made invalid choice, please try again later!");

                }
            default:
                System.out.println("OOps! You have made invalid choice, please try again later!");
            }       
    }
}
