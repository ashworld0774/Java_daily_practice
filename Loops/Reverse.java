//find the reverse of given numbers
public class Reverse {
    public static void main(String [] args)
    {
        int num = 257543;
        int rev=0;

        while(num>0)
        {
            int rem = num%10;
            num = num/10;
            rev = rem+rev*10;
        }

        System.out.println("The reverse of given number is: "+rev);
    }
}
