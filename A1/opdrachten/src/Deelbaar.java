import java.util.Scanner;

public class Deelbaar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
				
		System.out.println("Enter a nummber you wish to devide");
		int number = scanner.nextInt();
		
		System.out.println("enter which number you wish to devide by");
		int divider = scanner.nextInt();
		
		scanner.close();
		int remainder = number%divider;
		if(remainder>0) {System.out.println("niet deelbaar");
	}else System.out.println("deelbaar");

}
}