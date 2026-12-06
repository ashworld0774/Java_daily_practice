//calculate the number of digits in given number
public class DigitCount {
    public static void main (String[] args)
    {
        int num = 2345132;
        int count = 0;
        while (num > 0)
        {
            num = num/10;
            count++;
        }
        System.out.println("The total number of digits in given number is: "+count);
    }
}
