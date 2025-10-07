package demo.in;

public class ReverseWord {
	public static void main(String[] args) {
		String str = "i like this program very much";
		String res = "", temp = "";

		int len = str.length();
		for (int i = len - 1; i >= 0; i--) {
			char ch = str.charAt(i);

			if (ch == ' ') {
				temp = temp + ' ';
				res = res + temp;
				temp = "";
			} else if (i == 0) {
				temp = ch + temp;
				res = res + temp;
				temp = "";
				break;
			} else {
				temp = ch + temp;
			}
		}
		System.out.println(res);
	}
}
