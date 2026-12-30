public class MultiLoopsMethods {
    //find factors
    private void getFactors(int num){
        System.out.println("Factors of "+num+" are : ");
        for(int i = 1; i<=num; i++){
            if(num%i==0)
                System.out.println(i);
        }
        System.out.println();
    }

    private void getSumofDigits(int num){
        System.out.print("Sum of digits in "+num+" is: "); 
        int sum = 0;
        while(num>0){
            int rem = num%10;
            sum += rem;
            num = num/10;
        }
        System.out.println(sum);
    }

    private void getProductofDigits(int num){
        System.out.print("Product of digits in "+num+" is: "); 
        int pro = 1;
        while(num>0){
            int rem = num%10;
            pro *= rem;
            num = num/10;
        }
        System.out.println(pro);
    }

    private void getGCD(int a, int b){
        int max;
        if(a>b)
            max = a;
        else
            max = b;
        int div= 1;
        for(int i=1; i<max; i++){
            if(a%i==0 && b%i==0){
                if(i>div)
                    div = i;
            }
        }
        System.out.println("The greatest common divisor of "+ a+ " and "+b+" is: "+div);
        }
    

    public static void main (String [] args){
        MultiLoopsMethods ml = new MultiLoopsMethods();
        ml.getFactors(21);
        ml.getSumofDigits(5676);
        ml.getProductofDigits(5626);
        ml.getGCD(24, 36);
    }
}
