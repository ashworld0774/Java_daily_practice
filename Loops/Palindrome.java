//check whether the given number is a palindrome or not.
public class Palindrome {
    public static void main (String [] args)
    {
        int num = 344543;
        int num1 = num;
        int rev = 0;

        while (num1>0)
        {
            int rem = num1%10;
            num1 = num1/10;
            rev = rem+rev*10;
        }

        if (rev == num)
            System.out.println("Yes it is a palindrome");
        else 
            System.out.println("NO it is not a palindrome");
    }
}
