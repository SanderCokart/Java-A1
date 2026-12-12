
public class test {
	public static void main(String[] args) {
		String[] days = { "1", "2", "3", "4", "5", "6", "7" };
		String[] dayNumber = { "Monday", "Tuesday", "Wednessday", "Thursday", "Friday", "Saturday", "Sunday" };
		boolean check1 = false;
		boolean check2 = false;

		for (int i = 0; i < dayNumber.length; i++) {
			if (days[i].equals(args[0])) {
				check1 = true;
			}
		}
		for (int i = 0; i < dayNumber.length; i++) {
			if (dayNumber[i].equals(args[1])) {
				check2 = true;
			}
		}
		
		if (check1 == true && check2 == true) {
			System.out.println("GELIJK");
		} else {
			System.out.println("Ongelijk");
		}
	}
}