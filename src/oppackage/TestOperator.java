package oppackage;

public class TestOperator {
	public static void main(String[] args) {
		
		System.out.println("Unary operators");
		int a = 2;
		int b = 5;
		a++;
		System.out.println(a); // 3
		--b;
		System.out.println(b); // 4
		int c = 10;
		System.out.println(c++);
		System.out.println(++c);
		System.out.println(c);
		int d = 10;
		int e = 5;
		System.out.println(a++ + --b);
		System.out.println(d);
		System.out.println(e);
		System.out.println("Bitwise operator");
		System.out.println(2 & 5);
		System.out.println(5 & 7);
		System.out.println(2 | 5);
		System.out.println(2 ^ 5);
		System.out.println(~5);
	}
}