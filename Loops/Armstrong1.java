import java.util.Scanner;
public class Armstrong1 {
    public static void main (String [] args)
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enterr a number: ");
        int num = sc.nextInt();

        int temp = num;
        int digits =0, sum = 0;

        //here we will count the number of digits in the given number
        while(temp>0){
            digits++;
            temp /= 10;
        }

        //after the above code temp will get zero so we will reassign num to temp
        temp = num;

        while (temp > 0)
        {
            int rem = temp%10; // this seperates the last digit

            int power = 1; // here we initalized the power with one because if we did with zero so the answer will always be zero
            for(int i=1; i<=digits; i++)  // now this loop helps us to take the power according to the digits ex: if there are three digits so power will be 3 
            {
                power *= rem; // now this works like if the digit = 3 so it will get power three calulating 1*3 = 3*3 = 9*3 =27
            }
            sum += power;   //here when one digit power is calculated then its added into sum
            temp /= 10; // it leaves last digit
        }
        if (sum == num)
            System.out.println("Yes it is an Armstrong number");
        else
            System.out.println("It is not an armstrong number");

        sc.close();
    }
}
