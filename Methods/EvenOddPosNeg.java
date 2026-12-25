public class EvenOddPosNeg {
    private void getEvenOdd(int a){
        if(a%2==0)
            System.out.println("Even");
        else if(a%2!=0)
            System.out.println("Odd");
        else
            System.out.println("Neither even nor odd");
    }

    public static void main (String [] args){
        EvenOddPosNeg ep = new EvenOddPosNeg();
        ep.getEvenOdd(7);
    }
}
