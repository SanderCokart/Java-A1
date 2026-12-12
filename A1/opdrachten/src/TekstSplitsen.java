
public class TekstSplitsen {
	public static void main(String[] args) {
		String word = args[0];
		String[] splitter = word.split("");
		for(String output : splitter) {
			System.out.println(output);
		}
	}
}