
import java.util.Scanner;

public class Basic_Calculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("       BASIC CALCULATOR         ");
        System.out.println("================================");

        System.out.print("Enter first number: ");
        double a = sc.nextDouble();

        System.out.print("Enter an operator (+, -, *, /): ");
        char operator = sc.next().charAt(0);

        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        System.out.println("--------------------------------");

        switch(operator) {

            case '+':
                System.out.println("Addition       : " + (a+b));
                break;

            case '-':
                System.out.println("Subtraction    : " + (a-b));
                break;

            case '*':
                System.out.println("Multiplication : " + (a*b));
                break;

            case '/':
                if(b != 0) {
                    System.out.println("Division       : " + (a/b));
                }
                else {
                    System.out.println("Error: Division by zero is not allowed!");
                }
                break;

            default:
                System.out.println("Invalid Operator!");
        }

        System.out.println("--------------------------------");
        System.out.println("       THANK YOU!               ");
        System.out.println("================================");

        sc.close();
    }
}
