//finding largest digit from the given number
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

    //finding smallest digit from the given number;
    int num2 = 456521;
    int smallest = largest;

    while(num2 > 0)
    {
        int rem1 = num2%10;
        num2 = num2/10;
            if (smallest > rem1)
                smallest = rem1;
    }
    System.out.println("Smallest digit is: "+smallest);
    }
}

