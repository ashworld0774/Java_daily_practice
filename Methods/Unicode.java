public class Unicode {
        private static char getUppercase(char L)
        {
            char U = (char)(L-32);
            return U;
        }
        private static char getLowercase(char U)
        {
            char L = (char)(U+32);
            return L;
        }

        public static void main (String [] args){
            char L = 'a';
            char U = getUppercase(L);
                System.out.println("Lowercase is converted to uppercase is: "+U);
            U = 'Z';
            L = getLowercase(U);
            System.out.println("Uppercase is converted to lowercase is: "+L);
        }

    }
