public class Largest {
    public static void main(String [] args)
    {
        int num = 87956;
        int largest = 0;
        while (num>0)
        {
            int rem = num%10;
            num = num/10;
                if (largest < rem)
                {
                    largest = rem;
                }
        }
    System.out.println("The largest digit of the number is: "+largest);

    }
}
