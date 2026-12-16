public class Circle {
    public static double getArea(double r)
    {
        double A = Math.PI*r*r;
        return A;
    }

    public static double getCircumference (double r)
    {
        double C = 2*Math.PI*r;
        return C;
    }

    public static void main (String [] args){
        double A = getArea(5.0);
            System.out.println("Area of the Circle: "+A);
        double C = getCircumference (5.0);
            System.out.println("Circumference: "+C);
    }
}
