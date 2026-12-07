//find the first and last digit of the given number
public class FirstDigit {
    public static void main(String [] args)
    {
        int n = 234436;
        int num = n;
        while(num >=10)
        {
            int fd = num/10;
            num = fd;
        }
        System.out.println("The first digit of the number is: " + num);

            int ld = n%10;
            System.out.println("The last digit of the number is: "+ld);

    }
}
