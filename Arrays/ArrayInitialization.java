public class ArrayInitialization {
    public static void main (String [] args){
        int arr[] = new int[5];

        arr[0]=4;
        arr[1]=5;
        arr[2]=6;
        arr[3]=7;
        arr[4]=8;

        for(int i=0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}
