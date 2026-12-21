import java.util.Arrays;
public class WordsSort{
	public static void main(String [] args){
		String [] str = {"Vijay", "Ajay", "Manish", "Roshan", "Ganesh"};
		sortWords(str);
	}
	private static void sortWords(String [] str){
		Arrays.sort(str);

		String res = String.join(" ", str);
		System.out.println("Sorted words : " +res);
	}
}
