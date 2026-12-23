//check whether the number is automorphic number -> the number whose square end with the same number Ex: 25*25 = 625 ends with 25
public class AutomorphicNumber {
    public static void main (String [] args){
        int n = 76; int num = n;
        int sq = n*n; 
        int count = 0;

        if (num == 0)
            count = 1;
        else{
        while(num>0){
            count++;
            num = num/10;
        }
    }

        // double div = Math.pow(10,count);
        // double res = sq % div ;

        int div = 1;
        for(int i =1; i<=count; i++){
            div = div * 10;
        }
        int res = sq % div ;

        if (res == n)
            System.out.println("yes it is a automorphic number");
        else
            System.out.println("No it is not a automorphic number"); 
    }
}
