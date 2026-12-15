//find whether the given number is perfect or not: num is equals to sum of their divisors ex: 6 = 1+2+3

import java.util.Scanner;
public class PerfectNumbers {
    public static void main (String [] args){
        Scanner sc = new Scanner (System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int sum = 0; 

        for (int i=1; i<num; i++){
            if(num%i == 0){
                sum = sum + i;
            }
        }

        if (sum == num){
            System.out.println(num+" is a Perfect Number.");
        }
        else{
            System.out.println(num+" is not a Perfect number.");
        }
        sc.close();
    }
}
