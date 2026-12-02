import java.util.Scanner;

class SeasonIdentify {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter month number (1-12): ");
        int month = sc.nextInt();

        if (month == 12 || month == 1 || month == 2) {
            System.out.println("Winter Season");
        }
        else if (month >= 3 && month <= 5) {
            System.out.println("Summer Season");
        }
        else if (month >= 6 && month <= 9) {
            System.out.println("Rainy Season");
        }
        else if (month >= 10 && month <= 11) {
            System.out.println("Autumn Season");
        }
        else {
            System.out.println("Invalid Month");
        }
        sc.close();
    }

}