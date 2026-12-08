//print all the prime numbers between 1 to N.
public class PrimeNumbers {
    public static void main(String [] args)
    {
        int N = 300;

        for (int i = 0; i <= N; i++)
        {
            if (N / i == 0)
                System.out.println(i);
        }
    }
}
