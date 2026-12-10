//find the hcf of two numbers
public class Hcf {
    public static void main (String [] args)
    {
        int n1 = 4, n2 = 8;
        int hcf = 0;

        int min = n1 < n2 ? n1 : n2;
        for (int i = 1; i<=min; i++)
        {
            if (n1%i == 0 && n2%i ==0)
            {
                hcf = i;
            }
        }
        System.out.println("The highest common factor of these two numbers is: "+hcf);
    }
}
