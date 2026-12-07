//Calculate the sum of first and last digit 
public class Sum1 {
    public static void main(String [] args)
    {
        int num = 875645;
        int last = num%10;
        while(num>10)
        {
            num = num/10;
        }
        int first = num;

        System.out.println("The sum of first and last digit of the given number is: "+ (first + last));
    }
}
