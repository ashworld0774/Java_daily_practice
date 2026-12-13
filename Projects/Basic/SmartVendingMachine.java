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

        //Stock of products
        int appyfizzStock = 5, spriteStock = 5, monsterStock = 5;
        int laysStock = 5, doritosStock =5, puffcornStock = 5;
        int darkchocolateStock = 5, kitkatStock = 5, dairymilkStock = 5; 
        int maggiStock = 5, vegsoupStock = 5, noodlesStock =5;

        char a = ' ';
        //outer loop for next customer
        do{

        int item = 0, quantity; 
        int price = 0;
        int totalItem;
        int totalBill =0; 
        int payment, balance;

        //purchased quantity
        int appyfizzSold = 0, spriteSold = 0, monsterSold = 0;
        int laysSold = 0, doritosSold = 0, puffcornSold = 0;
        int darkchocolateSold = 0, kitkatSold = 0, dairymilkSold = 0; 
        int maggiSold = 0, vegsoupSold = 0, noodlesSold =0;

        char ch = ' ';

        price = 0;

        System.out.println("=========================================================");
        System.out.println("|            Welcome to Smart Vending Machine           |");
        System.out.println("=========================================================");

        //inner loop for multiple purchase by same customer
        do{
        System.out.println("Hello! What do you like to have?");
        System.out.println("1.Beverages    2.Wrafers   3.Chocolates    4.Instantfoods");
        System.out.print("Please Enter your choice: ");
        int op = sc.nextInt();

        System.out.println("---------------------------------------------------------");
        price = 0;

        switch (op){

            case 1:
                System.out.println("\n------Beverages------------");
                System.out.println("1.Appy Fizz - Rs. 45 (Stock: "+appyfizzStock+")");
                System.out.println("2.Sprite - Rs. 60 (Stock: "+spriteStock+")");
                System.out.println("3.Monster - Rs. 180 (Stock: "+monsterStock+")");
                
                System.out.print("Select item: ");
                item = sc.nextInt();

                switch(item){
                    case 1:
                        price = 45; 
                        if (appyfizzStock == 0){
                            System.out.println("opps! Its out of stock");
                            price = 0; 
                        }   
                        break;

                    case 2:
                        price = 60; 
                        if (spriteStock == 0){
                            System.out.println("opps! Its out of stock");
                        price = 0; 
                        }   
                        break;

                    case 3:
                        price = 180; 
                        if (monsterStock == 0){
                            System.out.println("opps! Its out of stock");
                        price = 0; 
                        }   
                        break;
                    
                    default:
                        System.out.println("OOps! You have made invalid choice, please try again later!");
                }
                break;

            case 2:
                System.out.println("\n------Wrafers------------");
                System.out.println("1.Lays - Rs. 30 (Stock: "+laysStock+")");
                System.out.println("2.Doritos - Rs. 50 (Stock: "+doritosStock+")");
                System.out.println("3.Puffcorn - Rs. 30 (Stock: "+puffcornStock+")");
                
                System.out.print("Select item: ");
                item = sc.nextInt();

                switch(item){
                    case 1:
                        price = 30; 
                        if (laysStock == 0){
                            System.out.println("opps! Its out of stock");
                        price = 0;
                        }    
                        break;

                    case 2:
                        price = 50; 
                        if (doritosStock == 0){
                            System.out.println("opps! Its out of stock");
                        price = 0; 
                        }   
                        break;

                    case 3:
                        price = 30;
                        if (puffcornStock == 0){
                            System.out.println("opps! Its out of stock");
                        price = 0;
                    }    
                        break;
                    
                    default:
                        System.out.println("OOps! You have made invalid choice, please try again later!");
                }
                break; 

            case 3: 
                System.out.println("\n------Chocolates-----------");
                System.out.println("1.DarkChocolate - Rs. 120 (Stock: "+darkchocolateStock+")");
                System.out.println("2.Kitkat - Rs. 50 (Stock: "+kitkatStock+")");
                System.out.println("3.DairyMilk - Rs. 80 (Stock: "+dairymilkStock+")");
                
                System.out.print("Select item: ");
                item = sc.nextInt();

                switch(item){
                    case 1:
                        price = 120; 
                        if (darkchocolateStock == 0){
                            System.out.println("opps! Its out of stock");
                        price = 0;    
                        }
                        break;

                    case 2:
                        price = 50; 
                        if (kitkatStock == 0){
                            System.out.println("opps! Its out of stock");
                        price = 0; 
                        }   
                        break;

                    case 3:
                        price = 80; 
                        if (dairymilkStock == 0){
                            System.out.println("opps! Its out of stock");
                        price = 0;
                        }    
                        break;
                    
                    default:
                        System.out.println("OOps! You have made invalid choice, please try again later!");
                }
                break; 

            case 4:
                System.out.println("\n------InstantFoods-----------");
                System.out.println("1.Maggi - Rs.230 (Stock: "+maggiStock+")");
                System.out.println("2.VegSoup - Rs. 150 (Stock: "+vegsoupStock+")");
                System.out.println("3.Noodles - Rs. 340 (Stock: "+noodlesStock+")");
                
                System.out.print("Select item: ");
                item = sc.nextInt();

                switch(item){
                    case 1:
                        price = 230; 
                        if (maggiStock == 0){
                            System.out.println("opps! Its out of stock");
                        price = 0;  
                        }  
                        break;

                    case 2:
                        price = 150; 
                        if (vegsoupStock == 0){
                            System.out.println("opps! Its out of stock");
                        price = 0;
                        }    
                        break;

                    case 3:
                        price = 340; 
                        if (noodlesStock == 0){
                            System.out.println("opps! Its out of stock");
                        price = 0;    
                        }
                        break;
                    
                    default:
                        System.out.println("OOps! You have made invalid choice, please try again later!");
                        break;
                    }
                break;
            default:
                System.out.println("Invalid category! Please select between 1 and 4.");
            }
                        
        //process purchase only if product is selected properly    
        if(price > 0){
            System.out.println("Price: Rs." + price);

            System.out.print("Enter Quantity: ");
            quantity = sc.nextInt();

            int availableStock = 0;

            switch (op){
                case 1:
                    switch (item){
                        case 1:
                            availableStock = appyfizzStock;
                            break;
                        case 2:
                            availableStock = spriteStock;
                            break;
                        case 3:
                            availableStock = monsterStock;
                            break;
                    }
                        break;
                case 2:
                    switch (item){
                        case 1:
                            availableStock = laysStock;
                            break;
                        case 2:
                            availableStock = doritosStock;
                            break;
                        case 3:
                            availableStock = puffcornStock;
                            break;
                        }
                        break;
                case 3:
                    switch (item){
                        case 1:
                            availableStock = darkchocolateStock;
                            break;
                        case 2:
                            availableStock = kitkatStock;
                            break;
                        case 3:
                            availableStock = dairymilkStock;
                            break;
                        }
                        break;
                case 4:
                    switch (item){
                        case 1:
                            availableStock = maggiStock;
                            break;
                        case 2:
                            availableStock = vegsoupStock;
                            break;
                        case 3:
                            availableStock = noodlesStock;
                            break;
                        }
                        break;
                    }

            if (quantity >0 && quantity <= availableStock){
                        totalItem = price * quantity;
                        totalBill = totalBill + totalItem;

                        switch(op){

                            case 1: 
                                switch(item){
                                    case 1: appyfizzSold += quantity; 
                                    break;
                                    case 2: spriteSold += quantity;
                                    break;
                                    case 3: monsterSold += quantity;
                                    break;
                                }
                                break;

                            case 2: 
                                switch(item){
                                    case 1: laysSold += quantity; 
                                    break;
                                    case 2: doritosSold += quantity;
                                    break;
                                    case 3: puffcornSold += quantity;
                                    break;
                                }
                                break;

                            case 3: 
                                switch(item){
                                    case 1: darkchocolateSold += quantity; 
                                    break;
                                    case 2: kitkatSold += quantity;
                                    break;
                                    case 3: dairymilkSold += quantity;
                                    break;
                                }
                                break;

                            case 4: 
                                switch(item){
                                    case 1: maggiSold += quantity; 
                                    break;
                                    case 2: vegsoupSold += quantity;
                                    break;
                                    case 3: noodlesSold += quantity;
                                    break;
                                }
                                break;
                        }
                        System.out.println("Item Total: Rs."+totalItem);
                        System.out.println("Current Bill: Rs." + totalBill);

                    }
                    else if (quantity <= 0)
                        System.out.println("Invalid Quantity");
                    else{
                        System.out.println("Insufficient stock! \nAvailable stock: "+availableStock);
                    }
                }
                else{
                    System.out.println("Invalid Selection! please try again later!");
                }
                System.out.println("\nDo you want to buy anything else?(y/n): ");
                ch = sc.next().charAt(0);
                
        }
                while(ch=='y'||ch=='Y');

                System.out.println("\n============================================================");
                System.out.println("                Final Bill");
                System.out.println("==============================================================");

                System.out.println("Total Amount: Rs."+totalBill);

                if (totalBill > 0){
                    System.out.print("\nEnter Payment Amount: Rs.");
                    payment = sc.nextInt();

                    while(payment<=0){
                        System.out.print("Invalid Payment! Enter a valid amount: ");
                        payment = sc.nextInt();
                    }

                    while(payment < totalBill){
                        balance = totalBill - payment;

                        System.out.println("\nInsufficient payment");
                        System.out.println("Remaining Amount: Rs."+balance);
                        System.out.println("Enter remaining payment: ");
                        int rempayment = sc.nextInt();

                        while(rempayment <= 0){
                            System.out.print("Invalid Payment! Enter a valid amount: ");
                        rempayment = sc.nextInt();
                        }
                        payment += rempayment;

                    }

                    balance = payment - totalBill;
                    System.out.println("\nPayment Successful!");
                    System.out.println("Amount Paid: "+payment);
                    System.out.println("Change Returned: Rs."+balance);

                    appyfizzStock -= appyfizzSold;
                    spriteStock -= spriteSold;
                    monsterStock -= monsterSold;

                    laysStock -= laysSold;
                    doritosStock -= doritosSold;
                    puffcornStock -= puffcornSold;

                    darkchocolateStock -= darkchocolateSold;
                    kitkatStock -= kitkatSold;
                    dairymilkStock -= dairymilkSold;

                    maggiStock -= maggiSold;
                    vegsoupStock -= vegsoupSold;
                    noodlesStock -= noodlesSold;

                    System.out.println("\n Product stock updated successfully!");

                    System.out.println("\n-----------Remaining Stock------------------");
                    System.out.println("Appyfizz - "+appyfizzStock +"\nSprite - "+spriteStock+ "\nMonster - "+monsterStock);
                    System.out.println("Lays - "+laysStock +"\nDoritos - "+doritosStock+ "\nPuffcorn - "+puffcornStock);
                    System.out.println("Darkchocolate - "+darkchocolateStock +"\nKitkat - "+kitkatStock+ "\nDairymilk - "+dairymilkStock);
                    System.out.println("Maggi - "+maggiStock +"\nVegSoup - "+vegsoupStock+ "\nNoodles - "+noodlesStock);
                }
                else{
                    System.out.println("No Products purchased");
                }
            System.out.print("Do you want to keep continue for next customer(y/n)?");
            a = sc.next().charAt(0);
        }
            while(a=='y'||a=='Y');

                System.out.println("\n============================================");
                System.out.println("            Thank you ! Visit again!");
                System.out.println("\n============================================");

                sc.close();
            
        }
        
    }



