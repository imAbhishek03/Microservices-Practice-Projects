package demo.in;

public class DirectIntialization {
	String name = "abhishek";
	int num =  3;
	public static void main(String[] args) {
		DirectIntialization di = new DirectIntialization();
		DirectIntialization di2 = new DirectIntialization();
		
		System.out.println(di.name);
		System.out.println(di2.name);
		
		System.out.println(di.num);
		System.out.println(di2.num);
	}
}
