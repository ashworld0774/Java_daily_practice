public class Arrays {
    public static void main (String [] args){
        int arr [] = new int [5];
        arr[0]=4;
        arr[1]=5;
        arr[2]=6;
        arr[3]=7;
        arr[4]=8;

        System.out.print("Array: [ ");

        for(int i=0; i<arr.length; i++){
            if(i<arr.length-1)
                System.out.print(arr[i]+", ");
            else
                System.out.print(arr[i]+" ]");
        }
            
    }
}
