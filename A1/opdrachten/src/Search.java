import java.util.Arrays;
import java.util.Scanner;

public class Search {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] color = { "yellow", "orange", "green", "white", "blue" };
		String[] fruit = { "banana", "orange", "apple", "coconut", "grape" };

		Scanner input = new Scanner(System.in);
		String colorinput = input.next();
		input.close();

		for (int i = 0; i < fruit.length; i++) {
			if (colorinput.equals(color[i])) {
				System.out.println(fruit[i]);
			} else {
				System.out.println("No fruit was found! please pick any of these colors: " + Arrays.toString(color));
				break;
			}
		}

//		if (colorinput.equals(color[0])) {
//			System.out.println(fruit[0]);
//		}
//
//		else if (colorinput.equals(color[1])) {
//			System.out.println(fruit[1]);
//		}
//
//		else if (colorinput.equals(color[2])) {
//			System.out.println(fruit[2]);
//		}
//
//		else if (colorinput.equals(color[3])) {
//			System.out.println(fruit[3]);
//		}
//
//		else if (colorinput.equals(color[4])) {
//			System.out.println(fruit[4]);
//		}
//
//		else {
//			System.out.println("No fruit was found!");
//		}

//		switch (colorinput) {
//		case color[0]:
//			System.out.println(fruit[0]);
//			break;
//
//		default:
//			System.out.println("not found");
//			break;
	}
}