import java.util.Scanner;

public class LeapYear {
    private static Boolean isLeapyear( int yr ){
		if ((yr%100 == 0 && yr%400 == 0) || (yr%100!=0 && yr%4 ==0))
			return true;
		else
			return false;

}
    public static void main(String [] args){
        Scanner scan = new Scanner (System.in);
            System.out.println("Enter the year: ");
                int yr = scan.nextInt();
				
			if(isLeapyear(yr))
				System.out.println("Leap Year");
			else
				System.out.println("Not a leap year ");
            scan.close();
    }
}
