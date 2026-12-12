import java.util.Arrays;
import java.util.Scanner;

public class Sorting {

	public static void main(String[] args) {
		String[] array = new String[10];
		int j = 0;

		Scanner ascan = new Scanner(System.in);
		System.out.println("Enter up to 10 things");

		for (int i = 0; i < array.length; i++) {
			String input = ascan.next();
			array[j++] = input;

		}

		Arrays.sort(array);
		System.out.println(Arrays.toString(array));
		ascan.close();

	}
}
