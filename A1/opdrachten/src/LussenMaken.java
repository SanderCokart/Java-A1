import java.util.Scanner;

public class LussenMaken {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("How many times do you wish to execute?");
		int repeat = scanner.nextInt();
		
		System.out.println("Enter what you wish to repeat");
//		int input = scanner.nextInt();
		String string = scanner.next();
		
		scanner.close();
		
		while (repeat > 0) { 
			System.out.println(string);
			repeat--;	
	}

}

}