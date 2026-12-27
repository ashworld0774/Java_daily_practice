public class EvenOddPosNeg {
    private void getEvenOdd(int a){
        if(a%2==0)
            System.out.println("Even");
        else if(a%2!=0)
            System.out.println("Odd");
        else
            System.out.println("Neither even nor odd");
    }

    private void getPositiveNegative(int a){
        if(a>0)
            System.out.println("Positive Number");
        else if(a<0)
            System.out.println("Negative Number");
        else
        System.out.println("Zero");
    }

    public static void main (String [] args){
        EvenOddPosNeg ep = new EvenOddPosNeg();
        ep.getEvenOdd(7);

        ep.getPositiveNegative(-5);
    }
}
