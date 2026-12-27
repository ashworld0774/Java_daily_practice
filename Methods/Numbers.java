public class Numbers {
    public void getLargest(double a, double b){
        if (a>b)
            System.out.println(a+ " is the largest");
        else if (a<b)
            System.out.println(b+" is the largest");
        else 
            System.out.println("both are equal");
    }

    public void getLargest(double a, double b, double c){
        if (a>=b && a>=c)
            System.out.println(a +" is the largest");
        else if (b>=a && b>=c)
            System.out.println(b + " is the largest");
        else
            System.out.println(c+ " is the largest.");
}

public static void main (String args []){
    Numbers num = new Numbers();
    num.getLargest(5.0,6.0);
    num.getLargest(10.0, 5.0, 10.0);
}
}
