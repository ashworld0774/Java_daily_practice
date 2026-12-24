//check whether a numbe is a sunny number that means a number whose just next number is a perfect square ex: 8 next number is 9 and it is a perfect number

public class SunnyNumber {
    public static void main (String [] args){
        int num = 8;

        int n = num+1;

        int sq = (int)Math.sqrt(n);

        if(sq*sq == n)
            System.out.println("It is  a Summy Number");
        else 
            System.out.println("not a sunny number");
    }
}
