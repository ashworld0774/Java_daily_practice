import java.util.Scanner;
	class FibonacciSeries{
		public static void main(String [] args){
			Scanner scan = new Scanner(System.in);
			System.out.print("Enter the number of terms: ");
			int t = scan.nextInt();

			int f1 = 0, f2 = 1;
			System.out.print("Fibonacci Series is: " +f1 + "\t" +f2);

			for (int i =1; i<=t-2 ;i++)
			{
				int f = f1+f2;
				System.out.print("\t" +f);
				f1 = f2;
				f2 = f;
			}
            scan.close();
		}
}
		