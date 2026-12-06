// sum of digits of a given number
public class DigitsSum {
    public static void main (String [] args)
    {
        int num = 798403;
        int sum = 0;
		while(num>0)
		{
			int rem = num%10;
			num = num/10;
			sum = sum+rem;
		}
        System.out.println("The sum of all the digits of given number is: "+sum);
    }
}
