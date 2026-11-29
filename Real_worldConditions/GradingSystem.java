import java.util.Scanner;

public class GradingSystem {
    public static void main (String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("========Student Grading System========");
        System.out.print("\nEnter the name of the student: ");
        String name = sc.next();
        System.out.print("Enter the roll no: ");
        int roll = sc.nextInt();
        System.out.print("Enter the marks of all the subjects \nEnglish: ");
        double eng = sc.nextDouble();
        System.out.print("Marathi: ");
        double mar = sc.nextDouble();
        System.out.print("Hindi: ");
        double hin = sc.nextDouble();
        System.out.print("Maths: ");
        double math = sc.nextDouble();
        System.out.print("Science: ");
        double sci = sc.nextDouble();

        double total = 0, per;
        String grade, status;

        if(eng>=0 && eng<=100 && mar>=0 && mar<=100 && hin>=0 && hin<=100 && math>=0 && math<=100 && sci>=0 && sci<=100)
        {
            total = (eng + mar + hin + math + sci);
            per = (total*100)/500;

        if (per>=90)
            grade = "A";
        else if (per>=75)
            grade = "B";
        else if (per>=65)
            grade = "C";
        else if (per >=45)
            grade = "D";
        else
            grade = "F";

        if(grade.equals("A") || grade.equals("B")|| grade.equals("C") || grade.equals("D"))
            status = "Passed";
        else
            status = "Failed";

        System.out.println("================================================");
        System.out.println("Student Name: " +name + "\nRoll NO: "+roll);
        System.out.println("===============Marks distribution===============");
        System.out.println("Subject                           Marks");
        System.out.println("English                           "+eng);
        System.out.println("Marathi                           "+mar);
        System.out.println("Hindi                             "+hin);
        System.out.println("Maths                             "+math);
        System.out.println("Science                           "+sci);
        System.out.println("-------------------------------------------------");
        System.out.println("Total marks                       "+total+"(out of 500)");
        System.out.println("Percentage                        "+per+" %");
        System.out.println("Grade                             "+grade);
        System.out.println("Status                            "+status);
        System.out.println("================================================");
        }
        else
            System.out.print("Check your marks and try again (marks out of 100)");

        sc.close();



    }
}
