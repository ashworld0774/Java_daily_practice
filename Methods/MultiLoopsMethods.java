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

    public static void main (String [] args){
        MultiLoopsMethods ml = new MultiLoopsMethods();
        ml.getFactors(21);
    }
}
