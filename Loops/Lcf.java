//find the LCM of the two numbers

public class Lcf {
    public static void main(String[] args) {
        int n1 = 4, n2 = 8;

        int max = n1 < n2 ? n2 : n1;

        while (true) {
            if (max % n1 == 0 && max % n2 == 0) {
                System.out.println("The LCM is: " + max);
                break;
            }

            max++;
        }
    }
}
