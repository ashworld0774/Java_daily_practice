public class LoopMethods {
    //Print numbers
    static void printNumbers(int n){
        for(int i=1; i<=n;i++){
            System.out.println(i+ " ");
        }
        System.out.println();
    }

    // Multiplication Table
    static void printTable(int num) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }
    }

    //Sum of N Natural Numbers
    static int sumOfNumbers(int n) {
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }
        return sum;
    }

        //Factorial of number
        static int factorial(int num){
            int fact = 1;
            for(int i = 1; i<=num; i++){
                fact = fact * i;
            }
            return fact;
        }

        //count digits 
        static int countDigits(int num){
            int count = 0;

            while(num != 0){
                count++;
                num = num/10;
            }
            return count;
        }

        //reverse a number
        static int reverse(int num){
            int rev = 0;
            while (num>0){
                int rem = num%10;
                rev = rem + rev*10;
                num = num/10;
            }

            return rev;
        }

        //palindrome
        static void IsPalindrome(int num){
            if(num == reverse(num))
                System.out.println("Yes it is palindrome");
            else 
                System.out.println("No it is not a Palindrome"); 
        }
        

        //armstrongNumber
        static void isArmstrong(int num){
            int temp = num;
            int a = temp%10;
            temp = temp/10;

            int b = temp%10;
            temp = temp/10;

            int c = temp%10;
            temp = temp/10;

            if(a*a*a + b*b*b + c*c*c == num)
                System.out.println("Yes it is an armstrong number");
            else
                System.out.println("No it is not an armstrong number");
        }

        //perfectnumber
        static void isPerfectNumber(int n){
            int sum = 0;
            for(int i = 1; i<n; i++){
                if(n%i==0)
                    sum += i;
            }
            if(sum == n)
                System.out.println("Yes it is a perfect number");
            else
                System.out.println("No, it is not a perfect number");
        }
        

    public static void main(String [] args){
        int n = 6;
        int num = 153;
        printNumbers(n);
        printTable(5);
        System.out.println("Sum: " + sumOfNumbers(n));
        System.out.println("Factorial: "+factorial(n));
        System.out.println("Total number of digits are: "+countDigits(num));
        System.out.println("The reverse of number is: "+reverse(num));
        IsPalindrome(num);
        isArmstrong(num);
        isPerfectNumber(n);
    }
}
