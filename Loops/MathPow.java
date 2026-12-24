public class MathPow {
    public static void main (String [] args){
        int num = 25;
        int pow = 2;
        int res = 1;

        for(int i = 1; i <= pow; i++){
            res *= num;
        }

        System.out.println(res);

    }
    
}
