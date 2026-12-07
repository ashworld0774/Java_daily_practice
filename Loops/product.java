//find the product of all digits of given number 
public class product {
    public static void main(String [] args)
    {
        int num = 3443;
        int product = 1;
        while (num>0)
        {
            int rem = num%10;
            num = num/10;
            product = product * rem;
        }

        System.out.println("The product of the digits of given number is: "+product);
    }
}
