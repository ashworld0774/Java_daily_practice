//Count the number of Prime Numbers between 1 to N and also do their sum
public class PrimeCount {
    public static void main (String [] args)
    {
        int n = 100;
        int count, sum = 0;

        for (int i = 1; i <=n; i++)
        {
            count = 0;
            for(int j = 1; j<=i; j++)
            {
                if(i%j == 0)
                    count++;
            }       
        if (count == 2)
            sum = sum+i;
        }
        System.out.println("Sum of all prime numbers in given range is: "+sum);
        
    }
}

