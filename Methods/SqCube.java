public class SqCube {
    private int getSquare(int a){
        int s = a*a;
        return s;
    }
    private int getCube(int a){
        int c = a*a*a;
        return c;
    }

    public static void main(String[] args) {
        SqCube sc = new SqCube();
        System.out.println("Square : "+sc.getSquare(5));
        System.out.println("Cube : "+sc.getCube(5));
    }
}
