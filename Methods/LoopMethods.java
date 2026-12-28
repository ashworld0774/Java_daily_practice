public class LoopMethods {
    //Print numbers
    static void printNumbers(int n){
        for(int i=1; i<=n;i++){
            System.out.println(i+ " ");
        }
        System.out.println();
    }

    public static void main(String [] args){
        int n = 5;
        printNumbers(n);
    }
}
