//check whether the given number is armstrong or not;(only for three digit ) 
	class Armstrong{
		public static void main(String [] args){
			int n = 153;
			int a=0, b=0, c=0;

				int temp = n;
				a = temp%10;
				temp = temp/10;
				b = temp%10;
				temp = temp/10;
				c = temp%10;
				temp = temp/10;

			if (c*c*c +b*b*b + a*a*a == n)
				System.out.print("Yes! it is an Armstrong number");
			else
				System.out.print("no, it is not an armstrong number");
	}
}