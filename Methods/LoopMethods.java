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

    public static void main(String [] args){
        int n = 5;
        int num = 123;
        printNumbers(n);
        printTable(5);
        System.out.println("Sum: " + sumOfNumbers(n));
        System.out.println("Factorial: "+factorial(n));
    }
}
