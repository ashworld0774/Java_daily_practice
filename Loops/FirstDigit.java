//find the first and last digit of the given number
public class FirstDigit {
    public static void main(String [] args)
    {
        int num = 234436;

        int ld = num%10;
        
        while(num >10)
        {
            num = num/10;
        }
        int fd = num;
        System.out.println("The first digit of the number is: " + fd);
        System.out.println("The last digit of the number is: "+ld);

    }
}
