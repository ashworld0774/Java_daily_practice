//given a binary number convert into decimal
import java.util.Scanner;
public class DecimalConversion {
    public static void main (String [] args){
        Scanner scan = new Scanner (System.in);
        System.out.print("Enter the number: ");
        int bin = scan.nextInt();

        int dec = 0, p = 1;
        
        while(bin>0){
            int rem = bin%10;
            bin= bin/10;
            dec = dec+rem*p;
            p = p*2;
        }
        System.out.println("Binary of the number is: "+dec);

        scan.close();
    }   
}
