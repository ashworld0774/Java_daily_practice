//Count the number of Prime Numbers between 1 to N
public class PrimeCount {
    public static void main (String [] args)
    {
        int n = 100;
        int count, total = 0;

        for (int i = 1; i <=n; i++)
        {
            count = 0;
            for(int j = 1; j<=i; j++)
            {
                if(i%j == 0)
                    count++;
            }       
        if (count == 2)
            total++;
        }
        System.out.println("total number of prime numbers in given range is: "+total);
        
    }
}

