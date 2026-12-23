// check whether the given number is a neon number Ex: 9 => 9*9 = 18 and 1+8 = 9
public class NeonNumber {
    public static void main (String [] args){
        int n = 0; int sum = 0;
        int sq = n*n; 
        
        while(sq>0){
            int rem = sq%10;
            sum += rem;
            sq = sq/10;
        }
        if (sum == n)
            System.out.println("yes it is a neon number");
        else
            System.out.println("No it is not a neon number");
    }
}
