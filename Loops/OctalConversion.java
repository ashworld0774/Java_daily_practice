//given a decimal number convert into octal
import java.util.Scanner;
public class OctalConversion {
    public static void main (String [] args){
        Scanner scan = new Scanner (System.in);
        System.out.print("Enter the number: ");
        int dec = scan.nextInt();

        int oct = 0, p = 1;
        
        while(dec>0){
            int rem = dec%8;
            dec= dec/8;
            oct = oct+rem*p;
            p = p*10;
        }
        System.out.println("Binary of the number is: "+oct);

        scan.close();
    }   
}
