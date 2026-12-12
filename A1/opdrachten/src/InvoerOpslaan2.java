import java.util.Scanner;

public class InvoerOpslaan2 {

	public static void main(String[] args) {
		String[] Array = new String[25];
		Scanner inputscanner = new Scanner(System.in);
		System.out.println("Enter something");
		int i = 0;
		String input;
		do {
			input = inputscanner.next();
			Array[i++] = input;
		} while ((input != null) && (i < 25));
		inputscanner.close();

		for (int j = Array.length - 1; j >= 0; j--) {
			System.out.println(Array[j]);
			i++;
		}

	}

}
