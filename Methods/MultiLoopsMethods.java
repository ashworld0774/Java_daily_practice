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

    public static void main (String [] args){
        MultiLoopsMethods ml = new MultiLoopsMethods();
        ml.getFactors(21);
        ml.getSumofDigits(5676);
        ml.getProductofDigits(5626);
    }
}
