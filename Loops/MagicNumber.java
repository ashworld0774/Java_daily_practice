//check whether the number is magic number means a number in which calculating the sum of digits of the number till we get a single digit and that must ne 1
public class MagicNumber {
    public static void main (String [] args){
        int num = 172;
        int sum;

        while(num>9){
            sum = 0;
                while(num>0){
                    int rem = num%10;
                    sum += rem;
                    num = num/10;
                }
                num = sum;
        }
        if(num == 1)
            System.out.println("Magic number");
        else
            System.out.println("NOt a magic number");
    }
}
