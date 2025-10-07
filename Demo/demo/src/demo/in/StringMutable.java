package demo.in;

public class StringMutable {
	public static void main(String[] args) {
		StringBuffer sbf = new StringBuffer("Hello Abhishek");
		
		sbf.append(" Sharma");// Hello Abhishek Sharma
		sbf.replace(0, 5, "Bye"); //Bye Abhishek Sharma
		
		System.out.println(sbf);
	}
}
