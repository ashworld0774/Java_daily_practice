public class Coprime {
    public static void main (String [] args){
        int num1 = 10, num2 = 15;
        int factors = 0;
        int min = num1;

        if(num2<num1)
            min = num2;

        for(int i=1; i<=min; i++){
            if(num1%i == 0 && num2%i==0){
                factors++;
            }
        }

        if(factors == 1)
            System.out.println("Yes these are co-prime numbers.");
        else
            System.out.println("NO! these are not the co-prime numbers.");

    }
}
