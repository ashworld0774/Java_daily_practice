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

        //perfectnumber
        

    public static void main(String [] args){
        int n = 5;
        int num = 121;
        printNumbers(n);
        printTable(5);
        System.out.println("Sum: " + sumOfNumbers(n));
        System.out.println("Factorial: "+factorial(n));
        System.out.println("Total number of digits are: "+countDigits(num));
        System.out.println("The reverse of number is: "+reverse(num));
        IsPalindrome(num);
    }
}
