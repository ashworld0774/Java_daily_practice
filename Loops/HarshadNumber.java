//check whether the number is harshad number means a number which is divisible by the sum of its digits
public class HarshadNumber {
    public static void main (String [] args){
        int num = 19;
        int n = num;
        int sum = 0;

        while(n>0){
            int rem = n%10;
            sum += rem;
            n = n/10;
        }

        if(num%sum==0)
            System.out.println("It is a Harshad number");
        else
            System.out.println("Not a Harshad Numbre");
    }
}
