//print all the prime numbers between 1 to N.
public class PrimeNumbers {
    public static void main(String [] args)
    {
        int n = 250;
        int count;
        for (int i = 1; i <=n; i++)
        {
            count = 0;
            for(int j = 1; j<=i; j++)
            {
                if(i%j == 0)
                    count++;
            }       
        if (count == 2)
            System.out.println(i);
        }
        
    }
}
