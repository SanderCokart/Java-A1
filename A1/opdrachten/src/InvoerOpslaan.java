import java.util.Scanner;

public class InvoerOpslaan {
	public static void main(String[] args) {
		int[] LoopArray = new int[25];

		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter up to 25 numbers");
		int invoer;
		int j = 0;
		do {
			invoer = scanner.nextInt();
			LoopArray[j++] = invoer;
		} while (invoer != 0 && j < 25);
		System.out.print("klaar\n");
		scanner.close();

		for (int i = LoopArray.length - 1; i >= 0; i--) {
			System.out.print(LoopArray[i]);
		}

//		for (int i = 0; i < LoopArray.length; i++)
//			if (LoopArray[i] != 0) {// check of er een lege waarde is.
//
////				een nieuwe array maken en vullen.
////				array omdraaien op het moment dat je een lege waarde tegenkomt
////				en dan weergeven
//				LoopArray[i] = invoer;
//
//			} else {
//				for (int j = LoopArray.length - 1; i >= 0; j--) {
//					System.out.println(LoopArray[j]);
//				}
//			}
	}
}