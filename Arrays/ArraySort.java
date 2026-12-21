import java.util.Arrays;

public class ArraySort{

    public static void sort(int[]A) {
        for(int i=0; i<A.length-1; i++){
            for (int j = i+1; j<A.length; j++){

                if(A[i] > A[j]){
                    int temp = A[i];
                    A[i] = A[j];
                    A[j]= temp;
                }
            }
        }
    }
    public static void main (String [] args){
        int[] A = {44, 55, 22, 11, 33};
		System.out.println("Array before sorting: "+Arrays.toString(A));
		sort(A);
		System.out.println("Array after sorting: " +Arrays.toString(A));
    }
}