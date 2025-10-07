package demo.in;

/*count number of character in a string*/

public class CharCount {
	public static void main(String[] args) {
		String str = "abhishek kumar sharma";
		int[] ch = new int[128];

		for (int i = 0; i < str.length(); i++) {
			ch[(int) str.charAt(i)]++;
		}

		for (int j = 0; j < ch.length; j++) {
			if ((j >= 'A' && j <= 'Z') || (j >= 'a' && j <= 'z')) {
				if (ch[j] > 0) {
					System.out.println((char) j + " --- " + ch[j]);
				}
			}
		}
	}
}
