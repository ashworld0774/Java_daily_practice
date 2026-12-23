//check whether the number is strong number : ex. 145 = 1!+4!+5! = 145
public class StrongNumber {
    public static void main (String [] args){
        int num = 40585;
        int test = num;
        int sum = 0;


        while(test>0){
            int rem = test%10;
            int fact = 1;
            for (int j = 1; j <= rem; j ++){
            fact = fact*j;
        }
            sum  += fact;
            test = test/10;
        }

        if(sum==num){
            System.out.println("yes it is a strong number");
        }
        else
        {
            System.out.println("NO it is not a strong number");
        }
    }
}
