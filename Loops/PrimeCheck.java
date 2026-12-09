//Check whether the given number is prime or not
public class PrimeCheck {
    public static void main(String [] args)
    {
        int num = 9;
        Boolean isPrime = true;
				for (int i=2; i<=num/2; i++)
				{
					if (num%i == 0)
					{	
						isPrime =  false;
						break;
					}
				}
				if (isPrime)
					System.out.println("Number is Prime.");
				else
					System.out.println("Number is not Prime.");

    }
}
