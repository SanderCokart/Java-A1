import java.util.Scanner;

public class Array {
	public static void main(String[] args) {

		String[][] StringArray = { { "Monday", "Tuesday", "Wedneday", "Thursday", "Friday", "Saturday", "Sunday" },
				{ "1", "2", "3", "4", "5", "6", "7" } };
//		Scanner weekdag = new Scanner(System.in);
//		System.out.println("Enter a number");
//		int number = weekdag.nextInt();
//		weekdag.close();

//		switch (number){
//		case 1: System.out.println(StringArray[0]);
//		break;
//		case 2: System.out.println(StringArray[1]);
//		break;
//		case 3: System.out.println(StringArray[2]);
//		break;
//		case 4: System.out.println(StringArray[3]);
//		break;
//		case 5: System.out.println(StringArray[4]);
//		break;
//		case 6: System.out.println(StringArray[5]);
//		break;
//		case 7: System.out.println(StringArray[6]);
//		break;
//		default: System.out.println("invalid number");
//		}
		
		for (int i = 0; i < 7; i++) {
			System.out.println(StringArray[i][i]);
		}
	}
}

//$String = array("hello",1,2,3,4,)