public class BasicMethods {
    public static String welcome(){
        return("Welcome to Core Java Development");
    }

    public void  displayDetails(){
    System.out.println("Name: Aishwarya Dhole \nAge: 21 \nCollege: Suryodaya College \nBranch: CE");
    }

    public static void main (String [] args){
        System.out.println(welcome());
        BasicMethods bm = new BasicMethods();

        System.out.println("\nStudent details:");
        bm.displayDetails();

    }
}
