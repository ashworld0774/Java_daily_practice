//check whether the number is spy number => ex. 123 => 1+2+3 = 1*2*3 = 6
public class SpyNumbers {
    public static void main (String [] args){
        int num = 123; 
        int sum = 0; int product = 1; 

        while (num>0){
            int rem = num%10;
            sum += rem;
            product *= rem;

            num = num/10;
        }

        if (sum == product)
            System.out.println("yes it is a spy number");
        else
            System.out.println("No it is not a spy number");
    }
}
