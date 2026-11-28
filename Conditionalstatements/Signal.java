import java.util.Scanner;
public class Signal {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the current signal: ");
        String s = sc.next();

        if (s.equalsIgnoreCase("Red")) {
            System.out.println("Stop ");
        }
        else if (s.equalsIgnoreCase("green")) {
            System.out.println("Go");
        }
        else if (s.equalsIgnoreCase("yellow")) {
            System.out.println("Wait ! be ready  ");
        }
        else {
            System.out.println("Invalid input");        
        }

        sc.close();
    }
}
