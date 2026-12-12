
public class Rechthoek {

	public static void main(String[] args) {

		String input = args[0];
		String rows = args[1];
		String columns = args[2];
		int rowint = Integer.parseInt(rows);
		int columnint = Integer.parseInt(columns);
		
		for(int r = 0 ; r < rowint; r++) {
			for(int c= 0 ; c < columnint; c ++) {
				System.out.print(input);
			}
			System.out.println();
		}

	}
}