import java.util.Scanner;

class RechargeSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Rs. 199 - 1 GB/day");
        System.out.println("2. Rs. 299 - 2 GB/day");
        System.out.println("3. Rs. 399 - 3 GB/day");

        System.out.print("Select recharge plan: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Recharge Amount = Rs. 199");
                break;
            case 2:
                System.out.println("Recharge Amount = Rs. 299");
                break;
            case 3:
                System.out.println("Recharge Amount = Rs. 399");
                break;
            default:
                System.out.println("Invalid Plan");
        }
        sc.close();
    }
}