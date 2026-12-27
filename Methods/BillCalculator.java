public class BillCalculator {
    public void getBill(int unit){
        int bill;
        if(unit <= 100)
            bill = unit*2;
        else if (unit<=200)
            bill = 200 + (unit - 100)*3;
        else 
            bill = 500 + (unit - 200)*5;

        System.out.println("Your total bill is: " + bill+ " Rs.");
    }

    public static void main (String [] args){
        BillCalculator bc = new BillCalculator();
        bc.getBill(220);
    }
}

