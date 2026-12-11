//print all the factors of the given number
public class Factors {
    public static void main(String [] args)
    {
        int n = 24;
        int count = 0;

        for (int i = 1; i<=n; i++)
        {                                       //MISSED TO  pprINAW  QUARIIIION FRY AVAIN
            if (n%i == 0)
                System.out.print(i+" ");
                count++;
        }
        System.out.println("count :" +count);
    }
}
