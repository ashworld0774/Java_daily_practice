public class FactorsSum {
    public static void main (String [] args){
        int n = 24;
        int sum =0;

        for (int i=1; i<=n; i++){
            if(n%i==0){
                sum += i;
            }
        }
        System.out.println("Sum of all the factors are: "+sum);
    }
}
