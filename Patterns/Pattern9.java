/*Print this pattern
        *
      * * *
    * * * * *
      * * *
        * 
 */
public class Pattern9 {
    public static void main (String [] args){
        //upperhalf

        for(int i=1; i<=3; i++){
            for(int j = 1; j<=3-i; j++){
                System.out.print("  ");
            }
            for(int j = 1; j<=2*i-1; j++){
                System.out.print("* ");
            }
            System.out.println();
        }

        //lowerhalf

        for(int i=3-1; i>=1; i--){
            for(int j = 1; j<=3-i; j++){
                System.out.print("  ");
            }
            for(int j = 1; j<=2*i-1; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
