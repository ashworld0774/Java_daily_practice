import java.util.Scanner;

public class Insurance {
    public static void main(String[] args) {
        char ch = ' ';
        Scanner scan = new Scanner(System.in);
        do {
            System.out.println("=========================================================");
            System.out.println("    Hello! Welcome to the Sarvigya Insurance Company ");
            System.out.println("=========================================================");
            System.out.print("Please enter the customer's health (e for excellent / p for poor): ");
            char health = scan.next().charAt(0);
            System.out.print("Please enter the age of the customer: ");
            int age = scan.nextInt();
            System.out.print("Please enter the customer's location (c for city / v for village): ");
            char loc = scan.next().charAt(0);
            System.out.print("Please enter the gender (m for male / f for female): ");
            char gen = scan.next().charAt(0);

            if ((health == 'e' || health == 'E') && (age >= 25 && age <= 35) && (loc == 'c' || loc == 'C')
                    && (gen == 'm' || gen == 'M')) {
                System.out.print(
                        "Congratulations! Sir you are eligible for the insurance. \nPlease enter your amount upto Rs.2lakhs : ");
                double amt = scan.nextDouble();
                if (amt <= 200000) {
                    double pre = (amt * 4) / 1000;
                    System.out.println("The max amount to be insured is: " + pre);
                } else
                    System.out.println(
                            "Please check your policy amount once, you have exceeded the criteria of 2Lakhs Rs.");
            }

            else if ((health == 'e' || health == 'E') && (age >= 25 && age <= 35) && (loc == 'c' || loc == 'C')
                    && (gen == 'f' || gen == 'F')) {
                System.out.println(
                        "Congratulations! Ma'am you are eligible for the insurance. Please enter your amount upto Rs.1lakh : ");
                double amt = scan.nextDouble();
                if (amt <= 100000) {
                    double pre = (amt * 3) / 1000;
                    System.out.println("The max amount to be insured is: " + pre);
                } else
                    System.out.println(
                            "Please check your policy amount once, you have exceeded the criteria of 2Lakhs Rs.");
            } else if ((health == 'p' || health == 'P') && (age >= 25 && age <= 35) && (loc == 'v' || loc == 'V')
                    && (gen == 'm' || gen == 'M')) {
                System.out.println(
                        "Congratulations! Sir you are eligible for the insurance. Please enter your amount upto Rs.10000 : ");
                double amt = scan.nextDouble();
                if (amt <= 10000) {
                    double pre = (amt * 6) / 1000;
                    System.out.println("The max amount to be insured is: " + pre);
                } else
                    System.out.println(
                            "Please check your policy amount once, you have exceeded the criteria of 2Lakhs Rs.");
            }

            else
                System.out.println("Sorry! You are not eligible to get insurance.");

            System.out.println("Do you want to continue for next customer (y/n)? : ");
            ch = scan.next().charAt(0);
        } while (ch == 'y' || ch == 'Y');
        System.out.println("Thank You!");

        scan.close();
    }

}
