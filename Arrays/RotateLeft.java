import java.util.Arrays;
public class RotateLeft{
    private static void rotateLeft(int []A)
	{
	int ele = A[0];
		for (int i=0; i<A.length; i++){
		if (i<A.length-1)
			A[i] = A[i+1];
		else
			A[i] = ele;
		}
	}
public static void main (String [] args)
{ 
	int [] A = {1,2,3,4,5};
System.out.println("Array before rotation: "+Arrays.toString(A));
	rotateLeft(A);
System.out.println("Array after rotation: "+Arrays.toString(A));
}
}