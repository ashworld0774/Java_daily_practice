public class Numbers1 {
    public static void main (String [] args)
    {
        System.out.println("Numbers from 0 to 20 in gap of two \n    ");
        for(int i = 0; i<=20; i+=2)
        {
            System.out.println(i);
        }

        System.out.println("\n Numbers from 20 to 0 in gap of two \n    ");
        for (int i = 20; i >= 0; i-=2)
        {
            System.out.println(i);
        }
    }
}
