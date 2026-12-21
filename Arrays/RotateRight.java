import java.util.Arrays;
public class RotateRight{
	private static void rotateLeft(int []A)
	{
	int ele = A[4];
		for (int i=A.length; i>0; i++){
		if (i<A.length-1)
			A[i]=A[i-1];
		else
			A[0] = ele;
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