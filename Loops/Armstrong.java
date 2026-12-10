//find out all Armstrong numbers of three digit 

import java.util.Scanner;
	class Armstrong{
		public static void main(String [] args){
			Scanner scan = new Scanner (System.in);
			System.out.println("All three digits Armstrong numbers");
			int count = 0;
			for (int n = 100 ; n<=999; n++)
			{	
				int temp = n;
				int a = temp%10;
				temp = temp/10;
				int b = temp%10;
				temp = temp/10;
				int c = temp%10;
				temp = temp/10;

			if (c*c*c +b*b*b + a*a*a == n)
			{
				count++;
				System.out.println(n +" ");
			}
			}
			System.out.print("Total count: " +count);

            scan.close();
		}	
	}