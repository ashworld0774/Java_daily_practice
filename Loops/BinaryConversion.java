//given a decimal number convert into binary
import java.util.Scanner;
public class BinaryConversion {
    public static void main (String [] args){
        Scanner scan = new Scanner (System.in);
        System.out.print("Enter the number: ");
        int dec = scan.nextInt();

        int bin = 0, p = 1;
        
        while(dec>0){
            int rem = dec%2;
            dec = dec/2;
            bin = bin + rem*p;
            p = p*10;
        }
        System.out.println("Binary of the number is: "+bin);

        scan.close();
    }   
}
